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
      member_00CF();
      super();
      var6.EventCancellableImpl = var5;
   }

   public class_1011 member_0468() {
      return this.EventCancellableImpl;
   }

   public static void member_018F(Setting[] var0) {
      E = var0;
   }

   public static Setting[] member_00CF() {
      return E;
   }

   static {
      if (member_00CF() != null) {
         member_018F(new Setting[5]);
      }
   }
}
