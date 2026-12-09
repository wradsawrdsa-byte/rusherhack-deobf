package org.rusherhack.client.impl.render;

import org.rusherhack.client.ț;

public final class ɾ extends ț {
   private static int[] Ց;

   public static void ʨ(int[] var0) {
      Ց = var0;
   }

   public static int[] ư() {
      return Ց;
   }

   static {
      if (ư() != null) {
         ʨ(new int[5]);
      }
   }
}
