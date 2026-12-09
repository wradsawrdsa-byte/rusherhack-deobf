package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1657;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class EventImpl10 extends Event {
   private final class_1657 member_04E0;
   private static Setting[] Module_82D0B9;

   public class_1657 member_00C4() {
      return this.member_04E0;
   }

   public EventImpl10(class_1657 var1) {
      class_1657 var2 = var1;
      EventImpl10 var3 = this;
      super();
      var3.member_04E0 = var2;
   }

   public int member_024B() {
      return class_1657.method_5628();
   }

   public static void C_03E7(Setting[] var0) {
      Module_82D0B9 = var0;
   }

   public static Setting[] member_01B3() {
      return Module_82D0B9;
   }

   static {
      if (member_01B3() == null) {
         C_03E7(new Setting[5]);
      }
   }
}
