package org.newsclub.net.unix;

public enum AFSocketProtocol {
   DEFAULT(0);

   private final int id;

   AFSocketProtocol(int id) {
      this.id = id;
   }

   public int getId() {
      return this.id;
   }

   private static AFSocketProtocol[] $values() {
      return new AFSocketProtocol[]{DEFAULT};
   }
}
