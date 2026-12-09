package org.rusherhack.client.api.events.client.screen;

import java.util.List;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.core.event.stage.Stage;

public final class EventScreen$BuildButtons extends EventScreen {
   private final List<Renderable> X;

   public EventScreen$BuildButtons(Screen var1, List<Renderable> var2) {
      List var6 = var2;
      EventScreen$BuildButtons var7 = this;
      EventScreen.TextHudElementImpl12();
      this(var1);
      var7.X = var6;
   }

   public List<Renderable> getElements() {
      return this.X;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
