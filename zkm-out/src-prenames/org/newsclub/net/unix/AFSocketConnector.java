package org.newsclub.net.unix;

import java.io.IOException;

public interface AFSocketConnector<A extends AFSocketAddress, T extends AFSocketAddress> {
   AFSocket<? extends T> connect(A var1) throws IOException;
}
