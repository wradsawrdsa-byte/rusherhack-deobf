package org.rusherhack.client.impl;

import com.mojang.datafixers.util.Either;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.utils.StringUtils;

public final class TextHudElementImpl12 extends TextHudElement {
   private static final Map p = new HashMap(13);

   @Override
   public String getText() {
      class_638.method_23753(class_746.method_24515());
      class_6880.method_40229();
      Function var10004 = var0 -> {
         class_5321.method_29177();
         return class_2960.toString();
      };
      Function var7 = var0 -> "[unregistered " + var0 + "]";
      String var8 = (String)Either.map(var10004, var7);
      String[] var10005 = String.split(RusherhackImpl25.C_0121("="));
      int var10008 = 4 ^ 5;
      return StringUtils.toTitleCase(var10005[4 ^ 5]);
   }

   public TextHudElementImpl12() {
      super(RusherhackImpl25.C_0121("E<h8b"));
      HudElement.setDescription(BindManagerBase.$("\u0016\u0013'[ \u0012-\u0016'[6\u0013'[2\u0017#\u0002'\tb\u00121[!\u000e0\t'\u00156\u0017;[+\u0015"));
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
