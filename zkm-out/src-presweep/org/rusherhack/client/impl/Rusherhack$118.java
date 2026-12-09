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

public final class Rusherhack$118 extends ClickableImpl {
   private final IGraphic Ƹ;
   private final Rusherhack$13 RusherhackImpl4;
   private final double Rusherhack$35;
   private final String Ć;
   private final Function<Rusherhack$13, Boolean> Module_EE8105;
   private long PopupWindow$5;
   private static final Map f = new HashMap(13);

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      Rusherhack$118 var33 = this;
      ClickableImpl.З();
      IRenderer2D var32 = ClickableImpl.getRenderer();
      RichTextView$2();
      IRenderer2D.drawRectangle(ƣ(), (double)2.0F, (double)Color.BLACK, (double)Color.getRGB(), (float)Մ.Ւ, (int)ThemeBase.getPrimaryColor(), Color.getRGB());
      double var10010 = var33.Rusherhack$35;
      Object var10011 = var33.Ɣ;
      double var10013 = RichTextView$2();
      double var15 = ƣ();
      Rusherhack$118 var17 = var33;
      double var19 = var10013;
      Rusherhack$118 var21 = var33;
      IRenderer2D.drawGraphicRectangle((IGraphic)var10011, (double)var21, var19, (double)var17, var15);
      double var8 = var10010;
      long var9;
      long var37;
      Rusherhack$118 var35 = (var37 = (var9 = System.currentTimeMillis() - var33.PopupWindow$5) - 2000L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
      if (var8 != false) {
         if (var35 <= 0) {
            float var34 = 1.0F - (float)(var9 - 1000L) / 1000.0F;
            Object var36 = var33.Ɣ;
            double var10015 = RichTextView$2();
            double var10017 = ƣ();
            double var22 = 0.0;
            float var23 = var34;
            double var25 = var10017;
            Rusherhack$118 var27 = var33;
            double var29 = var10015;
            Rusherhack$118 var31 = var33;
            IRenderer2D.drawGraphicRectangle((IGraphic)var36, (double)var31, var29, (double)var27, var25, var23, var22);
         }

         var35 = var33;
         isHovered(var2, var4);
      }

      if (var35 != 0) {
         Մ.Rusherhack$78(var33.Ć);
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
      // 00: invokestatic org/rusherhack/client/impl/ClickableImpl.Rusherhack$105 ()Z
      // 03: istore 7
      // 05: dload 1
      // 06: aload 0
      // 07: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0a: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0d: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.EventImpl11 ()D
      // 10: aload 0
      // 11: checkcast org/rusherhack/client/impl/Rusherhack$118
      // 14: getfield org/rusherhack/client/impl/Rusherhack$118.Rusherhack$35 D
      // 17: dadd
      // 18: dcmpl
      // 19: iload 7
      // 1b: ifne d7
      // 1e: iflt d3
      // 21: goto 2b
      // 24: checkcast net/minecraft/class_151
      // 27: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a: athrow
      // 2b: dload 1
      // 2c: aload 0
      // 2d: checkcast org/rusherhack/client/impl/ClickableImpl
      // 30: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 33: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.EventImpl11 ()D
      // 36: aload 0
      // 37: checkcast org/rusherhack/client/impl/Rusherhack$118
      // 3a: getfield org/rusherhack/client/impl/Rusherhack$118.Rusherhack$35 D
      // 3d: dadd
      // 3e: aload 0
      // 3f: invokestatic org/rusherhack/client/impl/Rusherhack$118.RichTextView$2 ()D
      // 42: dadd
      // 43: dcmpg
      // 44: iload 7
      // 46: ifne d7
      // 49: goto 53
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifgt d3
      // 56: goto 60
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: dload 3
      // 61: aload 0
      // 62: checkcast org/rusherhack/client/impl/ClickableImpl
      // 65: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 68: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 6b: aload 0
      // 6c: checkcast org/rusherhack/client/impl/ClickableImpl
      // 6f: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 72: dadd
      // 73: dcmpl
      // 74: iload 7
      // 76: ifne d7
      // 79: goto 83
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: iflt d3
      // 86: goto 90
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: dload 3
      // 91: aload 0
      // 92: checkcast org/rusherhack/client/impl/ClickableImpl
      // 95: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 98: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 9b: aload 0
      // 9c: checkcast org/rusherhack/client/impl/ClickableImpl
      // 9f: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // a2: dadd
      // a3: aload 0
      // a4: invokestatic org/rusherhack/client/impl/Rusherhack$118.ƣ ()D
      // a7: dadd
      // a8: dcmpg
      // a9: iload 7
      // ab: ifne d7
      // ae: goto b8
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: ifgt d3
      // bb: goto c5
      // be: checkcast net/minecraft/class_151
      // c1: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c4: athrow
      // c5: bipush 3
      // c6: bipush 5
      // c7: iand
      // c8: dup
      // c9: dup
      // ca: pop2
      // cb: ireturn
      // cc: checkcast net/minecraft/class_151
      // cf: invokestatic org/rusherhack/client/impl/Rusherhack$118.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
   public double RichTextView$2() {
      return 12.0;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ClickableImpl.З();
      Rusherhack$118 var15 = this;
      Boolean var10001 = (Boolean)Function.apply(var15.RusherhackImpl4);
      if (Boolean.booleanValue()) {
         long var13 = System.currentTimeMillis();
         var15.PopupWindow$5 = var13;
      }

      boolean var10004 = true;
      return true;
   }

   public Rusherhack$118(Չ var1, String var2, double var3, double var5, Չ var7, Rusherhack$13 var8, Function var9, IGraphic var10) {
      IGraphic var19 = var10;
      Rusherhack$118 var20 = this;
      this(var1, var5, var7);
      long var17 = 0L;
      var20.PopupWindow$5 = var17;
      var20.Ć = var2;
      var20.Rusherhack$35 = var3;
      var20.RusherhackImpl4 = var8;
      var20.Module_EE8105 = var9;
      var20.Ƹ = var19;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
