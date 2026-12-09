package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.core.setting.Setting;

public abstract class RusherhackImpl11<T extends ElementBaseImpl> extends ScaledElementBaseImpl {
   public final int e;
   public T C_04C4;
   private static boolean Module_8EDE0D;

   public abstract List<T> RusherhackImpl42();

   @Override
   public void Rusherhack$30(RenderContext var1, double var2, double var4, double var6, double var8) {
      RenderContext var12;
      Color var15;
      RusherhackImpl11 var18;
      label158: {
         label157: {
            var18 = this;
            Rusherhack$49();
            Matrix3x2fStack var13 = RenderContext.pose();
            var12 = var1;
            IRenderer2D var14 = IRenderable2D.getRenderer();
            var15 = ScaledElementBaseImpl.þ();
            C_0221 var16;
            C_0221 var10004 = var16 = ScaledElementBaseImpl.Փ();
            C_0221 var10005 = C_0221.TOP;
            if (var12 != false) {
               if (var10004 == C_0221.TOP) {
                  break label157;
               }

               var10004 = var16;
               var10005 = C_0221.BOTTOM;
            }

            if (var10004 != var10005) {
               boolean var40 = false;
               boolean var10006 = true;
               break label158;
            }
         }

         boolean var41 = true;
         boolean var42 = true;
      }

      if (var12 != false) {
         List var38 = RusherhackImpl42();
         Object var26 = null;
         var18.C_04C4 = (T)var26;
         Matrix3x2fStack.pushMatrix();
         if (ScaledElementBaseImpl.TextHudElementImpl13()) {
            Matrix3x2fStack.translate((float)(var2 + var18.e), (float)(var4 + var18.e));
            var2 += var18.e;
            var4 += var18.e;
            Iterator var39 = List.iterator();

            while (Iterator.hasNext()) {
               ElementBaseImpl var35 = (ElementBaseImpl)Iterator.next();
               if (var12 == false) {
                  return;
               }

               Object var10013;
               label142: {
                  double var51;
                  var10013 = (var51 = ScaledElementBaseImpl.getX() - (var2 + var18 * ScaledElementBase.getScale())) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                  label141:
                  if (var12 != false) {
                     if (var10013 >= 0) {
                        var10013 = var6;
                        ScaledElementBaseImpl.getX();
                        double var52;
                        int var10016 = (var52 = var2 - (var35 + ElementBase.getWidth() + var18 * ScaledElementBase.getScale())) == 0.0
                           ? 0
                           : (var52 < 0.0 ? -1 : 1);
                        if (var12 == false) {
                           break label141;
                        }

                        if (var10016 <= 0) {
                           double var53;
                           int var10018 = (var53 = ScaledElementBaseImpl.getY() - (var4 + var18 * ScaledElementBase.getScale())) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
                           if (var12 == false) {
                              break label141;
                           }

                           if (var10018 >= 0) {
                              ScaledElementBaseImpl.getY();
                              double var54;
                              int var10021 = (var54 = var4 - (var35 + ElementBase.getHeight() + var18 * ScaledElementBase.getScale())) == 0.0
                                 ? 0
                                 : (var54 < 0.0 ? -1 : 1);
                              if (var12 == false) {
                                 break label141;
                              }

                              if (var10021 <= 0) {
                                 int var10023 = 4 ^ 5;
                                 break label142;
                              }
                           }
                        }
                     }

                     var10013 = false;
                  }

                  boolean var10015 = true;
               }

               Object var19 = var10013;
               if (var19 != false) {
                  ElementBaseImpl var27 = var35;
                  var18.C_04C4 = (T)var27;
               }

               label162: {
                  ElementBaseImpl var43;
                  label163: {
                     Object var20;
                     label164: {
                        boolean var46 = true;
                        var46 = true;
                        int var44 = 3 & 4;
                        int var10017 = 1;
                        var10017 = 5 >> 3;
                        boolean var10020 = true;
                        var20 = new Color(var10017, var10017, var44, var10017);
                        var43 = ElementBaseImpl.Rusherhack();
                        if (var12 != false) {
                           if (var43 == false) {
                              var43 = (ElementBaseImpl)var19;
                              if (var12 == false) {
                                 break label163;
                              }

                              if (var19 == false) {
                                 break label164;
                              }
                           }

                           var43 = var35;
                           ElementBaseImpl.Rusherhack();
                        }

                        ElementBaseImpl var21 = var43;
                        var20 = var43 != false ? var15 : ScaledElementBaseImpl.Ы;
                        var43 = (ElementBaseImpl)var19;
                        Object var45 = var12;
                        if (var12 == false) {
                           break label163;
                        }

                        if (var19 != false) {
                           if (var21 != false) {
                              var45 = Color.darker();
                           }

                           var20 = var45;
                        }
                     }

                     var43 = var35;
                     double var50 = (double)ScaledElementBaseImpl.ϩ();
                     double var10022 = ScaledElementBaseImpl.Ϯ();
                     int var28 = Color.getRGB();
                     Object var30 = var20;
                     double var31 = var10022;
                     ElementBaseImpl.Ɠ((IRenderer2D)var18, (boolean)var31, (double)var30, var28);
                     double var32 = var8;
                     double var34 = var50;
                     IRenderable2D.render((RenderContext)var18, var34, var32);
                     if (var12 == false) {
                        break label162;
                     }
                  }

                  if (var43 != false) {
                     var2 = var35 + (ElementBase.getWidth() + var18.e);
                     Matrix3x2fStack.translate((float)(ElementBase.getWidth() + var18.e), 0.0F);
                     if (var12 != false) {
                        continue;
                     }

                     Setting.Ǭ(!Setting.ResizeableWindowImpl3());
                  }

                  var4 = var35 + (ElementBase.getHeight() + var18.e);
                  float var48 = 0.0F;
                  Matrix3x2fStack.translate((float)var35, (float)(ElementBase.getHeight() + var18.e));
               }

               if (var12 == false) {
                  break;
               }
            }
         }

         Matrix3x2fStack.popMatrix();
      }
   }

   public RusherhackImpl11(int var1) {
      int var9 = var1;
      RusherhackImpl11 var10 = this;
      super();
      Object var8 = null;
      var10.C_04C4 = (T)var8;
      var10.e = var9;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = Rusherhack$49();
      int var9 = var5;
      RusherhackImpl11 var10 = this;
      boolean var11 = var10.mouseClicked(var1, var3, var9);
      if (var8) {
         if (var11) {
            if (!var8 || var10.C_04C4 != null) {
               ElementBaseImpl.Module_CC334E();
            }

            boolean var10003 = true;
            return true;
         }

         var11 = false;
         boolean var10002 = true;
      }

      return var11;
   }

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [null]] for selector of type Lorg/rusherhack/client/impl/C_0221;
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
      // 000: aload 0
      // 001: astore 4
      // 003: invokestatic org/rusherhack/client/impl/RusherhackImpl11.ɩ ()Z
      // 006: aload 4
      // 008: invokestatic org/rusherhack/client/impl/RusherhackImpl11.RusherhackImpl42 ()Ljava/util/List;
      // 00b: astore 7
      // 00d: istore 3
      // 00e: getstatic org/rusherhack/client/impl/Rusherhack$41.ɳ [I
      // 011: aload 4
      // 013: invokestatic org/rusherhack/client/impl/ScaledElementBaseImpl.Փ ()Lorg/rusherhack/client/impl/C_0221;
      // 016: invokestatic org/rusherhack/client/impl/C_0221.ordinal ()I
      // 019: iaload
      // 01a: lookupswitch 104 2 1 26 2 26
      // 034: aload 4
      // 036: goto 040
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: bipush 0
      // 041: ifne 040
      // 044: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // 047: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // 04a: i2d
      // 04b: dstore 5
      // 04d: aload 7
      // 04f: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 052: dup
      // 053: astore 0
      // 054: invokestatic java/util/Iterator.hasNext ()Z
      // 057: ifeq 07f
      // 05a: aload 0
      // 05b: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 05e: checkcast org/rusherhack/client/impl/ElementBaseImpl
      // 061: astore 8
      // 063: dload 5
      // 065: aload 8
      // 067: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 06a: aload 4
      // 06c: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // 06f: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // 072: i2d
      // 073: dadd
      // 074: dadd
      // 075: iload 3
      // 076: ifne 081
      // 079: dstore 5
      // 07b: aload 0
      // 07c: goto 054
      // 07f: dload 5
      // 081: dreturn
      // 082: dconst_0
      // 083: dstore 5
      // 085: aload 7
      // 087: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 08a: astore 0
      // 08b: aload 0
      // 08c: invokestatic java/util/Iterator.hasNext ()Z
      // 08f: ifeq 0cc
      // 092: aload 0
      // 093: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 096: checkcast org/rusherhack/client/impl/ElementBaseImpl
      // 099: dup
      // 09a: astore 8
      // 09c: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 09f: iload 3
      // 0a0: ifne 0c6
      // 0a3: dload 5
      // 0a5: iload 3
      // 0a6: ifne 0dc
      // 0a9: goto 0b3
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: dcmpl
      // 0b4: ifle 08b
      // 0b7: goto 0c1
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 8
      // 0c3: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 0c6: dstore 5
      // 0c8: iload 3
      // 0c9: ifeq 08b
      // 0cc: dload 5
      // 0ce: aload 4
      // 0d0: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // 0d3: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // 0d6: bipush 2
      // 0d7: bipush 1
      // 0d8: dup
      // 0d9: pop2
      // 0da: imul
      // 0db: i2d
      // 0dc: dadd
      // 0dd: invokestatic org/rusherhack/core/setting/Setting.ResizeableWindowImpl3 ()Z
      // 0e0: ifne 100
      // 0e3: iload 3
      // 0e4: ifeq 0fc
      // 0e7: goto 0f1
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: bipush 0
      // 0f2: goto 0fd
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: bipush 1
      // 0fd: invokestatic org/rusherhack/client/impl/RusherhackImpl11.A (Z)V
      // 100: dreturn
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [null]] for selector of type Lorg/rusherhack/client/impl/C_0221;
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
      // 00: aload 0
      // 01: astore 4
      // 03: invokestatic org/rusherhack/client/impl/RusherhackImpl11.ɩ ()Z
      // 06: aload 4
      // 08: invokestatic org/rusherhack/client/impl/RusherhackImpl11.RusherhackImpl42 ()Ljava/util/List;
      // 0b: astore 7
      // 0d: istore 3
      // 0e: getstatic org/rusherhack/client/impl/Rusherhack$41.ɳ [I
      // 11: aload 4
      // 13: invokestatic org/rusherhack/client/impl/ScaledElementBaseImpl.Փ ()Lorg/rusherhack/client/impl/C_0221;
      // 16: invokestatic org/rusherhack/client/impl/C_0221.ordinal ()I
      // 19: iaload
      // 1a: iload 3
      // 1b: ifne a7
      // 1e: lookupswitch 129 2 1 33 2 33
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: dconst_0
      // 40: bipush 0
      // 41: ifne 40
      // 44: dstore 5
      // 46: aload 7
      // 48: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 4b: astore 0
      // 4c: aload 0
      // 4d: invokestatic java/util/Iterator.hasNext ()Z
      // 50: ifeq 8d
      // 53: aload 0
      // 54: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 57: checkcast org/rusherhack/client/impl/ElementBaseImpl
      // 5a: dup
      // 5b: astore 8
      // 5d: invokestatic org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 60: iload 3
      // 61: ifne 87
      // 64: dload 5
      // 66: iload 3
      // 67: ifne 9d
      // 6a: goto 74
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: dcmpl
      // 75: ifle 4c
      // 78: goto 82
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/RusherhackImpl11.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: aload 8
      // 84: invokestatic org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 87: dstore 5
      // 89: iload 3
      // 8a: ifeq 4c
      // 8d: dload 5
      // 8f: aload 4
      // 91: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // 94: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // 97: bipush 2
      // 98: bipush 1
      // 99: dup
      // 9a: pop2
      // 9b: imul
      // 9c: i2d
      // 9d: dadd
      // 9e: dreturn
      // 9f: aload 4
      // a1: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // a4: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // a7: i2d
      // a8: dstore 5
      // aa: aload 7
      // ac: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // af: dup
      // b0: astore 0
      // b1: invokestatic java/util/Iterator.hasNext ()Z
      // b4: ifeq dc
      // b7: aload 0
      // b8: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // bb: checkcast org/rusherhack/client/impl/ElementBaseImpl
      // be: astore 8
      // c0: dload 5
      // c2: aload 8
      // c4: invokestatic org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // c7: aload 4
      // c9: checkcast org/rusherhack/client/impl/RusherhackImpl11
      // cc: getfield org/rusherhack/client/impl/RusherhackImpl11.e I
      // cf: i2d
      // d0: dadd
      // d1: dadd
      // d2: iload 3
      // d3: ifne de
      // d6: dstore 5
      // d8: aload 0
      // d9: goto b1
      // dc: dload 5
      // de: dreturn
   }

   public static void A(boolean var0) {
      Module_8EDE0D = var0;
   }

   public static boolean Rusherhack$49() {
      return Module_8EDE0D;
   }

   public static boolean ɩ() {
      boolean var0 = Rusherhack$49();
      return !var0;
   }

   static {
      if (!Rusherhack$49()) {
         A(true);
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }
}
