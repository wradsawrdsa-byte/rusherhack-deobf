package org.newsclub.net.unix;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.eclipse.jdt.annotation.NonNull;
import org.eclipse.jdt.annotation.NonNullByDefault;

public final class AFTIPCSocketAddress extends AFSocketAddress {
   private static final long serialVersionUID = 1L;
   private static final Pattern PAT_TIPC_URI_HOST_AND_PORT = Pattern.compile(
      "^((?:(?:(?<scope>cluster|node|default|[0-9a-fx]+)\\-)?(?<type>service|service-range|socket)\\.)|(?<scope2>cluster|node|default|[0-9a-fx]+)\\-(?<type2>[0-9a-fx]+)\\.)?(?<a>[0-9a-fx]+)\\.(?<b>[0-9a-fx]+)(?:\\.(?<c>[0-9a-fx]+))?(?:\\:(?<javaPort>[0-9]+))?$"
   );
   public static final int TIPC_TOP_SRV = 1;
   public static final int TIPC_RESERVED_TYPES = 64;
   private static AFAddressFamily<AFTIPCSocketAddress> afTipc;

   private AFTIPCSocketAddress(int port, byte[] socketAddress, ByteBuffer nativeAddress) throws SocketException {
      super(port, socketAddress, nativeAddress, addressFamily());
   }

   public static AFTIPCSocketAddress ofService(AFTIPCSocketAddress.Scope scope, int type, int instance) throws SocketException {
      return ofService(scope, type, instance, 0);
   }

   public static AFTIPCSocketAddress ofService(int type, int instance) throws SocketException {
      return ofService(AFTIPCSocketAddress.Scope.SCOPE_CLUSTER, type, instance, 0);
   }

   public static AFTIPCSocketAddress ofService(AFTIPCSocketAddress.Scope scope, int type, int instance, int domain) throws SocketException {
      return ofService(0, scope, type, instance, domain);
   }

   public static AFTIPCSocketAddress ofService(int javaPort, AFTIPCSocketAddress.Scope scope, int type, int instance, int domain) throws SocketException {
      return resolveAddress(toBytes(AFTIPCSocketAddress.AddressType.SERVICE_ADDR, scope, type, instance, domain), javaPort, addressFamily());
   }

   public static AFTIPCSocketAddress ofServiceRange(AFTIPCSocketAddress.Scope scope, int type, int lower, int upper) throws SocketException {
      return ofServiceRange(0, scope, type, lower, upper);
   }

   public static AFTIPCSocketAddress ofServiceRange(int type, int lower, int upper) throws SocketException {
      return ofServiceRange(0, AFTIPCSocketAddress.Scope.SCOPE_CLUSTER, type, lower, upper);
   }

   public static AFTIPCSocketAddress ofServiceRange(int javaPort, AFTIPCSocketAddress.Scope scope, int type, int lower, int upper) throws SocketException {
      return resolveAddress(toBytes(AFTIPCSocketAddress.AddressType.SERVICE_RANGE, scope, type, lower, upper), javaPort, addressFamily());
   }

   public static AFTIPCSocketAddress ofSocket(int ref, int node) throws SocketException {
      return ofSocket(0, ref, node);
   }

   public static AFTIPCSocketAddress ofSocket(int javaPort, int ref, int node) throws SocketException {
      return resolveAddress(
         toBytes(AFTIPCSocketAddress.AddressType.SOCKET_ADDR, AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED, ref, node, 0), javaPort, addressFamily()
      );
   }

   public static AFTIPCSocketAddress ofTopologyService() throws SocketException {
      return resolveAddress(toBytes(AFTIPCSocketAddress.AddressType.SERVICE_ADDR, AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED, 1, 1, 0), 0, addressFamily());
   }

   private static int parseUnsignedInt(String var0) {
      return var0.startsWith("0x") ? Integer.parseUnsignedInt(var0.substring(2), 16) : Integer.parseUnsignedInt(var0);
   }

   public static AFTIPCSocketAddress unwrap(InetAddress address, int port) throws SocketException {
      return AFSocketAddress.unwrap(address, port, addressFamily());
   }

   public static AFTIPCSocketAddress unwrap(String hostname, int port) throws SocketException {
      return AFSocketAddress.unwrap(hostname, port, addressFamily());
   }

   public static AFTIPCSocketAddress unwrap(SocketAddress address) throws SocketException {
      Objects.requireNonNull(address);
      if (!isSupportedAddress(address)) {
         throw new SocketException("Unsupported address");
      } else {
         return (AFTIPCSocketAddress)address;
      }
   }

   public AFTIPCSocketAddress.Scope getScope() {
      byte[] bytes = this.getBytes();
      return bytes.length != 20 ? AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED : AFTIPCSocketAddress.Scope.ofValue(ByteBuffer.wrap(bytes, 4, 4).getInt());
   }

   public int getTIPCType() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(8);
   }

   public int getTIPCInstance() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(12);
   }

   public int getTIPCDomain() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(16);
   }

   public int getTIPCLower() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(8);
   }

   public int getTIPCUpper() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(12);
   }

   public int getTIPCRef() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(8);
   }

   public int getTIPCNodeHash() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(12);
   }

   @Override
   public String toString() {
      int port = this.getPort();
      byte[] bytes = this.getBytes();
      if (bytes.length != 20) {
         return this.getClass().getName() + "[" + (port == 0 ? "" : "port=" + port) + ";UNKNOWN]";
      }

      ByteBuffer bb = ByteBuffer.wrap(bytes);
      int typeId = bb.getInt();
      int scopeId = bb.getInt();
      int a = bb.getInt();
      int b = bb.getInt();
      int c = bb.getInt();
      AFTIPCSocketAddress.Scope scope = AFTIPCSocketAddress.Scope.ofValue((byte)scopeId);
      AFTIPCSocketAddress.AddressType type = AFTIPCSocketAddress.AddressType.ofValue(typeId);
      String typeString = AFTIPCSocketAddress.AddressType.access$000(type, scope, a, b, c);
      return this.getClass().getName() + "[" + (port == 0 ? "" : "port=" + port + ";") + typeString + "]";
   }

   @Override
   public boolean hasFilename() {
      return false;
   }

   @Override
   public File getFile() throws FileNotFoundException {
      throw new FileNotFoundException("no file");
   }

   public static boolean isSupportedAddress(InetAddress addr) {
      return AFSocketAddress.isSupportedAddress(addr, addressFamily());
   }

   public static boolean isSupportedAddress(SocketAddress addr) {
      return addr instanceof AFTIPCSocketAddress;
   }

   private static byte[] toBytes(AFTIPCSocketAddress.AddressType addrType, AFTIPCSocketAddress.Scope scope, int a, int b, int c) {
      ByteBuffer bb = ByteBuffer.allocate(20);
      bb.putInt(addrType.value());
      bb.putInt(scope.value());
      bb.putInt(a);
      bb.putInt(b);
      bb.putInt(c);
      return (byte[])((Buffer)bb).flip().array();
   }

   public static synchronized AFAddressFamily<AFTIPCSocketAddress> addressFamily() {
      if (afTipc == null) {
         afTipc = AFAddressFamily.registerAddressFamily("tipc", AFTIPCSocketAddress.class, new AFSocketAddressConfig<AFTIPCSocketAddress>() {
            public AFTIPCSocketAddress parseURI(URI u, int port) throws SocketException {
               return AFTIPCSocketAddress.of(u, port);
            }

            @Override
            public AFSocketAddress.AFSocketAddressConstructor<AFTIPCSocketAddress> addressConstructor() {
               return (x$0, x$1, x$2) -> new AFTIPCSocketAddress(x$0, x$1, x$2);
            }

            @Override
            public String selectorProviderClassname() {
               return "org.newsclub.net.unix.tipc.AFTIPCSelectorProvider";
            }

            @Override
            public Set<String> uriSchemes() {
               return new HashSet<>(Arrays.asList("tipc", "http+tipc", "https+tipc"));
            }
         });

         try {
            Class.forName("org.newsclub.net.unix.tipc.AFTIPCSelectorProvider");
         } catch (ClassNotFoundException var1) {
         }
      }

      return afTipc;
   }

   private String toTipcInt(int v) {
      return v < 0 ? "0x" + Integer.toUnsignedString(v, 16) : Integer.toUnsignedString(v);
   }

   public static AFTIPCSocketAddress of(URI uri) throws SocketException {
      return of(uri, -1);
   }

   public static AFTIPCSocketAddress of(URI uri, int overridePort) throws SocketException {
      switch (uri.getScheme()) {
         case "tipc":
         case "http+tipc":
         case "https+tipc":
            String host = uri.getHost();
            if (host == null) {
               host = uri.getAuthority();
               if (host != null) {
                  int at = host.indexOf(64);
                  if (at >= 0) {
                     host = host.substring(at + 1);
                  }
               }
            }

            if (host == null) {
               throw new SocketException("Cannot get hostname from URI: " + uri);
            } else {
               int port = overridePort != -1 ? overridePort : uri.getPort();
               if (port != -1) {
                  host = host + ":" + port;
               }

               try {
                  Matcher m = PAT_TIPC_URI_HOST_AND_PORT.matcher(host);
                  if (!m.matches()) {
                     throw new SocketException("Invalid TIPC URI: " + uri);
                  }

                  String typeStr = m.group("type");
                  String scopeStr = m.group("scope");
                  if (typeStr == null) {
                     typeStr = m.group("type2");
                     scopeStr = m.group("scope2");
                  }

                  String strA = m.group("a");
                  String strB = m.group("b");
                  String strC = m.group("c");
                  String javaPortStr = m.group("javaPort");
                  AFTIPCSocketAddress.AddressType addrType;
                  switch (typeStr == null ? "" : typeStr) {
                     case "service":
                        addrType = AFTIPCSocketAddress.AddressType.SERVICE_ADDR;
                        break;
                     case "service-range":
                        addrType = AFTIPCSocketAddress.AddressType.SERVICE_RANGE;
                        break;
                     case "socket":
                        addrType = AFTIPCSocketAddress.AddressType.SOCKET_ADDR;
                        break;
                     case "":
                        addrType = AFTIPCSocketAddress.AddressType.SERVICE_ADDR;
                        break;
                     default:
                        addrType = AFTIPCSocketAddress.AddressType.ofValue(parseUnsignedInt(typeStr));
                  }

                  AFTIPCSocketAddress.Scope scope;
                  switch (scopeStr == null ? "" : scopeStr) {
                     case "cluster":
                        scope = AFTIPCSocketAddress.Scope.SCOPE_CLUSTER;
                        break;
                     case "node":
                        scope = AFTIPCSocketAddress.Scope.SCOPE_NODE;
                        break;
                     case "default":
                        scope = AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED;
                        break;
                     case "":
                        if (addrType != AFTIPCSocketAddress.AddressType.SERVICE_ADDR && addrType != AFTIPCSocketAddress.AddressType.SERVICE_RANGE) {
                           scope = AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED;
                        } else {
                           scope = AFTIPCSocketAddress.Scope.SCOPE_CLUSTER;
                        }
                        break;
                     default:
                        scope = AFTIPCSocketAddress.Scope.ofValue(parseUnsignedInt(scopeStr));
                  }

                  int a = parseUnsignedInt(strA);
                  int b = parseUnsignedInt(strB);
                  int c;
                  if (strC != null && !strC.isEmpty()) {
                     c = parseUnsignedInt(strC);
                  } else if (addrType == AFTIPCSocketAddress.AddressType.SERVICE_RANGE) {
                     c = b;
                  } else {
                     c = 0;
                  }

                  int javaPort = javaPortStr != null && !javaPortStr.isEmpty() ? Integer.parseInt(javaPortStr) : port;
                  if (overridePort != -1) {
                     javaPort = overridePort;
                  }

                  return resolveAddress(toBytes(addrType, scope, a, b, c), javaPort, addressFamily());
               } catch (IllegalArgumentException e) {
                  throw (SocketException)new SocketException("Invalid TIPC URI: " + uri).initCause(e);
               }
            }
         default:
            throw new SocketException("Unsupported URI scheme: " + uri.getScheme());
      }
   }

   @Override
   public URI toURI(String scheme, URI template) throws IOException {
      switch (scheme) {
         case "tipc":
         case "http+tipc":
         case "https+tipc":
            byte[] bytes = this.getBytes();
            if (bytes.length != 20) {
               return super.toURI(scheme, template);
            }

            ByteBuffer bb = ByteBuffer.wrap(bytes);
            AFTIPCSocketAddress.AddressType addrType = AFTIPCSocketAddress.AddressType.ofValue(bb.getInt());
            AFTIPCSocketAddress.Scope scope = AFTIPCSocketAddress.Scope.ofValue(bb.getInt());
            StringBuilder sb = new StringBuilder();
            boolean haveScope = true;
            if (scope == AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED) {
               sb.append("default-");
            } else if (scope == AFTIPCSocketAddress.Scope.SCOPE_CLUSTER) {
               if (addrType != AFTIPCSocketAddress.AddressType.SERVICE_ADDR && addrType != AFTIPCSocketAddress.AddressType.SERVICE_RANGE) {
                  sb.append("cluster-");
               } else {
                  haveScope = false;
               }
            } else if (scope == AFTIPCSocketAddress.Scope.SCOPE_NODE) {
               sb.append("node-");
            } else {
               sb.append(this.toTipcInt(scope.value()));
               sb.append('-');
            }

            boolean addrTypeImplied = false;
            if (addrType == AFTIPCSocketAddress.AddressType.SERVICE_ADDR) {
               if (!haveScope) {
                  addrTypeImplied = true;
               } else {
                  sb.append("service");
               }
            } else if (addrType == AFTIPCSocketAddress.AddressType.SERVICE_RANGE) {
               sb.append("service-range");
            } else if (addrType == AFTIPCSocketAddress.AddressType.SOCKET_ADDR) {
               sb.append("socket");
            } else {
               sb.append(this.toTipcInt(addrType.value()));
            }

            if (!addrTypeImplied) {
               sb.append('.');
            }

            int a = bb.getInt();
            int b = bb.getInt();
            int c = bb.getInt();
            sb.append(this.toTipcInt(a));
            sb.append('.');
            sb.append(this.toTipcInt(b));
            if (c != 0) {
               sb.append('.');
               sb.append(this.toTipcInt(c));
            }

            return new HostAndPort(sb.toString(), this.getPort()).toURI(scheme, template);
         default:
            return super.toURI(scheme, template);
      }
   }

   public AFTIPCSocketAddress(int x0, byte[] x1, ByteBuffer x2, Object x3) throws SocketException {
      this(x0, x1, x2);
   }

   @NonNullByDefault
   public static final class AddressType extends NamedInteger {
      private static final long serialVersionUID = 1L;
      public static final AFTIPCSocketAddress.AddressType SERVICE_RANGE;
      public static final AFTIPCSocketAddress.AddressType SERVICE_ADDR;
      public static final AFTIPCSocketAddress.AddressType SOCKET_ADDR;
      private static final AFTIPCSocketAddress.@NonNull AddressType[] VALUES = init(
         new AFTIPCSocketAddress.AddressType[]{
            SERVICE_RANGE = new AFTIPCSocketAddress.AddressType(
               "SERVICE_RANGE", 1, (var0x, var1, var2) -> formatTIPCInt(var0x) + "@" + formatTIPCInt(var1) + "-" + formatTIPCInt(var2)
            ),
            SERVICE_ADDR = new AFTIPCSocketAddress.AddressType(
               "SERVICE_ADDR", 2, (var0x, var1, var2) -> formatTIPCInt(var0x) + "@" + formatTIPCInt(var1) + (var2 == 0 ? "" : ":" + formatTIPCInt(var2))
            ),
            SOCKET_ADDR = new AFTIPCSocketAddress.AddressType(
               "SOCKET_ADDR", 3, (var0x, var1, var2) -> formatTIPCInt(var0x) + "@" + formatTIPCInt(var1) + (var2 == 0 ? "" : ":" + formatTIPCInt(var2))
            )
         }
      );
      private final AFTIPCSocketAddress.AddressType.DebugStringProvider ds;

      private AddressType(int id) {
         super(id);
         this.ds = (var0, var1x, var2) -> ":" + Integer.toUnsignedString(var0) + ":" + Integer.toUnsignedString(var1x) + ":" + Integer.toUnsignedString(var2);
      }

      private AddressType(String name, int id, AFTIPCSocketAddress.AddressType.DebugStringProvider ds) {
         super(name, id);
         this.ds = ds;
      }

      public static AFTIPCSocketAddress.AddressType ofValue(int var0) {
         return ofValue(VALUES, AFTIPCSocketAddress.AddressType::new, var0);
      }

      public static String formatTIPCInt(int var0) {
         return String.format(Locale.ENGLISH, "0x%08x", var0 & 4294967295L);
      }

      private String toDebugString(AFTIPCSocketAddress.Scope scope, int a, int b, int c) {
         return this == SOCKET_ADDR && scope.equals(AFTIPCSocketAddress.Scope.SCOPE_NOT_SPECIFIED)
            ? this.name() + "(" + this.value() + ");" + this.ds.toDebugString(a, b, c)
            : this.name() + "(" + this.value() + ");" + scope + ":" + this.ds.toDebugString(a, b, c);
      }

      public static String access$000(AFTIPCSocketAddress.AddressType var0, AFTIPCSocketAddress.Scope var1, int var2, int var3, int var4) {
         return var0.toDebugString(var1, var2, var3, var4);
      }

      @FunctionalInterface
      public interface DebugStringProvider extends Serializable {
         String toDebugString(int var1, int var2, int var3);
      }
   }

   @NonNullByDefault
   public static final class Scope extends NamedInteger {
      private static final long serialVersionUID = 1L;
      public static final AFTIPCSocketAddress.Scope SCOPE_CLUSTER;
      public static final AFTIPCSocketAddress.Scope SCOPE_NODE;
      public static final AFTIPCSocketAddress.Scope SCOPE_NOT_SPECIFIED;
      private static final AFTIPCSocketAddress.@NonNull Scope[] VALUES = init(
         new AFTIPCSocketAddress.Scope[]{
            SCOPE_NOT_SPECIFIED = new AFTIPCSocketAddress.Scope("SCOPE_NOT_SPECIFIED", 0),
            SCOPE_CLUSTER = new AFTIPCSocketAddress.Scope("SCOPE_CLUSTER", 2),
            SCOPE_NODE = new AFTIPCSocketAddress.Scope("SCOPE_NODE", 3)
         }
      );

      private Scope(int id) {
         super(id);
      }

      private Scope(String name, int id) {
         super(name, id);
      }

      public static AFTIPCSocketAddress.Scope ofValue(int var0) {
         return ofValue(VALUES, AFTIPCSocketAddress.Scope::new, var0);
      }
   }
}
