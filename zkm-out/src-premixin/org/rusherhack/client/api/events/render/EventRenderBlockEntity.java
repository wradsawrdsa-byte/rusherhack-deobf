package org.rusherhack.client.api.events.render;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderBlockEntity extends EventCancellable {
   private final boolean member_00FC;
   private final float RusherhackImpl14;
   private SubmitNodeCollector C_0167;
   private final int Rusherhack$97;
   private final BlockEntityRenderState C_0454;
   private final PoseStack EventCancellableImpl19;
   private final BlockEntity member_0145;

   public int getPackedLight() {
      return this.Rusherhack$97;
   }

   public boolean isWorldRender() {
      return this.member_00FC;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(SubmitNodeCollector var1) {
      SubmitNodeCollector var9 = var1;
      EventRenderBlockEntity var10 = this;
      SubmitNodeCollector var8 = var9;
      var10.C_0167 = var8;
   }

   public BlockEntityRenderState getRenderState() {
      return this.C_0454;
   }

   public BlockEntity getBlockEntity() {
      return this.member_0145;
   }

   public SubmitNodeCollector getNodeCollector() {
      return this.C_0167;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public PoseStack getPoseStack() {
      return this.EventCancellableImpl19;
   }

   public float getPartialTicks() {
      return this.RusherhackImpl14;
   }

   public EventRenderBlockEntity(BlockEntity var1, BlockEntityRenderState var2, float var3, PoseStack var4, SubmitNodeCollector var5, int var6, boolean var7) {
      boolean var16 = var7;
      EventRenderBlockEntity var17 = this;
      EventRender.Module_F870FC();
      super();
      var17.member_0145 = var1;
      var17.C_0454 = var2;
      var17.RusherhackImpl14 = var3;
      var17.EventCancellableImpl19 = var4;
      SubmitNodeCollector var15 = var5;
      var17.C_0167 = var15;
      var17.Rusherhack$97 = var6;
      var17.member_00FC = var16;
   }
}
