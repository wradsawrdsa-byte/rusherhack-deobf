package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Pose;
import net.minecraft.client.DeltaTracker;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$26 implements INamed$2 {
   private final Entity C_02B3;

   @Override
   public Vec3 member_00C8() {
      DeltaTracker var10002 = Minecraft.getDeltaTracker();
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      float var7 = DeltaTracker.getGameTimeDeltaPartialTick((var10003 != 0));
      return EntityUtils.interpolateEntityVec((Entity)var10002, var7);
   }

   @Override
   public AABB elementCodec() {
      String var3 = field_0370.member_0547();
      Rusherhack$26 var5 = this;
      Entity.getBoundingBox();
      double var10004 = -Entity.dP();
      Entity var10005 = var5.C_02B3;
      AABB var4 = AABB.d(-Entity.dR(), (double)var5.C_02B3, -Entity.dV());
      Entity var6;
      if (var3 != null && (var6 = ((Rusherhack$26)var10005).C_02B3) instanceof LivingEntity) {
         LivingEntity var12 = (LivingEntity)var6;
         if (var3 != null && LivingEntity.isSleeping()) {
            var4 = LivingEntity.getLocalBoundsForPose(Pose.STANDING);
         }
      }

      DeltaTracker var10007 = Minecraft.getDeltaTracker();
      int var10008 = 5 >> 3;
      boolean var10010 = true;
      float var11 = DeltaTracker.getGameTimeDeltaPartialTick((var10008 != 0));
      double[] var13 = EntityUtils.interpolateEntityPosition((Entity)var10007, var11);
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      double var15 = var13[var10009];
      int var10012 = 5 >> 2;
      double var16 = var13[5 >> 2];
      boolean var10013 = true;
      return AABB.d(var15, var16, var13[2]);
   }

   public Rusherhack$26(field_01D1 var1, Entity var2) {
      Entity var3 = var2;
      Rusherhack$26 var4 = this;
      var4.member_04E4 = var1;
      super();
      var4.C_02B3 = var3;
   }

   @Override
   public String getName() {
      return EntityUtils.getNameForEntity(this.C_02B3);
   }

   @Override
   public int member_0568() {
      EnumSetting var10002 = this.member_04E4.Module_2B0DD0;
      Colors$ColorMode var7 = (Colors$ColorMode)Setting.getValue();
      member_0166.getEntityColor((Entity)var10002, var7);
      return Color.getRGB();
   }

   public Entity Module_704912() {
      return this.C_02B3;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
