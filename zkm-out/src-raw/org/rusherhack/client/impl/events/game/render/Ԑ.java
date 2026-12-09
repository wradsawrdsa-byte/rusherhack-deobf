package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1735;
import net.minecraft.class_332;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class Ԑ extends EventCancellable {
   private final class_332 Ŷ;
   private final class_1735 в;

   public class_1735 Ĺ() {
      return this.в;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public class_332 φ() {
      return this.Ŷ;
   }

   public Ԑ(class_332 var1, class_1735 var2) {
      class_1735 var3 = var2;
      Ԑ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ŷ = var1;
      var4.в = var3;
   }
}
