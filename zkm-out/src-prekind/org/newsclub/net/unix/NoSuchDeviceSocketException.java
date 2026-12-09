package org.newsclub.net.unix;

public class NoSuchDeviceSocketException extends InvalidSocketException {
   private static final long serialVersionUID = 1L;

   public NoSuchDeviceSocketException() {
   }

   public NoSuchDeviceSocketException(String msg) {
      super(msg);
   }
}
