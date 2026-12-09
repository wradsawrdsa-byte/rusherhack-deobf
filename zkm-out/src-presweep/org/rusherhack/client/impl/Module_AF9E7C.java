package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2784;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_757;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_AF9E7C extends ToggleableModule {
   private class_265 ý;
   private class_2338 EventCancellableImpl2;
   private class_265 EventCancellable$4;
   private final BooleanSetting Rusherhack$46;
   private class_2248 Н;
   private final NumberSetting<Float> disconnectCommand;
   private final BooleanSetting Ѻ;
   private final ColorSetting ListItemContent$3;
   private static final Map e = new HashMap(13);

   @Override
   public void onEnable() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      IMixinGameRenderer.setRenderBlockOutline((var10001 != 0));
   }

   @Subscribe
   private void L(EventUpdate var1) {
      Module_AF9E7C var5 = this;
      class_638 var26 = Globals.mc.field_1687;
      String var10000 = Ͱ.Շ();
      class_239 var24 = Globals.mc.field_1765;
      String var4 = var10000;
      if (var4 != null) {
         if (var26 != null && (var4 == null || var24 != null) && (var4 == null || class_239.method_17783() == class_240.field_1332)) {
            class_265 var6;
            Object var10004;
            var25 = class_3965.method_17777();
            class_2680 var7 = class_1937.method_8320(var25);
            class_2338 var16 = var25;
            var6 = class_2680.method_26218(var26, var16);
            var10004 = class_2338.equals(var5.EventCancellableImpl2);
            label89:
            if (var4 != null) {
               label87: {
                  if (var10004 != 0) {
                     var10004 = var7;
                     boolean var29 = class_2680.method_26204().equals(var5.Н);
                     if (var4 == null) {
                        break label89;
                     }

                     if (var29) {
                        if (var4 == null) {
                           break label87;
                        }

                        if (var5.EventCancellable$4 != null) {
                           boolean var10006 = class_265.equals(var6);
                           if (var4 == null) {
                              break label89;
                           }

                           if (var10006) {
                              return;
                           }
                        }
                     }
                  }

                  var10004 = var5;
               }

               class_2338 var17 = var25;
               var5.EventCancellableImpl2 = var17;
               class_2248 var18 = class_2680.method_26204();
               ((Module_AF9E7C)var7).Н = var18;
               if (var4 == null) {
                  return;
               }

               class_2680.method_26215();
            }

            label73:
            if (var10004 == 0) {
               class_1937.method_8621();
               int var31 = class_2784.method_11952(var25);
               if (var4 != null) {
                  if (var31 == 0) {
                     break label73;
                  }

                  class_265 var21 = var6;
                  var5.EventCancellable$4 = var21;
                  var31 = 4 ^ 5;
                  int var10008 = 4 ^ 5;
               }

               class_265[] var32 = new class_265[var31];
               int var33 = 1;
               var33 = 5 >> 3;
               boolean var10010 = true;
               var32[var33] = class_259.method_1073();
               class_265[] var27 = var32;
               class_265[] var23 = var27;
               class_265.method_1089((var1x, var3, var5x, var7x, var9, var11) -> {
                  var1x -= 0.001;
                  var3 -= 0.001;
                  var5x -= 0.001;
                  var7x += 0.001;
                  var9 += 0.001;
                  var11 += 0.001;
                  int var10000x = 5 >> 3;
                  boolean var10002 = true;
                  int var10003 = 2 & 5;
                  boolean var10005x = true;
                  class_265 var27x = var23[var10003];
                  class_265 var28x = class_259.method_1081(var1x, var3, var5x, var7x, var9, var11);
                  class_247 var19x = class_247.field_1366;
                  class_265 var20x = var28x;
                  var23[var10000x] = class_259.method_1082(var27x, var20x, var19x);
               });
               var33 = 2 & 5;
               var10010 = true;
               var6 = var27[var33];
               class_265 var22 = var6;
               var5.ý = var22;
               return;
            }

            class_265 var19;
            class_265 var30 = var19 = class_259.method_1073();
            var5.ý = var19;
            class_265 var20 = var30;
            var5.EventCancellable$4 = var20;
            return;
         }

         Object var12;
         Object var10005 = var12 = null;
         var5.ý = (class_265)var12;
         Object var13 = var10005;
         var5.EventCancellableImpl2 = (class_2338)var13;
         Object var14 = null;
         var5.Н = (class_2248)var14;
         Object var15 = null;
         var5.EventCancellable$4 = (class_265)var15;
      }
   }

   @Subscribe(priority = 400)
   private void C_0258(EventRender3D var1) {
      String var4 = Ͱ.Շ();
      Module_AF9E7C var5 = this;
      if (!Globals.mc.field_1690.field_1842) {
         Module_AF9E7C var10000 = var5;
         if (var4 != null) {
            if (var5.ý == null) {
               return;
            }

            var10000 = var5;
         }

         if (var4 != null) {
            if (var10000.EventCancellableImpl2 == null) {
               return;
            }

            var10000 = var5;
         }

         if (var10000.Н != null) {
            class_2338 var6;
            label75: {
               IRenderer3D var8 = EventRender3D.getRenderer();
               Boolean var10002 = (Boolean)Setting.getValue();
               boolean var7 = Boolean.booleanValue();
               var6 = var5.EventCancellableImpl2;
               class_757.method_19418();
               class_2338 var21 = class_4184.method_19328();
               class_310.method_1560();
               class_243 var9 = class_1297.method_18798();
               class_2338 var10008 = class_2338.equals(var6);
               if (var4 != null) {
                  if (var10008 != false) {
                     return;
                  }

                  var10008 = var21;
                  class_2350.method_10142(var9.field_1352, var9.field_1351, var9.field_1350);
                  class_2338.method_10093(class_2350.method_10153());
                  if (var4 == null) {
                     break label75;
                  }

                  class_2338.equals(var6);
               }

               if (var10008 != false) {
                  return;
               }

               Setting.getValue();
            }

            Float.floatValue();
            DrawMode var22 = DrawMode.outline((float)var5.ListItemContent$3, ColorUtils.transparency(ColorSetting.getValueRGB(), 1.0F));
            if (var4 != null) {
               Boolean var10012 = (Boolean)Setting.getValue();
               if (Boolean.booleanValue()) {
                  var22 = DrawMode.withFill(ColorSetting.getValueRGB());
               }

               IRenderer3D.begin(EventRender3D.getMatrixStack());
               IRenderer3D.setDepthTest((boolean)var1);
               double var10020 = class_2338.method_10263();
               double var10022 = class_2338.method_10264();
               double var10024 = class_2338.method_10260();
               DrawMode var14 = var22;
               double var16 = var10024;
               class_2338 var18 = var6;
               double var20 = var10022;
               IRenderer3D.drawShape((class_265)var6, var20, (double)var18, var16, var14);
               IRenderer3D.end();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var10003 = 2 ^ 3;
      IMixinGameRenderer.setRenderBlockOutline(true ^ true);
   }

   public Module_AF9E7C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "java.lang.Integer.intValue()" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getValue()" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.isArrayInitializer(SimplifyExprentsHelper.java:303)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.simplifyStackVarsExprents(SimplifyExprentsHelper.java:180)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.simplifyStackVarsStatement(SimplifyExprentsHelper.java:92)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SimplifyExprentsHelper.simplifyStackVarsStatement(SimplifyExprentsHelper.java:70)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:56)
      //   at org.jetbrains.java.decompiler.modules.decompiler.StackVarsProcessor.simplifyStackVars(StackVarsProcessor.java:43)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:238)
      //
      // Bytecode:
      // 000: bipush 4
      // 001: bipush 5
      // 002: ixor
      // 003: aload 0
      // 004: dup_x1
      // 005: aconst_null
      // 006: dup
      // 007: aload 0
      // 008: dup_x1
      // 009: aconst_null
      // 00a: dup
      // 00b: aload 0
      // 00c: dup
      // 00d: dup_x2
      // 00e: aload 0
      // 00f: dup
      // 010: ldc_w "\u0015\u00028\r<!\"\u001a;\u00079\u000b"
      // 013: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 016: ldc_w "a!N E!N ];\t<A-\t*E'J#\t1F=\t)[-\t$F'B!G/\t)]"
      // 019: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 01c: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 01f: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 022: new org/rusherhack/core/setting/NumberSetting
      // 025: aload 0
      // 026: dup_x2
      // 027: dup
      // 028: pop2
      // 029: dup
      // 02a: ldc_w ":?\u00074\u00059\u000b$\u001d"
      // 02d: checkcast java/lang/String
      // 030: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 033: ldc_w "\u001cA!J#G-Z;\t'Oh] LhF=]$@&L"
      // 036: checkcast java/lang/String
      // 039: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 03c: ldc_w 1.5
      // 03f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 042: ldc_w 0.1
      // 045: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 048: ldc_w 5.0
      // 04b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 04e: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 051: ldc2_w 0.5
      // 054: invokestatic org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 057: putfield org/rusherhack/client/impl/Module_AF9E7C.disconnectCommand Lorg/rusherhack/core/setting/NumberSetting;
      // 05a: new org/rusherhack/core/setting/BooleanSetting
      // 05d: aload 0
      // 05e: dup
      // 05f: pop2
      // 060: dup
      // 061: ldc_w "\u0013\u000b'\u001a?:2\u001d#\u00079\t"
      // 064: checkcast java/lang/String
      // 067: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 06a: bipush 3
      // 06b: bipush 5
      // 06c: iand
      // 06d: dup
      // 06e: dup
      // 06f: pop2
      // 070: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 073: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 076: putfield org/rusherhack/client/impl/Module_AF9E7C.Rusherhack$46 Lorg/rusherhack/core/setting/BooleanSetting;
      // 079: new org/rusherhack/core/setting/BooleanSetting
      // 07c: aload 0
      // 07d: dup
      // 07e: pop2
      // 07f: dup
      // 080: ldc_w "\u000e@$E"
      // 083: checkcast java/lang/String
      // 086: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 089: ldc_w "(>\u0002;N#\u00062N?\u00070\u0006;\u00070\u0006#\u000b3N5\u00028\r<N \u0007#\u0006w\u000fw\r8\u00028\u001c"
      // 08c: checkcast java/lang/String
      // 08f: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 092: bipush 2
      // 093: bipush 3
      // 094: ixor
      // 095: dup
      // 096: dup
      // 097: pop2
      // 098: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09e: putfield org/rusherhack/client/impl/Module_AF9E7C.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1: new org/rusherhack/client/api/setting/ColorSetting
      // 0a4: aload 0
      // 0a5: dup
      // 0a6: pop2
      // 0a7: dup
      // 0a8: ldc_w "j'E'["
      // 0ab: checkcast java/lang/String
      // 0ae: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0b1: new java/awt/Color
      // 0b4: dup
      // 0b5: bipush 3
      // 0b6: bipush 4
      // 0b7: iand
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: sipush 255
      // 0be: bipush 1
      // 0bf: dup
      // 0c0: pop2
      // 0c1: sipush 255
      // 0c4: bipush 1
      // 0c5: dup
      // 0c6: pop2
      // 0c7: bipush 50
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: invokespecial java/awt/Color.<init> (IIII)V
      // 0cf: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 0d2: bipush 2
      // 0d3: bipush 3
      // 0d4: ixor
      // 0d5: dup
      // 0d6: dup
      // 0d7: pop2
      // 0d8: invokestatic org/rusherhack/client/api/setting/ColorSetting.setThemeSync (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0db: putfield org/rusherhack/client/impl/Module_AF9E7C.ListItemContent$3 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0de: astore 7
      // 0e0: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 0e3: aload 7
      // 0e5: putfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 0e8: astore 8
      // 0ea: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 0ed: aload 8
      // 0ef: putfield org/rusherhack/client/impl/Module_AF9E7C.EventCancellable$4 Lnet/minecraft/class_265;
      // 0f2: astore 9
      // 0f4: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 0f7: aload 9
      // 0f9: putfield org/rusherhack/client/impl/Module_AF9E7C.EventCancellableImpl2 Lnet/minecraft/class_2338;
      // 0fc: astore 10
      // 0fe: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 101: aload 10
      // 103: putfield org/rusherhack/client/impl/Module_AF9E7C.Н Lnet/minecraft/class_2248;
      // 106: bipush 1
      // 107: dup
      // 108: pop2
      // 109: anewarray 356
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: dup
      // 110: bipush 3
      // 111: bipush 4
      // 112: iand
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: ldc_w "\u0015\u00028\r<&>\t?\u0002>\t?\u001a"
      // 119: checkcast java/lang/String
      // 11c: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 11f: aastore
      // 120: checkcast [Ljava/lang/String;
      // 123: invokestatic org/rusherhack/client/api/feature/module/Module.addAliases ([Ljava/lang/String;)V
      // 126: aload 0
      // 127: bipush 4
      // 128: bipush 1
      // 129: dup
      // 12a: pop2
      // 12b: anewarray 205
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: dup
      // 132: bipush 3
      // 133: bipush 3
      // 134: ixor
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: aload 0
      // 139: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 13c: getfield org/rusherhack/client/impl/Module_AF9E7C.disconnectCommand Lorg/rusherhack/core/setting/NumberSetting;
      // 13f: aastore
      // 140: dup
      // 141: bipush 3
      // 142: bipush 1
      // 143: ishr
      // 144: dup
      // 145: dup
      // 146: pop2
      // 147: aload 0
      // 148: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 14b: getfield org/rusherhack/client/impl/Module_AF9E7C.Rusherhack$46 Lorg/rusherhack/core/setting/BooleanSetting;
      // 14e: aastore
      // 14f: dup
      // 150: bipush 2
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: aload 0
      // 155: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 158: getfield org/rusherhack/client/impl/Module_AF9E7C.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 15b: aastore
      // 15c: dup
      // 15d: bipush 3
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: aload 0
      // 162: checkcast org/rusherhack/client/impl/Module_AF9E7C
      // 165: getfield org/rusherhack/client/impl/Module_AF9E7C.ListItemContent$3 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 168: aastore
      // 169: checkcast [Lorg/rusherhack/core/setting/Setting;
      // 16c: invokestatic org/rusherhack/client/api/feature/module/Module.registerSettings ([Lorg/rusherhack/core/setting/Setting;)V
      // 16f: return
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
