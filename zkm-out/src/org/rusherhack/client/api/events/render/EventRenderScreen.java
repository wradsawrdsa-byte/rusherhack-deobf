package org.rusherhack.client.api.events.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen extends EventCancellable {
   private final Screen C_03D8;
   private int Rusherhack;
   private final GuiGraphics member_03E9;
   private int member_021E;
   private final float Module_474312;

   public int getMouseX() {
      return this.Rusherhack;
   }

   public Screen getScreen() {
      return this.C_03D8;
   }

   public int getMouseY() {
      return this.member_021E;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public void setMouseX(int var1) {
      int var9 = var1;
      EventRenderScreen var10 = this;
      int var8 = var9;
      var10.Rusherhack = var8;
   }

   public GuiGraphics getGraphics() {
      return this.member_03E9;
   }

   public Matrix3x2fStack getMatrixStack() {
      return GuiGraphics.pose();
   }

   public void setMouseY(int var1) {
      int var9 = var1;
      EventRenderScreen var10 = this;
      int var8 = var9;
      var10.member_021E = var8;
   }

   public EventRenderScreen(Screen var1, GuiGraphics var2, int var3, int var4, float var5) {
      float var14 = var5;
      EventRenderScreen var15 = this;
      super();
      var15.C_03D8 = var1;
      var15.member_03E9 = var2;
      int var12 = var3;
      var15.Rusherhack = var12;
      int var13 = var4;
      var15.member_021E = var13;
      var15.Module_474312 = var14;
   }

   public float getPartialTick() {
      return this.Module_474312;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
