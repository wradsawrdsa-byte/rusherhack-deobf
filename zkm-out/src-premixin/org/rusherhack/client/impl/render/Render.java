package org.rusherhack.client.impl.render;

import org.rusherhack.client.AutoCloseableImpl;

public final class Render extends AutoCloseableImpl {
   private static int[] field_0551;

   public static void member_02A8(int[] var0) {
      field_0551 = var0;
   }

   public static int[] Rusherhack$26() {
      return field_0551;
   }

   static {
      if (Rusherhack$26() != null) {
         member_02A8(new int[5]);
      }
   }
}
