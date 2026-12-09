package org.rusherhack.client.impl;

import java.util.function.Predicate;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5632;
import net.minecraft.class_5684;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.utils.InputUtils;

public abstract class RusherhackImpl33 implements class_5684, class_5632 {
   private class_1799 RusherhackImpl14;
   private final Predicate<class_1799> RichTextView$2;
   private static int ǡ;

   public abstract void Rusherhack$103(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9);

   public RusherhackImpl33(Predicate<class_1799> var1) {
      Predicate var9 = var1;
      RusherhackImpl33 var10 = this;
      super();
      class_1799 var8 = class_1799.field_8037;
      var10.RusherhackImpl14 = var8;
      var10.RichTextView$2 = var9;
   }

   public boolean Module_C74C76(class_1799 var1) {
      int var4 = RusherhackImpl10();
      class_1799 var10 = var1;
      RusherhackImpl33 var11 = this;
      if (Predicate.test(var10)) {
         int var10001 = 3 & 5;
         class_1799 var9 = var10;
         var11.RusherhackImpl14 = var9;
         boolean var12 = true;
         return (var10001 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public class_1799 Υ() {
      return this.RusherhackImpl14;
   }

   @Override
   public void method_32666(class_327 var1, int var2, int var3, int var4, int var5, class_332 var6) {
      class_332 var25 = var6;
      Matrix3x2fStack var26 = class_332.method_51448();
      double var9 = InputUtils.getMouseX();
      double var11 = InputUtils.getMouseY();
      double var10004 = var2;
      double var10005 = var3;
      double var17 = var11;
      double var19 = var9;
      double var21 = var10005;
      double var23 = var10004;
      Matrix3x2fStack var24 = var26;
      Rusherhack$103(var25, var24, var23, var21, var19, var17);
   }

   public Predicate<class_1799> C_0109() {
      return this.RichTextView$2;
   }

   public float RusherhackImpl14() {
      return 1.0F;
   }

   public static void ArgImpl5(int var0) {
      ǡ = var0;
   }

   public static int RusherhackImpl10() {
      return ǡ;
   }

   public static int Ӆ() {
      int var0 = RusherhackImpl10();
      return var0 == 0 ? 29 : 0;
   }

   static {
      if (Ӆ() == 0) {
         ArgImpl5(2);
      }
   }
}
