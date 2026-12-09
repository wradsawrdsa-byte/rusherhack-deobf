package org.newsclub.net.unix;

import java.io.IOException;

public final class AFUNIXSocketPair<T extends AFSomeSocket> extends AFSocketPair<T> {
   public AFUNIXSocketPair(T socket1, T socket2) {
      super(socket1, socket2);
   }

   public static AFUNIXSocketPair<AFUNIXSocketChannel> open() throws IOException {
      return AFUNIXSelectorProvider.provider().openSocketChannelPair();
   }

   public static AFUNIXSocketPair<AFUNIXDatagramChannel> openDatagram() throws IOException {
      return AFUNIXSelectorProvider.provider().openDatagramChannelPair();
   }
}
