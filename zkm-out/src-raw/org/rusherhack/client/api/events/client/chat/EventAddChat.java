package org.rusherhack.client.api.events.client.chat;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventAddChat extends EventCancellable {
   private class_2561 ǵ;
   private static Setting[] ŏ;

   public EventAddChat(class_2561 var1) {
      class_2561 var10 = var1;
      EventAddChat var11 = this;
      Ԕ();
      var11./* $VF: Unable to resugar constructor */<init>();
      class_2561 var9 = var10;
      var11.ǵ = var9;
   }

   public void setChatComponent(class_2561 var1) {
      class_2561 var9 = var1;
      EventAddChat var10 = this;
      class_2561 var8 = var9;
      var10.ǵ = var8;
   }

   public class_2561 getChatComponent() {
      return this.ǵ;
   }

   public static void ѳ(Setting[] var0) {
      ŏ = var0;
   }

   public static Setting[] Ԕ() {
      return ŏ;
   }

   static {
      if (Ԕ() != null) {
         ѳ(new Setting[4]);
      }
   }
}
