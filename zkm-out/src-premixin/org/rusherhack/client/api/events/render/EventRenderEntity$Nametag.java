package org.rusherhack.client.api.events.render;

import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity$Nametag extends EventCancellable {
   private Component member_0156;
   private final SubmitNodeCollector t;
   private final int member_049C;
   private final Entity member_01A5;
   private final PoseStack member_0456;

   public Component getDisplayName() {
      return this.member_0156;
   }

   public EventRenderEntity$Nametag(Entity var1, Component var2, PoseStack var3, SubmitNodeCollector var4, int var5) {
      int var13 = var5;
      EventRenderEntity$Nametag var14 = this;
      super();
      var14.member_01A5 = var1;
      Component var12 = var2;
      var14.member_0156 = var12;
      var14.member_0456 = var3;
      var14.t = var4;
      var14.member_049C = var13;
   }

   public SubmitNodeCollector getNodeCollector() {
      return this.t;
   }

   public void setDisplayName(Component var1) {
      Component var9 = var1;
      EventRenderEntity$Nametag var10 = this;
      Component var8 = var9;
      var10.member_0156 = var8;
   }

   public PoseStack getMatrixStack() {
      return this.member_0456;
   }

   public Entity getEntity() {
      return this.member_01A5;
   }

   public int getPackedLight() {
      return this.member_049C;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
