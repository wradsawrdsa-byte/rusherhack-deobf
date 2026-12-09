package org.newsclub.net.unix;

import java.net.SocketAddress;
import java.net.SocketException;

public interface AFSocketAddressFromHostname<A extends AFSocketAddress> {
   SocketAddress addressFromHost(String var1, int var2) throws SocketException;

   default boolean isHostnameSupported(String host) {
      return host != null;
   }
}
