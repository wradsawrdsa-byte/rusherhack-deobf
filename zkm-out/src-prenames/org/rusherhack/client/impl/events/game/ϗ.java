package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public final class ϗ extends EventCancellable {
   private final double Ć;
   private final double ě;
   private final class_1297 ľ;
   private static int[] Ǳ;

   public class_1297 ҭ() {
      return this.ľ;
   }

   public double Ȭ() {
      return this.ě;
   }

   public double Ԡ() {
      return this.Ć;
   }

   public ϗ(class_1297 var1, double var2, double var4) {
      class_1297 var9 = var1;
      ϗ var10 = this;
      ɝ();
      super();
      var10.ľ = var9;
      var10.ě = var2;
      var10.Ć = var4;
   }

   public static void X(int[] var0) {
      Ǳ = var0;
   }

   public static int[] ɝ() {
      return Ǳ;
   }

   static {
      if (ɝ() != null) {
         X(new int[4]);
      }
   }
}
