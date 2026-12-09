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
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2587;
import net.minecraft.class_2680;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_B1E881 extends ToggleableModule {
   private final BooleanSetting Ƙ;
   private final BooleanSetting Ȱ;
   private final BooleanSetting Ň;
   private final BooleanSetting Ӻ;
   private final BooleanSetting ц;
   private final BooleanSetting Đ;
   private final BooleanSetting ǻ;
   private final BooleanSetting ю;
   private final NumberSetting<Integer> Ä;
   private final NullSetting ɼ;
   private class_2587 Ӈ;
   private final NumberSetting<Float> ƾ;
   private class_1297 ʆ;
   private final BooleanSetting b;
   private final Timer Ť;
   private final BooleanSetting Ԉ;
   private static final long a = C_D10D50.a(-8007534221234281460L, -516357784105104149L, MethodHandles.lookup().lookupClass()).a(124808701971873L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[169];
   private static final String[] l = new String[169];

   private boolean τ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 132589186270700
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 2182481717214207529
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 015: aload 0
      // 016: ldc2_w 2196632482483620341
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: checkcast net/minecraft/class_2382
      // 01f: invokestatic net/minecraft/class_243.method_24955 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 022: astore 0
      // 023: istore 4
      // 025: ldc2_w 2181892799093232711
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02e: ldc2_w 2182653464586055270
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 037: ldc2_w 2195744966376109903
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 040: aload 0
      // 041: ldc2_w 2193972860601465152
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual net/minecraft/class_243.method_10216 ()D
      // 04a: dsub
      // 04b: ldc2_w 2182712309442546453
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: invokestatic java/lang/Math.abs (D)D
      // 054: ldc2_w 3.0
      // 057: dcmpg
      // 058: iload 4
      // 05a: ifeq 13e
      // 05d: ifgt 13a
      // 060: goto 070
      // 063: ldc2_w 2197745637549383762
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: ldc2_w 2181892799093232711
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 079: ldc2_w 2182653464586055270
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 082: ldc2_w 2181605218785984052
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 08b: aload 0
      // 08c: ldc2_w 2194349515024274674
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual net/minecraft/class_243.method_10214 ()D
      // 095: dsub
      // 096: ldc2_w 2182712309442546453
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokestatic java/lang/Math.abs (D)D
      // 09f: ldc2_w 2.0
      // 0a2: dcmpg
      // 0a3: iload 4
      // 0a5: ifeq 13e
      // 0a8: goto 0b8
      // 0ab: ldc2_w 2197745637549383762
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: ifgt 13a
      // 0bb: goto 0cb
      // 0be: ldc2_w 2197745637549383762
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_151
      // 0c7: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ca: athrow
      // 0cb: ldc2_w 2181892799093232711
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d4: ldc2_w 2182653464586055270
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0dd: ldc2_w 2197159079670085942
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 0e6: aload 0
      // 0e7: ldc2_w 2193471986534414190
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual net/minecraft/class_243.method_10215 ()D
      // 0f0: dsub
      // 0f1: ldc2_w 2182712309442546453
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokestatic java/lang/Math.abs (D)D
      // 0fa: ldc2_w 3.0
      // 0fd: dcmpg
      // 0fe: iload 4
      // 100: ifeq 13e
      // 103: goto 113
      // 106: ldc2_w 2197745637549383762
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: ifgt 13a
      // 116: goto 126
      // 119: ldc2_w 2197745637549383762
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: bipush 3
      // 127: bipush 5
      // 128: iand
      // 129: dup
      // 12a: dup
      // 12b: pop2
      // 12c: ireturn
      // 12d: ldc2_w 2197745637549383762
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: bipush 0
      // 13b: bipush 1
      // 13c: dup
      // 13d: pop2
      // 13e: ireturn
   }

   private void ΐ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 83168652921093
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -3269639517051081816
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: iload 3
      // 018: ifne 09d
      // 01b: ldc2_w -3267692766346043969
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/Module_B1E881.ǻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 024: ldc2_w -3271421623502940687
      // 027: lload 1
      // 028: pop2
      // 029: pop2
      // 02a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02d: checkcast java/lang/Boolean
      // 030: ldc2_w -3272563920324119110
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 039: ifeq 08b
      // 03c: goto 04c
      // 03f: ldc2_w -3272211262753116997
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 4
      // 04e: iload 3
      // 04f: ifne 0aa
      // 052: goto 062
      // 055: ldc2_w -3272211262753116997
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: dup
      // 063: ldc2_w -3269697459273337526
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: getfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 06c: ldc2_w -3269571978523129380
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_2587
      // 075: invokevirtual org/rusherhack/client/impl/Module_B1E881.ӵ (Lnet/minecraft/class_2587;)Z
      // 078: ifne 0a8
      // 07b: goto 08b
      // 07e: ldc2_w -3272211262753116997
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 4
      // 08d: goto 09d
      // 090: ldc2_w -3272211262753116997
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: aconst_null
      // 09e: ldc2_w -3269697459273337526
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: putfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 0a7: return
      // 0a8: aload 4
      // 0aa: iload 3
      // 0ab: ifne 1be
      // 0ae: ldc2_w -3269697459273337526
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 0b7: ifnonnull 1bc
      // 0ba: goto 0ca
      // 0bd: ldc2_w -3272211262753116997
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: bipush 4
      // 0cb: bipush 5
      // 0cc: ixor
      // 0cd: dup
      // 0ce: dup
      // 0cf: pop2
      // 0d0: ldc2_w -3269783422385991760
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockEntities (Z)Ljava/util/List;
      // 0d9: ldc2_w -3271612496888797622
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0e4: astore 0
      // 0e5: aload 0
      // 0e6: ldc2_w -3270221682387081283
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f1: ifeq 1a0
      // 0f4: aload 0
      // 0f5: ldc2_w -3270143187533613155
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 100: checkcast net/minecraft/class_2586
      // 103: dup
      // 104: astore 5
      // 106: iload 3
      // 107: ifne 112
      // 10a: instanceof net/minecraft/class_2587
      // 10d: ifeq 0e5
      // 110: aload 5
      // 112: checkcast net/minecraft/class_2587
      // 115: astore 6
      // 117: aload 5
      // 119: ldc2_w -3271274421002865344
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 122: ldc2_w -3273345267560220416
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_2382
      // 12b: invokestatic org/rusherhack/client/C_B160FD.Г (Lnet/minecraft/class_2382;)F
      // 12e: aload 4
      // 130: ldc2_w -3269323266905334835
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: getfield org/rusherhack/client/impl/Module_B1E881.ƾ Lorg/rusherhack/core/setting/NumberSetting;
      // 139: ldc2_w -3271421623502940687
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 142: checkcast java/lang/Float
      // 145: ldc2_w -3268357539793085959
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual java/lang/Float.floatValue ()F
      // 14e: fcmpl
      // 14f: iload 3
      // 150: ifne 188
      // 153: ifle 178
      // 156: goto 166
      // 159: ldc2_w -3272211262753116997
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: aload 4
      // 168: goto 1a2
      // 16b: ldc2_w -3272211262753116997
      // 16e: lload 1
      // 16f: pop2
      // 170: pop2
      // 171: checkcast net/minecraft/class_151
      // 174: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 177: athrow
      // 178: aload 4
      // 17a: aload 6
      // 17c: ldc2_w -3269571978523129380
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_2587
      // 185: invokevirtual org/rusherhack/client/impl/Module_B1E881.ӵ (Lnet/minecraft/class_2587;)Z
      // 188: ifeq 0e5
      // 18b: aload 4
      // 18d: dup
      // 18e: aload 6
      // 190: ldc2_w -3269697459273337526
      // 193: lload 1
      // 194: pop2
      // 195: pop2
      // 196: putfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 199: iload 3
      // 19a: ifne 100
      // 19d: goto 1a2
      // 1a0: aload 4
      // 1a2: ldc2_w -3269697459273337526
      // 1a5: lload 1
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 1ab: ifnonnull 1bc
      // 1ae: return
      // 1af: ldc2_w -3272211262753116997
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: aload 4
      // 1be: dup
      // 1bf: ldc2_w -3269697459273337526
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: getfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 1c8: ldc2_w -3272631477738598241
      // 1cb: lload 1
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 1d1: astore 0
      // 1d2: ldc2_w -3273863648713747953
      // 1d5: lload 1
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: getfield org/rusherhack/client/impl/Module_B1E881.ц Lorg/rusherhack/core/setting/BooleanSetting;
      // 1db: ldc2_w -3271421623502940687
      // 1de: lload 1
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e4: checkcast java/lang/Boolean
      // 1e7: ldc2_w -3272563920324119110
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f0: ifeq 249
      // 1f3: ldc2_w -3270263520180165875
      // 1f6: lload 1
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 1fc: aload 0
      // 1fd: ldc2_w -3268458696932676682
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_2338
      // 206: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;)V 2
      // 20b: ldc2_w -3270263520180165875
      // 20e: lload 1
      // 20f: pop2
      // 210: pop2
      // 211: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 214: aload 0
      // 215: ldc2_w -3273173632711036279
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast net/minecraft/class_2338
      // 21e: invokeinterface org/rusherhack/client/api/system/IRotationManager.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965; 2
      // 223: dup
      // 224: astore 5
      // 226: ldc2_w -3272319171583465948
      // 229: lload 1
      // 22a: pop2
      // 22b: pop2
      // 22c: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 22f: ldc2_w -3268906083322467075
      // 232: lload 1
      // 233: pop2
      // 234: pop2
      // 235: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 238: if_acmpne 26f
      // 23b: return
      // 23c: ldc2_w -3272211262753116997
      // 23f: lload 1
      // 240: pop2
      // 241: pop2
      // 242: checkcast net/minecraft/class_151
      // 245: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 248: athrow
      // 249: new net/minecraft/class_3965
      // 24c: dup
      // 24d: aload 0
      // 24e: ldc2_w -3273068493466908489
      // 251: lload 1
      // 252: pop2
      // 253: pop2
      // 254: checkcast net/minecraft/class_2382
      // 257: invokestatic net/minecraft/class_243.method_24953 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 25a: ldc2_w -3269502321377337848
      // 25d: lload 1
      // 25e: pop2
      // 25f: pop2
      // 260: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 263: aload 0
      // 264: bipush 3
      // 265: bipush 4
      // 266: iand
      // 267: bipush 1
      // 268: dup
      // 269: pop2
      // 26a: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 26d: astore 5
      // 26f: ldc2_w -3265513516115322706
      // 272: lload 1
      // 273: pop2
      // 274: pop2
      // 275: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 278: ldc2_w -3271729392757760484
      // 27b: lload 1
      // 27c: pop2
      // 27d: pop2
      // 27e: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 281: ldc2_w -3265513516115322706
      // 284: lload 1
      // 285: pop2
      // 286: pop2
      // 287: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28a: ldc2_w -3268657914311105905
      // 28d: lload 1
      // 28e: pop2
      // 28f: pop2
      // 290: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 293: ldc2_w -3273806244610489311
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 29c: aload 5
      // 29e: ldc2_w -3267842589615819994
      // 2a1: lload 1
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast net/minecraft/class_3965
      // 2a7: checkcast net/minecraft/class_1268
      // 2aa: checkcast net/minecraft/class_746
      // 2ad: invokevirtual net/minecraft/class_636.method_2896 (Lnet/minecraft/class_746;Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;)Lnet/minecraft/class_1269;
      // 2b0: ldc2_w -3265513516115322706
      // 2b3: lload 1
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b9: ldc2_w -3268657914311105905
      // 2bc: lload 1
      // 2bd: pop2
      // 2be: pop2
      // 2bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c2: ldc2_w -3273806244610489311
      // 2c5: lload 1
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2cb: ldc2_w -3272462673158332425
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: checkcast net/minecraft/class_1268
      // 2d4: invokevirtual net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 2d7: aconst_null
      // 2d8: aload 4
      // 2da: dup_x1
      // 2db: ldc2_w -3270990300624639066
      // 2de: lload 1
      // 2df: pop2
      // 2e0: pop2
      // 2e1: getfield org/rusherhack/client/impl/Module_B1E881.Ť Lorg/rusherhack/core/utils/Timer;
      // 2e4: ldc2_w -3270700393755969379
      // 2e7: lload 1
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 2ed: ldc2_w -3269697459273337526
      // 2f0: lload 1
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: putfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 2f6: pop
      // 2f7: return
   }

   private boolean Ǟ(class_2338 param1, class_2350 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 03: ldc2_w 26122683934206
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4729952950833316293
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: ldc2_w -4728443851226315270
      // 1c: lload 3
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast net/minecraft/class_2338
      // 22: invokevirtual org/rusherhack/client/impl/Module_B1E881.τ (Lnet/minecraft/class_2338;)Z
      // 25: iload 5
      // 27: ifeq 9d
      // 2a: ifne 89
      // 2d: goto 3d
      // 30: ldc2_w -4724951832502665152
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 1
      // 3e: aload 0
      // 3f: aload 2
      // 40: ldc2_w -4725559366316169250
      // 43: lload 3
      // 44: pop2
      // 45: pop2
      // 46: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 49: ldc2_w -4726775468808286121
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_2350
      // 52: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 55: ldc2_w -4728443851226315270
      // 58: lload 3
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_2338
      // 5e: invokevirtual org/rusherhack/client/impl/Module_B1E881.τ (Lnet/minecraft/class_2338;)Z
      // 61: iload 5
      // 63: ifeq a2
      // 66: goto 76
      // 69: ldc2_w -4724951832502665152
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: ifeq 9e
      // 79: goto 89
      // 7c: ldc2_w -4724951832502665152
      // 7f: lload 3
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: bipush 1
      // 8a: dup
      // 8b: dup
      // 8c: pop2
      // 8d: goto 9d
      // 90: ldc2_w -4724951832502665152
      // 93: lload 3
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: ireturn
      // 9e: bipush 0
      // 9f: bipush 1
      // a0: dup
      // a1: pop2
      // a2: ireturn
   }

   private boolean ӡ(class_2680 param1, class_2338 param2, class_2350 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 03: ldc2_w 116718417751764
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 2
      // 0b: astore 0
      // 0c: astore 2
      // 0d: ldc2_w 8452915295810522233
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 17: aload 0
      // 18: ldc2_w 8453232372063936178
      // 1b: lload 4
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 22: astore 0
      // 23: istore 6
      // 25: aload 2
      // 26: aload 1
      // 27: aload 0
      // 28: ldc2_w 8464226088191478154
      // 2b: lload 4
      // 2d: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B1E881.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: iload 6
      // 34: ifne af
      // 37: ifeq 9a
      // 3a: goto 4b
      // 3d: ldc2_w 8450974679682173802
      // 40: lload 4
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 2
      // 4c: aload 1
      // 4d: aload 0
      // 4e: aload 3
      // 4f: ldc2_w 8449048870015184116
      // 52: lload 4
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 59: ldc2_w 8452521084166151037
      // 5c: lload 4
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_2350
      // 63: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 66: ldc2_w 8464226088191478154
      // 69: lload 4
      // 6b: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B1E881.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: iload 6
      // 72: ifne b4
      // 75: goto 86
      // 78: ldc2_w 8450974679682173802
      // 7b: lload 4
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: ifne b0
      // 89: goto 9a
      // 8c: ldc2_w 8450974679682173802
      // 8f: lload 4
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: bipush 1
      // 9b: dup
      // 9c: dup
      // 9d: pop2
      // 9e: goto af
      // a1: ldc2_w 8450974679682173802
      // a4: lload 4
      // a6: pop2
      // a7: pop2
      // a8: checkcast net/minecraft/class_151
      // ab: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae: athrow
      // af: ireturn
      // b0: bipush 0
      // b1: bipush 1
      // b2: dup
      // b3: pop2
      // b4: ireturn
   }

   private boolean ӵ(class_2587 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 94257302789715
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8793675600586619498
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: iload 4
      // 01a: ifeq 083
      // 01d: ifnonnull 044
      // 020: goto 030
      // 023: ldc2_w -8808799887792653331
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: bipush 3
      // 031: bipush 2
      // 032: ishr
      // 033: bipush 1
      // 034: dup
      // 035: pop2
      // 036: ireturn
      // 037: ldc2_w -8808799887792653331
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -8793121180157816840
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -8804936989853569755
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 056: ldc2_w -8795339402181979724
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual net/minecraft/class_638.method_75728 ()Lnet/minecraft/class_12205;
      // 05f: ldc2_w -8794732257138329903
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: getstatic net/minecraft/class_12206.field_63756 Lnet/minecraft/class_12197;
      // 068: aload 0
      // 069: ldc2_w -8808098455123769399
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 072: ldc2_w -8793849653867403241
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_2338
      // 07b: checkcast net/minecraft/class_12197
      // 07e: invokeinterface net/minecraft/class_12204.method_75697 (Lnet/minecraft/class_12197;Lnet/minecraft/class_2338;)Ljava/lang/Object; 3
      // 083: checkcast net/minecraft/class_12195
      // 086: dup
      // 087: astore 5
      // 089: ldc2_w -8806661682593163528
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual net/minecraft/class_12195.comp_5138 ()Z
      // 092: iload 4
      // 094: ifeq 10f
      // 097: ifne 0fb
      // 09a: goto 0aa
      // 09d: ldc2_w -8808799887792653331
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: aload 5
      // 0ac: ldc2_w -8794570680165766233
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual net/minecraft/class_12195.comp_5136 ()Lnet/minecraft/class_12195$class_12196;
      // 0b5: ldc2_w -8793121180157816840
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0be: ldc2_w -8804936989853569755
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0c7: ldc2_w -8807200069122822692
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_1937
      // 0d0: invokevirtual net/minecraft/class_12195$class_12196.method_75646 (Lnet/minecraft/class_1937;)Z
      // 0d3: iload 4
      // 0d5: ifeq 10f
      // 0d8: goto 0e8
      // 0db: ldc2_w -8808799887792653331
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: ifne 110
      // 0eb: goto 0fb
      // 0ee: ldc2_w -8808799887792653331
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: bipush 1
      // 0fd: dup
      // 0fe: pop2
      // 0ff: goto 10f
      // 102: ldc2_w -8808799887792653331
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: ireturn
      // 110: aload 0
      // 111: ldc2_w -8808098455123769399
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 11a: astore 5
      // 11c: ldc2_w -8793121180157816840
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: ldc2_w -8804936989853569755
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 12e: aload 5
      // 130: ldc2_w -8806030906737037928
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_2338
      // 139: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 13c: dup
      // 13d: astore 7
      // 13f: ldc2_w -8807901194473940476
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: getstatic net/minecraft/class_2383.field_11177 Lnet/minecraft/class_2754;
      // 148: ldc2_w -8806452597910442391
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_2769
      // 151: invokevirtual net/minecraft/class_2688.method_11654 (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
      // 154: checkcast net/minecraft/class_2350
      // 157: astore 6
      // 159: aload 0
      // 15a: ldc2_w -8794118505051840313
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual net/minecraft/class_2586.method_11015 ()Z
      // 163: iload 4
      // 165: ifeq 1a3
      // 168: ifeq 18f
      // 16b: goto 17b
      // 16e: ldc2_w -8808799887792653331
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: checkcast net/minecraft/class_151
      // 177: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17a: athrow
      // 17b: bipush 3
      // 17c: bipush 4
      // 17d: iand
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: ireturn
      // 182: ldc2_w -8808799887792653331
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: aload 1
      // 190: aload 5
      // 192: aload 6
      // 194: ldc2_w -8805910153204160269
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_2350
      // 19d: checkcast net/minecraft/class_2338
      // 1a0: invokevirtual org/rusherhack/client/impl/Module_B1E881.Ǟ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 1a3: iload 4
      // 1a5: ifeq 225
      // 1a8: ifeq 211
      // 1ab: goto 1bb
      // 1ae: ldc2_w -8808799887792653331
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: aload 5
      // 1bd: ldc2_w -8807734858675474858
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_2382
      // 1c6: invokestatic org/rusherhack/client/C_B160FD.Г (Lnet/minecraft/class_2382;)F
      // 1c9: aload 1
      // 1ca: ldc2_w -8793531354475180901
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/Module_B1E881.ƾ Lorg/rusherhack/core/setting/NumberSetting;
      // 1d3: ldc2_w -8804663438461893977
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1dc: checkcast java/lang/Float
      // 1df: ldc2_w -8794852499914322257
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual java/lang/Float.floatValue ()F
      // 1e8: fcmpl
      // 1e9: iload 4
      // 1eb: ifeq 23f
      // 1ee: goto 1fe
      // 1f1: ldc2_w -8808799887792653331
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_151
      // 1fa: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fd: athrow
      // 1fe: ifle 226
      // 201: goto 211
      // 204: ldc2_w -8808799887792653331
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: checkcast net/minecraft/class_151
      // 20d: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 210: athrow
      // 211: bipush 0
      // 212: bipush 1
      // 213: dup
      // 214: pop2
      // 215: goto 225
      // 218: ldc2_w -8808799887792653331
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast net/minecraft/class_151
      // 221: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 224: athrow
      // 225: ireturn
      // 226: aload 1
      // 227: aload 7
      // 229: aload 5
      // 22b: aload 6
      // 22d: ldc2_w -8808995504595903227
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: checkcast net/minecraft/class_2350
      // 236: checkcast net/minecraft/class_2338
      // 239: checkcast net/minecraft/class_2680
      // 23c: invokevirtual org/rusherhack/client/impl/Module_B1E881.ӡ (Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 23f: iload 4
      // 241: ifeq 286
      // 244: ifeq 26b
      // 247: goto 257
      // 24a: ldc2_w -8808799887792653331
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: checkcast net/minecraft/class_151
      // 253: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 256: athrow
      // 257: bipush 3
      // 258: bipush 2
      // 259: ishr
      // 25a: bipush 1
      // 25b: dup
      // 25c: pop2
      // 25d: ireturn
      // 25e: ldc2_w -8808799887792653331
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast net/minecraft/class_151
      // 267: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26a: athrow
      // 26b: ldc2_w -8793121180157816840
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 274: ldc2_w -8793987542698887719
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 27d: ldc2_w -8808832427739373281
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 286: iload 4
      // 288: ifeq 33e
      // 28b: ifne 33a
      // 28e: goto 29e
      // 291: ldc2_w -8808799887792653331
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: checkcast net/minecraft/class_151
      // 29a: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29d: athrow
      // 29e: aload 5
      // 2a0: ldc2_w -8808147286366301622
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: checkcast net/minecraft/class_2382
      // 2a9: invokestatic net/minecraft/class_243.method_24955 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 2ac: astore 0
      // 2ad: ldc2_w -8793121180157816840
      // 2b0: lload 2
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b6: ldc2_w -8804936989853569755
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2bf: ldc_w net/minecraft/class_1588
      // 2c2: new net/minecraft/class_238
      // 2c5: dup
      // 2c6: aload 0
      // 2c7: ldc2_w -8805201795750370561
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: invokevirtual net/minecraft/class_243.method_10216 ()D
      // 2d0: ldc2_w 8.0
      // 2d3: dsub
      // 2d4: aload 0
      // 2d5: ldc2_w -8805442793116332211
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual net/minecraft/class_243.method_10214 ()D
      // 2de: ldc2_w 5.0
      // 2e1: dsub
      // 2e2: aload 0
      // 2e3: ldc2_w -8804561420626498351
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: invokevirtual net/minecraft/class_243.method_10215 ()D
      // 2ec: ldc2_w 8.0
      // 2ef: dsub
      // 2f0: aload 0
      // 2f1: ldc2_w -8805201795750370561
      // 2f4: lload 2
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: invokevirtual net/minecraft/class_243.method_10216 ()D
      // 2fa: ldc2_w 8.0
      // 2fd: dadd
      // 2fe: aload 0
      // 2ff: ldc2_w -8805442793116332211
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual net/minecraft/class_243.method_10214 ()D
      // 308: ldc2_w 5.0
      // 30b: dadd
      // 30c: aload 0
      // 30d: ldc2_w -8804561420626498351
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: invokevirtual net/minecraft/class_243.method_10215 ()D
      // 316: ldc2_w 8.0
      // 319: dadd
      // 31a: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 31d: ldc2_w -8793432840003294278
      // 320: lload 2
      // 321: pop2
      // 322: pop2
      // 323: checkcast net/minecraft/class_238
      // 326: checkcast java/lang/Class
      // 329: invokeinterface net/minecraft/class_1924.method_18467 (Ljava/lang/Class;Lnet/minecraft/class_238;)Ljava/util/List; 3
      // 32e: ldc2_w -8794310575463980836
      // 331: lload 2
      // 332: pop2
      // 333: pop2
      // 334: invokeinterface java/util/List.isEmpty ()Z 1
      // 339: ireturn
      // 33a: bipush 1
      // 33b: dup
      // 33c: dup
      // 33d: pop2
      // 33e: ireturn
   }

   private boolean ƚ(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 19058080728516
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7034109913107341823
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 01b: ldc2_w -7030178171457121169
      // 01e: lload 2
      // 01f: pop2
      // 020: pop2
      // 021: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 024: ldc2_w -7033991495777128882
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02d: ldc2_w -7036821669513917054
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast net/minecraft/class_1297
      // 036: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinEntity.invokeCanAddPassenger (Lnet/minecraft/class_1297;)Z 2
      // 03b: iload 4
      // 03d: ifeq 06b
      // 040: ifne 067
      // 043: goto 053
      // 046: ldc2_w -7036980241504198534
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: bipush 2
      // 054: bipush 5
      // 055: iand
      // 056: bipush 1
      // 057: dup
      // 058: pop2
      // 059: ireturn
      // 05a: ldc2_w -7036980241504198534
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: aload 0
      // 068: instanceof net/minecraft/class_1496
      // 06b: iload 4
      // 06d: ifeq 26c
      // 070: ifeq 268
      // 073: goto 083
      // 076: ldc2_w -7036980241504198534
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: aload 0
      // 084: checkcast net/minecraft/class_1496
      // 087: astore 5
      // 089: aload 1
      // 08a: ldc2_w -7032911881598459034
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/Module_B1E881.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 093: ldc2_w -7036652673894901456
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09c: checkcast java/lang/Boolean
      // 09f: ldc2_w -7037755652974806661
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a8: iload 4
      // 0aa: ifeq 112
      // 0ad: ifeq 107
      // 0b0: goto 0c0
      // 0b3: ldc2_w -7036980241504198534
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: aload 5
      // 0c2: ldc2_w -7030518442298075936
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_1496.method_6727 ()Z
      // 0cb: iload 4
      // 0cd: ifeq 112
      // 0d0: goto 0e0
      // 0d3: ldc2_w -7036980241504198534
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: ifne 107
      // 0e3: goto 0f3
      // 0e6: ldc2_w -7036980241504198534
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: bipush 3
      // 0f4: bipush 4
      // 0f5: iand
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: ireturn
      // 0fa: ldc2_w -7036980241504198534
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: aload 5
      // 109: ldc2_w -7033246298225719161
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual net/minecraft/class_1296.method_6109 ()Z
      // 112: iload 4
      // 114: ifeq 142
      // 117: ifeq 13e
      // 11a: goto 12a
      // 11d: ldc2_w -7036980241504198534
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: bipush 3
      // 12b: bipush 4
      // 12c: iand
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: ireturn
      // 131: ldc2_w -7036980241504198534
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: aload 0
      // 13f: instanceof net/minecraft/class_1495
      // 142: iload 4
      // 144: ifeq 1b5
      // 147: ifne 186
      // 14a: goto 15a
      // 14d: ldc2_w -7036980241504198534
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: aload 0
      // 15b: instanceof net/minecraft/class_1500
      // 15e: iload 4
      // 160: ifeq 1ba
      // 163: goto 173
      // 166: ldc2_w -7036980241504198534
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: ifeq 1b6
      // 176: goto 186
      // 179: ldc2_w -7036980241504198534
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: aload 1
      // 187: ldc2_w -7030205202836685933
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: getfield org/rusherhack/client/impl/Module_B1E881.b Lorg/rusherhack/core/setting/BooleanSetting;
      // 190: ldc2_w -7036652673894901456
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 199: checkcast java/lang/Boolean
      // 19c: ldc2_w -7037755652974806661
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1a5: goto 1b5
      // 1a8: ldc2_w -7036980241504198534
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast net/minecraft/class_151
      // 1b1: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b4: athrow
      // 1b5: ireturn
      // 1b6: aload 0
      // 1b7: instanceof net/minecraft/class_1501
      // 1ba: iload 4
      // 1bc: ifeq 203
      // 1bf: ifeq 1ff
      // 1c2: goto 1d2
      // 1c5: ldc2_w -7036980241504198534
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast net/minecraft/class_151
      // 1ce: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d1: athrow
      // 1d2: aload 1
      // 1d3: ldc2_w -7035777770199374525
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: getfield org/rusherhack/client/impl/Module_B1E881.Đ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1dc: ldc2_w -7036652673894901456
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e5: checkcast java/lang/Boolean
      // 1e8: ldc2_w -7037755652974806661
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f1: ireturn
      // 1f2: ldc2_w -7036980241504198534
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_151
      // 1fb: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fe: athrow
      // 1ff: aload 0
      // 200: instanceof net/minecraft/class_7689
      // 203: iload 4
      // 205: ifeq 267
      // 208: ifeq 248
      // 20b: goto 21b
      // 20e: ldc2_w -7036980241504198534
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast net/minecraft/class_151
      // 217: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21a: athrow
      // 21b: aload 1
      // 21c: ldc2_w -7038854304234272021
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: getfield org/rusherhack/client/impl/Module_B1E881.ю Lorg/rusherhack/core/setting/BooleanSetting;
      // 225: ldc2_w -7036652673894901456
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22e: checkcast java/lang/Boolean
      // 231: ldc2_w -7037755652974806661
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 23a: ireturn
      // 23b: ldc2_w -7036980241504198534
      // 23e: lload 2
      // 23f: pop2
      // 240: pop2
      // 241: checkcast net/minecraft/class_151
      // 244: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 247: athrow
      // 248: aload 1
      // 249: ldc2_w -7034190791159908666
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: getfield org/rusherhack/client/impl/Module_B1E881.Ӻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 252: ldc2_w -7036652673894901456
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25b: checkcast java/lang/Boolean
      // 25e: ldc2_w -7037755652974806661
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 267: ireturn
      // 268: aload 0
      // 269: instanceof net/minecraft/class_1690
      // 26c: iload 4
      // 26e: ifeq 2b5
      // 271: ifeq 2b1
      // 274: goto 284
      // 277: ldc2_w -7036980241504198534
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast net/minecraft/class_151
      // 280: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 283: athrow
      // 284: aload 1
      // 285: ldc2_w -7038780798658227467
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: getfield org/rusherhack/client/impl/Module_B1E881.Ň Lorg/rusherhack/core/setting/BooleanSetting;
      // 28e: ldc2_w -7036652673894901456
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 297: checkcast java/lang/Boolean
      // 29a: ldc2_w -7037755652974806661
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2a3: ireturn
      // 2a4: ldc2_w -7036980241504198534
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast net/minecraft/class_151
      // 2ad: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b0: athrow
      // 2b1: aload 0
      // 2b2: instanceof net/minecraft/class_1695
      // 2b5: iload 4
      // 2b7: ifeq 359
      // 2ba: ifeq 355
      // 2bd: goto 2cd
      // 2c0: ldc2_w -7036980241504198534
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: checkcast net/minecraft/class_151
      // 2c9: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cc: athrow
      // 2cd: aload 0
      // 2ce: checkcast net/minecraft/class_1695
      // 2d1: dup
      // 2d2: astore 5
      // 2d4: ldc2_w -7034370604025548115
      // 2d7: lload 2
      // 2d8: pop2
      // 2d9: pop2
      // 2da: invokevirtual net/minecraft/class_1695.method_64272 ()Z
      // 2dd: iload 4
      // 2df: ifeq 354
      // 2e2: ifeq 350
      // 2e5: goto 2f5
      // 2e8: ldc2_w -7036980241504198534
      // 2eb: lload 2
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: checkcast net/minecraft/class_151
      // 2f1: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f4: athrow
      // 2f5: aload 1
      // 2f6: ldc2_w -7036296527251850785
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getfield org/rusherhack/client/impl/Module_B1E881.Ƙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2ff: ldc2_w -7036652673894901456
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 308: checkcast java/lang/Boolean
      // 30b: ldc2_w -7037755652974806661
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 314: iload 4
      // 316: ifeq 354
      // 319: goto 329
      // 31c: ldc2_w -7036980241504198534
      // 31f: lload 2
      // 320: pop2
      // 321: pop2
      // 322: checkcast net/minecraft/class_151
      // 325: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 328: athrow
      // 329: ifeq 350
      // 32c: goto 33c
      // 32f: ldc2_w -7036980241504198534
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: checkcast net/minecraft/class_151
      // 338: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33b: athrow
      // 33c: bipush 5
      // 33d: bipush 2
      // 33e: ishr
      // 33f: dup
      // 340: dup
      // 341: pop2
      // 342: ireturn
      // 343: ldc2_w -7036980241504198534
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: checkcast net/minecraft/class_151
      // 34c: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34f: athrow
      // 350: bipush 0
      // 351: bipush 1
      // 352: dup
      // 353: pop2
      // 354: ireturn
      // 355: aload 0
      // 356: instanceof net/minecraft/class_1452
      // 359: iload 4
      // 35b: ifeq 3ca
      // 35e: ifeq 3c6
      // 361: goto 371
      // 364: ldc2_w -7036980241504198534
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: checkcast net/minecraft/class_151
      // 36d: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 370: athrow
      // 371: aload 0
      // 372: checkcast net/minecraft/class_1452
      // 375: dup
      // 376: astore 5
      // 378: ldc2_w -7037695484821091581
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: invokevirtual net/minecraft/class_1308.method_66672 ()Z
      // 381: iload 4
      // 383: ifeq 3ca
      // 386: ifeq 3c6
      // 389: goto 399
      // 38c: ldc2_w -7036980241504198534
      // 38f: lload 2
      // 390: pop2
      // 391: pop2
      // 392: checkcast net/minecraft/class_151
      // 395: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 398: athrow
      // 399: aload 1
      // 39a: ldc2_w -7033381029073732413
      // 39d: lload 2
      // 39e: pop2
      // 39f: pop2
      // 3a0: getfield org/rusherhack/client/impl/Module_B1E881.Ȱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3a3: ldc2_w -7036652673894901456
      // 3a6: lload 2
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ac: checkcast java/lang/Boolean
      // 3af: ldc2_w -7037755652974806661
      // 3b2: lload 2
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b8: ireturn
      // 3b9: ldc2_w -7036980241504198534
      // 3bc: lload 2
      // 3bd: pop2
      // 3be: pop2
      // 3bf: checkcast net/minecraft/class_151
      // 3c2: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c5: athrow
      // 3c6: bipush 0
      // 3c7: bipush 1
      // 3c8: dup
      // 3c9: pop2
      // 3ca: ireturn
   }

   public Module_B1E881() {
      long var1 = a ^ 115345238601037L;
      int var10015 = 18292;
      long var10016 = 155992324605230048L ^ var1;
      short var106 = 9544;
      long var10017 = 2742254210159499742L ^ var1;
      String var107 = C_B3684F.ȭ("Qjdp}~dvs~|si?}peqd?uqdvdvul");
      var10017 = 8561369814393922644L;
      super("AutoMount", var107, ModuleCategory.MISC);
      short var116 = 1442;
      long var10018 = 8681931764802746679L ^ var1;
      var10018 = 8567639825641846205L;
      this.ɼ = new NullSetting("F[`]wNa");
      short var108 = 10952;
      var10017 = 5185340121205003857L ^ var1;
      var10017 = 8564862783986681312L;
      String var109 = C_B3684F.ȭ("Xpblul");
      int var119 = 5 >> 2;
      int var10019 = 5 >> 2;
      var10018 = 8564235400942637012L;
      this.Ӻ = new BooleanSetting(var109, Boolean.valueOf((boolean)var119));
      var10015 = (short)4977;
      var10016 = 3027331845820805089L ^ var1;
      var10016 = 8567639825641846205L;
      int var112 = 3 & 5;
      int var124 = 3 & 5;
      var10017 = 8564235400942637012L;
      this.b = new BooleanSetting("Donkeys", Boolean.valueOf((boolean)var112));
      int var10014 = 8919;
      long var101 = 7113127979036433990L ^ var1;
      long var102 = 8564862783986681312L;
      String var94 = C_B3684F.ȭ("\\sqrql");
      var10015 = 5 >> 2;
      int var121 = 5 >> 2;
      var10016 = 8564235400942637012L;
      this.Đ = new BooleanSetting(var94, Boolean.valueOf((boolean)var10015));
      int var10013 = 11334;
      long var95 = 5145636464617017564L ^ var1;
      long var96 = 8567639825641846205L;
      String var88 = "ysWwVa";
      var10014 = 4 ^ 5;
      int var114 = 4 ^ 5;
      long var104 = 8564235400942637012L;
      this.ю = new BooleanSetting(var88, Boolean.valueOf((boolean)var10014));
      int var10012 = 17010;
      long var89 = 4547704722163777249L ^ var1;
      long var90 = 8564862783986681312L;
      String var80 = C_B3684F.ȭ("<enc:458c58e3>");
      var10013 = 2 ^ 3;
      var10015 = 2 ^ 3;
      long var98 = 8564235400942637012L;
      this.Ň = new BooleanSetting(var80, Boolean.valueOf((boolean)var10013));
      int var10011 = 5226;
      long var81 = 4946561678090004722L ^ var1;
      long var82 = 8567639825641846205L;
      String var72 = "_S|_q[`Na";
      var10012 = 3 >> 1;
      var10014 = 3 >> 1;
      long var92 = 8564235400942637012L;
      this.Ƙ = new BooleanSetting(var72, Boolean.valueOf((boolean)var10012));
      int var10010 = 9452;
      long var73 = 6015083869140113521L ^ var1;
      long var74 = 8564862783986681312L;
      String var63 = C_B3684F.ȭ("@vwl");
      var10011 = 5 >> 2;
      var10013 = 5 >> 2;
      long var84 = 8564235400942637012L;
      this.Ȱ = new BooleanSetting(var63, Boolean.valueOf((boolean)var10011));
      int var10009 = 3550;
      long var64 = 4920116698698641728L ^ var1;
      long var65 = 8567639825641846205L;
      String var55 = "xw^a";
      var10010 = 3 & 4;
      boolean var85 = true;
      long var76 = 8564235400942637012L;
      this.ǻ = new BooleanSetting(var55, Boolean.valueOf((boolean)var10010));
      int var10008 = 15968;
      long var56 = 3860380945678451442L ^ var1;
      long var57 = 8564862783986681312L;
      String var48 = C_B3684F.ȭ("Mqqwz");
      long var67 = 8562720376132417793L;
      Float var58 = 3.0F;
      long var77 = 8562720376132417793L;
      Float var68 = 1.0F;
      long var86 = 8562720376132417793L;
      this.ƾ = new NumberSetting<>(var48, var58, var68, 6.0F);
      int var10007 = 32206;
      long var49 = 270675121804116309L ^ var1;
      long var50 = 8567639825641846205L;
      String var43 = "V_~[k";
      var10008 = 3 >> 2;
      int var69 = 1;
      long var59 = 8561688997181869028L;
      Integer var52 = var10008;
      var10009 = 3 ^ 3;
      boolean var78 = true;
      long var70 = 8561688997181869028L;
      Integer var61 = var10009;
      var69 = d<"l">(12135, 7977180172629868257L ^ var1);
      var85 = true;
      long var79 = 8561688997181869028L;
      this.Ä = new NumberSetting<>(var43, var52, var61, var69);
      int var10006 = 2381;
      long var44 = 2129521842178520530L ^ var1;
      long var45 = 8564862783986681312L;
      String var39 = C_B3684F.ȭ("Kqru{");
      var10007 = 3 & 5;
      int var62 = 3 & 5;
      long var53 = 8564235400942637012L;
      this.Ԉ = new BooleanSetting(var39, Boolean.valueOf((boolean)var10007));
      short var10005 = 14803;
      long var40 = 7399874251287774543L ^ var1;
      long var41 = 8567639825641846205L;
      String var14 = "h}NsNw";
      var10006 = 4 ^ 5;
      int var54 = 4 ^ 5;
      long var47 = 8564235400942637012L;
      this.ц = new BooleanSetting(var14, Boolean.valueOf((boolean)var10006));
      this.Ť = new Timer();
      long var10001 = 8564723036929419752L;
      NullSetting var10000 = this.ɼ;
      int var3 = d<"l">(29815, 1788307536834602482L ^ var1);
      int var10003 = 1;
      Setting[] var4 = new Setting[var3];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var15 = 1;
      long var16 = 8568363325640810063L;
      var4[var10003] = this.Ӻ;
      var10003 = 3 & 5;
      var15 = 3 & 5;
      long var18 = 8567755446164132634L;
      var4[var10003] = this.b;
      int var19 = 1;
      long var20 = 8562078290988617162L;
      var4[2] = this.Đ;
      var19 = (boolean)1;
      long var22 = 8563669023202097788L;
      var4[3] = this.Ň;
      var19 = (boolean)1;
      long var24 = 8562315015452774742L;
      var4[4] = this.Ƙ;
      var19 = (boolean)1;
      long var26 = 8569523830879310922L;
      var4[5] = this.Ȱ;
      var10003 = d<"l">(22388, 5009354225797760755L ^ var1);
      var19 = (boolean)1;
      long var28 = 8570053214746851831L;
      var4[var10003] = this.ǻ;
      e<"B">(var10000, var4, 8565796298358674954L, var1);
      int var10 = 1;
      Setting[] var5 = new Setting[5];
      var10 = (boolean)1;
      var10 = 3 ^ 3;
      var19 = (boolean)1;
      long var30 = 8564723036929419752L;
      var5[var10] = this.ɼ;
      var10 = 5 >> 2;
      var19 = 5 >> 2;
      long var32 = 8568419952544628613L;
      var5[var10] = this.ƾ;
      boolean var33 = true;
      long var34 = 8570079336494584534L;
      var5[2] = this.Ä;
      var33 = true;
      long var36 = 8570185531116997615L;
      var5[3] = this.Ԉ;
      var33 = true;
      long var38 = 8563811401513104967L;
      var5[4] = this.ц;
      e<"B">(this, var5, 8562886918359610035L, var1);
   }

   @Subscribe
   private void а(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 255837457339
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8060981876916131562
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: iload 4
      // 019: ifne 109
      // 01c: ldc2_w -8065705737832113648
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 025: ldc2_w -8062235607185891279
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02e: ldc2_w -8057882789904285348
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual net/minecraft/class_1297.method_5765 ()Z
      // 037: ifne 0d0
      // 03a: goto 04a
      // 03d: ldc2_w -8059034654624502267
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: ldc2_w -8065705737832113648
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 053: ldc2_w -8062235607185891279
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05c: ldc2_w -8062414982101492027
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: invokevirtual net/minecraft/class_746.method_5715 ()Z
      // 065: iload 4
      // 067: ifne 0b8
      // 06a: goto 07a
      // 06d: ldc2_w -8059034654624502267
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: ifne 0d0
      // 07d: goto 08d
      // 080: ldc2_w -8059034654624502267
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: ldc2_w -8065705737832113648
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 096: ldc2_w -8062235607185891279
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09f: ldc2_w -8065852867046768455
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual net/minecraft/class_1309.method_6113 ()Z
      // 0a8: goto 0b8
      // 0ab: ldc2_w -8059034654624502267
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: iload 4
      // 0ba: ifne 13d
      // 0bd: ifeq 10a
      // 0c0: goto 0d0
      // 0c3: ldc2_w -8059034654624502267
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_151
      // 0cc: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cf: athrow
      // 0d0: aload 1
      // 0d1: aconst_null
      // 0d2: dup
      // 0d3: aload 1
      // 0d4: dup_x1
      // 0d5: ldc2_w -8059947751080761064
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/Module_B1E881.Ť Lorg/rusherhack/core/utils/Timer;
      // 0de: ldc2_w -8060765150268114397
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 0e7: ldc2_w -8063592399328023680
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: putfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 0f0: ldc2_w -8060888201388509196
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: putfield org/rusherhack/client/impl/Module_B1E881.Ӈ Lnet/minecraft/class_2587;
      // 0f9: goto 109
      // 0fc: ldc2_w -8059034654624502267
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: return
      // 10a: aload 1
      // 10b: dup
      // 10c: ldc2_w -8059947751080761064
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield org/rusherhack/client/impl/Module_B1E881.Ť Lorg/rusherhack/core/utils/Timer;
      // 115: swap
      // 116: ldc2_w -8063306883294022624
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: getfield org/rusherhack/client/impl/Module_B1E881.Ä Lorg/rusherhack/core/setting/NumberSetting;
      // 11f: ldc2_w -8059234679958988977
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 128: checkcast java/lang/Integer
      // 12b: ldc2_w -8062437884360601967
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual java/lang/Integer.intValue ()I
      // 134: ldc2_w -8057702759113665374
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 13d: iload 4
      // 13f: ifne 175
      // 142: ifne 156
      // 145: goto 155
      // 148: ldc2_w -8059034654624502267
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: return
      // 156: aload 1
      // 157: iload 4
      // 159: ifne 179
      // 15c: ldc2_w -8062876324795718622
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: invokevirtual org/rusherhack/client/impl/Module_B1E881.ò ()Z
      // 165: goto 175
      // 168: ldc2_w -8059034654624502267
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: ifne 182
      // 178: aload 1
      // 179: ldc2_w -8061572659155048894
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/client/impl/Module_B1E881.ΐ ()V
      // 182: return
   }

   private boolean ò() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 003: ldc2_w 1693953256732
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 3943396882393626329
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 3944973909146848551
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 020: iload 3
      // 021: ifeq 133
      // 024: ifnull 128
      // 027: goto 037
      // 02a: ldc2_w 3931518366596565154
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: aload 5
      // 039: iload 3
      // 03a: ifeq 11e
      // 03d: goto 04d
      // 040: ldc2_w 3931518366596565154
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: ldc2_w 3944973909146848551
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 056: ldc2_w 3927910000363804119
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual net/minecraft/class_1297.method_31481 ()Z
      // 05f: ifne 10c
      // 062: goto 072
      // 065: ldc2_w 3931518366596565154
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 5
      // 074: iload 3
      // 075: ifeq 11e
      // 078: goto 088
      // 07b: ldc2_w 3931518366596565154
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: ldc2_w 3944973909146848551
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 091: ldc2_w 3929453211819247235
      // 094: lload 1
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual net/minecraft/class_1297.method_5805 ()Z
      // 09a: ifeq 10c
      // 09d: goto 0ad
      // 0a0: ldc2_w 3931518366596565154
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: aload 5
      // 0af: ldc2_w 3944973909146848551
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 0b8: iload 3
      // 0b9: ifeq 133
      // 0bc: goto 0cc
      // 0bf: ldc2_w 3931518366596565154
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: ldc2_w 3942359465562986965
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_1297
      // 0d5: invokestatic org/rusherhack/client/C_A5B9D1.Ʀ (Lnet/minecraft/class_1297;)F
      // 0d8: aload 5
      // 0da: ldc2_w 3942987103151390676
      // 0dd: lload 1
      // 0de: pop2
      // 0df: pop2
      // 0e0: getfield org/rusherhack/client/impl/Module_B1E881.ƾ Lorg/rusherhack/core/setting/NumberSetting;
      // 0e3: ldc2_w 3927377967003185640
      // 0e6: lload 1
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ec: checkcast java/lang/Float
      // 0ef: ldc2_w 3944374870897409504
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual java/lang/Float.floatValue ()F
      // 0f8: fcmpl
      // 0f9: ifle 128
      // 0fc: goto 10c
      // 0ff: ldc2_w 3931518366596565154
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: aload 5
      // 10e: goto 11e
      // 111: ldc2_w 3931518366596565154
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_151
      // 11a: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11d: athrow
      // 11e: aconst_null
      // 11f: ldc2_w 3944973909146848551
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: putfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 128: aload 5
      // 12a: ldc2_w 3944973909146848551
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 133: iload 3
      // 134: ifeq 24d
      // 137: ifnonnull 239
      // 13a: goto 14a
      // 13d: ldc2_w 3931518366596565154
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: ldc2_w 3942860708077468855
      // 14d: lload 1
      // 14e: pop2
      // 14f: pop2
      // 150: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 153: ldc2_w 3943515962188187286
      // 156: lload 1
      // 157: pop2
      // 158: pop2
      // 159: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15c: ldc2_w 3944854639104465033
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: checkcast net/minecraft/class_1297
      // 165: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntitiesSorted (Lnet/minecraft/class_1297;)Ljava/util/List;
      // 168: ldc2_w 3927613772844106323
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 173: astore 4
      // 175: aload 4
      // 177: ldc2_w 3928436962862646180
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 182: ifeq 203
      // 185: aload 4
      // 187: ldc2_w 3929201793478546308
      // 18a: lload 1
      // 18b: pop2
      // 18c: pop2
      // 18d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 192: checkcast net/minecraft/class_1297
      // 195: dup
      // 196: astore 0
      // 197: ldc2_w 3942359465562986965
      // 19a: lload 1
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_1297
      // 1a0: invokestatic org/rusherhack/client/C_A5B9D1.Ʀ (Lnet/minecraft/class_1297;)F
      // 1a3: aload 5
      // 1a5: ldc2_w 3942987103151390676
      // 1a8: lload 1
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getfield org/rusherhack/client/impl/Module_B1E881.ƾ Lorg/rusherhack/core/setting/NumberSetting;
      // 1ae: ldc2_w 3927377967003185640
      // 1b1: lload 1
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b7: checkcast java/lang/Float
      // 1ba: ldc2_w 3944374870897409504
      // 1bd: lload 1
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual java/lang/Float.floatValue ()F
      // 1c3: fcmpl
      // 1c4: iload 3
      // 1c5: ifeq 1ec
      // 1c8: ifle 1dd
      // 1cb: aload 5
      // 1cd: goto 205
      // 1d0: ldc2_w 3931518366596565154
      // 1d3: lload 1
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast net/minecraft/class_151
      // 1d9: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dc: athrow
      // 1dd: aload 5
      // 1df: aload 0
      // 1e0: ldc2_w 3941916226765511187
      // 1e3: lload 1
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast net/minecraft/class_1297
      // 1e9: invokevirtual org/rusherhack/client/impl/Module_B1E881.ƚ (Lnet/minecraft/class_1297;)Z
      // 1ec: ifeq 175
      // 1ef: aload 5
      // 1f1: dup
      // 1f2: aload 0
      // 1f3: ldc2_w 3944973909146848551
      // 1f6: lload 1
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: putfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 1fc: iload 3
      // 1fd: ifeq 192
      // 200: goto 205
      // 203: aload 5
      // 205: ldc2_w 3944973909146848551
      // 208: lload 1
      // 209: pop2
      // 20a: pop2
      // 20b: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 20e: iload 3
      // 20f: ifeq 24d
      // 212: ifnonnull 239
      // 215: goto 225
      // 218: ldc2_w 3931518366596565154
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast net/minecraft/class_151
      // 221: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 224: athrow
      // 225: bipush 2
      // 226: bipush 5
      // 227: iand
      // 228: bipush 1
      // 229: dup
      // 22a: pop2
      // 22b: ireturn
      // 22c: ldc2_w 3931518366596565154
      // 22f: lload 1
      // 230: pop2
      // 231: pop2
      // 232: checkcast net/minecraft/class_151
      // 235: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 238: athrow
      // 239: aload 5
      // 23b: ldc2_w 3929861769411081750
      // 23e: lload 1
      // 23f: pop2
      // 240: pop2
      // 241: getfield org/rusherhack/client/impl/Module_B1E881.ц Lorg/rusherhack/core/setting/BooleanSetting;
      // 244: ldc2_w 3927377967003185640
      // 247: lload 1
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 24d: checkcast java/lang/Boolean
      // 250: ldc2_w 3930743462225957283
      // 253: lload 1
      // 254: pop2
      // 255: pop2
      // 256: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 259: iload 3
      // 25a: ifeq 338
      // 25d: ifeq 2ef
      // 260: goto 270
      // 263: ldc2_w 3931518366596565154
      // 266: lload 1
      // 267: pop2
      // 268: pop2
      // 269: checkcast net/minecraft/class_151
      // 26c: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26f: athrow
      // 270: ldc2_w 3928540245532264212
      // 273: lload 1
      // 274: pop2
      // 275: pop2
      // 276: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 279: aload 5
      // 27b: ldc2_w 3944973909146848551
      // 27e: lload 1
      // 27f: pop2
      // 280: pop2
      // 281: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 284: ldc2_w 3929357071891990961
      // 287: lload 1
      // 288: pop2
      // 289: pop2
      // 28a: checkcast net/minecraft/class_1297
      // 28d: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_1297;)V 2
      // 292: ldc2_w 3928540245532264212
      // 295: lload 1
      // 296: pop2
      // 297: pop2
      // 298: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 29b: aload 5
      // 29d: ldc2_w 3944973909146848551
      // 2a0: lload 1
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 2a6: ldc2_w 3944192437956082008
      // 2a9: lload 1
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: checkcast net/minecraft/class_1297
      // 2af: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_1297;)Z 2
      // 2b4: iload 3
      // 2b5: ifeq 338
      // 2b8: goto 2c8
      // 2bb: ldc2_w 3931518366596565154
      // 2be: lload 1
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: checkcast net/minecraft/class_151
      // 2c4: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c7: athrow
      // 2c8: ifne 2ef
      // 2cb: goto 2db
      // 2ce: ldc2_w 3931518366596565154
      // 2d1: lload 1
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: checkcast net/minecraft/class_151
      // 2d7: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2da: athrow
      // 2db: bipush 2
      // 2dc: bipush 3
      // 2dd: ixor
      // 2de: dup
      // 2df: dup
      // 2e0: pop2
      // 2e1: ireturn
      // 2e2: ldc2_w 3931518366596565154
      // 2e5: lload 1
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast net/minecraft/class_151
      // 2eb: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ee: athrow
      // 2ef: aload 5
      // 2f1: ldc2_w 3944973909146848551
      // 2f4: lload 1
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: getfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 2fa: ldc2_w 3929479454269743160
      // 2fd: lload 1
      // 2fe: pop2
      // 2ff: pop2
      // 300: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 303: ldc2_w 3930151557360217567
      // 306: lload 1
      // 307: pop2
      // 308: pop2
      // 309: checkcast net/minecraft/class_1268
      // 30c: checkcast net/minecraft/class_1297
      // 30f: invokestatic org/rusherhack/client/C_871D30.ћ (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Z
      // 312: aconst_null
      // 313: aload 5
      // 315: dup_x1
      // 316: ldc2_w 3927791472715091903
      // 319: lload 1
      // 31a: pop2
      // 31b: pop2
      // 31c: getfield org/rusherhack/client/impl/Module_B1E881.Ť Lorg/rusherhack/core/utils/Timer;
      // 31f: ldc2_w 3928662232556706948
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 328: ldc2_w 3944973909146848551
      // 32b: lload 1
      // 32c: pop2
      // 32d: pop2
      // 32e: putfield org/rusherhack/client/impl/Module_B1E881.ʆ Lnet/minecraft/class_1297;
      // 331: pop
      // 332: bipush 5
      // 333: bipush 2
      // 334: ishr
      // 335: dup
      // 336: dup
      // 337: pop2
      // 338: ireturn
   }

   private boolean Ş(class_2680 param1, class_2338 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_B1E881.a J
      // 03: ldc2_w 109402149740971
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5039914358213510546
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 1
      // 18: ldc2_w -5043828283784564736
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w -5028653484407418147
      // 24: lload 3
      // 25: invokedynamic t (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_B1E881.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: aload 0
      // 2b: ldc2_w -5043749452717284737
      // 2e: lload 3
      // 2f: invokedynamic B (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B1E881.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: iload 5
      // 36: ifeq 64
      // 39: ifne 60
      // 3c: goto 4c
      // 3f: ldc2_w -5028008306827394027
      // 42: lload 3
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: bipush 2
      // 4d: bipush 3
      // 4e: ixor
      // 4f: dup
      // 50: dup
      // 51: pop2
      // 52: ireturn
      // 53: ldc2_w -5028008306827394027
      // 56: lload 3
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/Module_B1E881.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: bipush 0
      // 61: bipush 1
      // 62: dup
      // 63: pop2
      // 64: ireturn
   }

   static {
      b();
      long var11 = a ^ 11019974348085L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "\u0013W H\u0017\u001b5sìþ\u0010\u0003¡Ý\u001aWZgöÏwK>{\u008aÅ,\u0018&Ás©\u0010\u0091õ6R«y\u0010²î{[>¬\rÅ¤\u0010Õ¶Ì\tdµD\bkóZ*ý\u008c \u001b\u0010â¦/\u0013ÚÇ\u0084KÅ\u0007Ì\u007fÉ`Ïî\u0010Ëãb~B,öDÄä\u0090xÁ-O7\u0010Yw\t1s·\u001aa`\u0097+5Â7?ì\u0010}ã:×\u009c$á;\u0086Wj.¡½tQ\u0010ÀO§Cö×¡\u009dóÄ\u0084e÷êuÔ\u0010\u0017ùv\u00869S»ÓÛ\u0083\u0007Ç+Á\\\u0089\u0010lü\u0011\u0082{Û\u0097ÜþßÌ´Ohj \u0010\u0094¸<\u0013\u0091/\u0007\u008a \u0082p5u\"³Î\u0010í®Îô¤&;v\u0095=à\u000e{¨¶§\u0018¸tºA\u008c8\u0084g_;\\2ãº¦Ø\fý\u0012°[6FÂ";
      int var19 = "\u0013W H\u0017\u001b5sìþ\u0010\u0003¡Ý\u001aWZgöÏwK>{\u008aÅ,\u0018&Ás©\u0010\u0091õ6R«y\u0010²î{[>¬\rÅ¤\u0010Õ¶Ì\tdµD\bkóZ*ý\u008c \u001b\u0010â¦/\u0013ÚÇ\u0084KÅ\u0007Ì\u007fÉ`Ïî\u0010Ëãb~B,öDÄä\u0090xÁ-O7\u0010Yw\t1s·\u001aa`\u0097+5Â7?ì\u0010}ã:×\u009c$á;\u0086Wj.¡½tQ\u0010ÀO§Cö×¡\u009dóÄ\u0084e÷êuÔ\u0010\u0017ùv\u00869S»ÓÛ\u0083\u0007Ç+Á\\\u0089\u0010lü\u0011\u0082{Û\u0097ÜþßÌ´Ohj \u0010\u0094¸<\u0013\u0091/\u0007\u008a \u0082p5u\"³Î\u0010í®Îô¤&;v\u0095=à\u000e{¨¶§\u0018¸tºA\u008c8\u0084g_;\\2ãº¦Ø\fý\u0012°[6FÂ"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     c = var20;
                     e = new String[15];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ÓkK^êê\u0012÷°\u0097`ñýa¬\bÚ¹r×¥\u0082`ø";
                     int var5 = "ÓkK^êê\u0012÷°\u0097`ñýa¬\bÚ¹r×¥\u0082`ø".length();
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
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     g = var6;
                     i = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\fmg¸{í\u00947Å¨åÞ¬æb08øeÉ\u0097§÷ÒÞ\u0013ÁÞOf4£ý¾Ý[vI\u0017\fµ<Ô\u009b\u009a\u0095©YÇ\u0093*3f\u0094ÇÝ\u0098\u0081\u001aÇP~$\u008eàGR45½Á\u00846";
                  var19 = "\fmg¸{í\u00947Å¨åÞ¬æb08øeÉ\u0097§÷ÒÞ\u0013ÁÞOf4£ý¾Ý[vI\u0017\fµ<Ô\u009b\u009a\u0095©YÇ\u0093*3f\u0094ÇÝ\u0098\u0081\u001aÇP~$\u008eàGR45½Á\u00846"
                     .length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2647;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B1E881", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E881" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10056;
      if (i[var3] == null) {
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_B1E881", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E881" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 60;
               case 1 -> 23;
               case 2 -> 62;
               case 3 -> 61;
               case 4 -> 25;
               case 5 -> 12;
               case 6 -> 39;
               case 7 -> 19;
               case 8 -> 63;
               case 9 -> 1;
               case 10 -> 4;
               case 11 -> 13;
               case 12 -> 11;
               case 13 -> 55;
               case 14 -> 18;
               case 15 -> 36;
               case 16 -> 50;
               case 17 -> 3;
               case 18 -> 32;
               case 19 -> 22;
               case 20 -> 7;
               case 21 -> 53;
               case 22 -> 49;
               case 23 -> 17;
               case 24 -> 26;
               case 25 -> 56;
               case 26 -> 29;
               case 27 -> 40;
               case 28 -> 45;
               case 29 -> 54;
               case 30 -> 34;
               case 31 -> 8;
               case 32 -> 48;
               case 33 -> 38;
               case 34 -> 46;
               case 35 -> 41;
               case 36 -> 30;
               case 37 -> 21;
               case 38 -> 37;
               case 39 -> 31;
               case 40 -> 52;
               case 41 -> 27;
               case 42 -> 15;
               case 43 -> 0;
               case 44 -> 20;
               case 45 -> 47;
               case 46 -> 28;
               case 47 -> 33;
               case 48 -> 10;
               case 49 -> 5;
               case 50 -> 51;
               case 51 -> 9;
               case 52 -> 24;
               case 53 -> 59;
               case 54 -> 2;
               case 55 -> 43;
               case 56 -> 57;
               case 57 -> 6;
               case 58 -> 35;
               case 59 -> 58;
               case 60 -> 42;
               case 61 -> 14;
               case 62 -> 16;
               default -> 44;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "}\u0015Z\bG\u0011}\u0015MTK\u001eg^MJK\u000b`/\u0019\u0012\u001c";
      k[1] = double.class;
      l[1] = "java/lang/Double";
      k[2] = "Q\f\u0007_h!M\u0016\u0005\u0003r5]\u0015N\u0012v=[\u0010\u0014_s9N\u0012N̍";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = "iu\u0014uqBuo\u0016)kVel]8o^ci\u0007ujZvk]ҵ";
      k[5] = "^k\u0013\u000e`7^k\u0004Rl8D \u0004Ll-CQV\u0015<";
      k[6] = "|v2Z\u0018$|v%\u0006\u0014+f=%\u0018\u0014>aLuEE";
      k[7] = "\u0010\"I$\nI\u001b-XkiD\u000e+";
      k[8] = "[\u00104\u0014\u001eG[\u0010#H\u0012HA[#V\u0012]F*r\u000e@";
      k[9] = "?-\u0004+sa?-\u0013w\u007fn%f\u0013i\u007f{\"\u0017B6&:";
      k[10] = "}\u0019\\\u001a\u0007$a\u0003^F\u001d0q\u0000\u0015W\u00198w\u0005O\u001a\u0014!{E|X\u001a3s\u0007H";
      k[11] = "\u001eI=`\u0012\n\u0002S?<\b\u001e\u0012Pt-\u000f\r\u0014\u0015)+\u0014\u000b\u0018U=`\"\u0010\u001eW?/\u000e,\u0014O.'\u000e\u0018";
      k[12] = "N_\n&\u001f\u0012N_\u001dz\u0013\u001dT\u0014\u001dd\u0013\bSeO<GI";
      k[13] = boolean.class;
      l[13] = "java/lang/Boolean";
      k[14] = "Li\u0014EK-Ps\u0016\u0019Q9@p]\bU1Fu\u0007EX(J5\u0012\bZ=Ph\u001c\u0019JvFu\u0007\u0002M!\rR>\u0002A1M^\u001d\u001fP,Z";
      k[15] = "\u001fqD'\u0019\u0003\u001fqS{\u0015\f\u0005:Se\u0015\u0019\u0002K\u0001;M]";
      k[16] = "V\fm%\t\u0014J\u0016oy\u0013\u0000Z\u0015$h\u0014\u0013\\Pyn\u000f\u0015P\u0010m%(\u0004M\nce\u001c";
      k[17] = "\u0006n\u0004=q\u0014\ra\u0015r\u0010\u001a\u0006j\u0011(";
      k[18] = "\u0014\u001f\u001f\u0006P\u0012\u0014\u001f\bZ\\\u001d\u000eT\bD\\\b\t%Z\u001c\u0004M";
      k[19] = "\u0006\u0011snrY\r\u001eb!\u001eZ\u0003\u001c`n2";
      k[20] = "-j\u0017\u000b\u000bb-j\u0000W\u0007m7!\u0000I\u0007x0PR\u0013_>";
      k[21] = "[lC\t\u000f\nGvAU\u0015\u001eWu\nD\u0012\rQ0QS\u0014\u0013G0pN\u0010\u001aF";
      k[22] = "u-\u0003\u0011\u0011)u-\u0014M\u001d&of\u0014S\u001d3h\u0017E\nDw";
      k[23] = "vk \u001b<\u001e}d1T[\u001cho1\u001f`";
      k[24] = "l@/TmTpZ-\bw@`Yf\u0019pSf\u001c;\u001fkUj\\/TQTnP-\bLDwF!\u0014x";
      k[25] = void.class;
      l[25] = "java/lang/Void";
      k[26] = "~[[9\rR`SAvjSqHL,LU";
      k[27] = "+\u0000\u0014\u00110]7\u001a\u0016M*I'\u0019]\\.A!\u001c\u0007\u0011#X-\\\u0000F1\\!\u001f]v\u0010G0\u0013\u0007V-F\t\u0013\u001d^%M6";
      k[28] = "\n@zn2H\u0014H`!PT\u0013U";
      k[29] = "uP\r\u001esQiJ\u000fBiEyIDSmM\u007fL\u001e\u001e`Ts\f8ErL\u007fP\"QbO[r#";
      k[30] = "Y\t(\u0002ZWE\u0013*^@CU\u0010aODKS\u0015;\u0002IR_U:XANEU\u0018CZNR.;EDQ";
      k[31] = "\r|RdQb\u0011fP8Kv\u0001e\u001b)O~\u0007`Adé";
      k[32] = "\u0001c16st\u0001c&j\u007f{\u001b(&t\u007fn\u001cYt*(%";
      k[33] = "2\r\"\n3-.\u0017 V)9>\u0014kG-18\u00111\nЇ";
      k[34] = float.class;
      l[34] = "java/lang/Float";
      k[35] = "VK},e\u0010]Dlc\r\u0010SK\u007f";
      k[36] = "/5\u0001\u001cto3/\u0003@n{#,HQjs%)\u0012\u001cow0+H@ct$\"\u0014\u001cɫ";
      k[37] = "a@<x#9jO-7^!yH$~";
      k[38] = "kH{\u0006\u001d\rBqg\u001c\u001fQXew\u001fT@_vqZ\tFDp}\u001a\u001d\rca`\u0000\u0013MW?";
      k[39] = "\u001fPt\u0011u+\u0003JvMo?\u0013I=\\k7\u0015Lg\u0011f.\u0019\fuZf*\u0005Pv\u0011j1\u0014W\u007fZ)\u0013\u001fFfSb\u001d\u0011VvXh,\t";
      k[40] = "D,\u000eZlmX6\f\u0006vyH5G\u0017rqN0\u001dZ\u007fhBp\u000f\u0011\u007fl^,\fZswO+\u0005\u00110UD:\u001c\u0018{";
      k[41] = "oeb\u0006<,F\\~\u001c>p\\Hn\u001fua[[hZ(g@]d\u001a<,gLy\u00002lS\u0012";
      k[42] = "@M\u0011wLB\\W\u0013+VVLTX:QEJ\u0011\u00156SZNQ\u0012w[OLZ\u0006-WXALX\u001aQZB^\u0018={OLZ\u0006-WXA";
      k[43] = "D9sY\u0018iX#q\u0005\u0002}H :\u0014\u0005nNeg\u0012\u001ehB%sY$iG'G\u0012\u001ehB%s";
      k[44] = "\u0011\n@>dv\u0011\nWbhy\u000bAW|hl\f0\u0006#:'";
      k[45] = "Na|$=\u0010Nakx1\u001fT*kf1\nS[:9eI";
      k[46] = "\u0013W,9\u001d\u001c\u0013W;e\u0011\u0013\t\u001c;{\u0011\u0006\u000emj!HE";
      k[47] = "(\u0013b5+#(\u0013ui',2Xuw'95)')tzp";
      k[48] = "M\u0006\u0015\u001aB\u0014M\u0006\u0002FN\u001bWM\u0002XN\u000eP<P\u0006\u001eD\u0014";
      k[49] = "\u0015#G\u0006},\u0015#PZq#\u000fhPDq6\b\u0019\u0002\u001a!|NbPDq6\b\u0019\u0002\u001a!|M";
      k[50] = "@\u000bo\r5B@\u000bxQ9MZ@xO9X]1*\u001ak\u001c";
      k[51] = "b)1akQb)&=g^xb&#gK\u007f\u0013t}4\b9";
      k[52] = "5FeIg\u00045Fr\u0015k\u000b/\rr\u000bk\u001e(|#P<T";
      k[53] = "\u0012@5\nEw\u0019O$E(t\u0015Q\"\u0019\ny\u0014D";
      k[54] = "uj\"uqMuj5)}Bo!57}WhPgi-\u001d.";
      k[55] = "h3$H\u000e\u001dh33\u0014\u0002\u0012rx3\n\u0002\u0007u\tfU[";
      k[56] = "5YMK\u0015\u0018>V\\\u0004x\u0018>KH";
      k[57] = "\u0000\bU5}t\u0000\bBiq{\u001aCBwqn\u001d2\u0013((";
      k[58] = "5q$)1\u00105q3u=\u001f/:3k=\n(Kb4dJ";
      k[59] = "$[\u000b=na$[\u001cabn>\u0010\u001c\u007fb{9aM$6<";
      k[60] = "r'\u001bdi#n=\u00198s7~>R)w?x;\bdY";
      k[61] = "e\u0016Tv>Ce\u0016C*2L\u007f]C42Yx,\u0013ae\u001f";
      k[62] = " BS\u0007O\u0001 BD[C\u000e:\tDEC\u001b=x\u0015\u001a\u001bL-KFZQ7|\u0013\u0017";
      k[63] = "\r-\u0010\u0007x8\r-\u0007[t7\u0017f\u0007Et\"\u0010\u0017R\u001a#";
      k[64] = "sUAC\fIsUV\u001f\u0000Fi\u001eV\u0001\u0000Sno\u0004_W\u0019";
      k[65] = "O(E\u0006\u0018BO(RZ\u0014MUcRD\u0014XR\u0012\u0003\u001dM\u001d";
      k[66] = "iv\u0017aZ\u000biv\u0000=V\u0004s=\u0000#V\u0011tLRv\u0005P";
      k[67] = "\u0007\u0014t\u001d%!\u0004\u0014+\u0018\u001dx\u0001\u0002J\twJ\u0000\u0012m\u0015{~\u0016nj\n,j\u0014V\u007fK~om\u000ev\u0018gp\u0010Po\n,\u0011";
      k[68] = "t\u001cn6p4!An0\u0017ңOY~pf >Yy(jJ2Cl/g%&Xf2\u001742M !(7 Y%M&!q\u001ca2zvtD\u001c";
      k[69] = "\u001a\t \u00166CSQz\u00131sFZ6\u001f.\u001ft\u000eu@yH#\u000eu\u0019y\u0002YY(\u0014-\u0017#";
      k[70] = "/\u001dA\u0017,| J@r$+7C\u0018\u001e\u0016x{\u0013@BAw \u001dE\u000f>+w\u0018\u001dr";
      k[71] = "RN\u0019\u0018&\u007f\u0007\u0013\u0019\u001eAhiHS\u0000+0\u0000L\u0015\u000e3\u0001UL\b\tphQ\n\u0006\u0011A";
      k[72] = "va}`d\u0010\")q2\u0003\u001a&exno(q%)4>\u007fuwd23\u001d6pq6\u0003B3|qnl\u0016{p#\t";
      k[73] = "T\n'K\u0002\u0013S\u001f&\bl\u0015W\n7P\u0000'\u0003Oo\u000eRpG\u0013'U\u001c\u001fS\b-Hl";
      k[74] = "j=s\u000fJey?-\t(ma&&\u0000AaX(&\u0010E\u00077*|WUxk}y\u000f(";
      k[75] = "\u0005P\u000b\\\u0005\u0004\n\u0007\n9\rS\u001d\u000eRU?\u0000XV\t9\rP\u001d\u000b\u000fB\tEZ\t5Y\u000fR\u001b\u000fH\u0007\u0016@Pn";
      k[76] = "#=\u0004p^lv`\u0004v9ɦ\u0018{\n;P/y|\u0014yP";
      k[77] = "!c\r\n\u001bk/b[\u0000p~|`\u000b\u0016\u001cL/\"UNJ\u001b wUK\rd| P\u0013p";
      k[78] = "\u0000D$*_V\u0013V0 nȂxWh&^\u0018\u0005\u0012f%\u0017'\u0001\u0010<|QZD\u001e?5n";
      k[79] = "v1-cF\u001fyf,\u0006NHnotj|\u001f)4)?+\\)5,cUKxw\u0013";
      k[80] = "&k=#):'fc|D**r`e\u001c?0bnrDl.(ow?nscf\u001eu=u#~a)jp{\u0003";
      k[81] = "0]w*;..Ipi\u0003>?JY6d2\b_l:j*.6`4s3\"Yt/y.R\u000f#;j.bF{ao)R";
      k[82] = "a)oLjf5ac\u001e\rl1-jBa^fm;\u00186\tb?v\u001e=k!8c\u001a\r4$4cBb`l81%";
      k[83] = "!\u001f&\u001c5&9\u0011xC\u0004ьE\u0015n\u0001yx4\u001e|\n>\u001f \u0012`\u0016>d$\u0007'\u0014\u0004..B&\u000e{ryG~s";
      k[84] = "\u007fJ|\u0006\u001e4}\u00116\u000bJJ(\u0017!\bH\u001d\u007fOuS\u001bJ\u007fJ=SMr<I=\\H";
      k[85] = "\u0014\u001d\u0011w?\u0014\u0007\u001fOq]\b\u0011\u0005]x\u001a\u0018xPK+g\u000b\u0007\f\u001c.?v\u0014\u001d\u0011w?\u0014\u0007\u001fOq]";
      k[86] = "EIa}v\u001b\u0013O!)5{ѧt&~7@L\u0016ey\"D|\u0012~v'\u0016\u001c\b!s1{";
      k[87] = "#\n/\u0006\f\u001e,].c\u0004I;Tv\u000f6\u0019x\n,cPOy\u000el\u001c\f\u0018|V\u0011";
      k[88] = "9H6\u001f\u0013i=]q\u001d)|=K.\u0016~/l\u001ezzL| Cp\u0001HigA";
      k[89] = "\u0002(sA7l\t:x\u0006Px\u0006&a[<JVj9\u0001P,\u0000d;A/pWac<";
      k[90] = "bzNY\u001a\u000f7'N_}зY\u007fDSFNb{\u0000[\u0014";
      k[91] = "\u007fHM\u001b))p\u001fL~!~g\u0016\u0014\u0012\u0013) MJADj LL\u001b:}q\u000es";
      k[92] = "\u001e]\rX\u0010T\u001dO\u0019]|\u000e\r\\\u0006\u0003\u0010<Y\u0018_YGk\u001e]\rX\u0010T\u001dO\u0019]|";
      k[93] = "2K\bB\u001e}g\u0016\bDyŌ\tN\u0002HB<2JF@\u0010";
      k[94] = "k_Zu\u0012\u0011~]\u001a(#\u0005wA\u0006)O7%\u0000Xr\u001d`kE\u001c-F\\&\u0007_\"#Qq\u0003\\3\\\r&\u0006\u0004N";
      k[95] = "elg|1\u001301gzVУ^imvmRem)~?";
      k[96] = "\u0005\u0015\u00015z\u0000\u0005\u0012Y9\u0010\u0014\u0017\u000b\\#|&CN\u0002y,qCO\\8q\u001dJ\nM>-qCOL?j\u0003\nJRziq";
      k[97] = "\u0012\u007f<oe\u007f\u0012$8s\u0015}\u001b<\u001cwry\u0015\r0otn\u0017--\u0013$yHz+lx.M\"Vqk\"\u001b|9vjb\n@";
      k[98] = "\u000fdk@AZZ9kF&ӫ40eKZJW7pJ\u0019";
      k[99] = "\u0000&\u0010n\u0001OXgZsdǱ9d\u00058\bHBfXs\u0001!";
      k[100] = "1N]Z\u000214@X\u00049o=ZD>Sw:\u0014RAB1/M8";
      k[101] = "A\b2\u0011j8\u001fSr\u0002o\u0007\u0013Un\u0006S:A\t;~5lF\bv\u0001i;CP\u000b";
      k[102] = "TUF\u0004ScJAAGkaNRE\u0003\u0006FQBE\u0003\n{P>E\r\u0019aQON\u001f\u0012&6^K\u0013\u0011}K\u0000R\u0001Z\u001c";
      k[103] = "K\u00074:*8_\u001c>'Z2[\u001e$?6\u0000\u000fZ|hfWK\u00074:*8_\u001c>'Z";
      k[104] = "noI\\r\u0013;2IZ\u0015ƻU(^Ww\u001d:<E]jm+(P\u001byR(:D\u001e\u0015\\>k\u0001Zj\u0000inY'";
      k[105] = "?\u0019+\u007f3\u001f?O0f\t\u0007)\u001d |u\u0010>),{u\u001c\"\u001d:\u0007r\u0003u\t8?gB'\fAgn\u0011>\u0013<9w\u0003ur";
      k[106] = "nK^7&\rlU\u0006wJ\u000e`Xdm6\bqEYl\u000f\bkMQg0aoOTqr\u001eq[S2J";
      k[107] = "\u000b\u00151\u0017[\b\u000e\u001b4I`P\u0003\n\u0012\u001e\u0010Lj@?MZM\u0015\u001chH\u00020";
      k[108] = ".s\u0002:\"i/~\\eO\u007f.zQ{Oe$mFf2;=\u007f\r\u0007";
      k[109] = "%BW!>r1Y]<Nx5[G$\"Ja\u001f\u001fru\u001d&ZL\u007f\"\"%HXzN`=WE3!t&]XC";
      k[110] = "=\u0012(@.t:\u0017$\u001cp\u001daE4\u001dsqS\u0018sG,\u001dyM8\u001fdrmV2\u0002\u0014bf\u00159\u0017ebaM5}";
      k[111] = "b G.\u0019s:cYtdml<A\u007f#}\u0005>Zt\b~e$\u0005q\u001e\u0013b G.\u0019s:cYtd";
      k[112] = "\t\u007f 0\tc\\\" 6nű2( uSp^)-+\f";
      k[113] = "\u001e*&$q\u001eKw&\"\u0016ǰ%/,.-_\u001e+h&\u007f";
      k[114] = "[\t^XU}\u000fAR\n2w\u000b\r[V^E_I\u0001\b\f\u0012\u001fJ\u0001\u000eWl\b\u001bC1";
      k[115] = ",\u0001\u0010SY@'\u0013\u001b\u0014>T(\u000f\u0002IRf~J^\u001e\u00071t\u0018\\\u0014CN(OYL>";
      k[116] = "8ur\r;H{|6\u000733d)0\n,_V}uRr\r\u00019)\u001a)Cn-2\u001043";
      k[117] = "H\u0010:52\u001a\u001dM:3UΨsW->7\u0014\u001cC64*dBAvt(\u001b\u001e\u0016s,U";
      k[118] = "\u001flP!\r\u0007J1P'jš$iZ+QF\u001fm\u001e#\u0003";
      k[119] = "Ot\u0003\u0019|}\u001b<\u000fK\u001bw\u001fp\u0006\u0017wEK4\\I'\u0012\u000b7\\O~l\u001cf\u001ep";
      k[120] = "\u0011\u00002~\u0003z\u0010\u000fh fi\u0017\u0005/}!y~[7!\n~\u0005Yjj\u0003\u0017\u0011\u00002~\u0003z\u0010\u000fh f";
      k[121] = "\u0010 +*iN\u001b|lb\rK\u001fbts`a\u0010zZ|ar\u0010gh}kE\u0014f\u0013y\u007fX\u0004{brmSC\u001c\"{3\u0010\u0004c~,6Hy";
      k[122] = "X?R\u0016_o[?\r\u0013g0_9i\u0016\u0003\"_E]\u0001\raX:LG\u001882";
      k[123] = "\u0015\u001e||-\u0017AVp.J\u001dE\u001ayr&/\u0011^#,wxQ]#*/\u0006F\fa\u0015";
      k[124] = "lq8=\u001eT\u007f&wpf)WEB@\u001c\u0003'cqx\u000fTh.";
      k[125] = "\u001233q\u0013\u0016\u0017/:1k\u0003O=ga<T\u0011n:\rRRP4r<\bV@ad";
      k[126] = "mstz[=ho}:#(0} jt\u007fo {\u0006\u001a|1-~o\u001dy=q ";
      k[127] = "\r- 8rM\n,`)NC\u0013>j<2E\u0015Sq1+FTkt?.\u0018o";
      k[128] = "R8ur(n\u0007eutOÜib8l7-Xxkp0";
      k[129] = ">hAh\u0018kk5An\u007fԕ\u0005mKbD*>i\u000fj\u0016";
      k[130] = " ]vcU\r \u0006r\u007f%\u000f)\u001eQyY\u00018\u0003qd~\u0007>\u001eqs%\t6\u0010axT\u0002$\u001b&\u001fG\u001et\u000f p@\u001f4\u001e\u001c";
      k[131] = "SfXNQW\u0006;XH6ſh#H\bGC\u0019#OPK)\u00159ZWFF\u0001\"PJ6\u0018\u0003b\u0010HIDTgH5";
      k[132] = "v<%k?d#a%mXʔMo%b%}<d7ib";
      k[133] = "K+A39'\u0011/Qf/\u0016\u0017yC7/z%.\u000ffv\u0016\u0016*\u00012%,\u0019}\u0000W-x\u000eq\u0005,)mIs?nv|\u001bk\u000f'.&\u001el?nxy\u0017s\u0006%(,\fe?";
      k[134] = "\ngD;5%\rbHgkLV0Xfh db\u001995|3/K>s6N9U~0L";
      k[135] = "\t\u000f{-\u001c{\\R{+{Ƕ2\nq'@:\t\u000e5/\u0012";
      k[136] = "\u0015\t-\u0017N\u0017@T-\u0011)ɑ.\f'\u001d\u0012V\u0015\bc\u0015@";
      k[137] = "\u000fAt>\\cQ\u001a4-Y\\]\u001c()ea\u000f@sQC>\n@| V<J\u001dM";
      k[138] = "\u0006i`Y\u000f&W`}\u0007v\u007f\u0000sa]\u001aMS69\u000bv+\u00061;G\twQ4c:";
      k[139] = "qY\n~7YoM\r=\u000fGhv\u0007blGu])y\u000fOa@\u001db~DsKZ\u0005>M-\b\u001dzb\u001a(P`";
      k[140] = "\u0000}\u001e\u0016VR\u001ei\u0019UnP\u001az\u001d\u0011\u0003w\u0005j\u001d\u0011\u000fJ\u0004\u0016\t\b\u001eO\u0012y\u001d\u0013\u0014Rbv\u0013\u0001\u0014L\u001f(\n\u0013_-";
      k[141] = ";\u0000fn\u00014cCx4|:8\u001ft.\"=8\u0005pR\u001a2:\u0014p2\u0000m?\u0002\u001d";
      k[142] = "dF=R\u0007m1\u001b=T`é_M$\u0017Zn \u0011s\u0012\u0002\u0013";
      k[143] = "J!$\u000e\u0018\u001f\\4&\u000bi\u001dT7}\u001f>M\u000ee$Mi\u0003\\5uCP\u001aL;y";
      k[144] = "\u0014%naW\u0016\u00130o\"9\u0010\u0017%~zU\"C`&$\u0004uK2 'D\n\u0017e%\u007f9";
      k[145] = ";g\u000e\u001c3\u0018>{\u0007\\K\rfiZ\f\u001cZ8>\u0002`/]9aSZ \n8";
      k[146] = "]`\u0007W%\r\u0011?P\u000b\u001e\u0006\n =\u0015%U_>C\u0002t\u0017`\"\u0006V!\n\u001e5W\u0014\u001e";
      k[147] = "\"e\u0017]JV4{W\u001e0N=vOF\\|o7\u0011\u0010\u000f+ c@M\u0000\u00129sNA0V5zMQ_B.pP!ZU:4E^K\u0013/m/";
      k[148] = "CnG`_xBa\u001d>:tJsyg^hA\u000f\u001dk\u000byEt\u001f6@p,";
      k[149] = "8\u0013\u001f\u000esm?\u0012_\u001fOc! J\u001b3sZ\\D]u\u007f%\u0000\u0013X-\u0002";
      k[150] = "\u001db\u0016U*#J?\u001b\u0001?YJ<\u001d\u00017\u000e\u001dfK^[`\u001b;@\u0014!7F6\u0014\u0001";
      k[151] = "y\u0003y<\u000f{vTxY\u0007,a] 55|\"\u0004zYS*#\u0007:&\u000f}&_G";
      k[152] = ">0'.;zkm'(\\Ʋ\u0005jj0$94p9,#";
      k[153] = "3\t\u0016\\p04\f\u001a\u0000.Yo^\n\u0001-5]\nF]tf\n\nMX;d3C\u001c\u001c&2\n\nM\u0011+7r\u000bH\u0000'(\nQ\bQ'eeV\t\u00116Y";
      k[154] = "S?\u0002G45Q:\u0013IM:S!\u0003D!\b\u0000aY\u001cw_\u000f6]\u00190 SaXAM";
      k[155] = "7\bCw\f\u0004bUCqkϢ\fRV`\u0011\u001bq\fOrZz";
      k[156] = "N5`/]!\u001bh`):Ңuan$F1\u0016f{%\u0005_Dd,nG \u00183)6:";
      k[157] = "yL\u001b&\u0018Ez^\u000f#t\u0014f\\\u0014v#C>\tK$t\u0004zZLvK\u0007hNI";
      k[158] = "N \\,7G\u0016a\u00161RӤwbIz>@\f`\u001417)";
      k[159] = "c/>-I#6r>+.үX*4'\u0015bc.p/G";
      k[160] = "S\u001a)dM,S\u001dqh'8A\u0004trK\n\u0016F./\u0017]\u0015ImdI2F\u0007ov\u001d]Q\u001ddwW2E\u0006nj'lGF.hX0\u0010Cv\u0015";
      k[161] = "\u000f]xE\u001edU@a\u0015!ưiVp\b\\y\u0018]b\u0003\u001b\u001e\u000fYd\u0016L~\u0015\u0006a\u0000!";
      k[162] = "\bO\u001d\u0010i\u0014\u0007\u0018\u001cuaC\u0010\u0011D\u0019S\u0014WJ\u001aE\u0004WWK\u001c\u0010z@\u0006\t#";
      k[163] = "\u0012]sqz(CTn/\u0003q\u0014GruoCG\u0004(-\u0003%\u0012\u0005(o|yE\u0000p\u0012";
      k[164] = ";I\u0007JmU4\u001e\u0006/e\u0002#\u0017^CWQfN\u0002/1\u0004aMDPmSd\u00159";
      k[165] = "yx\u0005T=}a$\u0013VQa\u0005=@BarxxNA(M|z\u0014\u0018n09t\u0017QQ";
      k[166] = "<\u0015\u0000\u0005\u0019h\u007f\u0007\u0003\u0019}gh~\u0004\u0005M~{\u0005\u0001\u0019D>";
      k[167] = "jA]x*9?\u001c]~M-QDWrvxj@\u0013z$";
      k[168] = "K6H*(\r\u001ekH,OǡpeH#2\u0014\u0001nZ(usAg\u0004k2\f\u001d0\u00013O";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(1205489717165976L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1205489717165976L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(1205489717165976L, 0L);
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
         if (var8 != 't' && var8 != 'L' && var8 != 'n' && var8 != 227) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E881" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
