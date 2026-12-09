package org.rusherhack.client;

import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.class_239;
import net.minecraft.class_243;

public record ѷ() {
   private final List<class_243> Ϭ;
   private final class_239 ƃ;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ѷ,"Ϭ;ƃ",ѷ::Ϭ,ѷ::ƃ>(var1, var2);
   }

   public ѷ(List<class_243> var1, class_239 var2) {
      class_239 var3 = var2;
      ѷ var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ϭ = var1;
      var4.ƃ = var3;
   }

   public List<class_243> ռ() {
      return this.Ϭ;
   }

   public class_239 ʬ() {
      return this.ƃ;
   }
}
