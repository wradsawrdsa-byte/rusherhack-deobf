package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.AlreadyBoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.jdt.annotation.Nullable;

public abstract class AFDatagramSocket<A extends AFSocketAddress> extends DatagramSocketShim implements AFSomeSocket, AFSocketExtensions {
   private static final InetSocketAddress WILDCARD_ADDRESS = new InetSocketAddress(0);
   private final AFDatagramSocketImpl<A> impl;
   private final AncillaryDataSupport ancillaryDataSupport;
   private final AtomicBoolean created = new AtomicBoolean(false);
   private final AtomicBoolean deleteOnClose = new AtomicBoolean(true);
   private final AFDatagramChannel<A> channel = this.newChannel();

   public AFDatagramSocket(AFDatagramSocketImpl<A> impl) throws IOException {
      super(impl);
      this.impl = impl;
      this.ancillaryDataSupport = impl.ancillaryDataSupport;
   }

   public abstract AFDatagramChannel<A> newChannel();

   public final AncillaryDataSupport getAncillaryDataSupport() {
      return this.ancillaryDataSupport;
   }

   public final Class<? extends AFSocketAddress> socketAddressClass() {
      return this.impl.getAddressFamily().getSocketAddressClass();
   }

   public static final <A extends AFSocketAddress> AFDatagramSocket<A> newInstance(AFDatagramSocket.Constructor<A> constructor) throws IOException {
      return constructor.newSocket(null);
   }

   public static final <A extends AFSocketAddress> AFDatagramSocket<A> newInstance(
      AFDatagramSocket.Constructor<A> constructor, FileDescriptor fdObj, int localPort, int remotePort
   ) throws IOException {
      if (fdObj == null) {
         return newInstance(constructor);
      }

      if (!fdObj.valid()) {
         throw new SocketException("Invalid file descriptor");
      }

      int status = NativeUnixSocket.socketStatus(fdObj);
      if (status == -1) {
         throw new SocketException("Not a valid socket");
      }

      AFDatagramSocket<A> socket = constructor.newSocket(fdObj);
      socket.getAFImpl().updatePorts(localPort, remotePort);
      switch (status) {
         case 0:
            break;
         case 1:
            socket.internalDummyBind();
            break;
         case 2:
            socket.internalDummyConnect();
            break;
         default:
            throw new IllegalStateException("Invalid socketStatus response: " + status);
      }

      return socket;
   }

   @Override
   public final void connect(InetAddress address, int port) {
      throw new IllegalArgumentException("Cannot connect to InetAddress");
   }

   public final void peek(DatagramPacket p) throws IOException {
      synchronized (p) {
         if (this.isClosed()) {
            throw new SocketException("Socket is closed");
         }

         this.getAFImpl().peekData(p);
      }
   }

   @Override
   public final void send(DatagramPacket p) throws IOException {
      synchronized (p) {
         if (this.isClosed()) {
            throw new SocketException("Socket is closed");
         }

         if (!this.isBound()) {
            this.internalDummyBind();
         }

         this.getAFImpl().send(p);
      }
   }

   public final void internalDummyConnect() throws SocketException {
      super.connect(AFSocketAddress.INTERNAL_DUMMY_DONT_CONNECT);
   }

   public final void internalDummyBind() throws SocketException {
      this.bind(AFSocketAddress.INTERNAL_DUMMY_BIND);
   }

   @Override
   public final synchronized void connect(SocketAddress addr) throws SocketException {
      if (!this.isBound()) {
         this.internalDummyBind();
      }

      this.internalDummyConnect();

      try {
         this.getAFImpl().connect(AFSocketAddress.preprocessSocketAddress(this.socketAddressClass(), addr, null));
      } catch (SocketException e) {
         throw e;
      } catch (IOException e) {
         throw (SocketException)new SocketException(e.getMessage()).initCause(e);
      }
   }

   public final synchronized @Nullable A getRemoteSocketAddress() {
      return this.getAFImpl().getRemoteSocketAddress();
   }

   @Override
   public final boolean isConnected() {
      return super.isConnected() || this.impl.isConnected();
   }

   @Override
   public final boolean isBound() {
      return super.isBound() || this.impl.isBound();
   }

   @Override
   public final void close() {
      if (!this.isClosed()) {
         this.getAFImpl().close();
         boolean wasBound = this.isBound();
         if (wasBound && this.deleteOnClose.get()) {
            InetAddress addr = this.getLocalAddress();
            if (AFInetAddress.isSupportedAddress(addr, this.addressFamily())) {
               try {
                  AFSocketAddress socketAddress = AFSocketAddress.unwrap(addr, 0, this.addressFamily());
                  if (socketAddress != null && socketAddress.hasFilename() && !socketAddress.getFile().delete()) {
                  }
               } catch (IOException var4) {
               }
            }
         }

         super.close();
      }
   }

   @Override
   public final synchronized void bind(SocketAddress addr) throws SocketException {
      boolean isBound = this.isBound();
      if (!isBound || addr != AFSocketAddress.INTERNAL_DUMMY_BIND) {
         if (this.isClosed()) {
            throw new SocketException("Socket is closed");
         }

         if (!isBound) {
            try {
               super.bind(AFSocketAddress.INTERNAL_DUMMY_BIND);
            } catch (AlreadyBoundException var7) {
            } catch (SocketException e) {
               String message = e.getMessage();
               if (message == null || !message.contains("already bound")) {
                  throw e;
               }
            }
         }

         boolean isWildcardBind = WILDCARD_ADDRESS.equals(addr);
         AFSocketAddress epoint = addr != null && !isWildcardBind ? AFSocketAddress.preprocessSocketAddress(this.socketAddressClass(), addr, null) : null;
         if (!(epoint instanceof SentinelSocketAddress)) {
            try {
               this.getAFImpl().bind(epoint);
            } catch (SocketException e) {
               if (!isWildcardBind) {
                  this.getAFImpl().close();
                  throw e;
               }
            }
         }
      }
   }

   public final @Nullable A getLocalSocketAddress() {
      if (this.isClosed()) {
         return null;
      } else {
         return !this.isBound() ? null : this.getAFImpl().getLocalSocketAddress();
      }
   }

   public final boolean isDeleteOnClose() {
      return this.deleteOnClose.get();
   }

   public final void setDeleteOnClose(boolean b) {
      this.deleteOnClose.set(b);
   }

   public final AFDatagramSocketImpl<A> getAFImpl() {
      if (this.created.compareAndSet(false, true)) {
         try {
            this.getSoTimeout();
         } catch (SocketException var2) {
         }
      }

      return this.impl;
   }

   public final AFDatagramSocketImpl<A> getAFImpl(boolean create) {
      return create ? this.getAFImpl() : this.impl;
   }

   @Override
   public final int getAncillaryReceiveBufferSize() {
      return this.ancillaryDataSupport.getAncillaryReceiveBufferSize();
   }

   @Override
   public final void setAncillaryReceiveBufferSize(int size) {
      this.ancillaryDataSupport.setAncillaryReceiveBufferSize(size);
   }

   @Override
   public final void ensureAncillaryReceiveBufferSize(int minSize) {
      this.ancillaryDataSupport.ensureAncillaryReceiveBufferSize(minSize);
   }

   @Override
   public final boolean isClosed() {
      return super.isClosed() || this.getAFImpl().isClosed();
   }

   @SuppressFBWarnings("EI_EXPOSE_REP")
   public AFDatagramChannel<A> getChannel() {
      return this.channel;
   }

   @Override
   public final FileDescriptor getFileDescriptor() throws IOException {
      return this.getAFImpl().getFileDescriptor();
   }

   @Override
   public final void receive(DatagramPacket p) throws IOException {
      this.getAFImpl().receive(p);
   }

   public final AFAddressFamily<A> addressFamily() {
      return this.getAFImpl().getAddressFamily();
   }

   public AFSocketImplExtensions<A> getImplExtensions() {
      return this.getAFImpl(false).getImplExtensions();
   }

   @Override
   public <T> T getOption(AFSocketOption<T> name) throws IOException {
      return this.getAFImpl().getCore().getOption(name);
   }

   @Override
   public <T> DatagramSocket setOption(AFSocketOption<T> name, T value) throws IOException {
      this.getAFImpl().getCore().setOption(name, value);
      return this;
   }

   @FunctionalInterface
   public interface Constructor<A extends AFSocketAddress> {
      AFDatagramSocket<A> newSocket(FileDescriptor var1) throws IOException;
   }
}
