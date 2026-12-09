package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1511;

public final class Ж {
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
      super();
      var4.Ȓ = var1;
      var4.ę = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ж && java.util.Objects.equals(this.Ȓ, ((Ж)var2).Ȓ) && java.util.Objects.equals(this.ę, ((Ж)var2).ę));
   }
}
