package org.rusherhack.client.api.events.player;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventInteract extends EventCancellable {
   private final Entity Rusherhack$109;
   private final InteractionHand Rusherhack$160;
   private boolean U;
   private final EntityHitResult member_0168;
   private final EventInteract$Action Rusherhack$81;

   public EntityHitResult getHitResult() {
      return this.member_0168;
   }

   public boolean isUsingSecondaryAction() {
      return this.U;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public void setUsingSecondaryAction(boolean var1) {
      boolean var9 = var1;
      EventInteract var10 = this;
      boolean var8 = var9;
      var10.U = var8;
   }

   public EventInteract$Action getAction() {
      return this.Rusherhack$81;
   }

   public EventInteract(Entity var1, InteractionHand var2, boolean var3, EventInteract$Action var4, EntityHitResult var5) {
      EntityHitResult var14 = var5;
      EventInteract var15 = this;
      EventMove.Module_45F40C();
      super();
      var15.Rusherhack$109 = var1;
      var15.Rusherhack$160 = var2;
      boolean var13 = var3;
      var15.U = var13;
      var15.Rusherhack$81 = var4;
      var15.member_0168 = var14;
   }

   public Entity getTargetEntity() {
      return this.Rusherhack$109;
   }

   public InteractionHand getHand() {
      return this.Rusherhack$160;
   }
}
