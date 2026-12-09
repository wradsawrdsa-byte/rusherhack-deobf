package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;

public final class Render$5 {
   private final int C_022D;
   private final int BindSetting$2;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$5 && java.util.Objects.equals(this.BindSetting$2, ((Render$5)var2).BindSetting$2) && java.util.Objects.equals(this.C_022D, ((Render$5)var2).C_022D));
   }

   public Render$5(int var1, int var2) {
      int var3 = var2;
      Render$5 var4 = this;
      super();
      var4.BindSetting$2 = var1;
      var4.C_022D = var3;
   }

   public int AbstractCommand$4() {
      return this.C_022D;
   }

   public int ԇ() {
      return this.BindSetting$2;
   }
}
