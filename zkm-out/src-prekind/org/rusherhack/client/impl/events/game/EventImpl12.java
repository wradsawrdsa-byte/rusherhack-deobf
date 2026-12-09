package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventImpl12 extends Event {
   private final class_1799 C_0420;
   private final class_1309 C_016E;

   @Override
   public Stage getPreferredStage() {
      return Stage.ON;
   }

   public class_1309 C_03E9() {
      return this.C_016E;
   }

   public class_1799 L() {
      return this.C_0420;
   }

   public EventImpl12(class_1309 var1, class_1799 var2) {
      class_1799 var6 = var2;
      EventImpl12 var7 = this;
      EventImpl10.C_01B3();
      super();
      var7.C_016E = var1;
      var7.C_0420 = var6;
   }
}
