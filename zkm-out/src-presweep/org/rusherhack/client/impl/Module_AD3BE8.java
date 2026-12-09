package org.rusherhack.client.impl;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_259;
import net.minecraft.class_2596;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_5329;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_AD3BE8 extends ToggleableModule {
   private final Timer Ӫ;
   private final EnumSetting<C_00AA> Module_A04050 = new EnumSetting<>(Scrollbar.$("\u0003S*Y"), C_00AA.PEARL);
   private boolean C_0584;
   private final NumberSetting<Float> ґ = NumberSetting.setVisibility(() -> {
      if (Setting.getValue() != C_00AA.PEARL) {
         int var1x = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10003x = true;
         return false;
      }
   });
   private boolean Rusherhack$130;
   private final BindSetting shutdownCommand = BindSetting.setVisibility(() -> {
      if (Setting.getValue() == C_00AA.PEARL) {
         int var1x = 3 & 5;
         return true & true;
      } else {
         boolean var10003x = true;
         return false;
      }
   });
   private static final Map e = new HashMap(13);

   @Subscribe
   private void Ԅ(EventMove$Mount var1) {
      int var4 = AutoEat.Rusherhack$107();
      EventMove$Mount var11 = var1;
      if (var4 == 0 || Setting.getValue() == C_00AA.SAND) {
         if (var4 != 0) {
            EventMove$Mount.getEntity();
            class_1297 var10004 = EventMove$Mount.getEntity();
            class_238 var9 = class_1297.method_5829();
            ɸ(var10004, var9);
            if (SortedSet.isEmpty()) {
               return;
            }

            class_1297 var10006 = EventMove$Mount.getEntity();
            int var10 = 5 >> 2;
            var10006.field_5960 = (var10 != 0);
         }

         RusherhackImpl21(var11);
      }
   }

   public Module_AD3BE8() {
      super(Scrollbar.$("l&]=Y"), WindowViewHandlerBase.$("I\u0001x\u001a|Im\u0001k\u0006l\u000eqI{\u0005v\nr\u001a"), ModuleCategory.PLAYER);
      this.Ӫ = new Timer();
      int var10005 = 1;
      Setting[] var10003 = new Setting[3];
      var10005 = true;
      var10005 = 3 >> 2;
      int var10007 = 1;
      var10003[var10005] = this.Module_A04050;
      var10007 = 2 ^ 3;
      var10003[2 ^ 3] = this.ґ;
      boolean var4 = true;
      var10003[2] = this.shutdownCommand;
      Module.registerSettings(var10003);
   }

   @Subscribe
   private void Ǝ(EventMove var1) {
      int var4 = AutoEat.Ō();
      EventMove var11 = var1;
      if (var4 != 0 || Setting.getValue() == C_00AA.SAND) {
         if (var4 == 0) {
            class_746 var10002 = Globals.mc.field_1724;
            class_238 var9 = class_746.method_5829();
            ɸ(var10002, var9);
            if (SortedSet.isEmpty()) {
               return;
            }

            int var10 = 3 & 5;
            Globals.mc.field_1724.field_5960 = (var10 != 0);
         }

         RusherhackImpl21(var11);
      }
   }

   @Subscribe(stage = Stage.ALL, priority = -997)
   private void Ӹ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lorg/rusherhack/core/event/stage/Stage;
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
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/Module_AD3BE8
      // 00d: getfield org/rusherhack/client/impl/Module_AD3BE8.Module_A04050 Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: getstatic org/rusherhack/client/impl/C_00AA.PEARL Lorg/rusherhack/client/impl/C_00AA;
      // 016: if_acmpne 032
      // 019: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01c: checkcast net/minecraft/class_310
      // 01f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 022: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 025: ifnull 03a
      // 028: goto 032
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: return
      // 033: checkcast net/minecraft/class_151
      // 036: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 039: athrow
      // 03a: aload 1
      // 03b: checkcast org/rusherhack/client/impl/Module_AD3BE8
      // 03e: getfield org/rusherhack/client/impl/Module_AD3BE8.Rusherhack$130 Z
      // 041: iload 4
      // 043: ifeq 071
      // 046: ifne 054
      // 049: goto 053
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: return
      // 054: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_AD3BE8.lambda$onPlayerUpdate$2 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 059: bipush 1
      // 05a: dup
      // 05b: pop2
      // 05c: bipush 3
      // 05d: bipush 5
      // 05e: iand
      // 05f: dup
      // 060: dup_x1
      // 061: dup
      // 062: pop2
      // 063: istore 13
      // 065: istore 14
      // 067: checkcast java/util/function/Predicate
      // 06a: iload 14
      // 06c: iload 13
      // 06e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 071: dup
      // 072: istore 8
      // 074: bipush -1
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: iload 4
      // 07a: ifeq 096
      // 07d: if_icmpne 0c0
      // 080: goto 08a
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: bipush 3
      // 08b: bipush 4
      // 08c: goto 096
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: iand
      // 097: aload 1
      // 098: dup_x1
      // 099: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 09c: ldc_w "e!InT/J+\u001c SnY X+NnL+]<P=\u001d"
      // 09f: checkcast java/lang/String
      // 0a2: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0a5: astore 15
      // 0a7: checkcast org/rusherhack/core/notification/NotificationType
      // 0aa: aload 15
      // 0ac: checkcast java/lang/String
      // 0af: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 0b2: bipush 1
      // 0b3: dup
      // 0b4: pop2
      // 0b5: istore 16
      // 0b7: checkcast org/rusherhack/client/impl/Module_AD3BE8
      // 0ba: iload 16
      // 0bc: putfield org/rusherhack/client/impl/Module_AD3BE8.Rusherhack$130 Z
      // 0bf: return
      // 0c0: aload 1
      // 0c1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c4: checkcast net/minecraft/class_310
      // 0c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cd: checkcast net/minecraft/class_310
      // 0d0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d3: invokestatic net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 0d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d9: checkcast net/minecraft/class_310
      // 0dc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0df: invokestatic net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 0e2: checkcast net/minecraft/class_238
      // 0e5: getfield net/minecraft/class_238.field_1322 D
      // 0e8: dconst_1
      // 0e9: dadd
      // 0ea: invokestatic net/minecraft/class_238.method_35578 (D)Lnet/minecraft/class_238;
      // 0ed: ldc2_w -0.1
      // 0f0: ldc2_w 0.5
      // 0f3: dup2_x2
      // 0f4: invokestatic net/minecraft/class_238.method_1009 (DDD)Lnet/minecraft/class_238;
      // 0f7: astore 17
      // 0f9: checkcast net/minecraft/class_1297
      // 0fc: aload 17
      // 0fe: checkcast net/minecraft/class_238
      // 101: invokestatic org/rusherhack/client/impl/Module_AD3BE8.ɸ (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Ljava/util/SortedSet;
      // 104: dup
      // 105: astore 6
      // 107: iload 4
      // 109: ifeq 154
      // 10c: invokestatic java/util/SortedSet.isEmpty ()Z
      // 10f: ifeq 14f
      // 112: goto 11c
      // 115: checkcast net/minecraft/class_151
      // 118: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11b: athrow
      // 11c: bipush 5
      // 11d: bipush 3
      // 11e: ishr
      // 11f: aload 1
      // 120: dup_x1
      // 121: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 124: ldc_w "0v\u001c9\bk\f9\u0007v\u001d9\u001am\bw\rp\u0007~Ix\u000ex\u0000w\u001amIxI{\u0005v\nrH"
      // 127: checkcast java/lang/String
      // 12a: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12d: astore 18
      // 12f: checkcast org/rusherhack/core/notification/NotificationType
      // 132: aload 18
      // 134: checkcast java/lang/String
      // 137: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: istore 19
      // 13f: checkcast org/rusherhack/client/impl/Module_AD3BE8
      // 142: iload 19
      // 144: putfield org/rusherhack/client/impl/Module_AD3BE8.Rusherhack$130 Z
      // 147: return
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: aload 6
      // 151: invokestatic java/util/SortedSet.first ()Ljava/lang/Object;
      // 154: checkcast net/minecraft/class_2338
      // 157: astore 6
      // 159: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 15c: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 15f: astore 7
      // 161: getstatic org/rusherhack/client/impl/Ǵ.ҫ [I
      // 164: aload 0
      // 165: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 168: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 16b: iaload
      // 16c: lookupswitch 457 2 1 28 2 195
      // 188: aload 6
      // 18a: goto 194
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: bipush 0
      // 195: ifne 22c
      // 198: invokestatic net/minecraft/class_2338.method_46558 ()Lnet/minecraft/class_243;
      // 19b: checkcast net/minecraft/class_243
      // 19e: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;)[F
      // 1a1: astore 0
      // 1a2: ldc_w 90.0
      // 1a5: dup
      // 1a6: fstore 5
      // 1a8: aload 0
      // 1a9: bipush 3
      // 1aa: bipush 1
      // 1ab: ishr
      // 1ac: dup
      // 1ad: dup
      // 1ae: pop2
      // 1af: faload
      // 1b0: fcmpl
      // 1b1: ifle 215
      // 1b4: aload 7
      // 1b6: iload 4
      // 1b8: ifeq 218
      // 1bb: goto 1c5
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: aload 6
      // 1c7: aload 0
      // 1c8: bipush 3
      // 1c9: bipush 4
      // 1ca: iand
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: faload
      // 1cf: fload 5
      // 1d1: fstore 20
      // 1d3: astore 21
      // 1d5: checkcast net/minecraft/class_2338
      // 1d8: aload 21
      // 1da: fload 20
      // 1dc: invokestatic org/rusherhack/client/impl/RotationManagerImpl.Module_CC6D98 (Lnet/minecraft/class_2338;FF)Lnet/minecraft/class_3965;
      // 1df: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 1e2: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 1e5: if_acmpeq 20b
      // 1e8: goto 1f2
      // 1eb: checkcast net/minecraft/class_151
      // 1ee: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f1: athrow
      // 1f2: aload 0
      // 1f3: bipush 4
      // 1f4: bipush 5
      // 1f5: ixor
      // 1f6: dup
      // 1f7: dup
      // 1f8: pop2
      // 1f9: fload 5
      // 1fb: fastore
      // 1fc: iload 4
      // 1fe: ifne 215
      // 201: goto 20b
      // 204: checkcast net/minecraft/class_151
      // 207: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20a: athrow
      // 20b: fload 5
      // 20d: fconst_1
      // 20e: fsub
      // 20f: dup
      // 210: fstore 5
      // 212: goto 1a8
      // 215: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 218: aload 0
      // 219: bipush 3
      // 21a: bipush 3
      // 21b: ixor
      // 21c: bipush 1
      // 21d: dup
      // 21e: pop2
      // 21f: faload
      // 220: aload 0
      // 221: bipush 2
      // 222: bipush 3
      // 223: ixor
      // 224: dup
      // 225: dup
      // 226: pop2
      // 227: faload
      // 228: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (FF)V
      // 22b: return
      // 22c: goto 194
      // 22f: aload 7
      // 231: aload 6
      // 233: checkcast net/minecraft/class_2338
      // 236: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;)Z
      // 239: iload 4
      // 23b: ifeq 24e
      // 23e: ifne 24c
      // 241: goto 24b
      // 244: checkcast net/minecraft/class_151
      // 247: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24a: athrow
      // 24b: return
      // 24c: iload 8
      // 24e: bipush 45
      // 250: bipush 1
      // 251: dup
      // 252: pop2
      // 253: if_icmpge 263
      // 256: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 259: goto 266
      // 25c: checkcast net/minecraft/class_151
      // 25f: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 262: athrow
      // 263: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 266: astore 0
      // 267: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 26a: istore 5
      // 26c: iload 8
      // 26e: bipush 36
      // 270: bipush 1
      // 271: dup
      // 272: pop2
      // 273: iload 4
      // 275: ifeq 293
      // 278: if_icmpge 29b
      // 27b: goto 285
      // 27e: checkcast net/minecraft/class_151
      // 281: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 284: athrow
      // 285: iload 8
      // 287: iload 5
      // 289: goto 293
      // 28c: checkcast net/minecraft/class_151
      // 28f: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 292: athrow
      // 293: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 296: iload 4
      // 298: ifne 2c1
      // 29b: aload 0
      // 29c: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 29f: if_acmpne 2c1
      // 2a2: goto 2ac
      // 2a5: checkcast net/minecraft/class_151
      // 2a8: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ab: athrow
      // 2ac: iload 8
      // 2ae: bipush 36
      // 2b0: bipush 1
      // 2b1: dup
      // 2b2: pop2
      // 2b3: isub
      // 2b4: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 2b7: goto 2c1
      // 2ba: checkcast net/minecraft/class_151
      // 2bd: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c0: athrow
      // 2c1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c4: checkcast net/minecraft/class_310
      // 2c7: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 2ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cd: checkcast net/minecraft/class_310
      // 2d0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d3: aload 0
      // 2d4: astore 22
      // 2d6: checkcast net/minecraft/class_1657
      // 2d9: aload 22
      // 2db: checkcast net/minecraft/class_1268
      // 2de: invokestatic net/minecraft/class_636.method_2919 (Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;
      // 2e1: pop
      // 2e2: iload 8
      // 2e4: bipush 36
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: iload 4
      // 2eb: ifeq 309
      // 2ee: if_icmpge 310
      // 2f1: goto 2fb
      // 2f4: checkcast net/minecraft/class_151
      // 2f7: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2fa: athrow
      // 2fb: iload 8
      // 2fd: iload 5
      // 2ff: goto 309
      // 302: checkcast net/minecraft/class_151
      // 305: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 308: athrow
      // 309: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 30c: aload 1
      // 30d: goto 327
      // 310: aload 0
      // 311: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 314: if_acmpne 326
      // 317: iload 5
      // 319: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 31c: goto 326
      // 31f: checkcast net/minecraft/class_151
      // 322: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 325: athrow
      // 326: aload 1
      // 327: bipush 0
      // 328: bipush 1
      // 329: dup
      // 32a: pop2
      // 32b: istore 23
      // 32d: checkcast org/rusherhack/client/impl/Module_AD3BE8
      // 330: iload 23
      // 332: putfield org/rusherhack/client/impl/Module_AD3BE8.Rusherhack$130 Z
      // 335: return
   }

   private void RusherhackImpl21(EventMove var1) {
      AutoEat.Rusherhack$107();
      PlayerInput var6 = PlayerUtils.getInput();
      EventMove.setY(0.0);
      EventMove var4 = var1;
      PlayerInput var10002 = class_310.method_1569();
      if (var4 != false) {
         if (var10002 == false) {
            return;
         }

         var10002 = var6;
         PlayerInput.jumping();
      }

      if (var4 != false) {
         if (var10002 != false) {
            Float var10004 = (Float)Setting.getValue();
            EventMove.setY(Float.floatValue() / 10.0F);
         }

         var10002 = var6;
         PlayerInput.sneaking();
      }

      if (var10002 != false) {
         Float var7 = (Float)Setting.getValue();
         EventMove.setY(-Float.floatValue() / 10.0F);
      }
   }

   @Override
   public void onDisable() {
      int var10001 = 2 & 5;
      boolean var10003 = true;
      int var7 = var10001;
      this.Rusherhack$130 = (var7 != 0);
   }

   @Subscribe
   private void ԉ(org.rusherhack.client.impl.events.game.EventCancellableImpl9 var1) {
      int var4 = AutoEat.Rusherhack$107();
      Module_AD3BE8 var5 = this;
      IFeature var10000 = var5;
      if (var4 != 0) {
         if (var5.C_0584) {
            return;
         }

         var10000 = var5.Module_A04050;
         Setting.getValue();
      }

      if (var10000 == C_00AA.SAND) {
         label37: {
            var12 = Globals.mc;
            if (var4 != 0) {
               var12 = Globals.mc.field_1724;
               if (class_746.method_49694() != null) {
                  class_746.method_49694();
                  break label37;
               }
            }

            var12 = ((class_310)var12).field_1724;
         }

         Object var11 = var12;
         if (var4 != 0) {
            class_238 var10 = class_1297.method_5829();
            ɸ((class_1297)var11, var10);
            if (SortedSet.isEmpty()) {
               return;
            }

            org.rusherhack.client.impl.events.game.EventCancellableImpl9.à(class_259.method_1073());
         }
      }
   }

   @Subscribe
   private void ɧ(org.rusherhack.client.impl.events.game.EventCancellableImpl10 var1) {
      int var4 = AutoEat.Ō();
      if (var4 != 0 || org.rusherhack.client.impl.events.game.EventCancellableImpl10.ListItemContent$3() == org.rusherhack.client.impl.events.game.C_02B3.BLOCK) {
         int var10003 = 3 >> 1;
         EventCancellable.setCancelled((3 >> 1 != 0));
      }
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe
   private void C_022A(EventUpdate var1) {
      int var4 = AutoEat.Ō();
      Module_AD3BE8 var9 = this;
      if (Setting.getValue() != C_00AA.PEARL) {
         Object var10001;
         var10001 = Globals.mc.field_1724;
         label55:
         if (var4 == 0) {
            if (Globals.mc.field_1724.field_5976) {
               var10001 = Globals.mc.field_1690.field_1867;
               if (var4 != 0) {
                  break label55;
               }

               if (class_304.method_1434()) {
                  new class_2829();
                  Object var10006 = class_746.method_23317();
                  class_746 var10007 = Globals.mc.field_1724;
                  double var10008 = class_746.method_23318() - 0.05;
                  class_746 var10009 = Globals.mc.field_1724;
                  double var10010 = class_746.method_23321();
                  int var10013 = 5 >> 2;
                  this(var10008, (double)var10009, var10010, (5 >> 2 != 0), Globals.mc.field_1724.field_5976);
                  class_634.method_52787((class_2596<?>)var10006);
                  new class_2829();
                  Object var11 = class_746.method_23317();
                  class_746 var10011 = Globals.mc.field_1724;
                  double var10012 = class_746.method_23318();
                  class_746 var15 = Globals.mc.field_1724;
                  double var10014 = class_746.method_23321();
                  int var10017 = 2 ^ 3;
                  this(var10012, (double)var15, var10014, true ^ true, Globals.mc.field_1724.field_5976);
                  class_634.method_52787((class_2596<?>)var11);
                  new class_2829();
                  Object var18 = class_746.method_23317();
                  class_746 var10015 = Globals.mc.field_1724;
                  double var10016 = class_746.method_23318() - 0.05;
                  class_746 var23 = Globals.mc.field_1724;
                  double var10018 = class_746.method_23321();
                  int var10021 = 3 >> 1;
                  this(var10016, (double)var23, var10018, (3 >> 1 != 0), Globals.mc.field_1724.field_5976);
                  class_634.method_52787((class_2596<?>)var18);
               }
            }

            var10001 = var9.Module_A04050;
            Setting.getValue();
         }

         if (var10001 == C_00AA.DOOR) {
            label59: {
               class_746.method_5735();
               double var5 = class_2350.method_10148() * 0.1;
               class_746.method_5735();
               double var7 = class_2350.method_10165() * 0.1;
               Timer var10005 = Globals.mc.field_1724.field_5976;
               if (var4 == 0) {
                  if (!Globals.mc.field_1724.field_5976) {
                     return;
                  }

                  var10005 = var9.Ӫ;
                  if (var4 != 0) {
                     break label59;
                  }

                  Timer.passed(200.0);
               }

               if (var10005 == false) {
                  return;
               }

               new class_2829();
               Object var10 = class_746.method_23317();
               class_746 var12 = Globals.mc.field_1724;
               double var13 = class_746.method_23318() + 0.05;
               class_746 var14 = Globals.mc.field_1724;
               double var16 = class_746.method_23321();
               int var21 = 4 ^ 5;
               this(var13, (double)var14, var16, true ^ true, Globals.mc.field_1724.field_5976);
               class_634.method_52787((class_2596<?>)var10);
               new class_2829();
               Object var17 = class_746.method_23317() + var5 * 4.0;
               class_746 var19 = Globals.mc.field_1724;
               double var20 = class_746.method_23318();
               class_746 var22 = Globals.mc.field_1724;
               double var24 = class_746.method_23321() + var7 * 4.0;
               int var10020 = 2 ^ 3;
               this(var20, (double)var22, var24, true ^ true, Globals.mc.field_1724.field_5976);
               class_634.method_52787((class_2596<?>)var17);
               new class_2829();
               Object var25 = class_746.method_23317();
               class_746 var26 = Globals.mc.field_1724;
               double var10019 = class_746.method_23318();
               class_746 var27 = Globals.mc.field_1724;
               double var28 = class_746.method_23321();
               int var10024 = 4 ^ 5;
               this(var10019, (double)var27, var28, true ^ true, Globals.mc.field_1724.field_5976);
               class_634.method_52787((class_2596<?>)var25);
            }

            Timer.reset();
         }
      }
   }

   private SortedSet<class_2338> ɸ(class_1297 var1, class_238 var2) {
      class_1297 var14 = var1;
      Module_AD3BE8 var16 = this;
      TreeSet var6 = new TreeSet<>(Comparator.comparingDouble(var1x -> lambda$getCollidingPositions$3(var14, (class_2338)var1x)));
      int var17 = AutoEat.Rusherhack$107();
      int var11 = 2 ^ 3;
      var16.C_0584 = (var11 != 0);
      int var5 = var17;
      int var10005 = 3 & 4;
      boolean var10007 = true;
      TreeSet var13 = var6;
      class_5329 var15 = new class_5329<>(
         Globals.mc.field_1687, var14, var2, (var10005 != 0), (var1x, var2x) -> lambda$getCollidingPositions$4(var13, var1x, var2x)
      );

      while (true) {
         if (!class_5329.hasNext()) {
            int var10002 = 3 ^ 3;
            boolean var10004 = true;
            int var12 = var10002;
            var16.C_0584 = (var12 != 0);
            break;
         }

         if (var5 == 0) {
            break;
         }

         class_5329.next();
      }

      return var6;
   }

   @Subscribe
   private void Ӧ(org.rusherhack.client.impl.events.game.render.C_0407 var1) {
      if (Globals.mc.field_1724.field_5976) {
         int var10003 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }
   }

   @Subscribe
   private void Ϟ(EventKeybindPress var1) {
      Module_AD3BE8 var9 = this;
      if (EventKeybindPress.doesMatch((IKey & IKey)Setting.getValue())) {
         int var8 = 3 & 5;
         var9.Rusherhack$130 = (var8 != 0);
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
