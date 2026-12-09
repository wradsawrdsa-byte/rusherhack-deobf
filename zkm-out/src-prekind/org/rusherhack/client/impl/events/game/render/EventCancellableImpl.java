package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl extends EventCancellable {
   private final float C_04D4;
   private final class_4587 C_0404;
   private class_11659 C_0420;

   public void EventCancellable$2(class_11659 var1) {
      class_11659 var9 = var1;
      EventCancellableImpl var10 = this;
      class_11659 var8 = var9;
      var10.C_0420 = var8;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_11659 C_00D5() {
      return this.C_0420;
   }

   public class_4587 Rusherhack$130() {
      return this.C_0404;
   }

   public float C_01F4() {
      return this.C_04D4;
   }

   public EventCancellableImpl(class_4587 var1, float var2, class_11659 var3) {
      class_11659 var11 = var3;
      EventCancellableImpl var12 = this;
      super();
      var12.C_0404 = var1;
      var12.C_04D4 = var2;
      class_11659 var10 = var11;
      var12.C_0420 = var10;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
