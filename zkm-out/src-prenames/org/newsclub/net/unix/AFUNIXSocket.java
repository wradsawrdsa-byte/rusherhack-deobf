package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketException;
import org.eclipse.jdt.annotation.NonNull;

public final class AFUNIXSocket extends AFSocket<AFUNIXSocketAddress> implements AFUNIXSocketExtensions {
   private static final AFSocket.Constructor<AFUNIXSocketAddress> CONSTRUCTOR_STRICT = new AFSocket.Constructor<AFUNIXSocketAddress>() {
      @Override
      public @NonNull AFSocket<AFUNIXSocketAddress> newInstance(FileDescriptor fdObj, AFSocketFactory<AFUNIXSocketAddress> factory) throws SocketException {
         return new AFUNIXSocket(new AFUNIXSocketImpl(fdObj), factory);
      }
   };

   private AFUNIXSocket(AFSocketImpl<AFUNIXSocketAddress> impl, AFSocketFactory<AFUNIXSocketAddress> factory) throws SocketException {
      super(impl, factory);
   }

   public AFUNIXSocket(FileDescriptor fd, AFSocketFactory<AFUNIXSocketAddress> factory) throws SocketException {
      this(new AFUNIXSocketImpl.Lenient(fd), factory);
   }

   public AFUNIXSocketChannel newChannel() {
      return new AFUNIXSocketChannel(this);
   }

   public static AFUNIXSocket newInstance() throws IOException {
      return (AFUNIXSocket)AFSocket.<AFUNIXSocketAddress>newInstance(AFUNIXSocket::new, (AFUNIXSocketFactory)null);
   }

   public static AFUNIXSocket newLenientInstance() throws IOException {
      return newInstance();
   }

   public static AFUNIXSocket newInstance(FileDescriptor fdObj, int localPort, int remotePort) throws IOException {
      return (AFUNIXSocket)AFSocket.<AFUNIXSocketAddress>newInstance(AFUNIXSocket::new, (AFUNIXSocketFactory)null, fdObj, localPort, remotePort);
   }

   public static AFUNIXSocket newInstance(AFUNIXSocketFactory factory) throws SocketException {
      return (AFUNIXSocket)AFSocket.<AFUNIXSocketAddress>newInstance(AFUNIXSocket::new, factory);
   }

   public static AFUNIXSocket newStrictInstance() throws IOException {
      return (AFUNIXSocket)AFSocket.<AFUNIXSocketAddress>newInstance(CONSTRUCTOR_STRICT, (AFUNIXSocketFactory)null);
   }

   public static AFUNIXSocket connectTo(AFUNIXSocketAddress addr) throws IOException {
      return (AFUNIXSocket)AFSocket.<AFUNIXSocketAddress>connectTo(AFUNIXSocket::new, addr);
   }

   public AFUNIXSocketChannel getChannel() {
      return (AFUNIXSocketChannel)super.getChannel();
   }

   @Override
   public AFUNIXSocketCredentials getPeerCredentials() throws IOException {
      if (!this.isClosed() && this.isConnected()) {
         return ((AFUNIXSocketImpl)this.getAFImpl()).getPeerCredentials();
      } else {
         throw new SocketException("Not connected");
      }
   }

   @Override
   public FileDescriptor[] getReceivedFileDescriptors() throws IOException {
      return ((AFUNIXSocketImpl)this.getAFImpl()).getReceivedFileDescriptors();
   }

   @Override
   public void clearReceivedFileDescriptors() {
      ((AFUNIXSocketImpl)this.getAFImpl()).clearReceivedFileDescriptors();
   }

   @Override
   public void setOutboundFileDescriptors(FileDescriptor... fdescs) throws IOException {
      if (fdescs != null && fdescs.length > 0 && !this.isConnected()) {
         throw new SocketException("Not connected");
      }

      ((AFUNIXSocketImpl)this.getAFImpl()).setOutboundFileDescriptors(fdescs);
   }

   @Override
   public boolean hasOutboundFileDescriptors() {
      return ((AFUNIXSocketImpl)this.getAFImpl()).hasOutboundFileDescriptors();
   }

   public static boolean isSupported() {
      return AFSocket.isSupported() && AFSocket.supports(AFSocketCapability.CAPABILITY_UNIX_DOMAIN);
   }

   public static void main(String[] args) {
      System.out.print(AFUNIXSocket.class.getName() + ".isSupported(): ");
      System.out.flush();
      System.out.println(isSupported());

      for (AFSocketCapability cap : AFSocketCapability.values()) {
         System.out.print(cap + ": ");
         System.out.flush();
         System.out.println(AFSocket.supports(cap));
      }
   }

   public AFUNIXSocket(AFSocketImpl x0, AFSocketFactory x1, Object x2) throws SocketException {
      this(x0, x1);
   }
}
