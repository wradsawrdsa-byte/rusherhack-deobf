package org.rusherhack.client.api.events.player;

import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventPlayerUpdate extends EventCancellable {
   private double CommandImpl14;
   private float C_03E3;
   private double field_03DE;
   private boolean C_04A8;
   private final class_746 C_0207;
   private float member_04F3;
   private boolean Render$3;
   private double member_0437;

   public double getZ() {
      return this.field_03DE;
   }

   public void setOnGround(boolean var1) {
      boolean var9 = var1;
      EventPlayerUpdate var10 = this;
      boolean var8 = var9;
      var10.Render$3 = var8;
   }

   public void setZ(double var1) {
      double var9 = var1;
      this.field_03DE = var9;
   }

   public void setHorizontalCollision(boolean var1) {
      boolean var9 = var1;
      EventPlayerUpdate var10 = this;
      boolean var8 = var9;
      var10.C_04A8 = var8;
   }

   public float getPitch() {
      return this.member_04F3;
   }

   public void setYaw(float var1) {
      float var9 = var1;
      EventPlayerUpdate var10 = this;
      float var8 = var9;
      var10.C_03E3 = var8;
   }

   public void setY(double var1) {
      double var9 = var1;
      this.member_0437 = var9;
   }

   public float getYaw() {
      return this.C_03E3;
   }

   public double getX() {
      return this.CommandImpl14;
   }

   public void setPitch(float var1) {
      float var9 = var1;
      EventPlayerUpdate var10 = this;
      float var8 = var9;
      var10.member_04F3 = var8;
   }

   public EventPlayerUpdate(class_746 var1) {
      class_746 var20 = var1;
      EventPlayerUpdate var21 = this;
      EventMove.Module_45F40C();
      super();
      var21.C_0207 = var20;
      class_243 var5 = class_746.method_73189();
      float var10 = class_746.method_36454();
      ((EventPlayerUpdate)var20).C_03E3 = var10;
      float var11 = class_746.method_36455();
      ((EventPlayerUpdate)var20).member_04F3 = var11;
      double var12 = var5.field_1352;
      ((EventPlayerUpdate)var20).CommandImpl14 = var12;
      double var14 = var5.field_1351;
      var21.member_0437 = var14;
      double var16 = var5.field_1350;
      var21.field_03DE = var16;
      boolean var18 = class_746.method_24828();
      ((EventPlayerUpdate)var20).Render$3 = var18;
      boolean var19 = var20.field_5976;
      var21.C_04A8 = var19;
      EventPlayerUpdate var4 = var21;
      if (var4 != null) {
         Setting.member_01EC(true);
      }
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public boolean isOnGround() {
      return this.Render$3;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public class_746 getPlayer() {
      return this.C_0207;
   }

   public void setX(double var1) {
      double var9 = var1;
      this.CommandImpl14 = var9;
   }

   public double getY() {
      return this.member_0437;
   }

   public boolean getHorizontalCollision() {
      return this.C_04A8;
   }
}
