package org.rusherhack.client.impl.events.game;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.rusherhack.core.event.type.Event;

public final class EventImpl6 extends Event {
   private final List<class_2561> C_0418;
   private final class_1799 C_013B;

   public class_1799 C_0123() {
      return this.C_013B;
   }

   public List<class_2561> Rusherhack$134() {
      return this.C_0418;
   }

   public EventImpl6(class_1799 var1, List<class_2561> var2) {
      List var6 = var2;
      EventImpl6 var7 = this;
      EventCancellableImpl6.C_00CF();
      super();
      var7.C_013B = var1;
      var7.C_0418 = var6;
   }
}
