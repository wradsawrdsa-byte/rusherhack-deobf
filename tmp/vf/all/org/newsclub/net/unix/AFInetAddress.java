package org.newsclub.net.unix;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;

class AFInetAddress {
   private static final byte[] SERIALIZED_INET_ADDRESS_START = new byte[]{
      -84,
      -19,
      0,
      5,
      115,
      114,
      0,
      20,
      106,
      97,
      118,
      97,
      46,
      110,
      101,
      116,
      46,
      73,
      110,
      101,
      116,
      65,
      100,
      100,
      114,
      101,
      115,
      115,
      45,
      -101,
      87,
      -81,
      -97,
      -29,
      -21,
      -37,
      3,
      0,
      3,
      73,
      0,
      7,
      97,
      100,
      100,
      114,
      101,
      115,
      115,
      73,
      0,
      6,
      102,
      97,
      109,
      105,
      108,
      121,
      76,
      0,
      8,
      104,
      111,
      115,
      116,
      78,
      97,
      109,
      101,
      116,
      0,
      18,
      76,
      106,
      97,
      118,
      97,
      47,
      108,
      97,
      110,
      103,
      47,
      79,
      98,
      106,
      101,
      99,
      116,
      59,
      120,
      112,
      127,
      0,
      0,
      -81,
      0,
      0,
      0,
      1,
      116,
      0
   };
   private static final char PREFIX = '[';
   private static final String MARKER_HEX_ENCODING = "%%";
   static final String INETADDR_SUFFIX = ".junixsocket";

   static final String createUnresolvedHostname(byte[] socketAddress, AFAddressFamily<?> af) {
      StringBuilder sb = new StringBuilder(1 + socketAddress.length + ".junixsocket".length() + 8);
      sb.append('[');

      try {
         sb.append(URLEncoder.encode(new String(socketAddress, StandardCharsets.ISO_8859_1), StandardCharsets.ISO_8859_1.toString()));
      } catch (UnsupportedEncodingException var6) {
         throw new IllegalStateException(var6);
      }

      sb.append('.');
      sb.append(af.getJuxString());
      sb.append(".junixsocket");
      String str = sb.toString();
      if (str.length() >= 64 && str.getBytes(StandardCharsets.UTF_8).length > 255) {
         sb.setLength(0);
         sb.append('[');
         sb.append("%%");
         int i = 0;

         for (int n = socketAddress.length; i < n; i++) {
            sb.append(String.format(Locale.ENGLISH, "%02x", socketAddress[i]));
         }

         sb.append('.');
         sb.append(af.getJuxString());
         sb.append(".junixsocket");
         return sb.toString();
      } else {
         return str;
      }
   }

   static final InetAddress wrapAddress(byte[] socketAddress, AFAddressFamily<?> af) {
      Objects.requireNonNull(af);
      if (socketAddress != null && socketAddress.length != 0) {
         byte[] bytes = createUnresolvedHostname(socketAddress, af).getBytes(StandardCharsets.UTF_8);
         if (bytes.length > 255) {
            throw new IllegalStateException("junixsocket address is too long to wrap as InetAddress");
         } else {
            byte[] serializedData = new byte[SERIALIZED_INET_ADDRESS_START.length + 1 + bytes.length + 1];
            System.arraycopy(SERIALIZED_INET_ADDRESS_START, 0, serializedData, 0, SERIALIZED_INET_ADDRESS_START.length);
            serializedData[SERIALIZED_INET_ADDRESS_START.length] = (byte)bytes.length;
            System.arraycopy(bytes, 0, serializedData, SERIALIZED_INET_ADDRESS_START.length + 1, bytes.length);
            serializedData[serializedData.length - 1] = 120;

            try {
               ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(serializedData));

               InetAddress var5;
               try {
                  var5 = (InetAddress)ois.readObject();
               } catch (Throwable var8) {
                  try {
                     ois.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }

                  throw var8;
               }

               ois.close();
               return var5;
            } catch (IOException | ClassNotFoundException var9) {
               throw new IllegalStateException(var9);
            }
         }
      } else {
         return null;
      }
   }

   static final byte[] unwrapAddress(InetAddress addr, AFAddressFamily<?> af) throws SocketException {
      Objects.requireNonNull(addr);
      if (!isSupportedAddress(addr, af)) {
         throw new SocketException("Unsupported address");
      } else {
         String hostname = addr.getHostName();

         try {
            return unwrapAddress(hostname, af);
         } catch (IllegalArgumentException var4) {
            throw (SocketException)new SocketException("Unsupported address").initCause(var4);
         }
      }
   }

   static final byte[] unwrapAddress(String hostname, AFAddressFamily<?> af) throws SocketException {
      Objects.requireNonNull(hostname);
      if (!hostname.endsWith(".junixsocket")) {
         throw new SocketException("Unsupported address");
      } else {
         int end = hostname.length() - ".junixsocket".length();
         int domDot = -1;

         for (int i = end - 1; i >= 0; i--) {
            char c = hostname.charAt(i);
            if (c == '.') {
               domDot = i;
               break;
            }
         }

         String juxString = hostname.substring(domDot + 1, end);
         if (AFAddressFamily.getAddressFamily(juxString) != af) {
            throw new SocketException("Incompatible address");
         } else {
            String encodedHostname = hostname.substring(1, domDot);
            if (!encodedHostname.startsWith("%%")) {
               try {
                  return URLDecoder.decode(encodedHostname, StandardCharsets.ISO_8859_1.toString()).getBytes(StandardCharsets.ISO_8859_1);
               } catch (UnsupportedEncodingException var13) {
                  throw new IllegalStateException(var13);
               }
            } else {
               int len = encodedHostname.length();
               if ((len & 1) == 1) {
                  throw new IllegalStateException("Length of hex-encoded wrapping must be even");
               } else {
                  byte[] unwrapped = new byte[(len - 2) / 2];
                  int ix = 2;
                  int n = encodedHostname.length();

                  for (int o = 0; ix < n; o++) {
                     int v = Integer.parseInt(encodedHostname.substring(ix, ix + 2), 16);
                     unwrapped[o] = (byte)(v & 0xFF);
                     ix += 2;
                  }

                  return unwrapped;
               }
            }
         }
      }
   }

   static boolean isSupportedAddress(InetAddress addr, AFAddressFamily<?> af) {
      if (addr instanceof Inet4Address && addr.isLoopbackAddress()) {
         String hostname = addr.getHostName();
         return hostname.endsWith(af.getJuxInetAddressSuffix());
      } else {
         return false;
      }
   }
}
