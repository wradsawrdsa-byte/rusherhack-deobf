package org.newsclub.net.unix;

public enum AFSocketType {
   SOCK_STREAM(1),
   SOCK_DGRAM(2),
   SOCK_RAW(3),
   SOCK_RDM(4),
   SOCK_SEQPACKET(5);

   private final int id;

   AFSocketType(int id) {
      this.id = id;
   }

   public int getId() {
      return this.id;
   }

   private static AFSocketType[] $values() {
      return new AFSocketType[]{SOCK_STREAM, SOCK_DGRAM, SOCK_RAW, SOCK_RDM, SOCK_SEQPACKET};
   }
}
