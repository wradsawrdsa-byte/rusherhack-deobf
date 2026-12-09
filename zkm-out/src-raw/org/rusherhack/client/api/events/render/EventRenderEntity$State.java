package org.rusherhack.client.api.events.render;

import net.minecraft.class_10017;
import net.minecraft.class_1297;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$State extends Event {
   public final class_10017 renderState;
   public final float partialTicks;
   public final class_1297 entity;

   public class_10017 getRenderState() {
      return this.renderState;
   }

   public float getPartialTicks() {
      return this.partialTicks;
   }

   public EventRenderEntity$State(class_1297 var1, class_10017 var2, float var3) {
      float var4 = var3;
      EventRenderEntity$State var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>();
      var5.entity = var1;
      var5.renderState = var2;
      var5.partialTicks = var4;
   }

   public class_1297 getEntity() {
      return this.entity;
   }
}
