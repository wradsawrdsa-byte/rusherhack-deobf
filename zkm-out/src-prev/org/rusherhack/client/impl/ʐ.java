package org.rusherhack.client.impl;

import net.minecraft.class_1934;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.core.utils.Version;

public enum ʐ {
   CREATIVE,
   SURVIVAL,
   SPECTATOR,
   ADVENTURE;

   public final class_1934 gameType;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Version.$("+8*;1;9!");
      int var10003 = 3 & 4;
      int var10005 = 1;
      SURVIVAL = new ʐ(class_1934.field_9215);
      var10002 = Timer.$("\tj\u000fy\u001eq\u001c}");
      var10005 = 5 >> 2;
      CREATIVE = new ʐ(class_1934.field_9220);
      var10002 = Version.$(">((;9997?");
      boolean var4 = true;
      SPECTATOR = new ʐ(class_1934.field_9219);
      var10002 = Timer.$("y\u000en\u000fv\u001em\u0018}");
      var4 = true;
      ADVENTURE = new ʐ(class_1934.field_9216);
   }

   private static ʐ[] ҕ() {
      int var10002 = 1;
      ʐ[] var10000 = new ʐ[4];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = SURVIVAL;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = CREATIVE;
      boolean var3 = true;
      var10000[2] = SPECTATOR;
      var3 = true;
      var10000[3] = ADVENTURE;
      return var10000;
   }

   ʐ(class_1934 var3) {
      class_1934 var4 = var3;
      ʐ var5 = this;
      this(var1, var2);
      var5.gameType = var4;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
