package org.rusherhack.client.impl;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_8B4286 extends ToggleableModule {
   private final NumberSetting<Integer> Module_271E7A;
   public static Module_8B4286 ȓ;
   private final BooleanSetting ƈ;
   private static final Map e = new HashMap(13);

   public Module_8B4286() {
      super(DrawMode.$("GkmbjsWn`bPnib"), PlayerMessage.$(";$\u001ca\u001c)\ra\u001c(\u0005$H\"\u0004(\r/\u001cl\u001b(\f$"), ModuleCategory.WORLD);
      String var10004 = DrawMode.$("VbekHnbb");
      int var10005 = 2 & 5;
      boolean var10007 = true;
      this.ƈ = new BooleanSetting(var10004, Boolean.valueOf((var10005 != 0)));
      String var10003 = PlayerMessage.$("<(\u0005$");
      int var10006 = 1;
      Integer var1 = 6000;
      var10005 = 5 >> 3;
      var10007 = true;
      Integer var6 = var10005;
      boolean var10008 = true;
      (new NumberSetting<Integer>(var10003, var1, var6, 24000)).Module_271E7A = NumberSetting.setVisibility(() -> {
         String[] var3x = Ɛ.C_02B0();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      ȓ = this;
      boolean var2 = true;
      Setting[] var10002 = new Setting[2];
      boolean var3 = true;
      int var4 = 3 >> 2;
      var10006 = true;
      var10002[var4] = this.ƈ;
      var10006 = 4 ^ 5;
      var10002[4 ^ 5] = this.Module_271E7A;
      Module.registerSettings(var10002);
   }

   public long Render$24() {
      String[] var3 = Ɛ.C_02B0();
      Boolean var10001 = (Boolean)Setting.getValue();
      NumberSetting var10002 = Boolean.booleanValue();
      if (var3 != null) {
         if (var10002 != 0) {
            LocalTime var11 = LocalTime.MIDNIGHT;
            LocalTime var10 = LocalTime.now();
            Duration.between(var11, var10);
            long var4;
            long var12 = var4 = (Duration.getSeconds() * 1000L / 60L / 60L - 6000L) % 24000L;
            if (var3 != null) {
               if (var12 < 0L) {
                  var4 += 24000L;
               }

               var12 = var4;
            }

            return var12;
         }

         var10002 = this.Module_271E7A;
         Integer var10003 = (Integer)Setting.getValue();
         Integer.intValue();
      }

      return (long)var10002;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
