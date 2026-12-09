package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_4184;
import org.rusherhack.core.event.type.Event;

public abstract class ǉ extends Event {
   private final class_4184 ύ;

   public ǉ(class_4184 var1) {
      class_4184 var2 = var1;
      ǉ var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.ύ = var2;
   }

   public class_4184 á() {
      return this.ύ;
   }
}
