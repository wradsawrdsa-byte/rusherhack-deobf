package org.rusherhack.client.api.events.client.chat;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventAddChat extends EventCancellable {
   private class_2561 ResizeableHudElementImpl4;
   private static Setting[] ŏ;

   public EventAddChat(class_2561 var1) {
      class_2561 var10 = var1;
      EventAddChat var11 = this;
      Ԕ();
      super();
      class_2561 var9 = var10;
      var11.ResizeableHudElementImpl4 = var9;
   }

   public void setChatComponent(class_2561 var1) {
      class_2561 var9 = var1;
      EventAddChat var10 = this;
      class_2561 var8 = var9;
      var10.ResizeableHudElementImpl4 = var8;
   }

   public class_2561 getChatComponent() {
      return this.ResizeableHudElementImpl4;
   }

   public static void C_0473(Setting[] var0) {
      ŏ = var0;
   }

   public static Setting[] Ԕ() {
      return ŏ;
   }

   static {
      if (Ԕ() != null) {
         C_0473(new Setting[4]);
      }
   }
}
