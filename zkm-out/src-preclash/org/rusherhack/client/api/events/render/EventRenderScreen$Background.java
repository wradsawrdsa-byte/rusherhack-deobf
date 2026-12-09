package org.rusherhack.client.api.events.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen$Background extends EventCancellable {
   private final GuiGraphics Module_53B461;
   private final Screen C_0230;

   public EventRenderScreen$Background(Screen var1, GuiGraphics var2) {
      GuiGraphics var3 = var2;
      EventRenderScreen$Background var4 = this;
      super();
      var4.C_0230 = var1;
      var4.Module_53B461 = var3;
   }

   public GuiGraphics getGraphics() {
      return this.Module_53B461;
   }

   public Screen getScreen() {
      return this.C_0230;
   }
}
