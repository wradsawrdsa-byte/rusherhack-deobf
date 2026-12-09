package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1297;
import net.minecraft.class_4184;
import org.rusherhack.core.event.stage.Stage;

public final class խ extends ǉ {
   private class_1297 ǜ;

   public class_1297 ʄ() {
      return this.ǜ;
   }

   public խ(class_4184 var1, class_1297 var2) {
      class_1297 var10 = var2;
      խ var11 = this;
      var11./* $VF: Unable to resugar constructor */<init>(var1);
      class_1297 var9 = var10;
      var11.ǜ = var9;
   }

   public void І(class_1297 var1) {
      class_1297 var9 = var1;
      խ var10 = this;
      class_1297 var8 = var9;
      var10.ǜ = var8;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
