package org.rusherhack.client.api.feature.hud;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public abstract class TextHudElement extends HudElement {
   private final ColorSetting Ѝ;
   private final BooleanSetting Ͳ;
   private final BooleanSetting ѿ;
   private final ColorSetting Ӄ;
   public static final double PADDING = 1.0;
   private double ҵ;
   private final boolean ҫ;
   private static boolean Ү;
   private static final long c = C_D10D50.a(-8607744140068629122L, -1161035410119527255L, MethodHandles.lookup().lookupClass()).a(76400868732080L);
   private static final String[] g;
   private static final String[] m;
   private static final Map n = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] w = new Object[62];
   private static final String[] H = new String[62];

   @Override
   public double getHeight() {
      long var1 = c ^ 124834203855610L;
      long var10001 = -4514633319725824965L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -4514278795711874253L;
      return var10000.getFontHeight() + 2.0;
   }

   public TextHudElement(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/TextHudElement.c J
      // 003: ldc2_w 134765755966945
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: iload 2
      // 00a: istore 0
      // 00b: astore 2
      // 00c: dconst_0
      // 00d: aload 2
      // 00e: dup_x2
      // 00f: aload 1
      // 010: invokespecial org/rusherhack/client/api/feature/hud/HudElement.<init> (Ljava/lang/String;)V
      // 013: ldc2_w -8196435696446797437
      // 016: lload 3
      // 017: pop2
      // 018: pop2
      // 019: putfield org/rusherhack/client/api/feature/hud/TextHudElement.ҵ D
      // 01c: new org/rusherhack/client/api/feature/hud/TextHudElement$1
      // 01f: aload 2
      // 020: dup
      // 021: pop2
      // 022: dup
      // 023: aload 2
      // 024: dup_x2
      // 025: sipush 12541
      // 028: ldc2_w 2248525977080482252
      // 02b: lload 3
      // 02c: lxor
      // 02d: pop2
      // 02e: pop
      // 02f: ldc "Color"
      // 031: ldc2_w -8195309979812640266
      // 034: lload 3
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/String
      // 03a: new java/awt/Color
      // 03d: dup
      // 03e: bipush 1
      // 03f: dup
      // 040: pop2
      // 041: sipush 14175
      // 044: ldc2_w 1969831055005899042
      // 047: lload 3
      // 048: lxor
      // 049: invokedynamic x (IJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: bipush 1
      // 04f: dup
      // 050: pop2
      // 051: sipush 13652
      // 054: ldc2_w 7837879819368913704
      // 057: lload 3
      // 058: lxor
      // 059: invokedynamic x (IJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: dup_x1
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: invokespecial java/awt/Color.<init> (III)V
      // 065: invokespecial org/rusherhack/client/api/feature/hud/TextHudElement$1.<init> (Lorg/rusherhack/client/api/feature/hud/TextHudElement;Ljava/lang/String;Ljava/awt/Color;)V
      // 068: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/api/feature/hud/TextHudElement.lambda$new$0 ()Z, ()Z ]
      // 06d: ldc2_w -8194574635610513134
      // 070: lload 3
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/util/function/BooleanSupplier
      // 076: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 079: bipush 3
      // 07a: bipush 4
      // 07b: iand
      // 07c: bipush 1
      // 07d: dup
      // 07e: pop2
      // 07f: ldc2_w -8194700350413930257
      // 082: lload 3
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setAlphaAllowed (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 088: putfield org/rusherhack/client/api/feature/hud/TextHudElement.Ѝ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 08b: ldc2_w -8194392300367222749
      // 08e: lload 3
      // 08f: pop2
      // 090: pop2
      // 091: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 094: new org/rusherhack/core/setting/BooleanSetting
      // 097: aload 2
      // 098: dup_x1
      // 099: dup_x2
      // 09a: dup
      // 09b: pop2
      // 09c: dup
      // 09d: sipush 6077
      // 0a0: ldc2_w 3482520330174393999
      // 0a3: lload 3
      // 0a4: lxor
      // 0a5: pop2
      // 0a6: pop
      // 0a7: ldc "<enc:283a5c2b>"
      // 0a9: ldc2_w -8193777850857137017
      // 0ac: lload 3
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast java/lang/String
      // 0b2: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0b5: bipush 3
      // 0b6: bipush 5
      // 0b7: iand
      // 0b8: dup
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ldc2_w -8195561409086822287
      // 0be: lload 3
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0c7: putfield org/rusherhack/client/api/feature/hud/TextHudElement.ѿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ca: new org/rusherhack/client/api/feature/hud/TextHudElement$2
      // 0cd: aload 2
      // 0ce: dup
      // 0cf: pop2
      // 0d0: dup
      // 0d1: aload 2
      // 0d2: sipush 20232
      // 0d5: ldc2_w 3125972537412466237
      // 0d8: lload 3
      // 0d9: lxor
      // 0da: pop2
      // 0db: pop
      // 0dc: ldc "Color"
      // 0de: ldc2_w -8195309979812640266
      // 0e1: lload 3
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/String
      // 0e7: new java/awt/Color
      // 0ea: dup
      // 0eb: bipush 5
      // 0ec: bipush 3
      // 0ed: ishr
      // 0ee: bipush 1
      // 0ef: dup
      // 0f0: pop2
      // 0f1: sipush 11207
      // 0f4: ldc2_w 2397606085588370873
      // 0f7: lload 3
      // 0f8: lxor
      // 0f9: invokedynamic x (IJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: bipush 1
      // 0ff: dup
      // 100: pop2
      // 101: sipush 13652
      // 104: ldc2_w 7837879819368913704
      // 107: lload 3
      // 108: lxor
      // 109: invokedynamic x (IJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: invokespecial java/awt/Color.<init> (III)V
      // 114: invokespecial org/rusherhack/client/api/feature/hud/TextHudElement$2.<init> (Lorg/rusherhack/client/api/feature/hud/TextHudElement;Ljava/lang/String;Ljava/awt/Color;)V
      // 117: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/api/feature/hud/TextHudElement.lambda$new$1 ()Z, ()Z ]
      // 11c: ldc2_w -8194574635610513134
      // 11f: lload 3
      // 120: pop2
      // 121: pop2
      // 122: checkcast java/util/function/BooleanSupplier
      // 125: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 128: bipush 3
      // 129: bipush 4
      // 12a: iand
      // 12b: bipush 1
      // 12c: dup
      // 12d: pop2
      // 12e: ldc2_w -8194700350413930257
      // 131: lload 3
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setAlphaAllowed (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 137: putfield org/rusherhack/client/api/feature/hud/TextHudElement.Ӄ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 13a: astore 5
      // 13c: bipush 5
      // 13d: bipush 2
      // 13e: ishr
      // 13f: aload 2
      // 140: dup_x1
      // 141: iload 0
      // 142: new org/rusherhack/core/setting/BooleanSetting
      // 145: aload 2
      // 146: dup_x1
      // 147: dup
      // 148: pop2
      // 149: dup
      // 14a: sipush 26893
      // 14d: ldc2_w 5755403025413279801
      // 150: lload 3
      // 151: lxor
      // 152: pop2
      // 153: pop
      // 154: ldc "<enc:6701fe26>"
      // 156: ldc2_w -8193777850857137017
      // 159: lload 3
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/String
      // 15f: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 162: bipush 3
      // 163: bipush 1
      // 164: ishr
      // 165: dup
      // 166: dup
      // 167: pop2
      // 168: ldc2_w -8195561409086822287
      // 16b: lload 3
      // 16c: pop2
      // 16d: pop2
      // 16e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 171: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 174: putfield org/rusherhack/client/api/feature/hud/TextHudElement.Ͳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 177: putfield org/rusherhack/client/api/feature/hud/TextHudElement.ҫ Z
      // 17a: bipush 1
      // 17b: dup
      // 17c: pop2
      // 17d: anewarray 191
      // 180: bipush 1
      // 181: dup
      // 182: pop2
      // 183: dup
      // 184: bipush 2
      // 185: bipush 5
      // 186: iand
      // 187: bipush 1
      // 188: dup
      // 189: pop2
      // 18a: aload 2
      // 18b: ldc2_w -8194884705430401561
      // 18e: lload 3
      // 18f: pop2
      // 190: pop2
      // 191: getfield org/rusherhack/client/api/feature/hud/TextHudElement.Ѝ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 194: aastore
      // 195: ldc2_w -8195970095961427816
      // 198: lload 3
      // 199: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: aload 2
      // 19f: aload 5
      // 1a1: ifnonnull 212
      // 1a4: ldc2_w -8196371722986909931
      // 1a7: lload 3
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: getfield org/rusherhack/client/api/feature/hud/TextHudElement.ҫ Z
      // 1ad: ifeq 239
      // 1b0: goto 1c0
      // 1b3: ldc2_w -8193908730490905583
      // 1b6: lload 3
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast net/minecraft/class_151
      // 1bc: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bf: athrow
      // 1c0: aload 2
      // 1c1: ldc2_w -8196497823677915608
      // 1c4: lload 3
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: getfield org/rusherhack/client/api/feature/hud/TextHudElement.ѿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ca: bipush 2
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: anewarray 191
      // 1d1: bipush 1
      // 1d2: dup
      // 1d3: pop2
      // 1d4: dup
      // 1d5: bipush 3
      // 1d6: bipush 4
      // 1d7: iand
      // 1d8: bipush 1
      // 1d9: dup
      // 1da: pop2
      // 1db: aload 2
      // 1dc: ldc2_w -8194946510572945011
      // 1df: lload 3
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: getfield org/rusherhack/client/api/feature/hud/TextHudElement.Ӄ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1e5: aastore
      // 1e6: dup
      // 1e7: bipush 2
      // 1e8: bipush 3
      // 1e9: ixor
      // 1ea: dup
      // 1eb: dup
      // 1ec: pop2
      // 1ed: aload 2
      // 1ee: ldc2_w -8193819211348927333
      // 1f1: lload 3
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: getfield org/rusherhack/client/api/feature/hud/TextHudElement.Ͳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f7: aastore
      // 1f8: ldc2_w -8194015240291033106
      // 1fb: lload 3
      // 1fc: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 2
      // 202: goto 212
      // 205: ldc2_w -8193908730490905583
      // 208: lload 3
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: bipush 5
      // 213: bipush 2
      // 214: ishr
      // 215: dup
      // 216: dup
      // 217: pop2
      // 218: anewarray 191
      // 21b: bipush 1
      // 21c: dup
      // 21d: pop2
      // 21e: dup
      // 21f: bipush 2
      // 220: bipush 5
      // 221: iand
      // 222: bipush 1
      // 223: dup
      // 224: pop2
      // 225: aload 2
      // 226: ldc2_w -8196497823677915608
      // 229: lload 3
      // 22a: pop2
      // 22b: pop2
      // 22c: getfield org/rusherhack/client/api/feature/hud/TextHudElement.ѿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 22f: aastore
      // 230: ldc2_w -8195970095961427816
      // 233: lload 3
      // 234: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w -8195677974263835099
      // 23c: lload 3
      // 23d: pop2
      // 23e: pop2
      // 23f: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 242: ifeq 261
      // 245: bipush 3
      // 246: newarray 10
      // 248: ldc2_w -8194486459653787846
      // 24b: lload 3
      // 24c: invokedynamic T (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: goto 261
      // 254: ldc2_w -8193908730490905583
      // 257: lload 3
      // 258: pop2
      // 259: pop2
      // 25a: checkcast net/minecraft/class_151
      // 25d: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 260: athrow
      // 261: return
   }

   public abstract String getText();

   public String getLabel() {
      long var1 = c ^ 119414130225740L;
      long var10001 = -7356157912742782114L;
      return this.getName();
   }

   public TextHudElement(String var1) {
      int var10004 = 3 >> 1;
      this(var1, (boolean)(3 >> 1));
   }

   @Override
   public boolean shouldUpdateAlignment() {
      int var10002 = 4 ^ 5;
      return (boolean)(4 ^ 5);
   }

   @Override
   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/TextHudElement.c J
      // 003: ldc2_w 34883093138495
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: dconst_1
      // 00e: dstore 9
      // 010: ldc2_w -6369832916439449091
      // 013: lload 6
      // 015: invokedynamic T (JJ)[I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a: dconst_0
      // 01b: pop2
      // 01c: astore 8
      // 01e: aload 1
      // 01f: aload 8
      // 021: ifnonnull 12b
      // 024: ldc2_w -6368434637119936821
      // 027: lload 6
      // 029: invokedynamic Ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ifeq 12a
      // 031: goto 03f
      // 034: ldc2_w -6370616256642599473
      // 037: lload 6
      // 039: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 1
      // 040: aload 8
      // 042: ifnonnull 12b
      // 045: goto 053
      // 048: ldc2_w -6370616256642599473
      // 04b: lload 6
      // 04d: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: ldc2_w -6368558813703211018
      // 056: lload 6
      // 058: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w -6370248452066135381
      // 060: lload 6
      // 062: invokedynamic v (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: checkcast java/lang/Boolean
      // 06a: ldc2_w -6369426343197542044
      // 06d: lload 6
      // 06f: invokedynamic v (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifeq 12a
      // 077: goto 085
      // 07a: ldc2_w -6370616256642599473
      // 07d: lload 6
      // 07f: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: athrow
      // 085: aload 1
      // 086: ldc2_w -6368755237916122370
      // 089: lload 6
      // 08b: invokedynamic v (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: aload 1
      // 091: ldc2_w -6368488951608761083
      // 094: lload 6
      // 096: invokedynamic v (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 1
      // 09c: ldc2_w -6370392253493037755
      // 09f: lload 6
      // 0a1: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w -6370248452066135381
      // 0a9: lload 6
      // 0ab: invokedynamic v (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: checkcast java/lang/Boolean
      // 0b3: ldc2_w -6369426343197542044
      // 0b6: lload 6
      // 0b8: invokedynamic v (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ifeq 0f4
      // 0c0: goto 0ce
      // 0c3: ldc2_w -6370616256642599473
      // 0c6: lload 6
      // 0c8: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: sipush 24329
      // 0d1: ldc2_w 7982970838852636644
      // 0d4: lload 6
      // 0d6: lxor
      // 0d7: pop2
      // 0d8: pop
      // 0d9: ldc_w "|J"
      // 0dc: ldc2_w -6369763509274746840
      // 0df: lload 6
      // 0e1: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: goto 101
      // 0e9: ldc2_w -6370616256642599473
      // 0ec: lload 6
      // 0ee: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: ldc_w "b"
      // 0f7: ldc2_w -6370412740593224359
      // 0fa: lload 6
      // 0fc: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 106: dload 9
      // 108: dconst_1
      // 109: aload 1
      // 10a: ldc2_w -6369261155904772013
      // 10d: lload 6
      // 10f: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -6369678288108713688
      // 117: lload 6
      // 119: invokedynamic v (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w -6368872504864612273
      // 121: lload 6
      // 123: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dstore 9
      // 12a: aload 1
      // 12b: dup
      // 12c: dup_x1
      // 12d: ldc2_w -6369194718851045239
      // 130: lload 6
      // 132: invokedynamic v (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: astore 0
      // 138: ldc2_w -6368755237916122370
      // 13b: lload 6
      // 13d: invokedynamic v (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aload 0
      // 143: aload 8
      // 145: ifnonnull 182
      // 148: ifnull 16a
      // 14b: goto 159
      // 14e: ldc2_w -6370616256642599473
      // 151: lload 6
      // 153: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: aload 0
      // 15a: dload 9
      // 15c: goto 184
      // 15f: ldc2_w -6370616256642599473
      // 162: lload 6
      // 164: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: sipush 4216
      // 16d: ldc2_w 5498382555049345174
      // 170: lload 6
      // 172: lxor
      // 173: pop2
      // 174: pop
      // 175: ldc_w "null"
      // 178: ldc2_w -6369763509274746840
      // 17b: lload 6
      // 17d: invokedynamic T (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: dload 9
      // 184: dconst_1
      // 185: aload 1
      // 186: ldc2_w -6369340090318511047
      // 189: lload 6
      // 18b: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w -6369678288108713688
      // 193: lload 6
      // 195: invokedynamic v (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w -6368872504864612273
      // 19d: lload 6
      // 19f: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: dconst_1
      // 1a5: dadd
      // 1a6: ldc2_w -6368639622950018979
      // 1a9: lload 6
      // 1ab: invokedynamic Ò (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/TextHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: return
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/TextHudElement.c J
      // 03: ldc2_w 122901667569424
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8410119122600694482
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: ldc2_w 8408299360995100028
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w 8410453800093002284
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28: ifnull 60
      // 2b: goto 3b
      // 2e: ldc2_w 8410602299388454624
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w 8408299360995100028
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: goto 54
      // 47: ldc2_w 8410602299388454624
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w 8409847629611326347
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 5d: ifnonnull 90
      // 60: aload 0
      // 61: ldc2_w 8409015056922390993
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 6a: aload 0
      // 6b: ldc2_w 8409260470561594637
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getDisplayName ()Ljava/lang/String;
      // 74: ldc2_w 8410186471171955225
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast java/lang/String
      // 7d: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 82: dreturn
      // 83: ldc2_w 8410602299388454624
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/api/feature/hud/TextHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: aload 0
      // 91: ldc2_w 8408638868471608178
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: getfield org/rusherhack/client/api/feature/hud/TextHudElement.ҵ D
      // 9a: dreturn
   }

   public static void բ(boolean var0) {
      Ү = var0;
   }

   public static boolean ω() {
      return Ү;
   }

   public static boolean γ() {
      boolean var0 = ω();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = c ^ 139326086091529L;
      k();
      long var10001 = 4084034478219714360L;
      բ(true);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[6];
      int var16 = 0;
      String var15 = "çrÛ\u0088@èÐÿ, P\u0092oX\u0097ì\u0010}|x³G\u009c\u0085Î©Q\u009f\u0015#.4\"\u0010<Ð©ÀØìX\u0080¥pÁA\u0092Ø\b\t\u0010ÖH\u0018á\u001b\u001f×S\u008e°Ï\u0019«wÒ\u009e";
      int var17 = "çrÛ\u0088@èÐÿ, P\u0092oX\u0097ì\u0010}|x³G\u009c\u0085Î©Q\u009f\u0015#.4\"\u0010<Ð©ÀØìX\u0080¥pÁA\u0092Ø\b\t\u0010ÖH\u0018á\u001b\u001f×S\u008e°Ï\u0019«wÒ\u009e"
         .length();
      char var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         byte var27 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = d(var19).intern();
            switch (var27) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     g = var18;
                     m = new String[6];
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "|\u0019OËz\u008a·ÿðs\u00ad«`å\u008f¼xm\u008c¸2T\u000f±";
                     int var5 = "|\u0019OËz\u008a·ÿðs\u00ad«`å\u008f¼xm\u008c¸2T\u000f±".length();
                     byte var2 = 0;

                     do {
                        byte var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        int var32 = var3++;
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
                        byte var39 = -1;
                        var6[var32] = var10004;
                     } while (var2 < var5);

                     r = var6;
                     s = new Integer[3];
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "\u0083~a\u008dÛÀïõ9_\u009dü\u0000ë¤Ù\u0010X\u001aFGCÝSRÝ&§p¼HÂä";
                  var17 = "\u0083~a\u008dÛÀïõ9_\u009dü\u0000ë¤Ù\u0010X\u001aFGCÝSRÝ&§p¼HÂä".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var27 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30591;
      if (m[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])n.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         m[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return m[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24626;
      if (s[var3] == null) {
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
         long var5 = r[var3];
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
         Object[] var9 = (Object[])t.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         s[var3] = var15;
      }

      return s[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int O(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (H[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 17;
               case 2 -> 7;
               case 3 -> 13;
               case 4 -> 63;
               case 5 -> 38;
               case 6 -> 11;
               case 7 -> 9;
               case 8 -> 0;
               case 9 -> 23;
               case 10 -> 37;
               case 11 -> 56;
               case 12 -> 39;
               case 13 -> 55;
               case 14 -> 45;
               case 15 -> 21;
               case 16 -> 62;
               case 17 -> 27;
               case 18 -> 36;
               case 19 -> 60;
               case 20 -> 8;
               case 21 -> 34;
               case 22 -> 61;
               case 23 -> 10;
               case 24 -> 2;
               case 25 -> 12;
               case 26 -> 49;
               case 27 -> 32;
               case 28 -> 4;
               case 29 -> 14;
               case 30 -> 44;
               case 31 -> 28;
               case 32 -> 30;
               case 33 -> 48;
               case 34 -> 16;
               case 35 -> 33;
               case 36 -> 26;
               case 37 -> 47;
               case 38 -> 42;
               case 39 -> 3;
               case 40 -> 50;
               case 41 -> 41;
               case 42 -> 57;
               case 43 -> 59;
               case 44 -> 54;
               case 45 -> 20;
               case 46 -> 29;
               case 47 -> 43;
               case 48 -> 22;
               case 49 -> 51;
               case 50 -> 58;
               case 51 -> 31;
               case 52 -> 24;
               case 53 -> 18;
               case 54 -> 40;
               case 55 -> 6;
               case 56 -> 1;
               case 57 -> 52;
               case 58 -> 19;
               case 59 -> 25;
               case 60 -> 46;
               case 61 -> 35;
               case 62 -> 53;
               default -> 5;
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

            H[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void k() {
      w[0] = "kxj_\"]wbh\u00038Iga#\u0012?Za$~\u0014$\\mdj_\u0003Mp~d\u001f7";
      w[1] = boolean.class;
      H[1] = "java/lang/Boolean";
      w[2] = "\u001c7D\u001cNV\u0000-F@TB\u0010.\rQPJ\u0016+W\u001c]S\u001akEW]W\u00067F\u001cTV\u0017kwWDW;0GwPF\u001e MF";
      w[3] = "!\u0015:Hu\u0002!\u0015-\u0014y\r;^-\ny\u0018</\u007fS)";
      w[4] = "cUH o\u0015JlT:mIPxD9&XWkB|{^LmN<o\u0015k|S&aU_\"";
      w[5] = void.class;
      H[5] = "java/lang/Void";
      w[6] = "4\nR0)\u000e(\u0010Pl3\u001a8\u0013\u001b}7\u0012>\u0016A02\u0016+\u0014\u001bΖ";
      w[7] = "0Iyy#|;Fh6^d(Aa\u007f";
      w[8] = "X{[\u0000E1DaY\\_%Tb\u0012MX6R'OKC0^g[\u0000u+XeYOY\u0017R}HGY#";
      w[9] = "\bf=E?(\u0014|?\u0019%<\u0004\u007ft\b!4\u0002z.E,-\u000e:)\u000e9)\u000ez=E\u000e2\u000b{(8()\u0013}4\f";
      w[10] = "\u0014\u0004tb49\u001f\u000be-X:\u0011\tgbt";
      w[11] = double.class;
      H[11] = "java/lang/Double";
      w[12] = "WY\u0010\u00101LKC\u0012L+X[@Y]/P]E\u0003\u0010\"IQ\u0005\u0011[\"MMY\u0012\u0010+L\\\u0005?K'|TN\u001a[-M";
      w[13] = "qF";
      w[14] = "e\bP\u00170Z{\u0000JXxZa\nR\u001fqA!+I\u0019rJn\u0007u\u0003n_c\u0000C\u0004";
      w[15] = "un";
      w[16] = "wk? KKkq=|Q_{rvmVL}7;aTSyw< \\F{|(zPQvjvJPMhx,mQ{`z=~MWww";
      w[17] = "!\u0004(v4L=\u001e**.X-\u001da;)K+X)='M;\u0004*v\u000f\u007f+\u0017;-4\\\r\u0019!>/^;\u0004.:*\\";
      w[18] = "=~\u0013)Y\u000b\u0014G\u000f3[W\u000eS\u001f0\u0010F\t@\u0019uM@\u0012F\u00155Y\u000b5W\b/WK\u0001\t";
      w[19] = "{sc\u001e\u0013\u0018giaB\t\fwj*S\r\u0004qop\u001e\u0000\u001d}/vU\u000f\tqs*V\u000e\u0003`/Mv\u000e\u0003`Sa^\u0005\bfdv";
      w[20] = "\u0000\u001dSH@\f\u000b\u0012B\u0007!\u0002\u0000\u0019F]";
      w[21] = int.class;
      H[21] = "java/lang/Integer";
      w[22] = "\r\u000b2Ne\r\u0011\u00110\u0012\u007f\u0019\u0001\u0012{\u0003{\u0011\u0007\u0017!Nv\b\u000bW\u0007\u0015d\u0010\u0007\u000b\u001d\u0001t\u0013#)\u001c";
      w[23] = "'U,\u0014x\u001e;O.Hb\n+LeYf\u0002-I?\u0014k\u001b!\t8Cy\u001f-JesB\u001e,j*Tk\f-U";
      w[24] = "\u0016;\u0017D/\u001d\u0016;\u0000\u0018#\u0012\fp\u0000\u0006#\u0007\u000b\u0001P[r";
      w[25] = "G+\u001b\u001a\u0003TG+\fF\u000f[]`\fX\u000fNZ\u0011X\u0000X";
      w[26] = "DX\"(`\u0015DX5tl\u001a^\u00135jl\u000fYb`55";
      w[27] = "!H5\u0013--=R7O79-Q|^31+T&\u0013>('\u0014\u0015Q0:/V!";
      w[28] = "?\u001d\u0003=H\u0000e\u0016\u0006*uY\u0006B\u0004-L\u000ea\u001b[%\u00040<DVzKWe\u001b^2u";
      w[29] = "2Bq,,w5\u0013'Iz|e(0#H}u\u000f,/|k\t\u0018,5w(dK0 \u007f\u00102\u0014*9#sd\u001cwp\u0013";
      w[30] = "2\u001b\u001dK'\f|\u0002\u0005[\u001dI\u000eA\u0014Y%O3\u0005\u0004@&13\u0016\u001c\u0003c\fw\u0006\u0005\u0000\u001d";
      w[31] = "?\u001d\u000e*D\u0019e\u0016\u000b=y͓\u0006F\u000fnAO8FPk\u0006";
      w[32] = "e_[\u001cy\u0011hES\u0018\u0001\u0002fD|\u0005m(b^U\u0017l\u0017\u000bW\u0004\u0005z\u00015HQ\u001cam";
      w[33] = "QaB\u0003\u001fVV0\u0014fO\\\u0016\u000e\u0017\u0002]\\j<\u0001\rA^R-\u0006\u0017F1";
      w[34] = "9;y\u0006chi\"k\u000f\f<7,pZ[ki{(6l>$\"q_f)l.";
      w[35] = "\u0016[:\u0018uoN\u000f*\u0013\u000fxE\u0017\u0002LwcA\"/Lh|E\u0007K\u0011d3M\u0002)Swz\u0010ku\u0018~3R\u0007-Ln8(";
      w[36] = "n$P/X\u0000;&W-9Ȭ^4G(Y\u0014\"2F3Wke:]:\t\b32\u0000s9";
      w[37] = "\t\u001b\\YN^QOLR4IZWs\bOS]JI\bHC7B\u001c\u0016EC\u0007R\u0012\u000fR2\t\u001b\\YN^QOLR4";
      w[38] = "2l!:)cde(<Hn3{\u0002,2`8h\u00061$}>\u0007d:*9 : *3:^8&*-j>u`?6\u0001";
      w[39] = "N\rU\u0003~[\u001b\u000fR\u0001\u001fů~\u001dB\u0004\u007fO\u0002\u001bC\u001fq0";
      w[40] = "x`\u001c$\u0010?r|Sqj/\u00123\bzR}/w\u0018cQ\u0003/d\u0000 \u0014>kt\u0019#j";
      w[41] = "@\fCRO|\u0018XSY5\u007f\u0013@l\u000bQm\u0013f}(5~FYW\u001eR}\u0014W[b";
      w[42] = "\f'\\p'$\\>NyHp\u00020U,\u001f']m\u000e@)}\rbR~w\u007f\u00124";
      w[43] = "'8\u001a \u001bIr:\u001d\"zMz=6,\u001fO\u0017|\u001a'B\\*8\n>A\"";
      w[44] = "5u\u0006\u001a\u001dOo~\u0003\r ԕ\f)VTE\u0016nkE\u001d\u0018\u007f7wZ\u0014\u0010\u001ca\u007f\u0007] ";
      w[45] = "Si0\u0001VP\u000by&Y'\u0004\u000ba/VN\b2o/FJnUm{^N\f\u0017~2\u0003'";
      w[46] = "2i\u0005s_4hb\u0000dbЁ\u000b2\u000e|R~gjZlY";
      w[47] = "\u0018+l\u001b+zB i\f\u0016ҁ!pg\u0014&0M(3\u0004-";
      w[48] = "3t\u000202:i\u007f\u0007'\u000fegme#\u007fv\n,S,7t7hC54\n";
      w[49] = "n\b\u0014\u0004\n/}\u0011\u0004F7jh\u000e\u0017AK}\u007f:\u001bFKqc\u000e\r:\\qy\u0005NW\u000fml\rv\u0001PwuQ\u0015WX*<a";
      w[50] = "Qy]-7dN,D6[;E\u001d@;>7u&D1!\u0001O'K;7Z\u0007*\u0010328E9Yn[";
      w[51] = "\u001egUFYlKeRD8hCbsBC\u007fJwNeQbC\u001e\u0002IZ?P#FYC<.";
      w[52] = "\n;}Bk8\\2tD\n6\u001c9zsv \u00076j(70\u0004h{\u0015s \u001dk\u0005\u0017u \u0003;eZ35\u0018P:Wp?\r0w\u0011e$f>=Mo&\u0001=oCcZY/\u007fMa:\u0014ijV\n";
      w[53] = "^(30;(YyeUԅO\\r?0m-\u001eavm\u0004";
      w[54] = "O:C_2\\\u001a8D]SX\u0012?g]5K%.OV>M\u00129)V8O\u0015\"K\u00001F\u0013C";
      w[55] = "w\u0005y}C\u001b/\u0015o%2[!\u000e\u007f*uKHSiwWL*\u0011z>\n%w\u0005y}C\u001b/\u0015o%2";
      w[56] = "at8GW\u0018;\u007f=PjҕX.|C\u000fC8c:V\u0014";
      w[57] = "z?\u0001W+\\ 4\u0004@\u0016ЛCd\u0000\u0013.\n}d_\u0016i";
      w[58] = "\u001b/\u007f2f[A$z%[\u0004O6\u0000%1\u0006FJy&9S\\w=6 P\"";
      w[59] = "4J\u001c~a\u0015nA\u0019i\\҆\r\u0016L09LoT_yd";
      w[60] = "\u001fYD\u0013&X\u0001\u0018J\u0004\\Y\u0015&Z\u00111\f\u0011\u001c\n\b#\u0005";
      w[61] = "J:n\u0004;.\u001c3g\u0002Z#K-X\t<0f<w\u0001:0&ni\u0014?'F#/\u0001$L";
   }

   private static Class P(long var0, long var2) {
      Class var5 = null;
      int var4 = O(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(H[var4]);
            w[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field u(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field v(Class var0, String var1, Class var2) {
      Field var3 = u(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = v(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field Q(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = H[var4];
         int var7 = var6.indexOf(8);
         Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = P(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = u(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = v(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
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
               var12 = P(1411535474671343L, 0L);
            }
         }
      }
   }

   private static Method u(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method v(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = u(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = v(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method R(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = H[var4];
         int var7 = var6.indexOf(8);
         Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = P(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = u(var23, var10, var15, var13, var14);
            if (var26 != null) {
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = P(1411535474671343L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = v(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     w[var4] = var19;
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
               var23 = P(1411535474671343L, 0L);
            }
         }
      }
   }

   private static MethodHandle k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 210 && var8 != 'C' && var8 != 193) {
            var11 = R(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = Q(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static Object k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = k(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite p(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("k".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/TextHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
