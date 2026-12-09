package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1657;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class EventImpl10 extends Event {
   private final class_1657 Ӡ;
   private static Setting[] Module_82D0B9;

   public class_1657 Ä() {
      return this.Ӡ;
   }

   public EventImpl10(class_1657 var1) {
      class_1657 var2 = var1;
      EventImpl10 var3 = this;
      super();
      var3.Ӡ = var2;
   }

   public int ɋ() {
      return class_1657.method_5628();
   }

   public static void C_03E7(Setting[] var0) {
      Module_82D0B9 = var0;
   }

   public static Setting[] Ƴ() {
      return Module_82D0B9;
   }

   static {
      if (Ƴ() == null) {
         C_03E7(new Setting[5]);
      }
   }
}
