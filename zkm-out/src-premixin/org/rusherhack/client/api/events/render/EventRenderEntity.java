package org.rusherhack.client.api.events.render;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.Entity;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity extends EventCancellable {
   private final double EventImpl7;
   private final float Rusherhack$53;
   private final PoseStack member_049E;
   private final float ColorSetting$9;
   private final Entity member_04CF;
   private final double Module_20654F;
   private final double RusherhackImpl53;
   private final EntityRenderState member_02A7;
   private SubmitNodeCollector Module_76BBAF;
   private final int member_01F1;
   private boolean o;

   public float getRotationYaw() {
      return this.Rusherhack$53;
   }

   public double getZ() {
      return this.Module_20654F;
   }

   public double getX() {
      return this.EventImpl7;
   }

   public PoseStack getMatrixStack() {
      return this.member_049E;
   }

   public double getY() {
      return this.RusherhackImpl53;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(SubmitNodeCollector var1) {
      SubmitNodeCollector var9 = var1;
      EventRenderEntity var10 = this;
      SubmitNodeCollector var8 = var9;
      var10.Module_76BBAF = var8;
   }

   public int getPackedLight() {
      return this.member_01F1;
   }

   public EntityRenderState getRenderState() {
      return this.member_02A7;
   }

   public void setRenderModel(boolean var1) {
      boolean var9 = var1;
      EventRenderEntity var10 = this;
      boolean var8 = var9;
      var10.o = var8;
   }

   public EventRenderEntity(
      Entity var1, EntityRenderState var2, double var3, double var5, double var7, float var9, float var10, PoseStack var11, SubmitNodeCollector var12, int var13
   ) {
      int var23 = var13;
      EventRenderEntity var24 = this;
      EventRender.Module_F870FC();
      int var10022 = 3 & 5;
      super();
      boolean var10024 = true;
      int var21 = var10022;
      var24.o = (var21 != 0);
      var24.member_04CF = var1;
      var24.member_02A7 = var2;
      var24.EventImpl7 = var3;
      var24.RusherhackImpl53 = var5;
      var24.Module_20654F = var7;
      var24.Rusherhack$53 = var9;
      var24.ColorSetting$9 = var10;
      var24.member_049E = var11;
      SubmitNodeCollector var22 = var12;
      var24.Module_76BBAF = var22;
      var24.member_01F1 = var23;
   }

   public SubmitNodeCollector getNodeCollector() {
      return this.Module_76BBAF;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public boolean shouldRenderModel() {
      return this.o;
   }

   public Entity getEntity() {
      return this.member_04CF;
   }

   public float getPartialTicks() {
      return this.ColorSetting$9;
   }
}
