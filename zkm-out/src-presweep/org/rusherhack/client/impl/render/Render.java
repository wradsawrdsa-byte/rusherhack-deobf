package org.rusherhack.client.impl.render;

import org.rusherhack.client.AutoCloseableImpl;

public final class Render extends AutoCloseableImpl {
   private static int[] Ց;

   public static void ʨ(int[] var0) {
      Ց = var0;
   }

   public static int[] Rusherhack$26() {
      return Ց;
   }

   static {
      if (Rusherhack$26() != null) {
         ʨ(new int[5]);
      }
   }
}
