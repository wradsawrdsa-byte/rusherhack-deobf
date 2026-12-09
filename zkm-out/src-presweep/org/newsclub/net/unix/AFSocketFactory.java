package org.newsclub.net.unix;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.util.Objects;
import javax.net.SocketFactory;

public abstract class AFSocketFactory<A extends AFSocketAddress> extends SocketFactory implements AFSocketAddressFromHostname<A> {
   public final boolean isInetAddressSupported(InetAddress address) {
      return address != null && this.isHostnameSupported(address.getHostName());
   }

   @Override
   public abstract Socket createSocket() throws SocketException;

   public abstract Socket connectTo(A var1) throws IOException;

   private Socket connectTo(SocketAddress addr) throws IOException {
      if (addr instanceof AFSocketAddress) {
         return this.connectTo((A)addr);
      }

      Socket sock = new Socket();
      sock.connect(addr);
      return sock;
   }

   @Override
   public final Socket createSocket(String host, int port) throws IOException {
      if (!this.isHostnameSupported(host)) {
         throw new SocketException("Unsupported hostname");
      }

      if (port < 0) {
         throw new IllegalArgumentException("Illegal port");
      }

      SocketAddress socketAddress = this.addressFromHost(host, port);
      return this.connectTo(socketAddress);
   }

   @Override
   public final Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
      if (!this.isHostnameSupported(host)) {
         throw new SocketException("Unsupported hostname");
      } else if (localPort < 0) {
         throw new IllegalArgumentException("Illegal local port");
      } else {
         return this.createSocket(host, port);
      }
   }

   @Override
   public final Socket createSocket(InetAddress address, int port) throws IOException {
      if (!this.isInetAddressSupported(address)) {
         throw new SocketException("Unsupported address");
      } else {
         String hostname = address.getHostName();
         if (!this.isHostnameSupported(hostname)) {
            throw new SocketException("Unsupported hostname");
         } else {
            return this.createSocket(hostname, port);
         }
      }
   }

   @Override
   public final Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException {
      if (!this.isInetAddressSupported(address)) {
         throw new SocketException("Unsupported address");
      } else if (localPort < 0) {
         throw new IllegalArgumentException("Illegal local port");
      } else {
         return this.createSocket(address, port);
      }
   }

   public static final class FixedAddressSocketFactory extends AFSocketFactory<AFSocketAddress> {
      private final SocketAddress forceAddr;

      public FixedAddressSocketFactory(SocketAddress address) {
         this.forceAddr = Objects.requireNonNull(address);
      }

      @Override
      public boolean isHostnameSupported(String host) {
         return true;
      }

      @Override
      public SocketAddress addressFromHost(String host, int port) throws SocketException {
         return this.forceAddr;
      }

      @Override
      public Socket createSocket() throws SocketException {
         try {
            if (this.forceAddr instanceof AFSocketAddress) {
               AFSocket<?> socket = ((AFSocketAddress)this.forceAddr).getAddressFamily().newSocket();
               socket.forceConnectAddress(this.forceAddr);
               return socket;
            } else {
               return new Socket() {
                  @Override
                  public void connect(SocketAddress endpoint) throws IOException {
                     super.connect(AFSocketFactory.FixedAddressSocketFactory.access$000(FixedAddressSocketFactory.this));
                  }

                  @Override
                  public void connect(SocketAddress endpoint, int timeout) throws IOException {
                     super.connect(AFSocketFactory.FixedAddressSocketFactory.access$000(FixedAddressSocketFactory.this), timeout);
                  }
               };
            }
         } catch (SocketException e) {
            throw e;
         } catch (IOException e) {
            throw (SocketException)new SocketException().initCause(e);
         }
      }

      @Override
      public Socket connectTo(AFSocketAddress addr) throws IOException {
         Socket sock = this.createSocket();
         sock.connect(this.forceAddr);
         return sock;
      }

      public static SocketAddress access$000(AFSocketFactory.FixedAddressSocketFactory var0) {
         return var0.forceAddr;
      }
   }
}
