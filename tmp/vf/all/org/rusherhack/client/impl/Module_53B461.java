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
import net.minecraft.class_1799;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_53B461 extends ToggleableModule {
   private final Timer ԝ;
   private final BooleanSetting ſ;
   private final Setting_68FECE Ľ;
   private final NumberSetting<Float> Ȍ;
   private static final long a = C_D10D50.a(-6830269547283704103L, 3330739393077779967L, MethodHandles.lookup().lookupClass()).a(11440248825602L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[72];
   private static final String[] g = new String[72];

   public Module_53B461() {
      long var1 = a ^ 83890640499157L;
      short var10006 = 6228;
      long var10007 = 2406941143966099071L ^ var1;
      short var15 = 9893;
      long var10008 = 8934368482068895884L ^ var1;
      var10008 = -5469920214035934143L;
      super("TriggerBot", "Automatically attack entities that are on your crosshair", ModuleCategory.COMBAT);
      short var21 = 21063;
      long var10009 = 6484895861252549743L ^ var1;
      var10009 = -5471829780485997314L;
      int var26 = 2 & 5;
      boolean var10011 = true;
      long var10010 = -5471441985209309824L;
      this.ſ = new BooleanSetting("WeaponCheck", Boolean.valueOf((boolean)var26));
      short var16 = 11167;
      var10008 = 2948234320914617781L ^ var1;
      var10008 = -5472254482160108477L;
      String var17 = "FpsedoTtbac";
      var10009 = -5471154911731320673L;
      Float var24 = 5.0F;
      var10010 = -5471154911731320673L;
      Float var28 = 1.0F;
      long var30 = -5471154911731320673L;
      this.Ȍ = new NumberSetting<>(var17, var24, var28, 20.0F);
      Setting_68FECE var10004 = new Setting_68FECE();
      boolean var13 = true;
      int var10005 = 2 & 5;
      int var18 = 4 ^ 5;
      var10007 = -5471468464792311401L;
      this.Ľ = var10004.Є((boolean)var18, (boolean)var10005);
      this.ԝ = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var7 = 1;
      long var8 = -5471917594610439377L;
      var10001[var10003] = this.ſ;
      var10003 = 3 & 5;
      var7 = 3 & 5;
      long var10 = -5471761244722377950L;
      var10001[var10003] = this.Ȍ;
      boolean var11 = true;
      long var12 = -5471351542636410871L;
      var10001[2] = this.Ľ;
      d<"Ö">(this, var10001, -5470953530627428279L, var1);
   }

   @Subscribe
   public void ի(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_53B461.a J
      // 003: ldc2_w 6352899003378
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3011697395909186897
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -3014807965414699037
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnonnull 063
      // 025: ldc2_w -3012350631510955227
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02e: ldc2_w -3012272134368840505
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual net/minecraft/class_1657.method_7325 ()Z
      // 037: ifne 096
      // 03a: goto 04a
      // 03d: ldc2_w -3014940309752476456
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: ldc2_w -3014807965414699037
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 053: goto 063
      // 056: ldc2_w -3014940309752476456
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: aload 4
      // 065: ifnonnull 0ad
      // 068: ldc2_w -3012023997248555461
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 071: ldc2_w -3015065707715039398
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 07a: ldc2_w -3011935704217324831
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: getstatic net/minecraft/class_1934.field_9219 Lnet/minecraft/class_1934;
      // 083: if_acmpne 0a4
      // 086: goto 096
      // 089: ldc2_w -3014940309752476456
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: return
      // 097: ldc2_w -3014940309752476456
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: ldc2_w -3014807965414699037
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ad: ldc2_w -3011591992020585019
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0b6: ifnonnull 0f4
      // 0b9: aload 1
      // 0ba: ldc2_w -3014807965414699037
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c3: ldc2_w -3012350631510955227
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0cc: ldc2_w -3010713421867374076
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 0d5: ldc2_w -3011455248542346120
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_1799
      // 0de: invokevirtual org/rusherhack/client/impl/Module_53B461.ȩ (Lnet/minecraft/class_1799;)Z
      // 0e1: ifne 102
      // 0e4: goto 0f4
      // 0e7: ldc2_w -3014940309752476456
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: return
      // 0f5: ldc2_w -3014940309752476456
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: ldc2_w -3014807965414699037
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10b: ldc2_w -3011381126639099876
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 114: dup
      // 115: astore 5
      // 117: aload 4
      // 119: ifnonnull 144
      // 11c: instanceof net/minecraft/class_3966
      // 11f: ifeq 27d
      // 122: goto 132
      // 125: ldc2_w -3014940309752476456
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: aload 5
      // 134: goto 144
      // 137: ldc2_w -3014940309752476456
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: checkcast net/minecraft/class_3966
      // 147: dup
      // 148: astore 0
      // 149: ldc2_w -3015133181043635870
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual net/minecraft/class_3966.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 152: ldc2_w -3011081002792055062
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: getstatic net/minecraft/class_239$class_240.field_1331 Lnet/minecraft/class_239$class_240;
      // 15b: if_acmpne 27d
      // 15e: aload 1
      // 15f: ldc2_w -3011057355849373138
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: getfield org/rusherhack/client/impl/Module_53B461.Ľ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 168: aload 0
      // 169: ldc2_w -3012494764850837183
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: invokevirtual net/minecraft/class_3966.method_17782 ()Lnet/minecraft/class_1297;
      // 172: ldc2_w -3012066936479535049
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_1297
      // 17b: invokevirtual org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 17e: aload 4
      // 180: ifnonnull 202
      // 183: goto 193
      // 186: ldc2_w -3014940309752476456
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: ifeq 27d
      // 196: goto 1a6
      // 199: ldc2_w -3014940309752476456
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast net/minecraft/class_151
      // 1a2: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a5: athrow
      // 1a6: aload 1
      // 1a7: ldc2_w -3012572739783460777
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: getfield org/rusherhack/client/impl/Module_53B461.ԝ Lorg/rusherhack/core/utils/Timer;
      // 1b0: aload 4
      // 1b2: ifnonnull 274
      // 1b5: goto 1c5
      // 1b8: ldc2_w -3014940309752476456
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: ldc_w 1000.0
      // 1c8: aload 1
      // 1c9: ldc2_w -3010885426987095803
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getfield org/rusherhack/client/impl/Module_53B461.Ȍ Lorg/rusherhack/core/setting/NumberSetting;
      // 1d2: ldc2_w -3012328657323149531
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1db: checkcast java/lang/Float
      // 1de: ldc2_w -3014809656623366602
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: invokevirtual java/lang/Float.floatValue ()F
      // 1e7: fdiv
      // 1e8: f2d
      // 1e9: ldc2_w -3012151677254707642
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 1f2: goto 202
      // 1f5: ldc2_w -3014940309752476456
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: checkcast net/minecraft/class_151
      // 1fe: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 201: athrow
      // 202: ifne 206
      // 205: return
      // 206: ldc2_w -3014807965414699037
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20f: ldc2_w -3012023997248555461
      // 212: lload 2
      // 213: pop2
      // 214: pop2
      // 215: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 218: ldc2_w -3014807965414699037
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 221: ldc2_w -3012350631510955227
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 22a: aload 0
      // 22b: ldc2_w -3012494764850837183
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokevirtual net/minecraft/class_3966.method_17782 ()Lnet/minecraft/class_1297;
      // 234: ldc2_w -3014682418458216407
      // 237: lload 2
      // 238: pop2
      // 239: pop2
      // 23a: checkcast net/minecraft/class_1297
      // 23d: checkcast net/minecraft/class_1657
      // 240: invokevirtual net/minecraft/class_636.method_2918 (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
      // 243: ldc2_w -3014807965414699037
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24c: ldc2_w -3012350631510955227
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 255: ldc2_w -3010788662572549016
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 25e: ldc2_w -3011542182728587370
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast net/minecraft/class_1268
      // 267: invokevirtual net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 26a: aload 1
      // 26b: ldc2_w -3012572739783460777
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: getfield org/rusherhack/client/impl/Module_53B461.ԝ Lorg/rusherhack/core/utils/Timer;
      // 274: ldc2_w -3011318956059968944
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 27d: return
   }

   private boolean ȩ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_53B461.a J
      // 03: ldc2_w 3369516409317
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2604008552859228344
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 2611974176152451871
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_53B461.ſ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 2604498801898800434
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 2604434396380201642
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnonnull 6f
      // 3b: ifne 62
      // 3e: goto 4e
      // 41: ldc2_w 2612018603673747151
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: bipush 4
      // 4f: bipush 5
      // 50: ixor
      // 51: dup
      // 52: dup
      // 53: pop2
      // 54: ireturn
      // 55: ldc2_w 2612018603673747151
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/impl/Module_53B461.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: aload 0
      // 63: ldc2_w 2604356131234970463
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_1799
      // 6c: invokestatic org/rusherhack/client/api/utils/ItemUtils.isMeleeWeapon (Lnet/minecraft/class_1799;)Z
      // 6f: ireturn
   }

   static {
      b();
      long var0 = a ^ 11645801968579L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "ô\u0010Æ=\u0003ü)\u0095\u0089/W\b6äB\u0082\u008cC\u00ad^(\u0086¾hÆAA\u0007\u001c´\u0083Ñ¯ÖC\"Eã\u0015Ô´Y\u0019¿\u0017p@ W!\u008a\u009f\u0012\u008d½Á;Ò\u0019ø\u007fD@WãS\u0093\u0005l\u0014\u0015\u0019à\u001bõ\u00adhÌ~\u008a¸¥ºîX9Nð\u007fp\u0099Æ(ÄL\n\u0018ÕË¡Ú}\u0096+e¿\u001fõ\u009dMKM¶Uw7q\u0098ä<¦";
      int var8 = "ô\u0010Æ=\u0003ü)\u0095\u0089/W\b6äB\u0082\u008cC\u00ad^(\u0086¾hÆAA\u0007\u001c´\u0083Ñ¯ÖC\"Eã\u0015Ô´Y\u0019¿\u0017p@ W!\u008a\u009f\u0012\u008d½Á;Ò\u0019ø\u007fD@WãS\u0093\u0005l\u0014\u0015\u0019à\u001bõ\u00adhÌ~\u008a¸¥ºîX9Nð\u007fp\u0099Æ(ÄL\n\u0018ÕË¡Ú}\u0096+e¿\u001fõ\u009dMKM¶Uw7q\u0098ä<¦"
         .length();
      char var5 = '`';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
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

                  var6 = " ®u.Ë×ö¦¹\u0081\u001bñäk\u009dtAlãÜã\u0096´Ö\u009f8¦\u0002§Ì¿ÿ\u0018í\u009c\u0088(\u0088»Íoø,ó\"zFò×.\u001aXU1\u000bØJ";
                  var8 = " ®u.Ë×ö¦¹\u0081\u001bñäk\u009dtAlãÜã\u0096´Ö\u009f8¦\u0002§Ì¿ÿ\u0018í\u009c\u0088(\u0088»Íoø,ó\"zFò×.\u001aXU1\u000bØJ".length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2614;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_53B461", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_53B461" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 38;
               case 2 -> 9;
               case 3 -> 36;
               case 4 -> 32;
               case 5 -> 31;
               case 6 -> 47;
               case 7 -> 12;
               case 8 -> 28;
               case 9 -> 6;
               case 10 -> 25;
               case 11 -> 18;
               case 12 -> 44;
               case 13 -> 63;
               case 14 -> 55;
               case 15 -> 51;
               case 16 -> 60;
               case 17 -> 22;
               case 18 -> 4;
               case 19 -> 48;
               case 20 -> 27;
               case 21 -> 62;
               case 22 -> 37;
               case 23 -> 0;
               case 24 -> 54;
               case 25 -> 2;
               case 26 -> 13;
               case 27 -> 39;
               case 28 -> 16;
               case 29 -> 49;
               case 30 -> 17;
               case 31 -> 42;
               case 32 -> 46;
               case 33 -> 8;
               case 34 -> 7;
               case 35 -> 30;
               case 36 -> 11;
               case 37 -> 35;
               case 38 -> 45;
               case 39 -> 53;
               case 40 -> 43;
               case 41 -> 59;
               case 42 -> 19;
               case 43 -> 10;
               case 44 -> 34;
               case 45 -> 21;
               case 46 -> 3;
               case 47 -> 52;
               case 48 -> 57;
               case 49 -> 5;
               case 50 -> 26;
               case 51 -> 20;
               case 52 -> 14;
               case 53 -> 33;
               case 54 -> 24;
               case 55 -> 41;
               case 56 -> 15;
               case 57 -> 23;
               case 58 -> 29;
               case 59 -> 61;
               case 60 -> 56;
               case 61 -> 58;
               case 62 -> 50;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "^e7N<IB\u007f5\u0012&]R|~\u0003\"UTy$N'QA{~ӿ";
      f[1] = "\u0001N.Np=\u001dT,\u0012j)\rWg\u0003m:\u000b\u0012<\u0014k$\u001d\u0012\u001d\to-\u001c";
      f[2] = "@}8GPx@}/\u001b\\wZ6/\u0005\\b]G\u007fP\u000b'";
      f[3] = "k(\u0012U*Ik(\u0005\t&Fqc\u0005\u0017&Sv\u0012WI~\u0017";
      f[4] = "?k>\\\u0015Z?k)\u0000\u0019U% )\u001e\u0019@\"QyCH";
      f[5] = "\u0004W\n{?Z\u0004W\u001d'3U\u001e\u001c\u001d93@\u0019mIad";
      f[6] = "\u0006a187Q\u001a{3d-E\nxxu*V\f=%s1P\u0000}18\u0016A\u001dg?x\"";
      f[7] = "i\f[>h\u0004b\u0003Jq\t\ni\bN+";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = double.class;
      g[9] = "java/lang/Double";
      f[10] = "nakpS%r{i,I1bx\"=M9d}xpH=q\u007f\"ə";
      f[11] = "PNms|\tPNz/p\u0006J\u0005z1p\u0013Mt/n'";
      f[12] = "4`x7'o4`ok+`.+ou+u)Z= y2";
      f[13] = "\u0017!a<lJ\u000b;c`v^\u001b8(qrV\u001d=r<wR\b?(ƿ";
      f[14] = " 1";
      f[15] = "Fq.b\u0005yFq9>\tv\\:9 \tc[Kn\u007f_";
      f[16] = "Xg2C[\u007fXg%\u001fWpB,%\u0001WeE]w_\u0000.";
      f[17] = void.class;
      g[17] = "java/lang/Void";
      f[18] = "^\u0000\u0004}M\u000e^\u0000\u0013!A\u0001DK\u0013?A\u0014C:Ad\u0019^";
      f[19] = "\ttRVz[\ttE\nvT\u0013?E\u0014vA\u0014N\u0014K.";
      f[20] = "\u007fI\rS\u001bo\u007fI\u001a\u000f\u0017`e\u0002\u001a\u0011\u0017ubsKNO\"r@\u0018\u000e\u0005Y#\u0018I";
      f[21] = "\u0012U4e,\u0001\u000eO696\u0015\u001eL}(1\u0006\u0018\t .*\u0000\u0014I4e\u0010\u0001\u0010E69\r\u0011\tS:%9";
      f[22] = "\u0013uV*9I\u0013uAv5F\t>Ah5S\u000eO\u00131e";
      f[23] = "\u0014g]x\u0000f\u001fhL7hf\u0011g_";
      f[24] = float.class;
      g[24] = "java/lang/Float";
      f[25] = "\u0001\u001fl\u001b\u0007v\u001d\u0005nG\u001db\r\u0006%V\u0019j\u000b\u0003\u007f\u001b\u0014s\u0007CLY\u001aa\u000f\u0001x";
      f[26] = "\u007fF\u0017\u001crZ\u007fF\u0000@~Ue\r\u0000^~@b|R\u0004*\u0004";
      f[27] = "&\u0014C|M :\u000eA W4*\r\n1S<,\bP|^% HB7^!<\u0014A|R:-\u0013H7\u0011\u0018&\u0002Q>Z\u0016(\u0012A5P'0";
      f[28] = "y=&F\u0019%r27\tu&|05FY";
      f[29] = ":\u0003'(vm&\u0019%tly6\u001anekj0_5rmt&_\rgpp\u0000\u0005)jw";
      f[30] = "5\u007f8 \u000fo>p)orw-w &";
      f[31] = "\u0007+\\V)N\u001b1^\n3Z\u000b2\u0015\u001b7R\r7OV:K\u0001w]\u001d:O\u001d+^V6T\f,W\u001duv\u0007=N\u0014>";
      f[32] = "\u0003RaKmY*k}Qo\u00050\u007fmR$\u00147lk\u0017y\u0012,jgWmY\u000b{zMc\u0019?%";
      f[33] = "LO\u001e7T\u001cPU\u001ckN\b@VWzI\u001bF\u0013\n|R\u001dJS\u001e7d\u0006LQ\u001cxH:FI\rpH\u000e";
      f[34] = "T*M`\u001a\u0007H0O<\u0000\u0013X3\u0004-\u0004\u001b^6^`\t\u0002RvX+\u0006\u0016^*\u0004\n\u001a\u0013L\u0015E*\r";
      f[35] = " \u0006||\u0013g<\u001c~ \ts,\u001f51\r{*\u001ao|\u0000b&Zn&\b~<ZR&\u0004\u007f\u001a\u0000r>\u0012";
      f[36] = "&yl\u0018\u000fd}aesԠX`nrCXgd,<";
      f[37] = "c3R\u0006Dg?rV\u0005+373\r\rG\u0001cpRZ\u0011V`\"\u0007\u0001H;$v\n\u0012+";
      f[38] = "\u0017\u0002>L8L\n\u0007:P\u0003j2\u007fLu_!\u0017\u0002>L8L\n\u0007:P";
      f[39] = "y\b#^;E(Y+EY\u0012#\u000ewH\u000eE}Y/$b\u0005s\flT%\u0000 \u0018";
      f[40] = "nJjVH0bH9R!c?L[CEq?08ACg#HnL\u0011hR";
      f[41] = "iZPJ4\u0005._\u0003^K\u0010?_\u0001B'\"m\u0018[\u0018KH4\u0018\u001c@$\fj\u001b\u0004%";
      f[42] = "\u001bVb=8l\u001f\u0014,\r-:\u001c_qaUm\f\u001c!rd2]@b\rh5\\Yyb,k_A\u001c";
      f[43] = "/p..\fB+x.-<\u0011\u0010!|)W\u001c}e($D\u007f-}*>Y\u0010i#)&<";
      f[44] = "]Gb\u0019rj\f\u0016j\u0002\u0010=\u0007A6\u000fGjY\u0012kc h]\u0016l\u0006to\u000b\u0011";
      f[45] = "<\u000eAkCOn\u0012Ij&Xm\u001b\u0015gq\u00076O@\u000b\u0016N<\u0016\u0014rDR4\u0017";
      f[46] = "WT`s]+\bZg{#4Km`pN8oEdlD30Cr~FlS\u0010bkRU\rN6iF:I\u00105q#";
      f[47] = "\u000e)8\u0016'/\u00176xY\u0018*\u000b1eFq&2?eVu@Q0:V}/\u0015n9N\u0018";
      f[48] = "N3&jXGA{,agOG%\"!\u001bXP\u0011.&\u001bTL%8Z\u0002\u000b\u0015 s>]\nV0C0\u0016UHr\u007f1\u000e[FJ";
      f[49] = "\u0013rd#\u0006b\u0012~ &dƘ\"ut!\u0016fArr,X\u0002";
      f[50] = "\u001f%\u0014\u0014*GNt\u001c\u000fH\u0010E#@\u0002\u001fG\u001bs\u0019n!\u0010O%UT*F\u001c\u007f";
      f[51] = "do>+\u0015U#jm?j@2jo#\u0006ra/7xjO9.2zWO1nbD\u0000T?t7x\u0001L1z\u000f";
      f[52] = ")'\u000bsR(r?\u0002\u0018ɉ\u0014x=\u0001}Qw+-\u0014ih)uy\u0016}\u0007m+z\u000e\u0018";
      f[53] = "7\ft<\u0002\u0011f]|'`Fm\n *7\u00113YyF\fDh\f'\u007fZZw\u0018";
      f[54] = "\u007fk\u00071O\r{)I\u0001X_xt\u0005\u0001HCc{A=I[muy";
      f[55] = "f9aR`\u0019uf\u007fU\u0002\u0007`<zGE\u0017\t7xD2Gi!{Nsyf9aR`\u0019uf\u007fU\u0002";
      f[56] = "\u00154O\u0016\u0017I\u0011<O\u0015'Ѹ*b\u0016@Z\u0011E&HCBt\u00179K\u0006B\u001bSgH\u001e'KA`\u001dK\u001aOI`\u001e{";
      f[57] = "cp\r~\u007f\u00187>\u0019s\u0004Ko\"\u0016~S\u001c5tK\u0012i\u001aq#\t/=Te.";
      f[58] = "T6KBQ5\u000f.B)Ş\tQ8\u0014D[4U0\u0014G";
      f[59] = "v7OG;oo(\u000f\b\u0004~},\u000b\u0017Cn\u0014u\u0010Aye{1NBa\u0000v7OG;oo(\u000f\b\u0004";
      f[60] = "l\tq\u001bG\u00007\u0011xpɹ<;\u001esN\u0004N6\u0002l\b";
      f[61] = "=P8xxl:Pmw\u0005y^Yke\u007f-c[x-jU:Qum}h8B=x\u0005";
      f[62] = "^+\u000bx\u001f\u0010^#K(!CU W)v\u0010\u0004u\u0003EKK\fp\rxKCL ";
      f[63] = "G <A,g\u0000%oUSr\u0011%mI?@Ba1\u0011S|\u00033h\u00170/\u0013&|.";
      f[64] = "WYYbl\u001e\u000b\u0018]a\u0003J\u0003Y\u0006ioxW\u001aY>8/\u0003\u001a\u0019bx\u0012WT\ro\u0003";
      f[65] = ",F\u0000:T?xAV=j?q\u0001[g\u0006\r&L\u00018jjdM[e\u00138xEZ\u0000";
      f[66] = "h4c\u0005\t\u00193,jnń%4i~P]\u001e)lz\u001e";
      f[67] = "i#\u00049\u0014e2;\rRGY=*\u001e+\u001eh<v\u001d7.7?<\u001db\u001f6c?\u0001R";
      f[68] = "v\u0006\t-K7eY\u0017*)9}\u0000\u0006)w>}\u001a\u0002UF(wWQ5P+}\u0016o";
      f[69] = "|\u0011\u0015\u0016Uj \u0002\u001dY94wh\\\u0003\t+~Q\rR\u00010";
      f[70] = "\rysD\u000f\u0003Y~%C1\u0003P>(\u0019]1\u0007sqN1\u0007\u00063u\u0002\u000b\tP-1~\u000b\u000bW)+\u0013O_Z:H\u0014@\u0006_zt\u0015X\bQB";
      f[71] = "\u0017n\u000e=\u0018&\u0010dO?~fp:\u001e,\u00042M8\rd\u0011J\u00142\u0000$\u0006w\u0016!H1~";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(543170241167781L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(543170241167781L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(543170241167781L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 194 && var8 != 'M' && var8 != 196 && var8 != 208) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 253) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 194) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_53B461" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
