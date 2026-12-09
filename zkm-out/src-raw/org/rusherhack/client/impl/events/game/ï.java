package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1309;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public class ï extends Event {
   public float Λ;
   public final class_1309 R;

   public float ǯ() {
      return this.Λ;
   }

   public ï(class_1309 var1, float var2) {
      float var11 = var2;
      ï var12 = this;
      ľ.Ƴ();
      var12./* $VF: Unable to resugar constructor */<init>();
      var12.R = var1;
      float var10 = var11;
      var12.Λ = var10;
   }

   public class_1309 ĳ() {
      return this.R;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }
}
