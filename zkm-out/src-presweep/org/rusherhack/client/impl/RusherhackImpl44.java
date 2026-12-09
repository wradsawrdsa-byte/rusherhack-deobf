package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl44 implements IRusherhack2 {
   public static IRusherhack2 C_02C1 = new RusherhackImpl44();
   private static Setting[] C_045C;

   static {
      Setting[] var10000 = new Setting[5];
      RenderImpl8(var10000);
   }

   public static void RenderImpl8(Setting[] var0) {
      C_045C = var0;
   }

   public static Setting[] ȯ() {
      return C_045C;
   }
}
