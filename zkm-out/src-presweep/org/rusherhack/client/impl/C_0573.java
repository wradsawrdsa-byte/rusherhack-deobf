package org.rusherhack.client.impl;

import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1701;
import net.minecraft.class_2561;
import net.minecraft.class_7260;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.core.setting.Setting;

public final class C_0573 extends C_0207 {
   public C_0573(Module_20654F var1, String var2, String var3) {
      String var4 = var3;
      C_0573 var5 = this;
      var5.RusherhackImpl12 = var1;
      this(var2, var4);
   }

   @Override
   public boolean f(class_1297 var1) {
      int[] var4;
      Object var9;
      var4 = Module_9862F5.ƒ();
      var6 = var1;
      var7 = this;
      var9 = var6 instanceof class_1701;
      label107:
      if (var4 == null) {
         if (var9 != 0) {
            var9 = var7.RusherhackImpl12.Ҝ;
            Boolean var10001 = (Boolean)Setting.getValue();
            boolean var10002 = Boolean.booleanValue();
            if (var4 != null) {
               break label107;
            }

            if (var10002) {
               int var10004 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var9 = var6 instanceof class_7260;
      }

      label100:
      if (var4 == null) {
         if (var9 != 0) {
            var9 = var7.RusherhackImpl12.Ѭ;
            Boolean var10 = (Boolean)Setting.getValue();
            boolean var13 = Boolean.booleanValue();
            if (var4 != null) {
               break label100;
            }

            if (var13) {
               int var16 = 3 & 5;
               return true & true;
            }
         }

         var9 = var6 instanceof class_1657;
      }

      label93:
      if (var4 == null) {
         if (var9 != 0) {
            class_1657 var5 = (class_1657)var6;
            var9 = Globals.mc.field_1724;
            boolean var11 = class_746.equals(var5);
            if (var4 != null) {
               break label93;
            }

            if (!var11) {
               Boolean var14 = (Boolean)Setting.getValue();
               boolean var10003 = Boolean.booleanValue();
               if (var4 != null) {
                  break label93;
               }

               if (var10003) {
                  RusherHackAPI.getRelationManager();
                  class_1657.method_5477();
                  boolean var10006 = IRelationManager.isEnemy(class_2561.getString());
                  if (var4 != null) {
                     break label93;
                  }

                  if (var10006) {
                     int var10008 = 2 ^ 3;
                     return true ^ true;
                  }
               }
            }
         }

         var9 = var7.f(var6);
      }

      Object var8 = var9;
      if (var4 == null) {
         if (var9 != 0) {
            var9 = var6 instanceof class_1657;
            if (var4 != null) {
               return var17;
            }

            if (!var17 && class_1297.method_5854() != null) {
               int var12 = 5 >> 3;
               boolean var15 = true;
               return (var12 != 0);
            }
         }

         var9 = (Z)var8;
      }

      return (boolean)var9;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
