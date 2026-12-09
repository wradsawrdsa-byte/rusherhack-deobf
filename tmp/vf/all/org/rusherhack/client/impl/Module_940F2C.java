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
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.rusherhack.client.C_B160FD;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_940F2C extends ToggleableModule {
   private final NumberSetting<Float> Ӓ;
   private final BooleanSetting Ƅ;
   private final BooleanSetting a;
   private final EnumSetting<Enum_FE5E59> М;
   private final BooleanSetting Ŗ;
   public static Module_940F2C Б;
   private final BooleanSetting ʁ;
   private static final long b = C_D10D50.a(7507917157029588480L, 7606959424246573775L, MethodHandles.lookup().lookupClass()).a(152089147768761L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[102];
   private static final String[] l = new String[102];

   @Subscribe
   private void П(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_940F2C.b J
      // 03: ldc2_w 44062148320685
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3705400541968775907
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 3702087665260644287
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/impl/Module_940F2C.ǥ ()Z
      // 21: aload 4
      // 23: ifnull 71
      // 26: ifeq 74
      // 29: goto 39
      // 2c: ldc2_w 3704033568769073458
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 3703212188465063258
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/Module_940F2C.М Lorg/rusherhack/core/setting/EnumSetting;
      // 43: ldc2_w 3708836449875179906
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c: checkcast org/rusherhack/client/impl/Enum_FE5E59
      // 4f: ldc2_w 3709673468393246970
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getstatic org/rusherhack/client/impl/Enum_FE5E59.NORMAL Lorg/rusherhack/client/impl/Enum_FE5E59;
      // 58: ldc2_w 3703113145540673281
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 61: goto 71
      // 64: ldc2_w 3704033568769073458
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: ifne 75
      // 74: return
      // 75: aload 0
      // 76: ldc2_w 3703594991750817859
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 7f: bipush 3
      // 80: bipush 5
      // 81: iand
      // 82: dup
      // 83: dup
      // 84: pop2
      // 85: ldc2_w 3702254496572806320
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 8e: pop
      // 8f: return
   }

   @Subscribe
   private void ӻ(EventUpdate var1) {
      long var2 = b ^ 26326650654522L;
      long var10000 = -2163128824226813836L;
      Setting[] var4 = Module_C7F15E.Ã();
      Module_940F2C var11 = this;

      label56: {
         try {
            long var24 = -2165303158891300915L;
            var24 = -2166423854781601003L;
            Enum_FE5E59 var12 = var11.М.getValue();
            var24 = -2163295584152670107L;
            long var10002 = -2165345027275084394L;
            var13 = var12.equals(Enum_FE5E59.BARITONE);
            if (var4 == null) {
               break label56;
            }

            if (var13 == 0) {
               return;
            }
         } catch (class_151 var8) {
            long var10001 = -2166124745378909275L;
            throw a(var8);
         }

         long var27 = -2164178635422132952L;
         var13 = this.ǥ();
      }

      label46: {
         try {
            if (var4 == null) {
               break label46;
            }

            if (var13 == 0) {
               return;
            }
         } catch (class_151 var7) {
            long var28 = -2166124745378909275L;
            throw a(var7);
         }

         var10000 = -2162909497256223110L;
         long var29 = -2165715547154836618L;
         var29 = -2167131308949278598L;
         int var15 = Globals.mc.field_1724.field_6012;
         int var31 = d<"g">(5238, 7768269805835430033L ^ var2);
         boolean var10003 = true;
         var13 = var15 % var31;
      }

      label36: {
         try {
            if (var4 == null) {
               break label36;
            }

            if (var13 != 0) {
               return;
            }
         } catch (class_151 var6) {
            long var32 = -2166124745378909275L;
            throw a(var6);
         }

         d<"g">(23895, 1782243561840861618L ^ var2);
         boolean var40 = true;
         var10000 = -2162909497256223110L;
         long var33 = -2165715547154836618L;
         var33 = -2164894888107095173L;
         float var17 = Globals.mc.field_1724.method_36454() / 45.0F;
         var33 = -2164288529029220447L;
         int var18 = Math.round(var17);
         int var36 = d<"g">(8183, 2106501916537266961L ^ var2);
         boolean var46 = true;
         var13 = var18 * var36;
      }

      float var19 = (float)var13;
      long var41 = -2167350123832422958L;
      class_243 var9 = C_B160FD.Ƀ(var19, 10.0F);
      var10000 = -2162909497256223110L;
      long var37 = -2165715547154836618L;
      var37 = -2167050967945364513L;
      class_243 var21 = Globals.mc.field_1724.method_73189();
      long var10004 = -2166739025612112853L;
      class_243 var5 = var21.method_1031(0.0, 0.2, 0.0);
      long var47 = -2166910557198933110L;
      var47 = -2165906371599506977L;
      int var42 = class_3532.method_15357(var5.field_1352);
      var10004 = -2166637633683618438L;
      var10004 = -2165906371599506977L;
      int var49 = class_3532.method_15357(var5.field_1351);
      long var10005 = -2164467228622097271L;
      var10005 = -2165906371599506977L;
      class_2338 var22 = new class_2338(var42, var49, class_3532.method_15357(var5.field_1350));
      var41 = -2166910557198933110L;
      int var39 = (int)var9.field_1352;
      int var44 = 3 ^ 3;
      boolean var53 = true;
      var10004 = -2164467228622097271L;
      int var50 = (int)var9.field_1350;
      var10004 = -2164770677870954971L;
      class_2338 var10 = var22.method_10069(var39, var44, var50);
      var10000 = -2164375174382823077L;
      var41 = -2165461408509743550L;
      C_C80E8A.ˁ.χ(var10);
   }

   public Module_940F2C() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_940F2C.b J
      // 003: ldc2_w 135754416716878
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1337403397609659136
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: aload 0
      // 012: dup
      // 013: dup_x1
      // 014: dup2
      // 015: dup2
      // 016: sipush 4899
      // 019: ldc2_w 1504022778015928566
      // 01c: lload 1
      // 01d: lxor
      // 01e: pop2
      // 01f: pop
      // 020: ldc_w "thArb|Yv"
      // 023: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 026: sipush 23394
      // 029: ldc2_w 236268148392335539
      // 02c: lload 1
      // 02d: lxor
      // 02e: pop2
      // 02f: pop
      // 030: ldc_w "Automatically walks"
      // 033: ldc2_w 1340756543182149002
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MOVEMENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 03c: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 03f: new org/rusherhack/core/setting/EnumSetting
      // 042: aload 0
      // 043: dup_x2
      // 044: dup
      // 045: pop2
      // 046: dup
      // 047: sipush 16546
      // 04a: ldc2_w 7007767308173247344
      // 04d: lload 1
      // 04e: lxor
      // 04f: pop2
      // 050: pop
      // 051: ldc_w "xrQx"
      // 054: ldc2_w 1334796779273030318
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: checkcast java/lang/String
      // 05d: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 060: ldc2_w 1339886007981404441
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: getstatic org/rusherhack/client/impl/Enum_FE5E59.NORMAL Lorg/rusherhack/client/impl/Enum_FE5E59;
      // 069: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 06c: putfield org/rusherhack/client/impl/Module_940F2C.М Lorg/rusherhack/core/setting/EnumSetting;
      // 06f: new org/rusherhack/core/setting/BooleanSetting
      // 072: aload 0
      // 073: dup
      // 074: pop2
      // 075: dup
      // 076: sipush 1444
      // 079: ldc2_w 2111648885380826736
      // 07c: lload 1
      // 07d: lxor
      // 07e: pop2
      // 07f: pop
      // 080: ldc_w "OnlyElytra"
      // 083: ldc2_w 1334730670005679426
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/String
      // 08c: bipush 3
      // 08d: bipush 3
      // 08e: ixor
      // 08f: bipush 1
      // 090: dup
      // 091: pop2
      // 092: ldc2_w 1340288106577397413
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09e: putfield org/rusherhack/client/impl/Module_940F2C.Ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1: new org/rusherhack/core/setting/BooleanSetting
      // 0a4: aload 0
      // 0a5: dup
      // 0a6: pop2
      // 0a7: dup
      // 0a8: sipush 18432
      // 0ab: ldc2_w 7070052928570100694
      // 0ae: lload 1
      // 0af: lxor
      // 0b0: pop2
      // 0b1: pop
      // 0b2: ldc_w "e|@nPJ]tYxp|At[z"
      // 0b5: ldc2_w 1334796779273030318
      // 0b8: lload 1
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/String
      // 0be: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 0c1: bipush 2
      // 0c2: bipush 3
      // 0c3: ixor
      // 0c4: dup
      // 0c5: dup
      // 0c6: pop2
      // 0c7: ldc2_w 1340288106577397413
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0d3: putfield org/rusherhack/client/impl/Module_940F2C.a Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d6: new org/rusherhack/core/setting/BooleanSetting
      // 0d9: aload 0
      // 0da: dup
      // 0db: pop2
      // 0dc: dup
      // 0dd: sipush 21679
      // 0e0: ldc2_w 280151613562361727
      // 0e3: lload 1
      // 0e4: lxor
      // 0e5: pop2
      // 0e6: pop
      // 0e7: ldc_w "PauseOnLag"
      // 0ea: ldc2_w 1334730670005679426
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/lang/String
      // 0f3: bipush 3
      // 0f4: bipush 3
      // 0f5: ixor
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: ldc2_w 1340288106577397413
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 102: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 105: putfield org/rusherhack/client/impl/Module_940F2C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 108: new org/rusherhack/core/setting/NumberSetting
      // 10b: aload 0
      // 10c: dup
      // 10d: pop2
      // 10e: dup
      // 10f: sipush 1504
      // 112: ldc2_w 7509871383799580215
      // 115: lload 1
      // 116: lxor
      // 117: pop2
      // 118: pop
      // 119: ldc_w "YPqTd"
      // 11c: ldc2_w 1334796779273030318
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: checkcast java/lang/String
      // 125: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 128: fconst_2
      // 129: ldc2_w 1333575867468725645
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 132: fconst_0
      // 133: ldc2_w 1333575867468725645
      // 136: lload 1
      // 137: pop2
      // 138: pop2
      // 139: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 13c: ldc_w 5.0
      // 13f: ldc2_w 1333575867468725645
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 148: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 14b: putfield org/rusherhack/client/impl/Module_940F2C.Ӓ Lorg/rusherhack/core/setting/NumberSetting;
      // 14e: new org/rusherhack/core/setting/BooleanSetting
      // 151: aload 0
      // 152: dup
      // 153: pop2
      // 154: dup
      // 155: sipush 20613
      // 158: ldc2_w 4567358080493687638
      // 15b: lload 1
      // 15c: lxor
      // 15d: pop2
      // 15e: pop
      // 15f: ldc_w "N h0m"
      // 162: ldc2_w 1334730670005679426
      // 165: lload 1
      // 166: pop2
      // 167: pop2
      // 168: checkcast java/lang/String
      // 16b: bipush 5
      // 16c: bipush 3
      // 16d: ishr
      // 16e: bipush 1
      // 16f: dup
      // 170: pop2
      // 171: ldc2_w 1340288106577397413
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 17a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 17d: bipush 3
      // 17e: bipush 5
      // 17f: iand
      // 180: dup
      // 181: dup
      // 182: pop2
      // 183: ldc2_w 1335243133141518484
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/core/setting/BooleanSetting.setHidden (Z)Lorg/rusherhack/core/setting/BooleanSetting;
      // 18c: putfield org/rusherhack/client/impl/Module_940F2C.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 18f: ldc2_w 1340547140056461031
      // 192: lload 1
      // 193: pop2
      // 194: pop2
      // 195: putstatic org/rusherhack/client/impl/Module_940F2C.Б Lorg/rusherhack/client/impl/Module_940F2C;
      // 198: astore 3
      // 199: aload 3
      // 19a: ifnull 27a
      // 19d: ldc2_w 1333215108010717335
      // 1a0: lload 1
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getstatic org/rusherhack/client/џ.Ƴ Z
      // 1a6: ifeq 1f1
      // 1a9: goto 1b9
      // 1ac: ldc2_w 1334206246502285521
      // 1af: lload 1
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: checkcast net/minecraft/class_151
      // 1b5: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: bipush 3
      // 1bb: bipush 5
      // 1bc: iand
      // 1bd: dup
      // 1be: dup
      // 1bf: pop2
      // 1c0: anewarray 75
      // 1c3: bipush 1
      // 1c4: dup
      // 1c5: pop2
      // 1c6: dup
      // 1c7: bipush 3
      // 1c8: bipush 4
      // 1c9: iand
      // 1ca: bipush 1
      // 1cb: dup
      // 1cc: pop2
      // 1cd: aload 0
      // 1ce: ldc2_w 1335071796166214841
      // 1d1: lload 1
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getfield org/rusherhack/client/impl/Module_940F2C.М Lorg/rusherhack/core/setting/EnumSetting;
      // 1d7: aastore
      // 1d8: ldc2_w 1334166179837817617
      // 1db: lload 1
      // 1dc: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_940F2C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 1f1
      // 1e4: ldc2_w 1334206246502285521
      // 1e7: lload 1
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: checkcast net/minecraft/class_151
      // 1ed: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f0: athrow
      // 1f1: aload 0
      // 1f2: ldc2_w 1334264357524211987
      // 1f5: lload 1
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getfield org/rusherhack/client/impl/Module_940F2C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fb: bipush 2
      // 1fc: bipush 3
      // 1fd: ixor
      // 1fe: dup
      // 1ff: dup
      // 200: pop2
      // 201: anewarray 75
      // 204: bipush 1
      // 205: dup
      // 206: pop2
      // 207: dup
      // 208: bipush 3
      // 209: bipush 4
      // 20a: iand
      // 20b: bipush 1
      // 20c: dup
      // 20d: pop2
      // 20e: aload 0
      // 20f: ldc2_w 1340945465646863669
      // 212: lload 1
      // 213: pop2
      // 214: pop2
      // 215: getfield org/rusherhack/client/impl/Module_940F2C.Ӓ Lorg/rusherhack/core/setting/NumberSetting;
      // 218: aastore
      // 219: ldc2_w 1341107221372276681
      // 21c: lload 1
      // 21d: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_940F2C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 222: aload 0
      // 223: bipush 4
      // 224: bipush 1
      // 225: dup
      // 226: pop2
      // 227: anewarray 75
      // 22a: bipush 1
      // 22b: dup
      // 22c: pop2
      // 22d: dup
      // 22e: bipush 3
      // 22f: bipush 2
      // 230: ishr
      // 231: bipush 1
      // 232: dup
      // 233: pop2
      // 234: aload 0
      // 235: ldc2_w 1334505033299799334
      // 238: lload 1
      // 239: pop2
      // 23a: pop2
      // 23b: getfield org/rusherhack/client/impl/Module_940F2C.Ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 23e: aastore
      // 23f: dup
      // 240: bipush 5
      // 241: bipush 2
      // 242: ishr
      // 243: dup
      // 244: dup
      // 245: pop2
      // 246: aload 0
      // 247: ldc2_w 1340088015379718671
      // 24a: lload 1
      // 24b: pop2
      // 24c: pop2
      // 24d: getfield org/rusherhack/client/impl/Module_940F2C.a Lorg/rusherhack/core/setting/BooleanSetting;
      // 250: aastore
      // 251: dup
      // 252: bipush 2
      // 253: bipush 1
      // 254: dup
      // 255: pop2
      // 256: aload 0
      // 257: ldc2_w 1334264357524211987
      // 25a: lload 1
      // 25b: pop2
      // 25c: pop2
      // 25d: getfield org/rusherhack/client/impl/Module_940F2C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 260: aastore
      // 261: dup
      // 262: bipush 3
      // 263: bipush 1
      // 264: dup
      // 265: pop2
      // 266: aload 0
      // 267: ldc2_w 1334365307726858591
      // 26a: lload 1
      // 26b: pop2
      // 26c: pop2
      // 26d: getfield org/rusherhack/client/impl/Module_940F2C.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 270: aastore
      // 271: ldc2_w 1334166179837817617
      // 274: lload 1
      // 275: invokedynamic á (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_940F2C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: return
   }

   public boolean ǥ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_940F2C.b J
      // 003: ldc2_w 30256383790762
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -2275714471984469532
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w -2275608659105653938
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 020: aload 3
      // 021: ifnull 04d
      // 024: ifne 04e
      // 027: goto 037
      // 02a: ldc2_w -2278701081646419403
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: bipush 3
      // 038: bipush 4
      // 039: iand
      // 03a: bipush 1
      // 03b: dup
      // 03c: pop2
      // 03d: goto 04d
      // 040: ldc2_w -2278701081646419403
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: ireturn
      // 04e: ldc2_w -2275512771899400214
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w -2278300955552214298
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: ifnull 095
      // 063: aload 4
      // 065: ldc2_w -2277616110670682013
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/client/impl/Module_940F2C.Ϻ ()Z
      // 06e: aload 3
      // 06f: ifnull 0d0
      // 072: goto 082
      // 075: ldc2_w -2278701081646419403
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: ifeq 0a7
      // 085: goto 095
      // 088: ldc2_w -2278701081646419403
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: bipush 0
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: ireturn
      // 09a: ldc2_w -2278701081646419403
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: aload 4
      // 0a9: ldc2_w -2277906295838493091
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: getfield org/rusherhack/client/impl/Module_940F2C.М Lorg/rusherhack/core/setting/EnumSetting;
      // 0b2: ldc2_w -2269993920917902715
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bb: checkcast org/rusherhack/client/impl/Enum_FE5E59
      // 0be: ldc2_w -2270839184699325443
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getstatic org/rusherhack/client/impl/Enum_FE5E59.NORMAL Lorg/rusherhack/client/impl/Enum_FE5E59;
      // 0c7: ldc2_w -2277930400439915514
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0d0: aload 3
      // 0d1: ifnull 10b
      // 0d4: ifeq 1a6
      // 0d7: goto 0e7
      // 0da: ldc2_w -2278701081646419403
      // 0dd: lload 1
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: ldc2_w -2276969515208681269
      // 0ea: lload 1
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getstatic org/rusherhack/client/impl/C_C80E8A.ˁ Lorg/rusherhack/client/impl/C_3EA4D3;
      // 0f0: ldc2_w -2277177903533484231
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokeinterface org/rusherhack/client/impl/C_3EA4D3.ʦ ()Z 1
      // 0fb: goto 10b
      // 0fe: ldc2_w -2278701081646419403
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: aload 3
      // 10c: ifnull 152
      // 10f: ifeq 1a6
      // 112: goto 122
      // 115: ldc2_w -2278701081646419403
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: aload 4
      // 124: ldc2_w -2278541181419717701
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: getfield org/rusherhack/client/impl/Module_940F2C.ʁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12d: ldc2_w -2269993920917902715
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 136: checkcast java/lang/Boolean
      // 139: ldc2_w -2270254678289676645
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 142: goto 152
      // 145: ldc2_w -2278701081646419403
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast net/minecraft/class_151
      // 14e: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 151: athrow
      // 152: aload 3
      // 153: ifnull 1a5
      // 156: ifeq 1a1
      // 159: goto 169
      // 15c: ldc2_w -2278701081646419403
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: checkcast net/minecraft/class_151
      // 165: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 168: athrow
      // 169: ldc2_w -2275995618030634369
      // 16c: lload 1
      // 16d: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_940F2C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: sipush 4865
      // 175: ldc2_w 1426741261348446777
      // 178: lload 1
      // 179: lxor
      // 17a: pop2
      // 17b: pop
      // 17c: ldc_w "baritone active "
      // 17f: swap
      // 180: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 185: ldc2_w -2275561996935654914
      // 188: lload 1
      // 189: pop2
      // 18a: pop2
      // 18b: checkcast java/lang/String
      // 18e: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 191: goto 1a1
      // 194: ldc2_w -2278701081646419403
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_151
      // 19d: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a0: athrow
      // 1a1: bipush 0
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: ireturn
      // 1a6: ldc2_w -2275512771899400214
      // 1a9: lload 1
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1af: ldc2_w -2278300955552214298
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b8: ldc2_w -2278648988525216973
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 1c1: ldc2_w -2270546080482970866
      // 1c4: lload 1
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast net/minecraft/class_1304
      // 1ca: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 1cd: astore 0
      // 1ce: aload 4
      // 1d0: ldc2_w -2278401730733088830
      // 1d3: lload 1
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getfield org/rusherhack/client/impl/Module_940F2C.Ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d9: ldc2_w -2269993920917902715
      // 1dc: lload 1
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e2: checkcast java/lang/Boolean
      // 1e5: ldc2_w -2270254678289676645
      // 1e8: lload 1
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ee: aload 3
      // 1ef: ifnull 26d
      // 1f2: ifeq 24d
      // 1f5: goto 205
      // 1f8: ldc2_w -2278701081646419403
      // 1fb: lload 1
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: checkcast net/minecraft/class_151
      // 201: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 204: athrow
      // 205: aload 0
      // 206: ldc2_w -2277827675050434990
      // 209: lload 1
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_1799
      // 20f: invokestatic org/rusherhack/client/api/utils/ItemUtils.isGlideable (Lnet/minecraft/class_1799;)Z
      // 212: aload 3
      // 213: ifnull 26d
      // 216: goto 226
      // 219: ldc2_w -2278701081646419403
      // 21c: lload 1
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast net/minecraft/class_151
      // 222: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 225: athrow
      // 226: ifeq 24d
      // 229: goto 239
      // 22c: ldc2_w -2278701081646419403
      // 22f: lload 1
      // 230: pop2
      // 231: pop2
      // 232: checkcast net/minecraft/class_151
      // 235: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 238: athrow
      // 239: bipush 5
      // 23a: bipush 3
      // 23b: ishr
      // 23c: bipush 1
      // 23d: dup
      // 23e: pop2
      // 23f: ireturn
      // 240: ldc2_w -2278701081646419403
      // 243: lload 1
      // 244: pop2
      // 245: pop2
      // 246: checkcast net/minecraft/class_151
      // 249: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24c: athrow
      // 24d: aload 4
      // 24f: ldc2_w -2270779581378227989
      // 252: lload 1
      // 253: pop2
      // 254: pop2
      // 255: getfield org/rusherhack/client/impl/Module_940F2C.a Lorg/rusherhack/core/setting/BooleanSetting;
      // 258: ldc2_w -2269993920917902715
      // 25b: lload 1
      // 25c: pop2
      // 25d: pop2
      // 25e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 261: checkcast java/lang/Boolean
      // 264: ldc2_w -2270254678289676645
      // 267: lload 1
      // 268: pop2
      // 269: pop2
      // 26a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 26d: aload 3
      // 26e: ifnull 2d5
      // 271: ifeq 2d1
      // 274: goto 284
      // 277: ldc2_w -2278701081646419403
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast net/minecraft/class_151
      // 280: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 283: athrow
      // 284: ldc2_w -2277303160704403837
      // 287: lload 1
      // 288: pop2
      // 289: pop2
      // 28a: getstatic org/rusherhack/client/impl/Module_9EA2A6.č Lorg/rusherhack/client/impl/Module_9EA2A6;
      // 28d: ldc2_w -2276624675758058950
      // 290: lload 1
      // 291: pop2
      // 292: pop2
      // 293: invokevirtual org/rusherhack/client/impl/Module_9EA2A6.Փ ()Z
      // 296: aload 3
      // 297: ifnull 2d5
      // 29a: goto 2aa
      // 29d: ldc2_w -2278701081646419403
      // 2a0: lload 1
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: ifeq 2d1
      // 2ad: goto 2bd
      // 2b0: ldc2_w -2278701081646419403
      // 2b3: lload 1
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: checkcast net/minecraft/class_151
      // 2b9: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bc: athrow
      // 2bd: bipush 3
      // 2be: bipush 3
      // 2bf: ixor
      // 2c0: bipush 1
      // 2c1: dup
      // 2c2: pop2
      // 2c3: ireturn
      // 2c4: ldc2_w -2278701081646419403
      // 2c7: lload 1
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: checkcast net/minecraft/class_151
      // 2cd: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d0: athrow
      // 2d1: bipush 1
      // 2d2: dup
      // 2d3: dup
      // 2d4: pop2
      // 2d5: ireturn
   }

   private boolean Ϻ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_940F2C.b J
      // 03: ldc2_w 110940305216078
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4363837252944508160
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 4360713472875505427
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_940F2C.Ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c: ldc2_w 4367123762821052001
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast java/lang/Boolean
      // 28: ldc2_w 4366820411721767551
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 31: aload 3
      // 32: ifnull c8
      // 35: ifeq c4
      // 38: goto 48
      // 3b: ldc2_w 4360630210527456977
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: ldc2_w 4359581299428463551
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: invokestatic java/lang/System.currentTimeMillis ()J
      // 51: ldc2_w 4360467312025858005
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 5a: ldc2_w 4367273272355401315
      // 5d: lload 1
      // 5e: pop2
      // 5f: pop2
      // 60: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getLastUpdate ()J
      // 63: lsub
      // 64: l2f
      // 65: aload 0
      // 66: ldc2_w 4367332041868344117
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: getfield org/rusherhack/client/impl/Module_940F2C.Ӓ Lorg/rusherhack/core/setting/NumberSetting;
      // 6f: ldc2_w 4367123762821052001
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 78: checkcast java/lang/Float
      // 7b: ldc2_w 4361274191708320003
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual java/lang/Float.floatValue ()F
      // 84: ldc_w 1000.0
      // 87: fmul
      // 88: fcmpl
      // 89: aload 3
      // 8a: ifnull c8
      // 8d: goto 9d
      // 90: ldc2_w 4360630210527456977
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: ifle c4
      // a0: goto b0
      // a3: ldc2_w 4360630210527456977
      // a6: lload 1
      // a7: pop2
      // a8: pop2
      // a9: checkcast net/minecraft/class_151
      // ac: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // af: athrow
      // b0: bipush 4
      // b1: bipush 5
      // b2: ixor
      // b3: dup
      // b4: dup
      // b5: pop2
      // b6: ireturn
      // b7: ldc2_w 4360630210527456977
      // ba: lload 1
      // bb: pop2
      // bc: pop2
      // bd: checkcast net/minecraft/class_151
      // c0: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c3: athrow
      // c4: bipush 0
      // c5: bipush 1
      // c6: dup
      // c7: pop2
      // c8: ireturn
   }

   static {
      b();
      long var11 = b ^ 77528501761249L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[9];
      int var18 = 0;
      String var17 = "\t þ\u001e\u0016É\"\u0014åC\u0083A\u0003ÞêÌe\u0099\u008e\u0006rÒõÉ |\u001aÍ{{\u0080YÚ6\u000f²Ð6zJÂ\u0011l±ó»\u0082\u008b9ïÁ\u0000ùä\u0085Qô(T\u0094´T\\`¥\u0006 \u001b\u00ad\u0089§aäSPKC1³ Y.8 \"\u009cR¢HëÌ\u00ad\f*`ïÔé\u0010xs=4\u000e<Ò\u009e¿êZ§wîÝ¸ ¥1K0Ò\u007fÿWýÄ\u0089s\u0015Xò¶ç. Mq\u0084!\u0010z\u0014Vü¨º(¹(\u0012hýâ¬\u0018l|øÝ¬æ\fë\u000e\u009b:]ÜÅ\u0012k\u009eGËÒs\u0084Ê\u0095í\u007fZæ\u0019ñYx&à\u0010k\u007fcà\u0015\u0005Ä&Oß æ«t¡\u000b";
      int var19 = "\t þ\u001e\u0016É\"\u0014åC\u0083A\u0003ÞêÌe\u0099\u008e\u0006rÒõÉ |\u001aÍ{{\u0080YÚ6\u000f²Ð6zJÂ\u0011l±ó»\u0082\u008b9ïÁ\u0000ùä\u0085Qô(T\u0094´T\\`¥\u0006 \u001b\u00ad\u0089§aäSPKC1³ Y.8 \"\u009cR¢HëÌ\u00ad\f*`ïÔé\u0010xs=4\u000e<Ò\u009e¿êZ§wîÝ¸ ¥1K0Ò\u007fÿWýÄ\u0089s\u0015Xò¶ç. Mq\u0084!\u0010z\u0014Vü¨º(¹(\u0012hýâ¬\u0018l|øÝ¬æ\fë\u000e\u009b:]ÜÅ\u0012k\u009eGËÒs\u0084Ê\u0095í\u007fZæ\u0019ñYx&à\u0010k\u007fcà\u0015\u0005Ä&Oß æ«t¡\u000b"
         .length();
      char var16 = 24;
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
                     e = new String[9];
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
                     String var4 = "\u0097\u0098A>ãC<ol\u0092\u0095\u009b\u0091?¨Ù¹\u0010\u0007ý\u001cÀ\bÄ";
                     int var5 = "\u0097\u0098A>ãC<ol\u0092\u0095\u009b\u0091?¨Ù¹\u0010\u0007ý\u001cÀ\bÄ".length();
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

                  var17 = "<\u0092_¡\u0015\u0093\u0089\u001c\u008d9uñ\u008dÛ\u001bÙ(,\u0004<ó\u008dT\u008bÚl/µ\u0086KàÉí#\u0007v¶=-\u001bÕøÔr,¸\u0017W6/k\u00069\u009b`?(";
                  var19 = "<\u0092_¡\u0015\u0093\u0089\u001c\u008d9uñ\u008dÛ\u001bÙ(,\u0004<ó\u008dT\u008bÚl/µ\u0086KàÉí#\u0007v¶=-\u001bÕøÔr,¸\u0017W6/k\u00069\u009b`?("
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20803;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_940F2C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_940F2C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23812;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_940F2C", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_940F2C" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 48;
               case 1 -> 49;
               case 2 -> 28;
               case 3 -> 60;
               case 4 -> 15;
               case 5 -> 50;
               case 6 -> 23;
               case 7 -> 30;
               case 8 -> 16;
               case 9 -> 0;
               case 10 -> 46;
               case 11 -> 8;
               case 12 -> 25;
               case 13 -> 43;
               case 14 -> 55;
               case 15 -> 19;
               case 16 -> 27;
               case 17 -> 61;
               case 18 -> 13;
               case 19 -> 33;
               case 20 -> 14;
               case 21 -> 29;
               case 22 -> 11;
               case 23 -> 47;
               case 24 -> 1;
               case 25 -> 53;
               case 26 -> 2;
               case 27 -> 59;
               case 28 -> 3;
               case 29 -> 62;
               case 30 -> 26;
               case 31 -> 58;
               case 32 -> 6;
               case 33 -> 52;
               case 34 -> 34;
               case 35 -> 4;
               case 36 -> 42;
               case 37 -> 36;
               case 38 -> 54;
               case 39 -> 44;
               case 40 -> 63;
               case 41 -> 41;
               case 42 -> 31;
               case 43 -> 38;
               case 44 -> 32;
               case 45 -> 12;
               case 46 -> 7;
               case 47 -> 5;
               case 48 -> 35;
               case 49 -> 20;
               case 50 -> 45;
               case 51 -> 57;
               case 52 -> 18;
               case 53 -> 56;
               case 54 -> 22;
               case 55 -> 51;
               case 56 -> 24;
               case 57 -> 17;
               case 58 -> 9;
               case 59 -> 40;
               case 60 -> 39;
               case 61 -> 21;
               case 62 -> 10;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "XI(\u0016O_XI?JCPB\u0002?TCEEsk\f\u0014";
      k[1] = "\u0011L\u0014kx\u001e\u0011L\u00037t\u0011\u000b\u0007\u0003)t\u0004\fvQv%C";
      k[2] = "GLM\n\u0019kGLZV\u0015d]\u0007ZH\u0015qZv\b\u0013M;";
      k[3] = "O>/7*\u0016S$-k0\u0002C'fz4\nE\"<71\u000eP fȁ";
      k[4] = "\nLk\u0019C\u0002\u0016ViEY\u0016\u0006U\"T]\u001e\u0000Px\u0019X\u001a\u0015R\"ʢ";
      k[5] = "TAk~Q\u000fH[i\"K\u001bXX\"3L\b^\u001d\u007f5W\u000eR]k~a\u0015T_i1M)^Gx9M\u001d";
      k[6] = "XPcbq\u0018DJa>k\fTI*/o\u0004RLpbj\u0000GN*ƿ";
      k[7] = boolean.class;
      l[7] = "java/lang/Boolean";
      k[8] = "\f)f\bj\u0018\f)qTf\u0017\u0016bqJf\u0002\u0011\u0013!\u00177";
      k[9] = "0%\b\b:5,?\nT !<<AE'2:y\u001cC<469\b\b\u001b%+#\u0006H/";
      k[10] = "\u001a\u0015\fJ0O\u0011\u001a\u001d\u0005QA\u001a\u0011\u0019_";
      k[11] = "MZ#\u001b\nFMZ4G\u0006IW\u00114Y\u0006\\P`f\u0000V";
      k[12] = "'<\r[u\u0013;&\u000f\u0007o\u0007+%D\u0016k\u000f- \u001e[n\u000b8\"Dƌ";
      k[13] = "vnD}^7}aU224scW}\u001e";
      k[14] = "SI}:K\u0005OS\u007ffQ\u0011_P4wU\u0019YUn:P\u001dLW4Ť";
      k[15] = "\u0015\u0001Y5A}<8E/C!&,U,\b0!?SiU6:9_)A}\u001d(B3O=)v";
      k[16] = " (BG==<2@\u001b'),1\u000b\n#!*4QG.8&tC\f.<:(@G\"'+/I\fa\u001c =B\u0005*)-6@$ ,:6@";
      k[17] = "ree(J\rn\u007fgtP\u0019~|,eW\nx9qcL\ftye(}\u0016hzQcL\ftye";
      k[18] = "iD\u007fQWlu^}\rMxe]6\u001cIpcXlQDio\u0018m\u000bLuu\u0018Q\u000b@tSBq\u0013V";
      k[19] = "eCcj!pyYa6;diZ*'?lo_pj2uc\u001fq0:iy\u001fG,2q_Em( ";
      k[20] = "} xs\u007fvv/i<\u0002ne(`u";
      k[21] = void.class;
      l[21] = "java/lang/Void";
      k[22] = "}\u007f\u00160'\u0006ae\u0014l=\u0012qf_}9\u001awc\u000504\u0003{#6r:\u0011sa\u0002";
      k[23] = "\b[9Xk\u007f\u0014A;\u0004qk\u0004Bp\u0015uc\u0002G*Xpg\u0017Epл";
      k[24] = "mya\u001a<\\qccF&Ha`(W\"@ger\u001a'Drg(ϱ";
      k[25] = "!Z$\u000b@;=@&WZ/-CmF^'+F7\u000bS>'\u00066Q[\"=\u0006,GX+-\\0\u000bb\"/Q&W{ >]7\u0001p;'D'@@";
      k[26] = ",Z3\u0010\u0001E0@1L\u001bQ Cz]\u001fY&F \u0010\u0012@*\u00061H\u0016^7[z]\u001fY&F \u0010\u001a^3] \u00106F&F w\u001d@6\\\u0000W\u0010[";
      k[27] = "Nw+j>cEx:%VcKw)";
      k[28] = float.class;
      l[28] = "java/lang/Float";
      k[29] = ":\u0015R7&!\u0013,N-$}\t8^.ol\u000e+Xk2j\u0015-T+&!2<I1(a\u0006b";
      k[30] = "#<1?g\u0003?&3c}\u0017/%xry\u001f) \"?t\u0006%`0tt\u00029<3?x\u0019(;:t;;#*#}p5-:3vz\u00045";
      k[31] = "8u\u0006f5)$o\u0004:/=4lO++52i\u0015f&,>)\u0013-)82uO\u001a\"23b\u0013\u000b(2#b\u0019<";
      k[32] = "K\u0013\neS\u0011W\t\b9I\u0005G\nC(N\u0016AO\u001e.U\u0010M\u000f\neo\u0011I\u0003\b9r\u0001P\u0015\u0004%F";
      k[33] = "\u000f-\r@\u001d(\u00137\u000f\u001c\u0007<\u00034D\r\u00034\u00051\u001e@а";
      k[34] = "Act\u0003]o]yv_G{Mz=NCsK\u007fg\u0003NjG?uHNn[cv\u0003BuJd\u007fH\u0001WAufAJ";
      k[35] = "97k$X#\u0010\u000ew>Z\u007f\n\u001ag=\u0011n\r\taxLh\u0016\u000fm8X#1\u001ep\"Vc\u0005@";
      k[36] = "6L@EEi*VB\u0019_}:U\t\b[u<PSEϳ";
      k[37] = "FDyFf\u000bMKh\t\u0005\u0006XM";
      k[38] = int.class;
      l[38] = "java/lang/Integer";
      k[39] = "H<d\u0001\u001d\bH<s]\u0011\u0007RwsC\u0011\u0012U\u0006\"\u001cCY";
      k[40] = "\u0010\u0012;\u0017\u0017)\u0010\u0012,K\u001b&\nY,U\u001b3\r(|\fIr";
      k[41] = double.class;
      l[41] = "java/lang/Double";
      k[42] = "`N{nS}`Nl2_rz\u0005l,_g}t=t\r";
      k[43] = "(\\\u0018Ky\u00074F\u001a\u0017c\u0013$EQ\u0006g\u001b\"@\u000bKI";
      k[44] = "K(\n66P@'\u001byKER=\u0019:";
      k[45] = long.class;
      l[45] = "java/lang/Long";
      k[46] = "dcrN\u0000fxyp\u0012\u001arhz;\u0003\u001ezn\u007faN\u001b~{};ɟ";
      k[47] = "E/(\u007fX \u0000sh# -\u0017/McJ\u001f\u0016?j\u007fF+\u0000CqaA|\u0015{uc\u0011){.fw\u001c|\u0019#gc\u001cD";
      k[48] = "4\rBq\ti<PP<wC\u0017jo\u0004:@\f4Fx\u00176.[N%\u0005{";
      k[49] = "K>q-+P\u000eb1qS[\u0018.\u0011%7I\u0018Rp|4E\u00176& (Zu";
      k[50] = "oF@\n{k8\u0002W_\u0002ӏT\u001e[Xy,=\u0003\u0016\u0019`";
      k[51] = "Vp\u0005C$hPb\u0006J\u00188Dl.Fc+th\u0006Fd:)n\u0012\u0010v1[z\u0014\u0014|W";
      k[52] = "0\u0013np.Z<_'!\u0015G!Q6)yuu\u0015mw\u0015Y+A--vYwG9NnE V5-n\u0019&BV5rN7N55.H#-*p-\u001cwU&<dML";
      k[53] = "\u00106\u000e*X~Yw\u001e-$%Fa\u0010+M)\u007fo\u0010;IO\u001dw\u001a7Ip@t\u0011:$";
      k[54] = "N\u0004>\u00189*BHwI\u0002<SWbJUk\t\u0007?&y5^AeEyiXU";
      k[55] = "CoV\u00161N\u0014+ACHЩxi\f\u001f&I\u0006>H\bs";
      k[56] = "tI\u0014=Ng}H\u0013P\u0010`1\u0018J<\"2vA\u001dauqs@\u0013k\r}?\tBP";
      k[57] = "\u0001dswZ\"\bet\u001a\u0004%D5-v6v\u0001lz\u001aXw_5{t\u0007+F(J#\u001a8Q9 ![*FU";
      k[58] = "/oP\u0006N\u0012##\u0019Wu\u00042<\fT\"ShlR8\u000e\r?*\u000b[\u000eQ9>";
      k[59] = "%\u001c\u000eGk\u0010l]\u001e@\u0017_}H\tFPO\u0014\u0010\u0005EfL+M\u0006Nk!%\u001c\u000eGk\u0010l]\u001e@\u0017";
      k[60] = "?\u0013E`\u001dj8\u001bB,\"ɀC\u0001\u000b?\\gy\r\u001e1L\u000b!\u0011\u0018 N1-\u0004\u00160\"w}[GeZ{1\u0012\u0016^";
      k[61] = "}3S/E\u00187&\u000e(%:\n\u0017&^a|}3S/E\u00187&\u000e(";
      k[62] = "ub`\u001f0\u000e\"&wJI\u0019Nd|\u0001+L4aw\u001b%";
      k[63] = "0\u0015M\u00138c9\u0014J~mhd@\u0018)=10\u001et\u0007c5r\u0018\t\u0013{pe";
      k[64] = "i\b\u001b'\u00145#\u001dF t< \u000bB{\u000fQfFLn\u001650\u001aPqtm(\u0018ZrK0+\u0013W\u001f";
      k[65] = "\u001dk#&Z[J/4s#б&=)*BGG*{'R";
      k[66] = "Ue\rg;\u0016Z>Hb[\u0011EL\u0015m7\u001dWi\u0015a[IEs\u0018`1K\u0004a\u000f\fg\u0001Pr\u001c3:\u0002[\u007fq";
      k[67] = "7\ft=;,2\u0007n3\u0007-a\u000bD>k:a\u0011\u0004cv8}\u001a;>u3pw?$w40\r:/m:\f";
      k[68] = "kju\u0003\u001f\u00051l/\u0003b\u0005m2\u007fD<\u0002m({8\u0000\u0019h+z\u0002\f\ff;\u0016";
      k[69] = "F.i\\\u001ahAr,Rsˠ>xfG\u00121\u0001})P\u0001\fRd|LN3W+k_s";
      k[70] = "L4\u000f\\\u0010\u001f\u0014k\u0018\\}ΰp(@\u0006\f\u0013\u001e(\u0018\u001d\u0010\u007f\u001d\"\u0017_E\u001d\u0010#\u0003_}";
      k[71] = "X\\\"Nfc\u0003P,G\u001bsTFRKcaE:sU\"%VT-Bfz9";
      k[72] = "2oo*\u0006\u0010,k+flM%m31\u0000\u007fq,hkS(3v?-\u000fK3*99lQ(-(j\u0011E0h?V";
      k[73] = "R\u001c\u0014+!t\u0005X\u0003~XŔi\u001a\b5:6\u0013\u001f\u0003/4";
      k[74] = "4Y[TH\u0005,O^A8\u0012PRQFY\u0003oW\u001eQJ><NKM\u0005\u00019\u0001\\^8";
      k[75] = "6>0P.9w&&\u0013Smj\"/\u0007\u0004:4uwkj22\"p\u0001c35";
      k[76] = "pR\u0006:v\"'\u0016\u0011o\u000fǐKT\u001a$m`1Q\u0011>c";
      k[77] = "Tc]BrS\u0003'J\u0017\u000bDoaA\u0012pQT!\u0001Bp-P%\u0004Ww\u0016\u0010eTW\u000b";
      k[78] = "\u0006W!\u0018\b]Y\u000b8\u00059]^\u0005\"\u0014n\r\u0006Wzx\u0000\fX\bw\u0016_PA\u0015";
      k[79] = "yjQ_uc..F\n\fʔBlMAn!8iF[`";
      k[80] = "\u0010\u000b^\u001f\"\u0005\u0016\u0019]\u0016\u001eёo\u0014Q\u001cr\u0006P\u0012C\u001f{";
      k[81] = "q\u0014\u0006ZE`&P\u0011\u000f<ǳJ\u0015\u0010ZMsuH\u0013Q@\u001e";
      k[82] = "\u0015/9\u0018\u0010\u000e\u0010+/[,\u0015\u001e# \u001cP\u0002\t\u0017,\u001bP\u000e\u0015#:gK\u0010\u0012t/_O\u0012B!A\n\\\u0006Ot#\u0007]\u0012OL";
      k[83] = "Ap$\u0001\tH\u001b)8Q4ղ{*/TEDDw,_H)";
      k[84] = "YqvaV@\u0007f2>9@^s01CB95>6HC\u0006h==E.YqvaV@\u0007f2>9";
      k[85] = "BLur\u001b\u0018N\u0000<# \u000e_\u001f) wY\u0005OuL[\u0007R\t./[[T\u001d";
      k[86] = "Ku.WU\u001a\u001b#-\u0013m˭+s4]RIK+kJR";
      k[87] = "m\u0003T\u007f\u0019xwO\u0005twgsNRxw\u007ffRJxMss\\Z\u0014\u000e}(H\bi\u001aem_4";
      k[88] = "i,\u0012\u001fuNit\t\u0003\u0019E~n\u0017\tuw**OP( jrK\u0015%]~j\u000e\u0002\u0019Ys.\fRdMkk\u001bn`@/iK\u0013tXj~w\u0014'Eb~\u0019\u0014\u007f^~\u0012";
      k[89] = "M)9DEZ\u0017p%\u0014xľwu%\u0005C\u0006\u0016/|\u0019\u0013";
      k[90] = "y%]+A\u0016##\u0007+<\u0006r~C}{\u0016\u001bxLqB\u0014!tY\u007fRxy%]+A\u0016##\u0007+<";
      k[91] = "]E(_<]\u0005\u001a?_Qʓa\u001f(\u000e P^B+\u0005-=";
      k[92] = "mX\u0001*\u001a\u0007p\u001eSs%\u0014m^D$C\u0003LE[$`\u001et@_2%\u0001h\u001bP/W\u0015n\u001fZI";
      k[93] = "-(%\u001a\u007fxzl2O\u0006ϴ\u0016)3\u001awk)t0\u0011z\u0006";
      k[94] = "\u0001,J9\u0018\f\b-MTF\u000bD}\u00148t]\u0006!Nh#\u0004J|\r8\u0019\b_r\u001dT";
      k[95] = "`+\u0004@{%ghHP\u001fǠ\u0005e\tSn6:8\nXc";
      k[96] = "\u0002X]y\\\u0018\rX_\"mªk\u0002R!U\u000fS\u0006Pq\u0000a";
      k[97] = "n\u0001\u0019EY_?T\u0002FaY\u007fb\u0001V\u000e\\iRf\u0005\u0010VuSYX\u0013]x>";
      k[98] = "{TH\u00015pf\u000f\u000b\\_qmTR\u0019_eg_UX``(HFe2y~\t\f\u0007?xj\t4";
      k[99] = "\u000e\f\u0003g\u00108\u001b\u0007[aol\u000bj_w\u00142\u001dP\u001eo\u0002q";
      k[100] = "^$,3n?A#.c\u000eӶ1r'cok\u000ewht|V";
      k[101] = "i{qv`\u0007#n,q\u0000)\u0010_\u0000\u0012G%\u0014\u0005q00[9a;%m\\";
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
               var12 = D(735444511089999L, 0L);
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
               var23 = D(735444511089999L, 0L);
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
               var23 = D(735444511089999L, 0L);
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
         if (var8 != 243 && var8 != 's' && var8 != 'I' && var8 != 'a') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_940F2C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
