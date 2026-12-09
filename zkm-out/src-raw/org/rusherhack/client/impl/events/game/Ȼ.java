package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2248;
import org.rusherhack.core.event.type.Event;

public final class Ȼ extends Event {
   private final class_2248 Ŏ;
   private float ɵ;

   public void Ǐ(float var1) {
      float var9 = var1;
      Ȼ var10 = this;
      float var8 = var9;
      var10.ɵ = var8;
   }

   public class_2248 ҭ() {
      return this.Ŏ;
   }

   public Ȼ(class_2248 var1, float var2) {
      float var10 = var2;
      Ȼ var11 = this;
      var11./* $VF: Unable to resugar constructor */<init>();
      var11.Ŏ = var1;
      float var9 = var10;
      var11.ɵ = var9;
   }

   public float A() {
      return this.ɵ;
   }
}
