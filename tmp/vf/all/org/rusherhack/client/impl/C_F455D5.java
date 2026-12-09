package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class C_F455D5 extends TextHudElement {
   private final BooleanSetting ŗ;
   private final BooleanSetting ɑ;
   private final NumberSetting<Double> È;
   private final ColorSetting Ӗ;
   private final BooleanSetting Μ;
   private final EnumSetting<Enum_1306B5> f;
   private final BooleanSetting τ;
   private final StringSetting ո;
   private static final long e = C_D10D50.a(-847192162492504042L, 1302418227897480063L, MethodHandles.lookup().lookupClass()).a(189854778559705L);
   private static final String[] o;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final Object[] u = new Object[46];
   private static final String[] v = new String[46];

   @Override
   public double getScale() {
      long var1 = e ^ 37977858219178L;
      double var10000 = super.getScale();
      long var10002 = -4466362360341109608L;
      var10002 = -4464280977795997460L;
      Double var10001 = this.È.getValue();
      var10002 = -4465888606441813608L;
      return var10000 * var10001;
   }

   public C_F455D5() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_F455D5.e J
      // 003: ldc2_w 81536614701438
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4048342177625976264
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Enum_1306B5.λ ()Z
      // 011: aload 0
      // 012: dup
      // 013: dup_x1
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: sipush 23243
      // 01a: ldc2_w 4177032932293085520
      // 01d: lload 1
      // 01e: lxor
      // 01f: pop2
      // 020: pop
      // 021: ldc "Test"
      // 023: invokespecial org/rusherhack/client/api/feature/hud/TextHudElement.<init> (Ljava/lang/String;)V
      // 026: new org/rusherhack/core/setting/NumberSetting
      // 029: aload 0
      // 02a: dup_x2
      // 02b: dup
      // 02c: pop2
      // 02d: dup
      // 02e: sipush 26957
      // 031: ldc2_w 682134807497128661
      // 034: lload 1
      // 035: lxor
      // 036: pop2
      // 037: pop
      // 038: ldc "Ls~|z"
      // 03a: ldc2_w -4044734673090097098
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/String
      // 043: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 046: dconst_1
      // 047: ldc2_w -4044419260102029715
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 050: ldc2_w 0.5
      // 053: ldc2_w -4044419260102029715
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 05c: ldc2_w 2.0
      // 05f: ldc2_w -4044419260102029715
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 068: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 06b: putfield org/rusherhack/client/impl/C_F455D5.È Lorg/rusherhack/core/setting/NumberSetting;
      // 06e: new org/rusherhack/core/setting/EnumSetting
      // 071: aload 0
      // 072: dup
      // 073: pop2
      // 074: dup
      // 075: sipush 2418
      // 078: ldc2_w 4973891634978118368
      // 07b: lload 1
      // 07c: lxor
      // 07d: pop2
      // 07e: pop
      // 07f: ldc "TestEnum"
      // 081: ldc2_w -4047943057498804315
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/String
      // 08a: ldc2_w -4044587009427106252
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: getstatic org/rusherhack/client/impl/Enum_1306B5.ONE Lorg/rusherhack/client/impl/Enum_1306B5;
      // 093: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 096: putfield org/rusherhack/client/impl/C_F455D5.f Lorg/rusherhack/core/setting/EnumSetting;
      // 099: new org/rusherhack/core/setting/BooleanSetting
      // 09c: aload 0
      // 09d: dup
      // 09e: pop2
      // 09f: dup
      // 0a0: sipush 16646
      // 0a3: ldc2_w 5236522438855987862
      // 0a6: lload 1
      // 0a7: lxor
      // 0a8: pop2
      // 0a9: pop
      // 0aa: ldc "Kuld."
      // 0ac: ldc2_w -4044734673090097098
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast java/lang/String
      // 0b5: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 0b8: bipush 3
      // 0b9: bipush 5
      // 0ba: iand
      // 0bb: dup
      // 0bc: dup
      // 0bd: pop2
      // 0be: ldc2_w -4048622890152592589
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0c7: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0ca: putfield org/rusherhack/client/impl/C_F455D5.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cd: new org/rusherhack/core/setting/BooleanSetting
      // 0d0: aload 0
      // 0d1: dup
      // 0d2: pop2
      // 0d3: dup
      // 0d4: sipush 1673
      // 0d7: ldc2_w 1058572134472799514
      // 0da: lload 1
      // 0db: lxor
      // 0dc: pop2
      // 0dd: pop
      // 0de: ldc "Test2 but sub setting"
      // 0e0: ldc2_w -4047943057498804315
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/String
      // 0e9: bipush 3
      // 0ea: bipush 1
      // 0eb: ishr
      // 0ec: dup
      // 0ed: dup
      // 0ee: pop2
      // 0ef: ldc2_w -4048622890152592589
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0fb: putfield org/rusherhack/client/impl/C_F455D5.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fe: new org/rusherhack/core/setting/BooleanSetting
      // 101: aload 0
      // 102: dup
      // 103: pop2
      // 104: dup
      // 105: sipush 13711
      // 108: ldc2_w 5579728171009828379
      // 10b: lload 1
      // 10c: lxor
      // 10d: pop2
      // 10e: pop
      // 10f: ldc "^^PDWUM0P^Z0S_S"
      // 111: ldc2_w -4044734673090097098
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/String
      // 11a: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 11d: bipush 3
      // 11e: bipush 1
      // 11f: ishr
      // 120: dup
      // 121: dup
      // 122: pop2
      // 123: ldc2_w -4048622890152592589
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 12f: putfield org/rusherhack/client/impl/C_F455D5.τ Lorg/rusherhack/core/setting/BooleanSetting;
      // 132: new org/rusherhack/core/setting/BooleanSetting
      // 135: aload 0
      // 136: dup
      // 137: pop2
      // 138: dup
      // 139: sipush 3250
      // 13c: ldc2_w 5143901918447689511
      // 13f: lload 1
      // 140: lxor
      // 141: pop2
      // 142: pop
      // 143: ldc "idk anymore"
      // 145: ldc2_w -4047943057498804315
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast java/lang/String
      // 14e: bipush 3
      // 14f: bipush 5
      // 150: iand
      // 151: dup
      // 152: dup
      // 153: pop2
      // 154: ldc2_w -4048622890152592589
      // 157: lload 1
      // 158: pop2
      // 159: pop2
      // 15a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 15d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 160: putfield org/rusherhack/client/impl/C_F455D5.ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 163: new org/rusherhack/client/api/setting/ColorSetting
      // 166: aload 0
      // 167: dup
      // 168: pop2
      // 169: dup
      // 16a: sipush 26119
      // 16d: ldc2_w 8523575526644004241
      // 170: lload 1
      // 171: lxor
      // 172: pop2
      // 173: pop
      // 174: ldc "<enc:40dcd875>"
      // 176: ldc2_w -4044734673090097098
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast java/lang/String
      // 17f: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 182: ldc2_w -4044670311300707694
      // 185: lload 1
      // 186: pop2
      // 187: pop2
      // 188: getstatic java/awt/Color.CYAN Ljava/awt/Color;
      // 18b: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 18e: putfield org/rusherhack/client/impl/C_F455D5.Ӗ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 191: new org/rusherhack/core/setting/StringSetting
      // 194: aload 0
      // 195: dup
      // 196: pop2
      // 197: dup
      // 198: sipush 5409
      // 19b: ldc2_w 6702832184869340848
      // 19e: lload 1
      // 19f: lxor
      // 1a0: pop2
      // 1a1: pop
      // 1a2: ldc "f_aN2IfH{Tu"
      // 1a4: ldc2_w -4047943057498804315
      // 1a7: lload 1
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast java/lang/String
      // 1ad: sipush 31693
      // 1b0: ldc2_w 1677148687056119898
      // 1b3: lload 1
      // 1b4: lxor
      // 1b5: pop2
      // 1b6: pop
      // 1b7: ldc "dzck"
      // 1b9: ldc2_w -4044734673090097098
      // 1bc: lload 1
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/lang/String
      // 1c2: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 1c5: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1c8: putfield org/rusherhack/client/impl/C_F455D5.ո Lorg/rusherhack/core/setting/StringSetting;
      // 1cb: ldc2_w -4048541806242812138
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: getfield org/rusherhack/client/impl/C_F455D5.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d4: bipush 5
      // 1d5: bipush 2
      // 1d6: ishr
      // 1d7: dup
      // 1d8: dup
      // 1d9: pop2
      // 1da: anewarray 48
      // 1dd: bipush 1
      // 1de: dup
      // 1df: pop2
      // 1e0: dup
      // 1e1: bipush 3
      // 1e2: bipush 2
      // 1e3: ishr
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: pop2
      // 1e7: aload 0
      // 1e8: ldc2_w -4044487482002395817
      // 1eb: lload 1
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: getfield org/rusherhack/client/impl/C_F455D5.τ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f1: aastore
      // 1f2: ldc2_w -4044578303408974606
      // 1f5: lload 1
      // 1f6: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_F455D5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: istore 3
      // 1fc: aload 0
      // 1fd: ldc2_w -4048008537450740742
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: getfield org/rusherhack/client/impl/C_F455D5.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 206: bipush 2
      // 207: bipush 1
      // 208: dup
      // 209: pop2
      // 20a: anewarray 48
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: dup
      // 211: bipush 2
      // 212: bipush 5
      // 213: iand
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: aload 0
      // 218: ldc2_w -4048541806242812138
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: getfield org/rusherhack/client/impl/C_F455D5.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 221: aastore
      // 222: dup
      // 223: bipush 3
      // 224: bipush 5
      // 225: iand
      // 226: dup
      // 227: dup
      // 228: pop2
      // 229: aload 0
      // 22a: ldc2_w -4048425083987304339
      // 22d: lload 1
      // 22e: pop2
      // 22f: pop2
      // 230: getfield org/rusherhack/client/impl/C_F455D5.ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 233: aastore
      // 234: ldc2_w -4044578303408974606
      // 237: lload 1
      // 238: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_F455D5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: aload 0
      // 23e: bipush 5
      // 23f: bipush 1
      // 240: dup
      // 241: pop2
      // 242: anewarray 48
      // 245: bipush 1
      // 246: dup
      // 247: pop2
      // 248: dup
      // 249: bipush 5
      // 24a: bipush 3
      // 24b: ishr
      // 24c: bipush 1
      // 24d: dup
      // 24e: pop2
      // 24f: aload 0
      // 250: ldc2_w -4048696780920299188
      // 253: lload 1
      // 254: pop2
      // 255: pop2
      // 256: getfield org/rusherhack/client/impl/C_F455D5.È Lorg/rusherhack/core/setting/NumberSetting;
      // 259: aastore
      // 25a: dup
      // 25b: bipush 5
      // 25c: bipush 2
      // 25d: ishr
      // 25e: dup
      // 25f: dup
      // 260: pop2
      // 261: aload 0
      // 262: ldc2_w -4047759123930707392
      // 265: lload 1
      // 266: pop2
      // 267: pop2
      // 268: getfield org/rusherhack/client/impl/C_F455D5.f Lorg/rusherhack/core/setting/EnumSetting;
      // 26b: aastore
      // 26c: dup
      // 26d: bipush 2
      // 26e: bipush 1
      // 26f: dup
      // 270: pop2
      // 271: aload 0
      // 272: ldc2_w -4048008537450740742
      // 275: lload 1
      // 276: pop2
      // 277: pop2
      // 278: getfield org/rusherhack/client/impl/C_F455D5.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 27b: aastore
      // 27c: dup
      // 27d: bipush 3
      // 27e: bipush 1
      // 27f: dup
      // 280: pop2
      // 281: aload 0
      // 282: ldc2_w -4048512338425804109
      // 285: lload 1
      // 286: pop2
      // 287: pop2
      // 288: getfield org/rusherhack/client/impl/C_F455D5.Ӗ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 28b: aastore
      // 28c: dup
      // 28d: bipush 4
      // 28e: bipush 1
      // 28f: dup
      // 290: pop2
      // 291: aload 0
      // 292: ldc2_w -4047885288240154419
      // 295: lload 1
      // 296: pop2
      // 297: pop2
      // 298: getfield org/rusherhack/client/impl/C_F455D5.ո Lorg/rusherhack/core/setting/StringSetting;
      // 29b: aastore
      // 29c: ldc2_w -4048160468830881329
      // 29f: lload 1
      // 2a0: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_F455D5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: aload 0
      // 2a6: bipush 2
      // 2a7: bipush 3
      // 2a8: ixor
      // 2a9: dup
      // 2aa: dup
      // 2ab: pop2
      // 2ac: ldc2_w -4044350781193344826
      // 2af: lload 1
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setToggled (Z)V
      // 2b5: iload 3
      // 2b6: ifne 2f0
      // 2b9: ldc2_w -4044896975875775045
      // 2bc: lload 1
      // 2bd: pop2
      // 2be: pop2
      // 2bf: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 2c2: ifeq 2e6
      // 2c5: goto 2d5
      // 2c8: ldc2_w -4048204099479871397
      // 2cb: lload 1
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: checkcast net/minecraft/class_151
      // 2d1: invokestatic org/rusherhack/client/impl/C_F455D5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d4: athrow
      // 2d5: bipush 0
      // 2d6: goto 2e7
      // 2d9: ldc2_w -4048204099479871397
      // 2dc: lload 1
      // 2dd: pop2
      // 2de: pop2
      // 2df: checkcast net/minecraft/class_151
      // 2e2: invokestatic org/rusherhack/client/impl/C_F455D5.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e5: athrow
      // 2e6: bipush 1
      // 2e7: ldc2_w -4048064763436642024
      // 2ea: lload 1
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 2f0: return
   }

   @Override
   public String getText() {
      long var1 = e ^ 23410354874576L;
      short var10000 = 7212;
      long var10001 = 6432454522341211672L ^ var1;
      var10001 = -5297202523293082101L;
      return "this is an epic test";
   }

   static {
      l();
      long var0 = e ^ 116086368630544L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "7Ú\b÷[\tªÖÇ\u007f\u009aó\u0081]}\u0013\u0018ði«T\f6ë0o¬ Ó\u001a\b\u0092º|ZMS\u009e*]i¥;a¦¡÷ø¨1\u0018©Ì¨ú\u0098Üæþ³FÂ\u00ad£\u0005Ãhº\u0002©¦!\u0093\u0010ÔWìÛ`L]\u0006c>ðzW¸T:\u0018ÓÎM2\u009eÆ~*&nl\u0000\b<\u001a\u0096ËÐG\u00001\u0088 ¨ ã;¼Ày^íØf×A#±uþ\u0006¦P,:59ù\u0091\u0019>\u008b½6Gí\u0089\u0010Ù&\u0019\u00040¯4¬¡Êy\u000bãø'  \u001b¨c¹~\"ôw\u007fè\u0095N\u008c\u000f,\u001c±x\u0093¿n\u000e:1å¡_\u001dáÖ\u000e=\u0018\u0091\u0094\u0019_C\u0003\u001cIÕÂ$&àµC\u0085\u0093\u001f4Ä»F\u0007õ(ß\u001a\u0099N\u0093ß()P\n*\n\u0013\u001f\u0012\u0012uë%%Þ\u0082úÃ\u0001XqLá-çÍ©}ß\u0011í×QÃ";
      int var8 = "7Ú\b÷[\tªÖÇ\u007f\u009aó\u0081]}\u0013\u0018ði«T\f6ë0o¬ Ó\u001a\b\u0092º|ZMS\u009e*]i¥;a¦¡÷ø¨1\u0018©Ì¨ú\u0098Üæþ³FÂ\u00ad£\u0005Ãhº\u0002©¦!\u0093\u0010ÔWìÛ`L]\u0006c>ðzW¸T:\u0018ÓÎM2\u009eÆ~*&nl\u0000\b<\u001a\u0096ËÐG\u00001\u0088 ¨ ã;¼Ày^íØf×A#±uþ\u0006¦P,:59ù\u0091\u0019>\u008b½6Gí\u0089\u0010Ù&\u0019\u00040¯4¬¡Êy\u000bãø'  \u001b¨c¹~\"ôw\u007fè\u0095N\u008c\u000f,\u001c±x\u0093¿n\u000e:1å¡_\u001dáÖ\u000e=\u0018\u0091\u0094\u0019_C\u0003\u001cIÕÂ$&àµC\u0085\u0093\u001f4Ä»F\u0007õ(ß\u001a\u0099N\u0093ß()P\n*\n\u0013\u001f\u0012\u0012uë%%Þ\u0082úÃ\u0001XqLá-çÍ©}ß\u0011í×QÃ"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     o = var9;
                     p = new String[11];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "!\u009cZÇ\u001c\u0018k\u0087Ø{=\u0017\u0019-Êñ\u0010x1í\u0086jg11>E½ÈÑëæ1";
                  var8 = "!\u009cZÇ\u001c\u0018k\u0087Ø{=\u0017\u0019-Êñ\u0010x1í\u0086jg11>E½ÈÑëæ1".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5194;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_F455D5", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = o[var5].getBytes("ISO-8859-1");
         p[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F455D5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 40;
               case 2 -> 19;
               case 3 -> 25;
               case 4 -> 57;
               case 5 -> 5;
               case 6 -> 7;
               case 7 -> 0;
               case 8 -> 6;
               case 9 -> 13;
               case 10 -> 9;
               case 11 -> 54;
               case 12 -> 14;
               case 13 -> 46;
               case 14 -> 36;
               case 15 -> 17;
               case 16 -> 44;
               case 17 -> 11;
               case 18 -> 10;
               case 19 -> 12;
               case 20 -> 62;
               case 21 -> 1;
               case 22 -> 41;
               case 23 -> 24;
               case 24 -> 28;
               case 25 -> 49;
               case 26 -> 20;
               case 27 -> 23;
               case 28 -> 30;
               case 29 -> 55;
               case 30 -> 8;
               case 31 -> 21;
               case 32 -> 56;
               case 33 -> 39;
               case 34 -> 16;
               case 35 -> 58;
               case 36 -> 22;
               case 37 -> 53;
               case 38 -> 42;
               case 39 -> 3;
               case 40 -> 33;
               case 41 -> 50;
               case 42 -> 27;
               case 43 -> 37;
               case 44 -> 60;
               case 45 -> 4;
               case 46 -> 29;
               case 47 -> 26;
               case 48 -> 61;
               case 49 -> 35;
               case 50 -> 38;
               case 51 -> 15;
               case 52 -> 59;
               case 53 -> 52;
               case 54 -> 63;
               case 55 -> 45;
               case 56 -> 31;
               case 57 -> 51;
               case 58 -> 2;
               case 59 -> 48;
               case 60 -> 47;
               case 61 -> 18;
               case 62 -> 43;
               default -> 32;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      u[0] = "\u00059?~yT\u0019#=\"c@\t v3dS\u000fe+5\u007fU\u0003%?~XD\u001e?1>l";
      u[1] = "&%G5\u007fk-*Vz\u001ee&!R ";
      u[2] = "}\tYdk\u0005a\u0013[8q\u0011q\u0010\u0010)u\u0019w\u0015Jdp\u001db\u0017\u0010ԣ";
      u[3] = "\nw<1\u00106\u0016m>m\n\"\u0006nu|\r1\u0000+(z\u00167\fk<1,6\bg>m1&\u0011q2q\u0005";
      u[4] = "\b8PjTM\u00037A%>N\u0017;Jn";
      u[5] = double.class;
      v[5] = "java/lang/Double";
      u[6] = "#/LH\u000e\u001c?5N\u0014\u0014\b/6\u0005\u0005\u0013\u001b)sH\t\u0011\u0004-3OH\u0019\u0011/8[\u0012\u0015\u0006\".\u0005%\u0013\u0004!<E\u00029\u0011/8[\u0012\u0015\u0006\"";
      u[7] = ">\u0016\u0013\u0019\u0003\u00065\u0019\u0002V~\u001e&\u001e\u000b\u001f";
      u[8] = boolean.class;
      v[8] = "java/lang/Boolean";
      u[9] = "g\u0016\"\rNpz\u0003z/\u000f}b\u0005";
      u[10] = "}3`\u000f\u0007qa)bS\u001deq*)B\u0019mw/s\u000f\u001cib-)S\u0010jv$u\u000fȘ";
      u[11] = "0e;\u001e\u001aM\u0019\\'\u0004\u0018\u0011\u0003H7\u0007S\u0000\u0004[1B\u000e\u0006\u001f]=\u0002\u001aM8L \u0018\u0014\r\f\u0012";
      u[12] = void.class;
      v[12] = "java/lang/Void";
      u[13] = "\u0018tET#\u0010\u0004nG\b9\u0004\u0014m\f\u0019=\f\u0012hVT8\b\u0007j\fԽ";
      u[14] = "kA\u000fkKUw[\r7QAgXF&VRa\u001d\u001b MTm]\u000fk{Ok_\r$WsaG\u001c,WG";
      u[15] = "\u007fI\"o\u0011tcS 3\u000b`sPk\"\u000fhuU1o\u0002qy\u0015#$\u0002ueI o\u000btt\u0015\r4\u0007D|^($\ru";
      u[16] = "?i\u000f\u001f#q4f\u001ePOr:d\u001c\u001fc";
      u[17] = ">HF\u0011/W\"RDM5C2Q\u000f\\1K4TU\u0011<R8\u0014RZ)V8TF\u0011\u001eM=USl8V%SOX";
      u[18] = "t)gH\u0019\u0016t)p\u0014\u0015\u0019nbp\n\u0015\fi\u0013\"SE";
      u[19] = "\"L-9W\t>V/eM\u001d.UdtJ\u000e(\u0010,rD\b8L/9l:(_>bW\u0019\u000eQ$qL\u001b8L+uI\u0019";
      u[20] = "Y\u0016++khp/71i4j;'2\"%m(!w\u007f#v.-7khQ?0-e(ea";
      u[21] = "Q2*?k\u0014M((cq\u0000]+crv\u0013[n>tm\u0015W.*?\\\u000fK-\u001etm\u0015W.*";
      u[22] = "Z\u0012iwLMF\bk+VYV\u000b :QJPN}<JL\\\u000eiwmLG\t`>m]A\u0014g7Y";
      u[23] = "^\u000e\u001f\u0001wY\u0004U\u0012\u007fԐ0\u0006I\u0010\u000ft@\u0004W]\u001d\u0011";
      u[24] = "<\u0015\f\u0018)8=\n\u0018C\u0019\u0002S&3%'3{RET&,o\t";
      u[25] = "\u00013A\n+\"\u0007y\u0003\u000b\u0010ɺ>6\u0003Wyc\u0007j\u000bH!_\u0003;S^,f_3L\u0006\u0010";
      u[26] = "l!)\u0015MF6z$kBCeBd\u0001pBuex\rDT\tuf\u001bZR5!r\u0001Z/9ciVS@o~}\u001b+";
      u[27] = "Qp\u0010\u0006\nN\u001bv\u0017\u0005xv&T(U\u0011\t\u0002kW\u001f\u0017\u000e\u0001";
      u[28] = "c)w;\u001dxht7rrj1r4n5zX*u=\u0017icj$b\u001f\u0014c)w;\u001dxht7rr";
      u[29] = "M:O5\\PO~Kh!ΧtpNn\\\u0001OzPuJ";
      u[30] = "h\niccI2Qd\u001djMql0yxM\r\u000bdeaBjV=\"k ";
      u[31] = "v\\\u001dM+{\"O\\@G|r\\0U(h{M\u00002zx P\tBxfmBl\u0002=w\"X\u0003T co ";
      u[32] = "\u0004l\u0001c\u0010l\u001ee\u0002z`,\u0007d\u001fh'<n=\u001d:\u00107\u001e?\u0003w\u0002R\u0004l\u0001c\u0010l\u001ee\u0002z`";
      u[33] = "d#i\u001e0?fgmCMÄ]b#Vr~b*w\u001b ";
      u[34] = "\u001e32\u0019qf\u001cw6D\f҃'#r^6 G,qL7";
      u[35] = "\fW4=:\u007f\u000e\u00130`Gϐ5\u001d5f:.\u000e\u0017+},";
      u[36] = "enE{`8/hBx\u0012ϴT:\u0002&b\"$8\u001ckpG";
      u[37] = "uq\u000b$V:w5\u000fy+ŞL;\n\u007fVkw1\u0014d@";
      u[38] = "\u0002\"\"/GU\u0000f&r:\u0004;2%)B\u0001\u0005>&|\u0002nP$foUP\\'3/:";
      u[39] = "h,\u0002$\u0016\ncqBmy\n4nVx\u00148:wAqyZo-YaB\u001a>rQ\u001c";
      u[40] = ":\u0015t\u0010g}`Nynǥ\u0014bR{\u001edd`L6\f\u0001$%]y\u0016nr8I4n";
      u[41] = "xQ!\u001e\t )QwD6+y_+[J<nk'\\J0r_1 Z.dA7\u001c\u000e:~AJ\u0010L!)H%FQ5d0";
      u[42] = "IH\\G(\u0014\u0012@\u001aWHIu\u0012R^!YLNZAyeH\u001f\u0002Wt\\\u0014\u0017\u001d\u000fH";
      u[43] = "!\u007fC`\f #;G=qɂ\u00185B;\fq#?\\ \u001a";
      u[44] = "\u0005T.{`!\u0007\u0010*&\u001dt<B//`cL\u0016:-x";
      u[45] = "Ku1n\u0013NI153nԅr`3=U\u001f\u0003t+nU";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = T(117671512912539L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(117671512912539L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = T(117671512912539L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 'o' && var8 != 'Z' && var8 != 202) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F455D5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
