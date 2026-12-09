package org.rusherhack.client.api.events.client.screen;

import java.util.List;
import net.minecraft.class_4068;
import net.minecraft.class_437;
import org.rusherhack.core.event.stage.Stage;

public final class EventScreen$BuildButtons extends EventScreen {
   private final List<class_4068> X;

   public EventScreen$BuildButtons(class_437 var1, List<class_4068> var2) {
      List var6 = var2;
      EventScreen$BuildButtons var7 = this;
      EventScreen.TextHudElementImpl12();
      this(var1);
      var7.X = var6;
   }

   public List<class_4068> getElements() {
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
