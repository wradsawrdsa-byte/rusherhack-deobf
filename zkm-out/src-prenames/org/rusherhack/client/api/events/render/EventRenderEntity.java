package org.rusherhack.client.api.events.render;

import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventRenderEntity extends EventCancellable {
   private final double Ϣ;
   private final float Ŏ;
   private final class_4587 Ҟ;
   private final float ƽ;
   private final class_1297 ӏ;
   private final double ɹ;
   private final double η;
   private final class_10017 ʧ;
   private class_11659 ϡ;
   private final int Ǳ;
   private boolean o;

   public float getRotationYaw() {
      return this.Ŏ;
   }

   public double getZ() {
      return this.ɹ;
   }

   public double getX() {
      return this.Ϣ;
   }

   public class_4587 getMatrixStack() {
      return this.Ҟ;
   }

   public double getY() {
      return this.η;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(class_11659 var1) {
      class_11659 var9 = var1;
      EventRenderEntity var10 = this;
      class_11659 var8 = var9;
      var10.ϡ = var8;
   }

   public int getPackedLight() {
      return this.Ǳ;
   }

   public class_10017 getRenderState() {
      return this.ʧ;
   }

   public void setRenderModel(boolean var1) {
      boolean var9 = var1;
      EventRenderEntity var10 = this;
      boolean var8 = var9;
      var10.o = var8;
   }

   public EventRenderEntity(
      class_1297 var1, class_10017 var2, double var3, double var5, double var7, float var9, float var10, class_4587 var11, class_11659 var12, int var13
   ) {
      int var23 = var13;
      EventRenderEntity var24 = this;
      EventRender.Ѿ();
      int var10022 = 3 & 5;
      super();
      boolean var10024 = true;
      int var21 = var10022;
      var24.o = (var21 != 0);
      var24.ӏ = var1;
      var24.ʧ = var2;
      var24.Ϣ = var3;
      var24.η = var5;
      var24.ɹ = var7;
      var24.Ŏ = var9;
      var24.ƽ = var10;
      var24.Ҟ = var11;
      class_11659 var22 = var12;
      var24.ϡ = var22;
      var24.Ǳ = var23;
   }

   public class_11659 getNodeCollector() {
      return this.ϡ;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public boolean shouldRenderModel() {
      return this.o;
   }

   public class_1297 getEntity() {
      return this.ӏ;
   }

   public float getPartialTicks() {
      return this.ƽ;
   }
}
