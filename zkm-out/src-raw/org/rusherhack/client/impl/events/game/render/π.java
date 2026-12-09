package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import net.minecraft.class_342;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class π extends EventCancellable {
   private final class_342 Ë;
   private final class_332 ď;

   public π(class_332 var1, class_342 var2) {
      class_342 var3 = var2;
      π var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.ď = var1;
      var4.Ë = var3;
   }

   public class_332 ϐ() {
      return this.ď;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_342 ϵ() {
      return this.Ë;
   }
}
