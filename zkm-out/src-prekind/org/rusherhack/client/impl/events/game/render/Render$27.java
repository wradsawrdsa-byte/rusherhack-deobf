package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_2394;
import net.minecraft.class_703;
import org.jetbrains.annotations.Nullable;

public final class Render$27 extends EventCancellableImpl11 {
   private final double C_04D8;
   private final double Module_D18B59;
   @Nullable
   private final class_2394 C_0254;
   @Nullable
   private final class_703 C_01AB;
   private final double C_0546;

   public double Rusherhack$138() {
      return this.C_04D8;
   }

   public class_703 C_019A() {
      return this.C_01AB;
   }

   public class_2394 C_04D6() {
      return this.C_0254;
   }

   public Render$27(class_703 var1, double var2, double var4, double var6) {
      class_703 var8 = var1;
      Render$27 var9 = this;
      super();
      var9.C_0254 = null;
      var9.C_01AB = var8;
      var9.C_0546 = var2;
      var9.Module_D18B59 = var4;
      var9.C_04D8 = var6;
   }

   public Render$27(class_2394 var1, double var2, double var4, double var6) {
      class_2394 var8 = var1;
      Render$27 var9 = this;
      super();
      var9.C_0254 = var8;
      var9.C_01AB = null;
      var9.C_0546 = var2;
      var9.Module_D18B59 = var4;
      var9.C_04D8 = var6;
   }

   public double C_04B8() {
      return this.C_0546;
   }

   public double c() {
      return this.Module_D18B59;
   }
}
