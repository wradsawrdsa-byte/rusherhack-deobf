package org.rusherhack.client;

import net.minecraft.class_151;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class B implements Globals {
   private static int o;

   public static float Render$20(class_243 var0) {
      class_243 var10001 = class_746.method_73189();
      class_243 var7 = var0;
      return C_0442(var10001, var7);
   }

   public static float C_0442(class_243 var0, class_243 var1) {
      class_243 var7 = var1;
      var1 = var0;
      Ũ();
      float var8 = (float)(var7.field_1352 - var1.field_1352);
      float var5 = (float)(var7.field_1351 - var1.field_1351);
      float var6 = (float)(var7.field_1350 - var1.field_1350);
      return class_3532.method_15355(var8 * var8 + var5 * var5 + var6 * var6);
   }

   public static float GlobalsImpl4(class_243 var0, boolean var1) {
      RusherhackImpl49 var4;
      class_243 var5;
      RusherhackImpl49 var10002;
      label66: {
         label65: {
            var5 = var0;
            Ũ();
            RusherhackImpl49 var10001 = RusherhackImpl49.EventCancellable$4;
            var7 = RusherhackImpl49.А();
            var4 = var10001;
            org.rusherhack.client.impl.RotationManagerImpl var10 = (org.rusherhack.client.impl.RotationManagerImpl)var1;
            var10002 = var4;
            if (var4 != false) {
               if (var1 == false) {
                  break label65;
               }

               var10 = var7;
               var10002 = var4;
               if (var4 == false) {
                  break label66;
               }

               var10002 = org.rusherhack.client.impl.RotationManagerImpl.Ԅ();
            }

            if (var10 != false) {
               break label66;
            }
         }

         var10002 = class_746.method_36454();
      }

      RusherhackImpl49 var6;
      RusherhackImpl49 var10003;
      label53: {
         label52: {
            var6 = var10002;
            org.rusherhack.client.impl.RotationManagerImpl var11 = (org.rusherhack.client.impl.RotationManagerImpl)var1;
            var10003 = var4;
            if (var4 != false) {
               if (var1 == false) {
                  break label52;
               }

               var11 = var7;
               var10003 = var4;
               if (var4 == false) {
                  break label53;
               }

               var10003 = org.rusherhack.client.impl.RotationManagerImpl.Ԅ();
            }

            if (var11 != false) {
               break label53;
            }
         }

         var10003 = class_746.method_36455();
      }

      RusherhackImpl49 var9 = var10003;
      float[] var8;
      float[] var12 = var8 = RotationUtils.getRotations(var5);
      int var10004 = 3 & 4;
      boolean var10006 = true;
      float var13 = class_3532.method_15356(var12[var10004], (float)var6);
      int var10008 = 2 ^ 3;
      float var14 = MathUtils.hypot(var13, var9 - var8[2 ^ 3]);
      if (var4 == false) {
         Setting.Ǭ(!Setting.ԉ());
      }

      return var14;
   }

   public static float Render$24(class_2382 var0) {
      return Ԃ(class_243.method_24953(var0));
   }

   public static float һ(float var0, float var1, float var2, float var3) {
      float var7 = var0;
      Module_2A3B58();
      var0 = var7;
      if (var1 > var0) {
         var0 = var1;
      }

      if (var2 > var0) {
         var0 = var2;
      }

      if (var3 > var0) {
         var0 = var3;
      }

      return var0;
   }

   public static float T(class_2382 var0) {
      return Render$20(class_243.method_24953(var0));
   }

   public static float Ԃ(class_243 var0) {
      class_243 var10001 = class_746.method_33571();
      class_243 var7 = var0;
      return C_0442(var10001, var7);
   }

   public static class_243 Ƀ(float var0, float var1) {
      float var2 = var1;
      var1 = var0;
      return new class_243(Math.cos(Math.toRadians(var1 + 90.0F)) * var2, 0.0, Math.sin(Math.toRadians(var1 + 90.0F)) * var2);
   }

   public static void Rusherhack$99(int var0) {
      o = var0;
   }

   public static int Ũ() {
      return o;
   }

   public static int Module_2A3B58() {
      int var0 = Ũ();
      return var0 == 0 ? 118 : 0;
   }

   static {
      if (Ũ() == 0) {
         Rusherhack$99(7);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
