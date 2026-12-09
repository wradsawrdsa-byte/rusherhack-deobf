package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1060;
import net.minecraft.class_151;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_746;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.BufferUtils;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ResizeableHudElementImpl2 extends ResizeableHudElement {
   private final ColorSetting Module_76467B;
   private final EnumSetting<C_04C4> ƚ = new EnumSetting<>(PlayerReference.$("2\u000f\u001e\u001e\u0013\u0018\u0003"), C_04C4.OFF);
   public static class_2960 Rusherhack$132 = null;
   private static final Map p = new HashMap(13);

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      ResizeableHudElementImpl2 var9 = this;
      Matrix3x2fStack var32 = RenderContext.pose();
      class_332 var3 = RenderContext.graphics();
      IFontRenderer var33 = HudElement.getFontRenderer();
      Х.Rusherhack$110();
      Object var10004 = 5 >> 3;
      boolean var10006 = true;
      Object var5 = var10004;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate(0.0F, 0.0F);
      int var10008 = 3 >> 2;
      ColorSetting var10013 = var9.Module_76467B;
      Color var10014 = ColorSetting.getValue();
      int var16 = Color.getRGB();
      Color var17 = var10014;
      ColorSetting var18 = var10013;
      V((RenderContext)0.0F, (float)var18, (float)var17, var16);
      boolean var43 = true;
      float var30 = 0.0F;
      int var8 = var10008;
      var10008 = (int)var30;

      while (true) {
         boolean var10011 = true;
         if (var10008 >= 27) {
            var10008 = (int)var5;
            break;
         }

         var10008 = (int)Globals.mc.field_1724;
         class_746.method_31548();
         boolean var44 = true;
         class_1799 var28 = class_1661.method_5438((int)(var30 + 9));
         EnumSetting var37 = class_1799.method_7960();
         if (var8 != null) {
            break;
         }

         label146: {
            if (var8 == null) {
               if (var37 != false) {
                  break label146;
               }

               var37 = var9.ƚ;
               C_04C4 var10012 = (C_04C4)Setting.getValue();
               C_04C4.equals(C_04C4.FULL);
            }

            Object var39;
            label130: {
               if (var8 == null) {
                  if (var37 != false) {
                     var37 = 8;
                     boolean var46 = true;
                     var39 = var30;
                     break label130;
                  }

                  var37 = true;
                  boolean var45 = true;
               }

               var39 = var30;
            }

            int var10;
            label124: {
               boolean var10015 = true;
               var39 %= 9;
               var10015 = true;
               var10 = var37 + var39 * 18;
               var39 = (C_04C4)Setting.getValue();
               var47 = C_04C4.equals(C_04C4.FULL);
               if (var8 == null) {
                  if (var47 != 0) {
                     var47 = 7;
                     var10015 = true;
                     var10014 = var30;
                     break label124;
                  }

                  var47 = 2;
                  var10015 = true;
               }

               var10014 = var30;
            }

            boolean var10017 = true;
            int var49 = var10014 / 9;
            var10017 = true;
            int var11 = var47 + var49 * 18;
            var10014 = var3;
            int var19 = var11;
            int var20 = var10;
            class_332.method_51427(var28, var20, var19);
            if (var8 == null) {
               if (var3 == false) {
                  int var21 = var11;
                  int var22 = var10;
                  class_1799 var23 = var28;
                  class_332.method_51431(Globals.mc.field_1772, var23, var22, var21);
               }

               var10014 = var28;
               boolean var57 = class_2248.method_9503(class_1799.method_7909()) instanceof class_2480;
            }

            if (var8 != null) {
               continue;
            }

            if (var10014 != 0) {
               int var24 = var11;
               int var25 = var10;
               class_332 var26 = var3;
               Module_1A2A56.ɖ(var28, var26, var25, var24);
            }
         }

         var30++;
      }

      if (var10008 != 0) {
         var30 = (float)IRenderable2D.getRenderer();
         float var10010 = 0.0F;
         IFontRenderer var27 = var33;
         IRenderer2D.begin(var3, var27);
         Matrix3x2fStack.translate((float)var31, 0.0F);
         Object var42 = 3 ^ 3;
         boolean var51 = true;
         Object var29 = var42;
         Object var38 = var29;

         while (true) {
            boolean var52 = true;
            if (var38 >= 27) {
               IRenderer2D.end();
               break;
            }

            if (var8 != null) {
               return;
            }

            label149: {
               var38 = Globals.mc.field_1724;
               class_746.method_31548();
               int var10016 = 1;
               class_1799 var34 = class_1661.method_5438(var29 + 9);
               EnumSetting var53 = class_1799.method_7960();
               if (var8 == null) {
                  if (var53 != false) {
                     break label149;
                  }

                  var53 = var9.ƚ;
                  C_04C4 var58 = (C_04C4)Setting.getValue();
                  C_04C4.equals(C_04C4.FULL);
               }

               Object var59;
               label95: {
                  if (var8 == null) {
                     if (var53 != false) {
                        var53 = 8;
                        var10016 = true;
                        var59 = var29;
                        break label95;
                     }

                     var53 = true;
                     var10016 = true;
                  }

                  var59 = var29;
               }

               Object var68;
               label89: {
                  boolean var10018 = true;
                  var59 %= 9;
                  var10018 = true;
                  int var35 = var53 + var59 * 18;
                  var59 = (C_04C4)Setting.getValue();
                  var10016 = C_04C4.equals(C_04C4.FULL);
                  if (var8 == null) {
                     if (var10016) {
                        var10016 = 7;
                        var10018 = true;
                        var68 = var29;
                        break label89;
                     }

                     var10016 = 2;
                     var10018 = true;
                  }

                  var68 = var29;
               }

               boolean var10020 = true;
               var68 /= 9;
               var10020 = true;
               var68 *= 18;
            }

            var29++;
         }
      }

      Matrix3x2fStack.popMatrix();
   }

   private void V(RenderContext param1, float param2, float param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: astore 0
      // 003: astore 1
      // 004: getstatic org/rusherhack/client/impl/ResizeableHudElementImpl2.Rusherhack$132 Lnet/minecraft/class_2960;
      // 007: ifnonnull 012
      // 00a: return
      // 00b: checkcast net/minecraft/class_151
      // 00e: invokestatic org/rusherhack/client/impl/ResizeableHudElementImpl2.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 011: athrow
      // 012: aload 0
      // 013: invokestatic org/rusherhack/client/api/render/RenderContext.graphics ()Lnet/minecraft/class_332;
      // 016: astore 0
      // 017: aload 1
      // 018: checkcast org/rusherhack/client/impl/ResizeableHudElementImpl2
      // 01b: getfield org/rusherhack/client/impl/ResizeableHudElementImpl2.ƚ Lorg/rusherhack/core/setting/EnumSetting;
      // 01e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 021: checkcast org/rusherhack/client/impl/C_04C4
      // 024: invokestatic org/rusherhack/client/impl/C_04C4.ordinal ()I
      // 027: lookupswitch 258 2 1 25 2 153
      // 040: aload 0
      // 041: goto 04b
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/ResizeableHudElementImpl2.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: bipush 0
      // 04c: ifne 04b
      // 04f: getstatic net/minecraft/class_10799.field_56883 Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 052: getstatic org/rusherhack/client/impl/ResizeableHudElementImpl2.Rusherhack$132 Lnet/minecraft/class_2960;
      // 055: fload 2
      // 056: f2i
      // 057: fload 3
      // 058: f2i
      // 059: ldc 176.0
      // 05b: ldc 66.0
      // 05d: bipush 3
      // 05e: bipush 3
      // 05f: ixor
      // 060: bipush 1
      // 061: dup
      // 062: pop2
      // 063: bipush 2
      // 064: bipush 5
      // 065: iand
      // 066: bipush 1
      // 067: dup
      // 068: pop2
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: bipush 66
      // 06e: bipush 1
      // 06f: dup
      // 070: pop2
      // 071: sipush 176
      // 074: dup_x1
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: bipush 66
      // 07a: bipush 1
      // 07b: dup
      // 07c: pop2
      // 07d: iload 4
      // 07f: istore 11
      // 081: istore 12
      // 083: istore 13
      // 085: istore 14
      // 087: istore 15
      // 089: istore 16
      // 08b: fstore 17
      // 08d: fstore 18
      // 08f: istore 19
      // 091: istore 20
      // 093: astore 21
      // 095: astore 22
      // 097: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 09a: aload 22
      // 09c: checkcast net/minecraft/class_2960
      // 09f: aload 21
      // 0a1: iload 20
      // 0a3: iload 19
      // 0a5: fload 18
      // 0a7: fload 17
      // 0a9: iload 16
      // 0ab: iload 15
      // 0ad: iload 14
      // 0af: iload 13
      // 0b1: iload 12
      // 0b3: iload 11
      // 0b5: invokestatic net/minecraft/class_332.method_25293 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIFFIIIIIII)V
      // 0b8: return
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/ResizeableHudElementImpl2.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: aload 0
      // 0c1: getstatic net/minecraft/class_10799.field_56883 Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 0c4: getstatic org/rusherhack/client/impl/ResizeableHudElementImpl2.Rusherhack$132 Lnet/minecraft/class_2960;
      // 0c7: fload 2
      // 0c8: f2i
      // 0c9: fload 3
      // 0ca: f2i
      // 0cb: ldc 162.0
      // 0cd: ldc 55.0
      // 0cf: bipush 7
      // 0d1: bipush 1
      // 0d2: dup
      // 0d3: pop2
      // 0d4: bipush 5
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: sipush 162
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: bipush 55
      // 0e0: bipush 1
      // 0e1: dup
      // 0e2: pop2
      // 0e3: sipush 176
      // 0e6: bipush 1
      // 0e7: dup
      // 0e8: pop2
      // 0e9: bipush 66
      // 0eb: bipush 1
      // 0ec: dup
      // 0ed: pop2
      // 0ee: iload 4
      // 0f0: istore 23
      // 0f2: istore 24
      // 0f4: istore 25
      // 0f6: istore 26
      // 0f8: istore 27
      // 0fa: istore 28
      // 0fc: fstore 29
      // 0fe: fstore 30
      // 100: istore 31
      // 102: istore 32
      // 104: astore 33
      // 106: astore 34
      // 108: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 10b: aload 34
      // 10d: checkcast net/minecraft/class_2960
      // 110: aload 33
      // 112: iload 32
      // 114: iload 31
      // 116: fload 30
      // 118: fload 29
      // 11a: iload 28
      // 11c: iload 27
      // 11e: iload 26
      // 120: iload 25
      // 122: iload 24
      // 124: iload 23
      // 126: invokestatic net/minecraft/class_332.method_25293 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIFFIIIIIII)V
      // 129: return
   }

   public ResizeableHudElementImpl2() {
      super(Á.Ӿ("\u001e)!\"9385."));
      (new ColorSetting(Á.Ӿ("\u0014(;(%"), Color.WHITE)).Module_76467B = ColorSetting.setVisibility(() -> {
         Setting[] var3x = Х.Rusherhack$110();
         C_04C4 var10001 = (C_04C4)Setting.getValue();
         if (!C_04C4.equals(C_04C4.OFF)) {
            int var4 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10004 = true;
            return false;
         }
      });
      int var10002 = 2;
      HudElement.setDescription(
         PlayerReference.$(
            "5\u0002\t\u001d\u0015J\u0007\u0006\nJ\u000f\u001e\u0003\u0007\u0015J\u000f\u0004F\u001e\u000e\u000fF\u001a\n\u000b\u001f\u000f\u0014M\u0015J\u000f\u0004\u0010\u000f\b\u001e\t\u0018\u001f"
         )
      );
      int var10005 = 1;
      Setting[] var10003 = new Setting[this];
      var10005 = true;
      var10005 = 3 ^ 3;
      int var10007 = 1;
      var10003[var10005] = this.ƚ;
      var10007 = 2 ^ 3;
      var10003[2 ^ 3] = this.Module_76467B;
      IFeatureConfigurable.registerSettings(var10003);
   }

   @Override
   public double getHeight() {
      C_04C4 var10001 = (C_04C4)Setting.getValue();
      return C_04C4.equals(C_04C4.FULL) ? 76.0 : 54.0;
   }

   static {
      _clinit_done: {
      try {
         Class<ResizeableHudElementImpl2> var10000 = ResizeableHudElementImpl2.class;
         ClassLoader var10001 = Class.getClassLoader();
         String var28 = PlayerReference.$("\u0018\u0013\u0019\u000e\u000f\u0014\u0002\u0007\t\rE\u0001\u0018\u0007\u001a\u000e\u0003\u0005\u0019I\u0007\u000f\u0019\u0005ET]\u0005\u0005\b\u001e\u0007\u0003\b\u000f\u0014D\u0016\u0004\u0001");
         class_1011 var22 = class_1011.method_4324(BufferUtils.resourceToByteBuffer(var10001, var28));

         try {
            class_1043 var23 = new class_1043(() -> Á.Ӿ("5\"4?\"%/6$<\u0018>)!\"9385.\u0018#\"/3\"52"), var22);
            String var29 = Á.Ӿ("5\"4?\"%/6$<\u0018>)!\"9385.\u0018#\"/3\"52");
            Rusherhack$132 = class_2960.method_60655("rusherhack", var29);
            class_310.method_1531();
            class_1043 var30 = var23;
            class_1060.method_4616(Rusherhack$132, var30);
         } catch (Throwable var32) {
            label29: {
               if (var22 != null) {
                  try {
                     var10000 = var22;
                     class_1011.close();
                     break label29;
                  } catch (Throwable var31) {
                     Throwable.addSuppressed(var31);
                  }
               }

               var10000 = var32;
            }

            throw var10000;
         }

         if (var22 != null) {
            class_1011.close();
            break _clinit_done;
         }
      } catch (Exception var33) {
         Rusherhack$132 = null;
      }
      }
   }

   @Override
   public double getWidth() {
      C_04C4 var10001 = (C_04C4)Setting.getValue();
      return C_04C4.equals(C_04C4.FULL) ? 176.0 : 162.0;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
