package org.rusherhack.client;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.Έ;

public final class ͽ {
   private final File Ү;
   private final Έ Ϊ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ͽ && java.util.Objects.equals(this.Ү, ((ͽ)var2).Ү) && java.util.Objects.equals(this.Ϊ, ((ͽ)var2).Ϊ));
   }

   public ͽ(File var1, Έ var2) {
      Έ var3 = var2;
      ͽ var4 = this;
      super();
      var4.Ү = var1;
      var4.Ϊ = var3;
   }

   public Έ R() {
      return this.Ϊ;
   }

   public File Ɵ() {
      return this.Ү;
   }
}
