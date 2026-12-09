package org.rusherhack.client.impl.events.game;

import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.core.event.type.Event;

public final class Ϣ extends Event {
   private final class_639 Š;
   private final class_642 ԏ;
   private static boolean ԋ;

   public class_642 Ɏ() {
      return this.ԏ;
   }

   public Ϣ(class_639 var1, class_642 var2) {
      class_642 var6 = var2;
      Ϣ var7 = this;
      ș();
      super();
      var7.Š = var1;
      var7.ԏ = var6;
   }

   public class_639 ȥ() {
      return this.Š;
   }

   public static void ǹ(boolean var0) {
      ԋ = var0;
   }

   public static boolean ș() {
      return ԋ;
   }

   public static boolean Ԑ() {
      boolean var0 = ș();
      return !var0;
   }

   static {
      if (Ԑ()) {
         ǹ(true);
      }
   }
}
