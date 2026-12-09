package org.newsclub.net.unix;

import java.net.SocketAddress;
import java.util.function.Supplier;

final class SocketAddressUtil {
   private SocketAddressUtil() {
      throw new IllegalStateException("No instances");
   }

   static Supplier<AFUNIXSocketAddress> supplyAFUNIXSocketAddress(SocketAddress address) {
      return null;
   }
}
