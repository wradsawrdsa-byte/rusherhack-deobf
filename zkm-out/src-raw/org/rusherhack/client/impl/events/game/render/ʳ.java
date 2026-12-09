package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class ʳ extends EventCancellable {
   private final class_332 ҹ;
   private final int о;
   private final int ȶ;
   private final int Е;

   public class_332 Ȯ() {
      return this.ҹ;
   }

   public int ş() {
      return this.о;
   }

   public ʳ(class_332 var1, int var2, int var3, int var4) {
      int var5 = var4;
      ʳ var6 = this;
      var6./* $VF: Unable to resugar constructor */<init>();
      var6.ҹ = var1;
      var6.о = var2;
      var6.ȶ = var3;
      var6.Е = var5;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public int ҳ() {
      return this.Е;
   }

   public int γ() {
      return this.ȶ;
   }
}
