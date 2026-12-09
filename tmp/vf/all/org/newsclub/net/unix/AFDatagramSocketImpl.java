package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.eclipse.jdt.annotation.Nullable;

public abstract class AFDatagramSocketImpl<A extends AFSocketAddress> extends DatagramSocketImplShim {
   private final AFSocketType socketType;
   private final AFSocketCore core;
   final AncillaryDataSupport ancillaryDataSupport = new AncillaryDataSupport();
   private final AtomicBoolean connected = new AtomicBoolean(false);
   private final AtomicBoolean bound = new AtomicBoolean(false);
   private final AtomicInteger socketTimeout = new AtomicInteger(0);
   private int remotePort = 0;
   private final AFAddressFamily<A> addressFamily;
   private AFSocketImplExtensions<A> implExtensions = null;

   protected AFDatagramSocketImpl(AFAddressFamily<A> addressFamily, FileDescriptor fd, AFSocketType socketType) throws IOException {
      this.addressFamily = addressFamily;
      this.socketType = socketType;
      this.core = new AFSocketCore(this, fd, this.ancillaryDataSupport, this.getAddressFamily(), true);
      this.fd = this.core.fd;
   }

   @Override
   protected final void create() throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Already closed");
      } else if (!this.fd.valid()) {
         try {
            NativeUnixSocket.createSocket(this.fd, this.getAddressFamily().getDomain(), this.socketType.getId());
         } catch (SocketException var2) {
            throw var2;
         } catch (IOException var3) {
            throw (SocketException)new SocketException(var3.getMessage()).initCause(var3);
         }
      }
   }

   @Override
   protected final void close() {
      this.core.runCleaner();
   }

   @Override
   protected final void connect(InetAddress address, int port) throws SocketException {
   }

   final void connect(AFSocketAddress socketAddress) throws IOException {
      if (socketAddress != AFSocketAddress.INTERNAL_DUMMY_CONNECT) {
         ByteBuffer ab = socketAddress.getNativeAddressDirectBuffer();
         NativeUnixSocket.connect(ab, ab.limit(), this.fd, -1L);
         this.remotePort = socketAddress.getPort();
      }
   }

   @Override
   protected final void disconnect() {
      try {
         NativeUnixSocket.disconnect(this.fd);
         this.connected.set(false);
         this.remotePort = 0;
      } catch (IOException var2) {
         StackTraceUtil.printStackTrace(var2);
      }
   }

   final AFSocketCore getCore() {
      return this.core;
   }

   @Override
   protected final FileDescriptor getFileDescriptor() {
      return this.core.fd;
   }

   final boolean isClosed() {
      return this.core.isClosed();
   }

   @Override
   protected final void bind(int lport, InetAddress laddr) throws SocketException {
   }

   final void bind(AFSocketAddress socketAddress) throws SocketException {
      if (socketAddress != AFSocketAddress.INTERNAL_DUMMY_BIND) {
         try {
            ByteBuffer ab;
            if (socketAddress == null) {
               ab = AFSocketAddress.getNativeAddressDirectBuffer(0);
            } else {
               ab = socketAddress.getNativeAddressDirectBuffer();
            }

            NativeUnixSocket.bind(ab, ab.limit(), this.fd, 16);
            if (socketAddress == null) {
               this.localPort = 0;
               this.bound.set(false);
            } else {
               this.localPort = socketAddress.getPort();
            }
         } catch (SocketException var3) {
            throw var3;
         } catch (IOException var4) {
            throw (SocketException)new SocketException(var4.getMessage()).initCause(var4);
         }
      }
   }

   @Override
   protected final void receive(DatagramPacket p) throws IOException {
      this.recv(p, 0);
   }

   private void recv(DatagramPacket p, int options) throws IOException {
      int len = p.getLength();
      FileDescriptor fdesc = this.core.validFdOrException();
      ByteBuffer datagramPacketBuffer = this.core.getThreadLocalDirectByteBuffer(len);
      len = Math.min(len, datagramPacketBuffer.capacity());
      options |= this.core.isBlocking() ? 0 : 4;
      ByteBuffer socketAddressBuffer = AFSocketAddress.SOCKETADDRESS_BUFFER_TL.get();
      int count = NativeUnixSocket.receive(
         fdesc, datagramPacketBuffer, 0, len, socketAddressBuffer, options, this.ancillaryDataSupport, this.socketTimeout.get()
      );
      if (count > len) {
         throw new IllegalStateException("count > len: " + count + " > " + len);
      } else if (count == -1) {
         throw new SocketTimeoutException();
      } else if (count < 0) {
         throw new IllegalStateException("count: " + count + " < 0");
      } else {
         ((Buffer)datagramPacketBuffer).limit(count);
         ((Buffer)datagramPacketBuffer).rewind();
         datagramPacketBuffer.get(p.getData(), p.getOffset(), count);
         p.setLength(count);
         A addr = AFSocketAddress.ofInternal(socketAddressBuffer, this.getAddressFamily());
         p.setAddress(addr == null ? null : addr.getInetAddress());
         p.setPort(this.remotePort);
      }
   }

   @Override
   protected final void send(DatagramPacket p) throws IOException {
      InetAddress addr = p.getAddress();
      ByteBuffer sendToBuf = null;
      int sendToBufLen = 0;
      if (addr != null) {
         byte[] addrBytes = AFInetAddress.unwrapAddress(addr, this.getAddressFamily());
         if (addrBytes != null) {
            sendToBuf = AFSocketAddress.SOCKETADDRESS_BUFFER_TL.get();
            sendToBufLen = NativeUnixSocket.bytesToSockAddr(this.getAddressFamily().getDomain(), sendToBuf, addrBytes);
            ((Buffer)sendToBuf).position(0);
            if (sendToBufLen == -1) {
               throw new SocketException("Unsupported domain");
            }
         }
      }

      FileDescriptor fdesc = this.core.validFdOrException();
      int len = p.getLength();
      ByteBuffer datagramPacketBuffer = this.core.getThreadLocalDirectByteBuffer(len);
      ((Buffer)datagramPacketBuffer).clear();
      datagramPacketBuffer.put(p.getData(), p.getOffset(), p.getLength());
      ((Buffer)datagramPacketBuffer).flip();
      NativeUnixSocket.send(fdesc, datagramPacketBuffer, 0, len, sendToBuf, sendToBufLen, 16, this.ancillaryDataSupport);
   }

   @Override
   protected final int peek(InetAddress i) throws IOException {
      throw new SocketException("Unsupported operation");
   }

   @Override
   protected final int peekData(DatagramPacket p) throws IOException {
      this.recv(p, 2);
      return 0;
   }

   @Deprecated
   @Override
   protected final byte getTTL() throws IOException {
      return (byte)(this.getTimeToLive() & 0xFF);
   }

   @Deprecated
   @Override
   protected final void setTTL(byte ttl) throws IOException {
   }

   @Override
   protected final int getTimeToLive() throws IOException {
      return 0;
   }

   @Override
   protected final void setTimeToLive(int ttl) throws IOException {
   }

   @Override
   protected final void join(InetAddress inetaddr) throws IOException {
      throw new SocketException("Unsupported");
   }

   @Override
   protected final void leave(InetAddress inetaddr) throws IOException {
      throw new SocketException("Unsupported");
   }

   @Override
   protected final void joinGroup(SocketAddress mcastaddr, NetworkInterface netIf) throws IOException {
      throw new SocketException("Unsupported");
   }

   @Override
   protected final void leaveGroup(SocketAddress mcastaddr, NetworkInterface netIf) throws IOException {
      throw new SocketException("Unsupported");
   }

   @Override
   public Object getOption(int optID) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else {
         FileDescriptor fdesc = this.core.validFdOrException();
         return AFSocketImpl.getOptionDefault(fdesc, optID, this.socketTimeout, this.getAddressFamily());
      }
   }

   @Override
   public void setOption(int optID, Object value) throws SocketException {
      if (this.isClosed()) {
         throw new SocketException("Socket is closed");
      } else {
         FileDescriptor fdesc = this.core.validFdOrException();
         AFSocketImpl.setOptionDefault(fdesc, optID, value, this.socketTimeout);
      }
   }

   final A receive(ByteBuffer dst) throws IOException {
      try {
         return (A)this.core.receive(dst);
      } catch (SocketClosedException var3) {
         throw (ClosedChannelException)new ClosedChannelException().initCause(var3);
      }
   }

   final int send(ByteBuffer src, SocketAddress target) throws IOException {
      try {
         return this.core.write(src, target, 0);
      } catch (SocketClosedException var4) {
         throw (ClosedChannelException)new ClosedChannelException().initCause(var4);
      }
   }

   final int read(ByteBuffer dst, ByteBuffer socketAddressBuffer) throws IOException {
      try {
         return this.core.read(dst, socketAddressBuffer, 0);
      } catch (SocketClosedException var4) {
         throw (ClosedChannelException)new ClosedChannelException().initCause(var4);
      }
   }

   final int write(ByteBuffer src) throws IOException {
      try {
         return this.core.write(src);
      } catch (SocketClosedException var3) {
         throw (ClosedChannelException)new ClosedChannelException().initCause(var3);
      }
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

   final void updatePorts(int local, int remote) {
      this.localPort = local;
      this.remotePort = remote;
   }

   @Nullable
   final A getLocalSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), false, this.localPort, this.getAddressFamily());
   }

   @Nullable
   final A getRemoteSocketAddress() {
      return AFSocketAddress.getSocketAddress(this.getFileDescriptor(), true, this.remotePort, this.getAddressFamily());
   }

   protected final AFAddressFamily<A> getAddressFamily() {
      return this.addressFamily;
   }

   protected final synchronized AFSocketImplExtensions<A> getImplExtensions() {
      if (this.implExtensions == null) {
         this.implExtensions = this.addressFamily.initImplExtensions(this.ancillaryDataSupport);
      }

      return this.implExtensions;
   }
}
