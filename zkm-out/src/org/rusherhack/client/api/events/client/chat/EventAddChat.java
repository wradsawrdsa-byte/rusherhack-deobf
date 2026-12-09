package org.rusherhack.client.api.events.client.chat;

import net.minecraft.network.chat.Component;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventAddChat extends EventCancellable {
   private Component ResizeableHudElementImpl4;
   private static Setting[] field_014F;

   public EventAddChat(Component var1) {
      Component var10 = var1;
      EventAddChat var11 = this;
      member_0514();
      super();
      Component var9 = var10;
      var11.ResizeableHudElementImpl4 = var9;
   }

   public void setChatComponent(Component var1) {
      Component var9 = var1;
      EventAddChat var10 = this;
      Component var8 = var9;
      var10.ResizeableHudElementImpl4 = var8;
   }

   public Component getChatComponent() {
      return this.ResizeableHudElementImpl4;
   }

   public static void C_0473(Setting[] var0) {
      field_014F = var0;
   }

   public static Setting[] member_0514() {
      return field_014F;
   }

   static {
      if (member_0514() != null) {
         C_0473(new Setting[4]);
      }
   }
}
