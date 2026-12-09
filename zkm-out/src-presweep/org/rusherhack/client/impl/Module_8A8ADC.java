package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_304;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_8A8ADC extends ToggleableModule {
   private class_1297 C_02B3;
   private final BooleanSetting Ϫ;
   private final EnumSetting<C_03DF> Ʌ = new EnumSetting<>(DrawMode.$("Ih`b"), C_03DF.CONTINUOUS);
   private final BooleanSetting Module_AB1B82;
   private final BooleanSetting C_0449;
   private final BooleanSetting ң;
   private class_2338 Ł;
   private final BooleanSetting C_0221;
   private final BooleanSetting BooleanSetting$2;
   private final C_0207 oeaCommand;
   private final BooleanSetting Module_BC2B4C;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ArgImpl7(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Lorg/rusherhack/core/setting/EnumSetting;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/AutoEat.Rusherhack$107 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: getstatic org/rusherhack/client/impl/AutoEat.č Lorg/rusherhack/client/impl/AutoEat;
      // 00b: invokestatic org/rusherhack/client/impl/AutoEat.Փ ()Z
      // 00e: iload 4
      // 010: ifeq 045
      // 013: ifeq 034
      // 016: goto 020
      // 019: checkcast net/minecraft/class_151
      // 01c: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 01f: athrow
      // 020: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 023: checkcast net/minecraft/class_310
      // 026: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 029: invokestatic net/minecraft/class_636.method_2925 ()V
      // 02c: return
      // 02d: checkcast net/minecraft/class_151
      // 030: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 033: athrow
      // 034: aload 5
      // 036: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 039: getfield org/rusherhack/client/impl/Module_8A8ADC.Ʌ Lorg/rusherhack/core/setting/EnumSetting;
      // 03c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03f: checkcast org/rusherhack/client/impl/C_03DF
      // 042: invokestatic org/rusherhack/client/impl/C_03DF.ordinal ()I
      // 045: lookupswitch 1531 2 0 27 1 369
      // 060: aload 5
      // 062: bipush 0
      // 063: ifne 1b3
      // 066: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 069: getfield org/rusherhack/client/impl/Module_8A8ADC.Ϫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06f: checkcast java/lang/Boolean
      // 072: invokestatic java/lang/Boolean.booleanValue ()Z
      // 075: ifeq 0ec
      // 078: goto 082
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 085: checkcast net/minecraft/class_310
      // 088: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 08b: invokestatic net/minecraft/class_746.method_33571 ()Lnet/minecraft/class_243;
      // 08e: dup
      // 08f: astore 0
      // 090: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 093: checkcast net/minecraft/class_310
      // 096: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 099: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 09c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09f: checkcast net/minecraft/class_310
      // 0a2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a5: invokestatic net/minecraft/class_746.method_36455 ()F
      // 0a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ab: checkcast net/minecraft/class_310
      // 0ae: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b1: invokestatic net/minecraft/class_746.method_36454 ()F
      // 0b4: invokestatic org/rusherhack/client/api/accessors/entity/IMixinEntity.invokeCalculateViewVector (FF)Lnet/minecraft/class_243;
      // 0b7: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 0ba: invokestatic net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 0bd: checkcast net/minecraft/class_243
      // 0c0: invokestatic net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 0c3: astore 9
      // 0c5: new net/minecraft/class_3959
      // 0c8: dup
      // 0c9: aload 0
      // 0ca: aload 9
      // 0cc: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 0cf: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 0d2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d5: checkcast net/minecraft/class_310
      // 0d8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0db: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 0de: dup
      // 0df: astore 7
      // 0e1: checkcast net/minecraft/class_3959
      // 0e4: invokestatic org/rusherhack/client/Module_CC334E.C_03B6 (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;
      // 0e7: dup
      // 0e8: astore 1
      // 0e9: goto 0f7
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: checkcast net/minecraft/class_310
      // 0f2: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 0f5: dup
      // 0f6: astore 1
      // 0f7: instanceof net/minecraft/class_3965
      // 0fa: ifeq 1a6
      // 0fd: aload 1
      // 0fe: checkcast net/minecraft/class_3965
      // 101: dup
      // 102: astore 0
      // 103: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 106: iload 4
      // 108: ifeq 130
      // 10b: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 10e: if_acmpne 1a6
      // 111: goto 11b
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: aload 5
      // 11d: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 120: getfield org/rusherhack/client/impl/Module_8A8ADC.C_0449 Lorg/rusherhack/core/setting/BooleanSetting;
      // 123: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 126: goto 130
      // 129: checkcast net/minecraft/class_151
      // 12c: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12f: athrow
      // 130: checkcast java/lang/Boolean
      // 133: invokestatic java/lang/Boolean.booleanValue ()Z
      // 136: iload 4
      // 138: ifeq 1a4
      // 13b: ifeq 16a
      // 13e: goto 148
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14b: iload 4
      // 14d: ifeq 1a9
      // 150: goto 15a
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: invokestatic net/minecraft/class_310.method_1569 ()Z
      // 15d: ifeq 1a6
      // 160: goto 16a
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16d: checkcast net/minecraft/class_310
      // 170: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 173: aload 0
      // 174: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 177: aload 0
      // 178: invokestatic net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 17b: astore 22
      // 17d: checkcast net/minecraft/class_2338
      // 180: aload 22
      // 182: checkcast net/minecraft/class_2350
      // 185: invokestatic net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 188: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18b: checkcast net/minecraft/class_310
      // 18e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 191: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 194: checkcast net/minecraft/class_1268
      // 197: invokestatic net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 19a: goto 1a4
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: pop
      // 1a5: return
      // 1a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a9: checkcast net/minecraft/class_310
      // 1ac: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 1af: invokestatic net/minecraft/class_636.method_2925 ()V
      // 1b2: return
      // 1b3: goto 062
      // 1b6: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/utils/ItemUtils.isPickaxe (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 1bb: checkcast java/util/function/Predicate
      // 1be: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;)I
      // 1c1: istore 1
      // 1c2: aload 5
      // 1c4: iload 4
      // 1c6: ifeq 256
      // 1c9: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 1cc: getfield org/rusherhack/client/impl/Module_8A8ADC.C_0221 Lorg/rusherhack/core/setting/BooleanSetting;
      // 1cf: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d2: checkcast java/lang/Boolean
      // 1d5: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1d8: ifeq 254
      // 1db: goto 1e5
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: iload 1
      // 1e6: bipush -1
      // 1e7: bipush 1
      // 1e8: dup
      // 1e9: pop2
      // 1ea: iload 4
      // 1ec: ifeq 223
      // 1ef: goto 1f9
      // 1f2: checkcast net/minecraft/class_151
      // 1f5: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f8: athrow
      // 1f9: if_icmpeq 253
      // 1fc: goto 206
      // 1ff: checkcast net/minecraft/class_151
      // 202: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 205: athrow
      // 206: iload 1
      // 207: iload 4
      // 209: ifeq 250
      // 20c: goto 216
      // 20f: checkcast net/minecraft/class_151
      // 212: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 215: athrow
      // 216: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 219: goto 223
      // 21c: checkcast net/minecraft/class_151
      // 21f: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 222: athrow
      // 223: if_icmpeq 254
      // 226: aload 5
      // 228: iload 4
      // 22a: ifeq 256
      // 22d: goto 237
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 23a: getfield org/rusherhack/client/impl/Module_8A8ADC.Module_BC2B4C Lorg/rusherhack/core/setting/BooleanSetting;
      // 23d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 240: checkcast java/lang/Boolean
      // 243: invokestatic java/lang/Boolean.booleanValue ()Z
      // 246: goto 250
      // 249: checkcast net/minecraft/class_151
      // 24c: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24f: athrow
      // 250: ifne 254
      // 253: return
      // 254: aload 5
      // 256: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 259: getfield org/rusherhack/client/impl/Module_8A8ADC.Ł Lnet/minecraft/class_2338;
      // 25c: ifnull 29a
      // 25f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 262: checkcast net/minecraft/class_310
      // 265: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 268: aload 5
      // 26a: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 26d: getfield org/rusherhack/client/impl/Module_8A8ADC.Ł Lnet/minecraft/class_2338;
      // 270: checkcast net/minecraft/class_2338
      // 273: invokestatic net/minecraft/class_638.method_22347 (Lnet/minecraft/class_2338;)Z
      // 276: ifeq 29a
      // 279: goto 283
      // 27c: checkcast net/minecraft/class_151
      // 27f: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 282: athrow
      // 283: aload 5
      // 285: aconst_null
      // 286: astore 23
      // 288: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 28b: aload 23
      // 28d: putfield org/rusherhack/client/impl/Module_8A8ADC.Ł Lnet/minecraft/class_2338;
      // 290: goto 29a
      // 293: checkcast net/minecraft/class_151
      // 296: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 299: athrow
      // 29a: aconst_null
      // 29b: astore 0
      // 29c: aconst_null
      // 29d: astore 9
      // 29f: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 2a2: dstore 7
      // 2a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a7: checkcast net/minecraft/class_310
      // 2aa: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ad: aload 5
      // 2af: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 2b2: getfield org/rusherhack/client/impl/Module_8A8ADC.oeaCommand Lorg/rusherhack/client/impl/C_0207;
      // 2b5: dup
      // 2b6: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2b9: pop
      // 2ba: invokedynamic test (Lorg/rusherhack/client/impl/C_0207;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_0207.f (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 2bf: astore 24
      // 2c1: checkcast net/minecraft/class_1297
      // 2c4: aload 24
      // 2c6: checkcast java/util/function/Predicate
      // 2c9: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntitiesSorted (Lnet/minecraft/class_1297;Ljava/util/function/Predicate;)Ljava/util/List;
      // 2cc: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 2cf: astore 6
      // 2d1: aload 6
      // 2d3: invokestatic java/util/Iterator.hasNext ()Z
      // 2d6: ifeq 4e8
      // 2d9: aload 6
      // 2db: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 2de: checkcast net/minecraft/class_1297
      // 2e1: astore 10
      // 2e3: iload 4
      // 2e5: ifeq 4ed
      // 2e8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2eb: checkcast net/minecraft/class_310
      // 2ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2f1: iload 4
      // 2f3: ifeq 326
      // 2f6: goto 300
      // 2f9: checkcast net/minecraft/class_151
      // 2fc: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ff: athrow
      // 300: aload 10
      // 302: checkcast net/minecraft/class_1297
      // 305: invokestatic net/minecraft/class_746.method_5739 (Lnet/minecraft/class_1297;)F
      // 308: ldc_w 7.0
      // 30b: fcmpl
      // 30c: ifle 324
      // 30f: goto 319
      // 312: checkcast net/minecraft/class_151
      // 315: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 318: athrow
      // 319: aload 0
      // 31a: goto 4e9
      // 31d: checkcast net/minecraft/class_151
      // 320: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 323: athrow
      // 324: aload 10
      // 326: invokestatic net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 329: astore 11
      // 32b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 32e: checkcast net/minecraft/class_310
      // 331: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 334: aload 11
      // 336: checkcast net/minecraft/class_2338
      // 339: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 33c: dup
      // 33d: astore 12
      // 33f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 342: checkcast net/minecraft/class_310
      // 345: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 348: aload 11
      // 34a: astore 25
      // 34c: checkcast net/minecraft/class_1922
      // 34f: aload 25
      // 351: checkcast net/minecraft/class_2338
      // 354: invokestatic net/minecraft/class_2680.method_26214 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F
      // 357: ldc_w -1.0
      // 35a: fcmpl
      // 35b: iload 4
      // 35d: ifeq 3b0
      // 360: ifne 3a6
      // 363: goto 36d
      // 366: checkcast net/minecraft/class_151
      // 369: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36c: athrow
      // 36d: aload 12
      // 36f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 372: checkcast net/minecraft/class_310
      // 375: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 378: aload 11
      // 37a: astore 26
      // 37c: checkcast net/minecraft/class_1922
      // 37f: aload 26
      // 381: checkcast net/minecraft/class_2338
      // 384: invokestatic net/minecraft/class_2680.method_26220 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 387: invokestatic net/minecraft/class_265.method_1110 ()Z
      // 38a: iload 4
      // 38c: ifeq 3b0
      // 38f: goto 399
      // 392: checkcast net/minecraft/class_151
      // 395: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 398: athrow
      // 399: ifeq 2d1
      // 39c: goto 3a6
      // 39f: checkcast net/minecraft/class_151
      // 3a2: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a5: athrow
      // 3a6: aload 5
      // 3a8: aload 11
      // 3aa: checkcast net/minecraft/class_2338
      // 3ad: invokestatic org/rusherhack/client/impl/Module_8A8ADC.C_03BB (Lnet/minecraft/class_2338;)Z
      // 3b0: ifne 3bf
      // 3b3: aload 6
      // 3b5: goto 2d3
      // 3b8: checkcast net/minecraft/class_151
      // 3bb: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3be: athrow
      // 3bf: aload 11
      // 3c1: bipush 3
      // 3c2: bipush 5
      // 3c3: iand
      // 3c4: dup
      // 3c5: dup
      // 3c6: pop2
      // 3c7: istore 27
      // 3c9: checkcast net/minecraft/class_2338
      // 3cc: iload 27
      // 3ce: invokestatic org/rusherhack/client/AbstractCommand$5.ȱ (Lnet/minecraft/class_2338;Z)[Lnet/minecraft/class_2338;
      // 3d1: dup
      // 3d2: astore 11
      // 3d4: arraylength
      // 3d5: istore 12
      // 3d7: bipush 3
      // 3d8: bipush 2
      // 3d9: ishr
      // 3da: bipush 1
      // 3db: dup
      // 3dc: pop2
      // 3dd: dup
      // 3de: istore 13
      // 3e0: iload 12
      // 3e2: if_icmpge 2d1
      // 3e5: aload 11
      // 3e7: iload 13
      // 3e9: aaload
      // 3ea: astore 14
      // 3ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ef: checkcast net/minecraft/class_310
      // 3f2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 3f5: aload 14
      // 3f7: checkcast net/minecraft/class_2338
      // 3fa: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 3fd: dup
      // 3fe: astore 15
      // 400: invokestatic net/minecraft/class_2680.method_26215 ()Z
      // 403: iload 4
      // 405: ifeq 2d6
      // 408: iload 4
      // 40a: ifeq 2d6
      // 40d: iload 4
      // 40f: ifeq 4e5
      // 412: ifne 4e0
      // 415: goto 41f
      // 418: checkcast net/minecraft/class_151
      // 41b: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41e: athrow
      // 41f: aload 15
      // 421: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 424: checkcast net/minecraft/class_310
      // 427: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 42a: aload 14
      // 42c: astore 28
      // 42e: checkcast net/minecraft/class_1922
      // 431: aload 28
      // 433: checkcast net/minecraft/class_2338
      // 436: invokestatic net/minecraft/class_2680.method_26214 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F
      // 439: ldc_w -1.0
      // 43c: fcmpl
      // 43d: ifne 459
      // 440: goto 44a
      // 443: checkcast net/minecraft/class_151
      // 446: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 449: athrow
      // 44a: iload 4
      // 44c: ifne 4e0
      // 44f: goto 459
      // 452: checkcast net/minecraft/class_151
      // 455: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 458: athrow
      // 459: aload 14
      // 45b: aload 5
      // 45d: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 460: getfield org/rusherhack/client/impl/Module_8A8ADC.Module_AB1B82 Lorg/rusherhack/core/setting/BooleanSetting;
      // 463: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 466: checkcast java/lang/Boolean
      // 469: invokestatic java/lang/Boolean.booleanValue ()Z
      // 46c: aload 5
      // 46e: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 471: getfield org/rusherhack/client/impl/Module_8A8ADC.BooleanSetting$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 474: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 477: checkcast java/lang/Boolean
      // 47a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 47d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 480: dstore 29
      // 482: istore 31
      // 484: istore 32
      // 486: checkcast net/minecraft/class_2338
      // 489: iload 32
      // 48b: iload 31
      // 48d: dload 29
      // 48f: invokestatic org/rusherhack/client/GlobalsImpl7.ArgImpl11 (Lnet/minecraft/class_2338;ZZD)Lnet/minecraft/class_3965;
      // 492: dup
      // 493: astore 15
      // 495: ifnonnull 4a7
      // 498: iload 4
      // 49a: ifne 4e0
      // 49d: goto 4a7
      // 4a0: checkcast net/minecraft/class_151
      // 4a3: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a6: athrow
      // 4a7: aload 14
      // 4a9: checkcast net/minecraft/class_2382
      // 4ac: invokestatic org/rusherhack/client/B.T (Lnet/minecraft/class_2382;)F
      // 4af: f2d
      // 4b0: dup2
      // 4b1: dstore 16
      // 4b3: dload 7
      // 4b5: dcmpg
      // 4b6: iload 4
      // 4b8: ifeq 4e5
      // 4bb: ifgt 4e0
      // 4be: goto 4c8
      // 4c1: checkcast net/minecraft/class_151
      // 4c4: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c7: athrow
      // 4c8: dload 16
      // 4ca: dstore 7
      // 4cc: aload 0
      // 4cd: astore 9
      // 4cf: aload 15
      // 4d1: astore 0
      // 4d2: aload 5
      // 4d4: aload 10
      // 4d6: astore 33
      // 4d8: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 4db: aload 33
      // 4dd: putfield org/rusherhack/client/impl/Module_8A8ADC.C_02B3 Lnet/minecraft/class_1297;
      // 4e0: iinc 13 1
      // 4e3: iload 13
      // 4e5: goto 3e0
      // 4e8: aload 0
      // 4e9: ifnonnull 4ed
      // 4ec: return
      // 4ed: aload 0
      // 4ee: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 4f1: astore 6
      // 4f3: getstatic org/rusherhack/client/impl/Ɛ.ResizeableHudElementImpl4 Lorg/rusherhack/client/impl/Ɛ;
      // 4f6: aload 6
      // 4f8: checkcast net/minecraft/class_2338
      // 4fb: invokestatic org/rusherhack/client/impl/Ɛ.RichTextView$2 (Lnet/minecraft/class_2338;)Z
      // 4fe: iload 4
      // 500: ifeq 546
      // 503: ifeq 511
      // 506: goto 510
      // 509: checkcast net/minecraft/class_151
      // 50c: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50f: athrow
      // 510: return
      // 511: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/utils/ItemUtils.isPickaxe (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 516: aload 6
      // 518: astore 39
      // 51a: aload 39
      // 51c: invokedynamic applyAsDouble (Lnet/minecraft/class_2338;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, org/rusherhack/client/impl/Module_8A8ADC.lambda$wrap$0 (Lnet/minecraft/class_2338;Ljava/lang/Object;)D, (Ljava/lang/Object;)D ]
      // 521: checkcast java/util/function/ToDoubleFunction
      // 524: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 527: astore 34
      // 529: checkcast java/util/function/Predicate
      // 52c: aload 34
      // 52e: checkcast java/util/Comparator
      // 531: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;Ljava/util/Comparator;)I
      // 534: istore 1
      // 535: aload 5
      // 537: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 53a: getfield org/rusherhack/client/impl/Module_8A8ADC.C_0221 Lorg/rusherhack/core/setting/BooleanSetting;
      // 53d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 540: checkcast java/lang/Boolean
      // 543: invokestatic java/lang/Boolean.booleanValue ()Z
      // 546: iload 4
      // 548: ifeq 5a4
      // 54b: ifeq 593
      // 54e: goto 558
      // 551: checkcast net/minecraft/class_151
      // 554: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 557: athrow
      // 558: aload 5
      // 55a: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 55d: getfield org/rusherhack/client/impl/Module_8A8ADC.Module_BC2B4C Lorg/rusherhack/core/setting/BooleanSetting;
      // 560: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 563: checkcast java/lang/Boolean
      // 566: invokestatic java/lang/Boolean.booleanValue ()Z
      // 569: iload 4
      // 56b: ifeq 5a4
      // 56e: goto 578
      // 571: checkcast net/minecraft/class_151
      // 574: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 577: athrow
      // 578: ifeq 593
      // 57b: goto 585
      // 57e: checkcast net/minecraft/class_151
      // 581: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 584: athrow
      // 585: iload 1
      // 586: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 589: goto 593
      // 58c: checkcast net/minecraft/class_151
      // 58f: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 592: athrow
      // 593: aload 5
      // 595: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 598: getfield org/rusherhack/client/impl/Module_8A8ADC.ң Lorg/rusherhack/core/setting/BooleanSetting;
      // 59b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 59e: checkcast java/lang/Boolean
      // 5a1: invokestatic java/lang/Boolean.booleanValue ()Z
      // 5a4: iload 4
      // 5a6: ifeq 63f
      // 5a9: ifeq 603
      // 5ac: goto 5b6
      // 5af: checkcast net/minecraft/class_151
      // 5b2: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b5: athrow
      // 5b6: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 5b9: aload 0
      // 5ba: ldc_w 180.0
      // 5bd: astore 35
      // 5bf: checkcast net/minecraft/class_3965
      // 5c2: aload 35
      // 5c4: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_3965;F)V
      // 5c7: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 5ca: aload 0
      // 5cb: aload 5
      // 5cd: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 5d0: getfield org/rusherhack/client/impl/Module_8A8ADC.Module_AB1B82 Lorg/rusherhack/core/setting/BooleanSetting;
      // 5d3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5d6: checkcast java/lang/Boolean
      // 5d9: invokestatic java/lang/Boolean.booleanValue ()Z
      // 5dc: astore 36
      // 5de: checkcast net/minecraft/class_3965
      // 5e1: aload 36
      // 5e3: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_3965;Z)Z
      // 5e6: iload 4
      // 5e8: ifeq 63f
      // 5eb: goto 5f5
      // 5ee: checkcast net/minecraft/class_151
      // 5f1: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f4: athrow
      // 5f5: ifne 603
      // 5f8: goto 602
      // 5fb: checkcast net/minecraft/class_151
      // 5fe: invokestatic org/rusherhack/client/impl/Module_8A8ADC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 601: athrow
      // 602: return
      // 603: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 606: checkcast net/minecraft/class_310
      // 609: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 60c: aload 6
      // 60e: aload 0
      // 60f: invokestatic net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 612: astore 37
      // 614: checkcast net/minecraft/class_2338
      // 617: aload 37
      // 619: checkcast net/minecraft/class_2350
      // 61c: invokestatic net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 61f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 622: checkcast net/minecraft/class_310
      // 625: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 628: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 62b: checkcast net/minecraft/class_1268
      // 62e: invokestatic net/minecraft/class_746.method_6104 (Lnet/minecraft/class_1268;)V
      // 631: aload 5
      // 633: aload 6
      // 635: astore 38
      // 637: checkcast org/rusherhack/client/impl/Module_8A8ADC
      // 63a: aload 38
      // 63c: putfield org/rusherhack/client/impl/Module_8A8ADC.Ł Lnet/minecraft/class_2338;
      // 63f: pop
      // 640: return
   }

   @Override
   public void onDisable() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      class_304.method_23481((var10001 != 0));
      Object var7 = null;
      this.Ł = (class_2338)var7;
   }

   private boolean C_03BB(class_2338 var1) {
      int var4 = AutoEat.Ō();
      class_2338 var13 = var1;
      class_2680 var10002 = class_638.method_8320(class_2338.method_10074());
      if (var4 == 0) {
         if (class_2680.method_26215()) {
            int var18 = 3 & 4;
            boolean var22 = true;
            return (var18 != 0);
         }

         class_638.method_8320(var13);
      }

      label77: {
         class_2680 var5 = var10002;
         class_2680 var10003 = class_2680.method_26215();
         if (var4 == 0) {
            if (var10003 != false) {
               break label77;
            }

            var10003 = var5;
            class_2680.method_26204();
            float var24;
            int var10005 = (var24 = class_2248.method_9520() - 1200.0F) == 0.0F ? 0 : (var24 < 0.0F ? -1 : 1);
         }

         if (var4 != 0) {
            return (boolean)var10003;
         }

         if (var10003 >= 0) {
            int var19 = 3 & 5;
            return true & true;
         }
      }

      int var10004 = 2 & 5;
      boolean var10006 = true;
      int var12 = var10004;
      class_2338[] var14;
      int var15 = (var14 = org.rusherhack.client.GlobalsImpl3.ȱ(var13, (var12 != 0))).length;
      class_638 var17 = 3 & 4;
      boolean var20 = true;
      class_638 var7 = var17;

      while (true) {
         if (var17 < var15) {
            class_2338 var6 = var14[var7];
            var17 = Globals.mc.field_1687;
            class_2680 var16 = class_638.method_8320(var6);
            var20 = class_2680.method_26215();
            if (var4 == 0) {
               if (var4 == 0) {
                  if (!var20) {
                     class_2680.method_26204();
                     float var25;
                     int var10007 = (var25 = class_2248.method_9520() - 1200.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
                     if (var4 != 0) {
                        continue;
                     }

                     if (var10007 >= 0) {
                        var7++;
                        continue;
                     }
                  }

                  var20 = false;
                  boolean var23 = true;
               }

               return var20;
            }
         } else {
            var20 = true;
         }

         return var20;
      }
   }

   @Override
   public void onEnable() {
      Object var7 = null;
      this.Ł = (class_2338)var7;
   }

   public Module_8A8ADC() {
      super(DrawMode.$("ErphInjb"), Á.Ӿ("\u00162#(:&#.4&;+.g:.9\"$"), ModuleCategory.PLAYER);
      String var10003 = Á.Ӿ("\u0011(42$\"3");
      int var10004 = 3 >> 2;
      int var10006 = 1;
      (new BooleanSetting(var10003, Boolean.valueOf((var10004 != 0)))).C_0449 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.CONTINUOUS) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10003 = DrawMode.$("SlukrcoAipnpnat");
      var10006 = 3 >> 1;
      (new BooleanSetting(var10003, Boolean.valueOf((3 >> 1 != 0)))).Ϫ = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.CONTINUOUS) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      new C_0207();
      int var3 = 1;
      int var2 = 3 ^ 3;
      boolean var10005 = true;
      var3 = 3 >> 1;
      var10006 = 3 >> 1;
      boolean var10007 = true;
      C_0207.ό((var10006 != 0), (var2 != 0), (var3 != 0), true ^ true, true ^ true).oeaCommand = C_0207.ǧ(() -> {
         if (Setting.getValue() == C_03DF.FEET) {
            int var1x = 3 & 5;
            return true & true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      String var7 = Á.Ӿ("\u001526\".%\"\u0007.4,6?2");
      int var10009 = 2 ^ 3;
      (new BooleanSetting(var7, true ^ true)).C_0221 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.FEET) {
            int var1x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      String var9 = DrawMode.$("Wpmsgo");
      int var10012 = 3 >> 1;
      this.Module_BC2B4C = new BooleanSetting(var9, Boolean.valueOf((3 >> 1 != 0)));
      String var10008 = Á.Ӿ("\u00043%.43\u0013.%");
      var10009 = 3 >> 2;
      int var10011 = 1;
      (new BooleanSetting(var10008, Boolean.valueOf((var10009 != 0)))).Module_AB1B82 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.FEET) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10008 = DrawMode.$("Vf}svfgb");
      var10009 = 3 & 4;
      var10011 = true;
      (new BooleanSetting(var10008, Boolean.valueOf((var10009 != 0)))).BooleanSetting$2 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.FEET) {
            int var1x = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      String var12 = Á.Ӿ("\u001583632");
      var10012 = 5 >> 2;
      (new BooleanSetting(var12, Boolean.valueOf((5 >> 2 != 0)))).ң = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_03DF.FEET) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10011 = 4 ^ 5;
      Setting[] var13 = new Setting[4 ^ 5];
      int var16 = 1;
      var16 = 5 >> 3;
      boolean var10013 = true;
      var13[var16] = this.Module_BC2B4C;
      Setting.addSubSettings(var13);
      int var19 = 1;
      Setting[] var10010 = new Setting[8];
      var19 = true;
      var19 = 3 ^ 3;
      int var10014 = 1;
      var10010[var19] = this.Ʌ;
      var10014 = 3 & 5;
      var10010[3 & 5] = this.C_0449;
      boolean var23 = true;
      var10010[2] = this.Ϫ;
      var23 = true;
      var10010[3] = this.oeaCommand;
      var23 = true;
      var10010[4] = this.C_0221;
      var23 = true;
      var10010[5] = this.Module_AB1B82;
      var23 = true;
      var10010[6] = this.BooleanSetting$2;
      var23 = true;
      var10010[7] = this.ң;
      Module.registerSettings(var10010);
   }

   @Override
   public String getMetadata() {
      int var3 = AutoEat.Ō();
      if (var3 != 0 || Setting.getValue() != C_03DF.FEET) {
         return EnumSetting.getDisplayValue();
      }

      if (var3 == 0 && this.C_02B3 == null) {
         return "";
      }

      class_1297.method_5477();
      return class_2561.getString();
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
