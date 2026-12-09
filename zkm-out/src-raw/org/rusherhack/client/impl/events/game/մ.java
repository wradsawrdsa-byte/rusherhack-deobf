package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.core.event.stage.Stage;

public final class մ extends ì {
   private final int n;
   private final class_2680 Ǿ;

   public int ʣ() {
      return this.n;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public մ(class_2338 var1, class_2680 var2, int var3) {
      int var4 = var3;
      մ var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var1, null);
      var5.Ǿ = var2;
      var5.n = var4;
   }

   public class_2680 Ʊ() {
      return this.Ǿ;
   }
}
