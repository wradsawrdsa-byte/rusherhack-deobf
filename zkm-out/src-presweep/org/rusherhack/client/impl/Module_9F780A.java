package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_9F780A extends ToggleableModule {
   private final BooleanSetting ǫ;
   private final BooleanSetting Ʉ;
   private final BooleanSetting Rusherhack$95;
   private final BooleanSetting Ӄ;
   public static class_3965 έ;
   private final BooleanSetting C_04A8;
   private final BooleanSetting Ҙ;
   private final BooleanSetting Module_812EEF;
   private final BooleanSetting Module_8A8ADC;
   private static final long a = 71549989783566L;
   private static final long f;

   @Subscribe
   private void Ϝ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lnet/minecraft/class_239$class_240;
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
      // 000: invokestatic org/rusherhack/client/impl/AutoEat.Ō ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 00c: bipush 2
      // 00d: bipush 1
      // 00e: dup
      // 00f: pop2
      // 010: iload 4
      // 012: ifne 045
      // 015: if_icmpne 048
      // 018: goto 022
      // 01b: checkcast net/minecraft/class_151
      // 01e: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 021: athrow
      // 022: aload 1
      // 023: invokestatic org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 026: iload 4
      // 028: ifne 069
      // 02b: goto 035
      // 02e: checkcast net/minecraft/class_151
      // 031: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 034: athrow
      // 035: bipush 3
      // 036: bipush 1
      // 037: ishr
      // 038: dup
      // 039: dup
      // 03a: pop2
      // 03b: goto 045
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: if_icmpeq 049
      // 048: return
      // 049: aload 5
      // 04b: iload 4
      // 04d: ifne 06e
      // 050: checkcast org/rusherhack/client/impl/Module_9F780A
      // 053: getfield org/rusherhack/client/impl/Module_9F780A.Ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 056: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 059: checkcast java/lang/Boolean
      // 05c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 05f: goto 069
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: ifeq 164
      // 06c: aload 5
      // 06e: invokestatic org/rusherhack/client/impl/Module_9F780A.Module_03F45A ()Lnet/minecraft/class_1657;
      // 071: dup
      // 072: astore 1
      // 073: iload 4
      // 075: ifne 086
      // 078: ifnull 164
      // 07b: goto 085
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: aload 1
      // 086: invokestatic net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 089: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 08c: astore 0
      // 08d: getstatic org/rusherhack/client/C_045F.EventCancellable$4 Lorg/rusherhack/client/C_045F;
      // 090: invokestatic org/rusherhack/client/C_045F.Ӗ ()Lorg/rusherhack/client/impl/Ƽ;
      // 093: dup
      // 094: astore 6
      // 096: aload 0
      // 097: checkcast java/lang/String
      // 09a: invokestatic org/rusherhack/client/impl/Ƽ.isFriend (Ljava/lang/String;)Z
      // 09d: iload 4
      // 09f: ifne 144
      // 0a2: ifeq 111
      // 0a5: goto 0af
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: aload 5
      // 0b1: aload 6
      // 0b3: aload 0
      // 0b4: checkcast java/lang/String
      // 0b7: invokestatic org/rusherhack/client/impl/Ƽ.removeFriend (Ljava/lang/String;)V
      // 0ba: iload 4
      // 0bc: ifne 0f1
      // 0bf: goto 0c9
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: checkcast org/rusherhack/client/impl/Module_9F780A
      // 0cc: getfield org/rusherhack/client/impl/Module_9F780A.Rusherhack$95 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cf: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d2: checkcast java/lang/Boolean
      // 0d5: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0d8: ifeq 164
      // 0db: goto 0e5
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: aload 5
      // 0e7: goto 0f1
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 0f4: aload 0
      // 0f5: ldc "Removed "
      // 0f7: swap
      // 0f8: ldc " from your friends list"
      // 0fa: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 0ff: astore 11
      // 101: checkcast org/rusherhack/core/notification/NotificationType
      // 104: aload 11
      // 106: checkcast java/lang/String
      // 109: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 10c: iload 4
      // 10e: ifeq 164
      // 111: aload 6
      // 113: aload 0
      // 114: checkcast java/lang/String
      // 117: invokestatic org/rusherhack/client/impl/Ƽ.addFriend (Ljava/lang/String;)V
      // 11a: aload 5
      // 11c: iload 4
      // 11e: ifne 149
      // 121: goto 12b
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: checkcast org/rusherhack/client/impl/Module_9F780A
      // 12e: getfield org/rusherhack/client/impl/Module_9F780A.Rusherhack$95 Lorg/rusherhack/core/setting/BooleanSetting;
      // 131: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 134: checkcast java/lang/Boolean
      // 137: invokestatic java/lang/Boolean.booleanValue ()Z
      // 13a: goto 144
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: ifeq 164
      // 147: aload 5
      // 149: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 14c: aload 0
      // 14d: ldc "Added "
      // 14f: swap
      // 150: ldc " to your friends list"
      // 152: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 157: astore 12
      // 159: checkcast org/rusherhack/core/notification/NotificationType
      // 15c: aload 12
      // 15e: checkcast java/lang/String
      // 161: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 164: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 167: checkcast net/minecraft/class_310
      // 16a: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 16d: ifnull 2f9
      // 170: getstatic org/rusherhack/client/impl/Ł.ƈ [I
      // 173: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 176: checkcast net/minecraft/class_310
      // 179: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 17c: invokestatic net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 17f: invokestatic net/minecraft/class_239$class_240.ordinal ()I
      // 182: iaload
      // 183: lookupswitch 374 2 1 32 2 139
      // 19c: checkcast net/minecraft/class_151
      // 19f: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a2: athrow
      // 1a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a6: goto 1b0
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: bipush 0
      // 1b1: ifne 20b
      // 1b4: checkcast net/minecraft/class_310
      // 1b7: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 1ba: checkcast net/minecraft/class_3966
      // 1bd: invokestatic net/minecraft/class_3966.method_17782 ()Lnet/minecraft/class_1297;
      // 1c0: astore 0
      // 1c1: aload 5
      // 1c3: iload 4
      // 1c5: ifne 2fb
      // 1c8: checkcast org/rusherhack/client/impl/Module_9F780A
      // 1cb: getfield org/rusherhack/client/impl/Module_9F780A.C_04A8 Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ce: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d1: checkcast java/lang/Boolean
      // 1d4: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1d7: ifeq 2f9
      // 1da: goto 1e4
      // 1dd: checkcast net/minecraft/class_151
      // 1e0: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e3: athrow
      // 1e4: getstatic net/minecraft/class_8942.field_60348 Lnet/minecraft/class_8942;
      // 1e7: checkcast net/minecraft/class_8942
      // 1ea: invokestatic net/minecraft/class_11362.method_71458 (Lnet/minecraft/class_8942;)Lnet/minecraft/class_11362;
      // 1ed: astore 6
      // 1ef: aload 0
      // 1f0: aload 6
      // 1f2: dup_x1
      // 1f3: checkcast net/minecraft/class_11372
      // 1f6: invokestatic net/minecraft/class_1297.method_5647 (Lnet/minecraft/class_11372;)V
      // 1f9: invokestatic net/minecraft/class_11362.method_71475 ()Lnet/minecraft/class_2487;
      // 1fc: invokestatic net/minecraft/class_2487.method_68658 ()Ljava/util/Optional;
      // 1ff: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 204: checkcast java/util/function/Consumer
      // 207: invokestatic java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // 20a: return
      // 20b: goto 1b0
      // 20e: aload 5
      // 210: checkcast org/rusherhack/client/impl/Module_9F780A
      // 213: getfield org/rusherhack/client/impl/Module_9F780A.Module_812EEF Lorg/rusherhack/core/setting/BooleanSetting;
      // 216: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 219: checkcast java/lang/Boolean
      // 21c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 21f: iload 4
      // 221: ifne 285
      // 224: ifeq 265
      // 227: goto 231
      // 22a: checkcast net/minecraft/class_151
      // 22d: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 230: athrow
      // 231: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 234: checkcast net/minecraft/class_310
      // 237: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 23a: checkcast net/minecraft/class_3965
      // 23d: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 240: dup
      // 241: astore 0
      // 242: bipush 1
      // 243: dup
      // 244: pop2
      // 245: bipush 4
      // 246: bipush 5
      // 247: ixor
      // 248: dup
      // 249: dup_x1
      // 24a: dup
      // 24b: pop2
      // 24c: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 24f: dstore 13
      // 251: istore 15
      // 253: istore 16
      // 255: checkcast net/minecraft/class_2338
      // 258: iload 16
      // 25a: iload 15
      // 25c: dload 13
      // 25e: invokestatic org/rusherhack/client/GlobalsImpl7.ArgImpl11 (Lnet/minecraft/class_2338;ZZD)Lnet/minecraft/class_3965;
      // 261: putstatic org/rusherhack/client/impl/Module_9F780A.έ Lnet/minecraft/class_3965;
      // 264: return
      // 265: aload 5
      // 267: iload 4
      // 269: ifne 2fb
      // 26c: checkcast org/rusherhack/client/impl/Module_9F780A
      // 26f: getfield org/rusherhack/client/impl/Module_9F780A.Module_8A8ADC Lorg/rusherhack/core/setting/BooleanSetting;
      // 272: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 275: checkcast java/lang/Boolean
      // 278: invokestatic java/lang/Boolean.booleanValue ()Z
      // 27b: goto 285
      // 27e: checkcast net/minecraft/class_151
      // 281: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 284: athrow
      // 285: ifeq 2f9
      // 288: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28b: checkcast net/minecraft/class_310
      // 28e: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 291: checkcast net/minecraft/class_3965
      // 294: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 297: astore 0
      // 298: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29b: checkcast net/minecraft/class_310
      // 29e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2a1: aload 0
      // 2a2: checkcast net/minecraft/class_2338
      // 2a5: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 2a8: dup
      // 2a9: astore 6
      // 2ab: dup
      // 2ac: invokestatic net/minecraft/class_2680.method_28501 ()Ljava/util/Collection;
      // 2af: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 2b2: checkcast java/lang/String
      // 2b5: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 2b8: invokestatic net/minecraft/class_2680.method_31709 ()Z
      // 2bb: ifeq 2f8
      // 2be: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c1: checkcast net/minecraft/class_310
      // 2c4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2c7: aload 0
      // 2c8: checkcast net/minecraft/class_2338
      // 2cb: invokestatic net/minecraft/class_638.method_8321 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2586;
      // 2ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d1: checkcast net/minecraft/class_310
      // 2d4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2d7: invokestatic net/minecraft/class_638.method_30349 ()Lnet/minecraft/class_5455;
      // 2da: checkcast net/minecraft/class_7225$class_7874
      // 2dd: invokestatic net/minecraft/class_2586.method_38242 (Lnet/minecraft/class_7225$class_7874;)Lnet/minecraft/class_2487;
      // 2e0: invokestatic net/minecraft/class_2487.method_68658 ()Ljava/util/Optional;
      // 2e3: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 2e8: checkcast java/util/function/Consumer
      // 2eb: invokestatic java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // 2ee: goto 2f8
      // 2f1: checkcast net/minecraft/class_151
      // 2f4: invokestatic org/rusherhack/client/impl/Module_9F780A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f7: athrow
      // 2f8: return
      // 2f9: aload 5
      // 2fb: invokestatic org/rusherhack/client/impl/Module_9F780A.Module_646CB5 ()V
      // 2fe: return
   }

   private void Module_646CB5() {
      int var3;
      Object var10002;
      label109: {
         Module_9F780A var4;
         var4 = this;
         int var10000 = AutoEat.Ō();
         var18 = null;
         var3 = var10000;
         Boolean var10001 = (Boolean)Setting.getValue();
         var10002 = Boolean.booleanValue();
         label105:
         if (var3 == 0) {
            if (var10002 != 0) {
               var10002 = Globals.mc.field_1724;
               boolean var10003 = class_746.method_6128();
               if (var3 != 0) {
                  break label105;
               }

               if (!var10003) {
                  var18 = class_1802.field_8634;
                  break label109;
               }
            }

            var10002 = var4.ǫ;
            Boolean var20 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label110: {
            if (var3 == 0) {
               if (var10002 == 0) {
                  break label110;
               }

               var10002 = var4.Ҙ;
               Boolean var21 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10002 != 0 && (var3 != 0 || Globals.mc.field_1765 != null) && class_239.method_17783() == class_240.field_1332) {
               return;
            }

            var18 = class_1802.field_8639;
         }

         var10002 = var18;
      }

      if (var10002 != null) {
         class_746.method_6047();
         class_746 var10004 = class_1799.method_7909().equals(var18);
         if (var3 == 0) {
            if (var10004 != false) {
               class_1268 var11 = class_1268.field_5808;
               class_636.method_2919(Globals.mc.field_1724, var11);
               class_746.method_6104(class_1268.field_5808);
               return;
            }

            var10004 = Globals.mc.field_1724;
            class_746.method_6079();
            class_1799.method_7909().equals(var18);
         }

         if (var3 == 0) {
            if (var10004 != false) {
               class_1268 var12 = class_1268.field_5810;
               class_636.method_2919(Globals.mc.field_1724, var12);
               class_746.method_6104(class_1268.field_5810);
               return;
            }

            boolean var10006 = true;
            int var10005 = 2 & 5;
            int var10007 = 3 >> 1;
            int var13 = var10005;
            int var14 = var10007;
            var10004 = InventoryUtils.findItem(var18, (var14 != 0), (var13 != 0));
         }

         class_746 var5 = var10004;
         if (var3 == 0) {
            boolean var22 = true;
            if (var10004 == -1) {
               String var15 = "Cannot find item: " + class_1792.method_7876();
               Module.sendNotification((NotificationType)var18, var15);
               return;
            }

            var10004 = InventoryUtils.invToHotbarSlot((int)var5);
         }

         class_746 var19 = var10004;
         if (var3 == 0) {
            if (var5 != var19) {
               int var6 = InventoryUtils.getSelectedHotbarSlot();
               InventoryUtils.setHotbarSlot((int)var19);
               class_636.method_2927();
               class_1268 var16 = class_1268.field_5808;
               class_636.method_2919(Globals.mc.field_1724, var16);
               class_746.method_6104(class_1268.field_5808);
               InventoryUtils.setHotbarSlot(var6);
               return;
            }

            class_1723.method_34255();
            class_1799.method_7960();
         }

         InventoryUtils.swapSlots((int)var5, InventoryUtils.getSelectedHotbarSlot());
         class_1268 var17 = class_1268.field_5808;
         class_636.method_2919(Globals.mc.field_1724, var17);
         class_746.method_6104(class_1268.field_5808);
         InventoryUtils.swapSlots((int)var5, InventoryUtils.getSelectedHotbarSlot());
      }
   }

   private class_1657 Module_03F45A() {
      AutoEat.Rusherhack$107();
      class_243 var17 = class_746.method_33571();
      class_243 var10003 = class_746.method_5828(1.0F);
      class_243 var5 = class_243.method_1021(100.0);
      class_243 var3 = var10003;
      class_243 var6 = class_243.method_1019(var5);
      class_746.method_5829();
      class_238.method_18804(var5);
      class_238 var20 = class_238.method_1009(1.0, 1.0, 1.0);
      class_746 var10007 = Globals.mc.field_1724;
      Predicate var10011 = var0 -> var0 instanceof class_1657;
      double var11 = class_3532.method_33723(100.0);
      Predicate var13 = var10011;
      class_238 var14 = var20;
      class_243 var15 = var6;
      class_243 var16 = var17;
      class_3966 var18;
      if ((var3 == false || (var18 = class_1675.method_18075(var10007, var16, var15, var14, var13, var11)) != null)
         && (var3 == false || class_3966.method_17783() == class_240.field_1331)) {
         class_1297 var19;
         class_1297 var10008 = var19 = class_3966.method_17782();
         if (var3 == false) {
            return (class_1657)var10008;
         }

         if (var10008 instanceof class_1657) {
            return (class_1657)var19;
         }
      }

      return null;
   }

   public Module_9F780A() {
      super(
         SubscriberBase.$("\n!#,+-\u0004$.+,"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("Y\u0016l\u001cw\u001bkU~\u001ajUu\u001c|\u0011t\u00108\u0016t\u001c{\u001eq\u001b\u007f"),
         ModuleCategory.PLAYER
      );
      String var10011 = SubscriberBase.$("\u000e5!\"&#");
      String var10012 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
         "Y\u0011|\u00068\u0001p\u00108\u0005t\u0014a\u0010jUa\u001amRj\u00108\u0019w\u001as\u001cv\u00128\u0014lUl\u001a8\u0001p\u00108\u0013j\u001c}\u001b|\u00068\u0019q\u0006l"
      );
      int var10015 = 4 ^ 5;
      this.Ӄ = new BooleanSetting(var10011, var10012, true ^ true);
      String var10010 = SubscriberBase.$("\u0006(<...+&<.')");
      int var34 = 5 >> 3;
      boolean var10013 = true;
      this.Rusherhack$95 = new BooleanSetting(var10010, Boolean.valueOf((var34 != 0)));
      String var10009 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("H\u0010y\u0007t");
      var10010 = SubscriberBase.$("\u0013 5'0;g))h\u0002&#-5h\u0017-&:+");
      int var35 = 3 ^ 3;
      var10013 = true;
      this.Ʉ = new BooleanSetting(var10009, var10010, Boolean.valueOf((var35 != 0)));
      String var10008 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("3q\u0007}\u0002w\u0007s");
      var10009 = SubscriberBase.$("\u001d4-4h&h!!5-0'5#g:(+,-3");
      int var32 = 3 ^ 3;
      boolean var37 = true;
      this.ǫ = new BooleanSetting(var10008, var10009, Boolean.valueOf((var32 != 0)));
      String var10007 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("7t\u001a{\u001e[\u001d}\u0016s");
      var10008 = SubscriberBase.$("\f(&`<g=4-g)g..:\"?(:,h..g$(',!)/g)3h&h%$(+,");
      int var36 = 2 ^ 3;
      this.Ҙ = new BooleanSetting(var10007, var10008, true ^ true);
      String var10006 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("]\u001bl\u001cl\fV7L");
      var10007 = SubscriberBase.$("\u00185!)<4h\"&3!31g,&<&h3'g+/)3");
      int var22 = 3 >> 2;
      boolean var33 = true;
      this.C_04A8 = new BooleanSetting(var10006, var10007, Boolean.valueOf((var22 != 0)));
      String var10005 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("7t\u001a{\u001eV7L");
      var10006 = SubscriberBase.$("\u0017:.&3;g*+'$#g,&<&h3'g+/)3");
      int var18 = 2 & 5;
      boolean var30 = true;
      this.Module_8A8ADC = new BooleanSetting(var10005, var10006, Boolean.valueOf((var18 != 0)));
      String var10004 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("Z\u0019w\u0016s=q\u0001\\\u0010z\u0000\u007f");
      int var7 = 5 >> 3;
      boolean var19 = true;
      BooleanSetting var10002 = new BooleanSetting(var10004, Boolean.valueOf((var7 != 0)));
      int var8 = 2 ^ 3;
      var10002.Module_812EEF = BooleanSetting.setHidden(true ^ true);
      int var2 = 3 >> 1;
      Setting[] var1 = new Setting[3 >> 1];
      boolean var3 = true;
      int var4 = 2 & 5;
      boolean var13 = true;
      var1[var4] = this.Ҙ;
      Setting.addSubSettings(var1);
      int var9 = 5 >> 2;
      Setting[] var10003 = new Setting[5 >> 2];
      boolean var10 = true;
      int var11 = 3 >> 2;
      boolean var20 = true;
      var10003[var11] = this.Rusherhack$95;
      Setting.addSubSettings(var10003);
      int var5 = (int)f;
      boolean var14 = true;
      Setting[] var6 = new Setting[var5];
      boolean var15 = true;
      int var16 = 3 >> 2;
      boolean var23 = true;
      var6[var16] = this.Ӄ;
      int var24 = 3 >> 1;
      var6[3 >> 1] = this.Ʉ;
      boolean var25 = true;
      var6[2] = this.ǫ;
      boolean var26 = true;
      var6[3] = this.C_04A8;
      boolean var27 = true;
      var6[4] = this.Module_8A8ADC;
      boolean var28 = true;
      var6[5] = this.Module_812EEF;
      Module.registerSettings(var6);
   }

   @Subscribe
   private void Rusherhack$9(EventRender3D var1) {
      int var4 = AutoEat.Rusherhack$107();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue() && (var4 == 0 || έ != null)) {
         class_243 var6 = class_3965.method_17784();
         EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         EventRender3D.getRenderer();
         double var10009 = var6.field_1352 - 0.1;
         double var10010 = var6.field_1351 - 0.1;
         double var10011 = var6.field_1350 - 0.1;
         boolean var10016 = true;
         IRenderer3D.drawBox(var10010, var10011, 0.2, 0.2, 0.2, (double)(3 & 5), true & true, (boolean)Color.RED, Color.getRGB());
         EventRender3D.getRenderer();
         IRenderer3D.end();
      }
   }

   static {
      long var14 = a ^ 123597759956042L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 4225697331854185398L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var16;
      έ = null;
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
