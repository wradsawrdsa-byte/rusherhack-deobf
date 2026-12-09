package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_3850;

public final class Rusherhack$98 {
   public final long member_0526;
   public final class_3850 member_01B5;

   public Rusherhack$98(long var1, class_3850 var3) {
      class_3850 var4 = var3;
      Rusherhack$98 var5 = this;
      super();
      var5.member_0526 = var1;
      var5.member_01B5 = var4;
   }

   public class_3850 Render$21() {
      return this.member_01B5;
   }

   public long Module_271E7A() {
      return this.member_0526;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$98 && java.util.Objects.equals(this.member_0526, ((Rusherhack$98)var2).member_0526) && java.util.Objects.equals(this.member_01B5, ((Rusherhack$98)var2).member_01B5));
   }
}
