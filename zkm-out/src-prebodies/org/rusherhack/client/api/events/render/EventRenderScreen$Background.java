package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen$Background extends EventCancellable {
   private final class_332 Module_53B461;
   private final class_437 C_0230;

   public EventRenderScreen$Background(class_437 var1, class_332 var2) {
      class_332 var3 = var2;
      EventRenderScreen$Background var4 = this;
      super();
      var4.C_0230 = var1;
      var4.Module_53B461 = var3;
   }

   public class_332 getGraphics() {
      return this.Module_53B461;
   }

   public class_437 getScreen() {
      return this.C_0230;
   }
}
