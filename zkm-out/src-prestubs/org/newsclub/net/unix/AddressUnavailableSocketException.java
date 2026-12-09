package org.newsclub.net.unix;

public class AddressUnavailableSocketException extends InvalidSocketException {
   private static final long serialVersionUID = 1L;

   public AddressUnavailableSocketException() {
   }

   public AddressUnavailableSocketException(String msg) {
      super(msg);
   }
}
