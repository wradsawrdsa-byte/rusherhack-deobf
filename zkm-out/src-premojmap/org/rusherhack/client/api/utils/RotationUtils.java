package org.rusherhack.client.api.utils;

import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public final class RotationUtils implements Globals {
   public static float[] getRotations(class_243 var0, class_243 var1) {
      class_243 var10 = var1;
      var1 = var0;
      ItemUtils.member_04AF();
      float var7 = class_746.method_36454();
      class_746 var10002 = Globals.mc.field_1724;
      float var8 = class_746.method_36455();
      class_746 var4 = var10002;
      float var11 = (float)(var10.field_1352 - var1.field_1352);
      float var5 = (float)(var10.field_1351 - var1.field_1351);
      float var6 = (float)(var10.field_1350 - var1.field_1350);
      float var9 = class_3532.method_15355(var11 * var11 + var6 * var6);
      float var12 = (float)Math.toDegrees(class_3532.method_15349(var6, var11)) - 90.0F;
      var5 = (float)(-Math.toDegrees(class_3532.method_15349(var5, var9)));
      int var10004 = 1;
      float[] var16 = new float[2];
      var10004 = true;
      var10004 = 5 >> 3;
      int var10006 = 1;
      var16[var10004] = var7 + class_3532.method_15393(var12 - var7);
      var10006 = 2 ^ 3;
      var16[2 ^ 3] = var8 + class_3532.method_15393(var5 - var8);
      if (var4 != null) {
         Setting.member_01EC(false);
      }

      return var16;
   }

   public static float[] getRotations(class_243 var0) {
      class_243 var10001 = class_746.method_33571();
      class_243 var7 = var0;
      return getRotations(var10001, var7);
   }
}
