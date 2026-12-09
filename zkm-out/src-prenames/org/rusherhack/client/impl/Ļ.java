package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_3850;

public final class ļ {
   public final long Ԧ;
   public final class_3850 Ƶ;

   public ļ(long var1, class_3850 var3) {
      class_3850 var4 = var3;
      ļ var5 = this;
      super();
      var5.Ԧ = var1;
      var5.Ƶ = var4;
   }

   public class_3850 ĩ() {
      return this.Ƶ;
   }

   public long ʟ() {
      return this.Ԧ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ļ && java.util.Objects.equals(this.Ԧ, ((ļ)var2).Ԧ) && java.util.Objects.equals(this.Ƶ, ((ļ)var2).Ƶ));
   }
}
