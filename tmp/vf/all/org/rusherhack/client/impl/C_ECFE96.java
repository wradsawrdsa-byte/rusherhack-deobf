package org.rusherhack.client.impl;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_ECFE96 extends C_93551E {
   private final C_D0D219 Ş;
   public static IGraphic ʁ;
   private static final long a = C_D10D50.a(5573262385595585651L, -5268720922685536179L, MethodHandles.lookup().lookupClass()).a(241375713120337L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final Object[] l = new Object[77];
   private static final String[] m = new String[77];

   public boolean method_25404(class_11908 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 03: ldc2_w 122371710967215
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 7
      // 0b: ldc2_w -6571006354144825984
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: aload 1
      // 15: dup
      // 16: dup_x1
      // 17: ldc2_w -6570410226776552496
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual net/minecraft/class_11908.comp_4795 ()I
      // 20: istore 5
      // 22: ldc2_w -6571798867953655150
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual net/minecraft/class_11908.comp_4796 ()I
      // 2b: istore 6
      // 2d: ldc2_w -6568819097315597381
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual net/minecraft/class_11908.comp_4797 ()I
      // 36: istore 0
      // 37: istore 4
      // 39: ldc2_w -6571678318013918217
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w -6568676837744413266
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w -6570669842397600693
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 54: iload 5
      // 56: iload 6
      // 58: iload 0
      // 59: ldc2_w -6571567937772882592
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.keyTyped (III)Z
      // 62: iload 4
      // 64: ifne 94
      // 67: ifeq 8e
      // 6a: goto 7a
      // 6d: ldc2_w -6569816089829712881
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 2
      // 7b: bipush 3
      // 7c: ixor
      // 7d: dup
      // 7e: dup
      // 7f: pop2
      // 80: ireturn
      // 81: ldc2_w -6569816089829712881
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: checkcast net/minecraft/class_151
      // 8a: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8d: athrow
      // 8e: aload 7
      // 90: aload 1
      // 91: invokespecial org/rusherhack/client/impl/C_93551E.method_25404 (Lnet/minecraft/class_11908;)Z
      // 94: ireturn
   }

   @Override
   public void method_25419() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 003: ldc2_w 97176514993992
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 7361985502839932233
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 014: new net/minecraft/class_11909
      // 017: aload 4
      // 019: dup_x1
      // 01a: dup
      // 01b: pop2
      // 01c: dup
      // 01d: dconst_0
      // 01e: dup2
      // 01f: new net/minecraft/class_11910
      // 022: dup
      // 023: bipush 3
      // 024: bipush 3
      // 025: ixor
      // 026: bipush 1
      // 027: dup
      // 028: pop2
      // 029: bipush 2
      // 02a: bipush 5
      // 02b: iand
      // 02c: bipush 1
      // 02d: dup
      // 02e: pop2
      // 02f: invokespecial net/minecraft/class_11910.<init> (II)V
      // 032: invokespecial net/minecraft/class_11909.<init> (DDLnet/minecraft/class_11910;)V
      // 035: ldc2_w 7361434270912432472
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_11909
      // 03e: invokevirtual org/rusherhack/client/impl/C_ECFE96.method_25406 (Lnet/minecraft/class_11909;)Z
      // 041: ldc2_w 7362121266403217680
      // 044: lload 1
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 04a: ldc2_w 7363499867200337737
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 053: ldc2_w 7364424119411923679
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudTheme ()Lorg/rusherhack/client/api/ui/theme/ITheme;
      // 05c: astore 0
      // 05d: ldc2_w 7362121266403217680
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 066: ldc2_w 7364014975344227960
      // 069: lload 1
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 06f: ldc2_w 7362121266403217680
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 078: ldc2_w 7363499867200337737
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 081: aload 0
      // 082: ldc2_w 7361356864830861785
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: checkcast org/rusherhack/client/api/ui/theme/ITheme
      // 08b: invokevirtual org/rusherhack/client/impl/C_B4FC8B.ը (Lorg/rusherhack/client/api/ui/theme/ITheme;)Lorg/rusherhack/client/api/config/Configuration;
      // 08e: ldc2_w 7361506864858916655
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: checkcast org/rusherhack/client/api/config/Configuration
      // 097: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 09a: ldc2_w 7362121266403217680
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0a3: ldc2_w 7364014975344227960
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 0ac: ldc2_w 7362121266403217680
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0b5: ldc2_w 7364904715509445238
      // 0b8: lload 1
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual org/rusherhack/client/C_D4316F.Ü ()Lorg/rusherhack/client/impl/C_D0D219;
      // 0be: ldc2_w 7364318214986379159
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual org/rusherhack/client/impl/C_D0D219.Ȫ ()Lorg/rusherhack/client/api/config/Configuration;
      // 0c7: ldc2_w 7361506864858916655
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast org/rusherhack/client/api/config/Configuration
      // 0d0: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 0d3: aload 4
      // 0d5: invokespecial org/rusherhack/client/impl/C_93551E.method_25419 ()V
      // 0d8: pop
      // 0d9: pop2
      // 0da: istore 3
      // 0db: iload 3
      // 0dc: ifne 116
      // 0df: ldc2_w 7365566075755234088
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 0e8: ifeq 10c
      // 0eb: goto 0fb
      // 0ee: ldc2_w 7364621488109461224
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: goto 10d
      // 0ff: ldc2_w 7364621488109461224
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: bipush 1
      // 10d: ldc2_w 7364532442734986005
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 116: return
   }

   public boolean method_25400(class_11905 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 03: ldc2_w 130825770341454
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w -1356145068744792991
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.Ғ ()I
      // 14: aload 1
      // 15: dup
      // 16: ldc2_w -1356000540646587515
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual net/minecraft/class_11905.comp_4793 ()I
      // 1f: istore 0
      // 20: ldc2_w -1355700452326396256
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual net/minecraft/class_11905.comp_4794 ()I
      // 29: pop
      // 2a: istore 4
      // 2c: ldc2_w -1356237883930207722
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 35: ldc2_w -1353817121533641649
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 3e: ldc2_w -1355210613704774230
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 47: iload 0
      // 48: i2c
      // 49: ldc2_w -1355078211998375731
      // 4c: lload 2
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.charTyped (C)Z
      // 52: iload 4
      // 54: ifne 84
      // 57: ifeq 7e
      // 5a: goto 6a
      // 5d: ldc2_w -1354938466365827602
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: bipush 3
      // 6b: bipush 5
      // 6c: iand
      // 6d: dup
      // 6e: dup
      // 6f: pop2
      // 70: ireturn
      // 71: ldc2_w -1354938466365827602
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: aload 5
      // 80: aload 1
      // 81: invokespecial org/rusherhack/client/impl/C_93551E.method_25400 (Lnet/minecraft/class_11905;)Z
      // 84: ireturn
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      long var5 = a ^ 8036277625188L;
      super.method_25394(var1, var2, var3, var4);
      RenderContext var8 = new RenderContext(var1, var4);
      d<"ê">(
         d<"ê">(d<"ê">(d<"O">(6343282037335600956L, var5), 6349010267351648613L, var5), 6348706117394176128L, var5),
         var8,
         (double)var2,
         (double)var3,
         6348011816569657398L,
         var5
      );
      d<"ê">(
         d<"ê">(d<"ê">(d<"O">(6343282037335600956L, var5), 6349010267351648613L, var5), 6349143145602058616L, var5),
         var8,
         (double)var2,
         (double)var3,
         6342210203524192016L,
         var5
      );
   }

   public C_ECFE96() {
      long var1 = a ^ 130304934222661L;
      C_ECFE96 var3 = this;
      short var10001 = 18619;
      long var10002 = 5607978458080959806L ^ var1;
      super("Hud Editor");

      C_ECFE96 var6;
      label13: {
         try {
            short var10003 = 21256;
            long var20 = 6056665049215551116L ^ var1;
            var20 = 7072018879202682162L;
            String var16 = C_A4B63F.U("<enc:18fb5226>");
            int var22 = b<"n">(6998, 8252633386414880238L ^ var1);
            boolean var23 = true;
            int var10005 = b<"n">(30917, 5964167800132785788L ^ var1);
            boolean var10007 = true;
            VectorGraphic var9 = new VectorGraphic(var16, var22, var10005);
            long var17 = 7077661320600688485L;
            ʁ = var9;
            var10002 = 7079510080803595514L;
            var3.R(var9);
         } catch (IOException var4) {
            long var10000 = 7079540938106315253L;
            Logger var5 = C_D4316F.Ԥ;
            var10001 = 32117;
            var10002 = 2202986895860132083L ^ var1;
            var10002 = 7078006754437883954L;
            String var8 = "Failed to load HudEditor icon";
            int var10004 = 2 ^ 3;
            Object[] var13 = new Object[2 ^ 3];
            int var18 = 1;
            var18 = 3 >> 2;
            boolean var10006 = true;
            var13[var18] = var4;
            d<"ê">(var5, var8, var13, 7078348395727790528L, var1);
            var6 = this;
            break label13;
         }

         var6 = this;
      }

      long var10 = 7072530112279287069L;
      var10002 = 7077489492742059643L;
      var6.Ş = C_D4316F.π.Ü();
   }

   @Override
   public void ȓ(class_332 var1, int var2, int var3, float var4) {
   }

   @Override
   public float Ǩ() {
      long var1 = a ^ 51044204626520L;
      long var10000 = 4268273645049564160L;
      long var10001 = 4260438304448309849L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 4262388423382760380L;
      HudHandlerBase var4 = var3.getHudHandler();
      var10001 = 4261348979886230658L;
      PanelHandlerBase var5 = var4.getHudManagerPanel();
      var10001 = 4262258093621200149L;
      return var5.getScale();
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      long var2 = a ^ 67238268537440L;
      long var10004 = -929247441527050791L;
      double var4 = var1.comp_4798();
      long var10003 = -928075037749418282L;
      double var6 = var1.comp_4799();
      long var10002 = -935751356772586215L;
      int var9 = var1.method_74245();
      long var10001 = -935650243404069832L;
      var10002 = -929978637843160479L;
      C_B4FC8B var10 = C_D4316F.π.Է();
      var10002 = -927995529336147068L;
      HudHandlerBase var11 = var10.getHudHandler();
      long var10005 = -928988757210712335L;
      var11.mouseReleased(var4, var6, var9);
      super.method_25406(var1);
      int var14 = 5 >> 2;
      return (boolean)(5 >> 2);
   }

   @Override
   public void method_25426() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 03: ldc2_w 103220427604466
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -5147329263533663245
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 14: ldc2_w -5147183604600418390
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1d: ldc2_w -5149182703213516301
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 26: ldc2_w -5148326598424659946
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 2f: ldc2_w -5149538667251691736
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getHudManagerPanel ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 38: astore 0
      // 39: istore 3
      // 3a: aload 4
      // 3c: iload 3
      // 3d: ifeq c6
      // 40: checkcast org/rusherhack/client/api/accessors/gui/IMixinScreen
      // 43: ldc2_w -5149117060903308274
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinScreen.isInitialized ()Z 1
      // 4e: ifne c4
      // 51: goto 61
      // 54: ldc2_w -5148069880654020526
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 0
      // 62: iload 3
      // 63: ifeq 8a
      // 66: goto 76
      // 69: ldc2_w -5148069880654020526
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: ifnull c4
      // 79: goto 89
      // 7c: ldc2_w -5148069880654020526
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: aload 0
      // 8a: iload 3
      // 8b: ifeq bb
      // 8e: ldc2_w -5147700089657560226
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: getfield org/rusherhack/client/api/ui/ElementHandlerBase.positionsInitialized Z
      // 97: ifne c4
      // 9a: goto aa
      // 9d: ldc2_w -5148069880654020526
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: aload 0
      // ab: goto bb
      // ae: ldc2_w -5148069880654020526
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: checkcast net/minecraft/class_151
      // b7: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ba: athrow
      // bb: ldc2_w -5149278241241104738
      // be: lload 1
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.setDefaultPositions ()V
      // c4: aload 4
      // c6: invokespecial org/rusherhack/client/impl/C_93551E.method_25426 ()V
      // c9: return
   }

   public boolean method_16803(class_11908 var1) {
      return super.method_16803(var1);
   }

   public boolean method_25401(double param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 03: ldc2_w 84702731723321
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w 1970909399166613560
      // 0c: lload 9
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 13: istore 11
      // 15: ldc2_w 1971053958453816417
      // 18: lload 9
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1f: ldc2_w 1963988855846128184
      // 22: lload 9
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 29: ldc2_w 1965373555153853405
      // 2c: lload 9
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 33: dload 1
      // 34: dload 3
      // 35: dload 7
      // 37: ldc2_w 1963773253445868276
      // 3a: lload 9
      // 3c: pop2
      // 3d: pop2
      // 3e: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.mouseScrolled (DDD)Z
      // 41: iload 11
      // 43: ifeq 79
      // 46: ifeq 6f
      // 49: goto 5a
      // 4c: ldc2_w 1965101407680684953
      // 4f: lload 9
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 5
      // 5b: bipush 2
      // 5c: ishr
      // 5d: dup
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
      // 61: ldc2_w 1965101407680684953
      // 64: lload 9
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 0
      // 70: dload 1
      // 71: dload 3
      // 72: dload 5
      // 74: dload 7
      // 76: invokespecial org/rusherhack/client/impl/C_93551E.method_25401 (DDDD)Z
      // 79: ireturn
   }

   @Override
   public boolean method_25402(class_11909 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ECFE96.a J
      // 03: ldc2_w 113383530345555
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3661363061710836142
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_93551E.ϵ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: astore 10
      // 16: aload 10
      // 18: aload 1
      // 19: dup
      // 1a: dup_x1
      // 1b: ldc2_w -3663119366544239638
      // 1e: lload 3
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual net/minecraft/class_11909.comp_4798 ()D
      // 24: dstore 6
      // 26: ldc2_w -3662118555566352155
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual net/minecraft/class_11909.comp_4799 ()D
      // 2f: dstore 8
      // 31: ldc2_w -3661196556223458518
      // 34: lload 3
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual net/minecraft/class_11909.method_74245 ()I
      // 3a: istore 0
      // 3b: aload 1
      // 3c: iload 2
      // 3d: invokespecial org/rusherhack/client/impl/C_93551E.method_25402 (Lnet/minecraft/class_11909;Z)Z
      // 40: iload 5
      // 42: ifeq 95
      // 45: ifeq 6c
      // 48: goto 58
      // 4b: ldc2_w -3661607607948429837
      // 4e: lload 3
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: bipush 2
      // 59: bipush 3
      // 5a: ixor
      // 5b: dup
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
      // 5f: ldc2_w -3661607607948429837
      // 62: lload 3
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: ldc2_w -3661218450447746549
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 75: ldc2_w -3662737788639896494
      // 78: lload 3
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 7e: ldc2_w -3662478989243150921
      // 81: lload 3
      // 82: pop2
      // 83: pop2
      // 84: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase;
      // 87: dload 6
      // 89: dload 8
      // 8b: iload 0
      // 8c: ldc2_w -3661986072411010708
      // 8f: lload 3
      // 90: pop2
      // 91: pop2
      // 92: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.mouseClicked (DDI)Z
      // 95: iload 5
      // 97: ifeq c5
      // 9a: ifeq c1
      // 9d: goto ad
      // a0: ldc2_w -3661607607948429837
      // a3: lload 3
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_151
      // a9: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac: athrow
      // ad: bipush 4
      // ae: bipush 5
      // af: ixor
      // b0: dup
      // b1: dup
      // b2: pop2
      // b3: ireturn
      // b4: ldc2_w -3661607607948429837
      // b7: lload 3
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/impl/C_ECFE96.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: bipush 0
      // c2: bipush 1
      // c3: dup
      // c4: pop2
      // c5: ireturn
   }

   public void method_16014(double var1, double var3) {
      long var5 = a ^ 109965200092484L;
      long var10000 = 1452338500807975708L;
      long var10001 = 1458133285124490565L;
      C_B4FC8B var7 = C_D4316F.π.Է();
      var10001 = 1457831334669472928L;
      HudHandlerBase var8 = var7.getHudHandler();
      long var10003 = 1457068727268969778L;
      var8.mouseMoved(var1, var3);
   }

   @Override
   public void method_25393() {
      super.method_25393();
   }

   static {
      c();
      long var11 = a ^ 1674032897364L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[3];
      int var18 = 0;
      String var17 = "S\u0080\nÏ\u0007²\u0007í+*|x³\u0007F$\\\u0088üi\u0081]\u0003\"½Iç\"\u008a±\u0006h¹XÊQ\u0082\u0019¶1\u0013ý\tç=\u008f\ts(íØ¢Êø8Ü\u0007\u0012\u00ad\u0095\u0002ú\u0018\u0005\u0093\u0014 \u0082\u0089\u0084E)\u0087;ï·ÂÛdö Ê\u008c\u0005=\u001eèMù'\u0082JK\u0091ö¸\u000b=°V¼4\u0007\u0097(\u001f%Í¨¯þGÑ0ø¶%\u0080\u0016\u0091\tÐ%&Ã©¢\u009cÄR%\u0098ñÒpDÍÎ¶l<J\u0011+Ê \u0005n¨x\u008ak1oe£Ñ\u0090\u0089\u001bÓÊ";
      int var19 = "S\u0080\nÏ\u0007²\u0007í+*|x³\u0007F$\\\u0088üi\u0081]\u0003\"½Iç\"\u008a±\u0006h¹XÊQ\u0082\u0019¶1\u0013ý\tç=\u008f\ts(íØ¢Êø8Ü\u0007\u0012\u00ad\u0095\u0002ú\u0018\u0005\u0093\u0014 \u0082\u0089\u0084E)\u0087;ï·ÂÛdö Ê\u008c\u0005=\u001eèMù'\u0082JK\u0091ö¸\u000b=°V¼4\u0007\u0097(\u001f%Í¨¯þGÑ0ø¶%\u0080\u0016\u0091\tÐ%&Ã©¢\u009cÄR%\u0098ñÒpDÍÎ¶l<J\u0011+Ê \u0005n¨x\u008ak1oe£Ñ\u0090\u0089\u001bÓÊ"
         .length();
      char var16 = 'P';
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var27 = b(var21).intern();
         int var10001 = -1;
         var20[var18++] = var27;
         if ((var15 += var16) >= var19) {
            d = var20;
            e = new String[3];
            i = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "¥Ë\u0084\u000f Þ\raªæS\u0095\fnï¡";
            int var5 = "¥Ë\u0084\u000f Þ\raªæS\u0095\fnï¡".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            g = var6;
            h = new Integer[2];
            return;
         }

         var16 = var17.charAt(var15);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30640;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_ECFE96", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_ECFE96" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19597;
      if (h[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = g[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_ECFE96", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         h[var3] = var15;
      }

      return h[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_ECFE96" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 13;
               case 2 -> 35;
               case 3 -> 45;
               case 4 -> 58;
               case 5 -> 38;
               case 6 -> 9;
               case 7 -> 0;
               case 8 -> 42;
               case 9 -> 23;
               case 10 -> 43;
               case 11 -> 16;
               case 12 -> 26;
               case 13 -> 15;
               case 14 -> 62;
               case 15 -> 44;
               case 16 -> 6;
               case 17 -> 27;
               case 18 -> 33;
               case 19 -> 30;
               case 20 -> 52;
               case 21 -> 20;
               case 22 -> 55;
               case 23 -> 32;
               case 24 -> 2;
               case 25 -> 10;
               case 26 -> 47;
               case 27 -> 37;
               case 28 -> 61;
               case 29 -> 63;
               case 30 -> 31;
               case 31 -> 54;
               case 32 -> 49;
               case 33 -> 41;
               case 34 -> 19;
               case 35 -> 60;
               case 36 -> 12;
               case 37 -> 21;
               case 38 -> 28;
               case 39 -> 14;
               case 40 -> 36;
               case 41 -> 50;
               case 42 -> 11;
               case 43 -> 29;
               case 44 -> 22;
               case 45 -> 59;
               case 46 -> 8;
               case 47 -> 25;
               case 48 -> 17;
               case 49 -> 46;
               case 50 -> 51;
               case 51 -> 7;
               case 52 -> 4;
               case 53 -> 24;
               case 54 -> 3;
               case 55 -> 56;
               case 56 -> 48;
               case 57 -> 39;
               case 58 -> 57;
               case 59 -> 53;
               case 60 -> 18;
               case 61 -> 5;
               case 62 -> 34;
               default -> 1;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      l[0] = "\u0006>$\u001f},\u001a$&Cg8\n'mRc0\f\"7\u001fn)\u0000b6X!1\u001c(myz=!--Uc<\u001b\u000e\"Bj";
      l[1] = double.class;
      m[1] = "java/lang/Double";
      l[2] = boolean.class;
      m[2] = "java/lang/Boolean";
      l[3] = "\u007fE\bV0[c_\n\n*Os\\A\u001b.GuY\u001bVН";
      l[4] = "\u001c,\u001ae=\\\u00006\u00189'H\u00105S(#@\u00160\te&D\u00032Sӫ";
      l[5] = "\b{q\u0002\n\u001d\u0014as^\u0010\t\u0004b8O\u0014\u0001\u0002gb\u0002\u0011\u0005\u0017e8Ũ";
      l[6] = "\u001aHh\bGy\u001aH\u007fTKv\u0000\u0003\u007fJKc\u0007r-\u0013\u001b";
      l[7] = "#\rp%\tD?\u0017ry\u0013P/\u00149h\u0017X)\u0011c%\u0012\\<\u00139Ę";
      l[8] = int.class;
      m[8] = "java/lang/Integer";
      l[9] = "ldd\u001bM\u0019ldsGA\u0016v/sYA\u0003q^!\u0004\u0019@;";
      l[10] = "v\u0002\u000f\u001f\u0013bj\u0018\rC\tvz\u001bFR\r~|\u001e\u001c\u001f\bzi\u001cFљ";
      l[11] = "\u0000\u0000D\u007f?j\u001c\u001aF#%~\f\u0019\r2!v\n\u001cW\u007f$r\u001f\u001e\rң";
      l[12] = "sk\to\\\toq\u000b3F\u001d\u007fr@\"B\u0015yw\u001aoO\fu7\u001c$@\u0018yk@\u0013K\u0012x|\u001c\u0002A\u0012h|\u00165";
      l[13] = void.class;
      m[13] = "java/lang/Void";
      l[14] = " x\rqV1 x\u001a-Z>:3\u001a3Z+=BHn\u0002hv";
      l[15] = "`wH\u001aYf|mJFCrln\u0001WGzjk[\u001aJcf+Z]\u0005Vc`BQEgGdAPGv}GNGN";
      l[16] = "fx\u0013\\\u001d\u0006zb\u0011\u0000\u0007\u0012jaZ\u0011\u0003\u001ald\u0000\\\u000e\u0003`$\u0015\u0011\f\u0016zy\u001b\u0000\u001c]n\u007f\u001d\\&>`r\u001d\u001c<\u0010{o\u0011\u001c";
      l[17] = "\u0015\u001dQNW\u001b\t\u0007S\u0012M\u000f\u0019\u0004\u0018\u0003I\u0007\u001f\u0001BND\u001e\u0013AC\t\u000b\u001e\u001b\u0001S\f\u000b>\u001b\u0001S\fm\u000f\u0014\u000bZ\u0005W,\u001b\u001cS";
      l[18] = float.class;
      m[18] = "java/lang/Float";
      l[19] = "73LL\u001cF+)N\u0010\u0006R;*\u0005\u0001\u0001A=oX\u0007\u001aG1/LL=V,5B\f\t";
      l[20] = "OUtRL\nSOv\u000eV\u001eCL=\u001fR\u0016EIgRW\u0012PK=\u0087";
      l[21] = "0a!XN\u0013,{#\u0004T\u0007<xh\u0015P\u000f:}2X]\u00166=%\u0019R\u00006th5S\b9z!\u0003N\u0007+z)\u0018";
      l[22] = "+Yt\fL#7CvPV7'@=AR?!Eg\fW;4G=ԅ";
      l[23] = "\u0007\u0005\u001ek\u001d\u0014\u001b\u001f\u001c7\u0007\u0000\u000b\u001cW&\u0003\b\r\u0019\rk\u000e\u0011\u0001Y\f,A\u0015\u0000\u0012\u0014 A(<\u001f\u001c(\n";
      l[24] = "<@kb!\f Zi>;\u00180Y\"/<\u000b6\u001c`#4\u001e:\\kb\u001a5<U";
      l[25] = ">\u0016\u001dHLJ5\u0019\f\u00071R&\u001e\u0005N";
      l[26] = "C\\Z*\tg6|Q%\u0018(WrZ.\u001cr#";
      l[27] = " .$\u0019d\u0004<4&E~\u0010,7mTz\u0018*27\u0019\u007f\u001c?0mΞ";
      l[28] = "18qdX?-\"s8B+=!8)F#;$bdK:7dd/D.;88-X+.\"\u007f)\u0004\u0003\u00198w:B#=";
      l[29] = "Kc\u000b:\u0018\u0001Wy\tf\u0002\u0015GzBw\u0005\u0006A?\u0000{\r\u0013M\u007f\u000b:&\u001bCv\tf";
      l[30] = "}\u0012o\u001d\u001a>a\bmA\u0000*q\u000b&P\u0004\"w\u000e|\u001d\t;{N}ZF<{\u000el\\\u001feE\tfW\u0007<Q\u000ffG\r%f(i]\f'w\u0012JR\u001b.";
      l[31] = char.class;
      m[31] = "java/lang/Character";
      l[32] = "lskJ\b\fls|\u0016\u0004\u0003v8|\b\u0004\u0016qI.U\\U7";
      l[33] = "cga`\t\u0005hhp/h\u000bcctu";
      l[34] = "\u0016E6V\r)\u0016@4*\u000bp\u0005C6q\u0005m\u001f\\?G\u0002\u0017A\u00065E\u0011rDQ6\u0012n.FV4U\u000b+\u0011Uc*W)\u0016W$OR~\u0015\u0000[\u0013\u000bs\u0005\u0006=\u0011\u0002n\u00138";
      l[35] = "\"o|a4\u001dxqxq]OtveTa\u001b\",\u001d=f\\n.{n \u001ck\u0013";
      l[36] = "S\u0005tG0\u0014C\u00147[Z\u0010W\t\tN4\u0002G\u00119{=\u0010[\t$D<\u0010:D\"F'\b\\\u0016zG!k";
      l[37] = "k2c\u0019\u0002*2&f\n{նQq|\u0017E77:l\u001b@I";
      l[38] = "\u0016tF\u001b\u0006\u001f\u0016jFXt\u0019\u0007WJ\u0003\b\u0019\u0015rM\u0010\u0019\u0014|/I\u0006\tF\u001a-@\u001b\u001fx";
      l[39] = "\b\"a8\u001bVC2m=eZ2lk`\u0004\\\u0002jly\u000f0";
      l[40] = "\u0016 Q~4-\u0016%S\u00028~\u0004\u001dAn\u0012z\u001e4So-K\u0011;QfWxCl@f)q\u0005cY\u0002";
      l[41] = "5ek\u0005o\u0000%cd\u0013Wɐ[px\u00028\u00118 m\u000f2r";
      l[42] = "5FW.\u0015>~V[+k7bKtm\u0007\u0004oZQ}k7eG\b|\u0005!cN[\u0010";
      l[43] = "tc)\u0004mmtf+xk4ge)\"c7ww?\u0015bS# *\u0017q6&w)@\u000ej$p+\u0007koss|x0hbcy\u001ec.\"fDIi6g}\"\u001b17a\u001e";
      l[44] = "^$>Z\u0005~\u00070;I|ʹd0aT\u0001`\u000011\u0007\u0019\u001d";
      l[45] = "\u0003LN#\u000fH\u000f\f@pqh>\u0016Z|\u000bWC\u001fM/L2\u000f\u0013B=\u0012T]KC;q";
      l[46] = "rrhv\u000eR+fmewԝHh=e\u0011Uyg6p\u001e";
      l[47] = "hS[X\u0019N+\\\u0012K$T1]\u001a`\u0018\u0000g\bb\u000e\u001aQ9G\u0007\u000bMRn8";
      l[48] = "<Z\u0004m7\u0014<_\u0006\u00111M/\\\u0004Z0K9D\u0004}T\u0013lI\u0006n1\u0016;JQ\u0011m\u0014<H\u0016thC?\u001fi/oR/\u001a\u000f|)\u0012*'Pt0WlAR}-AR";
      l[49] = "\u0015B \u0002o.LV%\u0011\u0016\u0099/U6\u0005xu]E0\nnM";
      l[50] = "^-Q>>UN<\u0012\"TRP&\u0001&5MQ&!<5VV4\u0004;&G[]Y?0W\t;[6-A";
      l[51] = "64`&\u0001{4)c;?ʟ\r7$bEsp>31\u0002";
      l[52] = "VC\u001bZbDC\u001d\u0019]\u0018ƞ:\u001aGGeD\\\u0018NZsz\u000bDG^{\u001cY\u001cFX\u0018";
      l[53] = "1Z0CQ\"3G3^o&\n\u0007hU\nt4Fn\u0002\u0000O6Zg^Tqw\\0To";
      l[54] = "\u001e|B(wG\u001ey@Tq\u001e\rzB\u0011s\u0007\u001dm/m*\u0017\u001f~Jh}\u0014H\u0001\u0016jz\u0016\u000fd\u0013=yAp0H1i\u001a\u0016b\u00100oy";
      l[55] = "nyT\u0011\u0010(n|Vm\t{fhT\u0017s&aa\u0005\u001cC.b\u007f\\mJ(nkF\bO\u007fm<9TMxo{\\Q\u001a{8\u0004\b\n\u0016kcbZR\u0017m\u0000";
      l[56] = "ZI\u001e\u0005\u0012/P\u001bM\to}>FQ\u000e\u0002mX@\u0014\rRQ^Y\u0015XS7X\u001c\u0016\bo";
      l[57] = "4:\u001aU=1\u007f*\u0016PC8c79\u0016/\u0017g-\u0015\u000f.-\u000e%\u0004\u0006?40%\u0001\u0004C";
      l[58] = ",\u001bb=CN9E`:9ձ@B> DN&@7=Rp";
      l[59] = "dV>H\u001f}dS<4\u0017#cQ\u000fE\u0004.f+7W\u0017>oE9E\f.\n\u00126P\u0001}l\u0010?M\u0017C";
      l[60] = ")]Y7WWsC]'>\u0005\u007fD@\u0002\u0002Q)\u001c8k\u0005\u0016e\u001c^8CV`!";
      l[61] = "zjE5qPhfY4@PoaA6@]j Kp&[/#\u001bL!_i#X><Dwt&}'Xhx@/\u007fYn\u001b";
      l[62] = "M]G\u0016Eu\u000eR\u000e\u0005xo\u0014S\u0006.D;B\u0007~@Fj\u001cI\u001bE\u0011iK6";
      l[63] = "_%g5.{O4$)Dk[)\r:-`[U=/)oF?il):6";
      l[64] = "X\u007fC\u001a\u0012BZb@\u0007,J\u000eb\u001a\u0005@xY#FZ\u0012/]uC\r\u0011^\u001ez\n\u001e,\u0016\u0006z\u0007\\J\u0014\u000fg\u0011b";
      l[65] = "U\u0004_W;\u000eTT\fOF\u0011QKQa!\fVTS*+\u0013QZ_I{\u0006\\P<\u0013#\u000eE\u000bZ\u0011*\u0013S5";
      l[66] = "\u000e\u0012\u0003R\u0016y\u0006\u000bZSwt\f\u0015DfK ZL<\u000fLg\u0016MZ\\\n'\u0013p";
      l[67] = "v~[1md~(X>\u0001T\u0014w^xl5rq\u001b{<\tth\u001a.=or-\u0019~\u0001";
      l[68] = "Z=h\u0002t<V}fQ\nӜg;:\u0019w{\u0001h|YrF";
      l[69] = "?2MvZ)`%\u00160b#m$\u001dg\u0018Y0#\u00146\u0013i8 \nob`>,\u001eu\u0007ei/I\n[gn-\u000eo^0mzq;\u0005<}!\u0017i]={B";
      l[70] = ".3Iv;A&*\u0010wZL,4\u000eBf\u0018zjv+a_6l\u0010x'\u001f3Q";
      l[71] = "\u0004|a\u0013\nCOlm\u0016tՅ>bh]HIPtnT\u001b%StkB\u0017F\u0003afHt";
      l[72] = "p~xYO\u0011|>v\n1ΖMx*BLV++l\u0002Ik";
      l[73] = "eL5\u001e.>?R1\u000eGl3U,+{8e\u000eTB|\u007f)\r2\u0011:?,0";
      l[74] = "#yK\rL\u0013zmN\u001e5θ\u0019:\\\u000eX\tzcH\u000bK";
      l[75] = "=|dL2*~s-_\u000f>nk=Dc\f<+g\u001f2[=,%^2=nje[\u000f";
      l[76] = " \u001asCx\u0018 \u001fq?xK?;oGvJNY%Gf\u001b(\nc\u0007c&p\\fB&@#\u001a&G\u001b\u0018u\u001fc\u0002}K3_f?\"C*\u001a Y J7\f\u001e";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = j(2350772399255328L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(2350772399255328L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(2350772399255328L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 227 && var8 != 'O' && var8 != 228) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_ECFE96" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
