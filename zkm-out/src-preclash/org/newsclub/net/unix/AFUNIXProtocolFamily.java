package org.newsclub.net.unix;

import java.net.ProtocolFamily;

public enum AFUNIXProtocolFamily implements ProtocolFamily {
   UNIX;

   private static AFUNIXProtocolFamily[] $values() {
      return new AFUNIXProtocolFamily[]{UNIX};
   }
}
