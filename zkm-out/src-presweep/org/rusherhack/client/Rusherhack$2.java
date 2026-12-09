package org.rusherhack.client;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.RusherhackImpl31;

public final class Rusherhack$2 {
   private final File Rusherhack$14;
   private final RusherhackImpl31 Ϊ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$2 && java.util.Objects.equals(this.Rusherhack$14, ((Rusherhack$2)var2).Rusherhack$14) && java.util.Objects.equals(this.Ϊ, ((Rusherhack$2)var2).Ϊ));
   }

   public Rusherhack$2(File var1, RusherhackImpl31 var2) {
      RusherhackImpl31 var3 = var2;
      Rusherhack$2 var4 = this;
      super();
      var4.Rusherhack$14 = var1;
      var4.Ϊ = var3;
   }

   public RusherhackImpl31 R() {
      return this.Ϊ;
   }

   public File Ɵ() {
      return this.Rusherhack$14;
   }
}
