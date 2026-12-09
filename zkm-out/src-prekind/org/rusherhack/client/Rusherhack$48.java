package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.class_239;
import net.minecraft.class_243;

public final class Rusherhack$48 {
   private final List<class_243> C_03EC;
   private final class_239 C_0183;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$48 && java.util.Objects.equals(this.C_03EC, ((Rusherhack$48)var2).C_03EC) && java.util.Objects.equals(this.C_0183, ((Rusherhack$48)var2).C_0183));
   }

   public Rusherhack$48(List<class_243> var1, class_239 var2) {
      class_239 var3 = var2;
      Rusherhack$48 var4 = this;
      super();
      var4.C_03EC = var1;
      var4.C_0183 = var3;
   }

   public List<class_243> Rusherhack$43() {
      return this.C_03EC;
   }

   public class_239 Module_1ECB3E() {
      return this.C_0183;
   }
}
