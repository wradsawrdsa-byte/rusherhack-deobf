package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import net.minecraft.class_4588;

public final class ĩ implements class_4588 {
   private final int ý;
   private final class_4588 Ē;
   private static String ԅ;

   @Override
   public class_4588 method_22914(float var1, float var2, float var3) {
      return this;
   }

   @Override
   public class_4588 method_22912(float var1, float var2, float var3) {
      String var6 = Ԑ();
      float var7 = var3;
      ĩ var8 = this;
      ĩ var9 = var8;
      if (var6 != null) {
         if (var8.Ē != null) {
            class_4588.method_22912(var1, var2, var7);
            class_4588.method_39415(var8.ý);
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
      return var2 == this || (var2 instanceof ĩ && java.util.Objects.equals(this.Ē, ((ĩ)var2).Ē) && java.util.Objects.equals(this.ý, ((ĩ)var2).ý));
   }

   public int Ŋ() {
      return this.ý;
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
      String var5 = Ԑ();
      float var6 = var2;
      ĩ var7 = this;
      ĩ var8 = var7;
      if (var5 != null) {
         if (var7.Ē != null) {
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

   public ĩ(class_4588 var1, int var2) {
      int var3 = var2;
      ĩ var4 = this;
      super();
      var4.Ē = var1;
      var4.ý = var3;
   }

   public class_4588 ɼ() {
      return this.Ē;
   }

   public static void Ǳ(String var0) {
      ԅ = var0;
   }

   public static String Ԑ() {
      return ԅ;
   }

   static {
      if (Ԑ() == null) {
         Ǳ("wio8l");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
