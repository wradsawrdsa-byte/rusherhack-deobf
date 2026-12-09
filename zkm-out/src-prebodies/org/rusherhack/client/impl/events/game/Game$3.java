package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.core.event.stage.Stage;

public final class Game$3 extends EventCancellableImpl19 {
   private final int n;
   private final class_2680 member_01FE;

   public int Module_A373A4() {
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

   public Game$3(class_2338 var1, class_2680 var2, int var3) {
      int var4 = var3;
      Game$3 var5 = this;
      this(var1, null);
      var5.member_01FE = var2;
      var5.n = var4;
   }

   public class_2680 member_01B1() {
      return this.member_01FE;
   }
}
