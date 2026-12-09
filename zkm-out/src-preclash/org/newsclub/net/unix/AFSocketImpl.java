package org.newsclub.net.unix;

import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketImpl;
import java.net.SocketOption;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.jdt.annotation.NonNull;
import org.eclipse.jdt.annotation.Nullable;

public abstract class AFSocketImpl<A extends AFSocketAddress> extends SocketImplShim {
   private static final int SHUT_RD = 0;
   private static final int SHUT_WR = 1;
   private static final int SHUT_RD_WR = 2;
   private static final int SHUTDOWN_RD_WR = 3;
   private final AFSocketImpl.AFSocketStreamCore core;
   public final AncillaryDataSupport ancillaryDataSupport = new AncillaryDataSupport();
   private final AtomicBoolean bound = new AtomicBoolean(false);
   private Boolean createType = null;
   private final AtomicBoolean connected = new AtomicBoolean(false);
   private volatile boolean closedInputStream = false;
   private volatile boolean closedOutputStream = false;
   private final AFInputStream in;
   private final AFOutputStream out;
   private boolean reuseAddr = true;
   private final AtomicInteger socketTimeout = new AtomicInteger(0);
   private final AFAddressFamily<A> addressFamily;
   private int shutdownState = 0;
   private AFSocketImplExtensions<A> implExtensions = null;

   public AFSocketImpl(AFAddressFamily<@NonNull A> addressFamily, FileDescriptor fdObj) {
      this.addressFamily = addressFamily;
      this.address = InetAddress.getLoopbackAddress();
      this.core = new AFSocketImpl.AFSocketStreamCore(this, fdObj, this.ancillaryDataSupport, addressFamily);
      this.fd = this.core.fd;
      this.in = this.newInputStream();
      this.out = this.newOutputStream();
   }

   public final AFInputStream newInputStream() {
      return new AFSocketImpl.AFInputStreamImpl();
   }

   public final AFOutputStream newOutputStream() {
      return new AFSocketImpl.AFOutputStreamImpl();
   }

   public final FileDescriptor getFD() {
      return this.fd;
   }

   public final boolean isConnected() {
      if (this.connected.get()) {
         return true;
      } else if (this.isClosed()) {
         return false;
      } else if (this.core.isConnected(false)) {
         this.connected.set(true);
         return true;
      } else {
         return false;
      }
   }

   public final boolean isBound() {
      if (this.bound.get()) {
         return true;
      } else if (this.isClosed()) {
         return false;
      } else if (this.core.isConnected(true)) {
         this.bound.set(true);
         return true;
      } else {
         return false;
      }
   }

   public final AFSocketCore getCore() {
      return this.core;
   }

   public boolean isClosed() {
      return this.core.isClosed();
   }

   @Override
   public final void accept(SocketImpl socket) throws IOException {
      this.accept0(socket);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean accept0(SocketImpl socket) throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (!this.isBound()) {
         throw new SocketException("Socket is not bound");
      }

      AFSocketAddress socketAddress = this.core.socketAddress;
      AFSocketAddress boundSocketAddress = this.getLocalSocketAddress();
      if (boundSocketAddress != null) {
         socketAddress = boundSocketAddress;
         this.core.socketAddress = boundSocketAddress;
      }

      if (socketAddress == null) {
         throw new SocketException("Socket is not bound");
      }

      AFSocketImpl<A> si = (AFSocketImpl<A>)socket;
      AFSocketImpl.AFSocketStreamCore.access$200(this.core);

      try {
         label277: {
            ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
            SocketException caught = null;
            boolean var35 = false /* VF: Semaphore variable */;

            boolean e;
            label278: {
               label279: {
                  try {
                     var35 = true;
                     if (!NativeUnixSocket.accept(ab, ab.limit(), fdesc, si.fd, this.core.inode.get(), this.socketTimeout.get())) {
                        e = false;
                        var35 = false;
                        break label278;
                     }

                     var35 = false;
                  } catch (SocketException ex) {
                     caught = ex;
                     var35 = false;
                     break label279;
                  } finally {
                     if (var35) {
                        if (!this.isBound() || this.isClosed()) {
                           try {
                              NativeUnixSocket.shutdown(si.fd, 2);
                           } catch (Exception var37) {
                           }

                           try {
                              NativeUnixSocket.close(si.fd);
                           } catch (Exception var36) {
                           }

                           throw new SocketClosedException("Socket is closed");
                        }
                     }
                  }

                  if (this.isBound() && !this.isClosed()) {
                     break label277;
                  }

                  try {
                     NativeUnixSocket.shutdown(si.fd, 2);
                  } catch (Exception var43) {
                  }

                  try {
                     NativeUnixSocket.close(si.fd);
                  } catch (Exception var42) {
                  }

                  throw new SocketClosedException("Socket is closed");
               }

               if (this.isBound() && !this.isClosed()) {
                  if (caught != null) {
                     throw caught;
                  }
                  break label277;
               }

               try {
                  NativeUnixSocket.shutdown(si.fd, 2);
               } catch (Exception var39) {
               }

               try {
                  NativeUnixSocket.close(si.fd);
               } catch (Exception var38) {
               }

               if (caught != null) {
                  throw caught;
               }

               throw new SocketClosedException("Socket is closed");
            }

            if (this.isBound() && !this.isClosed()) {
               return e;
            }

            try {
               NativeUnixSocket.shutdown(si.fd, 2);
            } catch (Exception var41) {
            }

            try {
               NativeUnixSocket.close(si.fd);
            } catch (Exception var40) {
            }

            throw new SocketClosedException("Socket is closed");
         }
      } finally {
         AFSocketImpl.AFSocketStreamCore.access$300(this.core);
      }

      si.setSocketAddress(socketAddress);
      si.connected.set(true);
      return true;
   }

   public final void setSocketAddress(AFSocketAddress socketAddress) {
      if (socketAddress == null) {
         this.core.socketAddress = null;
         this.address = null;
         this.localport = -1;
      } else {
         this.core.socketAddress = socketAddress;
         this.address = socketAddress.getAddress();
         if (this.localport <= 0) {
            this.localport = socketAddress.getPort();
         }
      }
   }

   @Override
   public final int available() throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      return NativeUnixSocket.available(fdesc, this.core.getThreadLocalDirectByteBuffer(0));
   }

   public final void bind(SocketAddress addr, int options) throws IOException {
      if (addr == null) {
         throw new IllegalArgumentException("Cannot bind to null address");
      }

      if (!(addr instanceof AFSocketAddress)) {
         throw new SocketException("Cannot bind to this type of address: " + addr.getClass());
      }

      this.bound.set(true);
      if (addr == AFSocketAddress.INTERNAL_DUMMY_BIND) {
         this.core.inode.set(0L);
      } else {
         AFSocketAddress socketAddress = (AFSocketAddress)addr;
         this.setSocketAddress(socketAddress);
         ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
         this.core.inode.set(NativeUnixSocket.bind(ab, ab.limit(), this.fd, options));
         this.core.validFdOrException();
      }
   }

   @Override
   public final void bind(InetAddress host, int port) throws IOException {
   }

   private void checkClose() throws IOException {
      if (this.closedInputStream && this.closedOutputStream) {
         this.close();
      }
   }

   @Override
   public final void close() throws IOException {
      this.shutdown();
      this.core.runCleaner();
   }

   @Override
   public final void connect(String host, int port) throws IOException {
      throw new SocketException("Cannot bind to this type of address: " + InetAddress.class);
   }

   @Override
   public final void connect(InetAddress address, int port) throws IOException {
      throw new SocketException("Cannot bind to this type of address: " + InetAddress.class);
   }

   @Override
   public final void connect(SocketAddress addr, int connectTimeout) throws IOException {
      this.connect0(addr, connectTimeout);
   }

   public final boolean connect0(SocketAddress addr, int connectTimeout) throws IOException {
      if (addr == AFSocketAddress.INTERNAL_DUMMY_CONNECT) {
         this.connected.set(true);
         return true;
      }

      if (addr == AFSocketAddress.INTERNAL_DUMMY_DONT_CONNECT) {
         return false;
      }

      if (!(addr instanceof AFSocketAddress)) {
         throw new SocketException("Cannot connect to this type of address: " + addr.getClass());
      }

      AFSocketAddress socketAddress = (AFSocketAddress)addr;
      ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
      boolean success = false;
      boolean ignoreSpuriousTimeout = true;

      while (true) {
         try {
            success = NativeUnixSocket.connect(ab, ab.limit(), this.fd, -1L);
            break;
         } catch (SocketTimeoutException e) {
            if (!ignoreSpuriousTimeout) {
               throw e;
            }

            Object o = this.getOption(4102);
            if (o instanceof Integer) {
               if ((Integer)o != 0) {
                  throw e;
               }

               ignoreSpuriousTimeout = false;
            } else {
               if (o != null) {
                  throw e;
               }

               ignoreSpuriousTimeout = false;
            }

            if (Thread.interrupted()) {
               break;
            }
         }
      }

      if (success) {
         this.setSocketAddress(socketAddress);
         this.connected.set(true);
      }

      this.core.validFdOrException();
      return success;
   }

   @Override
   public final void create(boolean stream) throws IOException {
      if (this.isClosed()) {
         throw new SocketException("Already closed");
      }

      if (this.fd.valid()) {
         if (this.createType != null) {
            if (this.createType != stream) {
               throw new IllegalStateException("Already created with different mode");
            }
         } else {
            this.createType = stream;
         }
      } else {
         this.createType = stream;
         this.createSocket(this.fd, stream ? AFSocketType.SOCK_STREAM : AFSocketType.SOCK_DGRAM);
      }
   }

   public final AFInputStream getInputStream() throws IOException {
      if (!this.isConnected() && !this.isBound()) {
         throw new SocketClosedException("Not connected/not bound");
      }

      this.core.validFdOrException();
      return this.in;
   }

   public final AFOutputStream getOutputStream() throws IOException {
      if (!this.isClosed() && !this.isBound()) {
         throw new SocketClosedException("Not connected/not bound");
      }

      this.core.validFdOrException();
      return this.out;
   }

   @Override
   public final void listen(int backlog) throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      if (backlog <= 0) {
         backlog = 50;
      }

      NativeUnixSocket.listen(fdesc, backlog);
   }

   @Override
   public final boolean supportsUrgentData() {
      return false;
   }

   @Override
   public final void sendUrgentData(int data) throws IOException {
      throw new UnsupportedOperationException();
   }

   private static boolean checkWriteInterruptedException(int bytesTransferred) throws InterruptedIOException {
      if (Thread.interrupted()) {
         InterruptedIOException ex = new InterruptedIOException("Thread interrupted during write");
         ex.bytesTransferred = bytesTransferred;
         Thread.currentThread().interrupt();
         throw ex;
      } else {
         return true;
      }
   }

   @Override
   public final String toString() {
      return super.toString() + "[fd=" + this.fd + "; addr=" + this.core.socketAddress + "; connected=" + this.connected + "; bound=" + this.bound + "]";
   }

   private static int expectInteger(Object value) throws SocketException {
      if (value == null) {
         throw (SocketException)new SocketException("Value must not be null").initCause(new NullPointerException());
      }

      try {
         return (Integer)value;
      } catch (ClassCastException e) {
         throw (SocketException)new SocketException("Unsupported value: " + value).initCause(e);
      }
   }

   private static int expectBoolean(Object value) throws SocketException {
      if (value == null) {
         throw (SocketException)new SocketException("Value must not be null").initCause(new NullPointerException());
      }

      try {
         return (Boolean)value ? 1 : 0;
      } catch (ClassCastException e) {
         throw (SocketException)new SocketException("Unsupported value: " + value).initCause(e);
      }
   }

   @Override
   public Object getOption(int optID) throws SocketException {
      return this.getOption0(optID);
   }

   private Object getOption0(int optID) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (optID == 4) {
         return this.reuseAddr;
      }

      FileDescriptor fdesc = this.core.validFdOrException();
      return getOptionDefault(fdesc, optID, this.socketTimeout, this.addressFamily);
   }

   public static final Object getOptionDefault(FileDescriptor fdesc, int optID, AtomicInteger acceptTimeout, AFAddressFamily<?> af) throws SocketException {
      try {
         switch (optID) {
            case 1:
               return NativeUnixSocket.getSocketOptionInt(fdesc, optID) != 0;
            case 3:
               return 0;
            case 4:
               return false;
            case 8:
               try {
                  return NativeUnixSocket.getSocketOptionInt(fdesc, optID) != 0;
               } catch (SocketException e) {
                  return false;
               }
            case 15:
               return AFSocketAddress.getInetAddress(fdesc, false, af);
            case 128:
            case 4097:
            case 4098:
               return NativeUnixSocket.getSocketOptionInt(fdesc, optID);
            case 4102:
               int v = Math.max(NativeUnixSocket.getSocketOptionInt(fdesc, 4101), NativeUnixSocket.getSocketOptionInt(fdesc, 4102));
               if (v == -1) {
                  return 0;
               }

               return Math.max(acceptTimeout == null ? 0 : acceptTimeout.get(), v);
            default:
               throw new SocketException("Unsupported option: " + optID);
         }
      } catch (SocketException e) {
         throw e;
      } catch (Exception e) {
         throw (SocketException)new SocketException("Could not get option").initCause(e);
      }
   }

   @Override
   public void setOption(int optID, Object value) throws SocketException {
      this.setOption0(optID, value);
   }

   private void setOption0(int optID, Object value) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      }

      if (optID == 4) {
         this.reuseAddr = expectBoolean(value) != 0;
      } else {
         FileDescriptor fdesc = this.core.validFdOrException();
         setOptionDefault(fdesc, optID, value, this.socketTimeout);
      }
   }

   public final Object getOptionLenient(int optID) throws SocketException {
      try {
         return this.getOption0(optID);
      } catch (SocketException e) {
         switch (optID) {
            case 1:
            case 8:
               return false;
            default:
               throw e;
         }
      }
   }

   public final void setOptionLenient(int optID, Object value) throws SocketException {
      try {
         this.setOption0(optID, value);
      } catch (SocketException e) {
         switch (optID) {
            case 1:
               return;
            default:
               throw e;
         }
      }
   }

   public static final void setOptionDefault(FileDescriptor fdesc, int optID, Object value, AtomicInteger acceptTimeout) throws SocketException {
      try {
         switch (optID) {
            case 1:
               NativeUnixSocket.setSocketOptionInt(fdesc, optID, expectBoolean(value));
               return;
            case 3:
               return;
            case 4:
               return;
            case 8:
               try {
                  NativeUnixSocket.setSocketOptionInt(fdesc, optID, expectBoolean(value));
               } catch (SocketException var5) {
               }

               return;
            case 128:
               if (value instanceof Boolean) {
                  boolean b = (Boolean)value;
                  if (b) {
                     throw new SocketException("Only accepting Boolean.FALSE here");
                  }

                  NativeUnixSocket.setSocketOptionInt(fdesc, optID, -1);
                  return;
               }

               NativeUnixSocket.setSocketOptionInt(fdesc, optID, expectInteger(value));
               return;
            case 4097:
            case 4098:
               NativeUnixSocket.setSocketOptionInt(fdesc, optID, expectInteger(value));
               return;
            case 4102:
               int timeout = expectInteger(value);
               NativeUnixSocket.setSocketOptionInt(fdesc, 4101, timeout);
               NativeUnixSocket.setSocketOptionInt(fdesc, 4102, timeout);
               if (acceptTimeout != null) {
                  acceptTimeout.set(timeout);
               }

               return;
            default:
               throw new SocketException("Unsupported option: " + optID);
         }
      } catch (SocketException e) {
         throw e;
      } catch (Exception e) {
         throw (SocketException)new SocketException("Error while setting option").initCause(e);
      }
   }

   public final void shutdown() throws IOException {
      FileDescriptor fdesc = this.core.validFd();
      if (fdesc != null) {
         NativeUnixSocket.shutdown(fdesc, 2);
         this.shutdownState = 0;
      }
   }

   @Override
   public final void shutdownInput() throws IOException {
      FileDescriptor fdesc = this.core.validFd();
      if (fdesc != null) {
         NativeUnixSocket.shutdown(fdesc, 0);
         this.shutdownState |= 1;
         if (this.shutdownState == 3) {
            NativeUnixSocket.shutdown(fdesc, 2);
            this.shutdownState = 0;
         }
      }
   }

   @Override
   public final void shutdownOutput() throws IOException {
      FileDescriptor fdesc = this.core.validFd();
      if (fdesc != null) {
         NativeUnixSocket.shutdown(fdesc, 1);
         this.shutdownState |= 4;
         if (this.shutdownState == 3) {
            NativeUnixSocket.shutdown(fdesc, 2);
            this.shutdownState = 0;
         }
      }
   }

   public final int getAncillaryReceiveBufferSize() {
      return this.ancillaryDataSupport.getAncillaryReceiveBufferSize();
   }

   public final void setAncillaryReceiveBufferSize(int size) {
      this.ancillaryDataSupport.setAncillaryReceiveBufferSize(size);
   }

   public final void ensureAncillaryReceiveBufferSize(int minSize) {
      this.ancillaryDataSupport.ensureAncillaryReceiveBufferSize(minSize);
   }

   public AncillaryDataSupport getAncillaryDataSupport() {
      return this.ancillaryDataSupport;
   }

   public final SocketAddress receive(ByteBuffer dst) throws IOException {
      return this.core.receive(dst);
   }

   public final int send(ByteBuffer src, SocketAddress target) throws IOException {
      return this.core.write(src, target, 0);
   }

   public final int read(ByteBuffer dst, ByteBuffer socketAddressBuffer) throws IOException {
      return this.core.read(dst, socketAddressBuffer, 0);
   }

   public final int write(ByteBuffer src) throws IOException {
      return this.core.write(src);
   }

   @Override
   public final FileDescriptor getFileDescriptor() {
      return this.core.fd;
   }

   public final void updatePorts(int local, int remote) {
      this.localport = local;
      if (remote >= 0) {
         this.port = remote;
      }
   }

   public final @Nullable A getLocalSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), false, this.localport, this.addressFamily);
   }

   public final @Nullable A getRemoteSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), true, this.port, this.addressFamily);
   }

   public final int getLocalPort1() {
      return this.localport;
   }

   public final int getRemotePort() {
      return this.port;
   }

   @Override
   public final InetAddress getInetAddress() {
      A rsa = this.getRemoteSocketAddress();
      return rsa == null ? InetAddress.getLoopbackAddress() : rsa.getInetAddress();
   }

   public final void createSocket(FileDescriptor fdTarget, AFSocketType type) throws IOException {
      NativeUnixSocket.createSocket(fdTarget, this.addressFamily.getDomain(), type.getId());
   }

   public final AFAddressFamily<A> getAddressFamily() {
      return this.addressFamily;
   }

   @Override
   public <T> void setOption(SocketOption<T> name, T value) throws IOException {
      if (name instanceof AFSocketOption) {
         this.getCore().setOption((AFSocketOption<T>)name, value);
      } else {
         Integer optionId = SocketOptionsMapper.resolve(name);
         if (optionId == null) {
            super.setOption(name, value);
         } else {
            this.setOption(optionId, value);
         }
      }
   }

   @Override
   public <T> T getOption(SocketOption<T> name) throws IOException {
      if (name instanceof AFSocketOption) {
         return this.getCore().getOption((AFSocketOption<T>)name);
      }

      Integer optionId = SocketOptionsMapper.resolve(name);
      return (T)(optionId == null ? super.getOption(name) : this.getOption(optionId));
   }

   @Override
   public Set<SocketOption<?>> supportedOptions() {
      return SocketOptionsMapper.SUPPORTED_SOCKET_OPTIONS;
   }

   public final synchronized AFSocketImplExtensions<A> getImplExtensions() {
      if (this.implExtensions == null) {
         this.implExtensions = this.addressFamily.initImplExtensions(this.ancillaryDataSupport);
      }

      return this.implExtensions;
   }

   public static AFSocketImpl.AFSocketStreamCore access$400(AFSocketImpl var0) {
      return var0.core;
   }

   public static AtomicInteger access$500(AFSocketImpl var0) {
      return var0.socketTimeout;
   }

   public static boolean access$602(AFSocketImpl var0, boolean var1) {
      return var0.closedInputStream = var1;
   }

   public static void access$700(AFSocketImpl var0) throws IOException {
      var0.checkClose();
   }

   public static boolean access$800(int var0) throws InterruptedIOException {
      return checkWriteInterruptedException(var0);
   }

   public static boolean access$902(AFSocketImpl var0, boolean var1) {
      return var0.closedOutputStream = var1;
   }

   private final class AFInputStreamImpl extends AFInputStream {
      private volatile boolean streamClosed = false;
      private final AtomicBoolean eofReached = new AtomicBoolean(false);
      private final int opt = AFSocketImpl.access$400(AFSocketImpl.this).isBlocking() ? 0 : 4;

      private AFInputStreamImpl() {
      }

      @Override
      public int read(byte[] buf, int off, int len) throws IOException {
         if (this.streamClosed) {
            throw new SocketClosedException("This InputStream has already been closed.");
         }

         if (this.eofReached.get()) {
            return -1;
         }

         FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFdOrException();
         if (len == 0) {
            return 0;
         }

         if (off >= 0 && len >= 0 && len <= buf.length - off) {
            try {
               return NativeUnixSocket.read(
                  fdesc, buf, off, len, this.opt, AFSocketImpl.this.ancillaryDataSupport, AFSocketImpl.access$500(AFSocketImpl.this).get()
               );
            } catch (EOFException e) {
               this.eofReached.set(true);
               throw e;
            }
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public int read() throws IOException {
         FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFdOrException();
         if (this.eofReached.get()) {
            return -1;
         } else {
            int byteRead = NativeUnixSocket.read(
               fdesc, null, 0, 1, this.opt, AFSocketImpl.this.ancillaryDataSupport, AFSocketImpl.access$500(AFSocketImpl.this).get()
            );
            if (byteRead < 0) {
               this.eofReached.set(true);
               return -1;
            } else {
               return byteRead;
            }
         }
      }

      @Override
      public synchronized void close() throws IOException {
         this.streamClosed = true;
         FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFd();
         if (fdesc != null) {
            NativeUnixSocket.shutdown(fdesc, 0);
         }

         AFSocketImpl.access$602(AFSocketImpl.this, true);
         AFSocketImpl.access$700(AFSocketImpl.this);
      }

      @Override
      public int available() throws IOException {
         if (this.streamClosed) {
            throw new SocketClosedException("This InputStream has already been closed.");
         } else {
            return AFSocketImpl.this.available();
         }
      }

      @Override
      public FileDescriptor getFileDescriptor() throws IOException {
         return AFSocketImpl.this.getFD();
      }

      public AFInputStreamImpl(Object x1) {
         this();
      }
   }

   private final class AFOutputStreamImpl extends AFOutputStream {
      private volatile boolean streamClosed = false;
      private final int opt = AFSocketImpl.access$400(AFSocketImpl.this).isBlocking() ? 0 : 4;

      private AFOutputStreamImpl() {
      }

      @Override
      public void write(int oneByte) throws IOException {
         FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFdOrException();

         int written;
         do {
            written = NativeUnixSocket.write(fdesc, null, oneByte, 1, this.opt, AFSocketImpl.this.ancillaryDataSupport);
         } while (written == 0 && AFSocketImpl.access$800(0));
      }

      @Override
      public void write(byte[] buf, int off, int len) throws IOException {
         if (this.streamClosed) {
            throw new SocketException("This OutputStream has already been closed.");
         }

         if (len >= 0 && off >= 0 && len <= buf.length - off) {
            FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFdOrException();
            if (len != 0 || AFSocket.supports(AFSocketCapability.CAPABILITY_ZERO_LENGTH_SEND)) {
               int writtenTotal = 0;

               do {
                  int written = NativeUnixSocket.write(fdesc, buf, off, len, this.opt, AFSocketImpl.this.ancillaryDataSupport);
                  if (written < 0) {
                     if (len == 0) {
                        return;
                     }

                     throw new IOException("Unspecific error while writing");
                  }

                  len -= written;
                  off += written;
                  writtenTotal += written;
               } while (len > 0 && AFSocketImpl.access$800(writtenTotal));
            }
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public synchronized void close() throws IOException {
         if (!this.streamClosed) {
            this.streamClosed = true;
            FileDescriptor fdesc = AFSocketImpl.access$400(AFSocketImpl.this).validFd();
            if (fdesc != null) {
               NativeUnixSocket.shutdown(fdesc, 1);
            }

            AFSocketImpl.access$902(AFSocketImpl.this, true);
            AFSocketImpl.access$700(AFSocketImpl.this);
         }
      }

      @Override
      public FileDescriptor getFileDescriptor() throws IOException {
         return AFSocketImpl.this.getFD();
      }

      public AFOutputStreamImpl(Object x1) {
         this();
      }
   }

   public static final class AFSocketStreamCore extends AFSocketCore {
      private final AtomicInteger pendingAccepts = new AtomicInteger(0);

      public AFSocketStreamCore(AFSocketImpl<?> observed, FileDescriptor fd, AncillaryDataSupport ancillaryDataSupport, AFAddressFamily<?> af) {
         super(observed, fd, ancillaryDataSupport, af, false);
      }

      private void incPendingAccepts() throws SocketException {
         if (this.pendingAccepts.incrementAndGet() >= Integer.MAX_VALUE) {
            throw new SocketException("Too many pending accepts");
         }
      }

      private void decPendingAccepts() throws SocketException {
         this.pendingAccepts.decrementAndGet();
      }

      public void createSocket(FileDescriptor fdTarget, AFSocketType type) throws IOException {
         NativeUnixSocket.createSocket(fdTarget, this.addressFamily().getDomain(), type.getId());
      }

      @Override
      public void unblockAccepts() {
         if (this.socketAddress != null && this.socketAddress.getBytes() != null && this.inode.get() >= 0L) {
            while (this.pendingAccepts.get() > 0) {
               try {
                  FileDescriptor tmpFd = new FileDescriptor();

                  try {
                     this.createSocket(tmpFd, AFSocketType.SOCK_STREAM);
                     ByteBuffer ab = this.socketAddress.getNativeAddressDirectBuffer();
                     NativeUnixSocket.connect(ab, ab.limit(), tmpFd, this.inode.get());
                  } catch (IOException e) {
                     return;
                  }

                  try {
                     NativeUnixSocket.shutdown(tmpFd, 2);
                  } catch (Exception var5) {
                  }

                  try {
                     NativeUnixSocket.close(tmpFd);
                  } catch (Exception var4) {
                  }
               } catch (RuntimeException var7) {
               }

               try {
                  Thread.sleep(5L);
               } catch (InterruptedException var3) {
               }
            }
         }
      }

      public static void access$200(AFSocketImpl.AFSocketStreamCore var0) throws SocketException {
         var0.incPendingAccepts();
      }

      public static void access$300(AFSocketImpl.AFSocketStreamCore var0) throws SocketException {
         var0.decPendingAccepts();
      }
   }
}
