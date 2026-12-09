package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1297;
import net.minecraft.class_4184;
import org.rusherhack.core.event.stage.Stage;

public final class Render$17 extends EventImpl2 {
   private class_1297 C_01DC;

   public class_1297 ʄ() {
      return this.C_01DC;
   }

   public Render$17(class_4184 var1, class_1297 var2) {
      class_1297 var10 = var2;
      Render$17 var11 = this;
      this(var1);
      class_1297 var9 = var10;
      var11.C_01DC = var9;
   }

   public void Module_B25C0B(class_1297 var1) {
      class_1297 var9 = var1;
      Render$17 var10 = this;
      class_1297 var8 = var9;
      var10.C_01DC = var8;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
