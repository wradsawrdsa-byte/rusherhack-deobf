package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1690;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2402;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2692;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMoveVehiclePacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_F4BD25 extends ToggleableModule {
   private int Module_CC6D98;
   private boolean Module_B604C7;
   private final EnumSetting<ƿ> C_0430;
   private static final Map e = new HashMap(13);

   public static boolean Module_3DA9FF(class_1297 var0) {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var7 = var10001;
      return Ϸ(var0, (var7 != 0));
   }

   public static class_2680 Rusherhack$47(class_1297 var0, double var1) {
      Setting[] var5 = Ű.Ã();
      class_1297 var6 = var0;
      if (var5 != null && var6 == null) {
         return null;
      } else {
         class_243 var8 = class_1297.method_73189();
         class_2338 var7 = class_1297.method_24515();
         var1 = var8.field_1351 + var1;
         new class_2338();
         this(class_3532.method_15357(var1), (int)var7, class_2338.method_10260());
         class_2338 var9 = var7;
         class_2680 var10;
         class_2680 var10005 = var10 = class_638.method_8320(var9);
         if (var5 != null && class_2680.method_26204() instanceof class_2402 && var5 != null && !class_2680.method_51367()) {
            class_2680.method_26204();
            class_2248.method_9545(var10);
            return class_3610.method_15759();
         } else {
            return var10005;
         }
      }
   }

   @Subscribe
   private void ҩ(EventUpdate var1) {
      Setting[] var4 = Ű.Ã();
      if (Setting.getValue() != ƿ.DOLPHIN) {
         class_1297 var5;
         class_1297 var10002 = var5 = class_746.method_49694();
         if (var4 != null) {
            if (var10002 == null) {
               return;
            }

            var10002 = var5;
         }

         label46: {
            boolean var6 = ListHudElement$ListItem$3(var10002);
            if (var4 != null) {
               if (!var6) {
                  return;
               }

               if (var4 == null) {
                  break label46;
               }

               var6 = var5 instanceof class_1690;
            }

            if (var6) {
               return;
            }
         }

         class_1297.method_18800(0.1, (double)var5, class_1297.method_18798().field_1350);
      }
   }

   @Subscribe
   private void Rusherhack$2(org.rusherhack.client.impl.events.game.EventCancellableImpl9 param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/Module_F4BD25
      // 00d: getfield org/rusherhack/client/impl/Module_F4BD25.C_0430 Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: getstatic org/rusherhack/client/impl/ƿ.DOLPHIN Lorg/rusherhack/client/impl/ƿ;
      // 016: if_acmpne 021
      // 019: return
      // 01a: checkcast net/minecraft/class_151
      // 01d: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 020: athrow
      // 021: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 024: checkcast net/minecraft/class_310
      // 027: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02a: aload 1
      // 02b: invokestatic org/rusherhack/client/impl/events/game/Module_A04050.Р ()Lnet/minecraft/class_2338;
      // 02e: checkcast net/minecraft/class_2338
      // 031: invokestatic net/minecraft/class_638.method_8316 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3610;
      // 034: getstatic net/minecraft/class_3612.field_15906 Lnet/minecraft/class_3611;
      // 037: checkcast net/minecraft/class_3611
      // 03a: invokestatic net/minecraft/class_3610.method_39360 (Lnet/minecraft/class_3611;)Z
      // 03d: aload 4
      // 03f: ifnull 05c
      // 042: ifeq 050
      // 045: goto 04f
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: return
      // 050: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 053: checkcast net/minecraft/class_310
      // 056: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 059: invokestatic net/minecraft/class_746.method_5799 ()Z
      // 05c: aload 4
      // 05e: ifnull 084
      // 061: ifne 096
      // 064: goto 06e
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 071: checkcast net/minecraft/class_310
      // 074: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 077: invokestatic net/minecraft/class_746.method_5771 ()Z
      // 07a: goto 084
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: aload 4
      // 086: ifnull 0a3
      // 089: ifeq 097
      // 08c: goto 096
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: return
      // 097: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09a: checkcast net/minecraft/class_310
      // 09d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a0: invokestatic net/minecraft/class_746.method_5715 ()Z
      // 0a3: aload 4
      // 0a5: ifnull 0c5
      // 0a8: ifne 0d7
      // 0ab: goto 0b5
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 0b8: ldc 3.0
      // 0ba: fcmpl
      // 0bb: goto 0c5
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: aload 4
      // 0c7: ifnull 0e7
      // 0ca: ifle 0d8
      // 0cd: goto 0d7
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: return
      // 0d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0db: checkcast net/minecraft/class_310
      // 0de: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e1: checkcast net/minecraft/class_1297
      // 0e4: invokestatic org/rusherhack/client/impl/Module_F4BD25.ListHudElement$ListItem$3 (Lnet/minecraft/class_1297;)Z
      // 0e7: istore 0
      // 0e8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0eb: checkcast net/minecraft/class_310
      // 0ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f1: bipush 2
      // 0f2: bipush 5
      // 0f3: iand
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: istore 11
      // 0f9: checkcast net/minecraft/class_1297
      // 0fc: iload 11
      // 0fe: invokestatic org/rusherhack/client/impl/Module_F4BD25.Ϸ (Lnet/minecraft/class_1297;Z)Z
      // 101: aload 4
      // 103: ifnull 159
      // 106: ifne 14b
      // 109: goto 113
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 116: checkcast net/minecraft/class_310
      // 119: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 11c: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 11f: bipush 3
      // 120: bipush 3
      // 121: ixor
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: istore 12
      // 127: checkcast net/minecraft/class_1297
      // 12a: iload 12
      // 12c: invokestatic org/rusherhack/client/impl/Module_F4BD25.Ϸ (Lnet/minecraft/class_1297;Z)Z
      // 12f: aload 4
      // 131: ifnull 15d
      // 134: goto 13e
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: ifeq 15c
      // 141: goto 14b
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: bipush 1
      // 14c: dup
      // 14d: dup
      // 14e: pop2
      // 14f: goto 159
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: goto 160
      // 15c: bipush 0
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: istore 6
      // 162: iload 0
      // 163: aload 4
      // 165: ifnull 1db
      // 168: ifne 1da
      // 16b: goto 175
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: iload 6
      // 177: aload 4
      // 179: ifnull 1db
      // 17c: goto 186
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: ifeq 1da
      // 189: goto 193
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 196: checkcast net/minecraft/class_310
      // 199: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19c: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 19f: checkcast net/minecraft/class_243
      // 1a2: getfield net/minecraft/class_243.field_1351 D
      // 1a5: aload 1
      // 1a6: invokestatic org/rusherhack/client/impl/events/game/Module_A04050.Р ()Lnet/minecraft/class_2338;
      // 1a9: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 1ac: i2d
      // 1ad: dcmpl
      // 1ae: aload 4
      // 1b0: ifnull 1db
      // 1b3: goto 1bd
      // 1b6: checkcast net/minecraft/class_151
      // 1b9: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bc: athrow
      // 1bd: iflt 1da
      // 1c0: goto 1ca
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: bipush 5
      // 1cb: bipush 2
      // 1cc: ishr
      // 1cd: dup
      // 1ce: dup
      // 1cf: pop2
      // 1d0: goto 1de
      // 1d3: checkcast net/minecraft/class_151
      // 1d6: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d9: athrow
      // 1da: bipush 0
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: istore 0
      // 1df: iload 0
      // 1e0: ifne 1eb
      // 1e3: return
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: aload 1
      // 1ec: invokestatic org/rusherhack/client/impl/events/game/Module_A04050.C_044B ()Lnet/minecraft/class_265;
      // 1ef: dup
      // 1f0: astore 0
      // 1f1: invokestatic net/minecraft/class_265.method_1110 ()Z
      // 1f4: aload 4
      // 1f6: ifnull 21b
      // 1f9: ifne 207
      // 1fc: goto 206
      // 1ff: checkcast net/minecraft/class_151
      // 202: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 205: athrow
      // 206: return
      // 207: aload 5
      // 209: checkcast org/rusherhack/client/impl/Module_F4BD25
      // 20c: getfield org/rusherhack/client/impl/Module_F4BD25.C_0430 Lorg/rusherhack/core/setting/EnumSetting;
      // 20f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 212: checkcast org/rusherhack/client/impl/ƿ
      // 215: getstatic org/rusherhack/client/impl/ƿ.SOLID Lorg/rusherhack/client/impl/ƿ;
      // 218: invokestatic org/rusherhack/client/impl/ƿ.equals (Ljava/lang/Object;)Z
      // 21b: aload 4
      // 21d: ifnull 27b
      // 220: ifne 25d
      // 223: goto 22d
      // 226: checkcast net/minecraft/class_151
      // 229: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22c: athrow
      // 22d: aload 5
      // 22f: checkcast org/rusherhack/client/impl/Module_F4BD25
      // 232: getfield org/rusherhack/client/impl/Module_F4BD25.C_0430 Lorg/rusherhack/core/setting/EnumSetting;
      // 235: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 238: checkcast org/rusherhack/client/impl/ƿ
      // 23b: getstatic org/rusherhack/client/impl/ƿ.STRICT Lorg/rusherhack/client/impl/ƿ;
      // 23e: invokestatic org/rusherhack/client/impl/ƿ.equals (Ljava/lang/Object;)Z
      // 241: aload 4
      // 243: ifnull 27b
      // 246: goto 250
      // 249: checkcast net/minecraft/class_151
      // 24c: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24f: athrow
      // 250: ifeq 2b9
      // 253: goto 25d
      // 256: checkcast net/minecraft/class_151
      // 259: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25c: athrow
      // 25d: aload 5
      // 25f: checkcast org/rusherhack/client/impl/Module_F4BD25
      // 262: getfield org/rusherhack/client/impl/Module_F4BD25.C_0430 Lorg/rusherhack/core/setting/EnumSetting;
      // 265: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 268: checkcast org/rusherhack/client/impl/ƿ
      // 26b: getstatic org/rusherhack/client/impl/ƿ.STRICT Lorg/rusherhack/client/impl/ƿ;
      // 26e: invokestatic org/rusherhack/client/impl/ƿ.equals (Ljava/lang/Object;)Z
      // 271: goto 27b
      // 274: checkcast net/minecraft/class_151
      // 277: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27a: athrow
      // 27b: ifeq 29f
      // 27e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 281: checkcast net/minecraft/class_310
      // 284: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 287: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 28a: ifnull 29f
      // 28d: goto 297
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/Module_F4BD25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 29a: astore 0
      // 29b: aload 1
      // 29c: goto 2d0
      // 29f: new net/minecraft/class_238
      // 2a2: dup
      // 2a3: dconst_0
      // 2a4: dup2
      // 2a5: dup2_x2
      // 2a6: ldc2_w 0.99
      // 2a9: dconst_1
      // 2aa: dup2_x2
      // 2ab: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 2ae: checkcast net/minecraft/class_238
      // 2b1: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 2b4: astore 0
      // 2b5: aload 1
      // 2b6: goto 2d0
      // 2b9: new net/minecraft/class_238
      // 2bc: dup
      // 2bd: dconst_0
      // 2be: dup2
      // 2bf: dup2_x2
      // 2c0: ldc2_w 0.9
      // 2c3: dconst_1
      // 2c4: dup2_x2
      // 2c5: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 2c8: checkcast net/minecraft/class_238
      // 2cb: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 2ce: astore 0
      // 2cf: aload 1
      // 2d0: aload 0
      // 2d1: checkcast net/minecraft/class_265
      // 2d4: invokestatic org/rusherhack/client/impl/events/game/Module_A04050.à (Lnet/minecraft/class_265;)V
      // 2d7: return
   }

   @Override
   public void setToggled(boolean var1) {
      boolean var2 = var1;
      Module_F4BD25 var3 = this;
      var3.setToggled(var2);
      IRusherhack2.Ƙ(var2);
   }

   @Subscribe
   private void Module_CC6D98(EventPlayerUpdate var1) {
      Setting[] var4 = Ű.Ã();
      if (Setting.getValue() != ƿ.DOLPHIN) {
         label36: {
            class_746 var10001 = ListHudElement$ListItem$3(Globals.mc.field_1724);
            if (var4 != null) {
               if (var10001 == false) {
                  return;
               }

               var10001 = Globals.mc.field_1724;
               if (var4 == null) {
                  break label36;
               }

               class_746.method_5715();
            }

            if (var10001 != false) {
               return;
            }
         }

         class_746.method_18800(0.1, (double)Globals.mc.field_1724, class_746.method_18798().field_1350);
      }
   }

   public Module_F4BD25() {
      int var10001 = 3 >> 1;
      int var10003 = 2 & 5;
      super(
         SubscriberBase.$("\r-4=4"),
         ContextAction.$("0E\u001dF\u0006ZQP\u001e\\Q]\u001e\t\u0006H\u001dBQF\u001f\t\u0006H\u0005L\u0003"),
         ModuleCategory.MOVEMENT
      );
      this.C_0430 = new EnumSetting<>(SubscriberBase.$("\u0005(,\""), ƿ.SOLID);
      boolean var10005 = true;
      int var7 = var10003;
      this.Module_CC6D98 = var7;
      int var9 = 1;
      Setting[] var8 = new Setting[var10001];
      var9 = true;
      var9 = 3 >> 2;
      var10005 = true;
      var8[var9] = this.C_0430;
      Module.registerSettings(var8);
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   public static boolean ԑ(class_1297 var0, boolean var1, double var2) {
      Setting[] var6 = Ű.Ã();
      class_1297 var10 = var0;
      if (var6 != null && var10 == null) {
         int var10000 = 5 >> 3;
         boolean var24 = true;
         return (var10000 != 0);
      }

      double var7 = class_1297.method_73189().field_1351 - var2;
      if (!var1) {
         double var15 = -var2;
         class_2680 var22;
         if (var6 != null && (var22 = Rusherhack$47(var10, var15)) == null) {
            int var10001 = 3 & 4;
            boolean var10003 = true;
            return (var10001 != 0);
         } else {
            return class_2680.method_51367();
         }
      } else {
         class_238 var10002 = class_1297.method_5829();
         var1 = class_3532.method_15357(var10002.field_1323);
         int var23 = class_3532.method_15384(var10002.field_1320);
         int var3 = class_3532.method_15357(var10002.field_1321);
         int var9 = class_3532.method_15384(var10002.field_1324);
         class_2338 var17 = new class_2338(var1, class_3532.method_15357(var7), var3);
         class_638.method_8320(var17);
         class_638 var10004 = class_2680.method_51367();
         if (var6 != null) {
            if (var10004 != false) {
               int var26 = 3 & 5;
               return true & true;
            }

            class_2338 var18 = new class_2338(var23, class_3532.method_15357(var7), var3);
            var10004 = Globals.mc.field_1687;
            class_638.method_8320(var18);
            class_2680.method_51367();
         }

         if (var6 != null) {
            if (var10004 != false) {
               int var25 = 3 & 5;
               return true & true;
            }

            class_2338 var19 = new class_2338(var1, class_3532.method_15357(var7), var9);
            var10004 = Globals.mc.field_1687;
            class_638.method_8320(var19);
            class_2680.method_51367();
         }

         if (var6 != null) {
            if (var10004 != false) {
               int var10006 = 2 ^ 3;
               return true ^ true;
            }

            class_2338 var20 = new class_2338(var23, class_3532.method_15357(var7), var9);
            var10004 = Globals.mc.field_1687;
            class_638.method_8320(var20);
            class_2680.method_51367();
         }

         return (boolean)var10004;
      }
   }

   @Subscribe
   private void Rusherhack$157(EventPacket$Receive var1) {
      label29: {
         Setting[] var4 = Ű.Ã();
         EventPacket$Receive var5 = var1;
         ƿ var10001 = (ƿ)Setting.getValue();
         EventPacket$Receive var10002 = ƿ.equals(ƿ.SOLID);
         if (var4 != null) {
            if (var10002 == false) {
               return;
            }

            var10002 = var5;
            if (var4 == null) {
               break label29;
            }

            boolean var10003 = EventPacket.getPacket() instanceof class_2692;
         }

         if (var10002 == false) {
            return;
         }
      }

      int var10005 = 4 ^ 5;
      EventCancellable.setCancelled(true ^ true);
   }

   public static boolean ListHudElement$ListItem$3(class_1297 var0) {
      Setting[] var3 = Ű.Ã();
      class_1297 var4 = var0;
      if (var3 != null && class_1297.method_7325()) {
         int var10001 = 2 & 5;
         boolean var10003 = true;
         return (var10001 != 0);
      } else {
         double var9 = 0.01;
         class_2680 var11;
         if (var3 != null && (var11 = Rusherhack$47(var4, var9)) == null) {
            int var10000 = 3 ^ 3;
            boolean var10002 = true;
            return (var10000 != 0);
         } else {
            return class_2680.method_26204() instanceof class_2404;
         }
      }
   }

   public static boolean Ϸ(class_1297 var0, boolean var1) {
      Setting[] var4 = Ű.Ã();
      boolean var13 = var1;
      class_1297 var15 = var0;
      double var5 = -(var13 ? 0.03 : (var15 == Globals.mc.field_1724 ? 0.2 : 0.5));
      double var11 = var5;
      class_2680 var14;
      if ((var14 = Rusherhack$47(var15, var11)) == null) {
         int var16 = 3 >> 2;
         boolean var10002 = true;
         return (var16 != 0);
      } else {
         return class_2680.method_26204() instanceof class_2404;
      }
   }

   @Subscribe
   private void C_01DF(EventInputTick var1) {
      if (Setting.getValue() == ƿ.DOLPHIN && ListHudElement$ListItem$3(Globals.mc.field_1724)) {
         EventInputTick.getInput();
         int var10005 = 2 ^ 3;
         PlayerInput$Builder.jump(true ^ true);
      }
   }

   @Subscribe
   private void g(EventPacket$Send var1) {
      Setting[] var4 = Ű.Ã();
      Module_F4BD25 var6 = this;
      if (Setting.getValue() != ƿ.DOLPHIN) {
         class_2596 var31;
         class_2596 var10002 = var31 = EventPacket.getPacket();
         if (var4 != null) {
            if (!(var10002 instanceof class_2828)) {
               class_1297 var33 = class_746.method_49694();
               class_2596 var34;
               class_2596 var37 = var34 = EventPacket.getPacket();
               if (var4 != null) {
                  if (!(var37 instanceof class_2833)) {
                     return;
                  }

                  var37 = var34;
               }

               class_2833 var5 = (class_2833)var37;
               class_1297 var38 = var33;
               if (var4 != null) {
                  if (var33 == null) {
                     return;
                  }

                  var38 = var33;
               }

               int var46 = 5 >> 2;
               int var55 = 5 >> 2;
               double var24 = 0.01;
               int var26 = var46;
               EnumSetting var39 = ԑ(var38, (var26 != 0), var24);
               if (var4 != null) {
                  if (var39 != false) {
                     return;
                  }

                  var39 = var6.C_0430;
                  ƿ var47 = (ƿ)Setting.getValue();
                  ƿ.equals(ƿ.STRICT);
               }

               if (var39 != false) {
                  IMixinServerboundMoveVehiclePacket var35 = (IMixinServerboundMoveVehiclePacket)var5;
                  int var27 = 4 ^ 5;
                  boolean var40 = Ϸ(var33, (var27 != 0));
                  if (var4 != null) {
                     if (!var40) {
                        return;
                     }

                     var40 = ListHudElement$ListItem$3(var33);
                  }

                  if (var4 != null) {
                     if (var40) {
                        return;
                     }

                     var46 = 2 ^ 3;
                     var55 = 2 ^ 3;
                     double var28 = 0.01;
                     int var30 = var46;
                     var40 = ԑ(var33, (var30 != 0), var28);
                  }

                  if (!var40) {
                     double var41 = 0.2;
                     double var8 = new Random() + Random.nextDouble() / 3.0;
                     class_2833.comp_3350();
                     IMixinServerboundMoveVehiclePacket.setPosition(class_243.method_1023(0.0, var8, 0.0));
                     return;
                  }
               }

               return;
            }

            var10002 = var31;
         }

         class_2828 var7;
         IMixinServerboundMovePlayerPacket var32 = (IMixinServerboundMovePlayerPacket)(var7 = (class_2828)var10002);
         ƿ var10003 = (ƿ)Setting.getValue();
         int var10004 = ƿ.equals(ƿ.STRICT);
         if (var4 != null) {
            if (var10004 != 0) {
               label184: {
                  int var43 = 4 ^ 5;
                  int var51 = 4 ^ 5;
                  double var14 = 0.01;
                  int var16 = var43;
                  var10004 = ԑ(Globals.mc.field_1724, (var16 != 0), var14);
                  if (var4 != null) {
                     if (var10004 != 0) {
                        break label184;
                     }

                     var10004 = ListHudElement$ListItem$3(Globals.mc.field_1724);
                  }

                  if (var4 != null) {
                     if (var10004 != 0) {
                        break label184;
                     }

                     var10004 = Globals.mc.field_1724.field_5976;
                  }

                  if (var4 != null) {
                     if (var10004 != 0) {
                        break label184;
                     }

                     var43 = 3 >> 2;
                     boolean var52 = true;
                     int var17 = var43;
                     var10004 = Ϸ(Globals.mc.field_1724, (var17 != 0));
                  }

                  if (var4 != null) {
                     if (var10004 == 0) {
                        break label184;
                     }

                     boolean var53 = true;
                     var10004 = Globals.mc.field_1724.field_6012 % 2;
                  }

                  if (var10004 == 0) {
                     IMixinServerboundMovePlayerPacket.setY(class_2828.method_12268(class_746.method_23318()) - 0.1);
                  } else {
                     IMixinServerboundMovePlayerPacket.setY(class_2828.method_12268(class_746.method_23318()) - 0.11);
                  }

                  boolean var10010 = true;
                  IMixinServerboundMovePlayerPacket.setOnGround(false);
                  return;
               }

               int var45 = 5 >> 3;
               boolean var54 = true;
               int var18 = var45;
               var6.Module_CC6D98 = var18;
               return;
            }

            int var10005 = 3 & 4;
            boolean var10007 = true;
            int var19 = var10005;
            var6.Module_CC6D98 = var19;
            int var20 = 5 >> 2;
            var10004 = Ϸ(Globals.mc.field_1724, (var20 != 0));
         }

         if (var4 != null) {
            if (var10004 == 0) {
               return;
            }

            var10004 = ListHudElement$ListItem$3(Globals.mc.field_1724);
         }

         if (var4 != null) {
            if (var10004 != 0) {
               return;
            }

            int var42 = 3 & 4;
            boolean var49 = true;
            double var21 = 0.01;
            int var23 = var42;
            var10004 = ԑ(Globals.mc.field_1724, (var23 != 0), var21);
         }

         if (var4 != null) {
            if (var10004 != 0) {
               return;
            }

            boolean var50 = true;
            var10004 = Globals.mc.field_1724.field_6012 % 2;
         }

         if (var10004 == 0) {
            IMixinServerboundMovePlayerPacket.setY(class_2828.method_12268(class_746.method_23318()) + 0.02);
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
