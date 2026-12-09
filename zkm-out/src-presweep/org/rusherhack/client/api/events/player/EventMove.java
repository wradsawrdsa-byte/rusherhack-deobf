package org.rusherhack.client.api.events.player;

import net.minecraft.class_243;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public class EventMove extends EventCancellable {
   private double C_0290;
   private double PanelItemBaseImpl;
   private double B;
   private static String ѿ;

   public double getX() {
      return this.C_0290;
   }

   public void setY(double var1) {
      double var9 = var1;
      this.B = var9;
   }

   public class_243 getMotion() {
      return new class_243(this.C_0290, this.B, this.PanelItemBaseImpl);
   }

   public void setX(double var1) {
      double var9 = var1;
      this.C_0290 = var9;
   }

   public void setMotion(class_243 var1) {
      class_243 var2 = var1;
      setMotion(var2.field_1352, var2.field_1351, var2.field_1350);
   }

   public EventMove(class_243 var1) {
      class_243 var2 = var1;
      EventMove var3 = this;
      super();
      setMotion(var2);
   }

   public double getZ() {
      return this.PanelItemBaseImpl;
   }

   public void setMotion(double var1, double var3, double var5) {
      double var13 = var1;
      this.C_0290 = var13;
      double var15 = var3;
      this.B = var15;
      double var17 = var5;
      this.PanelItemBaseImpl = var17;
   }

   public void setZ(double var1) {
      double var9 = var1;
      this.PanelItemBaseImpl = var9;
   }

   public double getY() {
      return this.B;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public static void x(String var0) {
      ѿ = var0;
   }

   public static String Module_45F40C() {
      return ѿ;
   }

   static {
      if (Module_45F40C() != null) {
         x("LDlXFb");
      }
   }
}
