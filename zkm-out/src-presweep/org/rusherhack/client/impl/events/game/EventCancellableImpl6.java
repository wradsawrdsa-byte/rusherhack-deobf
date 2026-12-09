package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1011;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class EventCancellableImpl6 extends EventCancellable {
   private final class_1011 EventCancellableImpl;
   private static Setting[] E;

   public EventCancellableImpl6(class_1011 var1) {
      class_1011 var5 = var1;
      EventCancellableImpl6 var6 = this;
      Ï();
      super();
      var6.EventCancellableImpl = var5;
   }

   public class_1011 Ѩ() {
      return this.EventCancellableImpl;
   }

   public static void Ə(Setting[] var0) {
      E = var0;
   }

   public static Setting[] Ï() {
      return E;
   }

   static {
      if (Ï() != null) {
         Ə(new Setting[5]);
      }
   }
}
