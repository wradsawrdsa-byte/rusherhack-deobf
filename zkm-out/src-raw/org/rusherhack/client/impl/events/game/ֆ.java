package org.rusherhack.client.impl.events.game;

import net.minecraft.class_304;
import org.rusherhack.core.event.type.Event;

public abstract class ֆ extends Event {
   private final class_304 ր;
   private static boolean Ŏ;

   public class_304 Ŷ() {
      return this.ր;
   }

   public ֆ(class_304 var1) {
      class_304 var2 = var1;
      ֆ var3 = this;
      ʤ();
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.ր = var2;
   }

   public static void ľ(boolean var0) {
      Ŏ = var0;
   }

   public static boolean д() {
      return Ŏ;
   }

   public static boolean ʤ() {
      boolean var0 = д();
      return !var0;
   }

   static {
      if (!ʤ()) {
         ľ(true);
      }
   }
}
