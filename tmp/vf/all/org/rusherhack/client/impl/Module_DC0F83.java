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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_DC0F83 extends ToggleableModule {
   private final BooleanSetting Ǫ;
   private final BooleanSetting ȝ;
   private final NumberSetting<Float> н;
   private final NumberSetting<Float> Ô;
   private final NumberSetting<Float> Ƽ;
   private final NumberSetting<Float> X;
   private final BooleanSetting ѯ;
   private static final long a = C_D10D50.a(6364288903888035821L, 5261799172997604756L, MethodHandles.lookup().lookupClass()).a(2012893033498L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[67];
   private static final String[] g = new String[67];

   @Subscribe
   private void ά(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_DC0F83.a J
      // 003: ldc2_w 60931322928162
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -5488508642197116486
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -5488444696855616678
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 01d: astore 1
      // 01e: ldc2_w -5491571443855612392
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 027: ldc2_w -5489869691647192124
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 030: ldc2_w -5489493171240315203
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual net/minecraft/class_1297.method_5771 ()Z
      // 039: istore 7
      // 03b: astore 4
      // 03d: ldc2_w -5491571443855612392
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 046: ldc2_w -5489869691647192124
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04f: ldc2_w -5489199637668542483
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual net/minecraft/class_1297.method_5799 ()Z
      // 058: aload 4
      // 05a: ifnull 0fd
      // 05d: ifne 0d2
      // 060: goto 070
      // 063: ldc2_w -5489306130145234670
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 5
      // 072: ldc2_w -5488189017300974876
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: getfield org/rusherhack/client/impl/Module_DC0F83.ѯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07b: ldc2_w -5489634052689019224
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 084: checkcast java/lang/Boolean
      // 087: ldc2_w -5489589188413272688
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 090: aload 4
      // 092: ifnull 0ba
      // 095: goto 0a5
      // 098: ldc2_w -5489306130145234670
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ifeq 409
      // 0a8: goto 0b8
      // 0ab: ldc2_w -5489306130145234670
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: iload 7
      // 0ba: aload 4
      // 0bc: ifnull 0fd
      // 0bf: ifeq 409
      // 0c2: goto 0d2
      // 0c5: ldc2_w -5489306130145234670
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: ldc2_w -5491571443855612392
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0db: ldc2_w -5489869691647192124
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e4: ldc2_w -5488786156620256541
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: getfield net/minecraft/class_1297.field_5976 Z
      // 0ed: goto 0fd
      // 0f0: ldc2_w -5489306130145234670
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: aload 4
      // 0ff: ifnull 155
      // 102: ifne 409
      // 105: goto 115
      // 108: ldc2_w -5489306130145234670
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: ldc2_w -5491571443855612392
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11e: ldc2_w -5489869691647192124
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 127: aload 4
      // 129: ifnull 17c
      // 12c: goto 13c
      // 12f: ldc2_w -5489306130145234670
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: ldc2_w -5488890577578759435
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 145: goto 155
      // 148: ldc2_w -5489306130145234670
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: ifne 409
      // 158: aload 5
      // 15a: ldc2_w -5487951991216855831
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: getfield org/rusherhack/client/impl/Module_DC0F83.X Lorg/rusherhack/core/setting/NumberSetting;
      // 163: ldc2_w -5489634052689019224
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16c: goto 17c
      // 16f: ldc2_w -5489306130145234670
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: checkcast java/lang/Float
      // 17f: ldc2_w -5491456889437432683
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual java/lang/Float.floatValue ()F
      // 188: ldc 5.0
      // 18a: fdiv
      // 18b: fstore 6
      // 18d: iload 7
      // 18f: ifeq 1b7
      // 192: fload 6
      // 194: aload 5
      // 196: ldc2_w -5488672194612713592
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: getfield org/rusherhack/client/impl/Module_DC0F83.Ƽ Lorg/rusherhack/core/setting/NumberSetting;
      // 19f: ldc2_w -5489634052689019224
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a8: checkcast java/lang/Float
      // 1ab: ldc2_w -5491456889437432683
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual java/lang/Float.floatValue ()F
      // 1b4: fmul
      // 1b5: fstore 6
      // 1b7: fload 6
      // 1b9: fstore 0
      // 1ba: aload 1
      // 1bb: ldc2_w -5487876974688961237
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 1c4: aload 4
      // 1c6: ifnull 24a
      // 1c9: ifeq 240
      // 1cc: goto 1dc
      // 1cf: ldc2_w -5489306130145234670
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: checkcast net/minecraft/class_151
      // 1d8: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1db: athrow
      // 1dc: fload 0
      // 1dd: fconst_2
      // 1de: fdiv
      // 1df: fstore 0
      // 1e0: aload 4
      // 1e2: ifnull 23b
      // 1e5: aload 5
      // 1e7: ldc2_w -5488724668767510474
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getfield org/rusherhack/client/impl/Module_DC0F83.ȝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f0: ldc2_w -5489634052689019224
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f9: checkcast java/lang/Boolean
      // 1fc: ldc2_w -5489589188413272688
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 205: ifeq 2f6
      // 208: goto 218
      // 20b: ldc2_w -5489306130145234670
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: checkcast net/minecraft/class_151
      // 214: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 217: athrow
      // 218: fload 0
      // 219: aload 5
      // 21b: ldc2_w -5489690698481336764
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: getfield org/rusherhack/client/impl/Module_DC0F83.н Lorg/rusherhack/core/setting/NumberSetting;
      // 224: ldc2_w -5489634052689019224
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22d: checkcast java/lang/Float
      // 230: ldc2_w -5491456889437432683
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: invokevirtual java/lang/Float.floatValue ()F
      // 239: fmul
      // 23a: fstore 0
      // 23b: fload 6
      // 23d: goto 2f8
      // 240: aload 1
      // 241: ldc2_w -5488973668902502155
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 24a: aload 4
      // 24c: ifnull 288
      // 24f: ifeq 2f3
      // 252: goto 262
      // 255: ldc2_w -5489306130145234670
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast net/minecraft/class_151
      // 25e: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 261: athrow
      // 262: fload 6
      // 264: fneg
      // 265: fconst_2
      // 266: fdiv
      // 267: fstore 0
      // 268: aload 5
      // 26a: ldc2_w -5488724668767510474
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: getfield org/rusherhack/client/impl/Module_DC0F83.ȝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 273: ldc2_w -5489634052689019224
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 27c: checkcast java/lang/Boolean
      // 27f: ldc2_w -5489589188413272688
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 288: aload 4
      // 28a: ifnull 2a2
      // 28d: ifeq 2f6
      // 290: goto 2a0
      // 293: ldc2_w -5489306130145234670
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: checkcast net/minecraft/class_151
      // 29c: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29f: athrow
      // 2a0: iload 7
      // 2a2: ifeq 2cb
      // 2a5: ldc2_w -5491571443855612392
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ae: ldc2_w -5489869691647192124
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b7: ldc2_w -5486034087053720866
      // 2ba: lload 2
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 2c0: ldc2_w -5489442191086864791
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: getfield net/minecraft/class_243.field_1351 D
      // 2c9: d2f
      // 2ca: fstore 0
      // 2cb: fload 0
      // 2cc: aload 5
      // 2ce: ldc2_w -5488227107994765415
      // 2d1: lload 2
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: getfield org/rusherhack/client/impl/Module_DC0F83.Ô Lorg/rusherhack/core/setting/NumberSetting;
      // 2d7: ldc2_w -5489634052689019224
      // 2da: lload 2
      // 2db: pop2
      // 2dc: pop2
      // 2dd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e0: checkcast java/lang/Float
      // 2e3: ldc2_w -5491456889437432683
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: invokevirtual java/lang/Float.floatValue ()F
      // 2ec: fmul
      // 2ed: fstore 0
      // 2ee: fload 6
      // 2f0: goto 2f8
      // 2f3: ldc -0.003
      // 2f5: fstore 0
      // 2f6: fload 6
      // 2f8: f2d
      // 2f9: ldc2_w -5488369429217134132
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (D)[D
      // 302: astore 1
      // 303: ldc2_w -5491571443855612392
      // 306: lload 2
      // 307: pop2
      // 308: pop2
      // 309: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30c: ldc2_w -5489869691647192124
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 315: ldc2_w -5486034087053720866
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 31e: ldc2_w -5487652079943855707
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: getfield net/minecraft/class_243.field_1352 D
      // 327: dstore 8
      // 329: ldc2_w -5491571443855612392
      // 32c: lload 2
      // 32d: pop2
      // 32e: pop2
      // 32f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 332: ldc2_w -5489869691647192124
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 33b: ldc2_w -5486034087053720866
      // 33e: lload 2
      // 33f: pop2
      // 340: pop2
      // 341: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 344: ldc2_w -5488100058008914331
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: getfield net/minecraft/class_243.field_1350 D
      // 34d: dstore 10
      // 34f: ldc2_w -5491571443855612392
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 358: ldc2_w -5489869691647192124
      // 35b: lload 2
      // 35c: pop2
      // 35d: pop2
      // 35e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 361: ldc2_w -5491353196263401332
      // 364: lload 2
      // 365: pop2
      // 366: pop2
      // 367: checkcast net/minecraft/class_1309
      // 36a: invokestatic org/rusherhack/client/C_C69C99.Լ (Lnet/minecraft/class_1309;)Z
      // 36d: aload 4
      // 36f: ifnull 3b5
      // 372: ifne 3b8
      // 375: goto 385
      // 378: ldc2_w -5489306130145234670
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: checkcast net/minecraft/class_151
      // 381: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 384: athrow
      // 385: aload 5
      // 387: ldc2_w -5488612526309380217
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: getfield org/rusherhack/client/impl/Module_DC0F83.Ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 390: ldc2_w -5489634052689019224
      // 393: lload 2
      // 394: pop2
      // 395: pop2
      // 396: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 399: checkcast java/lang/Boolean
      // 39c: ldc2_w -5489589188413272688
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3a5: goto 3b5
      // 3a8: ldc2_w -5489306130145234670
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: checkcast net/minecraft/class_151
      // 3b1: invokestatic org/rusherhack/client/impl/Module_DC0F83.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b4: athrow
      // 3b5: ifne 3e8
      // 3b8: aload 1
      // 3b9: dup
      // 3ba: bipush 3
      // 3bb: bipush 2
      // 3bc: ishr
      // 3bd: bipush 1
      // 3be: dup
      // 3bf: pop2
      // 3c0: daload
      // 3c1: dload 8
      // 3c3: ldc2_w 0.6
      // 3c6: ldc2_w -5489060916542458943
      // 3c9: lload 2
      // 3ca: pop2
      // 3cb: pop2
      // 3cc: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 3cf: dstore 8
      // 3d1: bipush 2
      // 3d2: bipush 3
      // 3d3: ixor
      // 3d4: dup
      // 3d5: dup
      // 3d6: pop2
      // 3d7: daload
      // 3d8: dload 10
      // 3da: ldc2_w 0.6
      // 3dd: ldc2_w -5489060916542458943
      // 3e0: lload 2
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 3e6: dstore 10
      // 3e8: ldc2_w -5491571443855612392
      // 3eb: lload 2
      // 3ec: pop2
      // 3ed: pop2
      // 3ee: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f1: ldc2_w -5489869691647192124
      // 3f4: lload 2
      // 3f5: pop2
      // 3f6: pop2
      // 3f7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3fa: dload 8
      // 3fc: fload 0
      // 3fd: f2d
      // 3fe: dload 10
      // 400: ldc2_w -5488329536942995810
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // 409: return
   }

   public Module_DC0F83() {
      long var1 = a ^ 30072269009089L;
      int var10008 = 21815;
      long var10009 = 2510096201709706816L ^ var1;
      short var48 = 20684;
      long var10010 = 6316467491455687613L ^ var1;
      var10010 = 2247384339740847765L;
      super("WaterSpeed", "Go faster in water", ModuleCategory.MOVEMENT);
      short var57 = 18664;
      long var10011 = 972818773882553246L ^ var1;
      var10011 = 2248878190940752890L;
      int var66 = 5 >> 2;
      int var10013 = 5 >> 2;
      long var10012 = 2248610331681533107L;
      this.ѯ = new BooleanSetting("Lava", Boolean.valueOf((boolean)var66));
      short var49 = 21524;
      var10010 = 4112284531413770087L ^ var1;
      var10010 = 2248279770255211173L;
      int var60 = 3 ^ 3;
      boolean var69 = true;
      var10011 = 2248610331681533107L;
      this.Ǫ = new BooleanSetting("DepthStriderRequired", Boolean.valueOf((boolean)var60));
      var10008 = (short)14812;
      var10009 = 2241213713741755046L ^ var1;
      var10009 = 2248878190940752890L;
      var10010 = 2248515783975598790L;
      Float var52 = 1.0F;
      var10011 = 2248515783975598790L;
      Float var62 = 0.1F;
      var10012 = 2248515783975598790L;
      this.X = new NumberSetting<>("Speed", var52, var62, 10.0F);
      short var10007 = 3072;
      long var41 = 9130156714384656242L ^ var1;
      long var42 = 2248279770255211173L;
      var10008 = 2 ^ 3;
      int var63 = 2 ^ 3;
      var10009 = 2248610331681533107L;
      this.ȝ = new BooleanSetting("Vertical", Boolean.valueOf((boolean)var10008));
      short var10006 = 27501;
      long var34 = 5766565031780540445L ^ var1;
      long var35 = 2248878190940752890L;
      long var44 = 2248515783975598790L;
      Float var36 = 2.0F;
      var10009 = 2248515783975598790L;
      Float var45 = 0.0F;
      var10010 = 2248515783975598790L;
      this.н = new NumberSetting<>("UpwardsMult", var36, var45, 5.0F);
      short var10005 = 2185;
      long var29 = 245647928061625341L ^ var1;
      long var30 = 2248279770255211173L;
      long var37 = 2248515783975598790L;
      Float var31 = 2.0F;
      long var46 = 2248515783975598790L;
      Float var38 = 0.0F;
      var10009 = 2248515783975598790L;
      this.Ô = new NumberSetting<>("DownwardsMult", var31, var38, 5.0F);
      short var10004 = 22393;
      long var12 = 4531887704135359500L ^ var1;
      long var13 = 2248878190940752890L;
      long var32 = 2248515783975598790L;
      Float var14 = 0.4F;
      long var39 = 2248515783975598790L;
      Float var33 = 0.0F;
      long var47 = 2248515783975598790L;
      this.Ƽ = new NumberSetting<>("LavaMultiplier", var14, var33, 10.0F);
      long var10001 = 2249281715614960853L;
      BooleanSetting var10000 = this.ȝ;
      int var10003 = 1;
      Setting[] var3 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var15 = 1;
      long var16 = 2248315831332262567L;
      var3[var10003] = this.н;
      var10003 = 5 >> 2;
      var15 = 5 >> 2;
      long var18 = 2249207951220792186L;
      var3[var10003] = this.Ô;
      d<"¥">(var10000, var3, 2247768587731789589L, var1);
      int var8 = 1;
      Setting[] var4 = new Setting[5];
      var8 = (boolean)1;
      var8 = 5 >> 3;
      int var19 = 1;
      long var20 = 2248744380538154503L;
      var4[var8] = this.ѯ;
      var8 = 3 >> 1;
      var19 = 3 >> 1;
      long var22 = 2249455447270703972L;
      var4[var8] = this.Ǫ;
      boolean var23 = true;
      long var24 = 2248928501751973898L;
      var4[2] = this.X;
      var23 = true;
      long var26 = 2249281715614960853L;
      var4[3] = this.ȝ;
      var23 = true;
      long var28 = 2249404575062231915L;
      var4[4] = this.Ƽ;
      d<"¥">(this, var4, 2248105134081820015L, var1);
   }

   static {
      b();
      long var0 = a ^ 30638048064890L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "Ç\u0014Wz¿¡¹;\u009eÂ\u001a>5'\u0006;Pº\u0096F\u0002Ë\u00ado\bMIC=U\u0098¬(ôÜs\u009f$÷nÛM\u000b%\u0002 \n\f¤u\u0086ì\\~3!©ø¢·Ý\u007fo$\u008c«jk7ûâ\u008cc\u0018\u0012\u0005Ò·È\u0089Ìë¬UéJ÷hº\u0092\u009e©\u0099\u0097\nÖÂ«(>zÏî*4«\u0094ÉÅÒ`.ÚJ1Ã\u0090\bJ\u0004\u001b\u0006Pè\u0087ëP\u0003ùXy¹`Ýó'´m\u008e\u0010Q ºØÜ\u0005\u0010b\u001cÆ#/\u001bõ©± \u0080ÅP\u0015³\u0016\u0083ó·\u0090L-~¬\u0089'úÁ\u0005\u0096Ëh'wJ\u0017\u008d¡\u0081i2d\u0018\u009e#rÀw'\tùX¥ñ5\u009d5VTÃ\u00887\u0084Ælÿ1";
      int var8 = "Ç\u0014Wz¿¡¹;\u009eÂ\u001a>5'\u0006;Pº\u0096F\u0002Ë\u00ado\bMIC=U\u0098¬(ôÜs\u009f$÷nÛM\u000b%\u0002 \n\f¤u\u0086ì\\~3!©ø¢·Ý\u007fo$\u008c«jk7ûâ\u008cc\u0018\u0012\u0005Ò·È\u0089Ìë¬UéJ÷hº\u0092\u009e©\u0099\u0097\nÖÂ«(>zÏî*4«\u0094ÉÅÒ`.ÚJ1Ã\u0090\bJ\u0004\u001b\u0006Pè\u0087ëP\u0003ùXy¹`Ýó'´m\u008e\u0010Q ºØÜ\u0005\u0010b\u001cÆ#/\u001bõ©± \u0080ÅP\u0015³\u0016\u0083ó·\u0090L-~¬\u0089'úÁ\u0005\u0096Ëh'wJ\u0017\u008d¡\u0081i2d\u0018\u009e#rÀw'\tùX¥ñ5\u009d5VTÃ\u00887\u0084Ælÿ1"
         .length();
      char var5 = ' ';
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
                     c = new String[9];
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

                  var6 = "ß\u0080\u0018ìF\u0015/¡eErhÂ\u009f3,\u00adì ü\u00152,\u001a\u0010I\u0093\u0010\u0011ó\u0013nðl\u0086\u0096\u0003#\u009c±¾";
                  var8 = "ß\u0080\u0018ìF\u0015/¡eErhÂ\u009f3,\u00adì ü\u00152,\u001a\u0010I\u0093\u0010\u0011ó\u0013nðl\u0086\u0096\u0003#\u009c±¾".length();
                  var5 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5195;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_DC0F83", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_DC0F83" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 7;
               case 1 -> 53;
               case 2 -> 43;
               case 3 -> 12;
               case 4 -> 25;
               case 5 -> 8;
               case 6 -> 52;
               case 7 -> 57;
               case 8 -> 28;
               case 9 -> 6;
               case 10 -> 16;
               case 11 -> 4;
               case 12 -> 1;
               case 13 -> 15;
               case 14 -> 0;
               case 15 -> 23;
               case 16 -> 41;
               case 17 -> 20;
               case 18 -> 48;
               case 19 -> 2;
               case 20 -> 18;
               case 21 -> 60;
               case 22 -> 17;
               case 23 -> 11;
               case 24 -> 56;
               case 25 -> 37;
               case 26 -> 45;
               case 27 -> 55;
               case 28 -> 9;
               case 29 -> 14;
               case 30 -> 50;
               case 31 -> 58;
               case 32 -> 10;
               case 33 -> 32;
               case 34 -> 24;
               case 35 -> 3;
               case 36 -> 47;
               case 37 -> 29;
               case 38 -> 63;
               case 39 -> 30;
               case 40 -> 19;
               case 41 -> 51;
               case 42 -> 42;
               case 43 -> 44;
               case 44 -> 22;
               case 45 -> 5;
               case 46 -> 59;
               case 47 -> 13;
               case 48 -> 31;
               case 49 -> 46;
               case 50 -> 39;
               case 51 -> 54;
               case 52 -> 34;
               case 53 -> 27;
               case 54 -> 33;
               case 55 -> 26;
               case 56 -> 36;
               case 57 -> 38;
               case 58 -> 35;
               case 59 -> 40;
               case 60 -> 21;
               case 61 -> 61;
               case 62 -> 62;
               default -> 49;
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
      f[0] = "i0\u0007B\u001f\fi0\u0010\u001e\u0013\u0003s{\u0010\u0000\u0013\u0016t\nDXD";
      f[1] = "#M0=*:#M'a&59\u0006'\u007f& >wv't";
      f[2] = boolean.class;
      g[2] = "java/lang/Boolean";
      f[3] = "\u0001\u0000/\"m/\u001d\u001a-~w;\r\u0019fos3\u000b\u001c<\"v7\u001e\u001efձ";
      f[4] = "\u0003,\b\u000e{R\u0003,\u001fRw]\u0019g\u001fLwH\u001e\u0016M\u0015'";
      f[5] = "vw<6NGjm>jTSznu{S@|+.lU^j+\u0016yHZLq2tO";
      f[6] = double.class;
      g[6] = "java/lang/Double";
      f[7] = "\rE,ws{\u0011_.+io\u0001\\e:mg\u0007Y?w`~\u000b\u0019>-hb\u0011\u0019$;kk\u0001C8wQb\u0003N.+H`\u0012B?";
      f[8] = "\"\u0005C\u0002o:\"\u0005T^c58NT@c ??\u0004\u001d2";
      f[9] = "\\66M?g@,4\u0011%sP/\u007f\u0000\"`Vj\"\u00069fZ*6M\u001ewG08\r*";
      f[10] = "+;\u0011B-\u0015 4\u0000\rL\u001b+?\u0004W";
      f[11] = "P0\u0000@\u0012\fL*\u0002\u001c\b\u0018\\)I\r\u000f\u000bZl\u0014\u000b\u0014\rV,\u0000@.\fR \u0002\u001c3\u001cK6\u000e\u0000\u0007";
      f[12] = "5JG\"'\u0005>EVmK\u00060GT\"g";
      f[13] = "Nu]\u007fK\u0001Ro_#Q\u0015Bl\u00142V\u0006D)I4M\u0000Hi]\u007f{\u001bNk_0W'DsN8W\u0013";
      f[14] = "b\u001aW\u0016jI~\u0000UJp]n\u0003\u001e[tUh\u0006D\u0016qQ}\u0004\u001eň";
      f[15] = "s,tJVkZ\u0015hPT7@\u0001xS\u001f&G\u0012~\u0016B \\\u0014rVVk{\u0005oLX+O[";
      f[16] = "AU|sw\u001b]O~/m\u000fML5>i\u0007KIosd\u001eG\tn)l\u0002]\tK1d\u0017KUN)l\u0002]";
      f[17] = "\u001c ";
      f[18] = void.class;
      g[18] = "java/lang/Void";
      f[19] = "(l\u0013\u001c\u0000O#c\u0002ShO-l\u0011";
      f[20] = float.class;
      g[20] = "java/lang/Float";
      f[21] = "\\Cz tZ@Yx|nNPZ3mjFV_i g_Z\u001fZbiMR]n";
      f[22] = "~ua)\u0006Jbocu\u001c^rl(d\u0018Vtir)Ă";
      f[23] = "~}31Yu~}$mUzd6$sUocGv,\u0004%";
      f[24] = "4K0?\bq\u001dr,%\n-\u0007f<&A<\u0000u:c\u001c:\u001bs6#\bq<b+9\u00061\b<";
      f[25] = "\u0003\u001ebr\u0013\u0000\u001f\u0004`.\t\u0014\u000f\u0007+?\r\u001c\t\u0002qr\u0000\u0005\u0005Bc9\u0000\u0001\u0019\u001e`r\f\u001a\b\u0019i9O8\u0003\bp0\u00046\r\u0018`;\u000e\u0007\u0015";
      f[26] = "YO5P\u0012\u0015EU7\f\b\u0001UV|\u001d\f\tSS&P\u0001\u0010_\u0013'\n\t\fE\u0013\u001b\n\u0005\rcI;\u0012\u0013";
      f[27] = "\u001c\u00060\f\u0016V\u0017\t!CkN\u0004\u000e(\n";
      f[28] = "GS\u00132e\u0012[I\u0011n\u007f\u0006KJZ\u007f{\u000eMO\u00002v\u0017A\u000f\u0012yv\u0013]S\u00112z\bLT\u0018y9*GE\u0001pr";
      f[29] = "s`\u0006\u001e\u000bwZY\u001a\u0004\t+@M\n\u0007B:G^\fB\u001f<\\X\u0000\u0002\u000bw{I\u001d\u0018\u00057O\u0017";
      f[30] = "&$*LGX:>(\u0010]L*=c\u0001YD,89LT] x+\u0007TY<$(LVB$;,\fQ\u0003($*LpC*>,\fA\u007f,0(\u0010PC*3";
      f[31] = "\u0017 \u001d$\u00025\r7B\u001aY3\u000f0AvkgCo\u0017*<g\u0018:Ae]2CmF\u001a";
      f[32] = "z\u0006\u0015\u0000\u0005a`\u0011J>^gb\u0016IRl7!G\u001f>\u0002g~\u001d\u001e@B5nN.";
      f[33] = ";Zq/\u0011\u0016>\u0012?4hB\u0001P-?\u000eI~\u000f}.\u001a+:\u00060)\nTeV!=h";
      f[34] = "]HMgT\r\u001e^\u001ddh\u0012\u0000O\u001a~\u0010\u0014\u0002Z\u000bihO\u0003\n\u0006>VH\u0019\u0002\u0005\u0004T\u0016_BM:S\fWAw8\rJ\u0017\tI?\u0017B\u00143KaQ\u0002\\\rL{Y\u0001f";
      f[35] = "7h\u000f4\u0007Zn`O7;\u000eegjsQ<dwMo]\br\u000bR1X\u000e{6AoB^\tg\r`T\u0001t{Ka\u0003g";
      f[36] = "6Y\u0007%\u0001`kBG30L\u0011\u007f6\u001f}O\n!\u001b\"LvgHF9\f`";
      f[37] = "~z|yXKx3`*>\f%/jq_\u0011,B:\u007f^\u001cs<z-NOC";
      f[38] = "G~\u0006g\"x]iYYrrNjQ\u000e!\"\u001c0=`qsH>C #c\u001b";
      f[39] = "[\u0015\u0000Z7\u001dA\u0002_dl\u001bC\u0005\\\b^H\u0006_\u000bd0\u001b_\u000e\u000b\u001apIO];";
      f[40] = "?:(\b3a;}&TM2^b:\u0013\"%3i\u007f\u0013=\u001e?{;\u0005vs4>;\u001aM";
      f[41] = "EOF\fz\u001d\u001e\f\t\u0018\u0013\u001f\u001a\u0019\u001d\u000bDHDNEgw\u0001@JG\fm\u0016\u001f";
      f[42] = "\u0011\u0019\u0012}_vH\u0011R~c$B\u0006r.\u00076Bz\u0013~\u0005'A\u0018I~[r/";
      f[43] = "\u000b\u001c\u001e\u0013\u001cE\u000eTP\beэ1\u0012P\f\u0018\u001ePAT\u000b\u0000";
      f[44] = "=X\u0017B\u0007-'OH|\\+%HK\u0010n{f\u0017\u0015|\u0000+9C\u001c\u0002@y)\u0010,";
      f[45] = "s:;Z:i'/.\u0003Bz$$;\b+v\u001d*;\u0018/\u0010z.?\u000ern:|/]B";
      f[46] = "1)\u0018Me@?*\u0005\u0004\u001cD>#\u0002D`S)\u0017\u000eC`_5#\u0018?\u007f\u00010%\u0011\u0002l_*ucS P<*\u001eOfQkL";
      f[47] = "3\u0012hG\u0010ffI?@oik\u0014fL8>1D; Sb3\b8\u001eTx;\u000b";
      f[48] = "tOm\u000epR!\u0014:\t\u000f],Ic\u0005X\nv\u0019?i3VtU=W4L|V";
      f[49] = "FV8EY1C\u001ev^ ѫ|V5ICuD\u0006nD[";
      f[50] = "M\u0002\u001bQ`#HJUJ\u0019Nw\fUNdx\u0016_QI|";
      f[51] = "M:t8Os\u001f!58s1.%19\u001c&C.t9\u0003\u001dO<0/HpDy00s";
      f[52] = "{y\u0013\u001eQE)|\u0007\u00177\u0005~z\u0002\u001cp\u0015\u0017sN\u0016U\u001f*z\u0019\u001dL{{y\u0013\u001eQE)|\u0007\u00177";
      f[53] = "6Y&\"ek0\u0010:q\u00035v\u0004!(e8\u000bX4)hgu\u0018f9;W";
      f[54] = "*bEhS6\u007f9\u0012o,9rdKc{n(4\u0015\u000f\u00102*x\u00151\u0017(\"{";
      f[55] = "k6vR\"\u0004?#c\u000bZ\u00032+o\u0000\u001d\u0013[v\u007f\r1M%6-\u001db}k6vR\"\u0004?#c\u000bZ";
      f[56] = "\u0004B,\u0016Sy\u0001\nb\r*ǰ>Lb\tW\"_\u001ff\u000eO";
      f[57] = "J\u0015SG\u001a\u0005O]\u001d\\cȭp\u0015^K\u0000AHE\u0005F\u0018";
      f[58] = ",$y\u00061\u0003e)9\u0018\rò\u001d8x\u0005dK +&\u001f49";
      f[59] = "m\u000f\u001f0R}hGQ++ƢW\u000f\u0012<H9o_I1P";
      f[60] = "r[ic\u0015\u001a'Jb|s\u001auMGp\t\u0018sMjv\u0015\u001c|js|\u001e\u0019\u0018\rn(\u0002O&\nt \u0001urNn)K\u0017$Pejs";
      f[61] = "\u0001/]1\u000b#T>V.m#\u00069~%\u00151\u0017E\u0002{\u0012'\ry\u00042\u000etk";
      f[62] = "\u001e\u0016g\u0018(!\u001b^)\u0003QÀ$\u0018)\u0007,zEK-\u00004";
      f[63] = "\u0003\\&9\u000fp\u0019Ky\u0007Tv\u001bLzkf\"W\u001c%?1'\u0002\u0015l=\u000f \u0018\u001do\u0007\r~^]'9\ndV^\u001d;T\"\u0016\u0016#<N*\u0015,q;_t\u0001Qm}^#g";
      f[64] = "\u0012Fr.t-@Cf'\u0012}\u001aFw=Lz\u001a\\sA\u007f\"\u0019Cz|vu\u0012Z\u001e";
      f[65] = "b$v6WPj!:}*Td_:4\u0015Zf3awZN";
      f[66] = "5H\u007fq#:8M{#Aյ[Yov}9$Fex;AbZ~tq?\"\bn'A";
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
               var12 = D(715572420464017L, 0L);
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
               var23 = D(715572420464017L, 0L);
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
               var23 = D(715572420464017L, 0L);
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
         if (var8 != 'P' && var8 != 'A' && var8 != 239 && var8 != 199) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 164) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_DC0F83" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
