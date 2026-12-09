package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventScreen$Change extends EventCancellable {
   private class_437 member_03C7;
   private final class_437 Module_AB1B82;

   public EventScreen$Change(class_437 var1, class_437 var2) {
      class_437 var11 = var2;
      EventScreen$Change var12 = this;
      EventScreen.TextHudElementImpl12();
      super();
      var12.Module_AB1B82 = var1;
      class_437 var10 = var11;
      var12.member_03C7 = var10;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_437 getFrom() {
      return this.Module_AB1B82;
   }

   public class_437 getTo() {
      return this.member_03C7;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public void setScreen(class_437 var1) {
      class_437 var9 = var1;
      EventScreen$Change var10 = this;
      class_437 var8 = var9;
      var10.member_03C7 = var8;
   }
}
