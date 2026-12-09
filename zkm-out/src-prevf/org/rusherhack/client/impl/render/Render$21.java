package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_4588;

public final class Render$21 implements class_4588 {
   private final int member_00FD;
   private final class_4588 member_0112;
   private static String ArgImpl12;

   @Override
   public class_4588 method_22914(float var1, float var2, float var3) {
      return this;
   }

   @Override
   public class_4588 method_22912(float var1, float var2, float var3) {
      String var6 = EventCancellableImpl2();
      float var7 = var3;
      Render$21 var8 = this;
      Render$21 var9 = var8;
      if (var6 != null) {
         if (var8.member_0112 != null) {
            class_4588.method_22912(var1, var2, var7);
            class_4588.method_39415(var8.member_00FD);
         }

         var9 = var8;
      }

      return var9;
   }

   @Override
   public class_4588 method_60796(int var1, int var2) {
      return this;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$21 && java.util.Objects.equals(this.member_0112, ((Render$21)var2).member_0112) && java.util.Objects.equals(this.member_00FD, ((Render$21)var2).member_00FD));
   }

   public int C_014A() {
      return this.member_00FD;
   }

   @Override
   public class_4588 method_22921(int var1, int var2) {
      return this;
   }

   @Override
   public class_4588 method_75298(float var1) {
      return this;
   }

   @Override
   public class_4588 method_1336(int var1, int var2, int var3, int var4) {
      return this;
   }

   @Override
   public class_4588 method_22913(float var1, float var2) {
      String var5 = EventCancellableImpl2();
      float var6 = var2;
      Render$21 var7 = this;
      Render$21 var8 = var7;
      if (var5 != null) {
         if (var7.member_0112 != null) {
            class_4588.method_22913(var1, var6);
         }

         var8 = var7;
      }

      return var8;
   }

   @Override
   public class_4588 method_39415(int var1) {
      return this;
   }

   public Render$21(class_4588 var1, int var2) {
      int var3 = var2;
      Render$21 var4 = this;
      super();
      var4.member_0112 = var1;
      var4.member_00FD = var3;
   }

   public class_4588 RenderImpl2() {
      return this.member_0112;
   }

   public static void member_01F1(String var0) {
      ArgImpl12 = var0;
   }

   public static String EventCancellableImpl2() {
      return ArgImpl12;
   }

   static {
      if (EventCancellableImpl2() == null) {
         member_01F1("wio8l");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
