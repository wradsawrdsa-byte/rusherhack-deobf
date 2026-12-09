package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.rusherhack.core.event.stage.Stage;

public final class Ŭ extends ì {
   public Ŭ(class_2338 var1, class_2350 var2) {
      class_2350 var3 = var2;
      Ŭ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3);
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
