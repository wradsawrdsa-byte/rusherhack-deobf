package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$65 implements IChunkProcessor$Processee {
   private static final Map d = new HashMap(13);

   @Override
   public boolean isActive() {
      String var3 = Ͱ.Շ();
      if (var3 == null || Ͱ.C_04A0 != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            return var10001;
         }

         if (var10001) {
            BlockListSetting$4 var4 = Ͱ.C_04A0.Module_E96276;
            boolean var10002 = ListSetting.isToggled();
            if (var3 == null) {
               return (boolean)var4;
            }

            if (var10002) {
               int var10004 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }
      }

      boolean var10003 = true;
      return false;
   }

   @Override
   public void process(class_1923 var1, boolean var2) {
      class_1923 var13 = var1;
      org.rusherhack.client.RusherhackImpl49.C_0234();
      Predicate var10003 = var0 -> {
         String var3 = Ͱ.Շ();
         boolean var10002 = ListSetting.contains(class_2680.method_26204());
         if (var3 != null) {
            label48:
            if (!var10002) {
               BooleanSetting var7 = Ͱ.C_04A0.ƚ;
               Boolean var10003x = (Boolean)Setting.getValue();
               BooleanSetting var10004 = Boolean.booleanValue();
               if (var3 != null) {
                  if (var10004 != false) {
                     boolean var10005 = class_2680.method_26204().equals(class_2246.field_9987);
                     if (var3 == null) {
                        return (boolean)var7;
                     }

                     if (var10005) {
                        break label48;
                     }
                  }

                  var10004 = Ͱ.C_04A0.ҍ;
                  Boolean var5 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var3 != null) {
                  if (var10004 != false) {
                     boolean var6 = class_2680.method_26204().equals(class_2246.field_10260);
                     if (var3 == null) {
                        return (boolean)var0;
                     }

                     if (var6) {
                        break label48;
                     }
                  }

                  var10004 = false;
                  boolean var10006 = true;
               }

               return (boolean)var10004;
            }

            var10002 = true;
            boolean var4 = true;
         }

         return var10002;
      };
      boolean var12 = var2;
      class_1923 var11 = var13;
      Consumer var9 = var2x -> lambda$process$3(var11, var12, (HashMap)var2x);
      Predicate var10 = var10003;
      org.rusherhack.client.GlobalsImpl5.scanChunk(var13, var10, var9);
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
