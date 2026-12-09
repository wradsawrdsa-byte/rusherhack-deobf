package org.newsclub.net.unix;

public class InvalidArgumentSocketException extends InvalidSocketException {
   private static final long serialVersionUID = 1L;

   public InvalidArgumentSocketException() {
   }

   public InvalidArgumentSocketException(String msg) {
      super(msg);
   }
}
