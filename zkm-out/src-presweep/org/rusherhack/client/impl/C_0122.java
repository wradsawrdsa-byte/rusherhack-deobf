package org.rusherhack.client.impl;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1531;
import net.minecraft.class_1674;
import net.minecraft.class_1676;
import net.minecraft.class_1678;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class C_0122 extends C_0207 {
   @Override
   public boolean f(class_1297 var1) {
      int[] var4;
      BooleanSetting var10001;
      var4 = Module_9862F5.ƒ();
      var6 = var1;
      var7 = this;
      var10001 = class_1297.method_5805();
      label61:
      if (var4 == null) {
         if (var10001 != false) {
            var10001 = var6 instanceof class_1531;
            if (var4 != null) {
               break label61;
            }

            if (var10001 != false) {
               var10001 = var7.Λ.Rusherhack$128;
               Boolean var10002 = (Boolean)Setting.getValue();
               boolean var10003 = Boolean.booleanValue();
               if (var4 != null) {
                  break label61;
               }

               if (var10003) {
                  int var10005 = 4 ^ 5;
                  return true ^ true;
               }
            }
         }

         var10001 = var6 instanceof class_1676;
      }

      if (var4 == null) {
         if (var10001 != false) {
            class_1676 var5;
            boolean var10 = (var5 = (class_1676)var6) instanceof class_1678;
            if (var4 != null) {
               return var10;
            }

            if (!var10) {
               boolean var11 = var5 instanceof class_1674;
               if (var4 != null) {
                  return var11;
               }

               if (!var11) {
                  int var8 = 3 ^ 3;
                  boolean var9 = true;
                  return (var8 != 0);
               }
            }
         }

         var10001 = var7.f(var6);
      }

      return (boolean)var10001;
   }

   public C_0122(Module_03EAC8 var1) {
      Module_03EAC8 var2 = var1;
      C_0122 var3 = this;
      var3.Λ = var2;
      super();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
