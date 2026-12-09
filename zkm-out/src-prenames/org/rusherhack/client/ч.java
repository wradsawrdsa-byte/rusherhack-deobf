package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;

public final class ч {
   private final int І;
   private final String ƃ;

   public String Ҡ() {
      return this.ƃ;
   }

   public int Ȭ() {
      return this.І;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ч && java.util.Objects.equals(this.ƃ, ((ч)var2).ƃ) && java.util.Objects.equals(this.І, ((ч)var2).І));
   }

   public ч(String var1, int var2) {
      int var3 = var2;
      ч var4 = this;
      super();
      var4.ƃ = var1;
      var4.І = var3;
   }
}
