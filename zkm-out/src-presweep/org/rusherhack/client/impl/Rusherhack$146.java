package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$146 extends Ə {
   private static final Map h = new HashMap(13);

   public Rusherhack$146(BindManagerBaseImpl var1) {
      BindManagerBaseImpl var2 = var1;
      Rusherhack$146 var3 = this;
      this(var2);
   }

   @Override
   public boolean C_01D6(String var1) {
      Setting[] var4 = BindManagerBaseImpl.і();
      String var5 = var1;
      String.toLowerCase();
      boolean var10002 = String.startsWith("feature_module_toggle_");
      if (var4 != null) {
         if (!var10002) {
            String.toLowerCase();
            boolean var10004 = String.startsWith("macro_");
            if (var4 == null) {
               return (boolean)var5;
            }

            if (!var10004) {
               int var10006 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         var10002 = false;
         boolean var6 = true;
      }

      return var10002;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
