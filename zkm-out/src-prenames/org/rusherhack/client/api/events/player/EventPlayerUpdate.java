package org.rusherhack.client.api.events.player;

import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventPlayerUpdate extends EventCancellable {
   private double ͷ;
   private float ϣ;
   private double Ϟ;
   private boolean Ҩ;
   private final class_746 ȇ;
   private float ӳ;
   private boolean Ј;
   private double з;

   public double getZ() {
      return this.Ϟ;
   }

   public void setOnGround(boolean var1) {
      boolean var9 = var1;
      EventPlayerUpdate var10 = this;
      boolean var8 = var9;
      var10.Ј = var8;
   }

   public void setZ(double var1) {
      double var9 = var1;
      this.Ϟ = var9;
   }

   public void setHorizontalCollision(boolean var1) {
      boolean var9 = var1;
      EventPlayerUpdate var10 = this;
      boolean var8 = var9;
      var10.Ҩ = var8;
   }

   public float getPitch() {
      return this.ӳ;
   }

   public void setYaw(float var1) {
      float var9 = var1;
      EventPlayerUpdate var10 = this;
      float var8 = var9;
      var10.ϣ = var8;
   }

   public void setY(double var1) {
      double var9 = var1;
      this.з = var9;
   }

   public float getYaw() {
      return this.ϣ;
   }

   public double getX() {
      return this.ͷ;
   }

   public void setPitch(float var1) {
      float var9 = var1;
      EventPlayerUpdate var10 = this;
      float var8 = var9;
      var10.ӳ = var8;
   }

   public EventPlayerUpdate(class_746 var1) {
      class_746 var20 = var1;
      EventPlayerUpdate var21 = this;
      EventMove.Ý();
      super();
      var21.ȇ = var20;
      class_243 var5 = class_746.method_73189();
      float var10 = class_746.method_36454();
      ((EventPlayerUpdate)var20).ϣ = var10;
      float var11 = class_746.method_36455();
      ((EventPlayerUpdate)var20).ӳ = var11;
      double var12 = var5.field_1352;
      ((EventPlayerUpdate)var20).ͷ = var12;
      double var14 = var5.field_1351;
      var21.з = var14;
      double var16 = var5.field_1350;
      var21.Ϟ = var16;
      boolean var18 = class_746.method_24828();
      ((EventPlayerUpdate)var20).Ј = var18;
      boolean var19 = var20.field_5976;
      var21.Ҩ = var19;
      EventPlayerUpdate var4 = var21;
      if (var4 != null) {
         Setting.Ǭ(true);
      }
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public boolean isOnGround() {
      return this.Ј;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_746 getPlayer() {
      return this.ȇ;
   }

   public void setX(double var1) {
      double var9 = var1;
      this.ͷ = var9;
   }

   public double getY() {
      return this.з;
   }

   public boolean getHorizontalCollision() {
      return this.Ҩ;
   }
}
