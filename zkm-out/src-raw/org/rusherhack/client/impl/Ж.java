package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1511;

public record Ж() {
   public final float ę;
   public final class_1511 Ȓ;

   public class_1511 ɟ() {
      return this.Ȓ;
   }

   public float Ʒ() {
      return this.ę;
   }

   public Ж(class_1511 var1, float var2) {
      float var3 = var2;
      Ж var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ȓ = var1;
      var4.ę = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",Ж,"Ȓ;ę",Ж::Ȓ,Ж::ę>(var1, var2);
   }
}
