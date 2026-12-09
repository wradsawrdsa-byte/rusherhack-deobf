package org.rusherhack.client.api.events.player;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_3966;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventInteract extends EventCancellable {
   private final class_1297 Rusherhack$109;
   private final class_1268 Rusherhack$160;
   private boolean U;
   private final class_3966 Ũ;
   private final EventInteract$Action Rusherhack$81;

   public class_3966 getHitResult() {
      return this.Ũ;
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

   public EventInteract(class_1297 var1, class_1268 var2, boolean var3, EventInteract$Action var4, class_3966 var5) {
      class_3966 var14 = var5;
      EventInteract var15 = this;
      EventMove.Module_45F40C();
      super();
      var15.Rusherhack$109 = var1;
      var15.Rusherhack$160 = var2;
      boolean var13 = var3;
      var15.U = var13;
      var15.Rusherhack$81 = var4;
      var15.Ũ = var14;
   }

   public class_1297 getTargetEntity() {
      return this.Rusherhack$109;
   }

   public class_1268 getHand() {
      return this.Rusherhack$160;
   }
}
