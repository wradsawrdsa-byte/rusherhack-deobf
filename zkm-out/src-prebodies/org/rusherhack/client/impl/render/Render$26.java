package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_11603;
import net.minecraft.class_11719;
import net.minecraft.class_11769;
import net.minecraft.class_377;
import net.minecraft.class_327.class_11602;

public final class Render$26 implements class_11602 {
   private final class_377 field_0398;

   public class_377 member_053A() {
      return this.field_0398;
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

   public Render$26(class_377 var1) {
      class_377 var2 = var1;
      Render$26 var3 = this;
      super();
      var3.field_0398 = var2;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$26 && java.util.Objects.equals(this.field_0398, ((Render$26)var2).field_0398));
   }
}
