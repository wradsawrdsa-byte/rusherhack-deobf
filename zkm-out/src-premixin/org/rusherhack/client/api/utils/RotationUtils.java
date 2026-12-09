package org.rusherhack.client.api.utils;

import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public final class RotationUtils implements Globals {
   public static float[] getRotations(Vec3 var0, Vec3 var1) {
      Vec3 var10 = var1;
      var1 = var0;
      ItemUtils.member_04AF();
      float var7 = LocalPlayer.getYRot();
      LocalPlayer var10002 = Globals.mc.player;
      float var8 = LocalPlayer.getXRot();
      LocalPlayer var4 = var10002;
      float var11 = (float)(var10.x - var1.x);
      float var5 = (float)(var10.y - var1.y);
      float var6 = (float)(var10.z - var1.z);
      float var9 = Mth.sqrt(var11 * var11 + var6 * var6);
      float var12 = (float)Math.toDegrees(Mth.atan2(var6, var11)) - 90.0F;
      var5 = (float)(-Math.toDegrees(Mth.atan2(var5, var9)));
      int var10004 = 1;
      float[] var16 = new float[2];
      var10004 = true;
      var10004 = 5 >> 3;
      int var10006 = 1;
      var16[var10004] = var7 + Mth.f(var12 - var7);
      var10006 = 2 ^ 3;
      var16[2 ^ 3] = var8 + Mth.f(var5 - var8);
      if (var4 != null) {
         Setting.member_01EC(false);
      }

      return var16;
   }

   public static float[] getRotations(Vec3 var0) {
      Vec3 var10001 = LocalPlayer.bV();
      Vec3 var7 = var0;
      return getRotations(var10001, var7);
   }
}
