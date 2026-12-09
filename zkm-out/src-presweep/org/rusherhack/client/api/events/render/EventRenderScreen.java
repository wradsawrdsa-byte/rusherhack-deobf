package org.rusherhack.client.api.events.render;

import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderScreen extends EventCancellable {
   private final class_437 C_03D8;
   private int Rusherhack;
   private final class_332 ϩ;
   private int Ȟ;
   private final float Module_474312;

   public int getMouseX() {
      return this.Rusherhack;
   }

   public class_437 getScreen() {
      return this.C_03D8;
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
      var10.Rusherhack = var8;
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
      var15.C_03D8 = var1;
      var15.ϩ = var2;
      int var12 = var3;
      var15.Rusherhack = var12;
      int var13 = var4;
      var15.Ȟ = var13;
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
