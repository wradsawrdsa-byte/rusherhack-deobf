package org.rusherhack.client.impl.events.game;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.rusherhack.core.event.type.Event;

public final class EventImpl6 extends Event {
   private final List<class_2561> И;
   private final class_1799 Ļ;

   public class_1799 ģ() {
      return this.Ļ;
   }

   public List<class_2561> Rusherhack$134() {
      return this.И;
   }

   public EventImpl6(class_1799 var1, List<class_2561> var2) {
      List var6 = var2;
      EventImpl6 var7 = this;
      EventCancellableImpl6.Ï();
      super();
      var7.Ļ = var1;
      var7.И = var6;
   }
}
