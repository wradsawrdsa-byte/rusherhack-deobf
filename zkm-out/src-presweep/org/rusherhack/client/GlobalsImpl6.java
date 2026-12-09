package org.rusherhack.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;

public final class GlobalsImpl6 implements Globals {
   @Deprecated
   public static boolean Ғ(class_2338 var0) {
      int var3 = GlobalsImpl11.Վ();
      class_2338 var4 = var0;
      class_2248.method_9564();
      class_2338 var9 = var4;
      class_265 var11 = class_2680.method_26220(Globals.mc.field_1687, var9);
      class_638 var10003 = class_265.method_1110();
      if (var3 == 0) {
         if (var10003 != false) {
            int var10005 = 3 & 5;
            return true & true;
         }

         var10003 = Globals.mc.field_1687;
         Object var10004 = null;
         double var10007 = class_2338.method_10263();
         class_265 var10 = class_265.method_1096(class_2338.method_10264(), (double)var4, class_2338.method_10260());
         class_638.method_8611((class_1297)var4, var10);
      }

      return (boolean)var10003;
   }

   @Deprecated
   public static boolean C_027A(class_2338 var0) {
      int var3 = GlobalsImpl11.Վ();
      class_2338 var4 = var0;
      int var10000 = C_0109(var4);
      if (var3 == 0) {
         if (var10000 == 0) {
            class_2350[] var7;
            int var5 = (var7 = class_2350.values()).length;
            class_2338 var10 = 3 & 4;
            boolean var12 = true;
            class_2338 var6 = var10;

            while (true) {
               class_2338 var10003;
               if (var10 < var5) {
                  class_2350 var8 = var7[var6];
                  var10 = var4;
                  var0 = class_2338.method_10081(class_2350.method_62675());
                  var10003 = class_638.method_22347(var0);
                  if (var3 == 0) {
                     if (var3 != 0) {
                        continue;
                     }

                     if (var10003 == false) {
                        var10003 = Ғ(var0);
                        if (var3 != 0) {
                           continue;
                        }

                        if (var10003 != false) {
                           class_638.method_8320(var4);
                           boolean var10005 = class_2680.method_45474();
                           if (var3 != 0) {
                              return var10005;
                           }

                           if (var10005 || var3 != 0) {
                              boolean var10007 = true;
                              return true;
                           }
                        }
                     }

                     var10003 = ++var6;
                     continue;
                  }
               } else {
                  boolean var11 = false;
                  var12 = true;
               }

               return (boolean)var10003;
            }
         }

         var10000 = 3 & 4;
         boolean var10002 = true;
      }

      return (var10000 != 0);
   }

   @Deprecated
   public static class_1657 HudManagerImpl(class_1297 var0) {
      float var7 = -1.0F;
      return Ǟ(var0, var7);
   }

   @Deprecated
   public static boolean C_0109(class_2338 var0) {
      int var3 = GlobalsImpl11.Վ();
      class_638.method_8320(var0);
      if (!class_2680.method_45474()) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   @Deprecated
   public static class_1657 Ǟ(class_1297 var0, float var1) {
      float var3 = var1;
      class_1297 var4 = var0;
      class_1297.method_23317();
      double var10004 = class_1297.method_23318();
      double var10006 = class_1297.method_23321();
      double var10007 = var3;
      class_1297 var2 = var4;
      return class_638.method_8604(var10004, (double)var4, var10006, var10007, var1x -> lambda$getClosestPlayerToEntity$0(var2, var1x));
   }

   @Deprecated
   public static List<class_2338> A(class_2338 var0, float var1) {
      class_2338 var8 = var0;
      ArrayList var9 = new ArrayList();
      GlobalsImpl11.Վ();
      int var6 = class_2338.method_10263();
      int var7 = class_2338.method_10260();
      class_2338 var4 = var8;
      int var11;
      int var10002 = var11 = var6 - (int)var1;

      label37:
      while (var10002 <= var6 + var1) {
         int var5;
         var10002 = var5 = var7 - (int)var1;

         while (var10002 <= var7 + var1) {
            double var12;
            var10002 = (var12 = (double)((var6 - var11) * (var6 - var11) + (var7 - var5) * (var7 - var5)) - var1 * var1) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
            if (var4 != false) {
               continue label37;
            }

            if (var4 == false) {
               if (var10002 < 0) {
                  class_2338 var10003 = new class_2338();
                  this((int)var8, class_2338.method_10264(), var5);
                  class_2338 var10 = var10003;
                  List.add(var10);
               }

               var10002 = ++var5;
            }
         }

         var10002 = ++var11;
      }

      return var9;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
