package org.rusherhack.client.api.events.player;

import net.minecraft.class_241;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventTravel extends Event {
   private float ColorSetting$8;
   private float Ŵ;
   private final EventTravel$Action g;

   public class_241 getRotationVector() {
      return new class_241(this.ColorSetting$8, this.Ŵ);
   }

   public float getYaw() {
      return this.Ŵ;
   }

   public EventTravel(class_241 var1, EventTravel$Action var2) {
      EventTravel$Action var11 = var2;
      EventTravel var12 = this;
      super();
      float var9 = var1.field_1342;
      var12.Ŵ = var9;
      float var10 = var1.field_1343;
      var12.ColorSetting$8 = var10;
      var12.g = var11;
   }

   public EventTravel$Action getAction() {
      return this.g;
   }

   public void setYaw(float var1) {
      float var9 = var1;
      EventTravel var10 = this;
      float var8 = var9;
      var10.Ŵ = var8;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }

   public void setPitch(float var1) {
      float var9 = var1;
      EventTravel var10 = this;
      float var8 = var9;
      var10.ColorSetting$8 = var8;
   }

   public float getPitch() {
      return this.ColorSetting$8;
   }
}
