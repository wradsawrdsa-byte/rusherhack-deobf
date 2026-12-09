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
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_474312 extends ToggleableModule {
   private final Timer Ǿ;
   private final NumberSetting<Integer> Ҡ;
   private final BooleanSetting Բ;
   public static Module_474312 μ;
   public final BooleanSetting җ;
   private final NumberSetting<Float> ô;
   private final BooleanSetting Ƽ;
   public final BooleanSetting ě;
   private final BooleanSetting ɦ;
   private final BooleanSetting ǆ;
   private final BooleanSetting w;
   private final NumberSetting<Integer> Գ;
   private final BooleanSetting Ǩ;
   private static final long a = C_D10D50.a(-3476330758368069701L, 1196912794191803647L, MethodHandles.lookup().lookupClass()).a(125046532135246L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[131];
   private static final String[] k = new String[131];

   @Subscribe
   private void Ѓ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_474312.a J
      // 003: ldc2_w 101450129930419
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3196601966766675906
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 3198467322097522765
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_474312.җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 3192070618428130130
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 3193345106687473730
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 0b1
      // 03b: ifne 092
      // 03e: goto 04e
      // 041: ldc2_w 3193200652345787426
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w 3198504504206798406
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w 3195592012090721688
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: ldc2_w 3197536093760340194
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual net/minecraft/class_1297.method_5721 ()Z
      // 069: aload 4
      // 06b: ifnull 0b1
      // 06e: goto 07e
      // 071: ldc2_w 3193200652345787426
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: ifne 092
      // 081: goto 091
      // 084: ldc2_w 3193200652345787426
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_151
      // 08d: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 090: athrow
      // 091: return
      // 092: aload 1
      // 093: ldc2_w 3194599571053038115
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: getfield org/rusherhack/client/impl/Module_474312.Ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09c: ldc2_w 3192070618428130130
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a5: checkcast java/lang/Boolean
      // 0a8: ldc2_w 3193345106687473730
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b1: aload 4
      // 0b3: ifnull 0f4
      // 0b6: ifeq 226
      // 0b9: goto 0c9
      // 0bc: ldc2_w 3193200652345787426
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: ldc2_w 3198504504206798406
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d2: ldc2_w 3195592012090721688
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0db: ldc2_w 3197311002388450531
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 0e4: goto 0f4
      // 0e7: ldc2_w 3193200652345787426
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: aload 4
      // 0f6: ifnull 143
      // 0f9: ifeq 226
      // 0fc: goto 10c
      // 0ff: ldc2_w 3193200652345787426
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: ldc2_w 3198504504206798406
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 115: ldc2_w 3195592012090721688
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 11e: ldc2_w 3195198429274278093
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 127: ldc2_w 3196320936638080427
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast net/minecraft/class_1799
      // 130: invokestatic org/rusherhack/client/api/utils/ItemUtils.isTrident (Lnet/minecraft/class_1799;)Z
      // 133: goto 143
      // 136: ldc2_w 3193200652345787426
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: aload 4
      // 145: ifnull 1b3
      // 148: ifeq 226
      // 14b: goto 15b
      // 14e: ldc2_w 3193200652345787426
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 1
      // 15c: aload 4
      // 15e: ifnull 214
      // 161: goto 171
      // 164: ldc2_w 3193200652345787426
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: dup
      // 172: ldc2_w 3193553534855691625
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: getfield org/rusherhack/client/impl/Module_474312.Ǿ Lorg/rusherhack/core/utils/Timer;
      // 17b: swap
      // 17c: ldc2_w 3197378588689003490
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: getfield org/rusherhack/client/impl/Module_474312.Գ Lorg/rusherhack/core/setting/NumberSetting;
      // 185: ldc2_w 3192070618428130130
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18e: checkcast java/lang/Integer
      // 191: ldc2_w 3195326760309287238
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: invokevirtual java/lang/Integer.intValue ()I
      // 19a: ldc2_w 3193150966736189788
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 1a3: goto 1b3
      // 1a6: ldc2_w 3193200652345787426
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_151
      // 1af: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b2: athrow
      // 1b3: ifeq 226
      // 1b6: ldc2_w 3198504504206798406
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bf: ldc2_w 3194079924792619699
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 1c8: ldc2_w 3198504504206798406
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d1: ldc2_w 3195592012090721688
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1da: ldc2_w 3196418145904640138
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_1657
      // 1e3: invokevirtual net/minecraft/class_636.method_2897 (Lnet/minecraft/class_1657;)V
      // 1e6: ldc2_w 3198504504206798406
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ef: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 1f2: bipush 3
      // 1f3: bipush 2
      // 1f4: ishr
      // 1f5: bipush 1
      // 1f6: dup
      // 1f7: pop2
      // 1f8: ldc2_w 3198577763199538251
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMinecraft.setRightClickDelay (I)V 2
      // 203: aload 1
      // 204: goto 214
      // 207: ldc2_w 3193200652345787426
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: ldc2_w 3193553534855691625
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: getfield org/rusherhack/client/impl/Module_474312.Ǿ Lorg/rusherhack/core/utils/Timer;
      // 21d: ldc2_w 3197090902459956952
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 226: ldc2_w 3196675523483972031
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 22f: astore 0
      // 230: ldc2_w 3198504504206798406
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 239: ldc2_w 3195592012090721688
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 242: ldc2_w 3197311002388450531
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 24b: aload 4
      // 24d: ifnull 2dd
      // 250: ifeq 2b2
      // 253: goto 263
      // 256: ldc2_w 3193200652345787426
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: checkcast net/minecraft/class_151
      // 25f: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 262: athrow
      // 263: ldc2_w 3198504504206798406
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26c: ldc2_w 3195592012090721688
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 275: ldc2_w 3195198429274278093
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 27e: ldc2_w 3196320936638080427
      // 281: lload 2
      // 282: pop2
      // 283: pop2
      // 284: checkcast net/minecraft/class_1799
      // 287: invokestatic org/rusherhack/client/api/utils/ItemUtils.isTrident (Lnet/minecraft/class_1799;)Z
      // 28a: aload 4
      // 28c: ifnull 2dd
      // 28f: goto 29f
      // 292: ldc2_w 3193200652345787426
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: ifeq 375
      // 2a2: goto 2b2
      // 2a5: ldc2_w 3193200652345787426
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast net/minecraft/class_151
      // 2ae: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b1: athrow
      // 2b2: ldc2_w 3198504504206798406
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2bb: ldc2_w 3195592012090721688
      // 2be: lload 2
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c4: ldc2_w 3193907795915609501
      // 2c7: lload 2
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 2cd: goto 2dd
      // 2d0: ldc2_w 3193200652345787426
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast net/minecraft/class_151
      // 2d9: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2dc: athrow
      // 2dd: aload 4
      // 2df: ifnull 38a
      // 2e2: ifeq 376
      // 2e5: goto 2f5
      // 2e8: ldc2_w 3193200652345787426
      // 2eb: lload 2
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: checkcast net/minecraft/class_151
      // 2f1: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f4: athrow
      // 2f5: aload 0
      // 2f6: ldc2_w 3194448818629995503
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 2ff: aload 4
      // 301: ifnull 38a
      // 304: goto 314
      // 307: ldc2_w 3193200652345787426
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: checkcast net/minecraft/class_151
      // 310: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 313: athrow
      // 314: ifne 376
      // 317: goto 327
      // 31a: ldc2_w 3193200652345787426
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: checkcast net/minecraft/class_151
      // 323: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 326: athrow
      // 327: ldc2_w 3198504504206798406
      // 32a: lload 2
      // 32b: pop2
      // 32c: pop2
      // 32d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 330: ldc2_w 3195592012090721688
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 339: ldc2_w 3192218697487269540
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 342: ldc2_w 3193410810793193330
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: getfield net/minecraft/class_243.field_1351 D
      // 34b: dconst_0
      // 34c: dcmpg
      // 34d: aload 4
      // 34f: ifnull 38a
      // 352: goto 362
      // 355: ldc2_w 3193200652345787426
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: checkcast net/minecraft/class_151
      // 35e: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 361: athrow
      // 362: ifge 376
      // 365: goto 375
      // 368: ldc2_w 3193200652345787426
      // 36b: lload 2
      // 36c: pop2
      // 36d: pop2
      // 36e: checkcast net/minecraft/class_151
      // 371: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 374: athrow
      // 375: return
      // 376: ldc2_w 3197168432863907107
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: getstatic org/rusherhack/client/impl/C_C80E8A.ˁ Lorg/rusherhack/client/impl/C_3EA4D3;
      // 37f: ldc2_w 3196813407130009445
      // 382: lload 2
      // 383: pop2
      // 384: pop2
      // 385: invokeinterface org/rusherhack/client/impl/C_3EA4D3.ʦ ()Z 1
      // 38a: aload 4
      // 38c: ifnull 3c2
      // 38f: ifeq 3a3
      // 392: goto 3a2
      // 395: ldc2_w 3193200652345787426
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: checkcast net/minecraft/class_151
      // 39e: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a1: athrow
      // 3a2: return
      // 3a3: aload 1
      // 3a4: ldc2_w 3194686235186466543
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: getfield org/rusherhack/client/impl/Module_474312.ǆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ad: ldc2_w 3192070618428130130
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3b6: checkcast java/lang/Boolean
      // 3b9: ldc2_w 3193345106687473730
      // 3bc: lload 2
      // 3bd: pop2
      // 3be: pop2
      // 3bf: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3c2: aload 4
      // 3c4: ifnull 5bf
      // 3c7: ifeq 58b
      // 3ca: goto 3da
      // 3cd: ldc2_w 3193200652345787426
      // 3d0: lload 2
      // 3d1: pop2
      // 3d2: pop2
      // 3d3: checkcast net/minecraft/class_151
      // 3d6: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d9: athrow
      // 3da: aload 0
      // 3db: ldc2_w 3194501845652111632
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 3e4: aload 4
      // 3e6: ifnull 5bf
      // 3e9: goto 3f9
      // 3ec: ldc2_w 3193200652345787426
      // 3ef: lload 2
      // 3f0: pop2
      // 3f1: pop2
      // 3f2: checkcast net/minecraft/class_151
      // 3f5: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f8: athrow
      // 3f9: ifeq 58b
      // 3fc: goto 40c
      // 3ff: ldc2_w 3193200652345787426
      // 402: lload 2
      // 403: pop2
      // 404: pop2
      // 405: checkcast net/minecraft/class_151
      // 408: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40b: athrow
      // 40c: aload 1
      // 40d: dup
      // 40e: ldc2_w 3193553534855691625
      // 411: lload 2
      // 412: pop2
      // 413: pop2
      // 414: getfield org/rusherhack/client/impl/Module_474312.Ǿ Lorg/rusherhack/core/utils/Timer;
      // 417: swap
      // 418: ldc2_w 3193730076644870992
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: getfield org/rusherhack/client/impl/Module_474312.Ҡ Lorg/rusherhack/core/setting/NumberSetting;
      // 421: ldc2_w 3192070618428130130
      // 424: lload 2
      // 425: pop2
      // 426: pop2
      // 427: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 42a: checkcast java/lang/Integer
      // 42d: ldc2_w 3195326760309287238
      // 430: lload 2
      // 431: pop2
      // 432: pop2
      // 433: invokevirtual java/lang/Integer.intValue ()I
      // 436: ldc2_w 3193150966736189788
      // 439: lload 2
      // 43a: pop2
      // 43b: pop2
      // 43c: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 43f: aload 4
      // 441: ifnull 5bf
      // 444: goto 454
      // 447: ldc2_w 3193200652345787426
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: checkcast net/minecraft/class_151
      // 450: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 453: athrow
      // 454: ifeq 58b
      // 457: goto 467
      // 45a: ldc2_w 3193200652345787426
      // 45d: lload 2
      // 45e: pop2
      // 45f: pop2
      // 460: checkcast net/minecraft/class_151
      // 463: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 466: athrow
      // 467: ldc2_w 3198504504206798406
      // 46a: lload 2
      // 46b: pop2
      // 46c: pop2
      // 46d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 470: ldc2_w 3195592012090721688
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 479: ldc2_w 3196896513322297777
      // 47c: lload 2
      // 47d: pop2
      // 47e: pop2
      // 47f: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 482: fstore 0
      // 483: aload 1
      // 484: ldc2_w 3196012325604130618
      // 487: lload 2
      // 488: pop2
      // 489: pop2
      // 48a: getfield org/rusherhack/client/impl/Module_474312.ɦ Lorg/rusherhack/core/setting/BooleanSetting;
      // 48d: ldc2_w 3192070618428130130
      // 490: lload 2
      // 491: pop2
      // 492: pop2
      // 493: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 496: checkcast java/lang/Boolean
      // 499: ldc2_w 3193345106687473730
      // 49c: lload 2
      // 49d: pop2
      // 49e: pop2
      // 49f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4a2: aload 4
      // 4a4: ifnull 548
      // 4a7: ifeq 504
      // 4aa: goto 4ba
      // 4ad: ldc2_w 3193200652345787426
      // 4b0: lload 2
      // 4b1: pop2
      // 4b2: pop2
      // 4b3: checkcast net/minecraft/class_151
      // 4b6: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b9: athrow
      // 4ba: ldc2_w 3198504504206798406
      // 4bd: lload 2
      // 4be: pop2
      // 4bf: pop2
      // 4c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4c3: ldc2_w 3195592012090721688
      // 4c6: lload 2
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4cc: aload 1
      // 4cd: ldc2_w 3196995308489004187
      // 4d0: lload 2
      // 4d1: pop2
      // 4d2: pop2
      // 4d3: getfield org/rusherhack/client/impl/Module_474312.ô Lorg/rusherhack/core/setting/NumberSetting;
      // 4d6: ldc2_w 3192070618428130130
      // 4d9: lload 2
      // 4da: pop2
      // 4db: pop2
      // 4dc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4df: checkcast java/lang/Float
      // 4e2: ldc2_w 3194222191285676960
      // 4e5: lload 2
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: invokevirtual java/lang/Float.floatValue ()F
      // 4eb: ldc2_w 3193992354065088002
      // 4ee: lload 2
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 4f4: goto 504
      // 4f7: ldc2_w 3193200652345787426
      // 4fa: lload 2
      // 4fb: pop2
      // 4fc: pop2
      // 4fd: checkcast net/minecraft/class_151
      // 500: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 503: athrow
      // 504: aload 1
      // 505: dup
      // 506: bipush 3
      // 507: bipush 1
      // 508: ishr
      // 509: dup
      // 50a: dup
      // 50b: pop2
      // 50c: ldc2_w 3195762072820936276
      // 50f: lload 2
      // 510: pop2
      // 511: pop2
      // 512: invokevirtual org/rusherhack/client/impl/Module_474312.Ǫ (Z)V
      // 515: aload 4
      // 517: ifnull 578
      // 51a: ldc2_w 3196012325604130618
      // 51d: lload 2
      // 51e: pop2
      // 51f: pop2
      // 520: getfield org/rusherhack/client/impl/Module_474312.ɦ Lorg/rusherhack/core/setting/BooleanSetting;
      // 523: ldc2_w 3192070618428130130
      // 526: lload 2
      // 527: pop2
      // 528: pop2
      // 529: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 52c: checkcast java/lang/Boolean
      // 52f: ldc2_w 3193345106687473730
      // 532: lload 2
      // 533: pop2
      // 534: pop2
      // 535: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 538: goto 548
      // 53b: ldc2_w 3193200652345787426
      // 53e: lload 2
      // 53f: pop2
      // 540: pop2
      // 541: checkcast net/minecraft/class_151
      // 544: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 547: athrow
      // 548: ifeq 577
      // 54b: ldc2_w 3198504504206798406
      // 54e: lload 2
      // 54f: pop2
      // 550: pop2
      // 551: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 554: ldc2_w 3195592012090721688
      // 557: lload 2
      // 558: pop2
      // 559: pop2
      // 55a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 55d: fload 0
      // 55e: ldc2_w 3193992354065088002
      // 561: lload 2
      // 562: pop2
      // 563: pop2
      // 564: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 567: goto 577
      // 56a: ldc2_w 3193200652345787426
      // 56d: lload 2
      // 56e: pop2
      // 56f: pop2
      // 570: checkcast net/minecraft/class_151
      // 573: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 576: athrow
      // 577: aload 1
      // 578: ldc2_w 3193553534855691625
      // 57b: lload 2
      // 57c: pop2
      // 57d: pop2
      // 57e: getfield org/rusherhack/client/impl/Module_474312.Ǿ Lorg/rusherhack/core/utils/Timer;
      // 581: ldc2_w 3197090902459956952
      // 584: lload 2
      // 585: pop2
      // 586: pop2
      // 587: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 58a: return
      // 58b: aload 1
      // 58c: aload 4
      // 58e: ifnull 5c3
      // 591: ldc2_w 3193785416015745499
      // 594: lload 2
      // 595: pop2
      // 596: pop2
      // 597: getfield org/rusherhack/client/impl/Module_474312.w Lorg/rusherhack/core/setting/BooleanSetting;
      // 59a: ldc2_w 3192070618428130130
      // 59d: lload 2
      // 59e: pop2
      // 59f: pop2
      // 5a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5a3: checkcast java/lang/Boolean
      // 5a6: ldc2_w 3193345106687473730
      // 5a9: lload 2
      // 5aa: pop2
      // 5ab: pop2
      // 5ac: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5af: goto 5bf
      // 5b2: ldc2_w 3193200652345787426
      // 5b5: lload 2
      // 5b6: pop2
      // 5b7: pop2
      // 5b8: checkcast net/minecraft/class_151
      // 5bb: invokestatic org/rusherhack/client/impl/Module_474312.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5be: athrow
      // 5bf: ifeq 5d2
      // 5c2: aload 1
      // 5c3: bipush 5
      // 5c4: bipush 3
      // 5c5: ishr
      // 5c6: bipush 1
      // 5c7: dup
      // 5c8: pop2
      // 5c9: ldc2_w 3195762072820936276
      // 5cc: lload 2
      // 5cd: pop2
      // 5ce: pop2
      // 5cf: invokevirtual org/rusherhack/client/impl/Module_474312.Ǫ (Z)V
      // 5d2: return
   }

   public Module_474312() {
      long var1 = a ^ 131385829128793L;
      int var10014 = 28278;
      long var10015 = 232366380321298004L ^ var1;
      short var112 = 17522;
      long var10016 = 8214008250517945425L ^ var1;
      var10016 = -5861969694038194857L;
      super("TridentTweaks", "Tweak the way that Tridents work", ModuleCategory.MOVEMENT);
      short var125 = 28834;
      long var10017 = 219523187227576469L ^ var1;
      var10017 = -5857826285187734899L;
      String var126 = "Anywhere";
      short var140 = 17813;
      long var10018 = 210873377938603441L ^ var1;
      var10018 = -5858814185607789396L;
      String var141 = "Allows you to use tridents out of water";
      int var149 = 2 ^ 3;
      int var10020 = 2 ^ 3;
      long var10019 = -5855292791930075206L;
      this.җ = new BooleanSetting(var126, var141, Boolean.valueOf((boolean)var149));
      short var113 = 6741;
      var10016 = 7068845780383015549L ^ var1;
      var10016 = -5857826285187734899L;
      short var129 = 17193;
      var10017 = 5429339157368634126L ^ var1;
      var10017 = -5858814185607789396L;
      String var130 = "Allows you to instantly use tridents";
      int var144 = 4 ^ 5;
      int var153 = 4 ^ 5;
      var10018 = -5855292791930075206L;
      this.ě = new BooleanSetting("Instant", var130, Boolean.valueOf((boolean)var144));
      var10014 = (short)21347;
      var10015 = 5920663589394737989L ^ var1;
      var10015 = -5857826285187734899L;
      String var102 = "Spam";
      short var116 = 3286;
      var10016 = 4603650586318484726L ^ var1;
      var10016 = -5858814185607789396L;
      String var117 = "Automatically use a trident while right clicking";
      int var133 = 5 >> 3;
      boolean var151 = true;
      var10017 = -5855292791930075206L;
      this.Ǩ = new BooleanSetting(var102, var117, Boolean.valueOf((boolean)var133));
      int var10013 = 24961;
      long var103 = 4150117243874662824L ^ var1;
      long var104 = -5857826285187734899L;
      boolean var134 = true;
      var10015 = -5861871769922946189L;
      Integer var105 = 3;
      int var119 = 3 >> 1;
      int var146 = 3 >> 1;
      var10016 = -5861871769922946189L;
      Integer var120 = var119;
      int var136 = d<"o">(12243, 5912700156474976678L ^ var1);
      boolean var152 = true;
      var10017 = -5861871769922946189L;
      this.Գ = new NumberSetting<>("Delay", var105, var120, var136);
      int var10012 = 9603;
      long var92 = 7432512379689016744L ^ var1;
      long var93 = -5858814185607789396L;
      String var85 = "h=]'k'F;]";
      var10013 = (short)25044;
      long var106 = 4202568942153292273L ^ var1;
      long var107 = -5857826285187734899L;
      String var95 = "Automatically use trident boost while moving";
      var10014 = 2 & 5;
      boolean var137 = true;
      var10015 = -5855292791930075206L;
      this.ǆ = new BooleanSetting(var85, var95, Boolean.valueOf((boolean)var10014));
      int var10011 = 2212;
      long var86 = 6519505191900590219L ^ var1;
      long var87 = -5858814185607789396L;
      int var109 = 1;
      long var96 = -5861871769922946189L;
      Integer var88 = 3;
      var10013 = 2 ^ 3;
      int var122 = 2 ^ 3;
      long var110 = -5861871769922946189L;
      Integer var98 = var10013;
      var109 = d<"o">(29683, 8830594387784447367L ^ var1);
      boolean var138 = true;
      var10015 = -5861871769922946189L;
      this.Ҡ = new NumberSetting<>("Delay", var88, var98, var109);
      int var10010 = 16736;
      long var79 = 1988213642876418381L ^ var1;
      long var80 = -5857826285187734899L;
      String var71 = "PitchSpoof";
      var10011 = 3 ^ 3;
      boolean var99 = true;
      long var89 = -5855292791930075206L;
      this.ɦ = new BooleanSetting(var71, Boolean.valueOf((boolean)var10011));
      int var10009 = 1319;
      long var72 = 3283347199196511497L ^ var1;
      long var73 = -5858814185607789396L;
      String var64 = "y!]+A";
      long var82 = -5857189895382442911L;
      Float var74 = 0.0F;
      long var90 = -5857189895382442911L;
      Float var83 = -90.0F;
      long var100 = -5857189895382442911L;
      this.ô = new NumberSetting<>(var64, var74, var83, 90.0F);
      int var10008 = 28049;
      long var65 = 1708318688963843517L ^ var1;
      long var66 = -5857826285187734899L;
      String var59 = "GrimDisabler";
      var10009 = (short)16838;
      long var75 = 4747889477883591148L ^ var1;
      long var76 = -5858814185607789396L;
      String var68 = "Bypass grim movement checks when a trident is in your inventory";
      var10010 = 4 ^ 5;
      var10012 = 4 ^ 5;
      long var84 = -5855292791930075206L;
      this.w = new BooleanSetting(var59, var68, Boolean.valueOf((boolean)var10010));
      int var10007 = 17608;
      long var60 = 5961405152738639081L ^ var1;
      long var61 = -5857826285187734899L;
      var10008 = 3 & 5;
      var10010 = 3 & 5;
      long var69 = -5855292791930075206L;
      this.Բ = new BooleanSetting("Inventory", Boolean.valueOf((boolean)var10008));
      short var10006 = 8668;
      long var55 = 5160917314247727594L ^ var1;
      long var56 = -5858814185607789396L;
      String var53 = "Test";
      var10007 = 5 >> 2;
      var10009 = 5 >> 2;
      long var63 = -5855292791930075206L;
      BooleanSetting var10004 = new BooleanSetting(var53, Boolean.valueOf((boolean)var10007));
      int var10005 = 3 & 5;
      var10007 = 3 & 5;
      long var54 = -5855128824149909251L;
      this.Ƽ = var10004.setHidden((boolean)var10005);
      this.Ǿ = new Timer();
      long var10002 = -5855618182187952599L;
      μ = this;
      long var10001 = -5854868252292560695L;
      BooleanSetting var10000 = this.Ǩ;
      int var10003 = 2 ^ 3;
      Setting[] var6 = new Setting[2 ^ 3];
      int var14 = 1;
      var14 = 5 >> 3;
      int var31 = 1;
      long var32 = -5857646166121385720L;
      var6[var14] = this.Գ;
      e<"Å">(var10000, var6, -5861563015840091088L, var1);
      var10001 = -5854709140147532795L;
      var10000 = this.ǆ;
      int var16 = 1;
      Setting[] var8 = new Setting[2];
      var16 = (boolean)1;
      var16 = 3 ^ 3;
      var31 = (boolean)1;
      long var34 = -5856856894588679750L;
      var8[var16] = this.Ҡ;
      var16 = 2 ^ 3;
      var31 = 2 ^ 3;
      long var36 = -5858990164033929776L;
      var8[var16] = this.ɦ;
      e<"Å">(var10000, var8, -5861563015840091088L, var1);
      var10001 = -5858990164033929776L;
      var10000 = this.ɦ;
      var16 = 5 >> 2;
      Setting[] var10 = new Setting[5 >> 2];
      int var21 = 1;
      var21 = 2 & 5;
      int var37 = 1;
      long var38 = -5858011647975926159L;
      var10[var21] = this.ô;
      e<"Å">(var10000, var10, -5861563015840091088L, var1);
      var10001 = -5856735808263187663L;
      var10000 = this.w;
      int var23 = 1;
      Setting[] var12 = new Setting[2];
      var23 = (boolean)1;
      var23 = 3 >> 2;
      var37 = (boolean)1;
      long var40 = -5857380532325725086L;
      var12[var23] = this.Բ;
      var23 = 4 ^ 5;
      var37 = 4 ^ 5;
      long var42 = -5856398484263021514L;
      var12[var23] = this.Ƽ;
      e<"Å">(var10000, var12, -5861563015840091088L, var1);
      int var27 = 1;
      Setting[] var13 = new Setting[5];
      var27 = (boolean)1;
      var27 = 3 >> 2;
      int var43 = 1;
      long var44 = -5870136246704416089L;
      var13[var27] = this.җ;
      var27 = 5 >> 2;
      var43 = 5 >> 2;
      long var46 = -5855046125227447443L;
      var13[var27] = this.ě;
      boolean var47 = true;
      long var48 = -5854868252292560695L;
      var13[2] = this.Ǩ;
      var47 = true;
      long var50 = -5854709140147532795L;
      var13[3] = this.ǆ;
      var47 = true;
      long var52 = -5856735808263187663L;
      var13[4] = this.w;
      e<"Å">(this, var13, -5858468963122427047L, var1);
   }

   public void Ǫ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_474312.a J
      // 003: ldc2_w 24967660258446
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8042911627634217985
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_474312.lambda$useTrident$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 01b: bipush 1
      // 01c: dup
      // 01d: pop2
      // 01e: bipush 4
      // 01f: bipush 5
      // 020: ixor
      // 021: dup
      // 022: dup_x1
      // 023: dup
      // 024: pop2
      // 025: ldc2_w -8041667005452780998
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast java/util/function/Predicate
      // 02e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 031: dup
      // 032: istore 7
      // 034: sipush 19611
      // 037: ldc2_w 2930922150958314559
      // 03a: lload 2
      // 03b: lxor
      // 03c: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: bipush 1
      // 042: dup
      // 043: pop2
      // 044: aload 4
      // 046: ifnull 11c
      // 049: if_icmpge 119
      // 04c: goto 059
      // 04f: ldc2_w -8039543386053773281
      // 052: lload 2
      // 053: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: aload 5
      // 05b: ldc2_w -8043140058988481867
      // 05e: lload 2
      // 05f: invokedynamic ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w -8038422165962391697
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06d: checkcast java/lang/Boolean
      // 070: ldc2_w -8039980294399916929
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 079: aload 4
      // 07b: ifnull 09d
      // 07e: goto 08b
      // 081: ldc2_w -8039543386053773281
      // 084: lload 2
      // 085: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: ifeq 0b6
      // 08e: goto 09b
      // 091: ldc2_w -8039543386053773281
      // 094: lload 2
      // 095: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: iload 7
      // 09d: bipush -1
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: aload 4
      // 0a3: ifnull 0ca
      // 0a6: if_icmpne 0b7
      // 0a9: goto 0b6
      // 0ac: ldc2_w -8039543386053773281
      // 0af: lload 2
      // 0b0: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: athrow
      // 0b6: return
      // 0b7: ldc2_w -8042275362752796136
      // 0ba: lload 2
      // 0bb: invokedynamic P (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w -8042134446037236709
      // 0c3: lload 2
      // 0c4: invokedynamic Æ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: dup
      // 0ca: istore 0
      // 0cb: bipush -1
      // 0cc: bipush 1
      // 0cd: dup
      // 0ce: pop2
      // 0cf: aload 4
      // 0d1: ifnull 114
      // 0d4: if_icmpne 0f5
      // 0d7: goto 0e4
      // 0da: ldc2_w -8039543386053773281
      // 0dd: lload 2
      // 0de: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: sipush 8085
      // 0e7: ldc2_w 7111027693487613744
      // 0ea: lload 2
      // 0eb: lxor
      // 0ec: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: bipush 1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: istore 0
      // 0f5: iload 7
      // 0f7: iload 0
      // 0f8: ldc2_w -8038895470000720469
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 101: iload 0
      // 102: sipush 4606
      // 105: ldc2_w 7893949608795269471
      // 108: lload 2
      // 109: lxor
      // 10a: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: bipush 1
      // 110: dup
      // 111: pop2
      // 112: iadd
      // 113: dup
      // 114: istore 6
      // 116: goto 11e
      // 119: iload 7
      // 11b: dup
      // 11c: istore 6
      // 11e: sipush 18502
      // 121: ldc2_w 3036083355390619878
      // 124: lload 2
      // 125: lxor
      // 126: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: bipush 1
      // 12c: dup
      // 12d: pop2
      // 12e: if_icmpge 147
      // 131: ldc2_w -8040183941668773429
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 13a: goto 150
      // 13d: ldc2_w -8039543386053773281
      // 140: lload 2
      // 141: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: ldc2_w -8039622500055346396
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 150: astore 0
      // 151: ldc2_w -8043278448764416119
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 15a: istore 8
      // 15c: aload 4
      // 15e: ifnull 29a
      // 161: aload 0
      // 162: ldc2_w -8040183941668773429
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 16b: if_acmpne 1c4
      // 16e: goto 17b
      // 171: ldc2_w -8039543386053773281
      // 174: lload 2
      // 175: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: iload 6
      // 17d: sipush 4606
      // 180: ldc2_w 7893949608795269471
      // 183: lload 2
      // 184: lxor
      // 185: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: isub
      // 18e: ldc2_w -8038485572457558279
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 197: ldc2_w -8043969791128890757
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a0: ldc2_w -8039228571173400946
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 1a9: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // 1ac: ldc2_w -8040604188903022796
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem ()V 1
      // 1b7: goto 1c4
      // 1ba: ldc2_w -8039543386053773281
      // 1bd: lload 2
      // 1be: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ldc2_w -8043969791128890757
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cd: ldc2_w -8039089044735225729
      // 1d0: lload 2
      // 1d1: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: checkcast org/rusherhack/client/api/accessors/world/IMixinClientLevel
      // 1d9: ldc2_w -8041273553320339559
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokeinterface org/rusherhack/client/api/accessors/world/IMixinClientLevel.invokeGetBlockStatePredictionHandler ()Lnet/minecraft/class_7202; 1
      // 1e4: dup
      // 1e5: ldc2_w -8041858344027612708
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual net/minecraft/class_7202.method_41937 ()Lnet/minecraft/class_7202;
      // 1ee: ldc2_w -8039061008136287924
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokevirtual net/minecraft/class_7202.method_41942 ()I
      // 1f7: istore 6
      // 1f9: ldc2_w -8040278659355329654
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: invokevirtual net/minecraft/class_7202.close ()V
      // 202: ldc2_w -8043969791128890757
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20b: ldc2_w -8042218438588892763
      // 20e: lload 2
      // 20f: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w -8043073228333116197
      // 217: lload 2
      // 218: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: new net/minecraft/class_2886
      // 220: dup
      // 221: aload 0
      // 222: iload 6
      // 224: ldc2_w -8042017911052945302
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: getstatic org/rusherhack/client/impl/ȿ.ѣ Lorg/rusherhack/client/impl/ȿ;
      // 22d: ldc2_w -8042636640772371669
      // 230: lload 2
      // 231: invokedynamic Å (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ldc2_w -8042017911052945302
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getstatic org/rusherhack/client/impl/ȿ.ѣ Lorg/rusherhack/client/impl/ȿ;
      // 23f: ldc2_w -8040898867557506534
      // 242: lload 2
      // 243: invokedynamic Å (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 24b: ldc2_w -8039694636377412204
      // 24e: lload 2
      // 24f: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w -8043969791128890757
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25d: ldc2_w -8042218438588892763
      // 260: lload 2
      // 261: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w -8043073228333116197
      // 269: lload 2
      // 26a: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: new net/minecraft/class_2846
      // 272: dup
      // 273: ldc2_w -8041327218614367624
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: getstatic net/minecraft/class_2846$class_2847.field_12974 Lnet/minecraft/class_2846$class_2847;
      // 27c: ldc2_w -8040237043089182431
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 285: ldc2_w -8040535855996624810
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 28e: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 291: ldc2_w -8039694636377412204
      // 294: lload 2
      // 295: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: iload 1
      // 29b: aload 4
      // 29d: ifnull 30e
      // 2a0: ifeq 30c
      // 2a3: goto 2b0
      // 2a6: ldc2_w -8039543386053773281
      // 2a9: lload 2
      // 2aa: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: ldc2_w -8043969791128890757
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b9: ldc2_w -8042218438588892763
      // 2bc: lload 2
      // 2bd: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: aload 0
      // 2c3: ldc2_w -8041409768508515085
      // 2c6: lload 2
      // 2c7: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: ldc2_w -8043969791128890757
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d5: ldc2_w -8039089044735225729
      // 2d8: lload 2
      // 2d9: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: ldc2_w -8043969791128890757
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e7: ldc2_w -8042218438588892763
      // 2ea: lload 2
      // 2eb: invokedynamic ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: bipush 3
      // 2f1: bipush 2
      // 2f2: ishr
      // 2f3: bipush 1
      // 2f4: dup
      // 2f5: pop2
      // 2f6: ldc2_w -8039810574466968546
      // 2f9: lload 2
      // 2fa: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: goto 30c
      // 302: ldc2_w -8039543386053773281
      // 305: lload 2
      // 306: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: athrow
      // 30c: iload 7
      // 30e: aload 4
      // 310: ifnull 37f
      // 313: sipush 4606
      // 316: ldc2_w 7893949608795269471
      // 319: lload 2
      // 31a: lxor
      // 31b: invokedynamic o (IJ)I bsm=org/rusherhack/client/impl/Module_474312.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: bipush 1
      // 321: dup
      // 322: pop2
      // 323: if_icmpge 354
      // 326: goto 333
      // 329: ldc2_w -8039543386053773281
      // 32c: lload 2
      // 32d: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: athrow
      // 333: iload 7
      // 335: ldc2_w -8043278448764416119
      // 338: lload 2
      // 339: pop2
      // 33a: pop2
      // 33b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 33e: ldc2_w -8038895470000720469
      // 341: lload 2
      // 342: pop2
      // 343: pop2
      // 344: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 347: goto 354
      // 34a: ldc2_w -8039543386053773281
      // 34d: lload 2
      // 34e: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: athrow
      // 354: iload 8
      // 356: ldc2_w -8038485572457558279
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 35f: aload 5
      // 361: ldc2_w -8039341702081352991
      // 364: lload 2
      // 365: invokedynamic ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ldc2_w -8038422165962391697
      // 36d: lload 2
      // 36e: pop2
      // 36f: pop2
      // 370: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 373: checkcast java/lang/Boolean
      // 376: ldc2_w -8039980294399916929
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 37f: ifeq 3af
      // 382: ldc2_w -8043969791128890757
      // 385: lload 2
      // 386: pop2
      // 387: pop2
      // 388: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 38b: ldc2_w -8039228571173400946
      // 38e: lload 2
      // 38f: pop2
      // 390: pop2
      // 391: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 394: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // 397: ldc2_w -8040604188903022796
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem ()V 1
      // 3a2: goto 3af
      // 3a5: ldc2_w -8039543386053773281
      // 3a8: lload 2
      // 3a9: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_474312.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: athrow
      // 3af: return
   }

   static {
      b();
      long var11 = a ^ 18525575611528L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[18];
      int var18 = 0;
      String var17 = "Ì\u0082d£à#íHã\u0018\u0090\u0005ä\u0019%¼\u0087Í\u0091¥¥ö`_É8Î91Â\u0081:çÌ\u0095\u0095\u0096\u001dnââ\u000f7\u0001oá©üól^éså$=±·C\u000f ý¨\u0015\u001c0QÅÝ-4b\u0010\u001dd¯QR\u0087(b²\u001dm\u0092qQ>nHeo\u0014\u000b\u008ew\u009eH£\u0014(xúxQ5~_v|\u0093Y!\u0016ý\u0003\u009bü!\u008c¦IÕÑáõ\u0002\u0000Ãx\u0005%\u0091\u0093Ù\u008fQjÏKa1Ã÷Á\u0086´`°..ÏÍ=6ý¶VäË\u008f\u008b@ä\u0086\u0007)Ã®O\u0001\u0091}£\u0010\u0087,Ì§\u009c\"vog(\u0004þ@B*ù9\u009c\u001bé¸Ð¾\u0082\u008c\u0004\u0099\u0002¬Éî) ù%hU\u0082Ôúf¬\u0007\u007f(@îÇÿªÈhHúÁéØ\u001e1ô7h¶YD»9ÉM\u0097?,Ø\u0001\u007fëÜaù[\u00982\u001beë\u0085·é\u009a@\u009b_\u000b«2ê`\u009c\u0095\r\u008bª½¾\u009e\u0090\u0096'\u0006¼t4ºæó£F°÷\u008f\u0080¼êc\u0094\u0018}R¶íí\bqòà0\u0090Mz_¿Ó\u008eÃ¾îeä z ¾¾h)\u001bÉô\u0094¯\u000bd;Â\u0083òÕ¬\u008f\u0097ÞËp\u0093ñ\u008e¤¡g\rÞ\u0098¦X\u008e\u0096\u0002\u001bM«O@0\t¤\u0084\u001d¤ß\u007f\u0005\u001c^\u008aE³Ò=x)xýÐ\u0092\u0019\u0096å\u0000Gl®«\u001a{\u008dw\u0094Íü¢ã±ôÈÍ\u008cî@+gø{X-\u0083ü\u0014\u007f\u0000\u0016\\Pðå\u0087üÿß\u001eÀ\u0015§ü\u009d~\u009aÏ\u0000Ö`»§\u0010û\u001a\u0010ÿ\u009b\r_F\u009d:\u000f<!Èb#\u0010§Ü/²Ä«q¦y£xM|\u0005¶â øö\u009b:K\u0010$\u0087Ð>\u0086\u0084x×á[Xs\u0085ü;Ö\u0002Ê\u008f:7¼R<æ¤\u0018\u000f9×¸ï\u0082tMÌ\u0012'1Y\u0092ÿ,(5\u0003ÑG5,\u0011 \r·Ú¦;8êñ\u001ckWTÊÔkÐ\u0015Ò\u0005|\u0087n%\u0007\u0000\"UR·¾bè`\u001c\u008918\u008fJXj¢_7z\u0013ÿ£ù\u0084'º½ÿ\u0098iÑÂë\u0093\u0086,?\u0017\u0080\u001e7s\u0004X\u0006\u0006\u0017ñ\u009fzß\u0097ò\f\u0013\u0087«Ë\u0013W\u001fÅ\u0083.9ä!Í'®\u0016»©ï\u001db\u009bÌpi\u000bbéômÐ£¶òt\u009e&\u001anWöÂ\\1\u009at\u0091\u0092\u0010ÙH\u0084vÈ\u008f\u0001¿þÂ\u008c\u001b8Ï[7\u0010RÄ\u0086ïñg°`\u0083¦6\u0005\u0080\u0012Âµ";
      int var19 = "Ì\u0082d£à#íHã\u0018\u0090\u0005ä\u0019%¼\u0087Í\u0091¥¥ö`_É8Î91Â\u0081:çÌ\u0095\u0095\u0096\u001dnââ\u000f7\u0001oá©üól^éså$=±·C\u000f ý¨\u0015\u001c0QÅÝ-4b\u0010\u001dd¯QR\u0087(b²\u001dm\u0092qQ>nHeo\u0014\u000b\u008ew\u009eH£\u0014(xúxQ5~_v|\u0093Y!\u0016ý\u0003\u009bü!\u008c¦IÕÑáõ\u0002\u0000Ãx\u0005%\u0091\u0093Ù\u008fQjÏKa1Ã÷Á\u0086´`°..ÏÍ=6ý¶VäË\u008f\u008b@ä\u0086\u0007)Ã®O\u0001\u0091}£\u0010\u0087,Ì§\u009c\"vog(\u0004þ@B*ù9\u009c\u001bé¸Ð¾\u0082\u008c\u0004\u0099\u0002¬Éî) ù%hU\u0082Ôúf¬\u0007\u007f(@îÇÿªÈhHúÁéØ\u001e1ô7h¶YD»9ÉM\u0097?,Ø\u0001\u007fëÜaù[\u00982\u001beë\u0085·é\u009a@\u009b_\u000b«2ê`\u009c\u0095\r\u008bª½¾\u009e\u0090\u0096'\u0006¼t4ºæó£F°÷\u008f\u0080¼êc\u0094\u0018}R¶íí\bqòà0\u0090Mz_¿Ó\u008eÃ¾îeä z ¾¾h)\u001bÉô\u0094¯\u000bd;Â\u0083òÕ¬\u008f\u0097ÞËp\u0093ñ\u008e¤¡g\rÞ\u0098¦X\u008e\u0096\u0002\u001bM«O@0\t¤\u0084\u001d¤ß\u007f\u0005\u001c^\u008aE³Ò=x)xýÐ\u0092\u0019\u0096å\u0000Gl®«\u001a{\u008dw\u0094Íü¢ã±ôÈÍ\u008cî@+gø{X-\u0083ü\u0014\u007f\u0000\u0016\\Pðå\u0087üÿß\u001eÀ\u0015§ü\u009d~\u009aÏ\u0000Ö`»§\u0010û\u001a\u0010ÿ\u009b\r_F\u009d:\u000f<!Èb#\u0010§Ü/²Ä«q¦y£xM|\u0005¶â øö\u009b:K\u0010$\u0087Ð>\u0086\u0084x×á[Xs\u0085ü;Ö\u0002Ê\u008f:7¼R<æ¤\u0018\u000f9×¸ï\u0082tMÌ\u0012'1Y\u0092ÿ,(5\u0003ÑG5,\u0011 \r·Ú¦;8êñ\u001ckWTÊÔkÐ\u0015Ò\u0005|\u0087n%\u0007\u0000\"UR·¾bè`\u001c\u008918\u008fJXj¢_7z\u0013ÿ£ù\u0084'º½ÿ\u0098iÑÂë\u0093\u0086,?\u0017\u0080\u001e7s\u0004X\u0006\u0006\u0017ñ\u009fzß\u0097ò\f\u0013\u0087«Ë\u0013W\u001fÅ\u0083.9ä!Í'®\u0016»©ï\u001db\u009bÌpi\u000bbéômÐ£¶òt\u009e&\u001anWöÂ\\1\u009at\u0091\u0092\u0010ÙH\u0084vÈ\u008f\u0001¿þÂ\u008c\u001b8Ï[7\u0010RÄ\u0086ïñg°`\u0083¦6\u0005\u0080\u0012Âµ"
         .length();
      char var16 = 'H';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[18];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "NÑ#G\r»\n`Q\u0004÷z_Ex\u0013ªz\u000fþ\u0010åsÎ\u0016uË\u0084\u008dæÆ\u0091";
                     int var5 = "NÑ#G\r»\n`Q\u0004÷z_Ex\u0013ªz\u000fþ\u0010åsÎ\u0016uË\u0084\u008dæÆ\u0091".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "u\u0095êÍ{Ê\\¿<¥¥ÈbûuC";
                                 var5 = "u\u0095êÍ{Ê\\¿<¥¥ÈbûuC".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u008b:ò\u0012\bm§ãK¹ÃG\u009cSVäW>\u009b±_\u007f\u007f\u0007\u0010kî¸Y\u0010Ã÷V(S?8].¦o";
                  var19 = "\u008b:ò\u0012\bm§ãK¹ÃG\u009cSVäW>\u009b±_\u007f\u007f\u0007\u0010kî¸Y\u0010Ã÷V(S?8].¦o".length();
                  var16 = 24;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5774;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_474312", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_474312" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26846;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_474312", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_474312" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 56;
               case 2 -> 43;
               case 3 -> 38;
               case 4 -> 34;
               case 5 -> 39;
               case 6 -> 42;
               case 7 -> 58;
               case 8 -> 17;
               case 9 -> 33;
               case 10 -> 48;
               case 11 -> 52;
               case 12 -> 27;
               case 13 -> 16;
               case 14 -> 10;
               case 15 -> 14;
               case 16 -> 49;
               case 17 -> 29;
               case 18 -> 4;
               case 19 -> 6;
               case 20 -> 26;
               case 21 -> 1;
               case 22 -> 45;
               case 23 -> 60;
               case 24 -> 36;
               case 25 -> 41;
               case 26 -> 12;
               case 27 -> 46;
               case 28 -> 19;
               case 29 -> 5;
               case 30 -> 59;
               case 31 -> 55;
               case 32 -> 20;
               case 33 -> 62;
               case 34 -> 32;
               case 35 -> 63;
               case 36 -> 57;
               case 37 -> 35;
               case 38 -> 51;
               case 39 -> 61;
               case 40 -> 21;
               case 41 -> 24;
               case 42 -> 9;
               case 43 -> 47;
               case 44 -> 23;
               case 45 -> 54;
               case 46 -> 0;
               case 47 -> 44;
               case 48 -> 8;
               case 49 -> 22;
               case 50 -> 15;
               case 51 -> 3;
               case 52 -> 30;
               case 53 -> 18;
               case 54 -> 25;
               case 55 -> 50;
               case 56 -> 31;
               case 57 -> 53;
               case 58 -> 28;
               case 59 -> 40;
               case 60 -> 7;
               case 61 -> 2;
               case 62 -> 11;
               default -> 37;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "d\\9\u0018``d\\.Dlo~\u0017.Zlzyfz\u0002;";
      j[1] = "\n\u001b\u0016\u007fcJ\n\u001b\u0001#oE\u0010P\u0001=oP\u0017!Pe=";
      j[2] = "&03X\u0015\r:*1\u0004\u000f\u0019*)z\u0015\u000b\u0011,, X\u0006\b l!\u0002\u000e\u0014:l\u001d\u0002\u0002\u0015\u001c6=\u001a\u0014";
      j[3] = "#@;`[\u001a#@,<W\u00159\u000b,\"W\u0000>z~y\u000fJ";
      j[4] = boolean.class;
      k[4] = "java/lang/Boolean";
      j[5] = "31\u0003`\u0018731\u0014<\u00148)z\u0014\"\u0014-.\u000bA}C";
      j[6] = "\u001dw\u001d7S.\u001dw\nk_!\u0007<\nu_4\u0000MX/\u000bp";
      j[7] = void.class;
      k[7] = "java/lang/Void";
      j[8] = "t\u001e\u0015_2\u0002h\u0004\u0017\u0003(\u0016x\u0007\\\u0012,\u001e~\u0002\u0006_)\u001ak\u0000\\ȃ";
      j[9] = "'_\u001a:\u001dY;E\u0018f\u0007M+FSw\u0000^-\u0003\u000eq\u001bX!C\u001a:-C'A\u0018u\u0001\u007f-Y\t}\u0001K";
      j[10] = "K_nz|[K_y&pTQ\u0014y8pAVe)e!";
      j[11] = "{\fo|M,g\u0016m W8w\u0015&1P+qP{7K-}\u0010o|l<`\na<X";
      j[12] = "dl\u00032\u0002$oc\u0012}c*dh\u0016'";
      j[13] = float.class;
      k[13] = "java/lang/Float";
      j[14] = "PLh\f,hLVjP6|\\U!A1oZ\u0010|G*iVPh\f\u0010hR\\jP\rxKJfL9";
      j[15] = "\u0015w%\f;Q\u001ex4C\\S\u000bs4\bg";
      j[16] = int.class;
      k[16] = "java/lang/Integer";
      j[17] = "\u0019\u00179\u0016'\u0016\u0012\u0018(YK\u0015\u001c\u001a*\u0016g";
      j[18] = double.class;
      k[18] = "java/lang/Double";
      j[19] = "T\r\u00049y=H\u0017\u0006ec)X\u0014Mtd:^Q\u0016cb$HQ7~f-I";
      j[20] = "\u0015m%x\u00001\tw'$\u001a%\u0019tl5\u001e-\u001fq6x\u001b)\nslΓ";
      j[21] = "'5\u0001zoP;/\u0003&uD+,H7qL-)\u0012ztH8+HƧ";
      j[22] = "/%QiX{/%F5Tt5nF+Ta2\u001f\u0014r\u0004";
      j[23] = "fb;k\u001cvzx97\u0006bj{r&\u0002jl~(k\u000fs`>)1\u0007oz>3'\u0004fjd/k>ohi97'mye(";
      j[24] = "&2s\u0013>d:(qO$p*+:^ x,.`\u0013%|9,:ō";
      j[25] = "\u001e$u\u001c\u001c\f7\u001di\u0006\u001eP-\ty\u0005UA*\u001a\u007f@\bG1\u001cs\u0000\u001c\f\u0016\rn\u001a\u0012L\"S";
      j[26] = "c7Zu\u001cg\u007f-X)\u0006so.\u00138\u0002{i+Iu\u000fbekH/\u0007~\u007fkm7\u000fki7h/\u0007~\u007f";
      j[27] = ":yP,I\u00001vAc!\u0000?yR";
      j[28] = "j7i\u00047Wv-kX-Cf. I)K`+z\u0004$RlkIF*@d)}";
      j[29] = "\fR\u001fD\u0006+\u0010H\u001d\u0018\u001c?\u0000KV\t\u00187\u0006N\fD\u0015.\n\u000e\u0019\t\u0017;\u0010S\u0017\u0018\u0007p\u0000L\u0011\u000f\u001a*Mi5\u0003\f7\rm\u0011\u0004\u0011=\u0011A\u001e\u001e";
      j[30] = "1qu0^E1qblRJ+:brR_,K3&\u0007\u001a{wm\u007f@_\u0000&9*\u0004";
      j[31] = "=]\u001amY@!G\u00181CT1DS G\\7A\tmJE;\u0001\b7BY!\u00014-]P<[\u00121R`&F\u00110";
      j[32] = "gYf\u001dt\u0002gYqAx\r}\u0012q_x\u0018zc#\u0001/S";
      j[33] = "i\u00130d\u000bMu\t28\u0011Ye\ny)\u0015Qc\u000f#d\u0018HoO6)\u001a]u\u001288\n\u0016q\u000e%&\u001d\u0016O,>2\u0010VE\r>/\u0017LJ\u0004!/\u0015";
      j[34] = "\u000ftmS\u0007\u0011\u000ftz\u000f\u000b\u001e\u0015?z\u0011\u000b\u000b\u0012N.OZJ";
      j[35] = ",Aa(\u007fo,Avts`6\nvjsu1{$>\"4";
      j[36] = "\u0014'dG]D\u0014's\u001bQK\u000els\u0005Q^\t\u001d!^\t\u001f";
      j[37] = "Zt\u0017Q0\u0016Zt\u0000\r<\u0019@?\u0000\u0013<\fGNULe";
      j[38] = "U\u0012``\u001f\u0005I\bb<\u0005\u0011Y\u000b)-\u0001\u0019_\u000es`\u0004\u001dJ\f)ɱ";
      j[39] = "l\u000f]zw\u0012l\u000fJ&{\u001dvDJ8{\bq5\u0018m)L";
      j[40] = "7\bTr<77\bC.08-CC00-*2\u0011oag";
      j[41] = "~7\u007fI`\u0016~7h\u0015l\u0019d|h\u000bl\fc\r=T9";
      j[42] = "\u0004-S8\u001bz\u0004-Dd\u0017u\u001efDz\u0017`\u0019\u0017\u0015#O%";
      j[43] = "hc\t\u001ejNhc\u001eBfAr(\u001e\\fTuYO\u00032\u0017";
      j[44] = "xjp0_JdprlE^ts9}AVrvc0LO~6v}NZdkxl^\u0011tt~{CK9QZwUVyUbrYVGtvgHMPyz{`Ps}";
      j[45] = "gV\u0000\u0018Q8gV\u0017D]7}\u001d\u0017Z]\"zlF\u0005\u000fi";
      j[46] = "]- dfsC%:+.sY/\"l'h\u0019\u001c$`,oT-\"`";
      j[47] = "\u0013A<~3d\u000f[>\")p\u001fXu3-x\u0019]/~ķ";
      j[48] = "^},d$DBg.8>PRde)9CT!>>?]B!\u001b+?C";
      j[49] = "\b\u001bY}\u0010\u0001\u0003\u0014H2m\u0019\u0010\u0013A{";
      j[50] = "kr\u0001ti\u0011BK\u001dnkMX_\rm \\_L\u000b(}ZDJ\u0007hi\u0011c[\u001argQW\u0005";
      j[51] = "rlFWeBnvD\u000b\u007fV~u\u000f\u001a{^xpUWvGt0G\u001cvChlDWzXykM\u001c9zrzT\u0015rt|jD\u001exEd";
      j[52] = "@L`N1}\\Vb\u0012+iLU)\u0003/aJPsN\"xF\u0010a\u0005\"|ZLbN.gKKk\u0005mE@Zr\f&";
      j[53] = "\u00195Bld\u00070\f^vf[*\u0018Nu-J-\u000bH0pL6\rDpd\u0007\u0011\u001cYjjG%B";
      j[54] = "E\u00127a\u0016AY\b5=\fUI\u000b~,\b]O\u000e$a\u0005DCN%;\rXYN?-\u000eQI\u0014#a7WX\u000f<#\u0006UX";
      j[55] = "J\u0003\u0010\u001f$*\u0000DI\u0001CϦ:\u0002D\u001f#8CV\u0013\u0019y[\u0000J\u0013\u001az4\u000bHDFC";
      j[56] = "n\u0017u?\u0005B0\t'\u0002\u001cV(\u001b}n.\u0002dD+2yG>\u0007`~\u001cB0\u0019\u001a";
      j[57] = "c/S~~9crT}N#x\"H\u001e*?{00/!a7$V%/5wKZ*whh-P$#(\u0007v^?1bd;R7/X";
      j[58] = "^2VV\u001f+[.M\f\u007f:\r#k\u0013\u0015\b\f3L\u000f\u0019<\u001aO\tV\u0005=Xt@^\u000f.\u0000O\r\u0000\u0005,[,@\f\r2a";
      j[59] = "9\u000f\u001e\u0005BwmX\u0018_!kn\u001c\u001b\u0002MY<QG_!4qX\u001b\\N?s\u000fGe";
      j[60] = ".\u0016\u001c)\t>8\rH08\u001a\u001b9?\u001cu\u0019\u0000g\u0000(V/m\u0006\u00163\u00026";
      j[61] = "\u0007%8\u000f\u0013U\u00164\"C|U\u0007?>R;En1,\u0006LD\b;\"R\f+\u0007%8\u000f\u0013U\u00164\"C|";
      j[62] = "\u001a@\u00027.\t\u001f\\\u0019mN\u001eHA:f*\fH=Tir\u001b^[T\u007f-\u0000%";
      j[63] = "\u001crYr&\u0001\u001c/^q\u0016\u001b\u0015jz.j\n\u0011la-q\u001cx|Up&\u000f\u001ev[$f`Ex@6,\u0003\btH(\u0016";
      j[64] = "\u0007ar\u007fK[Y\u007f BROAmz.`\u0018\u0001='r7\u0018O5}{X\u0013Mb!B";
      j[65] = "\u000bOf1e_UQ4\f|KMCn`N\u001d\u000f\u001f43\u0019\u0017^\u001b7~zT\u0001\u001ae\f$HK\\3oiDCB\t";
      j[66] = "U\u000e\u0005\bQ,\u0014\u0011UC!:\n\u0012]\u0015vmTA\u0000y\u001a1\u000f\u000fKGP-\u0012\u0004";
      j[67] = "\t\u0003\re=kTC\u0006=Qƿ7\u0002\t?16\u000f^\u0013>i";
      j[68] = "lKgI09-T7\u0002@/3W?T\u0017xl\nd89(iY$B/0mG";
      j[69] = "\u0001<4F,e\\|?\u001e@ҭ?2)\u000f8k\u000em7\u0003p";
      j[70] = "p\rvD+\u0004-M}\u001cG\u001bN\fr\u001e'YvPh\u001f\u007f";
      j[71] = "(#]Tb$.!BX\u001e{#&[\u000erIrc\nU$\u001e$5\u0002Yqx.;V\u0019\u001e";
      j[72] = "O#\u0016xL9D \u001ba|/B5\u001co\u0015#{;\u001c\u007f\u0011E\u001f @bE*\u0014\"\u0017>|";
      j[73] = "1iG\u0013\u0016`4gYi\u0004d gW>S>p:;\u0002\u00124}~B\u0011Tx0";
      j[74] = "E\u007f\u001d.9[\u0011(\u001btZG\u0012l\u0018)6u@!CvZX\u0010jI>:^\u0011a\u0006N!I\u0004|\u001f~9HOwx$5\u001bO\u007f\u001e.;O\u000f\u0010E  ]Es\b,(C\u007f";
      j[75] = "1Y#|\u001ejl\u0019($rǼ\u000f\n|$Ow1\u00177x\u001f";
      j[76] = "8E\u001a[{J;ED@CW.KEL/e~\r\u001a\u001b|2?\t[Q;V H@QC\u000f-MZ\u0011 B!ED+";
      j[77] = "8\u000b\u000b\u001f\u0006^%@WO{\u001c5P\bY#\t/@\u0006N{\n;\u0002[M\u001d\u00005V\u001b\"A\u0012l[RMJ\u0010;\u0007k";
      j[78] = "\u000eh:N_$S(1\u00163-09:\u0016I$\\%8\u0006\fD^85\fS(B:%I3";
      j[79] = "],\u0001%\u001fTQb\r3bXY\u007f\n85\u000b\b+VT\u0007\bWc\u00136\u000bF[u";
      j[80] = "\u0012 h9Y\u0019\to0h8\u001e\u000f?=hoIWjb?8\f\u001ccdeQ\u0017S;5";
      j[81] = "_{}XF\u0012Iue\u0006}HDw~\u000b\u0010dDrd\u0012\u0010iKrB\u0005\u001bUi`c\u0012\u001cDNHe\u0005\u0018)\u001fgc\u0017GJRkk\t}";
      j[82] = "BOU\t\u007f!\u001cQ\u00074f5\u0004C]XTf@\u0018\u0002497\u001dCYMm`\u001b\u0019:";
      j[83] = "?v\fO\u0018\u00154u\u0001V(\u0017<c\u001fXo\u0007U=\u0010\rHP:6\u0012Z\u0014i?v\fO\u0018\u00154u\u0001V(";
      j[84] = "q\u0014f#L1>\u0006|,03n\u0016b!gd7J6u0#`\u001bh1\\lr\u0001g";
      j[85] = "vk\u00181o\npi\u0007=\u0013[tu\u0005a\u0013\r~h\u00016p@r`\u001f\f";
      j[86] = "_S)W=\u0000\u0002\u0013\"\u000fQϔaRy\u0000i\f\u0001\u000f9\u000b1";
      j[87] = "\u0011QF\u001e2s\u001d\u001fJ\bO\u007f\u0015\u0002M\u0003\u0018,DW\u0019o*/\u001b\u001eT\r&a\u0017\b";
      j[88] = "\u0015\u0005\u0003(*q\u0007\u0005QxE \u001dN\u0017(?\"z\u000e\u001ay%w\u0015\u0005\u0018.yN";
      j[89] = " \u0002el{[}Bn4\u0017Ǜ\u001e\u0003a6w\u0006&_{7/";
      j[90] = "k?-\u000fNN#?=\u0014#L\u007f!\u0015\u0014JR\u007f'\u0015\u0011_Hr]|\u001f\u001b\u001d`>?@\u001aO\u0012";
      j[91] = "{Rm2Mx&\u0012fj!ǖESihA%}\u000fsi\u0019";
      j[92] = "n\u0016u3^\tn@-,a[hJ\u007f4?\\hP{HPZ4\u0013d+\u0013\u00055A\u0016";
      j[93] = "!*Qa%x}0P9\u0018;r=s`t,r'3;jx\u007fx\\0h/#A\rjz \"yQp{x\u001f";
      j[94] = "X-=3;p\u0005m6kWăf,9i7-^p#ho";
      j[95] = ".(\u0017\n\u00169<(EZyf(b<\u0004\u0003g3~\u001a\u001f\u0010b\u0000\u007f\u0004\u001e\u0005\u0006{kD\u0003@ipi\u0013_y";
      j[96] = "g\u00162B\u0018ygK5A(vb\u0014=8Tufr.\u0010Eb2C \u0007Bi\u0003H#AH!lC!\u0016\u0014\u00189\u0000i\u0019\u0011w2\u0002>E(rlKa\u0016Nxb\u001f!y";
      j[97] = "pw8R\u00138ao9P+p\u0000o>V\u0012f?~|SV\\q!z\u0014\u0011c`c\u007fP+";
      j[98] = "\u0000~\u0003C~\u001b\u0005v\u001d]\u001b\u0001BC\u001f^w\r_ce\u0005t\u0005Y|\u001cQ#\u0003\u0003\u001f_M#\u0000\u0000pTOt\\9";
      j[99] = "Uh\u00027A\u001d\u001ft\u001f<3F\u0003q\u0006 _tT=Wx3\u001f\u0002tW?U\u001b\u0011w\u001bG\u000eM\u0014r\\$CA\u001clf";
      j[100] = "\u001f\r!K:d\u0005N)\u0013\u0002:\u001d\u001du\u0016UmFA.F\u00027\u0001@ B2-BHx";
      j[101] = "yW\u0010\u0006\u001c-'IB;\u00059?[\u0018W7ir\nO;\u0005j,J\u0002Y\t$ \\\u007f\u0001\u000f1#X\u0006UX7y;";
      j[102] = "$#WTu\fyc\\\f\u0019Ȃ\u001a\"S\u000eyQ\"~I\u000f!";
      j[103] = "\fu1TK5\u000blzVq8\fk,[\u001c\u0016\u0007i\u0001\\\u00162\tN7Q\r42o&T\u00102\u0016t,^10\fy/U\u000bY\fl-\u0005\rc\nn2\tq";
      j[104] = "h?vu::) &>J,7#.h\u001d{itv\u0004p.9s6}.0k";
      j[105] = " \u001f'd\u001c\u0016?\u0007z7g\u0007&\b#20Y~[}^\u001f\u00067\u0014$'\u0017T:]";
      j[106] = "JtN7\"1\u00174EoNƳtqS7.h\u001bzQ`rQI%[pt2\u0004)SnN";
      j[107] = "5xP\u001d\u001e\n5%W\u001e.\u00050z_gR\u00064\\TZD\u0002+\u001cKI^\u001a2eC\u001bSSQv\\\u001f\u001e\u00047|RK^k";
      j[108] = "}>t\u0014\b\u001cl/nXg\u0003r<QM\u0003\u001fy@eK^R{&oE\n\u0012\u0014";
      j[109] = "\u001cp)SG\u0003Tp9H*Ѕek+LU\u0003\b#+\\N";
      j[110] = "\u000bS9\u001ayFV\u0015p\u000ed:H\u0006f\u0012~F_\u0011R\u001eyFS\rf\b\u0005\u0003\n\u0011gJ>J\u0002\u001bt\u0012\u0005\u0007\\\u0011vIfJP\u0019hs";
      j[111] = "\u001aJO\u000e|%\u001cHP\u0002\u0000z\u0011OITlH@\n\u0018\b?\u001f\u001aJO\u000e|%\u001cHP\u0002\u0000";
      j[112] = "xQo\u0016}\u0019&O=+d\r>]gGV^{\u0004=+;\u0012z]9D0\u0010-\u0001\u0000";
      j[113] = "\u000e\u0007;n`\u000eSG06\fՕ0\t&'t\u0000\u0001V8+<";
      j[114] = "Fe\u0000boL\u000ee\u0010y\u0002NR{8ykPR}1t}!\u000ehX#pBM7Yq\u0002";
      j[115] = "n?0/>c0!b\u0012'w(38~\u0015'kif\u0012xhl3f}sj;o_";
      j[116] = "sg\u0012:4_.'\u0019bXÃMi\u000fs Q|6\u0011\u007fh";
      j[117] = "5nQ\u0000\u001bR(%\rPf\u00164%\\AfQ7$N\u0007\u0005\u001c;,P=";
      j[118] = "3<(\u001evY$\"8EJʡ_ i^!\u0013530\u00141";
      j[119] = "g_mpQKc\u0014>x\u000fzre$\"\u0015CdZ5`\u0010\u0007^\u0014jfW@a\u0005(c\u0013z";
      j[120] = "B\u0011TH\f*BG\fW3hINJ^tx \u001bX\u000b\rdCX\u0007\n_\u0016B\u0011TH\f*BG\fW3";
      j[121] = "\u001f\u0001\u001e\b\u0018\t\fXT\u0018cˍq\u000b\u0016[\u0003Z\u001e\u0000\u0014\f_c";
      j[122] = "Pnj\u001a8B\u000ep8'!V\u0016bbK\u0013\u0000T>8\u001aD\n\u0005:;U'IZ;i'";
      j[123] = "Y<Et2+YaBw\u0002%P$}\"f'V$K#B-A2O5Y.Z$&%ms\r7@/c'MX";
      j[124] = "\u007fSp[!\u0000!M\"f3\u0018([s1fHy\u0003\u001f\u001d/F5\u0007g\u001e/\u0018.";
      j[125] = ",Ul\u001d]Wq\u0015gE1ԍ\u0012ThGQ\n*\brF\t";
      j[126] = "Yc3RE4Uv0\u0019\u007fÂ6 5S\u00110\ri=Y\u0002h6";
      j[127] = "_\u0014:DZHD\b\u007f\u00118\u0016S\u0006CM@\u0004Bzm\u001aS\u0010QE\u007f\u001a\u0001@>";
      j[128] = "U^\rGZ\f\b\u001e\u0006\u001f6ӳk_\t\u001dVQS\u0003\u0013\u001c\u000e";
      j[129] = "R\u000fE<y?L\bE(A'[m\u001e6}3@\u0015_)-x";
      j[130] = "\n\u0010G8[#P\u0001G;:9\u0004\u0007q U\"\u00150O Q!%\u0016O(KB\u0003\u0014\u0012qU$\t\u001aF1:\u007f\u0007\u0001T{Y2\u000b\tJA";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(877704314581762L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(877704314581762L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(877704314581762L, 0L);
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
         if (var8 != 235 && var8 != 163 && var8 != 'P' && var8 != 'k') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_474312" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
