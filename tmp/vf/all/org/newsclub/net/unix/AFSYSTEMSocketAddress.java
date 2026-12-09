package org.newsclub.net.unix;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.eclipse.jdt.annotation.NonNull;
import org.eclipse.jdt.annotation.NonNullByDefault;

public final class AFSYSTEMSocketAddress extends AFSocketAddress {
   private static final long serialVersionUID = 1L;
   private static AFAddressFamily<AFSYSTEMSocketAddress> afSystem;
   private static final String SELECTOR_PROVIDER_CLASS = "org.newsclub.net.unix.darwin.system.AFSYSTEMSelectorProvider";

   private AFSYSTEMSocketAddress(int port, byte[] socketAddress, ByteBuffer nativeAddress) throws SocketException {
      super(port, socketAddress, nativeAddress, addressFamily());
   }

   public static AFSYSTEMSocketAddress ofSysAddrIdUnit(int javaPort, AFSYSTEMSocketAddress.SysAddr sysAddr, int id, int unit) throws SocketException {
      return resolveAddress(toBytes(sysAddr, id, unit), javaPort, addressFamily());
   }

   public static AFSYSTEMSocketAddress ofSysAddrIdUnit(AFSYSTEMSocketAddress.SysAddr sysAddr, int id, int unit) throws SocketException {
      return ofSysAddrIdUnit(0, sysAddr, id, unit);
   }

   public static AFSYSTEMSocketAddress unwrap(InetAddress address, int port) throws SocketException {
      return AFSocketAddress.unwrap(address, port, addressFamily());
   }

   public static AFSYSTEMSocketAddress unwrap(String hostname, int port) throws SocketException {
      return AFSocketAddress.unwrap(hostname, port, addressFamily());
   }

   public static AFSYSTEMSocketAddress unwrap(SocketAddress address) throws SocketException {
      Objects.requireNonNull(address);
      if (!isSupportedAddress(address)) {
         throw new SocketException("Unsupported address");
      } else {
         return (AFSYSTEMSocketAddress)address;
      }
   }

   @Override
   public String toString() {
      int port = this.getPort();
      byte[] bytes = this.getBytes();
      if (bytes.length != 32) {
         return this.getClass().getName() + "[" + (port == 0 ? "" : "port=" + port) + ";UNKNOWN]";
      } else {
         ByteBuffer bb = ByteBuffer.wrap(bytes);
         AFSYSTEMSocketAddress.SysAddr sysAddr = AFSYSTEMSocketAddress.SysAddr.ofValue(bb.getInt());
         int id = bb.getInt();
         int unit = bb.getInt();
         return this.getClass().getName() + "[" + (port == 0 ? "" : "port=" + port + ";") + sysAddr + ";id=" + id + ";unit=" + unit + "]";
      }
   }

   @NonNull
   public AFSYSTEMSocketAddress.SysAddr getSysAddr() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return AFSYSTEMSocketAddress.SysAddr.ofValue(bb.getInt(0));
   }

   public int getId() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(4);
   }

   public int getUnit() {
      ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
      return bb.getInt(8);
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
      return addr instanceof AFSYSTEMSocketAddress;
   }

   private static byte[] toBytes(AFSYSTEMSocketAddress.SysAddr sysAddr, int id, int unit) {
      ByteBuffer bb = ByteBuffer.allocate(32);
      bb.putInt(sysAddr.value());
      bb.putInt(id);
      bb.putInt(unit);
      bb.putInt(0);
      bb.putInt(0);
      bb.putInt(0);
      bb.putInt(0);
      bb.putInt(0);
      return (byte[])((Buffer)bb).flip().array();
   }

   public static synchronized AFAddressFamily<AFSYSTEMSocketAddress> addressFamily() {
      if (afSystem == null) {
         afSystem = AFAddressFamily.registerAddressFamily("system", AFSYSTEMSocketAddress.class, new AFSocketAddressConfig<AFSYSTEMSocketAddress>() {
            protected AFSYSTEMSocketAddress parseURI(URI u, int port) throws SocketException {
               return AFSYSTEMSocketAddress.of(u, port);
            }

            @Override
            protected AFSocketAddress.AFSocketAddressConstructor<AFSYSTEMSocketAddress> addressConstructor() {
               return (x$0, x$1, x$2) -> new AFSYSTEMSocketAddress(x$0, x$1, x$2);
            }

            @Override
            protected String selectorProviderClassname() {
               return "org.newsclub.net.unix.darwin.system.AFSYSTEMSelectorProvider";
            }

            @Override
            protected Set<String> uriSchemes() {
               return new HashSet<>(Arrays.asList("afsystem"));
            }
         });

         try {
            Class.forName("org.newsclub.net.unix.darwin.system.AFSYSTEMSelectorProvider");
         } catch (ClassNotFoundException var1) {
         }
      }

      return afSystem;
   }

   public static AFSYSTEMSocketAddress of(URI uri) throws SocketException {
      return of(uri, -1);
   }

   public static AFSYSTEMSocketAddress of(URI uri, int overridePort) throws SocketException {
      String host = uri.getScheme();
      byte bb = -1;
      switch (host.hashCode()) {
         case 992611988:
            if (host.equals("afsystem")) {
               bb = 0;
            }
         default:
            switch (bb) {
               case 0:
                  if ((host = uri.getHost()) == null || host.isEmpty()) {
                     String ssp = uri.getSchemeSpecificPart();
                     if (ssp == null || !ssp.startsWith("//")) {
                        throw new SocketException("Unsupported URI: " + uri);
                     }

                     String var13 = ssp.substring(2);
                     int i = var13.indexOf(47);
                     host = i == -1 ? var13 : var13.substring(0, i);
                     if (host.isEmpty()) {
                        throw new SocketException("Unsupported URI: " + uri);
                     }
                  }

                  ByteBuffer bbx = ByteBuffer.allocate(32);

                  for (String p : host.split("\\.")) {
                     int v;
                     try {
                        v = Integer.parseUnsignedInt(p);
                     } catch (NumberFormatException var10) {
                        throw (SocketException)new SocketException("Unsupported URI: " + uri).initCause(var10);
                     }

                     bbx.putInt(v);
                  }

                  ((Buffer)bbx).flip();
                  if (bbx.remaining() > 32) {
                     throw new SocketException("Unsupported URI: " + uri);
                  } else {
                     AFSYSTEMSocketAddress.SysAddr.ofValue(bbx.getInt());
                     bbx.getInt();
                     bbx.getInt();

                     while (bbx.remaining() > 0) {
                        if (bbx.getInt() != 0) {
                           throw new SocketException("Unsupported URI: " + uri);
                        }
                     }

                     return resolveAddress(bbx.array(), uri.getPort(), addressFamily());
                  }
               default:
                  throw new SocketException("Unsupported URI scheme: " + uri.getScheme());
            }
      }
   }

   @Override
   public URI toURI(String scheme, URI template) throws IOException {
      byte sb = -1;
      switch (scheme.hashCode()) {
         case 992611988:
            if (scheme.equals("afsystem")) {
               sb = 0;
            }
         default:
            switch (sb) {
               case 0:
                  ByteBuffer bb = ByteBuffer.wrap(this.getBytes());
                  StringBuilder sbx = new StringBuilder();

                  while (bb.remaining() > 0) {
                     sbx.append(Integer.toUnsignedString(bb.getInt()));
                     if (bb.remaining() > 0) {
                        sbx.append('.');
                     }
                  }

                  return new HostAndPort(sbx.toString(), this.getPort()).toURI(scheme, template);
               default:
                  return super.toURI(scheme, template);
            }
      }
   }

   @NonNullByDefault
   public static final class SysAddr extends NamedInteger {
      private static final long serialVersionUID = 1L;
      public static final AFSYSTEMSocketAddress.SysAddr AF_SYS_CONTROL;
      private static final AFSYSTEMSocketAddress.SysAddr[] VALUES = init(
         new AFSYSTEMSocketAddress.SysAddr[]{AF_SYS_CONTROL = new AFSYSTEMSocketAddress.SysAddr("AF_SYS_CONTROL", 2)}
      );

      private SysAddr(int id) {
         super(id);
      }

      private SysAddr(String name, int id) {
         super(name, id);
      }

      public static AFSYSTEMSocketAddress.SysAddr ofValue(int v) {
         return ofValue(VALUES, AFSYSTEMSocketAddress.SysAddr::new, v);
      }
   }
}
