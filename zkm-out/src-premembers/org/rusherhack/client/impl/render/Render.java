package org.rusherhack.client.impl.render;

import org.rusherhack.client.AutoCloseableImpl;

public final class Render extends AutoCloseableImpl {
   private static int[] C_0551;

   public static void C_02A8(int[] var0) {
      C_0551 = var0;
   }

   public static int[] Rusherhack$26() {
      return C_0551;
   }

   static {
      if (Rusherhack$26() != null) {
         C_02A8(new int[5]);
      }
   }
}
