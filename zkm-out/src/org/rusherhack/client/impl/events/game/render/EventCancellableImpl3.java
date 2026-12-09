package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl3 extends EventCancellable {
   private final GuiGraphics Rusherhack$46;
   private final int Rusherhack$118;
   private final int C_0236;
   private final int member_0415;

   public GuiGraphics C_022E() {
      return this.Rusherhack$46;
   }

   public int member_015F() {
      return this.Rusherhack$118;
   }

   public EventCancellableImpl3(GuiGraphics var1, int var2, int var3, int var4) {
      int var5 = var4;
      EventCancellableImpl3 var6 = this;
      super();
      var6.Rusherhack$46 = var1;
      var6.Rusherhack$118 = var2;
      var6.C_0236 = var3;
      var6.member_0415 = var5;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public int C_04B3() {
      return this.member_0415;
   }

   public int method_03B3() {
      return this.C_0236;
   }
}
