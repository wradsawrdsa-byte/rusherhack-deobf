package org.newsclub.net.unix;

import java.io.IOException;

public final class AFUNIXServerSocketChannel extends AFServerSocketChannel<AFUNIXSocketAddress> {
   public AFUNIXServerSocketChannel(AFUNIXServerSocket socket) {
      super(socket, AFUNIXSelectorProvider.getInstance());
   }

   public static AFUNIXServerSocketChannel open() throws IOException {
      return AFUNIXServerSocket.newInstance().getChannel();
   }

   public AFUNIXSocketChannel accept() throws IOException {
      return (AFUNIXSocketChannel)super.accept();
   }
}
