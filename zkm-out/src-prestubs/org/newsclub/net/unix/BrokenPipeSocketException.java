package org.newsclub.net.unix;

import java.net.SocketException;

public final class BrokenPipeSocketException extends SocketException {
   private static final long serialVersionUID = 1L;

   public BrokenPipeSocketException() {
   }

   public BrokenPipeSocketException(String msg) {
      super(msg);
   }
}
