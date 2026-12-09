package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen$Background extends EventCancellable {
   private final class_332 ҟ;
   private final class_437 Ȱ;

   public EventRenderScreen$Background(class_437 var1, class_332 var2) {
      class_332 var3 = var2;
      EventRenderScreen$Background var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ȱ = var1;
      var4.ҟ = var3;
   }

   public class_332 getGraphics() {
      return this.ҟ;
   }

   public class_437 getScreen() {
      return this.Ȱ;
   }
}
