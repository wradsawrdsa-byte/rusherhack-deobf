package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_2A3B58 extends ToggleableModule {
   private final NumberSetting<Float> ArgImpl11;
   private final EnumSetting<C_0199> ũ;
   private final BooleanSetting ItemListSetting$4;
   private final ListSetting<class_1299<?>> È;
   private final BooleanSetting С;
   private final NumberSetting<Float> EventCancellableImpl;
   private final NumberSetting<Integer> ƕ;
   private final Timer Ҏ;
   private int ծ;
   private final BooleanSetting Module_8C7096;
   private final BooleanSetting Ư;
   private final ListSetting<class_1299<?>> Α;
   private final BooleanSetting Ó;
   private static final Map e = new HashMap(13);

   @Subscribe
   public void Render$8(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.Ӆ ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: dup
      // 00b: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 00e: getfield org/rusherhack/client/impl/Module_2A3B58.Ҏ Lorg/rusherhack/core/utils/Timer;
      // 011: swap
      // 012: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 015: getfield org/rusherhack/client/impl/Module_2A3B58.ƕ Lorg/rusherhack/core/setting/NumberSetting;
      // 018: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 01b: checkcast java/lang/Integer
      // 01e: invokestatic java/lang/Integer.intValue ()I
      // 021: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 024: iload 4
      // 026: ifeq 054
      // 029: ifne 037
      // 02c: goto 036
      // 02f: checkcast net/minecraft/class_151
      // 032: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 035: athrow
      // 036: return
      // 037: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_2A3B58.lambda$onUpdate$3 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: bipush 3
      // 040: bipush 5
      // 041: iand
      // 042: dup
      // 043: dup_x1
      // 044: dup
      // 045: pop2
      // 046: istore 13
      // 048: istore 14
      // 04a: checkcast java/util/function/Predicate
      // 04d: iload 14
      // 04f: iload 13
      // 051: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 054: dup
      // 055: istore 1
      // 056: iload 4
      // 058: ifeq 088
      // 05b: bipush 36
      // 05d: bipush 1
      // 05e: dup
      // 05f: pop2
      // 060: if_icmplt 0c9
      // 063: goto 06d
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 072: getfield org/rusherhack/client/impl/Module_2A3B58.Ư Lorg/rusherhack/core/setting/BooleanSetting;
      // 075: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 078: checkcast java/lang/Boolean
      // 07b: invokestatic java/lang/Boolean.booleanValue ()Z
      // 07e: goto 088
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: iload 4
      // 08a: ifeq 09b
      // 08d: ifne 0ca
      // 090: goto 09a
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: iload 1
      // 09b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 09e: bipush 36
      // 0a0: bipush 1
      // 0a1: dup
      // 0a2: pop2
      // 0a3: iadd
      // 0a4: iload 4
      // 0a6: ifeq 0c6
      // 0a9: if_icmpeq 0ca
      // 0ac: goto 0b6
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: iload 1
      // 0b7: bipush 45
      // 0b9: bipush 1
      // 0ba: dup
      // 0bb: pop2
      // 0bc: goto 0c6
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: if_icmpeq 0ca
      // 0c9: return
      // 0ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cd: checkcast net/minecraft/class_310
      // 0d0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d3: checkcast net/minecraft/class_746
      // 0d6: getfield net/minecraft/class_746.field_7498 Lnet/minecraft/class_1723;
      // 0d9: iload 1
      // 0da: invokestatic net/minecraft/class_1723.method_7611 (I)Lnet/minecraft/class_1735;
      // 0dd: invokestatic net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 0e0: invokestatic net/minecraft/class_1799.method_7964 ()Lnet/minecraft/class_2561;
      // 0e3: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 0e6: astore 7
      // 0e8: aconst_null
      // 0e9: astore 8
      // 0eb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ee: checkcast net/minecraft/class_310
      // 0f1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f4: checkcast net/minecraft/class_1297
      // 0f7: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntitiesSorted (Lnet/minecraft/class_1297;)Ljava/util/List;
      // 0fa: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 0fd: astore 0
      // 0fe: aload 0
      // 0ff: invokestatic java/util/Iterator.hasNext ()Z
      // 102: ifeq 255
      // 105: aload 0
      // 106: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 109: checkcast net/minecraft/class_1297
      // 10c: astore 6
      // 10e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 111: checkcast net/minecraft/class_310
      // 114: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 117: aload 6
      // 119: checkcast net/minecraft/class_1297
      // 11c: invokestatic net/minecraft/class_746.method_5739 (Lnet/minecraft/class_1297;)F
      // 11f: aload 5
      // 121: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 124: getfield org/rusherhack/client/impl/Module_2A3B58.EventCancellableImpl Lorg/rusherhack/core/setting/NumberSetting;
      // 127: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12a: checkcast java/lang/Float
      // 12d: invokestatic java/lang/Float.floatValue ()F
      // 130: fcmpl
      // 131: iload 4
      // 133: ifeq 154
      // 136: ifle 14f
      // 139: goto 143
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: aload 8
      // 145: goto 257
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: aload 6
      // 151: instanceof net/minecraft/class_1657
      // 154: iload 4
      // 156: ifeq 176
      // 159: ifeq 171
      // 15c: goto 166
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: aload 0
      // 167: goto 0ff
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: aload 6
      // 173: invokestatic net/minecraft/class_1297.method_16914 ()Z
      // 176: iload 4
      // 178: ifeq 1e6
      // 17b: ifeq 1d5
      // 17e: goto 188
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: aload 5
      // 18a: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 18d: getfield org/rusherhack/client/impl/Module_2A3B58.Module_8C7096 Lorg/rusherhack/core/setting/BooleanSetting;
      // 190: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 193: checkcast java/lang/Boolean
      // 196: invokestatic java/lang/Boolean.booleanValue ()Z
      // 199: ifne 0fe
      // 19c: goto 1a6
      // 19f: checkcast net/minecraft/class_151
      // 1a2: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a5: athrow
      // 1a6: aload 6
      // 1a8: invokestatic net/minecraft/class_1297.method_5797 ()Lnet/minecraft/class_2561;
      // 1ab: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 1ae: aload 7
      // 1b0: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 1b3: iload 4
      // 1b5: ifeq 102
      // 1b8: iload 4
      // 1ba: ifeq 1e6
      // 1bd: ifeq 1d5
      // 1c0: goto 1ca
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: aload 0
      // 1cb: goto 0ff
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: aload 5
      // 1d7: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 1da: getfield org/rusherhack/client/impl/Module_2A3B58.ũ Lorg/rusherhack/core/setting/EnumSetting;
      // 1dd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e0: checkcast org/rusherhack/client/impl/C_0199
      // 1e3: invokestatic org/rusherhack/client/impl/C_0199.ordinal ()I
      // 1e6: lookupswitch 103 2 0 26 1 73
      // 200: aload 5
      // 202: bipush 0
      // 203: ifne 22c
      // 206: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 209: getfield org/rusherhack/client/impl/Module_2A3B58.Α Lorg/rusherhack/core/setting/ListSetting;
      // 20c: aload 6
      // 20e: invokestatic net/minecraft/class_1297.method_5864 ()Lnet/minecraft/class_1299;
      // 211: invokestatic org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 214: ifeq 24d
      // 217: goto 221
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: aload 0
      // 222: goto 0ff
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: goto 202
      // 22f: aload 5
      // 231: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 234: getfield org/rusherhack/client/impl/Module_2A3B58.È Lorg/rusherhack/core/setting/ListSetting;
      // 237: aload 6
      // 239: invokestatic net/minecraft/class_1297.method_5864 ()Lnet/minecraft/class_1299;
      // 23c: invokestatic org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 23f: ifne 24d
      // 242: aload 0
      // 243: goto 0ff
      // 246: checkcast net/minecraft/class_151
      // 249: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24c: athrow
      // 24d: aload 6
      // 24f: dup
      // 250: astore 8
      // 252: goto 257
      // 255: aload 8
      // 257: ifnonnull 2d4
      // 25a: aload 5
      // 25c: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 25f: getfield org/rusherhack/client/impl/Module_2A3B58.Ó Lorg/rusherhack/core/setting/BooleanSetting;
      // 262: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 265: checkcast java/lang/Boolean
      // 268: invokestatic java/lang/Boolean.booleanValue ()Z
      // 26b: iload 4
      // 26d: ifeq 299
      // 270: goto 27a
      // 273: checkcast net/minecraft/class_151
      // 276: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 279: athrow
      // 27a: ifeq 2d3
      // 27d: goto 287
      // 280: checkcast net/minecraft/class_151
      // 283: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 286: athrow
      // 287: aload 5
      // 289: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 28c: getfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 28f: goto 299
      // 292: checkcast net/minecraft/class_151
      // 295: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 298: athrow
      // 299: iload 4
      // 29b: ifeq 2ba
      // 29e: bipush -1
      // 29f: bipush 1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: if_icmpeq 2d3
      // 2a5: goto 2af
      // 2a8: checkcast net/minecraft/class_151
      // 2ab: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ae: athrow
      // 2af: bipush -1
      // 2b0: goto 2ba
      // 2b3: checkcast net/minecraft/class_151
      // 2b6: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b9: athrow
      // 2ba: aload 5
      // 2bc: dup_x1
      // 2bd: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 2c0: getfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 2c3: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 2c6: bipush 1
      // 2c7: dup
      // 2c8: pop2
      // 2c9: istore 15
      // 2cb: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 2ce: iload 15
      // 2d0: putfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 2d3: return
      // 2d4: aload 5
      // 2d6: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 2d9: getfield org/rusherhack/client/impl/Module_2A3B58.ItemListSetting$4 Lorg/rusherhack/core/setting/BooleanSetting;
      // 2dc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2df: checkcast java/lang/Boolean
      // 2e2: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2e5: iload 4
      // 2e7: ifeq 340
      // 2ea: ifeq 33f
      // 2ed: goto 2f7
      // 2f0: checkcast net/minecraft/class_151
      // 2f3: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f6: athrow
      // 2f7: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 2fa: aload 8
      // 2fc: aload 5
      // 2fe: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 301: getfield org/rusherhack/client/impl/Module_2A3B58.ArgImpl11 Lorg/rusherhack/core/setting/NumberSetting;
      // 304: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 307: checkcast java/lang/Float
      // 30a: invokestatic java/lang/Float.floatValue ()F
      // 30d: astore 16
      // 30f: checkcast net/minecraft/class_1297
      // 312: aload 16
      // 314: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_1297;F)V
      // 317: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 31a: aload 8
      // 31c: checkcast net/minecraft/class_1297
      // 31f: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_1297;)Z
      // 322: iload 4
      // 324: ifeq 340
      // 327: goto 331
      // 32a: checkcast net/minecraft/class_151
      // 32d: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 330: athrow
      // 331: ifne 33f
      // 334: goto 33e
      // 337: checkcast net/minecraft/class_151
      // 33a: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33d: athrow
      // 33e: return
      // 33f: iload 1
      // 340: bipush 45
      // 342: bipush 1
      // 343: dup
      // 344: pop2
      // 345: if_icmpge 355
      // 348: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 34b: goto 358
      // 34e: checkcast net/minecraft/class_151
      // 351: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 354: athrow
      // 355: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 358: astore 0
      // 359: aload 5
      // 35b: iload 4
      // 35d: ifeq 3b0
      // 360: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 363: getfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 366: bipush -1
      // 367: bipush 1
      // 368: dup
      // 369: pop2
      // 36a: if_icmpeq 3a4
      // 36d: goto 377
      // 370: checkcast net/minecraft/class_151
      // 373: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 376: athrow
      // 377: aload 5
      // 379: iload 4
      // 37b: ifeq 3b0
      // 37e: goto 388
      // 381: checkcast net/minecraft/class_151
      // 384: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 387: athrow
      // 388: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 38b: getfield org/rusherhack/client/impl/Module_2A3B58.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 38e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 391: checkcast java/lang/Boolean
      // 394: invokestatic java/lang/Boolean.booleanValue ()Z
      // 397: ifeq 3bd
      // 39a: goto 3a4
      // 39d: checkcast net/minecraft/class_151
      // 3a0: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a3: athrow
      // 3a4: aload 5
      // 3a6: goto 3b0
      // 3a9: checkcast net/minecraft/class_151
      // 3ac: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3af: athrow
      // 3b0: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 3b3: istore 17
      // 3b5: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 3b8: iload 17
      // 3ba: putfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 3bd: aload 0
      // 3be: iload 4
      // 3c0: ifeq 40e
      // 3c3: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 3c6: if_acmpne 3e7
      // 3c9: goto 3d3
      // 3cc: checkcast net/minecraft/class_151
      // 3cf: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d2: athrow
      // 3d3: iload 1
      // 3d4: bipush 36
      // 3d6: bipush 1
      // 3d7: dup
      // 3d8: pop2
      // 3d9: isub
      // 3da: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 3dd: goto 3e7
      // 3e0: checkcast net/minecraft/class_151
      // 3e3: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e6: athrow
      // 3e7: aload 8
      // 3e9: aload 0
      // 3ea: astore 18
      // 3ec: checkcast net/minecraft/class_1297
      // 3ef: aload 18
      // 3f1: checkcast net/minecraft/class_1268
      // 3f4: invokestatic org/rusherhack/client/GlobalsImpl7.Rusherhack$12 (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Z
      // 3f7: aload 5
      // 3f9: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 3fc: getfield org/rusherhack/client/impl/Module_2A3B58.Ҏ Lorg/rusherhack/core/utils/Timer;
      // 3ff: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 402: pop
      // 403: aload 5
      // 405: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 408: getfield org/rusherhack/client/impl/Module_2A3B58.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 40b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 40e: checkcast java/lang/Boolean
      // 411: invokestatic java/lang/Boolean.booleanValue ()Z
      // 414: iload 4
      // 416: ifeq 427
      // 419: ifeq 440
      // 41c: goto 426
      // 41f: checkcast net/minecraft/class_151
      // 422: invokestatic org/rusherhack/client/impl/Module_2A3B58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 425: athrow
      // 426: bipush -1
      // 427: aload 5
      // 429: dup_x1
      // 42a: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 42d: getfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 430: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 433: bipush 1
      // 434: dup
      // 435: pop2
      // 436: istore 19
      // 438: checkcast org/rusherhack/client/impl/Module_2A3B58
      // 43b: iload 19
      // 43d: putfield org/rusherhack/client/impl/Module_2A3B58.ծ I
      // 440: return
   }

   @Override
   public void onEnable() {
      boolean var10003 = true;
      int var7 = -1;
      this.ծ = var7;
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   public Module_2A3B58() {
      label47: {
         label51: {
            Module_2A3B58 var6 = this;
            this(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("t-A7{9X=A9R"), WindowViewHandlerBase.$("X\u001cm\u0006t\bm\u0000z\bu\u0005`Ik\fw\bt\f9\fw\u001dp\u001dp\fjIw\fx\u001b{\u0010"), ModuleCategory.MISC);
            var6.ũ = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0015Z<P"), C_0199.WHITELIST);
            String var10003 = WindowViewHandlerBase.$(">q\u0000m\fu\u0000j\u001d");
            int var10006 = 3 >> 1;
            class_1299[] var10004 = new class_1299[3 >> 1];
            int var17 = 1;
            var17 = 3 >> 2;
            int var10008 = 1;
            var10004[var17] = class_1299.field_6119;
            (new EntityTypeListSetting(var10003, var10004)).È = ListSetting.setVisibility(() -> {
               C_0199 var10001 = (C_0199)Setting.getValue();
               return C_0199.equals(C_0199.WHITELIST);
            });
            String var15 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("w4T;^4\\+A");
            int var10007 = 1;
            class_1299[] var10005 = new class_1299[3];
            var10007 = true;
            var10007 = 3 >> 2;
            int var10009 = 1;
            var10005[var10007] = class_1299.field_42460;
            var10009 = 2 ^ 3;
            var10005[2 ^ 3] = class_1299.field_42456;
            int var33 = 1;
            var10005[2] = class_1299.field_42457;
            (new EntityTypeListSetting(var15, var10005)).Α = ListSetting.setVisibility(() -> {
               C_0199 var10001 = (C_0199)Setting.getValue();
               return C_0199.equals(C_0199.BLACKLIST);
            });
            String var34 = WindowViewHandlerBase.$(" ~\u0007v\u001b|'x\u0004|\r");
            String var10010 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("|?[7G=\u00159Y4\u00156T5P<\u0015=[,\\,\\=F");
            int var10013 = 4 ^ 5;
            var6.Module_8C7096 = new BooleanSetting(var34, var10010, true ^ true);
            String var35 = WindowViewHandlerBase.$("-|\u0005x\u0010");
            int var42 = 3 >> 2;
            int var10012 = 1;
            Integer var43 = var42;
            int var10011 = 3 >> 2;
            boolean var62 = true;
            Integer var50 = var10011;
            boolean var10014 = true;
            var6.ƕ = new NumberSetting<>(var35, var43, var50, 20);
            var6.EventCancellableImpl = new NumberSetting<>(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("g9[?P"), 3.0F, 0.1F, 6.0F);
            String var24 = WindowViewHandlerBase.$("J\u001ex\u0019");
            String var27 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("t-A7X9A1V9Y4LxF/T(FxA7\u00156T5P,T?F");
            int var51 = 3 >> 1;
            var6.Ư = new BooleanSetting(var24, var27, Boolean.valueOf((3 >> 1 != 0)));
            String var19 = WindowViewHandlerBase.$("J\u0000u\fw\u001d");
            String var25 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("f/T(\u0015+P*C=GxF1Q=\u00157[4L");
            int var44 = 2 ^ 3;
            var6.С = new BooleanSetting(var19, var25, true ^ true);
            String var16 = WindowViewHandlerBase.$("K\fm\u001ck\u0007");
            String var20 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("g=A-G6FxA7\u0015,]=\u0015(G=C1Z-Fx\\,P5\u0015!Z-\u0015/P*Px]7Y<\\6R");
            var33 = 3 >> 1;
            (new BooleanSetting(var16, var20, Boolean.valueOf((3 >> 1 != 0)))).Ó = BooleanSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.RusherhackImpl10();
               Boolean var10001 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  int var4x = 2 ^ 3;
                  return true ^ true;
               } else {
                  boolean var10004x = true;
                  return false;
               }
            });
            RusherhackImpl33.RusherhackImpl10();
            String var53 = WindowViewHandlerBase.$("K\u0006m\bm\f");
            int var10015 = 2 ^ 3;
            var6.ItemListSetting$4 = new BooleanSetting(var53, true ^ true);
            (new NumberSetting<Float>(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("f(P=Q"), 180.0F, 20.0F, 180.0F)).ArgImpl11 = NumberSetting.incremental(1.0);
            var6.Ҏ = new Timer();
            int var37 = 1;
            Module_2A3B58 var12 = var6;
            ((Module_2A3B58)-1).ծ = (int)var12;
            var10008 = true;
            Setting[] var21 = new Setting[2];
            var10008 = true;
            var10008 = 5 >> 3;
            boolean var45 = true;
            var21[var10008] = var6.С;
            int var46 = 4 ^ 5;
            var21[4 ^ 5] = var6.Ó;
            Setting.addSubSettings(var21);
            var37 = 4 ^ 5;
            Setting[] var26 = new Setting[4 ^ 5];
            int var39 = 1;
            var39 = 5 >> 3;
            boolean var52 = true;
            var26[var39] = var6.ArgImpl11;
            Setting.addSubSettings(var26);
            boolean var47 = true;
            Setting[] var31 = new Setting[8];
            boolean var48 = true;
            int var49 = 3 & 4;
            var10012 = true;
            var31[var49] = var6.ũ;
            var10012 = 5 >> 2;
            var31[5 >> 2] = var6.È;
            boolean var56 = true;
            var31[2] = var6.Α;
            var56 = true;
            var31[3] = var6.Module_8C7096;
            var56 = true;
            var31[4] = var6.Ư;
            var56 = true;
            var31[5] = var6.ItemListSetting$4;
            var56 = true;
            var31[6] = var6.EventCancellableImpl;
            var56 = true;
            var31[7] = var6.ƕ;
            Module.registerSettings(var31);
            RusherhackImpl42 var7 = new RusherhackImpl42(WindowViewHandlerBase.$("\bl\u001dv\u0007x\u0004|\u001dx\u000e"), org.rusherhack.client.impl.render.RenderImpl3.Ǥ("B0\\,P4\\+A"));
            Module_2A3B58 var3 = var6;
            RusherhackImpl42 var5 = new RusherhackImpl42(WindowViewHandlerBase.$("\bl\u001dv\u0007x\u0004|\u001dx\u000e"), org.rusherhack.client.impl.render.RenderImpl3.Ǥ("W4T;^4\\+A"));
            Configuration.getFile();
            RusherhackImpl42 var41 = File.exists();
            if (var3 == false) {
               if (var41 != false) {
                  JsonConfiguration.read(var7);
                  JsonConfigurationImpl.ɖ();
                  Iterator var13 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$115 var4 = (Rusherhack$115)Iterator.next();
                     ListSetting.add(Rusherhack$115.Ҧ());
                     if (var3 != false) {
                        break label47;
                     }
                  }
               }

               var41 = var5;
               if (var3 != false) {
                  break label51;
               }

               Configuration.getFile();
               File.exists();
            }

            if (var41 == false) {
               return;
            }

            JsonConfiguration.read(var5);
         }

         JsonConfigurationImpl.ɖ();
         List.iterator();
      }

      while (Iterator.hasNext()) {
         Rusherhack$115 var14 = (Rusherhack$115)Iterator.next();
         ListSetting.add(Rusherhack$115.Ҧ());
      }
   }

   @Override
   public void onDisable() {
      int var3 = RusherhackImpl33.RusherhackImpl10();
      if (var3 == 0) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         Setting.getValue();
      }

      int var10001 = Boolean.booleanValue();
      if (var3 == 0) {
         if (var10001 == 0) {
            return;
         }

         var10001 = this.ծ;
      }

      if (var3 == 0) {
         boolean var10004 = true;
         if (var10001 == -1) {
            return;
         }

         var10001 = this.ծ;
      }

      InventoryUtils.setHotbarSlot(var10001);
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
