package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;

public final class TextHudElementImpl9 extends TextHudElement {
   private static final Map p = new HashMap(13);

   public TextHudElementImpl9() {
      super(Á.Ӿ("\n2*85."));
      HudElement.setDescription(EnchantReference.$("r7C0T,Eb\\'\\-C;\u00117B#V'\u0011-WbE*TbV#\\'"));
   }

   private long Rusherhack$45(long var1) {
      return var1 / 1024L / 1024L;
   }

   @Override
   public String getText() {
      Runtime.getRuntime();
      long var3 = Runtime.maxMemory();
      Runtime.getRuntime();
      long var5 = Runtime.totalMemory();
      Runtime.getRuntime();
      long var7 = Runtime.freeMemory();
      var5 -= var7;
      Á.Ӿ("ru3brgrwd#xbgt3\n\u0015");
      int var10006 = 1;
      Object[] var10004 = new Object[3];
      var10006 = true;
      var10006 = 3 & 4;
      int var10008 = 1;
      var10004[var10006] = var5 * 100L / var3;
      var10008 = 3 >> 1;
      ((Object[])(3 >> 1))[this] = (int)Rusherhack$45(var5);
      boolean var10009 = true;
      ((Object[])2)[this] = (Object)Rusherhack$45(var3);
      Object[] var13 = var10004;
      return String.format((String)var10004, var13);
   }

   private static String e(byte[] var0) {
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
