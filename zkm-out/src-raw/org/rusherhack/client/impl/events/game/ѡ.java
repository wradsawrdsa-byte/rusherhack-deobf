package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1011;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class ѡ extends EventCancellable {
   private final class_1011 Í;
   private static Setting[] E;

   public ѡ(class_1011 var1) {
      class_1011 var5 = var1;
      ѡ var6 = this;
      Ï();
      var6./* $VF: Unable to resugar constructor */<init>();
      var6.Í = var5;
   }

   public class_1011 Ѩ() {
      return this.Í;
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
