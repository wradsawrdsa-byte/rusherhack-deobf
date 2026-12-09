package org.rusherhack.client.impl.events.game.render;

import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl12 extends EventCancellable {
   private final int RusherhackImpl10;
   private final ClientTooltipPositioner C_01B2;
   private final int Rusherhack$138;
   private final GuiGraphics member_0216;
   private final List<ClientTooltipComponent> Render$3;

   public int member_04CF() {
      return this.RusherhackImpl10;
   }

   public EventCancellableImpl12(GuiGraphics var1, List<ClientTooltipComponent> var2, int var3, int var4, ClientTooltipPositioner var5) {
      ClientTooltipPositioner var6 = var5;
      EventCancellableImpl12 var7 = this;
      super();
      var7.member_0216 = var1;
      var7.Render$3 = var2;
      var7.RusherhackImpl10 = var3;
      var7.Rusherhack$138 = var4;
      var7.C_01B2 = var6;
   }

   public GuiGraphics BooleanSetting$4() {
      return this.member_0216;
   }

   public Matrix3x2fStack C_03B8() {
      return GuiGraphics.pose();
   }

   public int member_0206() {
      return this.Rusherhack$138;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public ClientTooltipPositioner member_053A() {
      return this.C_01B2;
   }

   public List<ClientTooltipComponent> C_0531() {
      return this.Render$3;
   }
}
