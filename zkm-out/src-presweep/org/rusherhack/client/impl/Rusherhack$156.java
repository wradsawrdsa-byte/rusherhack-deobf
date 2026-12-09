package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$156 extends ClickableImpl {
   public boolean Ʒ;
   public float Ĭ;

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      boolean var8;
      Object var10001;
      var8 = ClickableImpl.З();
      var20 = this;
      IRenderer2D var19 = ClickableImpl.getRenderer();
      ColorSetting var21 = var20.Ƣ.CommandImpl6;
      var10001 = var20.Ʒ;
      label49:
      if (var8) {
         if (var20.Ʒ) {
            var10001 = (int)var21;
            boolean var10002 = ColorSetting.isRainbow();
            if (!var8) {
               break label49;
            }

            if (var10002) {
               int var10003 = 3 & 4;
               boolean var10005 = true;
               int var17 = var10003;
               var20.Ʒ = (var17 != 0);
            }
         }

         var10001 = var20.Ʒ;
      }

      if (var8) {
         if (var10001 != 0) {
            double var9 = PanelItemBaseImpl.EventImpl11();
            double var28 = var2 - var9;
            double var11 = MathUtils.clamp(0.0, (double)var20, ClickableImpl.RichTextView$2() - 1.0);
            float var22 = (float)(var20 / ClickableImpl.RichTextView$2());
            float var18;
            float var32 = var18 = var22;
            var20.Ĭ = var18;
            ColorSetting.setHue(var32);
         }

         var10001 = (int)Color.getHSBColor(0.0F, 1.0F, 1.0F);
         Color.getRGB();
      }

      Object var23 = var10001;
      var10001 = 3 ^ 3;
      boolean var29 = true;
      double var10 = var26;

      while (true) {
         var26 = (double)var26;
         if (!(var20 < ClickableImpl.RichTextView$2())) {
            var30 = Ν();
            break;
         }

         int var33 = 5 >> 2;
         double var27 = (double)(var10 + (5 >> 2));
         var30 = (float)(var20 / ClickableImpl.RichTextView$2());
         if (!var8) {
            break;
         }

         Color.getHSBColor(var30, 1.0F, 1.0F);
         Object var25 = Color.getRGB();
         double var34 = (double)var10;
         double var10006 = var20.Ɣ;
         double var10007 = (float)var10 + 1.0F;
         double var10011 = ƣ();
         Object var10012 = var23;
         var10++;
         var23 = var25;
         IRenderer2D.drawGradientRectangle(var10006, var10007, 0.0, 1.100000023841858, (double)var20, var10011, (int)var10012, (int)var25);
      }

      double var31 = var30;
      var10 = var20 * ClickableImpl.RichTextView$2();
      double var35 = var10 - 0.75;
      boolean var36 = true;
      IRenderer2D.drawRectangle(var35, var20.Ɣ, 1.0, 6.0, -1);
   }

   public float Ν() {
      boolean var3 = ClickableImpl.З();
      Object var10000 = this;
      if (var3) {
         var10000 = this.Ƣ.CommandImpl6;
         if (ColorSetting.isRainbow()) {
            return ColorSetting.getHue();
         }
      }

      return ((Rusherhack$156)var10000).Ĭ;
   }

   public Rusherhack$156(Չ var1, double var2, Չ var4) {
      Չ var13 = var4;
      Rusherhack$156 var14 = this;
      int var10003 = 3 ^ 3;
      this(var1, var2, var13);
      boolean var10005 = true;
      int var11 = var10003;
      var14.Ʒ = (var11 != 0);
      ColorSetting var10001 = var14.Ƣ.CommandImpl6;
      float var12 = ColorSetting.getHue();
      ((Rusherhack$156)var10001).Ĭ = var12;
   }

   @Override
   public double ƣ() {
      return 6.0;
   }

   public int RusherhackImpl11(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/ClickableImpl.З ()Z
      // 03: istore 7
      // 05: dload 1
      // 06: dconst_0
      // 07: dcmpg
      // 08: iload 7
      // 0a: ifeq 8b
      // 0d: iflt 7d
      // 10: goto 1a
      // 13: checkcast net/minecraft/class_151
      // 16: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19: athrow
      // 1a: dload 1
      // 1b: aload 0
      // 1c: invokestatic org/rusherhack/client/impl/ClickableImpl.RichTextView$2 ()D
      // 1f: dcmpl
      // 20: iload 7
      // 22: ifeq 8b
      // 25: goto 2f
      // 28: checkcast net/minecraft/class_151
      // 2b: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e: athrow
      // 2f: ifgt 7d
      // 32: goto 3c
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: dload 3
      // 3d: dconst_0
      // 3e: dcmpg
      // 3f: iload 7
      // 41: ifeq 8b
      // 44: goto 4e
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: iflt 7d
      // 51: goto 5b
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: dload 3
      // 5c: aload 0
      // 5d: invokestatic org/rusherhack/client/impl/ClickableImpl.RichTextView$2 ()D
      // 60: dcmpl
      // 61: iload 7
      // 63: ifeq aa
      // 66: goto 70
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: ifle 8c
      // 73: goto 7d
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: goto 8b
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/Rusherhack$156.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: ireturn
      // 8c: dload 1
      // 8d: aload 0
      // 8e: invokestatic org/rusherhack/client/impl/ClickableImpl.RichTextView$2 ()D
      // 91: ddiv
      // 92: dstore 1
      // 93: dconst_1
      // 94: dload 3
      // 95: aload 0
      // 96: invokestatic org/rusherhack/client/impl/ClickableImpl.RichTextView$2 ()D
      // 99: ddiv
      // 9a: dsub
      // 9b: dstore 3
      // 9c: aload 0
      // 9d: checkcast org/rusherhack/client/impl/Rusherhack$156
      // a0: getfield org/rusherhack/client/impl/Rusherhack$156.Ĭ F
      // a3: dload 1
      // a4: d2f
      // a5: dload 3
      // a6: d2f
      // a7: invokestatic java/awt/Color.HSBtoRGB (FFF)I
      // aa: ireturn
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var13 = var5;
      Rusherhack$156 var14 = this;
      int var15 = 2 ^ 3;
      int var12 = 3 & 5;
      var14.Ʒ = (var12 != 0);
      var14.mouseClicked(var1, var3, var13);
      boolean var10002 = true;
      return (var15 != 0);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Rusherhack$156 var13 = this;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var12 = var10001;
      var13.Ʒ = (var12 != 0);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
