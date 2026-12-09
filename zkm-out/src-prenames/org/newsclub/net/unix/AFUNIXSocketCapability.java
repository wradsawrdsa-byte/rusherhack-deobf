package org.newsclub.net.unix;

@Deprecated
public enum AFUNIXSocketCapability {
   CAPABILITY_PEER_CREDENTIALS(0),
   CAPABILITY_ANCILLARY_MESSAGES(1),
   CAPABILITY_FILE_DESCRIPTORS(2),
   CAPABILITY_ABSTRACT_NAMESPACE(3),
   CAPABILITY_DATAGRAMS(4),
   CAPABILITY_NATIVE_SOCKETPAIR(5);

   private final int bitmask;

   AFUNIXSocketCapability(int bit) {
      this.bitmask = 1 << bit;
   }

   public int getBitmask() {
      return this.bitmask;
   }

   private static AFUNIXSocketCapability[] $values() {
      return new AFUNIXSocketCapability[]{
         CAPABILITY_PEER_CREDENTIALS,
         CAPABILITY_ANCILLARY_MESSAGES,
         CAPABILITY_FILE_DESCRIPTORS,
         CAPABILITY_ABSTRACT_NAMESPACE,
         CAPABILITY_DATAGRAMS,
         CAPABILITY_NATIVE_SOCKETPAIR
      };
   }
}
