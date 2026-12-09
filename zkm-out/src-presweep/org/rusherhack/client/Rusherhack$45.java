package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;

public final class Rusherhack$45 {
   private final int Module_B25C0B;
   private final String C_0183;

   public String Ҡ() {
      return this.C_0183;
   }

   public int EventCancellableImpl10() {
      return this.Module_B25C0B;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$45 && java.util.Objects.equals(this.C_0183, ((Rusherhack$45)var2).C_0183) && java.util.Objects.equals(this.Module_B25C0B, ((Rusherhack$45)var2).Module_B25C0B));
   }

   public Rusherhack$45(String var1, int var2) {
      int var3 = var2;
      Rusherhack$45 var4 = this;
      super();
      var4.C_0183 = var1;
      var4.Module_B25C0B = var3;
   }
}
