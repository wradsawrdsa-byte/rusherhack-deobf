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
   static final AFSocketAddress INTERNAL_DUMMY_BIND = new SentinelSocketAddress(0);
   static final AFSocketAddress INTERNAL_DUMMY_CONNECT = new SentinelSocketAddress(1);
   static final AFSocketAddress INTERNAL_DUMMY_DONT_CONNECT = new SentinelSocketAddress(2);
   private static final int SOCKADDR_NATIVE_FAMILY_OFFSET = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrNativeFamilyOffset() : -1;
   private static final int SOCKADDR_NATIVE_DATA_OFFSET = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrNativeDataOffset() : -1;
   private static final int SOCKADDR_MAX_LEN = NativeUnixSocket.isLoaded() ? NativeUnixSocket.sockAddrLength(0) : 256;
   private static final Map<AFAddressFamily<?>, Map<Integer, Map<ByteBuffer, AFSocketAddress>>> ADDRESS_CACHE = new HashMap<>();
   static final ThreadLocal<ByteBuffer> SOCKETADDRESS_BUFFER_TL = new ThreadLocal<ByteBuffer>() {
      protected ByteBuffer initialValue() {
         return AFSocketAddress.newSockAddrDirectBuffer(AFSocketAddress.SOCKADDR_MAX_LEN);
      }
   };
   private final byte[] bytes;
   private InetAddress inetAddress = null;
   private transient ByteBuffer nativeAddress;
   private transient AFAddressFamily<?> addressFamily;

   protected AFSocketAddress(int port, byte[] socketAddress, ByteBuffer nativeAddress, AFAddressFamily<?> af) throws SocketException {
      super(AFInetAddress.createUnresolvedHostname(socketAddress, af), port >= 0 && port <= 65535 ? port : 0);
      if (socketAddress.length == 0) {
         throw new SocketException("Illegal address length: " + socketAddress.length);
      } else {
         this.nativeAddress = nativeAddress == null ? null : (ByteBuffer)((Buffer)nativeAddress.duplicate()).rewind();
         if (port < -1) {
            throw new IllegalArgumentException("port out of range");
         } else {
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
      }
   }

   AFSocketAddress(Class<SentinelSocketAddress> clazz, int port) {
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

   protected static final InetAddress getInetAddress(FileDescriptor fdesc, boolean peerName, AFAddressFamily<?> af) {
      if (!fdesc.valid()) {
         return null;
      } else {
         byte[] addr = NativeUnixSocket.sockname(af.getDomain(), fdesc, peerName);
         return addr == null ? null : AFInetAddress.wrapAddress(addr, af);
      }
   }

   @Nullable
   protected static final <A extends AFSocketAddress> A getSocketAddress(FileDescriptor fdesc, boolean peerName, int port, AFAddressFamily<A> af) {
      if (!fdesc.valid()) {
         return null;
      } else {
         byte[] addr = NativeUnixSocket.sockname(af.getDomain(), fdesc, peerName);
         if (addr == null) {
            return null;
         } else {
            try {
               return unwrap(AFInetAddress.wrapAddress(addr, af), port, af);
            } catch (SocketException var6) {
               throw new IllegalStateException(var6);
            }
         }
      }
   }

   static final AFSocketAddress preprocessSocketAddress(
      Class<? extends AFSocketAddress> supportedAddressClass, SocketAddress endpoint, AFSocketAddressFromHostname<?> afh
   ) throws SocketException {
      Objects.requireNonNull(endpoint);
      if (endpoint instanceof SentinelSocketAddress) {
         return (SentinelSocketAddress)endpoint;
      } else {
         if (!(endpoint instanceof AFSocketAddress) && afh != null && endpoint instanceof InetSocketAddress) {
            InetSocketAddress isa = (InetSocketAddress)endpoint;
            String hostname = isa.getHostString();
            if (afh.isHostnameSupported(hostname)) {
               try {
                  endpoint = afh.addressFromHost(hostname, isa.getPort());
               } catch (SocketException var6) {
                  throw var6;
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
   }

   protected final byte[] getBytes() {
      return this.bytes;
   }

   public final InetAddress wrapAddress() {
      return AFInetAddress.wrapAddress(this.bytes, this.getAddressFamily());
   }

   protected static final <A extends AFSocketAddress> A resolveAddress(byte[] socketAddress, int port, AFAddressFamily<A> af) throws SocketException {
      if (socketAddress.length == 0) {
         throw new SocketException("Address cannot be empty");
      } else {
         if (port == -1) {
            port = 0;
         }

         ByteBuffer direct = SOCKETADDRESS_BUFFER_TL.get();
         int limit = NativeUnixSocket.isLoaded() ? NativeUnixSocket.bytesToSockAddr(af.getDomain(), direct, socketAddress) : -1;
         if (limit == -1) {
            return af.getAddressConstructor().newAFSocketAddress(port, socketAddress, null);
         } else if (limit > SOCKADDR_MAX_LEN) {
            throw new IllegalStateException("Unexpected address length");
         } else {
            ((Buffer)direct).rewind();
            ((Buffer)direct).limit(limit);
            synchronized (AFSocketAddress.class) {
               Map<Integer, Map<ByteBuffer, AFSocketAddress>> mapPorts = ADDRESS_CACHE.get(af);
               A instance;
               Map<ByteBuffer, AFSocketAddress> map;
               if (mapPorts == null) {
                  instance = null;
                  Map<Integer, Map<ByteBuffer, AFSocketAddress>> var12 = new HashMap();
                  map = new HashMap<>();
                  var12.put(port, map);
                  ADDRESS_CACHE.put(af, var12);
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
      }
   }

   static final <A extends AFSocketAddress> A ofInternal(ByteBuffer socketAddressBuffer, AFAddressFamily<A> af) throws SocketException {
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

   protected final synchronized InetAddress getInetAddress(AFAddressFamily<?> af) {
      if (this.inetAddress == null) {
         this.inetAddress = AFInetAddress.wrapAddress(this.bytes, af);
      }

      return this.inetAddress;
   }

   protected final InetAddress getInetAddress() {
      return this.getInetAddress(this.getAddressFamily());
   }

   static final ByteBuffer newSockAddrDirectBuffer(int length) {
      return ByteBuffer.allocateDirect(length);
   }

   static final ByteBuffer newSockAddrKeyBuffer(int length) {
      return ByteBuffer.allocate(length);
   }

   @NonNull
   protected static final <A extends AFSocketAddress> A unwrap(InetAddress address, int port, AFAddressFamily<A> af) throws SocketException {
      Objects.requireNonNull(address);
      return resolveAddress(AFInetAddress.unwrapAddress(address, af), port, af);
   }

   @NonNull
   protected static final <A extends AFSocketAddress> A unwrap(String hostname, int port, AFAddressFamily<A> af) throws SocketException {
      Objects.requireNonNull(hostname);
      return resolveAddress(AFInetAddress.unwrapAddress(hostname, af), port, af);
   }

   static final int unwrapAddressDirectBufferInternal(ByteBuffer socketAddressBuffer, SocketAddress address) throws SocketException {
      if (!NativeUnixSocket.isLoaded()) {
         throw new SocketException("Unsupported operation; junixsocket native library is not loaded");
      } else {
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
   }

   final ByteBuffer getNativeAddressDirectBuffer() throws SocketException {
      ByteBuffer address = this.nativeAddress;
      if (address == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      } else {
         ByteBuffer direct = getNativeAddressDirectBuffer(address.limit());
         ((Buffer)address).position(0);
         direct.put(address);
         return direct;
      }
   }

   static final ByteBuffer getNativeAddressDirectBuffer(int limit) {
      ByteBuffer direct = SOCKETADDRESS_BUFFER_TL.get();
      ((Buffer)direct).position(0);
      ((Buffer)direct).limit(limit);
      return direct;
   }

   protected static final boolean isSupportedAddress(InetAddress addr, AFAddressFamily<?> af) {
      return AFInetAddress.isSupportedAddress(addr, af);
   }

   public final void writeNativeAddressTo(ByteBuffer buf) throws IOException {
      if (this.nativeAddress == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      } else {
         buf.put(this.nativeAddress);
      }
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

   public static AFSocketAddress of(URI u) throws SocketException {
      return of(u, -1);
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

   @Nullable
   public String toSocatAddressString(AFSocketType socketType, AFSocketProtocol socketProtocol) throws IOException {
      if (SOCKADDR_NATIVE_FAMILY_OFFSET == -1 || SOCKADDR_NATIVE_DATA_OFFSET == -1) {
         return null;
      } else if (this.nativeAddress == null) {
         throw (SocketException)new SocketException("Cannot access native address").initCause(NativeUnixSocket.unsupportedException());
      } else if (socketProtocol != null && socketProtocol.getId() != 0) {
         throw new IOException("Protocol not (yet) supported");
      } else {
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

   @FunctionalInterface
   protected interface AFSocketAddressConstructor<T extends AFSocketAddress> {
      @NonNull
      T newAFSocketAddress(int var1, byte[] var2, ByteBuffer var3) throws SocketException;
   }
}
