package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.theme.ThemeBase;

public final class о extends Ĩ {
   private final IGraphic Ƹ;
   private final Ǧ в;
   private final double ʥ;
   private final String Ć;
   private final Function<Ǧ, Boolean> Ǡ;
   private long ҋ;
   private static final Map f = new HashMap(13);

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      о var33 = this;
      Ĩ.З();
      IRenderer2D var32 = Ĩ.getRenderer();
      Ө();
      IRenderer2D.drawRectangle(ƣ(), (double)2.0F, (double)Color.BLACK, (double)Color.getRGB(), (float)Մ.Ւ, (int)ThemeBase.getPrimaryColor(), Color.getRGB());
      double var10010 = var33.ʥ;
      Object var10011 = var33.Ɣ;
      double var10013 = Ө();
      double var15 = ƣ();
      о var17 = var33;
      double var19 = var10013;
      о var21 = var33;
      IRenderer2D.drawGraphicRectangle((IGraphic)var10011, (double)var21, var19, (double)var17, var15);
      double var8 = var10010;
      long var9;
      long var37;
      о var35 = (var37 = (var9 = System.currentTimeMillis() - var33.ҋ) - 2000L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
      if (var8 != false) {
         if (var35 <= 0) {
            float var34 = 1.0F - (float)(var9 - 1000L) / 1000.0F;
            Object var36 = var33.Ɣ;
            double var10015 = Ө();
            double var10017 = ƣ();
            double var22 = 0.0;
            float var23 = var34;
            double var25 = var10017;
            о var27 = var33;
            double var29 = var10015;
            о var31 = var33;
            IRenderer2D.drawGraphicRectangle((IGraphic)var36, (double)var31, var29, (double)var27, var25, var23, var22);
         }

         var35 = var33;
         isHovered(var2, var4);
      }

      if (var35 != 0) {
         Մ.ӥ(var33.Ć);
      }
   }

   @Override
   public boolean isHovered(double param1, double param3) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/Ĩ.ĕ ()Z
      // 03: istore 7
      // 05: dload 1
      // 06: aload 0
      // 07: checkcast org/rusherhack/client/impl/Ĩ
      // 0a: getfield org/rusherhack/client/impl/Ĩ.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0d: invokestatic org/rusherhack/client/impl/ŝ.Ʈ ()D
      // 10: aload 0
      // 11: checkcast org/rusherhack/client/impl/о
      // 14: getfield org/rusherhack/client/impl/о.ʥ D
      // 17: dadd
      // 18: dcmpl
      // 19: iload 7
      // 1b: ifne d7
      // 1e: iflt d3
      // 21: goto 2b
      // 24: checkcast net/minecraft/class_151
      // 27: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a: athrow
      // 2b: dload 1
      // 2c: aload 0
      // 2d: checkcast org/rusherhack/client/impl/Ĩ
      // 30: getfield org/rusherhack/client/impl/Ĩ.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 33: invokestatic org/rusherhack/client/impl/ŝ.Ʈ ()D
      // 36: aload 0
      // 37: checkcast org/rusherhack/client/impl/о
      // 3a: getfield org/rusherhack/client/impl/о.ʥ D
      // 3d: dadd
      // 3e: aload 0
      // 3f: invokestatic org/rusherhack/client/impl/о.Ө ()D
      // 42: dadd
      // 43: dcmpg
      // 44: iload 7
      // 46: ifne d7
      // 49: goto 53
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifgt d3
      // 56: goto 60
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: dload 3
      // 61: aload 0
      // 62: checkcast org/rusherhack/client/impl/Ĩ
      // 65: getfield org/rusherhack/client/impl/Ĩ.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 68: invokestatic org/rusherhack/client/impl/ŝ.ü ()D
      // 6b: aload 0
      // 6c: checkcast org/rusherhack/client/impl/Ĩ
      // 6f: getfield org/rusherhack/client/impl/Ĩ.Ɣ D
      // 72: dadd
      // 73: dcmpl
      // 74: iload 7
      // 76: ifne d7
      // 79: goto 83
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: iflt d3
      // 86: goto 90
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: dload 3
      // 91: aload 0
      // 92: checkcast org/rusherhack/client/impl/Ĩ
      // 95: getfield org/rusherhack/client/impl/Ĩ.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 98: invokestatic org/rusherhack/client/impl/ŝ.ü ()D
      // 9b: aload 0
      // 9c: checkcast org/rusherhack/client/impl/Ĩ
      // 9f: getfield org/rusherhack/client/impl/Ĩ.Ɣ D
      // a2: dadd
      // a3: aload 0
      // a4: invokestatic org/rusherhack/client/impl/о.ƣ ()D
      // a7: dadd
      // a8: dcmpg
      // a9: iload 7
      // ab: ifne d7
      // ae: goto b8
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: ifgt d3
      // bb: goto c5
      // be: checkcast net/minecraft/class_151
      // c1: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c4: athrow
      // c5: bipush 3
      // c6: bipush 5
      // c7: iand
      // c8: dup
      // c9: dup
      // ca: pop2
      // cb: ireturn
      // cc: checkcast net/minecraft/class_151
      // cf: invokestatic org/rusherhack/client/impl/о.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d2: athrow
      // d3: bipush 0
      // d4: bipush 1
      // d5: dup
      // d6: pop2
      // d7: ireturn
   }

   @Override
   public double ƣ() {
      return 12.0;
   }

   @Override
   public double Ө() {
      return 12.0;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = Ĩ.З();
      о var15 = this;
      Boolean var10001 = (Boolean)Function.apply(var15.в);
      if (Boolean.booleanValue()) {
         long var13 = System.currentTimeMillis();
         var15.ҋ = var13;
      }

      boolean var10004 = true;
      return true;
   }

   public о(Չ var1, String var2, double var3, double var5, Չ var7, Ǧ var8, Function var9, IGraphic var10) {
      IGraphic var19 = var10;
      о var20 = this;
      this(var1, var5, var7);
      long var17 = 0L;
      var20.ҋ = var17;
      var20.Ć = var2;
      var20.ʥ = var3;
      var20.в = var8;
      var20.Ǡ = var9;
      var20.Ƹ = var19;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
