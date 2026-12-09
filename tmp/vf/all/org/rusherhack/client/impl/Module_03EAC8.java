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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_03EAC8 extends ToggleableModule {
   private final BooleanSetting ď;
   private final BooleanSetting ґ;
   private final BooleanSetting Ҳ;
   private class_1297 ʷ;
   private final BooleanSetting İ;
   private final EnumSetting<Enum_7274E1> ƕ;
   private final BooleanSetting Ё;
   private final BooleanSetting ĉ;
   private final Timer µ;
   private final NumberSetting<Integer> Ը;
   private final NumberSetting<Float> њ;
   private final EnumSetting<Enum_516789> Œ;
   private final NumberSetting<Float> ʩ;
   public static Module_03EAC8 ϫ;
   private final BooleanSetting җ;
   private final BooleanSetting Խ;
   private final Setting_68FECE ҧ;
   private final EnumSetting<Enum_907918> Ѝ;
   private final NumberSetting<Float> ϔ;
   private final BooleanSetting ț;
   private final BooleanSetting Ȏ;
   private static final long a = C_D10D50.a(7530361826671847743L, -374230944855534008L, MethodHandles.lookup().lookupClass()).a(52209336775890L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[176];
   private static final String[] k = new String[176];

   public Module_03EAC8() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 32234625320172
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: dup
      // 00a: dup2
      // 00b: sipush 2518
      // 00e: ldc2_w 1266389865863237673
      // 011: lload 1
      // 012: lxor
      // 013: pop2
      // 014: pop
      // 015: ldc "NM}Y"
      // 017: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 01a: sipush 13824
      // 01d: ldc2_w 2359789280229945326
      // 020: lload 1
      // 021: lxor
      // 022: pop2
      // 023: pop
      // 024: ldc "Automatically attack entities nearby"
      // 026: ldc2_w -7061938946630971155
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.COMBAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02f: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 032: new org/rusherhack/core/setting/NumberSetting
      // 035: aload 0
      // 036: dup_x2
      // 037: dup
      // 038: pop2
      // 039: dup
      // 03a: sipush 15843
      // 03d: ldc2_w 7838000301011198991
      // 040: lload 1
      // 041: lxor
      // 042: pop2
      // 043: pop
      // 044: ldc "<enc:5406ce9f>"
      // 046: ldc2_w -7062018841110001994
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/lang/String
      // 04f: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 052: ldc 3.0
      // 054: ldc2_w -7064874064550762223
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 05d: fconst_0
      // 05e: ldc2_w -7064874064550762223
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 067: ldc 6.0
      // 069: ldc2_w -7064874064550762223
      // 06c: lload 1
      // 06d: pop2
      // 06e: pop2
      // 06f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 072: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 075: putfield org/rusherhack/client/impl/Module_03EAC8.ʩ Lorg/rusherhack/core/setting/NumberSetting;
      // 078: new org/rusherhack/core/setting/BooleanSetting
      // 07b: aload 0
      // 07c: dup
      // 07d: pop2
      // 07e: dup
      // 07f: sipush 10919
      // 082: ldc2_w 1331845717036856154
      // 085: lload 1
      // 086: lxor
      // 087: pop2
      // 088: pop
      // 089: ldc "HitDelay"
      // 08b: ldc2_w -7063695521812800318
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/String
      // 094: bipush 5
      // 095: bipush 2
      // 096: ishr
      // 097: dup
      // 098: dup
      // 099: pop2
      // 09a: ldc2_w -7063255873735934780
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a6: putfield org/rusherhack/client/impl/Module_03EAC8.İ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a9: new org/rusherhack/core/setting/EnumSetting
      // 0ac: aload 0
      // 0ad: dup
      // 0ae: pop2
      // 0af: dup
      // 0b0: sipush 21009
      // 0b3: ldc2_w 6058993616627534837
      // 0b6: lload 1
      // 0b7: lxor
      // 0b8: pop2
      // 0b9: pop
      // 0ba: ldc "<enc:997a59f>"
      // 0bc: ldc2_w -7062018841110001994
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0c8: ldc2_w -7078115123344853236
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/impl/Enum_907918.MULTIPLIER Lorg/rusherhack/client/impl/Enum_907918;
      // 0d1: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0d4: putfield org/rusherhack/client/impl/Module_03EAC8.Ѝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0d7: new org/rusherhack/core/setting/NumberSetting
      // 0da: aload 0
      // 0db: dup
      // 0dc: pop2
      // 0dd: dup
      // 0de: sipush 29254
      // 0e1: ldc2_w 4562869373097225144
      // 0e4: lload 1
      // 0e5: lxor
      // 0e6: pop2
      // 0e7: pop
      // 0e8: ldc "Multiplier"
      // 0ea: ldc2_w -7063695521812800318
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/lang/String
      // 0f3: fconst_1
      // 0f4: ldc2_w -7064874064550762223
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fd: fconst_0
      // 0fe: ldc2_w -7064874064550762223
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 107: fconst_1
      // 108: ldc2_w -7064874064550762223
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 111: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 114: ldc2_w 0.1
      // 117: ldc2_w -7063141066973885290
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 120: aload 0
      // 121: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_03EAC8;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_03EAC8.lambda$new$0 ()Z, ()Z ]
      // 126: ldc2_w -7063443543075623347
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/util/function/BooleanSupplier
      // 12f: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 132: putfield org/rusherhack/client/impl/Module_03EAC8.њ Lorg/rusherhack/core/setting/NumberSetting;
      // 135: new org/rusherhack/core/setting/NumberSetting
      // 138: aload 0
      // 139: dup
      // 13a: pop2
      // 13b: dup
      // 13c: sipush 29251
      // 13f: ldc2_w 7163835829150428069
      // 142: lload 1
      // 143: lxor
      // 144: pop2
      // 145: pop
      // 146: ldc "<enc:40c0937f>"
      // 148: ldc2_w -7062018841110001994
      // 14b: lload 1
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast java/lang/String
      // 151: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 154: bipush 3
      // 155: bipush 1
      // 156: ishr
      // 157: dup
      // 158: dup
      // 159: pop2
      // 15a: ldc2_w -7066058106963653143
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 163: bipush 3
      // 164: bipush 3
      // 165: ixor
      // 166: bipush 1
      // 167: dup
      // 168: pop2
      // 169: ldc2_w -7066058106963653143
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 172: sipush 6380
      // 175: ldc2_w 8858400641624250412
      // 178: lload 1
      // 179: lxor
      // 17a: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: bipush 1
      // 180: dup
      // 181: pop2
      // 182: ldc2_w -7066058106963653143
      // 185: lload 1
      // 186: pop2
      // 187: pop2
      // 188: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 18b: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 18e: aload 0
      // 18f: dup_x1
      // 190: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_03EAC8;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_03EAC8.lambda$new$1 ()Z, ()Z ]
      // 195: ldc2_w -7063443543075623347
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast java/util/function/BooleanSupplier
      // 19e: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 1a1: putfield org/rusherhack/client/impl/Module_03EAC8.Ը Lorg/rusherhack/core/setting/NumberSetting;
      // 1a4: aconst_null
      // 1a5: aload 0
      // 1a6: dup_x1
      // 1a7: dup_x2
      // 1a8: aload 0
      // 1a9: dup
      // 1aa: dup_x1
      // 1ab: dup2
      // 1ac: dup2
      // 1ad: dup2
      // 1ae: dup2
      // 1af: new org/rusherhack/core/setting/BooleanSetting
      // 1b2: aload 0
      // 1b3: dup_x1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: dup
      // 1b7: sipush 25861
      // 1ba: ldc2_w 3519747840602848484
      // 1bd: lload 1
      // 1be: lxor
      // 1bf: pop2
      // 1c0: pop
      // 1c1: ldc "TPS Sync"
      // 1c3: ldc2_w -7063695521812800318
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast java/lang/String
      // 1cc: sipush 9937
      // 1cf: ldc2_w 4777209350029705018
      // 1d2: lload 1
      // 1d3: lxor
      // 1d4: pop2
      // 1d5: pop
      // 1d6: ldc "<enc:157e14f2>"
      // 1d8: ldc2_w -7062018841110001994
      // 1db: lload 1
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast java/lang/String
      // 1e1: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 1e4: bipush 5
      // 1e5: bipush 3
      // 1e6: ishr
      // 1e7: bipush 1
      // 1e8: dup
      // 1e9: pop2
      // 1ea: ldc2_w -7063255873735934780
      // 1ed: lload 1
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1f3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1f6: putfield org/rusherhack/client/impl/Module_03EAC8.җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f9: new org/rusherhack/core/setting/BooleanSetting
      // 1fc: aload 0
      // 1fd: dup_x2
      // 1fe: dup
      // 1ff: pop2
      // 200: dup
      // 201: sipush 5031
      // 204: ldc2_w 5603242122483092036
      // 207: lload 1
      // 208: lxor
      // 209: pop2
      // 20a: pop
      // 20b: ldc_w "AutoBlock"
      // 20e: ldc2_w -7063695521812800318
      // 211: lload 1
      // 212: pop2
      // 213: pop2
      // 214: checkcast java/lang/String
      // 217: sipush 16837
      // 21a: ldc2_w 4239354211167868970
      // 21d: lload 1
      // 21e: lxor
      // 21f: pop2
      // 220: pop
      // 221: ldc_w "<enc:7589cfc4>"
      // 224: ldc2_w -7062018841110001994
      // 227: lload 1
      // 228: pop2
      // 229: pop2
      // 22a: checkcast java/lang/String
      // 22d: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 230: bipush 3
      // 231: bipush 5
      // 232: iand
      // 233: dup
      // 234: dup
      // 235: pop2
      // 236: ldc2_w -7063255873735934780
      // 239: lload 1
      // 23a: pop2
      // 23b: pop2
      // 23c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 23f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 242: putfield org/rusherhack/client/impl/Module_03EAC8.Ё Lorg/rusherhack/core/setting/BooleanSetting;
      // 245: new org/rusherhack/core/setting/BooleanSetting
      // 248: aload 0
      // 249: dup
      // 24a: pop2
      // 24b: dup
      // 24c: sipush 7050
      // 24f: ldc2_w 616770792877408874
      // 252: lload 1
      // 253: lxor
      // 254: pop2
      // 255: pop
      // 256: ldc_w "KeepSprint"
      // 259: ldc2_w -7063695521812800318
      // 25c: lload 1
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast java/lang/String
      // 262: sipush 6890
      // 265: ldc2_w 946406904108827411
      // 268: lload 1
      // 269: lxor
      // 26a: pop2
      // 26b: pop
      // 26c: ldc_w "<enc:3e5a40e7>"
      // 26f: ldc2_w -7062018841110001994
      // 272: lload 1
      // 273: pop2
      // 274: pop2
      // 275: checkcast java/lang/String
      // 278: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 27b: bipush 4
      // 27c: bipush 5
      // 27d: ixor
      // 27e: dup
      // 27f: dup
      // 280: pop2
      // 281: ldc2_w -7063255873735934780
      // 284: lload 1
      // 285: pop2
      // 286: pop2
      // 287: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 28a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 28d: putfield org/rusherhack/client/impl/Module_03EAC8.ď Lorg/rusherhack/core/setting/BooleanSetting;
      // 290: new org/rusherhack/core/setting/BooleanSetting
      // 293: aload 0
      // 294: dup
      // 295: pop2
      // 296: dup
      // 297: sipush 5557
      // 29a: ldc2_w 3547196109348031570
      // 29d: lload 1
      // 29e: lxor
      // 29f: pop2
      // 2a0: pop
      // 2a1: ldc_w "WeaponCheck"
      // 2a4: ldc2_w -7063695521812800318
      // 2a7: lload 1
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast java/lang/String
      // 2ad: sipush 27720
      // 2b0: ldc2_w 4314409038127281578
      // 2b3: lload 1
      // 2b4: lxor
      // 2b5: pop2
      // 2b6: pop
      // 2b7: ldc_w "<enc:3c9788c>"
      // 2ba: ldc2_w -7062018841110001994
      // 2bd: lload 1
      // 2be: pop2
      // 2bf: pop2
      // 2c0: checkcast java/lang/String
      // 2c3: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 2c6: bipush 2
      // 2c7: bipush 5
      // 2c8: iand
      // 2c9: bipush 1
      // 2ca: dup
      // 2cb: pop2
      // 2cc: ldc2_w -7063255873735934780
      // 2cf: lload 1
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2d5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2d8: putfield org/rusherhack/client/impl/Module_03EAC8.ґ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2db: new org/rusherhack/core/setting/BooleanSetting
      // 2de: aload 0
      // 2df: dup
      // 2e0: pop2
      // 2e1: dup
      // 2e2: sipush 430
      // 2e5: ldc2_w 2808073117003995207
      // 2e8: lload 1
      // 2e9: lxor
      // 2ea: pop2
      // 2eb: pop
      // 2ec: ldc_w "Rotate"
      // 2ef: ldc2_w -7063695521812800318
      // 2f2: lload 1
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: checkcast java/lang/String
      // 2f8: bipush 4
      // 2f9: bipush 5
      // 2fa: ixor
      // 2fb: dup
      // 2fc: dup
      // 2fd: pop2
      // 2fe: ldc2_w -7063255873735934780
      // 301: lload 1
      // 302: pop2
      // 303: pop2
      // 304: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 307: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 30a: putfield org/rusherhack/client/impl/Module_03EAC8.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 30d: new org/rusherhack/core/setting/NumberSetting
      // 310: aload 0
      // 311: dup
      // 312: pop2
      // 313: dup
      // 314: sipush 5969
      // 317: ldc2_w 2161575728538144425
      // 31a: lload 1
      // 31b: lxor
      // 31c: pop2
      // 31d: pop
      // 31e: ldc_w "<enc:4c2ff77>"
      // 321: ldc2_w -7062018841110001994
      // 324: lload 1
      // 325: pop2
      // 326: pop2
      // 327: checkcast java/lang/String
      // 32a: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 32d: ldc_w 180.0
      // 330: ldc2_w -7064874064550762223
      // 333: lload 1
      // 334: pop2
      // 335: pop2
      // 336: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 339: ldc_w 20.0
      // 33c: ldc2_w -7064874064550762223
      // 33f: lload 1
      // 340: pop2
      // 341: pop2
      // 342: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 345: ldc_w 180.0
      // 348: ldc2_w -7064874064550762223
      // 34b: lload 1
      // 34c: pop2
      // 34d: pop2
      // 34e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 351: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 354: dconst_1
      // 355: ldc2_w -7063141066973885290
      // 358: lload 1
      // 359: pop2
      // 35a: pop2
      // 35b: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 35e: putfield org/rusherhack/client/impl/Module_03EAC8.ϔ Lorg/rusherhack/core/setting/NumberSetting;
      // 361: new org/rusherhack/core/setting/EnumSetting
      // 364: aload 0
      // 365: dup
      // 366: pop2
      // 367: dup
      // 368: sipush 19964
      // 36b: ldc2_w 8764599431068029959
      // 36e: lload 1
      // 36f: lxor
      // 370: pop2
      // 371: pop
      // 372: ldc_w "Timing"
      // 375: ldc2_w -7063695521812800318
      // 378: lload 1
      // 379: pop2
      // 37a: pop2
      // 37b: checkcast java/lang/String
      // 37e: sipush 16805
      // 381: ldc2_w 6666046989360928832
      // 384: lload 1
      // 385: lxor
      // 386: pop2
      // 387: pop
      // 388: ldc_w "<enc:5fac8f7e>"
      // 38b: ldc2_w -7062018841110001994
      // 38e: lload 1
      // 38f: pop2
      // 390: pop2
      // 391: checkcast java/lang/String
      // 394: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 397: ldc2_w -7075214726045490770
      // 39a: lload 1
      // 39b: pop2
      // 39c: pop2
      // 39d: getstatic org/rusherhack/client/impl/Enum_7274E1.VANILLA Lorg/rusherhack/client/impl/Enum_7274E1;
      // 3a0: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Enum;)V
      // 3a3: putfield org/rusherhack/client/impl/Module_03EAC8.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 3a6: new org/rusherhack/core/setting/BooleanSetting
      // 3a9: aload 0
      // 3aa: dup
      // 3ab: pop2
      // 3ac: dup
      // 3ad: sipush 1683
      // 3b0: ldc2_w 4280287152921599855
      // 3b3: lload 1
      // 3b4: lxor
      // 3b5: pop2
      // 3b6: pop
      // 3b7: ldc_w "ArmorStands"
      // 3ba: ldc2_w -7063695521812800318
      // 3bd: lload 1
      // 3be: pop2
      // 3bf: pop2
      // 3c0: checkcast java/lang/String
      // 3c3: bipush 3
      // 3c4: bipush 2
      // 3c5: ishr
      // 3c6: bipush 1
      // 3c7: dup
      // 3c8: pop2
      // 3c9: ldc2_w -7063255873735934780
      // 3cc: lload 1
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3d2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 3d5: putfield org/rusherhack/client/impl/Module_03EAC8.Խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d8: new org/rusherhack/client/impl/C_72A448
      // 3db: aload 0
      // 3dc: dup
      // 3dd: pop2
      // 3de: dup
      // 3df: aload 0
      // 3e0: invokespecial org/rusherhack/client/impl/C_72A448.<init> (Lorg/rusherhack/client/impl/Module_03EAC8;)V
      // 3e3: bipush 1
      // 3e4: dup
      // 3e5: pop2
      // 3e6: bipush 3
      // 3e7: bipush 2
      // 3e8: ishr
      // 3e9: bipush 4
      // 3ea: bipush 5
      // 3eb: ixor
      // 3ec: dup_x1
      // 3ed: dup
      // 3ee: pop2
      // 3ef: ldc2_w -7065183162836493438
      // 3f2: lload 1
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: invokevirtual org/rusherhack/client/impl/Setting_68FECE.Є (ZZ)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 3f8: bipush 2
      // 3f9: bipush 3
      // 3fa: ixor
      // 3fb: dup
      // 3fc: dup
      // 3fd: pop2
      // 3fe: ldc2_w -7077479286227104616
      // 401: lload 1
      // 402: pop2
      // 403: pop2
      // 404: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ŕ (Z)Lorg/rusherhack/client/impl/Setting_68FECE;
      // 407: putfield org/rusherhack/client/impl/Module_03EAC8.ҧ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 40a: new org/rusherhack/core/setting/EnumSetting
      // 40d: aload 0
      // 40e: dup
      // 40f: pop2
      // 410: dup
      // 411: sipush 29734
      // 414: ldc2_w 4569838359995887051
      // 417: lload 1
      // 418: lxor
      // 419: pop2
      // 41a: pop
      // 41b: ldc_w "<enc:42d060f1>"
      // 41e: ldc2_w -7062018841110001994
      // 421: lload 1
      // 422: pop2
      // 423: pop2
      // 424: checkcast java/lang/String
      // 427: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 42a: ldc2_w -7077551805588324329
      // 42d: lload 1
      // 42e: pop2
      // 42f: pop2
      // 430: getstatic org/rusherhack/client/impl/Enum_516789.ANGLE Lorg/rusherhack/client/impl/Enum_516789;
      // 433: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 436: putfield org/rusherhack/client/impl/Module_03EAC8.Œ Lorg/rusherhack/core/setting/EnumSetting;
      // 439: new org/rusherhack/core/setting/BooleanSetting
      // 43c: aload 0
      // 43d: dup
      // 43e: pop2
      // 43f: dup
      // 440: sipush 13310
      // 443: ldc2_w 2809224707686951444
      // 446: lload 1
      // 447: lxor
      // 448: pop2
      // 449: pop
      // 44a: ldc_w "PauseWhileEating"
      // 44d: ldc2_w -7063695521812800318
      // 450: lload 1
      // 451: pop2
      // 452: pop2
      // 453: checkcast java/lang/String
      // 456: bipush 4
      // 457: bipush 5
      // 458: ixor
      // 459: dup
      // 45a: dup
      // 45b: pop2
      // 45c: ldc2_w -7063255873735934780
      // 45f: lload 1
      // 460: pop2
      // 461: pop2
      // 462: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 465: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 468: putfield org/rusherhack/client/impl/Module_03EAC8.ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 46b: new org/rusherhack/core/setting/BooleanSetting
      // 46e: aload 0
      // 46f: dup
      // 470: pop2
      // 471: dup
      // 472: sipush 14928
      // 475: ldc2_w 8973135900228150200
      // 478: lload 1
      // 479: lxor
      // 47a: pop2
      // 47b: pop
      // 47c: ldc_w "<enc:595f803>"
      // 47f: ldc2_w -7062018841110001994
      // 482: lload 1
      // 483: pop2
      // 484: pop2
      // 485: checkcast java/lang/String
      // 488: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 48b: bipush 3
      // 48c: bipush 1
      // 48d: ishr
      // 48e: dup
      // 48f: dup
      // 490: pop2
      // 491: ldc2_w -7063255873735934780
      // 494: lload 1
      // 495: pop2
      // 496: pop2
      // 497: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 49a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 49d: putfield org/rusherhack/client/impl/Module_03EAC8.ț Lorg/rusherhack/core/setting/BooleanSetting;
      // 4a0: new org/rusherhack/core/setting/BooleanSetting
      // 4a3: aload 0
      // 4a4: dup
      // 4a5: pop2
      // 4a6: dup
      // 4a7: sipush 7503
      // 4aa: ldc2_w 3903045422964458685
      // 4ad: lload 1
      // 4ae: lxor
      // 4af: pop2
      // 4b0: pop
      // 4b1: ldc_w "PauseBaritone"
      // 4b4: ldc2_w -7063695521812800318
      // 4b7: lload 1
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: checkcast java/lang/String
      // 4bd: invokestatic org/rusherhack/client/api/ui/ElementBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4c0: bipush 3
      // 4c1: bipush 3
      // 4c2: ixor
      // 4c3: bipush 1
      // 4c4: dup
      // 4c5: pop2
      // 4c6: ldc2_w -7063255873735934780
      // 4c9: lload 1
      // 4ca: pop2
      // 4cb: pop2
      // 4cc: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4cf: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 4d2: putfield org/rusherhack/client/impl/Module_03EAC8.Ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d5: new org/rusherhack/core/utils/Timer
      // 4d8: aload 0
      // 4d9: dup
      // 4da: pop2
      // 4db: dup
      // 4dc: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 4df: putfield org/rusherhack/client/impl/Module_03EAC8.µ Lorg/rusherhack/core/utils/Timer;
      // 4e2: ldc2_w -7062544268052800518
      // 4e5: lload 1
      // 4e6: invokedynamic C (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4eb: ldc2_w -7077424895092299141
      // 4ee: lload 1
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: putstatic org/rusherhack/client/impl/Module_03EAC8.ϫ Lorg/rusherhack/client/impl/Module_03EAC8;
      // 4f4: ldc2_w -7063875098617172132
      // 4f7: lload 1
      // 4f8: pop2
      // 4f9: pop2
      // 4fa: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 4fd: ldc2_w -7075970234596927279
      // 500: lload 1
      // 501: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_95D639; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: sipush 5894
      // 509: ldc2_w 5636018499353628412
      // 50c: lload 1
      // 50d: lxor
      // 50e: pop2
      // 50f: pop
      // 510: ldc_w ">#8%/6"
      // 513: ldc2_w -7062018841110001994
      // 516: lload 1
      // 517: pop2
      // 518: pop2
      // 519: checkcast java/lang/String
      // 51c: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 51f: aload 0
      // 520: dup_x1
      // 521: invokedynamic getValue (Lorg/rusherhack/client/impl/Module_03EAC8;)Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/Module_03EAC8.ϓ ()Lnet/minecraft/class_1297;, ()Ljava/lang/Object; ]
      // 526: ldc2_w -7077647406859695638
      // 529: lload 1
      // 52a: pop2
      // 52b: pop2
      // 52c: checkcast org/rusherhack/client/api/system/IFieldRegistry$Accessor
      // 52f: checkcast java/lang/String
      // 532: invokevirtual org/rusherhack/client/impl/C_95D639.registerField (Ljava/lang/Object;Ljava/lang/String;Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor;)V
      // 535: ldc2_w -7062653098505786672
      // 538: lload 1
      // 539: pop2
      // 53a: pop2
      // 53b: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 53e: aload 0
      // 53f: ldc2_w -7065599316279776308
      // 542: lload 1
      // 543: pop2
      // 544: pop2
      // 545: getfield org/rusherhack/client/impl/Module_03EAC8.İ Lorg/rusherhack/core/setting/BooleanSetting;
      // 548: bipush 4
      // 549: bipush 1
      // 54a: dup
      // 54b: pop2
      // 54c: anewarray 75
      // 54f: bipush 1
      // 550: dup
      // 551: pop2
      // 552: dup
      // 553: bipush 2
      // 554: bipush 5
      // 555: iand
      // 556: bipush 1
      // 557: dup
      // 558: pop2
      // 559: aload 0
      // 55a: ldc2_w -7063926031854318734
      // 55d: lload 1
      // 55e: pop2
      // 55f: pop2
      // 560: getfield org/rusherhack/client/impl/Module_03EAC8.Ѝ Lorg/rusherhack/core/setting/EnumSetting;
      // 563: aastore
      // 564: dup
      // 565: bipush 4
      // 566: bipush 5
      // 567: ixor
      // 568: dup
      // 569: dup
      // 56a: pop2
      // 56b: aload 0
      // 56c: ldc2_w -7076156032958717728
      // 56f: lload 1
      // 570: pop2
      // 571: pop2
      // 572: getfield org/rusherhack/client/impl/Module_03EAC8.њ Lorg/rusherhack/core/setting/NumberSetting;
      // 575: aastore
      // 576: dup
      // 577: bipush 2
      // 578: bipush 1
      // 579: dup
      // 57a: pop2
      // 57b: aload 0
      // 57c: ldc2_w -7063623222537101137
      // 57f: lload 1
      // 580: pop2
      // 581: pop2
      // 582: getfield org/rusherhack/client/impl/Module_03EAC8.Ը Lorg/rusherhack/core/setting/NumberSetting;
      // 585: aastore
      // 586: dup
      // 587: bipush 3
      // 588: bipush 1
      // 589: dup
      // 58a: pop2
      // 58b: aload 0
      // 58c: ldc2_w -7063774236092956463
      // 58f: lload 1
      // 590: pop2
      // 591: pop2
      // 592: getfield org/rusherhack/client/impl/Module_03EAC8.җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 595: aastore
      // 596: ldc2_w -7062129925180034345
      // 599: lload 1
      // 59a: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59f: aload 0
      // 5a0: ldc2_w -7062296601355091649
      // 5a3: lload 1
      // 5a4: pop2
      // 5a5: pop2
      // 5a6: getfield org/rusherhack/client/impl/Module_03EAC8.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5a9: bipush 2
      // 5aa: bipush 1
      // 5ab: dup
      // 5ac: pop2
      // 5ad: anewarray 75
      // 5b0: bipush 1
      // 5b1: dup
      // 5b2: pop2
      // 5b3: dup
      // 5b4: bipush 5
      // 5b5: bipush 3
      // 5b6: ishr
      // 5b7: bipush 1
      // 5b8: dup
      // 5b9: pop2
      // 5ba: aload 0
      // 5bb: ldc2_w -7064564762665708872
      // 5be: lload 1
      // 5bf: pop2
      // 5c0: pop2
      // 5c1: getfield org/rusherhack/client/impl/Module_03EAC8.ϔ Lorg/rusherhack/core/setting/NumberSetting;
      // 5c4: aastore
      // 5c5: dup
      // 5c6: bipush 3
      // 5c7: bipush 5
      // 5c8: iand
      // 5c9: dup
      // 5ca: dup
      // 5cb: pop2
      // 5cc: aload 0
      // 5cd: ldc2_w -7076073700836318768
      // 5d0: lload 1
      // 5d1: pop2
      // 5d2: pop2
      // 5d3: getfield org/rusherhack/client/impl/Module_03EAC8.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 5d6: aastore
      // 5d7: ldc2_w -7062129925180034345
      // 5da: lload 1
      // 5db: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: aload 0
      // 5e1: ldc2_w -7075898945898928973
      // 5e4: lload 1
      // 5e5: pop2
      // 5e6: pop2
      // 5e7: getfield org/rusherhack/client/impl/Module_03EAC8.ҧ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 5ea: bipush 2
      // 5eb: bipush 1
      // 5ec: dup
      // 5ed: pop2
      // 5ee: anewarray 75
      // 5f1: bipush 1
      // 5f2: dup
      // 5f3: pop2
      // 5f4: dup
      // 5f5: bipush 3
      // 5f6: bipush 2
      // 5f7: ishr
      // 5f8: bipush 1
      // 5f9: dup
      // 5fa: pop2
      // 5fb: aload 0
      // 5fc: ldc2_w -7076012509344682988
      // 5ff: lload 1
      // 600: pop2
      // 601: pop2
      // 602: getfield org/rusherhack/client/impl/Module_03EAC8.Խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 605: aastore
      // 606: dup
      // 607: bipush 5
      // 608: bipush 2
      // 609: ishr
      // 60a: dup
      // 60b: dup
      // 60c: pop2
      // 60d: aload 0
      // 60e: ldc2_w -7077370356627424727
      // 611: lload 1
      // 612: pop2
      // 613: pop2
      // 614: getfield org/rusherhack/client/impl/Module_03EAC8.Œ Lorg/rusherhack/core/setting/EnumSetting;
      // 617: aastore
      // 618: ldc2_w -7062129925180034345
      // 61b: lload 1
      // 61c: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: astore 3
      // 622: aload 0
      // 623: sipush 7089
      // 626: ldc2_w 3279334435571309429
      // 629: lload 1
      // 62a: lxor
      // 62b: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 630: bipush 1
      // 631: dup
      // 632: pop2
      // 633: anewarray 75
      // 636: bipush 1
      // 637: dup
      // 638: pop2
      // 639: dup
      // 63a: bipush 5
      // 63b: bipush 3
      // 63c: ishr
      // 63d: bipush 1
      // 63e: dup
      // 63f: pop2
      // 640: aload 0
      // 641: ldc2_w -7063351288697057383
      // 644: lload 1
      // 645: pop2
      // 646: pop2
      // 647: getfield org/rusherhack/client/impl/Module_03EAC8.ʩ Lorg/rusherhack/core/setting/NumberSetting;
      // 64a: aastore
      // 64b: dup
      // 64c: bipush 2
      // 64d: bipush 3
      // 64e: ixor
      // 64f: dup
      // 650: dup
      // 651: pop2
      // 652: aload 0
      // 653: ldc2_w -7065599316279776308
      // 656: lload 1
      // 657: pop2
      // 658: pop2
      // 659: getfield org/rusherhack/client/impl/Module_03EAC8.İ Lorg/rusherhack/core/setting/BooleanSetting;
      // 65c: aastore
      // 65d: dup
      // 65e: bipush 2
      // 65f: bipush 1
      // 660: dup
      // 661: pop2
      // 662: aload 0
      // 663: ldc2_w -7064246998320816962
      // 666: lload 1
      // 667: pop2
      // 668: pop2
      // 669: getfield org/rusherhack/client/impl/Module_03EAC8.Ё Lorg/rusherhack/core/setting/BooleanSetting;
      // 66c: aastore
      // 66d: dup
      // 66e: bipush 3
      // 66f: bipush 1
      // 670: dup
      // 671: pop2
      // 672: aload 0
      // 673: ldc2_w -7075518029121160731
      // 676: lload 1
      // 677: pop2
      // 678: pop2
      // 679: getfield org/rusherhack/client/impl/Module_03EAC8.ď Lorg/rusherhack/core/setting/BooleanSetting;
      // 67c: aastore
      // 67d: dup
      // 67e: bipush 4
      // 67f: bipush 1
      // 680: dup
      // 681: pop2
      // 682: aload 0
      // 683: ldc2_w -7065070180389153588
      // 686: lload 1
      // 687: pop2
      // 688: pop2
      // 689: getfield org/rusherhack/client/impl/Module_03EAC8.ґ Lorg/rusherhack/core/setting/BooleanSetting;
      // 68c: aastore
      // 68d: dup
      // 68e: bipush 5
      // 68f: bipush 1
      // 690: dup
      // 691: pop2
      // 692: aload 0
      // 693: ldc2_w -7062296601355091649
      // 696: lload 1
      // 697: pop2
      // 698: pop2
      // 699: getfield org/rusherhack/client/impl/Module_03EAC8.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 69c: aastore
      // 69d: dup
      // 69e: sipush 7302
      // 6a1: ldc2_w 2625598379803253829
      // 6a4: lload 1
      // 6a5: lxor
      // 6a6: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: bipush 1
      // 6ac: dup
      // 6ad: pop2
      // 6ae: aload 0
      // 6af: ldc2_w -7075898945898928973
      // 6b2: lload 1
      // 6b3: pop2
      // 6b4: pop2
      // 6b5: getfield org/rusherhack/client/impl/Module_03EAC8.ҧ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 6b8: aastore
      // 6b9: dup
      // 6ba: sipush 15111
      // 6bd: ldc2_w 1540827512239569861
      // 6c0: lload 1
      // 6c1: lxor
      // 6c2: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: bipush 1
      // 6c8: dup
      // 6c9: pop2
      // 6ca: aload 0
      // 6cb: ldc2_w -7078379532195865357
      // 6ce: lload 1
      // 6cf: pop2
      // 6d0: pop2
      // 6d1: getfield org/rusherhack/client/impl/Module_03EAC8.ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6d4: aastore
      // 6d5: dup
      // 6d6: sipush 6719
      // 6d9: ldc2_w 1852569352902712062
      // 6dc: lload 1
      // 6dd: lxor
      // 6de: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e3: bipush 1
      // 6e4: dup
      // 6e5: pop2
      // 6e6: aload 0
      // 6e7: ldc2_w -7065765953913413184
      // 6ea: lload 1
      // 6eb: pop2
      // 6ec: pop2
      // 6ed: getfield org/rusherhack/client/impl/Module_03EAC8.ț Lorg/rusherhack/core/setting/BooleanSetting;
      // 6f0: aastore
      // 6f1: aload 3
      // 6f2: ifnonnull 749
      // 6f5: ldc2_w -7064309811538446962
      // 6f8: lload 1
      // 6f9: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fe: ldc2_w -7078068165852548078
      // 701: lload 1
      // 702: pop2
      // 703: pop2
      // 704: getstatic org/rusherhack/client/џ.Ƴ Z
      // 707: ifeq 752
      // 70a: goto 71a
      // 70d: ldc2_w -7078501046534826823
      // 710: lload 1
      // 711: pop2
      // 712: pop2
      // 713: checkcast net/minecraft/class_151
      // 716: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 719: athrow
      // 71a: aload 0
      // 71b: bipush 3
      // 71c: bipush 1
      // 71d: ishr
      // 71e: dup
      // 71f: dup
      // 720: pop2
      // 721: anewarray 75
      // 724: bipush 1
      // 725: dup
      // 726: pop2
      // 727: dup
      // 728: bipush 2
      // 729: bipush 5
      // 72a: iand
      // 72b: bipush 1
      // 72c: dup
      // 72d: pop2
      // 72e: aload 0
      // 72f: ldc2_w -7064889178307090550
      // 732: lload 1
      // 733: pop2
      // 734: pop2
      // 735: getfield org/rusherhack/client/impl/Module_03EAC8.Ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 738: aastore
      // 739: goto 749
      // 73c: ldc2_w -7078501046534826823
      // 73f: lload 1
      // 740: pop2
      // 741: pop2
      // 742: checkcast net/minecraft/class_151
      // 745: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 748: athrow
      // 749: ldc2_w -7064309811538446962
      // 74c: lload 1
      // 74d: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: return
   }

   public class_1297 ϓ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 03: ldc2_w 99336583654533
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -750643853095320903
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 44
      // 17: ldc2_w -748741106225405413
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 20: ifeq 4e
      // 23: goto 33
      // 26: ldc2_w -743837463530439472
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w -743837463530439472
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w -750541611245390957
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_03EAC8.ʷ Lnet/minecraft/class_1297;
      // 4d: areturn
      // 4e: aconst_null
      // 4f: areturn
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -100
   )
   private void Ѳ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 110920274953259
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7117072943046055401
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 048
      // 01d: ldc2_w -7116895943457252547
      // 020: lload 2
      // 021: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifnonnull 047
      // 029: goto 039
      // 02c: ldc2_w -7132745794360339330
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: return
      // 03a: ldc2_w -7132745794360339330
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 1
      // 048: ldc2_w -7118634355197028846
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/impl/Module_03EAC8.Ƣ ()Z
      // 051: aload 4
      // 053: ifnonnull 0f0
      // 056: ifeq 0d1
      // 059: goto 069
      // 05c: ldc2_w -7132745794360339330
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: aload 1
      // 06a: ldc2_w -7130388134443294441
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: getfield org/rusherhack/client/impl/Module_03EAC8.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 073: ldc2_w -7118070363160021459
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07c: aload 4
      // 07e: ifnonnull 0e4
      // 081: goto 091
      // 084: ldc2_w -7132745794360339330
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_151
      // 08d: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 090: athrow
      // 091: ldc2_w -7133215434365014309
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: getstatic org/rusherhack/client/impl/Enum_7274E1.SEQUENTIAL Lorg/rusherhack/client/impl/Enum_7274E1;
      // 09a: if_acmpne 0d1
      // 09d: goto 0ad
      // 0a0: ldc2_w -7132745794360339330
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: aload 1
      // 0ae: dup
      // 0af: ldc2_w -7116895943457252547
      // 0b2: lload 2
      // 0b3: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w -7118376239582714152
      // 0bb: lload 2
      // 0bc: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0d1
      // 0c4: ldc2_w -7132745794360339330
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: ldc2_w -7119705606998074247
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getfield org/rusherhack/client/impl/Module_03EAC8.Ё Lorg/rusherhack/core/setting/BooleanSetting;
      // 0db: ldc2_w -7118070363160021459
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e4: checkcast java/lang/Boolean
      // 0e7: ldc2_w -7117183721811687513
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f0: aload 4
      // 0f2: ifnonnull 145
      // 0f5: ifeq 23e
      // 0f8: goto 108
      // 0fb: ldc2_w -7132745794360339330
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: ldc2_w -7132676023104015250
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 111: ldc2_w -7130088060747752187
      // 114: lload 2
      // 115: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -7117371080192060140
      // 11d: lload 2
      // 11e: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -7119521878253623791
      // 126: lload 2
      // 127: invokedynamic x (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -7129567896195765346
      // 12f: lload 2
      // 130: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: goto 145
      // 138: ldc2_w -7132745794360339330
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 4
      // 147: ifnonnull 188
      // 14a: ifeq 23e
      // 14d: goto 15d
      // 150: ldc2_w -7132745794360339330
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: ldc2_w -7132676023104015250
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 166: ldc2_w -7130088060747752187
      // 169: lload 2
      // 16a: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w -7129456455059261523
      // 172: lload 2
      // 173: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: goto 188
      // 17b: ldc2_w -7132745794360339330
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: aload 4
      // 18a: ifnonnull 204
      // 18d: ifne 23e
      // 190: goto 1a0
      // 193: ldc2_w -7132745794360339330
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: checkcast net/minecraft/class_151
      // 19c: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19f: athrow
      // 1a0: ldc2_w -7132676023104015250
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a9: aload 4
      // 1ab: ifnonnull 210
      // 1ae: goto 1be
      // 1b1: ldc2_w -7132745794360339330
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast net/minecraft/class_151
      // 1ba: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bd: athrow
      // 1be: ldc2_w -7130088060747752187
      // 1c1: lload 2
      // 1c2: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: ldc2_w -7118098789443292304
      // 1ca: lload 2
      // 1cb: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1796; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w -7132676023104015250
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d9: ldc2_w -7130088060747752187
      // 1dc: lload 2
      // 1dd: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ldc2_w -7117371080192060140
      // 1e5: lload 2
      // 1e6: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc2_w -7117716379608560775
      // 1ee: lload 2
      // 1ef: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: goto 204
      // 1f7: ldc2_w -7132745794360339330
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: checkcast net/minecraft/class_151
      // 200: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 203: athrow
      // 204: ifne 23e
      // 207: ldc2_w -7132676023104015250
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 210: ldc2_w -7131426173169553603
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 219: ldc2_w -7132676023104015250
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 222: ldc2_w -7130088060747752187
      // 225: lload 2
      // 226: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w -7130649003359423319
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 234: ldc2_w -7131349320429463255
      // 237: lload 2
      // 238: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: pop
      // 23e: return
   }

   @Subscribe(
      priority = -1
   )
   private void ґ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 99676076845635
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -913336152536955777
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -910258482602422417
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_03EAC8.ț Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -909807450227664827
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -913507954197943857
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 0dc
      // 03b: ifeq 0ac
      // 03e: goto 04e
      // 041: ldc2_w -906530588149876202
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w -906460799579383290
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w -908345135126727827
      // 05a: lload 2
      // 05b: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w -912955853248146524
      // 063: lload 2
      // 064: invokedynamic ý (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: f2d
      // 06a: dconst_0
      // 06b: dcmpg
      // 06c: aload 4
      // 06e: ifnonnull 0dc
      // 071: goto 081
      // 074: ldc2_w -906530588149876202
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: ifgt 0ac
      // 084: goto 094
      // 087: ldc2_w -906530588149876202
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: aload 1
      // 095: ldc2_w -912494958157983242
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 09e: return
      // 09f: ldc2_w -906530588149876202
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ldc2_w -906460799579383290
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b5: aload 4
      // 0b7: ifnonnull 0e8
      // 0ba: ldc2_w -908345135126727827
      // 0bd: lload 2
      // 0be: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w -913557788081699431
      // 0c6: lload 2
      // 0c7: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: goto 0dc
      // 0cf: ldc2_w -906530588149876202
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: ifne 11b
      // 0df: ldc2_w -906460799579383290
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: aload 4
      // 0ea: ifnonnull 132
      // 0ed: ldc2_w -909678832502488747
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 0f6: ldc2_w -910436526162442492
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 0ff: ldc2_w -908113571700979090
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getstatic net/minecraft/class_1934.field_9219 Lnet/minecraft/class_1934;
      // 108: if_acmpne 129
      // 10b: goto 11b
      // 10e: ldc2_w -906530588149876202
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: return
      // 11c: ldc2_w -906530588149876202
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: ldc2_w -906460799579383290
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 132: ldc2_w -908345135126727827
      // 135: lload 2
      // 136: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w -906726639103396122
      // 13e: lload 2
      // 13f: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: astore 0
      // 145: aload 1
      // 146: ldc2_w -910690379040261533
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield org/rusherhack/client/impl/Module_03EAC8.ґ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14f: ldc2_w -909807450227664827
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 158: checkcast java/lang/Boolean
      // 15b: ldc2_w -913507954197943857
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 164: aload 4
      // 166: ifnonnull 1c2
      // 169: ifeq 1ae
      // 16c: goto 17c
      // 16f: ldc2_w -906530588149876202
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: aload 0
      // 17d: ldc2_w -908088391007259146
      // 180: lload 2
      // 181: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: aload 4
      // 188: ifnonnull 1c6
      // 18b: goto 19b
      // 18e: ldc2_w -906530588149876202
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast net/minecraft/class_151
      // 197: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19a: athrow
      // 19b: ifeq 1c5
      // 19e: goto 1ae
      // 1a1: ldc2_w -906530588149876202
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: bipush 1
      // 1af: dup
      // 1b0: dup
      // 1b1: pop2
      // 1b2: goto 1c2
      // 1b5: ldc2_w -906530588149876202
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: goto 1c9
      // 1c5: bipush 0
      // 1c6: bipush 1
      // 1c7: dup
      // 1c8: pop2
      // 1c9: istore 5
      // 1cb: aload 1
      // 1cc: ldc2_w -906405878355021220
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getfield org/rusherhack/client/impl/Module_03EAC8.ĉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d5: ldc2_w -909807450227664827
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1de: checkcast java/lang/Boolean
      // 1e1: ldc2_w -913507954197943857
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ea: aload 4
      // 1ec: ifnonnull 250
      // 1ef: ifeq 23c
      // 1f2: goto 202
      // 1f5: ldc2_w -906530588149876202
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: checkcast net/minecraft/class_151
      // 1fe: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 201: athrow
      // 202: ldc2_w -910756767096173200
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: getstatic org/rusherhack/client/impl/Module_9EA2A6.č Lorg/rusherhack/client/impl/Module_9EA2A6;
      // 20b: ldc2_w -907566259524722266
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Փ ()Z
      // 214: aload 4
      // 216: ifnonnull 254
      // 219: goto 229
      // 21c: ldc2_w -906530588149876202
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: checkcast net/minecraft/class_151
      // 225: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 228: athrow
      // 229: ifne 253
      // 22c: goto 23c
      // 22f: ldc2_w -906530588149876202
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast net/minecraft/class_151
      // 238: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23b: athrow
      // 23c: bipush 1
      // 23d: dup
      // 23e: dup
      // 23f: pop2
      // 240: goto 250
      // 243: ldc2_w -906530588149876202
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: checkcast net/minecraft/class_151
      // 24c: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24f: athrow
      // 250: goto 257
      // 253: bipush 0
      // 254: bipush 1
      // 255: dup
      // 256: pop2
      // 257: istore 0
      // 258: iload 5
      // 25a: aload 4
      // 25c: ifnonnull 273
      // 25f: ifeq 276
      // 262: goto 272
      // 265: ldc2_w -906530588149876202
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: checkcast net/minecraft/class_151
      // 26e: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 271: athrow
      // 272: iload 0
      // 273: ifne 277
      // 276: return
      // 277: aload 1
      // 278: dup
      // 279: dup_x1
      // 27a: ldc2_w -912746828422796047
      // 27d: lload 2
      // 27e: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: ldc2_w -913233885322627755
      // 286: lload 2
      // 287: invokedynamic C (Ljava/lang/Object;Lnet/minecraft/class_1297;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ldc2_w -913233885322627755
      // 28f: lload 2
      // 290: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: aload 4
      // 297: ifnonnull 2c1
      // 29a: ifnonnull 2ae
      // 29d: goto 2ad
      // 2a0: ldc2_w -906530588149876202
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: checkcast net/minecraft/class_151
      // 2a9: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ac: athrow
      // 2ad: return
      // 2ae: aload 1
      // 2af: ldc2_w -913411183635370096
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: getfield org/rusherhack/client/impl/Module_03EAC8.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b8: ldc2_w -909807450227664827
      // 2bb: lload 2
      // 2bc: pop2
      // 2bd: pop2
      // 2be: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c1: checkcast java/lang/Boolean
      // 2c4: ldc2_w -913507954197943857
      // 2c7: lload 2
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2cd: aload 4
      // 2cf: ifnonnull 350
      // 2d2: ifeq 331
      // 2d5: goto 2e5
      // 2d8: ldc2_w -906530588149876202
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: checkcast net/minecraft/class_151
      // 2e1: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e4: athrow
      // 2e5: ldc2_w -911393912399804542
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 2ee: aload 1
      // 2ef: dup
      // 2f0: ldc2_w -913233885322627755
      // 2f3: lload 2
      // 2f4: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: swap
      // 2fa: ldc2_w -911178266456163305
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: getfield org/rusherhack/client/impl/Module_03EAC8.ϔ Lorg/rusherhack/core/setting/NumberSetting;
      // 303: ldc2_w -909807450227664827
      // 306: lload 2
      // 307: pop2
      // 308: pop2
      // 309: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 30c: checkcast java/lang/Float
      // 30f: ldc2_w -908533054630730340
      // 312: lload 2
      // 313: pop2
      // 314: pop2
      // 315: invokevirtual java/lang/Float.floatValue ()F
      // 318: ldc2_w -909311184189796037
      // 31b: lload 2
      // 31c: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: goto 331
      // 324: ldc2_w -906530588149876202
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: checkcast net/minecraft/class_151
      // 32d: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 330: athrow
      // 331: aload 1
      // 332: aload 4
      // 334: ifnonnull 38b
      // 337: ldc2_w -910367576794089350
      // 33a: lload 2
      // 33b: pop2
      // 33c: pop2
      // 33d: invokevirtual org/rusherhack/client/impl/Module_03EAC8.Ƣ ()Z
      // 340: goto 350
      // 343: ldc2_w -906530588149876202
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: checkcast net/minecraft/class_151
      // 34c: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34f: athrow
      // 350: ifeq 3bb
      // 353: aload 1
      // 354: aload 4
      // 356: ifnonnull 3a8
      // 359: goto 369
      // 35c: ldc2_w -906530588149876202
      // 35f: lload 2
      // 360: pop2
      // 361: pop2
      // 362: checkcast net/minecraft/class_151
      // 365: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 368: athrow
      // 369: ldc2_w -908606159178854529
      // 36c: lload 2
      // 36d: pop2
      // 36e: pop2
      // 36f: getfield org/rusherhack/client/impl/Module_03EAC8.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 372: ldc2_w -909807450227664827
      // 375: lload 2
      // 376: pop2
      // 377: pop2
      // 378: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37b: goto 38b
      // 37e: ldc2_w -906530588149876202
      // 381: lload 2
      // 382: pop2
      // 383: pop2
      // 384: checkcast net/minecraft/class_151
      // 387: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38a: athrow
      // 38b: ldc2_w -909570685776343295
      // 38e: lload 2
      // 38f: pop2
      // 390: pop2
      // 391: getstatic org/rusherhack/client/impl/Enum_7274E1.VANILLA Lorg/rusherhack/client/impl/Enum_7274E1;
      // 394: if_acmpne 3bb
      // 397: aload 1
      // 398: goto 3a8
      // 39b: ldc2_w -906530588149876202
      // 39e: lload 2
      // 39f: pop2
      // 3a0: pop2
      // 3a1: checkcast net/minecraft/class_151
      // 3a4: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a7: athrow
      // 3a8: dup
      // 3a9: ldc2_w -913233885322627755
      // 3ac: lload 2
      // 3ad: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: ldc2_w -910205685677553488
      // 3b5: lload 2
      // 3b6: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: return
   }

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 03: ldc2_w 134981227575659
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2340479823886587735
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 2340652425511659133
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_03EAC8.ʷ Lnet/minecraft/class_1297;
      // 1c: aload 3
      // 1d: ifnonnull 4d
      // 20: ifnull 62
      // 23: goto 33
      // 26: ldc2_w 2324837484002093374
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 2340652425511659133
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Module_03EAC8.ʷ Lnet/minecraft/class_1297;
      // 3d: goto 4d
      // 40: ldc2_w 2324837484002093374
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: ldc2_w 2337501723970589598
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 56: ldc2_w 2327388532183230927
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 61: areturn
      // 62: ldc_w ""
      // 65: areturn
   }

   private boolean Ƣ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 105309940268701
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7461665218258587809
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: ldc2_w 7472940559874860674
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/impl/Module_D55077.ѕ Lorg/rusherhack/client/impl/Module_D55077;
      // 01e: ldc2_w 7474589246628923807
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual org/rusherhack/client/impl/Module_D55077.Ԅ ()Z
      // 027: aload 3
      // 028: ifnonnull 072
      // 02b: ifeq 052
      // 02e: goto 03e
      // 031: ldc2_w 7472982903505252040
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: bipush 5
      // 03f: bipush 3
      // 040: ishr
      // 041: bipush 1
      // 042: dup
      // 043: pop2
      // 044: ireturn
      // 045: ldc2_w 7472982903505252040
      // 048: lload 1
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast net/minecraft/class_151
      // 04e: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 051: athrow
      // 052: aload 5
      // 054: ldc2_w 7458154828608721341
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: getfield org/rusherhack/client/impl/Module_03EAC8.İ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05d: ldc2_w 7458439893381713051
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 066: checkcast java/lang/Boolean
      // 069: ldc2_w 7461501667229973777
      // 06c: lload 1
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 072: aload 3
      // 073: ifnonnull 0bd
      // 076: ifne 09d
      // 079: goto 089
      // 07c: ldc2_w 7472982903505252040
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: bipush 3
      // 08a: bipush 1
      // 08b: ishr
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: ireturn
      // 090: ldc2_w 7472982903505252040
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: ldc2_w 7473054890964717272
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a6: ldc2_w 7474547705379989427
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0af: checkcast org/rusherhack/client/api/accessors/entity/IMixinLivingEntity
      // 0b2: ldc2_w 7458240046535599787
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.getAttackStrengthTicker ()I 1
      // 0bd: istore 4
      // 0bf: aload 5
      // 0c1: ldc2_w 7460543012723980960
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getfield org/rusherhack/client/impl/Module_03EAC8.җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ca: ldc2_w 7458439893381713051
      // 0cd: lload 1
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d3: checkcast java/lang/Boolean
      // 0d6: ldc2_w 7461501667229973777
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0df: ifeq 10a
      // 0e2: ldc2_w 7473864223157339836
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 0eb: ldc2_w 7458481892069796159
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokeinterface org/rusherhack/client/api/system/IServerState.getTPS ()F 1
      // 0f6: ldc_w 20.0
      // 0f9: fdiv
      // 0fa: goto 10b
      // 0fd: ldc2_w 7472982903505252040
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: fconst_1
      // 10b: fstore 0
      // 10c: aload 5
      // 10e: ldc2_w 7459832510952812803
      // 111: lload 1
      // 112: pop2
      // 113: pop2
      // 114: getfield org/rusherhack/client/impl/Module_03EAC8.Ѝ Lorg/rusherhack/core/setting/EnumSetting;
      // 117: ldc2_w 7458439893381713051
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 120: checkcast org/rusherhack/client/impl/Enum_907918
      // 123: ldc2_w 7473486268132350472
      // 126: lload 1
      // 127: pop2
      // 128: pop2
      // 129: getstatic org/rusherhack/client/impl/Enum_907918.TICK Lorg/rusherhack/client/impl/Enum_907918;
      // 12c: ldc2_w 7459513515364791560
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 135: aload 3
      // 136: ifnonnull 1ff
      // 139: ifeq 1b3
      // 13c: goto 14c
      // 13f: ldc2_w 7472982903505252040
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_151
      // 148: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14b: athrow
      // 14c: iload 4
      // 14e: i2f
      // 14f: aload 5
      // 151: ldc2_w 7460699371488221918
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: getfield org/rusherhack/client/impl/Module_03EAC8.Ը Lorg/rusherhack/core/setting/NumberSetting;
      // 15a: ldc2_w 7458439893381713051
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 163: checkcast java/lang/Integer
      // 166: ldc2_w 7473758314379384333
      // 169: lload 1
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual java/lang/Integer.intValue ()I
      // 16f: i2f
      // 170: fload 0
      // 171: fmul
      // 172: fcmpl
      // 173: aload 3
      // 174: ifnonnull 1b2
      // 177: goto 187
      // 17a: ldc2_w 7472982903505252040
      // 17d: lload 1
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: iflt 1ae
      // 18a: goto 19a
      // 18d: ldc2_w 7472982903505252040
      // 190: lload 1
      // 191: pop2
      // 192: pop2
      // 193: checkcast net/minecraft/class_151
      // 196: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 199: athrow
      // 19a: bipush 4
      // 19b: bipush 5
      // 19c: ixor
      // 19d: dup
      // 19e: dup
      // 19f: pop2
      // 1a0: ireturn
      // 1a1: ldc2_w 7472982903505252040
      // 1a4: lload 1
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: bipush 0
      // 1af: bipush 1
      // 1b0: dup
      // 1b1: pop2
      // 1b2: ireturn
      // 1b3: fconst_0
      // 1b4: iload 4
      // 1b6: i2f
      // 1b7: ldc2_w 7473054890964717272
      // 1ba: lload 1
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c0: ldc2_w 7474547705379989427
      // 1c3: lload 1
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c9: ldc2_w 7459654009146007529
      // 1cc: lload 1
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokevirtual net/minecraft/class_1657.method_7279 ()F
      // 1d2: fdiv
      // 1d3: ldc2_w 7458817962829136637
      // 1d6: lload 1
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokestatic java/lang/Math.max (FF)F
      // 1dc: fload 0
      // 1dd: fmul
      // 1de: aload 5
      // 1e0: ldc2_w 7475187040535108241
      // 1e3: lload 1
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: getfield org/rusherhack/client/impl/Module_03EAC8.њ Lorg/rusherhack/core/setting/NumberSetting;
      // 1e9: ldc2_w 7458439893381713051
      // 1ec: lload 1
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f2: checkcast java/lang/Float
      // 1f5: ldc2_w 7474351818713821506
      // 1f8: lload 1
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual java/lang/Float.floatValue ()F
      // 1fe: fcmpl
      // 1ff: aload 3
      // 200: ifnonnull 22e
      // 203: iflt 22a
      // 206: goto 216
      // 209: ldc2_w 7472982903505252040
      // 20c: lload 1
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast net/minecraft/class_151
      // 212: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 215: athrow
      // 216: bipush 5
      // 217: bipush 2
      // 218: ishr
      // 219: dup
      // 21a: dup
      // 21b: pop2
      // 21c: ireturn
      // 21d: ldc2_w 7472982903505252040
      // 220: lload 1
      // 221: pop2
      // 222: pop2
      // 223: checkcast net/minecraft/class_151
      // 226: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 229: athrow
      // 22a: bipush 0
      // 22b: bipush 1
      // 22c: dup
      // 22d: pop2
      // 22e: ireturn
   }

   private class_1297 ɹ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 4752660779717
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -8370657413731435271
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/ƭ.ƒ ()[I
      // 014: aconst_null
      // 015: astore 10
      // 017: astore 3
      // 018: ldc_w 999.0
      // 01b: fstore 11
      // 01d: ldc_w -999.0
      // 020: pop
      // 021: ldc_w 999.0
      // 024: fstore 8
      // 026: ldc_w 999.0
      // 029: fstore 7
      // 02b: bipush 5
      // 02c: bipush 3
      // 02d: ishr
      // 02e: bipush 1
      // 02f: dup
      // 030: pop2
      // 031: istore 6
      // 033: ldc2_w -8368102568878181478
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 03c: ldc2_w -8365827866559251443
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 047: astore 9
      // 049: aload 9
      // 04b: ldc2_w -8368535346177274069
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 056: ifeq 37e
      // 059: aload 9
      // 05b: ldc2_w -8367848356318416027
      // 05e: lload 1
      // 05f: pop2
      // 060: pop2
      // 061: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 066: checkcast net/minecraft/class_1297
      // 069: dup
      // 06a: astore 0
      // 06b: aload 3
      // 06c: ifnonnull 380
      // 06f: ifnull 049
      // 072: goto 07f
      // 075: ldc2_w -8364022547972128112
      // 078: lload 1
      // 079: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: aload 4
      // 081: ldc2_w -8366489200367881574
      // 084: lload 1
      // 085: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: ldc2_w -8367919346162508479
      // 08e: lload 1
      // 08f: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: aload 3
      // 095: ifnonnull 0bb
      // 098: ifne 0b7
      // 09b: goto 0a8
      // 09e: ldc2_w -8364022547972128112
      // 0a1: lload 1
      // 0a2: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: aload 9
      // 0aa: goto 04b
      // 0ad: ldc2_w -8364022547972128112
      // 0b0: lload 1
      // 0b1: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: bipush 0
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: istore 5
      // 0bd: aload 0
      // 0be: instanceof net/minecraft/class_1657
      // 0c1: aload 3
      // 0c2: ifnonnull 134
      // 0c5: ifeq 132
      // 0c8: goto 0d5
      // 0cb: ldc2_w -8364022547972128112
      // 0ce: lload 1
      // 0cf: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: checkcast net/minecraft/class_1657
      // 0d9: astore 12
      // 0db: aload 4
      // 0dd: ldc2_w -8366489200367881574
      // 0e0: lload 1
      // 0e1: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w -8371443469238655042
      // 0e9: lload 1
      // 0ea: invokedynamic ý (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 3
      // 0f0: ifnonnull 134
      // 0f3: ifeq 132
      // 0f6: goto 103
      // 0f9: ldc2_w -8364022547972128112
      // 0fc: lload 1
      // 0fd: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ldc2_w -8369200561897850250
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 10c: aload 12
      // 10e: ldc2_w -8367537317812558585
      // 111: lload 1
      // 112: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w -8366855671325408671
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 122: ldc2_w -8366775282565019892
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: checkcast java/lang/String
      // 12b: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 130: istore 5
      // 132: iload 5
      // 134: aload 3
      // 135: ifnonnull 14a
      // 138: ifne 15c
      // 13b: goto 148
      // 13e: ldc2_w -8364022547972128112
      // 141: lload 1
      // 142: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: iload 6
      // 14a: ifeq 15c
      // 14d: aload 9
      // 14f: goto 04b
      // 152: ldc2_w -8364022547972128112
      // 155: lload 1
      // 156: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: athrow
      // 15c: aload 0
      // 15d: ldc2_w -8363299200143329826
      // 160: lload 1
      // 161: invokedynamic n (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: dup
      // 167: fstore 12
      // 169: aload 4
      // 16b: ldc2_w -8371920751809914448
      // 16e: lload 1
      // 16f: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w -8369403324476006205
      // 177: lload 1
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17d: checkcast java/lang/Float
      // 180: ldc2_w -8367018551620952806
      // 183: lload 1
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual java/lang/Float.floatValue ()F
      // 189: fcmpl
      // 18a: aload 3
      // 18b: ifnonnull 1cd
      // 18e: ifle 1ad
      // 191: goto 19e
      // 194: ldc2_w -8364022547972128112
      // 197: lload 1
      // 198: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: aload 9
      // 1a0: goto 04b
      // 1a3: ldc2_w -8364022547972128112
      // 1a6: lload 1
      // 1a7: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 4
      // 1af: ldc2_w -8367344871708840960
      // 1b2: lload 1
      // 1b3: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w -8369403324476006205
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c1: checkcast org/rusherhack/client/impl/Enum_516789
      // 1c4: ldc2_w -8365473057063295378
      // 1c7: lload 1
      // 1c8: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: tableswitch 429 0 2 27 166 265
      // 1e8: aload 0
      // 1e9: bipush 0
      // 1ea: ifne 2d3
      // 1ed: ldc2_w -8364284127413965382
      // 1f0: lload 1
      // 1f1: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: ldc2_w -8363465216771687468
      // 1f9: lload 1
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokevirtual net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 1ff: bipush 3
      // 200: bipush 3
      // 201: ixor
      // 202: bipush 1
      // 203: dup
      // 204: pop2
      // 205: ldc2_w -8367241504094391604
      // 208: lload 1
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_243
      // 20e: invokestatic org/rusherhack/client/B.ʦ (Lnet/minecraft/class_243;Z)F
      // 211: dup
      // 212: fstore 13
      // 214: fload 11
      // 216: fcmpg
      // 217: aload 3
      // 218: ifnonnull 26a
      // 21b: iflt 264
      // 21e: goto 22b
      // 221: ldc2_w -8364022547972128112
      // 224: lload 1
      // 225: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: athrow
      // 22b: iload 5
      // 22d: aload 3
      // 22e: ifnonnull 250
      // 231: goto 23e
      // 234: ldc2_w -8364022547972128112
      // 237: lload 1
      // 238: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: ifeq 049
      // 241: goto 24e
      // 244: ldc2_w -8364022547972128112
      // 247: lload 1
      // 248: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: iload 6
      // 250: aload 3
      // 251: ifnonnull 26a
      // 254: ifne 049
      // 257: goto 264
      // 25a: ldc2_w -8364022547972128112
      // 25d: lload 1
      // 25e: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: fload 13
      // 266: fstore 11
      // 268: iload 5
      // 26a: istore 6
      // 26c: aload 0
      // 26d: astore 10
      // 26f: aload 3
      // 270: ifnull 049
      // 273: fload 12
      // 275: fload 7
      // 277: fcmpg
      // 278: aload 3
      // 279: ifnonnull 2cb
      // 27c: iflt 2c5
      // 27f: goto 28c
      // 282: ldc2_w -8364022547972128112
      // 285: lload 1
      // 286: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: athrow
      // 28c: iload 5
      // 28e: aload 3
      // 28f: ifnonnull 2b1
      // 292: goto 29f
      // 295: ldc2_w -8364022547972128112
      // 298: lload 1
      // 299: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: athrow
      // 29f: ifeq 049
      // 2a2: goto 2af
      // 2a5: ldc2_w -8364022547972128112
      // 2a8: lload 1
      // 2a9: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: athrow
      // 2af: iload 6
      // 2b1: aload 3
      // 2b2: ifnonnull 2cb
      // 2b5: ifne 049
      // 2b8: goto 2c5
      // 2bb: ldc2_w -8364022547972128112
      // 2be: lload 1
      // 2bf: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: athrow
      // 2c5: fload 12
      // 2c7: fstore 7
      // 2c9: iload 5
      // 2cb: istore 6
      // 2cd: aload 0
      // 2ce: astore 10
      // 2d0: goto 049
      // 2d3: goto 1e9
      // 2d6: aload 0
      // 2d7: aload 3
      // 2d8: ifnonnull 2fc
      // 2db: instanceof net/minecraft/class_1309
      // 2de: ifeq 31a
      // 2e1: goto 2ee
      // 2e4: ldc2_w -8364022547972128112
      // 2e7: lload 1
      // 2e8: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: aload 0
      // 2ef: goto 2fc
      // 2f2: ldc2_w -8364022547972128112
      // 2f5: lload 1
      // 2f6: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: athrow
      // 2fc: checkcast net/minecraft/class_1309
      // 2ff: dup
      // 300: astore 12
      // 302: ldc2_w -8370159896459056904
      // 305: lload 1
      // 306: invokedynamic ý (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: aload 12
      // 30d: ldc2_w -8372133551448362653
      // 310: lload 1
      // 311: invokedynamic ý (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: fadd
      // 317: goto 31b
      // 31a: fconst_1
      // 31b: fstore 13
      // 31d: fload 13
      // 31f: fload 8
      // 321: fcmpg
      // 322: aload 3
      // 323: ifnonnull 375
      // 326: iflt 36f
      // 329: goto 336
      // 32c: ldc2_w -8364022547972128112
      // 32f: lload 1
      // 330: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: athrow
      // 336: iload 5
      // 338: aload 3
      // 339: ifnonnull 35b
      // 33c: goto 349
      // 33f: ldc2_w -8364022547972128112
      // 342: lload 1
      // 343: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: athrow
      // 349: ifeq 049
      // 34c: goto 359
      // 34f: ldc2_w -8364022547972128112
      // 352: lload 1
      // 353: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: athrow
      // 359: iload 6
      // 35b: aload 3
      // 35c: ifnonnull 375
      // 35f: ifne 049
      // 362: goto 36f
      // 365: ldc2_w -8364022547972128112
      // 368: lload 1
      // 369: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_03EAC8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: athrow
      // 36f: fload 13
      // 371: fstore 8
      // 373: iload 5
      // 375: istore 6
      // 377: aload 0
      // 378: astore 10
      // 37a: aload 3
      // 37b: ifnull 049
      // 37e: aload 10
      // 380: areturn
   }

   private void Ї(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 003: ldc2_w 82920377161989
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4605708701821274311
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -4605783204571620138
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_03EAC8.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -4604465267841815805
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -4605915133803324791
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 0aa
      // 03b: ifeq 08f
      // 03e: goto 04e
      // 041: ldc2_w -4598937222278035120
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w -4603798272292424508
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 057: aload 1
      // 058: ldc2_w -4601144494503045001
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_1297
      // 061: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_1297;)Z 2
      // 066: aload 4
      // 068: ifnonnull 0aa
      // 06b: goto 07b
      // 06e: ldc2_w -4598937222278035120
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: ifne 08f
      // 07e: goto 08e
      // 081: ldc2_w -4598937222278035120
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: return
      // 08f: ldc2_w -4598866291245831872
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 098: ldc2_w -4601841935033434069
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a1: ldc2_w -4606502042751634847
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual net/minecraft/class_1297.method_5624 ()Z
      // 0aa: istore 0
      // 0ab: ldc2_w -4598866291245831872
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b4: ldc2_w -4600926033716678125
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 0bd: ldc2_w -4598866291245831872
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c6: ldc2_w -4601841935033434069
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0cf: aload 1
      // 0d0: ldc2_w -4602035051630369997
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_1297
      // 0d9: checkcast net/minecraft/class_1657
      // 0dc: invokevirtual net/minecraft/class_636.method_2918 (Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V
      // 0df: ldc2_w -4598866291245831872
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: ldc2_w -4601841935033434069
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f1: ldc2_w -4606187034766073280
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 0fa: ldc2_w -4605653959008191534
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_1268
      // 103: invokevirtual net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 106: aload 5
      // 108: aload 4
      // 10a: ifnonnull 191
      // 10d: ldc2_w -4600457890332400628
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: getfield org/rusherhack/client/impl/Module_03EAC8.ď Lorg/rusherhack/core/setting/BooleanSetting;
      // 116: ldc2_w -4604465267841815805
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11f: checkcast java/lang/Boolean
      // 122: ldc2_w -4605915133803324791
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12b: ifeq 18f
      // 12e: goto 13e
      // 131: ldc2_w -4598937222278035120
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: ldc2_w -4598980656695377638
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: getstatic org/rusherhack/client/impl/Module_D55077.ѕ Lorg/rusherhack/client/impl/Module_D55077;
      // 147: ldc2_w -4605534889769412666
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual org/rusherhack/client/impl/Module_D55077.ɂ ()Z
      // 150: ifne 18f
      // 153: goto 163
      // 156: ldc2_w -4598937222278035120
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_151
      // 15f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 162: athrow
      // 163: ldc2_w -4598866291245831872
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16c: ldc2_w -4601841935033434069
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 175: iload 0
      // 176: ldc2_w -4606567288084863228
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 17f: goto 18f
      // 182: ldc2_w -4598937222278035120
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: aload 5
      // 191: ldc2_w -4601404720753072126
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: getfield org/rusherhack/client/impl/Module_03EAC8.µ Lorg/rusherhack/core/utils/Timer;
      // 19a: ldc2_w -4603396842530079895
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 1a3: return
   }

   @Subscribe
   private void Ϙ(EventBaritoneControl param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_03EAC8.a J
      // 03: ldc2_w 89326393934168
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1749690245086883684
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
      // 18: aload 4
      // 1a: ifnonnull 5f
      // 1d: ldc2_w 1747454747454972478
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_03EAC8.Ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 1748730824967123806
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 1750100085075886804
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 8b
      // 3e: goto 4e
      // 41: ldc2_w 1760996110573310221
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 1760996110573310221
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: ldc2_w 1749790313215647310
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: getfield org/rusherhack/client/impl/Module_03EAC8.ʷ Lnet/minecraft/class_1297;
      // 68: ifnull 8b
      // 6b: aload 0
      // 6c: bipush 5
      // 6d: bipush 2
      // 6e: ishr
      // 6f: dup
      // 70: dup
      // 71: pop2
      // 72: ldc2_w 1763780269196846438
      // 75: lload 2
      // 76: pop2
      // 77: pop2
      // 78: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 7b: goto 8b
      // 7e: ldc2_w 1760996110573310221
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 102803562569561L;
      long var10002 = -4158637445479563185L;
      this.ʷ = null;
   }

   static {
      b();
      long var11 = a ^ 107449103043705L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[25];
      int var18 = 0;
      String var17 = "{¦ÐI´#\u0084CªËì{\u000f\u0013là¬\u0002\u0010\u0011\u0018\u0086Õ/>ÃEÛ?±<ø?:ºà\u0099çöi@ÄWÊÐ{nÊ\u007f>KÈò!¤\u001a\u0004\u0084Wd\u0090\u0082ø¸xIÆtË\u0004òµÐ»bIHsÀAñË\u008fF7\u0084\u0089¤\u0002Ì**u\u0088KZ,\u0093\tyR\"Ø\u0011\u0014 \u007f\u0002V»Sçì\u0011»¼ù)Z×~û\u009b\u008fj\u009c(Éôñÿ\f\u0082µZ\u0082¼\u0098\u0010\u008c9> dôþ9\"ëÐ*\u009f9\u0093\u0086HI]ú°\u0095\u008f£\u0095^q\u008a*{\u001dJ\u0019BÒî±Û\u009c50º½¤\u008e7=\u009e\u009eÒ®¸r2D\u001e\u0017Ib&õ7\u0083æ ¿Äw \u001d\u0017ýÄ8 D/ì·\u0003O\u0091åh¬¦\u0018\u0091ò@\u009e¸0±\rÊ\u009aíà\u0099\u008fÞàí®nx\u008e\u0004Ç¡\u0000\u0019È\u0084ç\u0099\u0097Þ9\u0081à\u008fÏ\u001dÚ|\u008a\u001f\t\u0012\u008eDôÅ\u0006r½v¤AÍµt\u0006_\u0013W».±\u0003\u0013\u0082\u0010aaÁ\u0083Ç\u000f:\u008e\u009c\u009e\u0094Þ\u0094p\u0016à ´,\u0087òÉÆ'°0BÐ\u0090\u0099È°\u0004\tähöhNb²\u0086ì\u0091ßÎ\b¤\u001a@Åý\u000b\u0005já\u0014\u009bÆõ\u009f\u009cõ\b&Ûã>Um*\u0082Ç\u001dl\u0080öôu)ö\u008c¿\u009c@Z\u009dÇAÇ\u0004³É\u0000¥\"E\u0014M´j2Ö×\u0096¿\u009fu\u0011á\u0091l\u0088\u0083 «\u0000\u001b\u008c)Ëø,»\u0081~ÏjWaþ½³\u000flR¹J:C ÄxÉt\u0000}\u0018\u0004\t»\u000f@q\u000b\u0085GU|À\r\u008eP!ã\u0082=¨Ñ\u008cI\u007f H¨j\u008fQéý\u0013{ª8ýôCù³}Éä0ÖÖ1\"Ü\u00135\u0082]«L9\u0010\u0012\u0091_À\u0015\u0086¾5Y\b\u0083\u0084\u00ad\u008e\u00ad\u0081 \u0016[Àpaûïÿ\u0091\u008fÝ\u0000|!m^¸Äß'\u0087ô\u0088\u0086\bx\u0001\u008c\u0088\u001a5|\u0010ÀW\u0090ùz\u0007\u0001zk?ë\u0086Í±{¡HØÇ´-v\f\u009aTÉ\u001c\nÔ\u008dfï\u0011-]õÞî/å\u0082\u009cì»292¶[Ã\n(+\u0086½É¾ü(\u001cÙ(\u0086\u001d5g%lµ\n´Ø¬\u0091P\u0088Ô\u00ad\u0019ÏÄKL=ÚBãÑ\u0006\u0010,0y\u0086-å\u0011a,\u0002YqSpÏ¿\u0010ã\u0004Lù×\u0080\u0016äÃ¦\u0088\u009e;Z\u009d\u0084\u0010\t\u0097K»A\u008d[é\u00ad\u0096Úk\u008f\u009548H\u000f\u0019ç8\u0083\u000bÈðS\u0006ô{M\u009b#SÀØmà\u0001\u0091òú\u008ct\nS«<£üÝÑÓcU\u0086Åíä4 \u0087ê³Ï\u007f?\u0005\u008fJWÓ\u0003\u0092êÉr¹\fQGKf\u000eðÅø\u0014í\f \u0010$;ÆùI\u009a\u008eâÉ\u009c\u0095ªçZ_\u009bè%ÿ30[-_uêÝ6¾*å\u0010\u0002,%Ç\u008cÇM\u0017õAð\u0006\u0017)\u0086ÿ má\rCú^4tH\u00834\u0015¾Ì%Æi\u001ev.È\u001a\u009a\u00adæÀª`T9Ö^";
      int var19 = "{¦ÐI´#\u0084CªËì{\u000f\u0013là¬\u0002\u0010\u0011\u0018\u0086Õ/>ÃEÛ?±<ø?:ºà\u0099çöi@ÄWÊÐ{nÊ\u007f>KÈò!¤\u001a\u0004\u0084Wd\u0090\u0082ø¸xIÆtË\u0004òµÐ»bIHsÀAñË\u008fF7\u0084\u0089¤\u0002Ì**u\u0088KZ,\u0093\tyR\"Ø\u0011\u0014 \u007f\u0002V»Sçì\u0011»¼ù)Z×~û\u009b\u008fj\u009c(Éôñÿ\f\u0082µZ\u0082¼\u0098\u0010\u008c9> dôþ9\"ëÐ*\u009f9\u0093\u0086HI]ú°\u0095\u008f£\u0095^q\u008a*{\u001dJ\u0019BÒî±Û\u009c50º½¤\u008e7=\u009e\u009eÒ®¸r2D\u001e\u0017Ib&õ7\u0083æ ¿Äw \u001d\u0017ýÄ8 D/ì·\u0003O\u0091åh¬¦\u0018\u0091ò@\u009e¸0±\rÊ\u009aíà\u0099\u008fÞàí®nx\u008e\u0004Ç¡\u0000\u0019È\u0084ç\u0099\u0097Þ9\u0081à\u008fÏ\u001dÚ|\u008a\u001f\t\u0012\u008eDôÅ\u0006r½v¤AÍµt\u0006_\u0013W».±\u0003\u0013\u0082\u0010aaÁ\u0083Ç\u000f:\u008e\u009c\u009e\u0094Þ\u0094p\u0016à ´,\u0087òÉÆ'°0BÐ\u0090\u0099È°\u0004\tähöhNb²\u0086ì\u0091ßÎ\b¤\u001a@Åý\u000b\u0005já\u0014\u009bÆõ\u009f\u009cõ\b&Ûã>Um*\u0082Ç\u001dl\u0080öôu)ö\u008c¿\u009c@Z\u009dÇAÇ\u0004³É\u0000¥\"E\u0014M´j2Ö×\u0096¿\u009fu\u0011á\u0091l\u0088\u0083 «\u0000\u001b\u008c)Ëø,»\u0081~ÏjWaþ½³\u000flR¹J:C ÄxÉt\u0000}\u0018\u0004\t»\u000f@q\u000b\u0085GU|À\r\u008eP!ã\u0082=¨Ñ\u008cI\u007f H¨j\u008fQéý\u0013{ª8ýôCù³}Éä0ÖÖ1\"Ü\u00135\u0082]«L9\u0010\u0012\u0091_À\u0015\u0086¾5Y\b\u0083\u0084\u00ad\u008e\u00ad\u0081 \u0016[Àpaûïÿ\u0091\u008fÝ\u0000|!m^¸Äß'\u0087ô\u0088\u0086\bx\u0001\u008c\u0088\u001a5|\u0010ÀW\u0090ùz\u0007\u0001zk?ë\u0086Í±{¡HØÇ´-v\f\u009aTÉ\u001c\nÔ\u008dfï\u0011-]õÞî/å\u0082\u009cì»292¶[Ã\n(+\u0086½É¾ü(\u001cÙ(\u0086\u001d5g%lµ\n´Ø¬\u0091P\u0088Ô\u00ad\u0019ÏÄKL=ÚBãÑ\u0006\u0010,0y\u0086-å\u0011a,\u0002YqSpÏ¿\u0010ã\u0004Lù×\u0080\u0016äÃ¦\u0088\u009e;Z\u009d\u0084\u0010\t\u0097K»A\u008d[é\u00ad\u0096Úk\u008f\u009548H\u000f\u0019ç8\u0083\u000bÈðS\u0006ô{M\u009b#SÀØmà\u0001\u0091òú\u008ct\nS«<£üÝÑÓcU\u0086Åíä4 \u0087ê³Ï\u007f?\u0005\u008fJWÓ\u0003\u0092êÉr¹\fQGKf\u000eðÅø\u0014í\f \u0010$;ÆùI\u009a\u008eâÉ\u009c\u0095ªçZ_\u009bè%ÿ30[-_uêÝ6¾*å\u0010\u0002,%Ç\u008cÇM\u0017õAð\u0006\u0017)\u0086ÿ má\rCú^4tH\u00834\u0015¾Ì%Æi\u001ev.È\u001a\u009a\u00adæÀª`T9Ö^"
         .length();
      char var16 = '(';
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
                     c = new String[25];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "°Pí±_\u001c£\u000b\u0012nµ\r\u0016\u0090¸6\u0011£G\u0094¤ºÜ\u0004";
                     int var5 = "°Pí±_\u001c£\u000b\u0012nµ\r\u0016\u0090¸6\u0011£G\u0094¤ºÜ\u0004".length();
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
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "{<!S\u009aè\nC\u008b?\u0096 ð*\u007f\u009e";
                                 var5 = "{<!S\u009aè\nC\u008b?\u0096 ð*\u007f\u009e".length();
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

                  var17 = "\u0010u\u009bk*\u0084\\Áå@ÉO\u0081\u0094eË\u008c\u0085¶S\u001b×Þàî\u0096Û°·\u0010^=\u0018Cîé\u0091\u0095¦îÚ<\u0004d*bò\nY\u0005o\u0082ä\u008cÜøÙ";
                  var19 = "\u0010u\u009bk*\u0084\\Áå@ÉO\u0081\u0094eË\u008c\u0085¶S\u001b×Þàî\u0096Û°·\u0010^=\u0018Cîé\u0091\u0095¦îÚ<\u0004d*bò\nY\u0005o\u0082ä\u008cÜøÙ"
                     .length();
                  var16 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17413;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_03EAC8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_03EAC8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7471;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_03EAC8", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_03EAC8" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 19;
               case 1 -> 49;
               case 2 -> 10;
               case 3 -> 20;
               case 4 -> 14;
               case 5 -> 62;
               case 6 -> 40;
               case 7 -> 55;
               case 8 -> 8;
               case 9 -> 63;
               case 10 -> 44;
               case 11 -> 33;
               case 12 -> 1;
               case 13 -> 16;
               case 14 -> 26;
               case 15 -> 3;
               case 16 -> 31;
               case 17 -> 54;
               case 18 -> 56;
               case 19 -> 30;
               case 20 -> 7;
               case 21 -> 18;
               case 22 -> 17;
               case 23 -> 36;
               case 24 -> 23;
               case 25 -> 21;
               case 26 -> 22;
               case 27 -> 38;
               case 28 -> 29;
               case 29 -> 34;
               case 30 -> 2;
               case 31 -> 12;
               case 32 -> 53;
               case 33 -> 42;
               case 34 -> 43;
               case 35 -> 52;
               case 36 -> 4;
               case 37 -> 57;
               case 38 -> 0;
               case 39 -> 48;
               case 40 -> 32;
               case 41 -> 24;
               case 42 -> 58;
               case 43 -> 9;
               case 44 -> 37;
               case 45 -> 61;
               case 46 -> 47;
               case 47 -> 41;
               case 48 -> 11;
               case 49 -> 50;
               case 50 -> 6;
               case 51 -> 13;
               case 52 -> 59;
               case 53 -> 28;
               case 54 -> 45;
               case 55 -> 15;
               case 56 -> 5;
               case 57 -> 60;
               case 58 -> 46;
               case 59 -> 39;
               case 60 -> 27;
               case 61 -> 35;
               case 62 -> 51;
               default -> 25;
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
      j[0] = "j%]\u000f\u000e\u001ev?_S\u0014\nf<\u0014B\u0013\u0019`yID\b\u001fl9]\u000f/\u000eq#SO\u001b";
      j[1] = "\u0000ZJm\u000f^\u000bU[\"nP\u0000^_x";
      j[2] = "\u0002@ZbI\u0005\tOK-%\u0006\u0007MIb\t";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = "\u007f(\u001a9I\u000ec2\u0018eS\u001as1StW\u0012u4\t9R\u0016`6Sǧ";
      j[5] = "9l;\u007fx\u00119l,#t\u001e#',=t\u000b$V~d$";
      j[6] = "8A\u0003\u0002\u000eP$[\u0001^\u0014D4XJO\u0010L2]\u0010\u0002\u0015H'_JƁ";
      j[7] = "\bX";
      j[8] = "[\u0007|2e\u0018G\u001d~n\u007f\fW\u001e5\u007fx\u001fQ[~jr\u0003@[oeg\b\u001a0myy\u0019w\u0014u\u007fr\u0001X\u0014ypr";
      j[9] = void.class;
      k[9] = "java/lang/Void";
      j[10] = "\u0011@\u0016UO;\u0011@\u0001\tC4\u000b\u000b\u0001\u0017C!\fzSI\u001be";
      j[11] = "[o/\u001d7?Gu-A-+WvfP*8Q3;V1>]s/\u001d\u0007%[q-R+\u0019Qi<Z+-";
      j[12] = "\t\u0002rA\u000e'\t\u0002e\u001d\u0002(\u0013Ie\u0003\u0002=\u001487XZx";
      j[13] = "1\u0000\u0017hr*1\u0000\u00004~%+K\u0000*~0,:Rq&z";
      j[14] = "\\LF\u0019\f7\\LQE\u00008F\u0007Q[\u0000-Av\u0003\u0005Wf";
      j[15] = "\n\u0018Oi\u001dR\n\u0018X5\u0011]\u0010SX+\u0011H\u0017\"\fsF";
      j[16] = "G,\"!?\"G,5}3-]g5c38Z\u0016e>b";
      j[17] = "\u001f\fub'k\u0003\u0016w>=\u007f\u0013\u0015</9w\u0015\u0010fb<s\u0000\u0012<ң";
      j[18] = "f7oh?Af7x43N||x*3[{\r-ud";
      j[19] = "}\u0004.N,Y}\u00049\u0012 VgO9\f C`>kVt\u0007";
      j[20] = "=$Cec-=$T9o\"'oT'o7 \u001e\u0006y8}";
      j[21] = ")\u0000gl\u001b )\u0000p0\u0017/3Kp.\u0017:4:\"uO{";
      j[22] = "\"j.ax]>p,=bI.sg,eZ(6:*~\\$v.aOF8u\u001a*~\\$v.";
      j[23] = "3%OSA\u000b3%X\u000fM\u0004)nX\u0011M\u0011.\u001f\nE\u001cP";
      j[24] = "4GpRR<(]r\u000eH(8^9\u001fL >[cRA92\u001bP\u0010O+:Yd";
      j[25] = "-\u001b;8rD\u0004\"'\"p\u0018\u001e67!;\t\u0019%1df\u000f\u0002#=$rD%2 >|\u0004\u0011l";
      j[26] = "\u0000r\u000f)L\u000e\u000b}\u001ef+\f\u001ev\u001e-\u0010";
      j[27] = int.class;
      k[27] = "java/lang/Integer";
      j[28] = "KO\u001evw/WU\u001c*m;GVW;i3AS\rvd*M\u0013\u001f=d.QO\u001cvh5@H\u0015=+\u0017KY\f4`\u0019EI\u001c?j(]";
      j[29] = "_~\u0006\u0014\u007fxCd\u0004HelSgOYadUb\u0015\u0014d`@`Oβ";
      j[30] = "oVEoi+dYT \u00143w^]i";
      j[31] = "$\u001c%(gR8\u0006't}F(\u0005leyN.\u00006(tW\"@$ctS>\u001c'(xH/\u001b.c;j$\n7jp";
      j[32] = "}HU i~TqI:k\"NeY9 3Iv_|}5RpS<i~uaN&g>A?";
      j[33] = "0\nbb)\u007f,\u0010`>3k<\u0013+/4x:Vv)/~6\u0016bb\u0015\u007f2\u001a`>\bo+\fl\"<";
      j[34] = "\u0016+I`<F\n1K<&R\u001a2\u0000-\"Z\u001c7Z`'^\t5\u0000ɉ";
      j[35] = "Y\u0001\u00138f\u0016E\u001b\u0011d|\u0002U\u0018Zux\nS\u001d\u00008ы";
      j[36] = ";pk\u0002 3'ji^:'7i\"O>/1lx\u0002;+$n\"Ƅ";
      j[37] = "Sa\u0015\u000f\u0018WO{\u0017S\u0002C_x\\B\u0006KY}\u0006\u000f\u0003OL\u007f\\Ѿ";
      j[38] = "}s\u000eVk'ai\f\nq3qjG\u001bu;wo\u001dVx\"{/\u001a\u0001j&wlG1_;wm\r*|5{r\u001d\n`vSb\n\u001dj!}s";
      j[39] = "#|uL\u000b\u0005(sd\u0003c\u0005&|w";
      j[40] = float.class;
      k[40] = "java/lang/Float";
      j[41] = "\u0002u:c\u007fq\u001eo8?ee\u000els.am\bi)cdi\u001dksѠ";
      j[42] = double.class;
      k[42] = "java/lang/Double";
      j[43] = "\u001b\u000fWD\u0001*\u0005\u0007M\u000bI*\u001f\rUL@1_,NJC:\u0010\u0000rP_/\u001d\u0007DW";
      j[44] = "`\u0017\\Bns|\r^\u001etgl\u000e\u0015\u000fpoj\u000bOB}vfKN\u00052Cc\u0000V\trrM\u0004H\t";
      j[45] = "\u0017J\u0016x\u0010\u0007\u0017J\u0001$\u001c\b\r\u0001\u0001:\u001c\u001d\npPcK_";
      j[46] = "Xz\u000f,!LXz\u0018p-CB1\u0018n-VE@J;\u007f\u0011";
      j[47] = "@l%'Q\u0004\\v'{K\u0010LuljO\u0018Jp6'B\u0001F07}J\u001d\\0\u000b}F\u001czj+eP";
      j[48] = "v'\u0003Ut\u0007j=\u0001\tn\u0013z>J\u0018j\u001b|;\u0010Ug\u0002p{6\u000eu\u001a|',\u001ae\u0019X\u0005-";
      j[49] = "F{\u0001ha`Za\u00034{tJbH%\u007f|Lg\u0012hre@'\u0015?`aLdH\u000fAz]h\u0012/|{dh\b'tp[";
      j[50] = "\u001dz\u0018E\u0014V\u0001`\u001a\u0019\u000eB\u0011cQ\b\nJ\u0017f\u000bE\u000fN\u0002dQɳ";
      j[51] = "8:A7j\u001c$ Ckp\b4#\bzt\u00002&R7y\u0019>f@|y\u001d\":C7u\u00063=J|6=8/Au}\b5$CTw\r\"$C";
      j[52] = "?UBusr#O@)if3L\u000b8mn5IQuhj K\u000bю";
      j[53] = "\\b[#]x@xY\u007fGlP{\u0012n@\u007fV>IyFa@>hdBhA";
      j[54] = "2Mi\u000b|).WkWf=>T Fb58Qz\u000bo,4\u0011oFm9.LaW}r8QzLz%svCLv53sgSg2:z`Qg($";
      j[55] = "&5(\u001f\u007f3:/*Ce'*,aRa/,);\u001fl6 i<H~2,*ax^#;1*C^2(3*";
      j[56] = "ZMHW{SQBY\u0018\u0018^DD";
      j[57] = "T\u0010\u0014\u0006\u0003aH\n\u0016Z\u0019uX\t]K\u001d}^\f\u0007\u0006\u0018yK\u000e]ȗ";
      j[58] = "ej\u001c\\\u0001dej\u000b\u0000\rk\u007f!\u000b\u001e\r~xPYA\\4";
      j[59] = "jVp}\u0013!vLr!\t5fO90\r=`Jc}\u0000$l\nb'\b8v\n@<\u00138aqc:\r'";
      j[60] = "v-\u0005|\u00014h%\u001f3c(o8";
      j[61] = "]\u001740\u0006\u0018A\r6l\u001c\fQ\u000e}}\u0018\u0004W\u000b'0\u0015\u001d[K g\u0007\u0019W\b}W&\b^\u0004'w\u001b\u0003\u007f\u0004=\u007f\u0013\b@";
      j[62] = "T\\%8w{T\\2d{tN\u00172z{aIfc%\"";
      j[63] = "c9c\u0012 nc9tN,ayrtP,t~\u0003%\b~";
      j[64] = "{3#~+\u0014e;91L\u0015t 4kj\u0013";
      j[65] = "0\u0014a\u001d\u0005},\u000ecA\u001fi<\r(P\u001ba:\br\u001dб";
      j[66] = "\u0005\u0015\bQ\\Y\u0019\u000f\n\rFM\t\fA\u001cBE\u000f\t\u001bQl";
      j[67] = "Qfhvn]\\ms\u007f\u0001C\fzi}mq^71&\u0001\u0017\u000b9ujj@Yhc\u001a;AQl`k<]\u0002a\t";
      j[68] = "p3d\u001d!Avq%&*Aq\u0016!L\u0018@a1=@,V\u001d(mY.Sx,,D>-#-5J~Ha<0^C";
      j[69] = "->H&J\\{{A/A qoZ-_LC<\u001ev\u0002 o<\u00195W\u001et;L48";
      j[70] = ">ioJ:2ml0QU\u0006\u001bL\u001dr\tM>ioJ:2ml0Q";
      j[71] = "\u000b_qI6]\u0012S3\f\u0007Bh^}\u0011zK\u0014AdIy:\u000bMj\u000bvF\u0014T2\b\u0007";
      j[72] = "TB\u00166\u001eWC\u0004\u000b1~OPD\t5\u0012}\u0003\u0000Vc~\u001bW\u0007\u0015\"\u0015L\u0005V\u0003R";
      j[73] = "\u001aE\u0006)01\r\u0003\u001b.P)\u001eC\u0019*<\u001bL\u0004CpPv\u0014\u000f\u0013$!q\b\\\u001eM";
      j[74] = "\u0007\rOo]?\u0005\u0016E'9iY\u0015FpPe`\u001bF`T\u0003\u0004\u0015\u0012wPr\u0003\tAz9";
      j[75] = "?N<ReGaJ1\u0006\u0003Ґ\u0004H2\u000eyX<H.\u0006a";
      j[76] = "5aqw7mq3u|Eƌ\taa)8(1drr:\u0016";
      j[77] = "\u0001x:4\u0003=\u0016>'3c%\u0005~%7\u000f\u0017V;}lc)Xp%2\u001f9\u0005>'P] \u0001nx5\u001f1\u0004zE";
      j[78] = "$H\u001a,\u000f\u000fzL\u0017xi˝\u001fO\u0017(\u0015\ro\u0000\u0019i\u000f";
      j[79] = "n+wk\u001d\u0002=j$z\u001a2ȝ\u0013's\u0011X>b oBUW";
      j[80] = "\"1:C#\n5w'DC\u0012&7%@/ vt\u007f\u0017CM,{/N2J0(\"'}\u0017\"'xB?\u0006'3E";
      j[81] = "\u000e >x\n\u0010\u0019f#\u007fj\b\n&!{\u0006:Zd{ jW\u0000j+u\u001bP\u001c9&\u001c";
      j[82] = "5\u0006+\u001a\u007fO\"@6\u001d\u001fW1\u00004\u0019sebDoD\u001fIbC,\u0011!Re\u0016-~";
      j[83] = "S\u0000K]@`\u0005G\u001e\u0000=ȏ4\u0001\u0012WW4E\u0006\u000e\u0004Z]";
      j[84] = "'-\u0002aC,%6\b)'nw6\u0012~`~\u001eh\b#Myoo\u0014p@\u0010'-\u0002aC,%6\b)'";
      j[85] = "_\"K9g\u001e\u0001&Fm\u0001Ȃd%F=}\u001c\u0014jH|gs";
      j[86] = "`\u0014*C.2pIdAL hI<O\u001bs9\u001ch#%~{D:_5#5F";
      j[87] = "`D;8\u0011?~\u0013cm|\"`D|0\u0019.`So9|?aHb;\u00188tQw]\u001a(;Jk!\u0004\u007fc\u001f\u0006";
      j[88] = "b./A{a!?!\u0017\u0011~w-<\u001d|\u0002.\":\u0015,gl3?\u0001\u0011";
      j[89] = "\fp\u0004v%{Z5\r\u007f.\u0007P!\u0016}0kbrR#h\u0007NrUe89Uu\u0000dW";
      j[90] = "{\r\rV\u0004Y%\t\u0000\u0002bʕ@R\u001aU\u0007Y<LM\rR";
      j[91] = "~\u0002m\u001d=g`U5HP`u\u0015\u000e\u0019+zr\b4\u0019,j\u0018\u0014n\u0018.p)P1@l\u001b~\u0002m\u001d=g`U5HP";
      j[92] = "8=\u0018\u0016`wf9\u0015B\u0006҅\u0003;\u0016J|h;;\nBd";
      j[93] = "\u0012_l[&L\u000b\u0004y\u0005[ϡu[t\u001b`T\u0010B/\u000e>";
      j[94] = "pT>\u001a?r.P3NYԯK\u000b)\u0019<r7\u0015~Ai";
      j[95] = "\u007f(63Wv0o/6o6\u0001p;*\u0012k}o\"r\u0011\u001abc,0\u001ef}zt3o";
      j[96] = "r!l\u0017W3egq\u00107+v's\u0014[\u0019$a,B75%dk\u001c\t.\"1js";
      j[97] = "),K81\u001df\"\n\"^\bz!\u0011#2:*aN{^\u0013|%\u001d+$\u0006s3@D";
      j[98] = "jBQec\u00184F\\1\u0005ѰQ\u0015JcuK1\u001c\u0013!f";
      j[99] = "0\u001c_4/Lc\u001e\u0004$w'fL\u0018\u0007-[h]\u0005'0'0\u001c\u0003u$_7]\u0015#p'";
      j[100] = "75!\u0004\u001b\u0011wc!G\u0016*hh3@x\u00137k$Q\u0001\u0015`d#<";
      j[101] = "3Duhe_e\u0003 5\u0018\fTA:hd\r$\u000e4)~bn\u0018{8q\u0013i\u0004(5\u0018";
      j[102] = "\u007fGMu6B!C@!PЦDAC)*]|A_!2";
      j[103] = "|=w\rr,jj+\u0004M$u4u\u001a13b\u0000y\u001d1?~4oa(og6j\u0004,.z&\u0014_-7tfq\u001d<2`[";
      j[104] = "-q\rD\u001crdoH\u001c#c0pmA_e!mP@fe;eXKY\f,4FE@7`2K@#";
      j[105] = "A\u0019,h0aAR%6ZsN\u0006'j\r-\u0015V~\u00067y\u0015W&e0'\u0017[";
      j[106] = "pK\u001a$\u0002~0\u001d\u001ag\u000fE)\u0012\u0003Z\f55{B{Q/ \nEg\u0002\"I";
      j[107] = "Y\u0019\u001bq\u001fO\u0007\u001d\u0016%yϾbF\fr\u001cO\u001eX[*I";
      j[108] = "F\u0001%\u0005\u001f\u0007\u0018\u0005(Qyɬ}\u0007+Y\u0003\u0018E\u00077Q\u001b";
      j[109] = "nif\u00188*k=cYkP-<b\u0004+Pi1p\u0005j5+ u\u0011W";
      j[110] = "{1O\u001c\u0002\tp.N]x\u0004y.GD\u0003i9j@G\u0015\u0010?=O@xSgcDI\tT{0I ";
      j[111] = "gv\fn4\u0011xaN5V\u0005tuL3\u0011\u0015\u001dj\u000fa.\u0014#q\b4/{gv\fn4\u0011xaN5V";
      j[112] = "w2JQ\u0015t!u\u001f\fhх\u00103\u0013[\u0002 a4\u000f\b\u000fI*nD\u0001\u00018-r\u0017\fh.+7N\u0016Uxlb\u0013k";
      j[113] = "4V3\u0016^g(\u000b#YbēF\u0019r\u0015\u001d*7\u0005/\u0005R";
      j[114] = "[M\rL`z\u0005I\u0000\u0018\u0006Ҏ`K\u0003\u0010|eXK\u001f\u0018d";
      j[115] = "Q\u0015?S}a\u0018\u000bz\u000bBpL\u0014_\\&v]\tbW\u0007vG\u0001j\\8\u001f\u0018ViC{aM\u0018n_s\u001f";
      j[116] = "\ror}\u000e;\u000b1e9LGQ=n\u0002Ey\u000b,q<^~^-\u001ey\u0000xL; b\u0007-MTe<\u0001?[j~;T>4";
      j[117] = "%dC=Q)%'Wbn/#aLb\u0002\u001dt,\u0016=n5.&\u0014:\u0003q3$Q\u0005";
      j[118] = "A|HD\tn\u001fxE\u0010oƩz\u007fSJ\u0005j\u000bxO\u0019\b\u0003";
      j[119] = "6V5\u0016j\u001duG;@\u0000\u001f?f.Ao\u001a)VI\u0014gN.S8\u0013{\u001d#:";
      j[120] = "|q\f\t/\u001d\"u\u0001]IɣGw\u0002U3\u0002\u007fw\u001e]+";
      j[121] = "X\u001cU?77\u0006\u0018XkQѕc\u001bX;-5\u0013TVz7Z]E@ml?\u001fTEyQ";
      j[122] = "De^]A\u0003\u001aaS\t'Ŗ\u007fcP\u0001]\u001cGcL\tE";
      j[123] = "`F\u001535j=\u0001\u0011(y\n6\u0012\u0006\u001e;v0\u0014\u0019\f;p4\u0019\u0015+'V8\u0014\u0019:=\n8\u0003\u0016>%6)\u001e\u0003fG";
      j[124] = "v>85\u000b*eg79j>~`.3-.\u0017e/2\u0003\"+t2'[@v>85\u000b*eg79j";
      j[125] = "\u001a\u0001'\u007f=$\rG:x]<\u001e\u00078|1\u000eL@e$]i\u0013\u001a4t&d\u0018\u0001=\u001b";
      j[126] = "wc\u0016}s,q!WF~-fCG\"l-\u001a$\u0017(v-c\"@'q@";
      j[127] = "G^_\u000bddO\u0006\u0018\rt\u001a\u0011\tX7^A~\u001f\u001aT~u@\u0004\u001d\u0001\u007f\u001a";
      j[128] = "\"rdpP\u0006&#a~0\u000f)!}rgXwr \u001e[\u0018't&}[[3+";
      j[129] = "usa%D\u0007u0uz{\u0001svnz\u00173$;7,{\ben~x\u0003\u0006q`h\u001d\u0012Tljla\u0002\t\"h\u000epC\u0018.psq\u0004\u0018\"\n";
      j[130] = "FOb7-l]Nl0L[d0N\n\bL-\u001d6#5dD\u00067-2";
      j[131] = "0hFLZi7)P\u001a\u000e\u0011h)L\t\\mn/!J\u0005s16\u001a\nSsr;!";
      j[132] = "MeI\u0015\u0016\u0002\u000eiQM\u007fI\u001dhp\u001c\u0019Y\u001dp_\u0018\u00132Js\u000b\u001f\u0016CMoX\u0012\u007f\f\u0010}WH\u001aN\u0001xCu";
      j[133] = "/C!\u0005)JcE,\u0000J\f&\u00179\u001a'+9\u00079\u001a+\u00168{n\u0017p\r1\u000b!\u00191\u0017^\u0000nY2\u001e`\u001bi\f3q`\u001b9\nw\u0014\"\n<\u001eJ";
      j[134] = "\u0019K^*T\u0014\r\u0018^:.\u001c\u001a\u0016_3G\u001f`\u001bB9G\u0019\\\n_,\u001f{";
      j[135] = "\t\nk\u001eC\nW\u000efJ%Š2\feB_\u0015\n\fyJG";
      j[136] = "\u007fp>5U@!t3a3҂D.y5\tPyx>`T";
      j[137] = "u\\\u0003.\u0013wl\u0007\u0016pnƎ\u0012G\u001az\u0001k}D\u0002\u007f\u0017\u0012";
      j[138] = "\u000bvn\by.Urc\\\u001fþ0v*In,Js~L/\u007f";
      j[139] = "l|wD}1|!9F\u001f#d!aHHp5u=$v}w,gXf 9.";
      j[140] = "~b\u001e\u001c\u0004\u001a f\u0013HbХE=\t\u001f\u0007\u001a9#^GR";
      j[141] = "V\u0007\u000bJri\u001a\u0001\u0006O\u00113\\{\u001dNr3AP3U\u0011lV\u0005\u0006Fa#XD\u001c)+5\u0017U\u0013X,)DXz";
      j[142] = "tr1CP3*v<\u00176իOt?\u001fL,wt#\u0017T";
      j[143] = "\u001dxJP+iC|G\u0004Mƙ&/QV=:F&\b\u0014.";
      j[144] = "<#\"!@;#4`z\"?\"#vm|8\"9r\u0011Yoy<p/Bh,=\u001f";
      j[145] = "d|eO\u0002Od?q\u0010=Ibyj\u0010Q{543G=@taz\u0012EN`olw\u0003]5ye\u0007LStc\nI]Ec8o\u000bL@w\u0005";
      j[146] = "D>\u0001g>\u001fQ1\u0017:Q\nW)\"w+\u0004\\:yh!\u0002G$\u0005w8ZDU";
      j[147] = "<\u001eg+:\u00108Ob%Z\u00197M~)\rNi\u001a&E3\r)Dz8$K4C";
      j[148] = "()E^*{{h\u0016O-Kԝ\u0011\u0015F&!x`\u0012Zu,\u0011";
      j[149] = "C\u0006<W3E\u0016H;K;;\u001bC\u001dCg^\u000b83UmF\u000bD,L5Ez\u00027\u0015`R\u000b\u0005+Fm;";
      j[150] = "E0 kt\u001a\u0001-\".K\u0019[=\u007f?\u001cF\u0000i*S4\u0017\u0001h$>p\n\u0003-";
      j[151] = "VM'\u007f?\u0003PR:mZ\u0012Rp0t7\u001evX4h=\u0015)\u00047/&\u0003BSe~0s\u0013Rmz3\u0002\u0014N>wZ";
      j[152] = "N5\t\u0018R\t]l\u0006\u00143\u0002Is<\u001aW\u001eB\u000f\u0003\u000f_\nM3\u0012\u0012JR/";
      j[153] = "\u000fey01KM#}jr(ѝ^&i.JO=d/*\u0010\f";
      j[154] = "$\fua\u0011Qs^$wa_x\u001a*z\rm._w\"]:x\u0002p!\u0004Y\u007f\\r-a\u0000rV t\u0010\u0007n\u0005-\u001d";
      j[155] = "+MiB,U%YgTIH*JmU%zz\n2\rIS,Na]3F#X<2";
      j[156] = "0\n\u0018dA,'L\u0005c!44\f\u0007gM\u0006gI^=!k>@\riPl\"\u0013\u0000\u0000";
      j[157] = "\u0006:\taTTX>\u000452ţ=m\u0012gB\u0007]dK%Q";
      j[158] = "U^\u0010i($I\u0003\u0000&\u0014Ԏ'Y\u000b&~<V^\u0017usU";
      j[159] = "5\r$XT}n\u0005oE\u0004\fʢd-\u001a\u001cv}\u0018z\u001c[hhd.BTfe\u0015)^\u0007k\f\u001f*\u001a\u001cc2\u0004-O\u001d\f";
      j[160] = " \u001di4S94Ni$)\u001f\u001fcM\u0006)/hLv1F;;Lf";
      j[161] = "C_!\u0019`\t@G$\u000f\u0019\u001cVR/\re\u000bAs/\u001b}\n;\u0004w\u0018~\u000bB\u0002 \u0017yfXM)\u000bh\u001aGTq\b\u0019\u001f]^0Hw\bPY#v'\u0006RQs\u0013e\u0017WEN";
      j[162] = "W8^_[?\t<S\u000b=αl:\u001b\u001d\u00034\u0001d\u001f\u0010W";
      j[163] = "\u0015<8+\u001aqC{mvgđr=a!\r%\u0003:}r\u0000L\u0015<8+\u001aqC{mvg";
      j[164] = "dU9\u0001(\u001doJ8@R!^|\u001b=)\u001f~\u000b\"]\"\u0000\u007fJ";
      j[165] = "\u0004 S~O\u0002XtO>NfXrI%S\nj&\r}\tf\u0004 M?E\u001aS&\n!Pf";
      j[166] = "\u000bD\u0006\u0006T(\u0010E\b\u00015\u001a-$62s\u001d!4/\u007f^x\r\u0004\n\u0016Ey\u0003\u0003";
      j[167] = "\u0002 !{\u0006sV~~|\u0000\u001aƕ\u0011/vDfTa`x\u0005|;j/8\u0006u\u0005q(m\u0007\u001a";
      j[168] = "`\u007f[U \bk`Z\u0014Z-FYf(\u0002,ZP`i!\nz!@\t*\u0015{`";
      j[169] = "MBT\u000bs<\u0002L\u0015\u0011\u001c)\u001eO\u000e\u0010p\u001bN\u0003TF\u001cuLUU\fx)\u0018I\u0015\r\u001c";
      j[170] = "35={9\u0019$s |Y\u000173\"x53dw~ YU0p>o2\u0002b!(\u001f";
      j[171] = "UZvd;\u0015L\u0001c:Fǋ2\u0003jo,\u0019C\u0004v<!";
      j[172] = "tyeK5#'86Z2\u0013АA6\fclqqeM0}v";
      j[173] = "VR{Mo \bVv\u0019\t$mPxIg}W\u0015uKuMV\u0014=\u001d9w\u0013\u0019?\u000f\t";
      j[174] = "/1 Ybt\"0:^Z+$\u000f*\r' /h.\\\".";
      j[175] = "K\u0012\u000f^\u001bj\u0015\u0016\u0002\n}Ćp\u0014\u0001\u0002\u0007uH\u0014\u001d\n\u001f";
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
               var12 = D(105609662356553L, 0L);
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
               var23 = D(105609662356553L, 0L);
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
               var23 = D(105609662356553L, 0L);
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
         if (var8 != 'g' && var8 != 'C' && var8 != 'x' && var8 != 243) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_03EAC8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
