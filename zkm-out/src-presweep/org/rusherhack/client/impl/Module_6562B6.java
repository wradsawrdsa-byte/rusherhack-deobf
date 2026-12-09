package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1294;
import net.minecraft.class_151;
import net.minecraft.class_20;
import net.minecraft.class_2388;
import net.minecraft.class_2394;
import net.minecraft.class_2396;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_329;
import net.minecraft.class_6734;
import net.minecraft.class_703;
import net.minecraft.class_711;
import net.minecraft.class_727;
import net.minecraft.class_746;
import net.minecraft.class_8253;
import net.minecraft.class_9381;
import net.minecraft.class_677.class_678;
import net.minecraft.class_677.class_681;
import net.minecraft.class_758.class_4596;
import org.rusherhack.client.api.accessors.gui.IMixinGui;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.C_0257;
import org.rusherhack.client.impl.events.game.render.C_0473;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class Module_6562B6 extends ToggleableModule {
   private final BooleanSetting RenderImpl8;
   private final BooleanSetting TextHudElementImpl16;
   private double C_03B0;
   private final BooleanSetting ϲ;
   private final BooleanSetting Ѝ;
   private final NullSetting Ռ;
   private double C_02A1;
   private final BooleanSetting Ϧ;
   private final NumberSetting<Float> Ƀ;
   private final BooleanSetting Ւ;
   private final BooleanSetting Ġ;
   private final BooleanSetting Ǒ;
   private final NumberSetting<Integer> ŋ;
   private int b;
   private final BooleanSetting G;
   private final BooleanSetting Module_2B0DD0;
   private final NullSetting ŏ;
   private final BooleanSetting Rusherhack$47;
   private final BooleanSetting Օ;
   private final BooleanSetting ListHudElement$ListItem$3;
   private final BooleanSetting C_0171;
   public static Module_6562B6 Module_DDD435;
   private final BooleanSetting ColorSetting$8;
   private final BooleanSetting BooleanSetting$11;
   private final BooleanSetting travelCommand;
   private final BooleanSetting Р;
   private final NumberSetting<Float> ӛ;
   private final BooleanSetting ү;
   private final NullSetting Ʒ;
   private final BooleanSetting ϖ;
   private final BooleanSetting ϴ;
   private final BooleanSetting ժ;
   private final BooleanSetting C_018A;
   private final NullSetting ListView$2 = new NullSetting(ContextAction.$("y\u001dH\bL\u0003"));
   private double URLConnection;
   private final NumberSetting<Integer> â;
   private final BooleanSetting Rusherhack$15;
   private final BooleanSetting C_01F9;
   private final BooleanSetting Rusherhack$106;
   private final BooleanSetting findstrongholdCommand;
   private final NullSetting RusherhackImpl17;
   private final BooleanSetting C_045C;
   private final BooleanSetting ҩ;
   private final BooleanSetting Ι;
   private final BooleanSetting Render$17;
   private final BooleanSetting Ϸ;
   private final Setting<Integer> ˠ;
   private final BooleanSetting Rusherhack$135;
   private final BooleanSetting Module_DC0F83;
   public final BooleanSetting C_03F3;
   private final BooleanSetting Ҋ;
   private final BooleanSetting friendCommand;
   private final BooleanSetting ArgImpl2;
   private final BooleanSetting Rusherhack$36;
   private final BooleanSetting Ū;
   private final BooleanSetting Վ;
   private static final Map f = new HashMap(13);

   @Subscribe
   private void ArgImpl5(EventRenderEntity$Armor var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 3 >> 1;
         EventCancellable.setCancelled((3 >> 1 != 0));
      }
   }

   public void C_03DA(CallbackInfo var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         CallbackInfo.cancel();
      }
   }

   @Subscribe
   private void Ԉ(org.rusherhack.client.impl.events.game.render.C_015E var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 3 & 5;
         EventCancellable.setCancelled(true & true);
      }
   }

   @Subscribe
   private void C_04A0(org.rusherhack.client.impl.events.game.render.EventCancellableImpl14 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [const(3)], [const(4)], [const(5)], [const(6)], [null]] for selector of type Lorg/rusherhack/client/impl/events/game/render/C_0543;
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
      // 00: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 03: astore 4
      // 05: aload 0
      // 06: astore 5
      // 08: getstatic org/rusherhack/client/impl/Rusherhack$52.Rusherhack$68 [I
      // 0b: aload 4
      // 0d: ifnull ca
      // 10: aload 1
      // 11: invokestatic org/rusherhack/client/impl/events/game/render/EventCancellableImpl14.Ӏ ()Lorg/rusherhack/client/impl/events/game/render/C_0543;
      // 14: invokestatic org/rusherhack/client/impl/events/game/render/C_0543.ordinal ()I
      // 17: iaload
      // 18: tableswitch 167 1 6 47 47 75 95 115 147
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: bipush 0
      // 48: goto 52
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: bipush 0
      // 53: ifne a1
      // 56: bipush 1
      // 57: dup
      // 58: pop2
      // 59: goto d0
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 5
      // 65: checkcast org/rusherhack/client/impl/Module_6562B6
      // 68: getfield org/rusherhack/client/impl/Module_6562B6.Ϸ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6e: checkcast java/lang/Boolean
      // 71: invokestatic java/lang/Boolean.booleanValue ()Z
      // 74: goto d0
      // 77: aload 5
      // 79: checkcast org/rusherhack/client/impl/Module_6562B6
      // 7c: getfield org/rusherhack/client/impl/Module_6562B6.ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 7f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 82: checkcast java/lang/Boolean
      // 85: invokestatic java/lang/Boolean.booleanValue ()Z
      // 88: goto d0
      // 8b: aload 5
      // 8d: checkcast org/rusherhack/client/impl/Module_6562B6
      // 90: getfield org/rusherhack/client/impl/Module_6562B6.ϴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 93: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 96: checkcast java/lang/Boolean
      // 99: invokestatic java/lang/Boolean.booleanValue ()Z
      // 9c: aload 4
      // 9e: ifnonnull d0
      // a1: goto 52
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: aload 5
      // ad: checkcast org/rusherhack/client/impl/Module_6562B6
      // b0: getfield org/rusherhack/client/impl/Module_6562B6.Module_2B0DD0 Lorg/rusherhack/core/setting/BooleanSetting;
      // b3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b6: checkcast java/lang/Boolean
      // b9: invokestatic java/lang/Boolean.booleanValue ()Z
      // bc: goto d0
      // bf: aload 5
      // c1: checkcast org/rusherhack/client/impl/Module_6562B6
      // c4: getfield org/rusherhack/client/impl/Module_6562B6.Rusherhack$36 Lorg/rusherhack/core/setting/BooleanSetting;
      // c7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // ca: checkcast java/lang/Boolean
      // cd: invokestatic java/lang/Boolean.booleanValue ()Z
      // d0: istore 0
      // d1: iload 0
      // d2: ifeq e9
      // d5: aload 1
      // d6: bipush 3
      // d7: bipush 5
      // d8: iand
      // d9: dup
      // da: dup
      // db: pop2
      // dc: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // df: goto e9
      // e2: checkcast net/minecraft/class_151
      // e5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e8: athrow
      // e9: return
   }

   @Subscribe
   private void Θ(C_0257 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 3 >> 1;
         EventCancellable.setCancelled((3 >> 1 != 0));
      }
   }

   @Subscribe
   private void INamed$2(org.rusherhack.client.impl.events.game.render.C_0407 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 3 >> 1;
         EventCancellable.setCancelled((3 >> 1 != 0));
      }
   }

   @Subscribe
   private void Ќ(EventRenderEntity param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 0
      // 00a: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity.getEntity ()Lnet/minecraft/class_1297;
      // 00d: dup
      // 00e: astore 5
      // 010: instanceof net/minecraft/class_1533
      // 013: aload 4
      // 015: ifnull 0ec
      // 018: ifeq 0e7
      // 01b: goto 025
      // 01e: checkcast net/minecraft/class_151
      // 021: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 024: athrow
      // 025: aload 1
      // 026: checkcast org/rusherhack/client/impl/Module_6562B6
      // 029: getfield org/rusherhack/client/impl/Module_6562B6.Module_DC0F83 Lorg/rusherhack/core/setting/BooleanSetting;
      // 02c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: checkcast java/lang/Boolean
      // 032: invokestatic java/lang/Boolean.booleanValue ()Z
      // 035: aload 4
      // 037: ifnull 06b
      // 03a: goto 044
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ifeq 302
      // 047: goto 051
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: aload 1
      // 052: checkcast org/rusherhack/client/impl/Module_6562B6
      // 055: getfield org/rusherhack/client/impl/Module_6562B6.Rusherhack$15 Lorg/rusherhack/core/setting/BooleanSetting;
      // 058: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/Boolean
      // 05e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 061: goto 06b
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 4
      // 06d: ifnull 0d2
      // 070: ifeq 0a9
      // 073: goto 07d
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: checkcast org/rusherhack/client/impl/Module_6562B6
      // 081: getfield org/rusherhack/client/impl/Module_6562B6.C_01F9 Lorg/rusherhack/core/setting/BooleanSetting;
      // 084: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 087: checkcast java/lang/Boolean
      // 08a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 08d: aload 4
      // 08f: ifnull 0d2
      // 092: goto 09c
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: ifne 0d5
      // 09f: goto 0a9
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ac: invokestatic net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 0af: aload 5
      // 0b1: checkcast net/minecraft/class_1297
      // 0b4: invokestatic net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 0b7: aload 1
      // 0b8: checkcast org/rusherhack/client/impl/Module_6562B6
      // 0bb: getfield org/rusherhack/client/impl/Module_6562B6.Ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // 0be: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c1: checkcast java/lang/Float
      // 0c4: invokestatic java/lang/Float.floatValue ()F
      // 0c7: fcmpl
      // 0c8: goto 0d2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: iflt 302
      // 0d5: aload 0
      // 0d6: bipush 2
      // 0d7: bipush 3
      // 0d8: ixor
      // 0d9: dup
      // 0da: dup
      // 0db: pop2
      // 0dc: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0df: return
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: aload 5
      // 0e9: instanceof net/minecraft/class_1540
      // 0ec: aload 4
      // 0ee: ifnull 139
      // 0f1: ifne 11f
      // 0f4: goto 0fe
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: aload 5
      // 100: instanceof net/minecraft/class_1541
      // 103: aload 4
      // 105: ifnull 153
      // 108: goto 112
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: ifeq 14e
      // 115: goto 11f
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 1
      // 120: checkcast org/rusherhack/client/impl/Module_6562B6
      // 123: getfield org/rusherhack/client/impl/Module_6562B6.friendCommand Lorg/rusherhack/core/setting/BooleanSetting;
      // 126: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 129: checkcast java/lang/Boolean
      // 12c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 12f: goto 139
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: ifeq 302
      // 13c: aload 0
      // 13d: bipush 3
      // 13e: bipush 1
      // 13f: ishr
      // 140: dup
      // 141: dup
      // 142: pop2
      // 143: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 146: return
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: aload 5
      // 150: instanceof net/minecraft/class_1542
      // 153: aload 4
      // 155: ifnull 1a4
      // 158: ifeq 194
      // 15b: goto 165
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: aload 1
      // 166: checkcast org/rusherhack/client/impl/Module_6562B6
      // 169: getfield org/rusherhack/client/impl/Module_6562B6.Օ Lorg/rusherhack/core/setting/BooleanSetting;
      // 16c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16f: checkcast java/lang/Boolean
      // 172: invokestatic java/lang/Boolean.booleanValue ()Z
      // 175: ifeq 302
      // 178: goto 182
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: aload 0
      // 183: bipush 2
      // 184: bipush 3
      // 185: ixor
      // 186: dup
      // 187: dup
      // 188: pop2
      // 189: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 18c: return
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: aload 1
      // 195: checkcast org/rusherhack/client/impl/Module_6562B6
      // 198: getfield org/rusherhack/client/impl/Module_6562B6.C_0171 Lorg/rusherhack/core/setting/BooleanSetting;
      // 19b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19e: checkcast java/lang/Boolean
      // 1a1: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1a4: aload 4
      // 1a6: ifnull 224
      // 1a9: ifeq 21f
      // 1ac: goto 1b6
      // 1af: checkcast net/minecraft/class_151
      // 1b2: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b5: athrow
      // 1b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b9: checkcast net/minecraft/class_310
      // 1bc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bf: invokestatic net/minecraft/class_746.method_5854 ()Lnet/minecraft/class_1297;
      // 1c2: aload 4
      // 1c4: ifnull 221
      // 1c7: goto 1d1
      // 1ca: checkcast net/minecraft/class_151
      // 1cd: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d0: athrow
      // 1d1: ifnull 21f
      // 1d4: goto 1de
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: aload 0
      // 1df: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity.getEntity ()Lnet/minecraft/class_1297;
      // 1e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e5: checkcast net/minecraft/class_310
      // 1e8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1eb: invokestatic net/minecraft/class_746.method_5854 ()Lnet/minecraft/class_1297;
      // 1ee: invokestatic net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 1f1: aload 4
      // 1f3: ifnull 224
      // 1f6: goto 200
      // 1f9: checkcast net/minecraft/class_151
      // 1fc: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ff: athrow
      // 200: ifeq 21f
      // 203: goto 20d
      // 206: checkcast net/minecraft/class_151
      // 209: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20c: athrow
      // 20d: aload 0
      // 20e: bipush 3
      // 20f: bipush 1
      // 210: ishr
      // 211: dup
      // 212: dup
      // 213: pop2
      // 214: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 217: return
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 5
      // 221: instanceof net/minecraft/class_1531
      // 224: aload 4
      // 226: ifnull 275
      // 229: ifeq 265
      // 22c: goto 236
      // 22f: checkcast net/minecraft/class_151
      // 232: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 235: athrow
      // 236: aload 1
      // 237: checkcast org/rusherhack/client/impl/Module_6562B6
      // 23a: getfield org/rusherhack/client/impl/Module_6562B6.travelCommand Lorg/rusherhack/core/setting/BooleanSetting;
      // 23d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 240: checkcast java/lang/Boolean
      // 243: invokestatic java/lang/Boolean.booleanValue ()Z
      // 246: ifeq 302
      // 249: goto 253
      // 24c: checkcast net/minecraft/class_151
      // 24f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 252: athrow
      // 253: aload 0
      // 254: bipush 4
      // 255: bipush 5
      // 256: ixor
      // 257: dup
      // 258: dup
      // 259: pop2
      // 25a: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 25d: return
      // 25e: checkcast net/minecraft/class_151
      // 261: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 264: athrow
      // 265: aload 1
      // 266: checkcast org/rusherhack/client/impl/Module_6562B6
      // 269: getfield org/rusherhack/client/impl/Module_6562B6.RenderImpl8 Lorg/rusherhack/core/setting/BooleanSetting;
      // 26c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 26f: checkcast java/lang/Boolean
      // 272: invokestatic java/lang/Boolean.booleanValue ()Z
      // 275: aload 4
      // 277: ifnull 2ca
      // 27a: ifeq 2ba
      // 27d: goto 287
      // 280: checkcast net/minecraft/class_151
      // 283: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 286: athrow
      // 287: aload 5
      // 289: instanceof net/minecraft/class_1676
      // 28c: aload 4
      // 28e: ifnull 2ca
      // 291: goto 29b
      // 294: checkcast net/minecraft/class_151
      // 297: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29a: athrow
      // 29b: ifeq 2ba
      // 29e: goto 2a8
      // 2a1: checkcast net/minecraft/class_151
      // 2a4: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a7: athrow
      // 2a8: aload 0
      // 2a9: bipush 3
      // 2aa: bipush 5
      // 2ab: iand
      // 2ac: dup
      // 2ad: dup
      // 2ae: pop2
      // 2af: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 2b2: return
      // 2b3: checkcast net/minecraft/class_151
      // 2b6: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b9: athrow
      // 2ba: aload 1
      // 2bb: checkcast org/rusherhack/client/impl/Module_6562B6
      // 2be: getfield org/rusherhack/client/impl/Module_6562B6.ϲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2c1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c4: checkcast java/lang/Boolean
      // 2c7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2ca: aload 4
      // 2cc: ifnull 2eb
      // 2cf: ifeq 302
      // 2d2: goto 2dc
      // 2d5: checkcast net/minecraft/class_151
      // 2d8: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2db: athrow
      // 2dc: aload 5
      // 2de: instanceof net/minecraft/class_1303
      // 2e1: goto 2eb
      // 2e4: checkcast net/minecraft/class_151
      // 2e7: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ea: athrow
      // 2eb: ifeq 302
      // 2ee: aload 0
      // 2ef: bipush 4
      // 2f0: bipush 5
      // 2f1: ixor
      // 2f2: dup
      // 2f3: dup
      // 2f4: pop2
      // 2f5: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 2f8: goto 302
      // 2fb: checkcast net/minecraft/class_151
      // 2fe: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 301: athrow
      // 302: return
   }

   @Subscribe
   private void Module_EA4702(C_0473 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   @Subscribe
   private void Ҭ(org.rusherhack.client.impl.events.game.EventCancellableImpl16 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void Module_C1821F(EventRender2D var1) {
      String var4 = Ͱ.Շ();
      Module_6562B6 var12 = this;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      int var9 = var10002;
      var12.b = var9;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2561 var11 = IMixinGui.getOverlayMessageString();
         Boolean var13 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && (var4 == null || var11 != null)) {
            class_2561.getString();
            String.toLowerCase();
            if (!String.contains(ContextAction.$("\u001b\u0013\u001b\u0005\u0007\u001e[\u0016"))) {
               return;
            }
         }

         int var10007 = 5 >> 3;
         boolean var10009 = true;
         int var10 = var10007;
         class_329.method_1758((class_2561)null, (var10 != 0));
      }
   }

   @Subscribe
   private void C_00ED(EventRenderEntity$ItemFrameParts param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type [I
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
      // 00: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 03: astore 4
      // 05: aload 0
      // 06: aload 1
      // 07: astore 0
      // 08: astore 1
      // 09: aload 1
      // 0a: checkcast org/rusherhack/client/impl/Module_6562B6
      // 0d: getfield org/rusherhack/client/impl/Module_6562B6.Module_DC0F83 Lorg/rusherhack/core/setting/BooleanSetting;
      // 10: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13: checkcast java/lang/Boolean
      // 16: invokestatic java/lang/Boolean.booleanValue ()Z
      // 19: aload 4
      // 1b: ifnull 37
      // 1e: ifne 2c
      // 21: goto 2b
      // 24: checkcast net/minecraft/class_151
      // 27: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a: athrow
      // 2b: return
      // 2c: getstatic org/rusherhack/client/impl/Rusherhack$52.i [I
      // 2f: aload 0
      // 30: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity$ItemFrameParts.getPart ()Lorg/rusherhack/client/api/events/render/EventRenderEntity$ItemFrameParts$Part;
      // 33: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity$ItemFrameParts$Part.ordinal ()I
      // 36: iaload
      // 37: lookupswitch 75 2 1 25 2 55
      // 50: aload 0
      // 51: bipush 0
      // 52: ifne 51
      // 55: aload 1
      // 56: checkcast org/rusherhack/client/impl/Module_6562B6
      // 59: getfield org/rusherhack/client/impl/Module_6562B6.Rusherhack$15 Lorg/rusherhack/core/setting/BooleanSetting;
      // 5c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5f: checkcast java/lang/Boolean
      // 62: invokestatic java/lang/Boolean.booleanValue ()Z
      // 65: aload 4
      // 67: ifnull 52
      // 6a: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 6d: return
      // 6e: aload 0
      // 6f: aload 1
      // 70: checkcast org/rusherhack/client/impl/Module_6562B6
      // 73: getfield org/rusherhack/client/impl/Module_6562B6.C_01F9 Lorg/rusherhack/core/setting/BooleanSetting;
      // 76: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 79: checkcast java/lang/Boolean
      // 7c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 7f: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 82: return
   }

   public Module_6562B6() {
      super(
         ContextAction.$("g\u001e{\u0014G\u0015L\u0003"),
         ItemUtils.$("f\u0000S\u0004S\u001cB\u0001\u0016\u0000S\u001cR\u0017D\u001bX\u0015\u0016\u001dPRU\u0017D\u0006W\u001bXRB\u001a_\u001cQ\u0001"),
         ModuleCategory.RENDER
      );
      String var10052 = ItemUtils.$("y\u0004S\u0000Z\u0013O\u0001");
      int var10055 = 3 & 5;
      this.Rusherhack$36 = new BooleanSetting(var10052, true & true);
      String var10051 = ContextAction.$("3F\u0013K\u0018G\u0016");
      int var172 = 3 >> 2;
      boolean var10054 = true;
      this.C_045C = new BooleanSetting(var10051, Boolean.valueOf((var172 != 0)));
      String var10050 = ItemUtils.$(":C\u0000B\u0011W\u001f");
      int var170 = 3 >> 2;
      boolean var10053 = true;
      this.Rusherhack$47 = new BooleanSetting(var10050, Boolean.valueOf((var170 != 0)));
      String var10049 = ContextAction.$("3E\u0018G\u0015G\u0014Z\u0002");
      int var173 = 3 >> 1;
      this.TextHudElementImpl16 = new BooleanSetting(var10049, Boolean.valueOf((3 >> 1 != 0)));
      String var10048 = ItemUtils.$("b\u001dB\u0017[\"Y\u0002");
      int var171 = 3 >> 1;
      this.ColorSetting$8 = new BooleanSetting(var10048, Boolean.valueOf((3 >> 1 != 0)));
      this.ŏ = new NullSetting(ContextAction.$("|8"));
      String var10046 = ItemUtils.$("t\u0013U\u0019Q\u0000Y\u0007X\u0016");
      int var10047 = 5 >> 3;
      boolean var169 = true;
      this.BooleanSetting$11 = new BooleanSetting(var10046, Boolean.valueOf((var10047 != 0)));
      String var10045 = ContextAction.$("z\u0012F\u0003L\u0013F\u0010[\u0015");
      int var165 = 2 & 5;
      boolean var168 = true;
      this.ϴ = new BooleanSetting(var10045, Boolean.valueOf((var165 != 0)));
      String var10044 = ItemUtils.$("\"Y\u0006_\u001dX=@\u0017D\u001eW\u000b");
      var10047 = 3 >> 1;
      this.Ϸ = new BooleanSetting(var10044, Boolean.valueOf((3 >> 1 != 0)));
      String var10043 = ContextAction.$("!F\u0005@\u001eG8G\u0007L\u001f]\u001e[\b");
      int var162 = 3 >> 2;
      boolean var166 = true;
      this.ү = new BooleanSetting(var10043, Boolean.valueOf((var162 != 0)));
      String var10042 = ItemUtils.$("b\u001dW\u0001B<Y\u0006_\u0014_\u0011W\u0006_\u001dX\u0001");
      int var164 = 4 ^ 5;
      this.Module_2B0DD0 = new BooleanSetting(var10042, true ^ true);
      String var10041 = ContextAction.$("h\u0012]\u0018F\u001f}\u0014Q\u0005");
      int var163 = 5 >> 2;
      this.Ւ = new BooleanSetting(var10041, Boolean.valueOf((5 >> 2 != 0)));
      String var10040 = ItemUtils.$("y\u001cZ\u000b\u0004\u0010\u0004\u0006");
      int var161 = 3 >> 1;
      this.ArgImpl2 = new BooleanSetting(var10040, Boolean.valueOf((3 >> 1 != 0)));
      this.RusherhackImpl17 = new NullSetting(ContextAction.$("l\u001f]\u0018]\u0018L\u0002"));
      String var10038 = ItemUtils.$("<Y1Z\u0007E\u0006S\u0000");
      int var10039 = 3 ^ 3;
      boolean var159 = true;
      this.Ϧ = new BooleanSetting(var10038, Boolean.valueOf((var10039 != 0)));
      this.ӛ = new NumberSetting<>(ContextAction.$("#H\u001fN\u0014"), 3.0F, 1.0F, 10.0F);
      String var10036 = ItemUtils.$("=F\u0013U\u001bB\u000b");
      boolean var157 = true;
      Integer var10037 = 100;
      int var154 = 3 ^ 3;
      boolean var158 = true;
      Integer var155 = var154;
      boolean var160 = true;
      this.ˠ = new NumberSetting<>(var10036, var10037, var155, 255);
      String var10035 = ContextAction.$("0[\u001cF\u0003");
      int var151 = 2 & 5;
      boolean var156 = true;
      this.G = new BooleanSetting(var10035, Boolean.valueOf((var151 != 0)));
      String var10034 = ItemUtils.$("\u007f\u0006S\u001fp\u0000W\u001fS\u0001");
      int var149 = 3 >> 2;
      boolean var153 = true;
      this.Module_DC0F83 = new BooleanSetting(var10034, Boolean.valueOf((var149 != 0)));
      (new NumberSetting<Float>(
            ContextAction.$(">J\u0012E\u0004M\u0014m\u0018Z\u0005H\u001fJ\u0014"),
            ItemUtils.$(
               ";B\u0017[RP\u0000W\u001fS\u0001\u0016\u0014C\u0000B\u001aS\u0000\u0016\u0006^\u0013XRB\u001a_\u0001\u0016\u0016_\u0001B\u0013X\u0011SRA\u001bZ\u001e\u0016\u0010SR^\u001bR\u0016S\u001c"
            ),
            180.0F,
            0.0F,
            180.0F
         ))
         .Ƀ = NumberSetting.incremental(1.0);
      String var10033 = ContextAction.$("l\u001f]\u0018]\b");
      int var152 = 2 ^ 3;
      this.Rusherhack$15 = new BooleanSetting(var10033, true ^ true);
      String var10032 = ItemUtils.$("\u007f\u0006S\u001f");
      int var150 = 2 ^ 3;
      this.C_01F9 = new BooleanSetting(var10032, true ^ true);
      String var10031 = ContextAction.$("d\u0010Y5L\u0012F\u0003H\u0005@\u001eG\u0002");
      int var145 = 2 & 5;
      boolean var148 = true;
      this.Ġ = new BooleanSetting(var10031, Boolean.valueOf((var145 != 0)));
      String var10030 = ItemUtils.$("4W\u001eZ\u001bX\u0015t\u001eY\u0011]\u0001");
      int var143 = 3 & 4;
      boolean var147 = true;
      this.friendCommand = new BooleanSetting(var10030, Boolean.valueOf((var143 != 0)));
      String var10029 = ContextAction.$("8]\u0014D\u0002");
      int var141 = 2 & 5;
      boolean var146 = true;
      this.Օ = new BooleanSetting(var10029, Boolean.valueOf((var141 != 0)));
      String var10028 = ItemUtils.$("d\u001bR\u001bX\u0015s\u001cB\u001bB\u000b");
      int var139 = 2 & 5;
      boolean var144 = true;
      this.C_0171 = new BooleanSetting(var10028, Boolean.valueOf((var139 != 0)));
      String var10027 = ContextAction.$("0[\u001cF\u0003z\u0005H\u001fM\u0002");
      int var137 = 2 & 5;
      boolean var142 = true;
      this.travelCommand = new BooleanSetting(var10027, Boolean.valueOf((var137 != 0)));
      String var10026 = ItemUtils.$("\"D\u001d\\\u0017U\u0006_\u001eS\u0001");
      int var136 = 3 ^ 3;
      boolean var140 = true;
      this.RenderImpl8 = new BooleanSetting(var10026, Boolean.valueOf((var136 != 0)));
      String var10025 = ContextAction.$("q!");
      int var134 = 5 >> 3;
      boolean var138 = true;
      this.ϲ = new BooleanSetting(var10025, Boolean.valueOf((var134 != 0)));
      this.Ʒ = new NullSetting(ItemUtils.$("%Y\u0000Z\u0016"));
      String var10023 = ContextAction.$("&L\u0010]\u0019L\u0003");
      int var135 = 4 ^ 5;
      this.Ǒ = new BooleanSetting(var10023, true ^ true);
      String var10022 = ItemUtils.$("s\u001cR4Z\u0013E\u001aS\u0001");
      int var133 = 5 >> 2;
      this.C_03F3 = new BooleanSetting(var10022, Boolean.valueOf((5 >> 2 != 0)));
      String var10021 = ContextAction.$("7F\u0016");
      int var129 = 3 ^ 3;
      boolean var10024 = true;
      this.ϖ = new BooleanSetting(var10021, Boolean.valueOf((var129 != 0)));
      String var10020 = ItemUtils.$("1W\u0004S1C\u001eZ\u001bX\u0015");
      int var125 = 3 >> 2;
      boolean var132 = true;
      this.Ι = new BooleanSetting(var10020, Boolean.valueOf((var125 != 0)));
      String var10019 = ContextAction.$("3L\u0010J\u001eG3L\u0010D\u0002");
      int var122 = 3 & 4;
      boolean var130 = true;
      this.Rusherhack$135 = new BooleanSetting(var10019, Boolean.valueOf((var122 != 0)));
      String var10018 = ItemUtils.$("t\u001eY\u0011]7X\u0006_\u0006O>_\u001f_\u0006");
      int var118 = 5 >> 3;
      boolean var126 = true;
      this.Render$17 = new BooleanSetting(var10018, Boolean.valueOf((var118 != 0)));
      String var10017 = ContextAction.$("=@\u001c@\u0005");
      boolean var123 = true;
      Integer var114 = 1000;
      int var119 = 3 >> 2;
      boolean var127 = true;
      Integer var120 = var119;
      boolean var131 = true;
      this.ŋ = new NumberSetting<>(var10017, var114, var120, 5000);
      String var10016 = ItemUtils.$(" W\u001cQ\u0017");
      boolean var121 = true;
      Integer var113 = 256;
      int var115 = 3 >> 2;
      boolean var124 = true;
      Integer var116 = var115;
      boolean var128 = true;
      this.â = new NumberSetting<>(var10016, var113, var116, 256);
      String var10015 = ContextAction.$("z\u0018N\u001f}\u0014Q\u0005");
      int var111 = 3 >> 2;
      boolean var117 = true;
      this.findstrongholdCommand = new BooleanSetting(var10015, Boolean.valueOf((var111 != 0)));
      this.Ռ = new NullSetting(ItemUtils.$("\"W\u0000B\u001bU\u001eS\u0001"));
      String var10013 = ContextAction.$("7@\u0003L\u0006F\u0003B\u0002");
      int var112 = 3 >> 1;
      this.ListHudElement$ListItem$3 = new BooleanSetting(var10013, Boolean.valueOf((3 >> 1 != 0)));
      String var10012 = ItemUtils.$("t\u0013D\u0000_\u0017D\u0001");
      int var102 = 2 & 5;
      boolean var110 = true;
      this.Ҋ = new BooleanSetting(var10012, Boolean.valueOf((var102 != 0)));
      String var10011 = ContextAction.$("l\tY\u001dF\u0002@\u001eG\u0002");
      int var93 = 3 ^ 3;
      int var10014 = 1;
      this.ժ = new BooleanSetting(var10011, Boolean.valueOf((var93 != 0)));
      String var10010 = ItemUtils.$("t\u001eY\u0011]0D\u0017W\u0019");
      int var86 = 3 >> 2;
      boolean var103 = true;
      this.Ѝ = new BooleanSetting(var10010, Boolean.valueOf((var86 != 0)));
      String var10009 = ContextAction.$("l\u0010]\u0018G\u0016");
      int var70 = 3 >> 2;
      boolean var94 = true;
      this.Ū = new BooleanSetting(var10009, Boolean.valueOf((var70 != 0)));
      String var10008 = ItemUtils.$("1D\u001bB\u001bU\u0013Z\u0001");
      int var57 = 2 & 5;
      boolean var87 = true;
      this.Р = new BooleanSetting(var10008, Boolean.valueOf((var57 != 0)));
      String var10007 = ContextAction.$("!F\u0005@\u001eG4O\u0017L\u0012]\u0002");
      int var37 = 3 ^ 3;
      boolean var71 = true;
      this.ҩ = new BooleanSetting(var10007, Boolean.valueOf((var37 != 0)));
      String var10006 = ItemUtils.$("&Y\u0006S\u001ff\u001dF\u0001");
      int var31 = 2 & 5;
      boolean var58 = true;
      this.Rusherhack$106 = new BooleanSetting(var10006, Boolean.valueOf((var31 != 0)));
      String var10005 = ContextAction.$("\"Y\u0003@\u001f]\u0018G\u0016");
      int var17 = 3 >> 2;
      boolean var38 = true;
      this.C_018A = new BooleanSetting(var10005, Boolean.valueOf((var17 != 0)));
      String var10004 = ItemUtils.$("4W\u001eZ\u001bX\u0015z\u0017W\u0004S\u0001");
      int var15 = 3 ^ 3;
      boolean var32 = true;
      this.Վ = new BooleanSetting(var10004, Boolean.valueOf((var15 != 0)));
      int var9 = 3 ^ 3;
      boolean var18 = true;
      int var8 = var9;
      this.b = var8;
      Module_DDD435 = this;
      boolean var10 = true;
      Setting[] var10002 = new Setting[5];
      boolean var11 = true;
      int var12 = 3 >> 2;
      boolean var19 = true;
      var10002[var12] = this.Rusherhack$36;
      int var20 = 3 >> 1;
      var10002[3 >> 1] = this.C_045C;
      boolean var21 = true;
      var10002[2] = this.Rusherhack$47;
      boolean var22 = true;
      var10002[3] = this.TextHudElementImpl16;
      boolean var23 = true;
      var10002[4] = this.ColorSetting$8;
      Setting.addSubSettings(var10002);
      Ͱ.Շ();
      NullSetting var10003 = this.ŏ;
      boolean var24 = true;
      Setting[] var13 = new Setting[6];
      boolean var25 = true;
      int var26 = 3 & 4;
      boolean var39 = true;
      var13[var26] = this.BooleanSetting$11;
      int var40 = 4 ^ 5;
      var13[4 ^ 5] = this.ϴ;
      boolean var41 = true;
      var13[2] = this.Ϸ;
      boolean var42 = true;
      var13[3] = this.ү;
      boolean var43 = true;
      var13[4] = this.Module_2B0DD0;
      boolean var44 = true;
      var13[5] = this.Ւ;
      Setting.addSubSettings(var13);
      NullSetting var3 = var10003;
      boolean var27 = true;
      Setting[] var14 = new Setting[8];
      boolean var28 = true;
      int var29 = 5 >> 3;
      boolean var45 = true;
      var14[var29] = this.G;
      int var46 = 4 ^ 5;
      var14[4 ^ 5] = this.Module_DC0F83;
      boolean var47 = true;
      var14[2] = this.friendCommand;
      boolean var48 = true;
      var14[3] = this.Օ;
      boolean var49 = true;
      var14[4] = this.C_0171;
      boolean var50 = true;
      var14[5] = this.travelCommand;
      boolean var51 = true;
      var14[6] = this.RenderImpl8;
      boolean var52 = true;
      var14[7] = this.ϲ;
      Setting.addSubSettings(var14);
      boolean var33 = true;
      Setting[] var16 = new Setting[7];
      boolean var34 = true;
      int var35 = 5 >> 3;
      boolean var59 = true;
      var16[var35] = this.Ǒ;
      int var60 = 3 & 5;
      var16[3 & 5] = this.C_03F3;
      boolean var61 = true;
      var16[2] = this.ϖ;
      boolean var62 = true;
      var16[3] = this.Rusherhack$135;
      boolean var63 = true;
      var16[4] = this.Ι;
      boolean var64 = true;
      var16[5] = this.Render$17;
      boolean var65 = true;
      var16[6] = this.findstrongholdCommand;
      Setting.addSubSettings(var16);
      boolean var53 = true;
      Setting[] var30 = new Setting[10];
      boolean var54 = true;
      int var55 = 5 >> 3;
      boolean var72 = true;
      var30[var55] = this.ListHudElement$ListItem$3;
      int var73 = 2 ^ 3;
      var30[2 ^ 3] = this.Ҋ;
      boolean var74 = true;
      var30[2] = this.ժ;
      boolean var75 = true;
      var30[3] = this.Ѝ;
      boolean var76 = true;
      var30[4] = this.Ū;
      boolean var77 = true;
      var30[5] = this.Р;
      boolean var78 = true;
      var30[6] = this.ҩ;
      boolean var79 = true;
      var30[7] = this.Rusherhack$106;
      boolean var80 = true;
      var30[8] = this.C_018A;
      boolean var81 = true;
      var30[9] = this.Վ;
      Setting.addSubSettings(var30);
      boolean var66 = true;
      Setting[] var36 = new Setting[2];
      boolean var67 = true;
      int var68 = 2 & 5;
      boolean var88 = true;
      var36[var68] = this.ŋ;
      int var89 = 3 >> 1;
      var36[3 >> 1] = this.â;
      Setting.addSubSettings(var36);
      boolean var82 = true;
      Setting[] var56 = new Setting[4];
      boolean var83 = true;
      int var84 = 3 >> 2;
      boolean var95 = true;
      var56[var84] = this.Ƀ;
      int var96 = 2 ^ 3;
      var56[2 ^ 3] = this.Rusherhack$15;
      boolean var97 = true;
      var56[2] = this.C_01F9;
      boolean var98 = true;
      var56[3] = this.Ġ;
      Setting.addSubSettings(var56);
      int var90 = 5 >> 2;
      Setting[] var69 = new Setting[5 >> 2];
      boolean var91 = true;
      int var92 = 5 >> 3;
      boolean var104 = true;
      var69[var92] = this.ArgImpl2;
      Setting.addSubSettings(var69);
      boolean var99 = true;
      Setting[] var85 = new Setting[5];
      boolean var100 = true;
      int var101 = 3 ^ 3;
      var10014 = true;
      var85[var101] = this.ListView$2;
      var10014 = 3 & 5;
      var85[3 & 5] = this.ŏ;
      boolean var107 = true;
      var85[2] = this.RusherhackImpl17;
      var107 = true;
      var85[3] = this.Ʒ;
      var107 = true;
      var85[4] = this.Ռ;
      Module.registerSettings(var85);
      if (var3 == null) {
         Setting.Ǭ(false);
      }
   }

   @Subscribe
   private void Module_2DCCF9(EventRenderFog var1) {
      String var4 = Ͱ.Շ();
      EventRenderFog var5 = var1;
      Boolean var10001 = (Boolean)Setting.getValue();
      EventRenderFog var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var5;
         EventRenderFog.u();
         class_4596.equals(class_4596.field_60102);
      }

      if (var10002 != false) {
         float var10003 = 1000000.0F;
         EventRenderFog.Module_5F6448(-1.0F);
         EventRenderFog.Rusherhack$152((float)var5);
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void Ѕ(EventRenderBlockEntity var1) {
      String var4 = Ͱ.Շ();
      EventRenderBlockEntity var10 = var1;
      Module_6562B6 var11 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      EventRenderBlockEntity var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var10;
         EventRenderBlockEntity.isWorldRender();
      }

      if (var10002 != false) {
         if ((Integer)Setting.getValue() < Integer.intValue()) {
            class_746.method_73189();
            EventRenderBlockEntity.getBlockEntity();
            class_243.method_1022(class_243.method_24953(class_2586.method_11016()));
            if (!((Integer)Setting.getValue() > Integer.intValue())) {
               int var10014 = 5 >> 2;
               int var9 = var11.b + (5 >> 2);
               var11.b = var9;
               return;
            }
         }

         int var10007 = 4 ^ 5;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   public void Render$21(CallbackInfo var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         CallbackInfo.cancel();
      }
   }

   @Subscribe
   private void ď(EventRenderScreen$Background var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 3 & 5;
         EventCancellable.setCancelled(true & true);
      }
   }

   @Subscribe
   private void C_04EB(org.rusherhack.client.impl.events.game.render.C_016D var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }
   }

   public void JsonConfigurationImpl(CallbackInfoReturnable<Iterable<class_20>> var1) {
      String var4 = Ͱ.Շ();
      Module_6562B6 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var5.Ġ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         CallbackInfoReturnable.setReturnValue(List.of());
      }
   }

   @Subscribe
   private void Ӄ(EventUpdate var1) {
      String var4 = Ͱ.Շ();
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (!var10002) {
            return;
         }

         class_746.method_6016(class_1294.field_5916);
      }

      class_746.method_6016(class_1294.field_5919);
      class_746.method_6016(class_1294.field_38092);
   }

   @Subscribe
   private void Ð(org.rusherhack.client.impl.events.game.render.Render$27 var1) {
      org.rusherhack.client.impl.events.game.render.Render$27 var17 = var1;
      Module_6562B6 var18 = this;
      Ͱ.Շ();
      class_2394 var5 = org.rusherhack.client.impl.events.game.render.Render$27.Ӗ();
      class_703 var6 = org.rusherhack.client.impl.events.game.render.Render$27.ƚ();
      org.rusherhack.client.impl.events.game.render.Render$27 var4 = var17;
      class_2394 var10002 = var5;
      if (var4 != null) {
         if (var5 == null) {
            class_703 var20 = var6;
            if (var4 != null) {
               if (var6 == null) {
                  return;
               }

               var20 = var6;
            }

            label312: {
               label327: {
                  var21 = var20 instanceof class_678;
                  if (var4 != null) {
                     if (var21 == false) {
                        var21 = var6 instanceof class_681;
                        if (var4 == null) {
                           break label312;
                        }

                        if (var21 == false) {
                           break label327;
                        }
                     }

                     var21 = var18.ListHudElement$ListItem$3;
                     Boolean var22 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var4 == null) {
                     break label312;
                  }

                  if (var21 != false) {
                     int var39 = 5 >> 2;
                     EventCancellable.setCancelled((5 >> 2 != 0));
                     return;
                  }
               }

               var21 = var6 instanceof class_6734;
            }

            label298:
            if (var4 != null) {
               if (var21 != false) {
                  var21 = var18.Ҋ;
                  Boolean var23 = (Boolean)Setting.getValue();
                  boolean var31 = Boolean.booleanValue();
                  if (var4 == null) {
                     break label298;
                  }

                  if (var31) {
                     int var44 = 3 & 5;
                     EventCancellable.setCancelled(true & true);
                     return;
                  }
               }

               var21 = var6 instanceof class_711;
            }

            label290:
            if (var4 != null) {
               if (var21 != false) {
                  var21 = var18.ҩ;
                  Boolean var24 = (Boolean)Setting.getValue();
                  boolean var32 = Boolean.booleanValue();
                  if (var4 == null) {
                     break label290;
                  }

                  if (var32) {
                     int var45 = 3 & 5;
                     EventCancellable.setCancelled(true & true);
                     return;
                  }
               }

               var21 = var6 instanceof class_8253;
            }

            label282:
            if (var4 != null) {
               if (var21 != false) {
                  var21 = var18.Վ;
                  Boolean var25 = (Boolean)Setting.getValue();
                  boolean var33 = Boolean.booleanValue();
                  if (var4 == null) {
                     break label282;
                  }

                  if (var33) {
                     int var46 = 4 ^ 5;
                     EventCancellable.setCancelled(true ^ true);
                     return;
                  }
               }

               var21 = var6 instanceof class_727;
            }

            if (var4 != null) {
               if (var21 == false) {
                  return;
               }

               var21 = var18.URLConnection;
               double var49;
               int var26 = (var49 = var17 - org.rusherhack.client.impl.events.game.render.Render$27.Ҹ() - 0.0) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
            }

            label270: {
               label269:
               if (var4 != null) {
                  if (var21 != false) {
                     var21 = var18.C_03B0;
                     double var50;
                     int var27 = (var50 = var17 - org.rusherhack.client.impl.events.game.render.Render$27.c() - 0.0) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
                     if (var4 == null) {
                        break label269;
                     }

                     if (var27) {
                        double var51;
                        int var34 = (var51 = var17 - org.rusherhack.client.impl.events.game.render.Render$27.Rusherhack$138() - 0.0) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                        if (var4 == null) {
                           break label269;
                        }

                        if (var34) {
                           int var43 = 3 >> 1;
                           break label270;
                        }
                     }
                  }

                  var21 = false;
               }

               boolean var35 = true;
            }

            boolean var40;
            label257: {
               label340: {
                  BooleanSetting var19 = var21;
                  BooleanSetting var28 = var19;
                  if (var4 != null) {
                     if (var19 != false) {
                        Boolean var36 = (Boolean)Setting.getValue();
                        var40 = Boolean.booleanValue();
                        if (var4 == null) {
                           break label257;
                        }

                        if (var40) {
                           break label340;
                        }
                     }

                     var28 = var19;
                  }

                  label253:
                  if (var4 != null) {
                     if (var28 == false) {
                        Boolean var37 = (Boolean)Setting.getValue();
                        var40 = Boolean.booleanValue();
                        if (var4 == null) {
                           break label253;
                        }

                        if (var40) {
                           break label340;
                        }
                     }

                     boolean var29 = false;
                  }

                  var40 = true;
                  break label257;
               }

               var40 = true;
               boolean var47 = true;
            }

            EventCancellable.setCancelled(var40);
            return;
         }

         var10002 = var5;
      }

      Object var10003;
      label237: {
         label236: {
            label235:
            if (var4 != null) {
               if (var10002 != class_2398.field_11248) {
                  if (var4 == null) {
                     break label235;
                  }

                  if (var5 != class_2398.field_11203) {
                     var10003 = var4;
                     if (var4 == null) {
                        break label237;
                     }

                     if (var5 != class_2398.field_17909) {
                        break label236;
                     }
                  }
               }

               Setting.getValue();
            }

            if (Boolean.booleanValue()) {
               int var42 = 3 >> 1;
               EventCancellable.setCancelled((3 >> 1 != 0));
               return;
            }
         }

         var10003 = var5;
      }

      Object var10005;
      label222: {
         label221: {
            label333: {
               class_2396 var10004 = class_2398.field_11205;
               var10005 = var4;
               if (var4 != null) {
                  if (var10003 == class_2398.field_11205) {
                     Boolean var30 = (Boolean)Setting.getValue();
                     var10005 = Boolean.booleanValue();
                     if (var10005 != 0) {
                        int var48 = 5 >> 2;
                        EventCancellable.setCancelled((5 >> 2 != 0));
                        return;
                     }
                  }

                  var10003 = var5;
                  if (var4 == null) {
                     break label333;
                  }

                  var10004 = class_2398.field_11226;
               }

               if (var10003 != var10004) {
                  if (var4 == null) {
                     break label222;
                  }

                  if (!(var5 instanceof class_9381)) {
                     break label221;
                  }
               }

               Setting.getValue();
            }

            if (Boolean.booleanValue()) {
               int var10008 = 2 ^ 3;
               EventCancellable.setCancelled(true ^ true);
               return;
            }
         }

         var10005 = var5;
      }

      label206: {
         if (var4 != null) {
            if (var10005 == class_2398.field_11220) {
               var10005 = var18.Rusherhack$106;
               Boolean var10006 = (Boolean)Setting.getValue();
               boolean var10007 = Boolean.booleanValue();
               if (var4 == null) {
                  break label206;
               }

               if (var10007) {
                  int var10010 = 4 ^ 5;
                  EventCancellable.setCancelled(true ^ true);
                  return;
               }
            }

            var10005 = var5;
         }

         var10005 = var10005 instanceof class_2388;
      }

      if (var10005 != false) {
         double var11 = org.rusherhack.client.impl.events.game.render.Render$27.Ҹ();
         ((Module_6562B6)var17).URLConnection = var11;
         double var13 = org.rusherhack.client.impl.events.game.render.Render$27.c();
         var18.C_03B0 = var13;
         double var15 = org.rusherhack.client.impl.events.game.render.Render$27.Rusherhack$138();
         ((Module_6562B6)var17).C_02A1 = var15;
      }
   }

   @Subscribe
   private void Rusherhack$53(org.rusherhack.client.impl.events.game.render.C_0531 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10005 = 4 ^ 5;
         EventCancellable.setCancelled(true ^ true);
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
