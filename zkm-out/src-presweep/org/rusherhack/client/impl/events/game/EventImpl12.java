package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventImpl12 extends Event {
   private final class_1799 Р;
   private final class_1309 Ů;

   @Override
   public Stage getPreferredStage() {
      return Stage.ON;
   }

   public class_1309 ϩ() {
      return this.Ů;
   }

   public class_1799 L() {
      return this.Р;
   }

   public EventImpl12(class_1309 var1, class_1799 var2) {
      class_1799 var6 = var2;
      EventImpl12 var7 = this;
      EventImpl10.Ƴ();
      super();
      var7.Ů = var1;
      var7.Р = var6;
   }
}
