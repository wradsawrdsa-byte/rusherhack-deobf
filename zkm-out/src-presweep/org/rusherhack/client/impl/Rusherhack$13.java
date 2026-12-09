package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.theme.ThemeBase;

public final class Rusherhack$13 extends ClickableImpl {
   private final Rusherhack$95 Ȩ;
   private boolean C_01DC;
   private String C_0171;
   private final double έ;
   private static final Map f = new HashMap(13);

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
      // 05: aload 0
      // 06: checkcast org/rusherhack/client/impl/ClickableImpl
      // 09: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0c: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.EventImpl11 ()D
      // 0f: aload 0
      // 10: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 13: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 16: iload 7
      // 18: ifeq 39
      // 1b: ifnull 42
      // 1e: goto 28
      // 21: checkcast java/lang/Throwable
      // 24: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27: athrow
      // 28: aload 0
      // 29: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 2c: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 2f: goto 39
      // 32: checkcast java/lang/Throwable
      // 35: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38: athrow
      // 39: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 3c: getfield org/rusherhack/client/impl/Rusherhack$95.Module_8131F5 D
      // 3f: goto 43
      // 42: dconst_0
      // 43: dadd
      // 44: dstore 8
      // 46: dload 1
      // 47: dload 8
      // 49: dcmpl
      // 4a: iload 7
      // 4c: ifeq f8
      // 4f: iflt f4
      // 52: goto 5c
      // 55: checkcast java/lang/Throwable
      // 58: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5b: athrow
      // 5c: dload 1
      // 5d: dload 8
      // 5f: aload 0
      // 60: invokestatic org/rusherhack/client/impl/Rusherhack$13.RichTextView$2 ()D
      // 63: dadd
      // 64: dcmpg
      // 65: iload 7
      // 67: ifeq f8
      // 6a: goto 74
      // 6d: checkcast java/lang/Throwable
      // 70: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 73: athrow
      // 74: ifgt f4
      // 77: goto 81
      // 7a: checkcast java/lang/Throwable
      // 7d: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 80: athrow
      // 81: dload 3
      // 82: aload 0
      // 83: checkcast org/rusherhack/client/impl/ClickableImpl
      // 86: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 89: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 8c: aload 0
      // 8d: checkcast org/rusherhack/client/impl/ClickableImpl
      // 90: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // 93: dadd
      // 94: dcmpl
      // 95: iload 7
      // 97: ifeq f8
      // 9a: goto a4
      // 9d: checkcast java/lang/Throwable
      // a0: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a3: athrow
      // a4: iflt f4
      // a7: goto b1
      // aa: checkcast java/lang/Throwable
      // ad: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b0: athrow
      // b1: dload 3
      // b2: aload 0
      // b3: checkcast org/rusherhack/client/impl/ClickableImpl
      // b6: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // b9: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // bc: aload 0
      // bd: checkcast org/rusherhack/client/impl/ClickableImpl
      // c0: getfield org/rusherhack/client/impl/ClickableImpl.Ɣ D
      // c3: dadd
      // c4: aload 0
      // c5: invokestatic org/rusherhack/client/impl/Rusherhack$13.ƣ ()D
      // c8: dadd
      // c9: dcmpg
      // ca: iload 7
      // cc: ifeq f8
      // cf: goto d9
      // d2: checkcast java/lang/Throwable
      // d5: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d8: athrow
      // d9: ifgt f4
      // dc: goto e6
      // df: checkcast java/lang/Throwable
      // e2: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // e5: athrow
      // e6: bipush 2
      // e7: bipush 3
      // e8: ixor
      // e9: dup
      // ea: dup
      // eb: pop2
      // ec: ireturn
      // ed: checkcast java/lang/Throwable
      // f0: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // f3: athrow
      // f4: bipush 0
      // f5: bipush 1
      // f6: dup
      // f7: pop2
      // f8: ireturn
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      boolean var6 = ClickableImpl.З();
      int var13 = var1;
      Rusherhack$13 var14 = this;
      int var15 = var14.C_01DC;
      if (var6) {
         if (var14.C_01DC) {
            var15 = var13;
            if (var6) {
               switch (var13) {
                  case 256:
                  case 257:
                     while (true) {
                        int var17 = 0;

                        while (var17 == 0) {
                           var17 = 2 & 5;
                           boolean var20 = true;
                           if (var6) {
                              int var11 = var17;
                              var14.C_01DC = (var11 != 0);
                              int var19 = 4 ^ 5;
                              return true ^ true;
                           }
                        }
                     }
                  case 258:
                  default:
                     var15 = 1;
                     boolean var18 = true;
                     break;
                  case 259:
                     boolean var10001 = String.isEmpty();
                     if (var6) {
                        if (!var10001) {
                           Object var10002 = 3 & 4;
                           boolean var10004 = true;
                           String var21 = var14.C_0171;
                           int var10005 = String.length();
                           int var10008 = 5 >> 2;
                           String var12 = String.substring((int)var21, var10005 - (5 >> 2));
                           ((Rusherhack$13)var10002).C_0171 = var12;
                        }

                        var10001 = true;
                        boolean var10003 = true;
                     }

                     return var10001;
               }
            }

            return (var15 != 0);
         }

         var15 = var14.keyTyped(var13, var2, var3);
      }

      return (var15 != 0);
   }

   public String URLClassLoaderImpl() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [const(2)], [const(3)], [null]] for selector of type Lorg/rusherhack/client/api/setting/ColorSetting;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/ClickableImpl.Rusherhack$105 ()Z
      // 03: istore 3
      // 04: aload 0
      // 05: astore 4
      // 07: aload 4
      // 09: dup
      // 0a: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0d: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 10: checkcast org/rusherhack/client/impl/Չ
      // 13: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 16: astore 0
      // 17: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 1a: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 1d: iload 3
      // 1e: ifne 45
      // 21: ifnonnull 3d
      // 24: goto 2e
      // 27: checkcast java/lang/Throwable
      // 2a: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2d: athrow
      // 2e: aload 0
      // 2f: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 32: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 35: areturn
      // 36: checkcast java/lang/Throwable
      // 39: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3c: athrow
      // 3d: aload 4
      // 3f: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 42: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 45: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 48: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 4b: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 4e: iload 3
      // 4f: ifne b2
      // 52: tableswitch 37 0 3 54 73 81 92
      // 70: checkcast java/lang/Throwable
      // 73: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 76: athrow
      // 77: new java/lang/MatchException
      // 7a: dup
      // 7b: aconst_null
      // 7c: dup
      // 7d: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 80: athrow
      // 81: checkcast java/lang/Throwable
      // 84: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 87: athrow
      // 88: aload 0
      // 89: bipush 0
      // 8a: ifne ab
      // 8d: invokestatic org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 90: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 93: areturn
      // 94: checkcast java/lang/Throwable
      // 97: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9a: athrow
      // 9b: aload 0
      // 9c: invokestatic org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 9f: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // a2: areturn
      // a3: aload 0
      // a4: invokestatic org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // a7: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // aa: areturn
      // ab: goto 89
      // ae: aload 0
      // af: invokestatic org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // b2: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // b5: areturn
   }

   @Override
   public double ƣ() {
      return 12.0;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      boolean var8 = ClickableImpl.Rusherhack$105();
      Rusherhack$13 var21 = this;
      IRenderer2D var20 = ClickableImpl.getRenderer();
      double var9 = 0.0;
      double var10005;
      if (!var8) {
         if (var21.Ȩ != null) {
            var9 = var21.Ȩ.Module_8131F5;
         }

         var10005 = RichTextView$2();
         IRenderer2D.drawRectangle(ƣ(), (double)1.0F, (double)Color.BLACK, (double)Color.getRGB(), (float)Մ.Ւ, (int)ThemeBase.getPrimaryColor(), Color.getRGB());
      }

      ClickableImpl.getFontRenderer();
      if (var8 || !var21.C_01DC) {
         URLClassLoaderImpl();
         var10005 = var9;
      }

      Object var22 = var10005 + 2.0;
      double var10006 = var21.Ɣ + 2.0;
      Color var10007 = Color.WHITE;
      int var15 = Color.getRGB();
      Color var17 = var10007;
      double var19 = var10006;
      IFontRenderer.drawString((String)var22, var19, (double)var17, var15);
   }

   public Rusherhack$13(Չ var1, double var2, Չ var4, double var5) {
      Չ var15 = var4;
      Rusherhack$13 var16 = this;
      int var10007 = 3 >> 2;
      this(var1, var2, var15);
      boolean var10009 = true;
      int var13 = var10007;
      var16.C_01DC = (var13 != 0);
      String var14 = "";
      var16.C_0171 = var14;
      var16.Ȩ = null;
      var16.έ = var5;
   }

   public Rusherhack$13(Չ var1, double var2, Չ var4, Rusherhack$95 var5) {
      Rusherhack$95 var14 = var5;
      Rusherhack$13 var15 = this;
      int var10007 = 2 & 5;
      this(var1, var2, var4);
      boolean var10009 = true;
      int var12 = var10007;
      var15.C_01DC = (var12 != 0);
      String var13 = "";
      var15.C_0171 = var13;
      var15.Ȩ = var14;
      var14.έ = Rusherhack$95.RichTextView$2();
   }

   private void ƛ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/ClickableImpl.Rusherhack$105 ()Z
      // 003: istore 3
      // 004: aload 0
      // 005: astore 4
      // 007: aload 4
      // 009: iload 3
      // 00a: ifne 025
      // 00d: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 010: getfield org/rusherhack/client/impl/Rusherhack$13.C_0171 Ljava/lang/String;
      // 013: invokestatic java/lang/String.isEmpty ()Z
      // 016: ifne 15d
      // 019: goto 023
      // 01c: checkcast java/lang/Throwable
      // 01f: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 022: athrow
      // 023: aload 4
      // 025: iload 3
      // 026: ifne 0fa
      // 029: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 02c: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 02f: ifnull 0f8
      // 032: goto 03c
      // 035: checkcast java/lang/Throwable
      // 038: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03b: athrow
      // 03c: aload 4
      // 03e: dup
      // 03f: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 042: getfield org/rusherhack/client/impl/Rusherhack$13.C_0171 Ljava/lang/String;
      // 045: checkcast java/lang/String
      // 048: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 04b: istore 0
      // 04c: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 04f: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 052: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 055: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 058: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 05b: tableswitch 145 0 3 29 72 94 127
      // 078: aload 4
      // 07a: goto 084
      // 07d: checkcast java/lang/Throwable
      // 080: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 083: athrow
      // 084: bipush 0
      // 085: ifne 0d0
      // 088: dup
      // 089: checkcast org/rusherhack/client/impl/ClickableImpl
      // 08c: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 08f: checkcast org/rusherhack/client/impl/Չ
      // 092: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 095: iload 0
      // 096: invokestatic org/rusherhack/client/api/setting/ColorSetting.setRed (I)V
      // 099: goto 0ee
      // 09c: checkcast java/lang/Throwable
      // 09f: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a2: athrow
      // 0a3: aload 4
      // 0a5: dup
      // 0a6: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0a9: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0ac: checkcast org/rusherhack/client/impl/Չ
      // 0af: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0b2: iload 0
      // 0b3: invokestatic org/rusherhack/client/api/setting/ColorSetting.setGreen (I)V
      // 0b6: goto 0ee
      // 0b9: aload 4
      // 0bb: dup
      // 0bc: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0bf: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0c2: checkcast org/rusherhack/client/impl/Չ
      // 0c5: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0c8: iload 0
      // 0c9: invokestatic org/rusherhack/client/api/setting/ColorSetting.setBlue (I)V
      // 0cc: iload 3
      // 0cd: ifeq 0ee
      // 0d0: goto 084
      // 0d3: checkcast java/lang/Throwable
      // 0d6: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d9: athrow
      // 0da: aload 4
      // 0dc: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0df: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0e2: checkcast org/rusherhack/client/impl/Չ
      // 0e5: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0e8: iload 0
      // 0e9: invokestatic org/rusherhack/client/api/setting/ColorSetting.setAlpha (I)V
      // 0ec: aload 4
      // 0ee: checkcast org/rusherhack/client/impl/ClickableImpl
      // 0f1: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 0f4: invokestatic org/rusherhack/client/impl/Չ.Rusherhack$47 ()V
      // 0f7: return
      // 0f8: aload 4
      // 0fa: dup
      // 0fb: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 0fe: getfield org/rusherhack/client/impl/Rusherhack$13.C_0171 Ljava/lang/String;
      // 101: bipush 16
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: istore 9
      // 108: checkcast java/lang/String
      // 10b: iload 9
      // 10d: invokestatic java/lang/Long.parseLong (Ljava/lang/String;I)J
      // 110: l2i
      // 111: istore 0
      // 112: checkcast org/rusherhack/client/impl/ClickableImpl
      // 115: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 118: checkcast org/rusherhack/client/impl/Չ
      // 11b: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 11e: new java/awt/Color
      // 121: dup
      // 122: iload 0
      // 123: aload 4
      // 125: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 128: getfield org/rusherhack/client/impl/Rusherhack$13.C_0171 Ljava/lang/String;
      // 12b: invokestatic java/lang/String.length ()I
      // 12e: bipush 8
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: if_icmpne 146
      // 136: bipush 2
      // 137: bipush 3
      // 138: ixor
      // 139: dup
      // 13a: dup
      // 13b: pop2
      // 13c: goto 14a
      // 13f: checkcast java/lang/Throwable
      // 142: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 145: athrow
      // 146: bipush 0
      // 147: bipush 1
      // 148: dup
      // 149: pop2
      // 14a: invokespecial java/awt/Color.<init> (IZ)V
      // 14d: invokestatic org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 150: aload 4
      // 152: checkcast org/rusherhack/client/impl/ClickableImpl
      // 155: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 158: invokestatic org/rusherhack/client/impl/Չ.Rusherhack$47 ()V
      // 15b: return
      // 15c: astore 0
      // 15d: return
      // try (15 -> 56): 142 java/lang/Throwable
      // try (56 -> 65): 142 java/lang/Throwable
      // try (65 -> 141): 142 java/lang/Throwable
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/ClickableImpl.З ()Z
      // 003: istore 8
      // 005: aload 0
      // 006: astore 10
      // 008: aload 10
      // 00a: dload 1
      // 00b: dload 3
      // 00c: invokestatic org/rusherhack/client/impl/Rusherhack$13.isHovered (DD)Z
      // 00f: iload 8
      // 011: ifeq 163
      // 014: ifeq 15b
      // 017: goto 021
      // 01a: checkcast java/lang/Throwable
      // 01d: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 020: athrow
      // 021: iload 5
      // 023: iload 8
      // 025: ifeq 118
      // 028: goto 032
      // 02b: checkcast java/lang/Throwable
      // 02e: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 031: athrow
      // 032: ifne 110
      // 035: goto 03f
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: aload 10
      // 041: dup
      // 042: checkcast org/rusherhack/client/impl/ClickableImpl
      // 045: getfield org/rusherhack/client/impl/ClickableImpl.Ƣ Lorg/rusherhack/client/impl/Չ;
      // 048: checkcast org/rusherhack/client/impl/Չ
      // 04b: getfield org/rusherhack/client/impl/Չ.CommandImpl6 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 04e: astore 9
      // 050: ldc ""
      // 052: astore 0
      // 053: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 056: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 059: iload 8
      // 05b: ifeq 081
      // 05e: ifnonnull 079
      // 061: goto 06b
      // 064: checkcast java/lang/Throwable
      // 067: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a: athrow
      // 06b: aload 9
      // 06d: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 070: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 073: astore 0
      // 074: aload 10
      // 076: goto 0ee
      // 079: aload 10
      // 07b: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 07e: getfield org/rusherhack/client/impl/Rusherhack$13.Ȩ Lorg/rusherhack/client/impl/Rusherhack$95;
      // 081: checkcast org/rusherhack/client/impl/Rusherhack$95
      // 084: getfield org/rusherhack/client/impl/Rusherhack$95.Module_0FEF57 Lorg/rusherhack/client/impl/Ϟ;
      // 087: invokestatic org/rusherhack/client/impl/Ϟ.ordinal ()I
      // 08a: tableswitch 98 0 3 30 58 72 89
      // 0a8: aload 9
      // 0aa: goto 0b4
      // 0ad: checkcast java/lang/Throwable
      // 0b0: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b3: athrow
      // 0b4: bipush 0
      // 0b5: ifne 0e0
      // 0b8: invokestatic org/rusherhack/client/api/setting/ColorSetting.getRed ()I
      // 0bb: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0be: astore 0
      // 0bf: aload 10
      // 0c1: goto 0ee
      // 0c4: aload 9
      // 0c6: invokestatic org/rusherhack/client/api/setting/ColorSetting.getGreen ()I
      // 0c9: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0cc: astore 0
      // 0cd: aload 10
      // 0cf: goto 0ee
      // 0d2: aload 9
      // 0d4: invokestatic org/rusherhack/client/api/setting/ColorSetting.getBlue ()I
      // 0d7: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0da: astore 0
      // 0db: aload 10
      // 0dd: goto 0ee
      // 0e0: goto 0b4
      // 0e3: aload 9
      // 0e5: invokestatic org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 0e8: invokestatic java/lang/Integer.toString (I)Ljava/lang/String;
      // 0eb: astore 0
      // 0ec: aload 10
      // 0ee: aload 0
      // 0ef: astore 15
      // 0f1: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 0f4: aload 15
      // 0f6: putfield org/rusherhack/client/impl/Rusherhack$13.C_0171 Ljava/lang/String;
      // 0f9: aload 10
      // 0fb: bipush 3
      // 0fc: bipush 1
      // 0fd: ishr
      // 0fe: dup
      // 0ff: dup_x2
      // 100: dup
      // 101: pop2
      // 102: istore 16
      // 104: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 107: iload 16
      // 109: putfield org/rusherhack/client/impl/Rusherhack$13.C_01DC Z
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: ireturn
      // 110: aload 10
      // 112: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 115: getfield org/rusherhack/client/impl/Rusherhack$13.C_01DC Z
      // 118: iload 8
      // 11a: ifeq 15a
      // 11d: ifeq 14a
      // 120: goto 12a
      // 123: checkcast java/lang/Throwable
      // 126: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 129: athrow
      // 12a: aload 10
      // 12c: dup
      // 12d: bipush 2
      // 12e: bipush 5
      // 12f: iand
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: istore 17
      // 135: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 138: iload 17
      // 13a: putfield org/rusherhack/client/impl/Rusherhack$13.C_01DC Z
      // 13d: invokestatic org/rusherhack/client/impl/Rusherhack$13.ƛ ()V
      // 140: goto 14a
      // 143: checkcast java/lang/Throwable
      // 146: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 149: athrow
      // 14a: aload 10
      // 14c: dload 1
      // 14d: dload 3
      // 14e: iload 5
      // 150: invokespecial org/rusherhack/client/impl/ClickableImpl.mouseClicked (DDI)Z
      // 153: pop
      // 154: bipush 4
      // 155: bipush 5
      // 156: ixor
      // 157: dup
      // 158: dup
      // 159: pop2
      // 15a: ireturn
      // 15b: aload 10
      // 15d: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 160: getfield org/rusherhack/client/impl/Rusherhack$13.C_01DC Z
      // 163: iload 8
      // 165: ifeq 199
      // 168: ifeq 195
      // 16b: goto 175
      // 16e: checkcast java/lang/Throwable
      // 171: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 174: athrow
      // 175: aload 10
      // 177: dup
      // 178: bipush 5
      // 179: bipush 3
      // 17a: ishr
      // 17b: bipush 1
      // 17c: dup
      // 17d: pop2
      // 17e: istore 18
      // 180: checkcast org/rusherhack/client/impl/Rusherhack$13
      // 183: iload 18
      // 185: putfield org/rusherhack/client/impl/Rusherhack$13.C_01DC Z
      // 188: invokestatic org/rusherhack/client/impl/Rusherhack$13.ƛ ()V
      // 18b: goto 195
      // 18e: checkcast java/lang/Throwable
      // 191: invokestatic org/rusherhack/client/impl/Rusherhack$13.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 194: athrow
      // 195: bipush 0
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: ireturn
   }

   private int К() {
      boolean var3 = ClickableImpl.Rusherhack$105();
      if (!var3 && this.Ȩ != null) {
         int var10001 = Ϟ.ordinal();
         if (var3) {
            return var10001;
         }

         switch (var10001) {
            case 0:
               while (false) {
               }

               return ColorSetting.getRed();
            case 1:
               return ColorSetting.getGreen();
            case 2:
               return ColorSetting.getBlue();
            case 3:
               return ColorSetting.getAlpha();
         }
      }

      return ColorSetting.getValueRGB();
   }

   @Override
   public double RichTextView$2() {
      return this.έ;
   }

   @Override
   public boolean charTyped(char var1) {
      boolean var4 = ClickableImpl.Rusherhack$105();
      Object var11 = var1;
      Rusherhack$13 var12 = this;
      boolean var13 = var12.C_01DC;
      if (!var4) {
         if (var12.C_01DC) {
            Object var14;
            if (var12.Ȩ != null) {
               var14 = 3 & 5;
               int var23 = 3 & 5;
            } else {
               var14 = 0;
               boolean var24 = true;
            }

            label120: {
               label109: {
                  Object var5 = var14;
                  var14 = var5;
                  if (!var4) {
                     if (var5 != 0) {
                        var14 = Character.isDigit((char)var11);
                        if (!var4) {
                           if (var32 == 0) {
                              int var19 = 5 >> 3;
                              boolean var28 = true;
                              return (var19 != 0);
                           }

                           var32 = Integer.parseInt(var12.C_0171 + var11);
                        }

                        int var22 = 255;
                        boolean var31 = true;
                        if (var4) {
                           return (var32 != 0);
                        }

                        if (var32 > 255) {
                           int var18 = 3 ^ 3;
                           boolean var27 = true;
                           return (var18 != 0);
                        }
                        break label109;
                     }

                     var14 = Character.isDigit((char)(var11 = Character.toLowerCase((char)var11)));
                  }

                  int var20;
                  label96: {
                     if (!var4) {
                        if (var14 == 0) {
                           var20 = 97;
                           boolean var10003 = true;
                           if (var4) {
                              return (boolean)var11;
                           }

                           if (var11 < 97) {
                              break label120;
                           }

                           var14 = var11;
                           var20 = 102;
                           var10003 = true;
                           if (var4) {
                              break label96;
                           }

                           if (var11 > 102) {
                              break label120;
                           }
                        }

                        var14 = var12.C_0171;
                        String.length();
                     }

                     var20 = 8;
                     boolean var30 = true;
                  }

                  if (var4) {
                     return (boolean)var14;
                  }

                  if (var14 == var20) {
                     int var17 = 3 ^ 3;
                     boolean var25 = true;
                     return (var17 != 0);
                  }
               }

               String var10 = var12.C_0171 + var11;
               var12.C_0171 = var10;
               int var33 = 2 ^ 3;
               ƛ();
               boolean var26 = true;
               return (var33 != 0);
            }

            boolean var21 = true;
            return false;
         }

         var13 = false;
         boolean var10002 = true;
      }

      return var13;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }
}
