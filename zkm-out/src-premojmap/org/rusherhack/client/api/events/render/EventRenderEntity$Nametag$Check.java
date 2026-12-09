package org.rusherhack.client.api.events.render;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.Event;

public final class EventRenderEntity$Nametag$Check extends Event {
   private final class_1297 member_0196;
   private boolean field_011F;

   public boolean shouldShowName() {
      return this.field_011F;
   }

   public EventRenderEntity$Nametag$Check(class_1297 var1, boolean var2) {
      boolean var10 = var2;
      EventRenderEntity$Nametag$Check var11 = this;
      super();
      var11.member_0196 = var1;
      boolean var9 = var10;
      var11.field_011F = var9;
   }

   public class_1297 getEntity() {
      return this.member_0196;
   }

   public void setShouldShowName(boolean var1) {
      boolean var9 = var1;
      EventRenderEntity$Nametag$Check var10 = this;
      boolean var8 = var9;
      var10.field_011F = var8;
   }
}
