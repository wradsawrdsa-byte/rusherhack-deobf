package org.newsclub.net.unix;

import java.io.IOException;
import java.net.SocketAddress;

@FunctionalInterface
public interface SocketAddressFilter {
   SocketAddress apply(SocketAddress var1) throws IOException;
}
