package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1306;
import net.minecraft.class_4587;
import org.rusherhack.core.event.type.Event;

public final class Event$3 extends Event {
   private final class_1306 C_024B;
   private final boolean C_0500;
   private final class_4587 C_0578;

   public boolean C_016B() {
      return this.C_0500;
   }

   public class_4587 Module_F4C8D7() {
      return this.C_0578;
   }

   public class_1306 C_012B() {
      return this.C_024B;
   }

   public Event$3(class_4587 var1, class_1306 var2, boolean var3) {
      boolean var4 = var3;
      Event$3 var5 = this;
      super();
      var5.C_0578 = var1;
      var5.C_024B = var2;
      var5.C_0500 = var4;
   }
}
