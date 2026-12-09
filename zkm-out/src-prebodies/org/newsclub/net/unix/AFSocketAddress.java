package org.newsclub.net.unix;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.eclipse.jdt.annotation.NonNull;
import org.eclipse.jdt.annotation.Nullable;

public abstract class AFSocketAddress extends InetSocketAddress {
   private static final long serialVersionUID = 1L;
   public static final AFSocketAddress INTERNAL_DUMMY_BIND = new SentinelSocketAddress(0);
   public static final AFSocketAddress INTERNAL_DUMMY_CONNECT = new SentinelSocketAddress(1);
   public static final AFSocketAddress INTERNAL_DUMMY_DONT_CONNECT = new SentinelSocketAddress(2);
   private static final int SOCKADDR_NATIVE_FAMILY_OFFSET = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrNativeFamilyOffset() : -1;
   private static final int SOCKADDR_NATIVE_DATA_OFFSET = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrNativeDataOffset() : -1;
   private static final int SOCKADDR_MAX_LEN = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrLength(0) : 256;
   private static final Map<AFAddressFamily<?>, Map<Integer, Map<ByteBuffer, AFSocketAddress>>> ADDRESS_CACHE = new HashMap<>();
   public static final ThreadLocal<ByteBuffer> SOCKETADDRESS_BUFFER_TL = new ThreadLocal<ByteBuffer>() {
      public ByteBuffer initialValue() {
         return AFSocketAddress.newSockAddrDirectBuffer(AFSocketAddress.access$000());
      }
   };
   private final byte[] bytes;
   private InetAddress inetAddress = null;
   private transient ByteBuffer nativeAddress;
   private transient AFAddressFamily<?> addressFamily;

   public AFSocketAddress(int port, byte[] socketAddress, ByteBuffer nativeAddress, AFAddressFamily<?> af) throws SocketException {
      super(AFInetAddress.createUnresolvedHostname(socketAddress, af), port >= 0 && port <= 65535 ? port : 0);
      if (socketAddress.length == 0) {
         throw new SocketException("Illegal address length: " + socketAddress.length);
      }

      this.nativeAddress = nativeAddress == null ? null : (ByteBuffer)((Buffer)nativeAddress.duplicate()).rewind();
      if (port < -1) {
         throw new IllegalArgumentException("port out of range");
      }

      if (port > 65535) {
         if (!NativeUnixSocket.isLoaded()) {
            throw (SocketException)new SocketException("Cannot set SocketAddress port - junixsocket JNI library is not available")
               .initCause(NativeUnixSocket.unsupportedException());
         }

         NativeUnixSocket.setPort1(this, port);
      }

      this.bytes = (byte[])socketAddress.clone();
      this.addressFamily = af;
   }

   public AFSocketAddress(Class<SentinelSocketAddress> clazz, int port) {
      super(InetAddress.getLoopbackAddress(), port);
      this.nativeAddress = null;
      this.bytes = new byte[0];
      this.addressFamily = null;
   }

   public abstract boolean hasFilename();

   public abstract File getFile() throws FileNotFoundException;

   public final AFAddressFamily<?> getAddressFamily() {
      return this.addressFamily;
   }

   public static final InetAddress getInetAddress(FileDescriptor fdesc, boolean peerName, AFAddressFamily<?> af) {
      if (!fdesc.valid()) {
         return null;
      }

      byte[] addr = NativeUnixSocket.sockname(af.getDomain(), fdesc, peerName);
      return addr == null ? null : AFInetAddress.wrapAddress(addr, af);
   }

   public static final <A extends AFSocketAddress> @Nullable A getSocketAddress(FileDescriptor fdesc, boolean peerName, int port, AFAddressFamily<A> af) {
      if (!fdesc.valid()) {
         return null;
      }

      byte[] addr = NativeUnixSocket.sockname(af.getDomain(), fdesc, peerName);
      if (addr == null) {
         return null;
      }

      try {
         return unwrap(AFInetAddress.wrapAddress(addr, af), port, af);
      } catch (SocketException e) {
         throw new IllegalStateException(e);
      }
   }

   public static final AFSocketAddress preprocessSocketAddress(
      Class<? extends AFSocketAddress> supportedAddressClass, SocketAddress endpoint, AFSocketAddressFromHostname<?> afh
   ) throws SocketException {
      Objects.requireNonNull(endpoint);
      if (endpoint instanceof SentinelSocketAddress) {
         return (SentinelSocketAddress)endpoint;
      }

      if (!(endpoint instanceof AFSocketAddress) && afh != null && endpoint instanceof InetSocketAddress) {
         InetSocketAddress isa = (InetSocketAddress)endpoint;
         String hostname = isa.getHostString();
         if (afh.isHostnameSupported(hostname)) {
            try {
               endpoint = afh.addressFromHost(hostname, isa.getPort());
            } catch (SocketException e) {
               throw e;
            }
         }
      }

      Objects.requireNonNull(endpoint);
      if (!supportedAddressClass.isAssignableFrom(endpoint.getClass())) {
         throw new IllegalArgumentException(
            "Can only connect to endpoints of type " + supportedAddressClass.getName() + ", got: " + endpoint.getClass() + ": " + endpoint
         );
      } else {
         return (AFSocketAddress)endpoint;
      }
   }

   public final byte[] getBytes() {
      return this.bytes;
   }

   public final InetAddress wrapAddress() {
      return AFInetAddress.wrapAddress(this.bytes, this.getAddressFamily());
   }

   public static final <A extends AFSocketAddress> A resolveAddress(byte[] socketAddress, int port, AFAddressFamily<A> af) throws SocketException {
      if (socketAddress.length == 0) {
         throw new SocketException("Address cannot be empty");
      }

      if (port == -1) {
         port = 0;
      }

      ByteBuffer direct = SOCKETADDRESS_BUFFER_TL.get();
      int limit = NativeUnixSocket.isLoaded() ? NativeUnixSocket.bytesToSockAddr(af.getDomain(), direct, socketAddress) : -1;
      if (limit == -1) {
         return af.getAddressConstructor().newAFSocketAddress(port, socketAddress, null);
      }

      if (limit > SOCKADDR_MAX_LEN) {
         throw new IllegalStateException("Unexpected address length");
      }

      ((Buffer)direct).rewind();
      ((Buffer)direct).limit(limit);
      synchronized (AFSocketAddress.class) {
         Map<Integer, Map<ByteBuffer, AFSocketAddress>> mapPorts = ADDRESS_CACHE.get(af);
         A instance;
         Map<ByteBuffer, AFSocketAddress> map;
         if (mapPorts == null) {
            instance = null;
            mapPorts = new HashMap<>();
            map = new HashMap<>();
            mapPorts.put(port, map);
            ADDRESS_CACHE.put(af, mapPorts);
         } else {
            map = mapPorts.get(port);
            if (map == null) {
               instance = null;
               map = new HashMap<>();
               mapPorts.put(port, map);
            } else {
               instance = (A)map.get(direct);
            }
         }

         if (instance == null) {
            ByteBuffer key = newSockAddrKeyBuffer(limit);
            key.put(direct);
            key = key.asReadOnlyBuffer();
            instance = af.getAddressConstructor().newAFSocketAddress(port, socketAddress, key);
            map.put(key, instance);
         }

         return instance;
      }
   }

   public static final <A extends AFSocketAddress> A ofInternal(ByteBuffer socketAddressBuffer, AFAddressFamily<A> af) throws SocketException {
      synchronized (AFSocketAddress.class) {
         Map<Integer, Map<ByteBuffer, AFSocketAddress>> mapPorts = ADDRESS_CACHE.get(af);
         if (mapPorts != null) {
            Map<ByteBuffer, AFSocketAddress> map = mapPorts.get(0);
            if (map != null) {
               A address = (A)map.get(((Buffer)socketAddressBuffer).rewind());
               if (address != null) {
                  return address;
               }
            }
         }

         if (!socketAddressBuffer.isDirect()) {
            ByteBuffer buf = getNativeAddressDirectBuffer(Math.min(socketAddressBuffer.limit(), SOCKADDR_MAX_LEN));
            buf.put(socketAddressBuffer);
            socketAddressBuffer = buf;
         }

         byte[] sockAddrToBytes = NativeUnixSocket.sockAddrToBytes(af.getDomain(), socketAddressBuffer);
         return sockAddrToBytes == null ? null : resolveAddress(sockAddrToBytes, 0, af);
      }
   }

   public final synchronized InetAddress getInetAddress(AFAddressFamily<?> af) {
      if (this.inetAddress == null) {
         this.inetAddress = AFInetAddress.wrapAddress(this.bytes, af);
      }

      return this.inetAddress;
   }

   public final InetAddress getInetAddress() {
      return this.getInetAddress(this.getAddressFamily());
   }

   public static final ByteBuffer newSockAddrDirectBuffer(int length) {
      return ByteBuffer.allocateDirect(length);
   }

   public static final ByteBuffer newSockAddrKeyBuffer(int length) {
      return ByteBuffer.allocate(length);
   }

   public static final <A extends AFSocketAddress> @NonNull A unwrap(InetAddress address, int port, AFAddressFamily<A> af) throws SocketException {
      Objects.requireNonNull(address);
      return resolveAddress(AFInetAddress.unwrapAddress(address, af), port, af);
   }

   public static final <A extends AFSocketAddress> @NonNull A unwrap(String hostname, int port, AFAddressFamily<A> af) throws SocketException {
      Objects.requireNonNull(hostname);
      return resolveAddress(AFInetAddress.unwrapAddress(hostname, af), port, af);
   }

   public static final int unwrapAddressDirectBufferInternal(ByteBuffer socketAddressBuffer, SocketAddress address) throws SocketException {
      if (!NativeUnixSocket.isLoaded()) {
         throw new SocketException("Unsupported operation; junixsocket native library is not loaded");
      }

      Objects.requireNonNull(address);
      if (!(address instanceof AFSocketAddress)) {
         Supplier<? extends AFSocketAddress> supp = AFUNIXSocketAddress.supportedAddressSupplier(address);
         address = supp == null ? null : supp.get();
         if (address == null) {
            throw new SocketException("Unsupported address");
         }
      }

      AFSocketAddress socketAddress = (AFSocketAddress)address;
      byte[] addr = socketAddress.getBytes();
      int domain = socketAddress.getAddressFamily().getDomain();
      int len = NativeUnixSocket.bytesToSockAddr(domain, socketAddressBuffer, addr);
      if (len == -1) {
         throw new SocketException("Unsupported domain");
      } else {
         return len;
      }
   }

   public final ByteBuffer getNativeAddressDirectBuffer() throws SocketException {
      ByteBuffer address = this.nativeAddress;
      if (address == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      }

      ByteBuffer direct = getNativeAddressDirectBuffer(address.limit());
      ((Buffer)address).position(0);
      direct.put(address);
      return direct;
   }

   public static final ByteBuffer getNativeAddressDirectBuffer(int limit) {
      ByteBuffer direct = SOCKETADDRESS_BUFFER_TL.get();
      ((Buffer)direct).position(0);
      ((Buffer)direct).limit(limit);
      return direct;
   }

   public static final boolean isSupportedAddress(InetAddress addr, AFAddressFamily<?> af) {
      return AFInetAddress.isSupportedAddress(addr, af);
   }

   public final void writeNativeAddressTo(ByteBuffer buf) throws IOException {
      if (this.nativeAddress == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      }

      buf.put(this.nativeAddress);
   }

   public AFSocket<?> newConnectedSocket() throws IOException {
      AFSocket<?> socket = this.getAddressFamily().newSocket();
      socket.connect(this);
      return socket;
   }

   public AFServerSocket<?> newBoundServerSocket() throws IOException {
      AFServerSocket<?> serverSocket = this.getAddressFamily().newServerSocket();
      serverSocket.bind(this);
      return serverSocket;
   }

   public AFServerSocket<?> newForceBoundServerSocket() throws IOException {
      AFServerSocket<?> serverSocket = this.getAddressFamily().newServerSocket();
      serverSocket.forceBindAddress(this).bind(this);
      return serverSocket;
   }

   public static AFSocketAddress of(URI var0) throws SocketException {
      return of(var0, -1);
   }

   public static AFSocketAddress of(URI u, int overridePort) throws SocketException {
      AFAddressFamily<?> af = AFAddressFamily.getAddressFamily(u);
      if (af == null) {
         throw new SocketException("Cannot resolve AFSocketAddress from URI scheme: " + u.getScheme());
      } else {
         return af.parseURI(u, overridePort);
      }
   }

   public URI toURI(String scheme, URI template) throws IOException {
      throw new IOException("Unsupported operation");
   }

   public @Nullable String toSocatAddressString(AFSocketType socketType, AFSocketProtocol socketProtocol) throws IOException {
      if (SOCKADDR_NATIVE_FAMILY_OFFSET == -1 || SOCKADDR_NATIVE_DATA_OFFSET == -1) {
         return null;
      }

      if (this.nativeAddress == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      }

      if (socketProtocol != null && socketProtocol.getId() != 0) {
         throw new IOException("Protocol not (yet) supported");
      }

      int family = this.nativeAddress.get(SOCKADDR_NATIVE_FAMILY_OFFSET) & 255;
      int type = socketType == null ? -1 : NativeUnixSocket.sockTypeToNative(socketType.getId());
      StringBuilder sb = new StringBuilder();
      sb.append(family);
      if (type != -1) {
         sb.append(':');
         sb.append(type);
      }

      if (socketProtocol != null) {
         sb.append(':');
         sb.append(socketProtocol.getId());
      }

      sb.append(":x");
      int n = this.nativeAddress.limit();

      while (n > 1 && this.nativeAddress.get(n - 1) == 0) {
         n--;
      }

      for (int pos = SOCKADDR_NATIVE_DATA_OFFSET; pos < n; pos++) {
         byte b = this.nativeAddress.get(pos);
         sb.append(String.format(Locale.ENGLISH, "%02x", b));
      }

      return sb.toString();
   }

   public boolean covers(AFSocketAddress other) {
      return this.equals(other);
   }

   private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
      in.defaultReadObject();
      this.addressFamily = Objects.requireNonNull(AFAddressFamily.getAddressFamily(in.readUTF()), "address family");
   }

   private void writeObject(ObjectOutputStream out) throws IOException {
      out.defaultWriteObject();
      out.writeUTF(this.addressFamily.getJuxString());
   }

   public static int access$000() {
      return SOCKADDR_MAX_LEN;
   }

   @FunctionalInterface
   public interface AFSocketAddressConstructor<T extends AFSocketAddress> {
      @NonNull T newAFSocketAddress(int var1, byte[] var2, ByteBuffer var3) throws SocketException;
   }
}
