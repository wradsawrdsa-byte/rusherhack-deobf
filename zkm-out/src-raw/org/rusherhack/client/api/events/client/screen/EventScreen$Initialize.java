package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.stage.Stage;

public final class EventScreen$Initialize extends EventScreen {
   @Override
   public Stage getStage() {
      return super.getStage();
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public EventScreen$Initialize(class_437 var1) {
      class_437 var2 = var1;
      EventScreen$Initialize var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
   }
}
