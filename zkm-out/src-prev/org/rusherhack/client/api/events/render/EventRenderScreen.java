package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen extends EventCancellable {
   private final class_437 Ϙ;
   private int ϕ;
   private final class_332 ϩ;
   private int Ȟ;
   private final float ɲ;

   public int getMouseX() {
      return this.ϕ;
   }

   public class_437 getScreen() {
      return this.Ϙ;
   }

   public int getMouseY() {
      return this.Ȟ;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }

   public void setMouseX(int var1) {
      int var9 = var1;
      EventRenderScreen var10 = this;
      int var8 = var9;
      var10.ϕ = var8;
   }

   public class_332 getGraphics() {
      return this.ϩ;
   }

   public Matrix3x2fStack getMatrixStack() {
      return class_332.method_51448();
   }

   public void setMouseY(int var1) {
      int var9 = var1;
      EventRenderScreen var10 = this;
      int var8 = var9;
      var10.Ȟ = var8;
   }

   public EventRenderScreen(class_437 var1, class_332 var2, int var3, int var4, float var5) {
      float var14 = var5;
      EventRenderScreen var15 = this;
      super();
      var15.Ϙ = var1;
      var15.ϩ = var2;
      int var12 = var3;
      var15.ϕ = var12;
      int var13 = var4;
      var15.Ȟ = var13;
      var15.ɲ = var14;
   }

   public float getPartialTick() {
      return this.ɲ;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }
}
