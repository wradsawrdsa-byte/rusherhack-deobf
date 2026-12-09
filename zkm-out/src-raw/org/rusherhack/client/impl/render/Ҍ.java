package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_11603;
import net.minecraft.class_11719;
import net.minecraft.class_11769;
import net.minecraft.class_377;
import net.minecraft.class_327.class_11602;

public record Ҍ() implements class_11602 {
   private final class_377 Θ;

   public class_377 Ժ() {
      return this.Θ;
   }

   @Override
   public class_11769 method_73366() {
      return class_377.method_22943();
   }

   @Override
   public class_11603 method_72735(class_11719 var1) {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      return class_377.method_72788((var10001 != 0));
   }

   public Ҍ(class_377 var1) {
      class_377 var2 = var1;
      Ҍ var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.Θ = var2;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",Ҍ,"Θ",Ҍ::Θ>(var1, var2);
   }
}
