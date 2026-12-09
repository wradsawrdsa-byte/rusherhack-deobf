package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_3850;

public final class Rusherhack$98 {
   public final long Ԧ;
   public final class_3850 Ƶ;

   public Rusherhack$98(long var1, class_3850 var3) {
      class_3850 var4 = var3;
      Rusherhack$98 var5 = this;
      super();
      var5.Ԧ = var1;
      var5.Ƶ = var4;
   }

   public class_3850 Render$21() {
      return this.Ƶ;
   }

   public long Module_271E7A() {
      return this.Ԧ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$98 && java.util.Objects.equals(this.Ԧ, ((Rusherhack$98)var2).Ԧ) && java.util.Objects.equals(this.Ƶ, ((Rusherhack$98)var2).Ƶ));
   }
}
