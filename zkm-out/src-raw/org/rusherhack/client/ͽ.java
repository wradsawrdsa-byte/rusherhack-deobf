package org.rusherhack.client;

import java.io.File;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.Έ;

public record ͽ() {
   private final File Ү;
   private final Έ Ϊ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ͽ,"Ү;Ϊ",ͽ::Ү,ͽ::Ϊ>(var1, var2);
   }

   public ͽ(File var1, Έ var2) {
      Έ var3 = var2;
      ͽ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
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
