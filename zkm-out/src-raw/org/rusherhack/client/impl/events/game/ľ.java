package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1657;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class ľ extends Event {
   private final class_1657 Ӡ;
   private static Setting[] ϸ;

   public class_1657 Ä() {
      return this.Ӡ;
   }

   public ľ(class_1657 var1) {
      class_1657 var2 = var1;
      ľ var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.Ӡ = var2;
   }

   public int ɋ() {
      return class_1657.method_5628();
   }

   public static void ϧ(Setting[] var0) {
      ϸ = var0;
   }

   public static Setting[] Ƴ() {
      return ϸ;
   }

   static {
      if (Ƴ() == null) {
         ϧ(new Setting[5]);
      }
   }
}
