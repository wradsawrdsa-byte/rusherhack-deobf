package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_642;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class TextHudElementImpl3 extends TextHudElement {
   private final BooleanSetting ArgImpl12;
   private static final Map p = new HashMap(13);

   @Override
   public String getText() {
      String[] var3;
      String var7;
      label41: {
         var3 = Ӟ.Ϸ();
         Object var10001 = class_310.method_1558();
         if (var3 == null) {
            if (var10001 == null) {
               var7 = Notification.$("\u000bJ6D4F(O9Z=Q");
               break label41;
            }

            var10001 = Globals.mc;
            class_310.method_1558();
         }

         var7 = ((class_642)var10001).field_3761;
      }

      String var5 = var7;
      if (var3 == null && String.contains(ItemReference.$("L"))) {
         Boolean var10003 = (Boolean)Setting.getValue();
         int var10004 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10004) {
               return var5;
            }

            var10004 = 3 & 4;
            boolean var10006 = true;
         }

         String var6 = String.substring((int)var5, String.lastIndexOf(Notification.$("\u0019")));
      }

      return var5;
   }

   public TextHudElementImpl3() {
      int var10000 = 3 & 5;
      super(ItemReference.$("a&"));
      String var10007 = Notification.$("\bL*W");
      int var10010 = 3 >> 1;
      this.ArgImpl12 = new BooleanSetting(var10007, Boolean.valueOf((3 >> 1 != 0)));
      HudElement.setDescription(ItemReference.$("|\u001eMVa&\b\u0017L\u0012Z\u0013[\u0005\b\u0019NV\\\u001eMV[\u0013Z\u0000M\u0004"));
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 3 ^ 3;
      boolean var10006 = true;
      var10002[var10004] = this.ArgImpl12;
      IFeatureConfigurable.registerSettings(var10002);
   }

   private static class_151 b(class_151 var0) {
      return var0;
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
