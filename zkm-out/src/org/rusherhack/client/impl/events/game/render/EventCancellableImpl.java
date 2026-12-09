package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.renderer.SubmitNodeCollector;
import com.mojang.blaze3d.vertex.PoseStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl extends EventCancellable {
   private final float member_04D4;
   private final PoseStack member_0404;
   private SubmitNodeCollector member_0420;

   public void EventCancellable$2(SubmitNodeCollector var1) {
      SubmitNodeCollector var9 = var1;
      EventCancellableImpl var10 = this;
      SubmitNodeCollector var8 = var9;
      var10.member_0420 = var8;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public SubmitNodeCollector member_00D5() {
      return this.member_0420;
   }

   public PoseStack Rusherhack$130() {
      return this.member_0404;
   }

   public float member_01F4() {
      return this.member_04D4;
   }

   public EventCancellableImpl(PoseStack var1, float var2, SubmitNodeCollector var3) {
      SubmitNodeCollector var11 = var3;
      EventCancellableImpl var12 = this;
      super();
      var12.member_0404 = var1;
      var12.member_04D4 = var2;
      SubmitNodeCollector var10 = var11;
      var12.member_0420 = var10;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
