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
import org.eclipse.jdt.annotation.Nullable;

public abstract class AFSocketImpl<A extends AFSocketAddress> extends SocketImplShim {
   private static final int SHUT_RD = 0;
   private static final int SHUT_WR = 1;
   private static final int SHUT_RD_WR = 2;
   private static final int SHUTDOWN_RD_WR = 3;
   private final AFSocketImpl.AFSocketStreamCore core;
   final AncillaryDataSupport ancillaryDataSupport = new AncillaryDataSupport();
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

   protected AFSocketImpl(AFAddressFamily<A> addressFamily, FileDescriptor fdObj) {
      this.addressFamily = addressFamily;
      this.address = InetAddress.getLoopbackAddress();
      this.core = new AFSocketImpl.AFSocketStreamCore(this, fdObj, this.ancillaryDataSupport, addressFamily);
      this.fd = this.core.fd;
      this.in = this.newInputStream();
      this.out = this.newOutputStream();
   }

   protected final AFInputStream newInputStream() {
      return new AFSocketImpl.AFInputStreamImpl();
   }

   protected final AFOutputStream newOutputStream() {
      return new AFSocketImpl.AFOutputStreamImpl();
   }

   final FileDescriptor getFD() {
      return this.fd;
   }

   final boolean isConnected() {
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

   final boolean isBound() {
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

   final AFSocketCore getCore() {
      return this.core;
   }

   boolean isClosed() {
      return this.core.isClosed();
   }

   @Override
   protected final void accept(SocketImpl socket) throws IOException {
      this.accept0(socket);
   }

   final boolean accept0(SocketImpl socket) throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else if (!this.isBound()) {
         throw new SocketException("Socket is not bound");
      } else {
         AFSocketAddress socketAddress = this.core.socketAddress;
         AFSocketAddress boundSocketAddress = this.getLocalSocketAddress();
         if (boundSocketAddress != null) {
            socketAddress = boundSocketAddress;
            this.core.socketAddress = boundSocketAddress;
         }

         if (socketAddress == null) {
            throw new SocketException("Socket is not bound");
         } else {
            AFSocketImpl<A> si = (AFSocketImpl<A>)socket;
            this.core.incPendingAccepts();

            label273: {
               boolean e;
               try {
                  ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
                  SocketException caught = null;

                  try {
                     if (NativeUnixSocket.accept(ab, ab.limit(), fdesc, si.fd, this.core.inode.get(), this.socketTimeout.get())) {
                        break label273;
                     }

                     e = false;
                  } catch (SocketException var37) {
                     caught = var37;
                     break label273;
                  } finally {
                     if (this.isBound() && !this.isClosed()) {
                        if (caught != null) {
                           throw caught;
                        }
                     }

                     try {
                        NativeUnixSocket.shutdown(si.fd, 2);
                     } catch (Exception var36) {
                     }

                     try {
                        NativeUnixSocket.close(si.fd);
                     } catch (Exception var35) {
                     }

                     if (caught != null) {
                        throw caught;
                     }

                     throw new SocketClosedException("Socket is closed");
                  }
               } finally {
                  this.core.decPendingAccepts();
               }

               return e;
            }

            si.setSocketAddress(socketAddress);
            si.connected.set(true);
            return true;
         }
      }
   }

   final void setSocketAddress(AFSocketAddress socketAddress) {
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
   protected final int available() throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      return NativeUnixSocket.available(fdesc, this.core.getThreadLocalDirectByteBuffer(0));
   }

   final void bind(SocketAddress addr, int options) throws IOException {
      if (addr == null) {
         throw new IllegalArgumentException("Cannot bind to null address");
      } else if (!(addr instanceof AFSocketAddress)) {
         throw new SocketException("Cannot bind to this type of address: " + addr.getClass());
      } else {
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
   }

   @Override
   protected final void bind(InetAddress host, int port) throws IOException {
   }

   private void checkClose() throws IOException {
      if (this.closedInputStream && this.closedOutputStream) {
         this.close();
      }
   }

   @Override
   protected final void close() throws IOException {
      this.shutdown();
      this.core.runCleaner();
   }

   @Override
   protected final void connect(String host, int port) throws IOException {
      throw new SocketException("Cannot bind to this type of address: " + InetAddress.class);
   }

   @Override
   protected final void connect(InetAddress address, int port) throws IOException {
      throw new SocketException("Cannot bind to this type of address: " + InetAddress.class);
   }

   @Override
   protected final void connect(SocketAddress addr, int connectTimeout) throws IOException {
      this.connect0(addr, connectTimeout);
   }

   final boolean connect0(SocketAddress addr, int connectTimeout) throws IOException {
      if (addr == AFSocketAddress.INTERNAL_DUMMY_CONNECT) {
         this.connected.set(true);
         return true;
      } else if (addr == AFSocketAddress.INTERNAL_DUMMY_DONT_CONNECT) {
         return false;
      } else if (!(addr instanceof AFSocketAddress)) {
         throw new SocketException("Cannot connect to this type of address: " + addr.getClass());
      } else {
         AFSocketAddress socketAddress = (AFSocketAddress)addr;
         ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
         boolean success = false;
         boolean ignoreSpuriousTimeout = true;

         while (true) {
            try {
               success = NativeUnixSocket.connect(ab, ab.limit(), this.fd, -1L);
               break;
            } catch (SocketTimeoutException var9) {
               if (!ignoreSpuriousTimeout) {
                  throw var9;
               }

               Object o = this.getOption(4102);
               if (o instanceof Integer) {
                  if ((Integer)o != 0) {
                     throw var9;
                  }

                  ignoreSpuriousTimeout = false;
               } else {
                  if (o != null) {
                     throw var9;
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
   }

   @Override
   protected final void create(boolean stream) throws IOException {
      if (this.isClosed()) {
         throw new SocketException("Already closed");
      } else if (this.fd.valid()) {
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

   protected final AFInputStream getInputStream() throws IOException {
      if (!this.isConnected() && !this.isBound()) {
         throw new SocketClosedException("Not connected/not bound");
      } else {
         this.core.validFdOrException();
         return this.in;
      }
   }

   protected final AFOutputStream getOutputStream() throws IOException {
      if (!this.isClosed() && !this.isBound()) {
         throw new SocketClosedException("Not connected/not bound");
      } else {
         this.core.validFdOrException();
         return this.out;
      }
   }

   @Override
   protected final void listen(int backlog) throws IOException {
      FileDescriptor fdesc = this.core.validFdOrException();
      if (backlog <= 0) {
         backlog = 50;
      }

      NativeUnixSocket.listen(fdesc, backlog);
   }

   @Override
   protected final boolean supportsUrgentData() {
      return false;
   }

   @Override
   protected final void sendUrgentData(int data) throws IOException {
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
      } else {
         try {
            return (Integer)value;
         } catch (ClassCastException var2) {
            throw (SocketException)new SocketException("Unsupported value: " + value).initCause(var2);
         }
      }
   }

   private static int expectBoolean(Object value) throws SocketException {
      if (value == null) {
         throw (SocketException)new SocketException("Value must not be null").initCause(new NullPointerException());
      } else {
         try {
            return (Boolean)value ? 1 : 0;
         } catch (ClassCastException var2) {
            throw (SocketException)new SocketException("Unsupported value: " + value).initCause(var2);
         }
      }
   }

   @Override
   public Object getOption(int optID) throws SocketException {
      return this.getOption0(optID);
   }

   private Object getOption0(int optID) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else if (optID == 4) {
         return this.reuseAddr;
      } else {
         FileDescriptor fdesc = this.core.validFdOrException();
         return getOptionDefault(fdesc, optID, this.socketTimeout, this.addressFamily);
      }
   }

   static final Object getOptionDefault(FileDescriptor fdesc, int optID, AtomicInteger acceptTimeout, AFAddressFamily<?> af) throws SocketException {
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
               } catch (SocketException var5) {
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
      } catch (SocketException var6) {
         throw var6;
      } catch (Exception var7) {
         throw (SocketException)new SocketException("Could not get option").initCause(var7);
      }
   }

   @Override
   public void setOption(int optID, Object value) throws SocketException {
      this.setOption0(optID, value);
   }

   private void setOption0(int optID, Object value) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else if (optID == 4) {
         this.reuseAddr = expectBoolean(value) != 0;
      } else {
         FileDescriptor fdesc = this.core.validFdOrException();
         setOptionDefault(fdesc, optID, value, this.socketTimeout);
      }
   }

   protected final Object getOptionLenient(int optID) throws SocketException {
      try {
         return this.getOption0(optID);
      } catch (SocketException var3) {
         switch (optID) {
            case 1:
            case 8:
               return false;
            default:
               throw var3;
         }
      }
   }

   protected final void setOptionLenient(int optID, Object value) throws SocketException {
      try {
         this.setOption0(optID, value);
      } catch (SocketException var4) {
         switch (optID) {
            case 1:
               return;
            default:
               throw var4;
         }
      }
   }

   static final void setOptionDefault(FileDescriptor fdesc, int optID, Object value, AtomicInteger acceptTimeout) throws SocketException {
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
      } catch (SocketException var6) {
         throw var6;
      } catch (Exception var7) {
         throw (SocketException)new SocketException("Error while setting option").initCause(var7);
      }
   }

   protected final void shutdown() throws IOException {
      FileDescriptor fdesc = this.core.validFd();
      if (fdesc != null) {
         NativeUnixSocket.shutdown(fdesc, 2);
         this.shutdownState = 0;
      }
   }

   @Override
   protected final void shutdownInput() throws IOException {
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
   protected final void shutdownOutput() throws IOException {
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

   final int getAncillaryReceiveBufferSize() {
      return this.ancillaryDataSupport.getAncillaryReceiveBufferSize();
   }

   final void setAncillaryReceiveBufferSize(int size) {
      this.ancillaryDataSupport.setAncillaryReceiveBufferSize(size);
   }

   final void ensureAncillaryReceiveBufferSize(int minSize) {
      this.ancillaryDataSupport.ensureAncillaryReceiveBufferSize(minSize);
   }

   AncillaryDataSupport getAncillaryDataSupport() {
      return this.ancillaryDataSupport;
   }

   final SocketAddress receive(ByteBuffer dst) throws IOException {
      return this.core.receive(dst);
   }

   final int send(ByteBuffer src, SocketAddress target) throws IOException {
      return this.core.write(src, target, 0);
   }

   final int read(ByteBuffer dst, ByteBuffer socketAddressBuffer) throws IOException {
      return this.core.read(dst, socketAddressBuffer, 0);
   }

   final int write(ByteBuffer src) throws IOException {
      return this.core.write(src);
   }

   @Override
   protected final FileDescriptor getFileDescriptor() {
      return this.core.fd;
   }

   final void updatePorts(int local, int remote) {
      this.localport = local;
      if (remote >= 0) {
         this.port = remote;
      }
   }

   @Nullable
   final A getLocalSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), false, this.localport, this.addressFamily);
   }

   @Nullable
   final A getRemoteSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), true, this.port, this.addressFamily);
   }

   final int getLocalPort1() {
      return this.localport;
   }

   final int getRemotePort() {
      return this.port;
   }

   @Override
   protected final InetAddress getInetAddress() {
      A rsa = this.getRemoteSocketAddress();
      return rsa == null ? InetAddress.getLoopbackAddress() : rsa.getInetAddress();
   }

   final void createSocket(FileDescriptor fdTarget, AFSocketType type) throws IOException {
      NativeUnixSocket.createSocket(fdTarget, this.addressFamily.getDomain(), type.getId());
   }

   final AFAddressFamily<A> getAddressFamily() {
      return this.addressFamily;
   }

   @Override
   protected <T> void setOption(SocketOption<T> name, T value) throws IOException {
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
   protected <T> T getOption(SocketOption<T> name) throws IOException {
      if (name instanceof AFSocketOption) {
         return this.getCore().getOption((AFSocketOption<T>)name);
      } else {
         Integer optionId = SocketOptionsMapper.resolve(name);
         return (T)(optionId == null ? super.getOption(name) : this.getOption(optionId));
      }
   }

   @Override
   protected Set<SocketOption<?>> supportedOptions() {
      return SocketOptionsMapper.SUPPORTED_SOCKET_OPTIONS;
   }

   protected final synchronized AFSocketImplExtensions<A> getImplExtensions() {
      if (this.implExtensions == null) {
         this.implExtensions = this.addressFamily.initImplExtensions(this.ancillaryDataSupport);
      }

      return this.implExtensions;
   }

   private final class AFInputStreamImpl extends AFInputStream {
      private volatile boolean streamClosed = false;
      private final AtomicBoolean eofReached = new AtomicBoolean(false);
      private final int opt = AFSocketImpl.this.core.isBlocking() ? 0 : 4;

      private AFInputStreamImpl() {
      }

      @Override
      public int read(byte[] buf, int off, int len) throws IOException {
         if (this.streamClosed) {
            throw new SocketClosedException("This InputStream has already been closed.");
         } else if (this.eofReached.get()) {
            return -1;
         } else {
            FileDescriptor fdesc = AFSocketImpl.this.core.validFdOrException();
            if (len == 0) {
               return 0;
            } else if (off >= 0 && len >= 0 && len <= buf.length - off) {
               try {
                  return NativeUnixSocket.read(fdesc, buf, off, len, this.opt, AFSocketImpl.this.ancillaryDataSupport, AFSocketImpl.this.socketTimeout.get());
               } catch (EOFException var6) {
                  this.eofReached.set(true);
                  throw var6;
               }
            } else {
               throw new IndexOutOfBoundsException();
            }
         }
      }

      @Override
      public int read() throws IOException {
         FileDescriptor fdesc = AFSocketImpl.this.core.validFdOrException();
         if (this.eofReached.get()) {
            return -1;
         } else {
            int byteRead = NativeUnixSocket.read(fdesc, null, 0, 1, this.opt, AFSocketImpl.this.ancillaryDataSupport, AFSocketImpl.this.socketTimeout.get());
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
         FileDescriptor fdesc = AFSocketImpl.this.core.validFd();
         if (fdesc != null) {
            NativeUnixSocket.shutdown(fdesc, 0);
         }

         AFSocketImpl.this.closedInputStream = true;
         AFSocketImpl.this.checkClose();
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
   }

   private final class AFOutputStreamImpl extends AFOutputStream {
      private volatile boolean streamClosed = false;
      private final int opt = AFSocketImpl.this.core.isBlocking() ? 0 : 4;

      private AFOutputStreamImpl() {
      }

      @Override
      public void write(int oneByte) throws IOException {
         FileDescriptor fdesc = AFSocketImpl.this.core.validFdOrException();

         int written;
         do {
            written = NativeUnixSocket.write(fdesc, null, oneByte, 1, this.opt, AFSocketImpl.this.ancillaryDataSupport);
         } while (written == 0 && AFSocketImpl.checkWriteInterruptedException(0));
      }

      @Override
      public void write(byte[] buf, int off, int len) throws IOException {
         if (this.streamClosed) {
            throw new SocketException("This OutputStream has already been closed.");
         } else if (len >= 0 && off >= 0 && len <= buf.length - off) {
            FileDescriptor fdesc = AFSocketImpl.this.core.validFdOrException();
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
               } while (len > 0 && AFSocketImpl.checkWriteInterruptedException(writtenTotal));
            }
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public synchronized void close() throws IOException {
         if (!this.streamClosed) {
            this.streamClosed = true;
            FileDescriptor fdesc = AFSocketImpl.this.core.validFd();
            if (fdesc != null) {
               NativeUnixSocket.shutdown(fdesc, 1);
            }

            AFSocketImpl.this.closedOutputStream = true;
            AFSocketImpl.this.checkClose();
         }
      }

      @Override
      public FileDescriptor getFileDescriptor() throws IOException {
         return AFSocketImpl.this.getFD();
      }
   }

   static final class AFSocketStreamCore extends AFSocketCore {
      private final AtomicInteger pendingAccepts = new AtomicInteger(0);

      AFSocketStreamCore(AFSocketImpl<?> observed, FileDescriptor fd, AncillaryDataSupport ancillaryDataSupport, AFAddressFamily<?> af) {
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

      void createSocket(FileDescriptor fdTarget, AFSocketType type) throws IOException {
         NativeUnixSocket.createSocket(fdTarget, this.addressFamily().getDomain(), type.getId());
      }

      @Override
      protected void unblockAccepts() {
         if (this.socketAddress != null && this.socketAddress.getBytes() != null && this.inode.get() >= 0L) {
            while (this.pendingAccepts.get() > 0) {
               try {
                  FileDescriptor tmpFd = new FileDescriptor();

                  try {
                     this.createSocket(tmpFd, AFSocketType.SOCK_STREAM);
                     ByteBuffer ab = this.socketAddress.getNativeAddressDirectBuffer();
                     NativeUnixSocket.connect(ab, ab.limit(), tmpFd, this.inode.get());
                  } catch (IOException var6) {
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
   }
}
