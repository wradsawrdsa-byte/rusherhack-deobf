package org.rusherhack.client.api.events.render;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$Nametag$Check extends Event {
   private final class_1297 Ɩ;
   private boolean ğ;

   public boolean shouldShowName() {
      return this.ğ;
   }

   public EventRenderEntity$Nametag$Check(class_1297 var1, boolean var2) {
      boolean var10 = var2;
      EventRenderEntity$Nametag$Check var11 = this;
      var11./* $VF: Unable to resugar constructor */<init>();
      var11.Ɩ = var1;
      boolean var9 = var10;
      var11.ğ = var9;
   }

   public class_1297 getEntity() {
      return this.Ɩ;
   }

   public void setShouldShowName(boolean var1) {
      boolean var9 = var1;
      EventRenderEntity$Nametag$Check var10 = this;
      boolean var8 = var9;
      var10.ğ = var8;
   }
}
