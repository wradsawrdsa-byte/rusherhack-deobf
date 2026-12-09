package org.rusherhack.client.impl;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class j extends ToggleableModule {
   private int Rusherhack$118;
   private class_2828 Ц;
   private boolean JsonConfigurationImpl;
   private final Timer shutdownCommand;
   private final Set<class_6374> Module_E96276;
   private boolean ResizeableHudElementImpl4;
   private final NumberSetting<Integer> Ɩ;
   private final NumberSetting<Integer> EventCancellableImpl2;
   private final BooleanSetting GoalBlock;
   private final BooleanSetting ResizeableHudElementImpl2;
   private final BooleanSetting o;
   private final NumberSetting<Integer> BindManagerBaseImpl;
   private int Ƴ;
   private final BooleanSetting Э;
   private final BooleanSetting TextHudElementImpl9;
   private final BooleanSetting З;
   private final NumberSetting<Integer> Rusherhack$116;
   private final Queue<class_6373> TextHudElementImpl7;
   private final EnumSetting<C_038C> p;
   private boolean Ʉ;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      Setting[] var3 = Ű.Ã();
      if (var3 != null && Setting.getValue() == C_038C.VANILLA) {
         Timer.$("\u0002\u0002j\u001d9\u0014jnp\u0018oK");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 ^ 3;
         boolean var10006 = true;
         ((Object[])var10004)[this.Rusherhack$116] = (int)Setting.getValue();
         int var10007 = 2 ^ 3;
         ((Object[])(2 ^ 3))[this.BindManagerBaseImpl] = (int)Setting.getValue();
         Object[] var8 = var10002;
         return String.format((String)var10002, var8);
      } else {
         return EnumSetting.getDisplayValue();
      }
   }

   @Subscribe
   private void F(org.rusherhack.client.impl.events.game.EventCancellableImpl10 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [null]] for selector of type [I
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
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/j
      // 00d: getfield org/rusherhack/client/impl/j.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast java/lang/Boolean
      // 016: invokestatic java/lang/Boolean.booleanValue ()Z
      // 019: aload 4
      // 01b: ifnull 037
      // 01e: ifne 02c
      // 021: goto 02b
      // 024: checkcast net/minecraft/class_151
      // 027: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02a: athrow
      // 02b: return
      // 02c: getstatic org/rusherhack/client/impl/Rusherhack$46.Ź [I
      // 02f: aload 0
      // 030: invokestatic org/rusherhack/client/impl/events/game/EventCancellableImpl10.ListItemContent$3 ()Lorg/rusherhack/client/impl/events/game/C_02B3;
      // 033: invokestatic org/rusherhack/client/impl/events/game/C_02B3.ordinal ()I
      // 036: iaload
      // 037: tableswitch 316 1 3 25 196 236
      // 050: aload 1
      // 051: bipush 0
      // 052: ifne 120
      // 055: checkcast org/rusherhack/client/impl/j
      // 058: getfield org/rusherhack/client/impl/j.TextHudElementImpl9 Lorg/rusherhack/core/setting/BooleanSetting;
      // 05b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05e: checkcast java/lang/Boolean
      // 061: invokestatic java/lang/Boolean.booleanValue ()Z
      // 064: aload 4
      // 066: ifnull 096
      // 069: goto 073
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: ifeq 173
      // 076: goto 080
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 083: checkcast net/minecraft/class_310
      // 086: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 089: invokestatic net/minecraft/class_746.method_6115 ()Z
      // 08c: goto 096
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 4
      // 098: ifnull 0c4
      // 09b: ifeq 0f0
      // 09e: goto 0a8
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ab: checkcast net/minecraft/class_310
      // 0ae: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b1: invokestatic net/minecraft/class_746.method_6030 ()Lnet/minecraft/class_1799;
      // 0b4: checkcast net/minecraft/class_1799
      // 0b7: invokestatic org/rusherhack/client/GlobalsImpl14.C_03B5 (Lnet/minecraft/class_1799;)Z
      // 0ba: goto 0c4
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: aload 4
      // 0c6: ifnull 0ec
      // 0c9: ifeq 0f0
      // 0cc: goto 0d6
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d9: checkcast net/minecraft/class_310
      // 0dc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0df: invokestatic net/minecraft/class_746.method_5721 ()Z
      // 0e2: goto 0ec
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: ifeq 0f0
      // 0ef: return
      // 0f0: aload 0
      // 0f1: bipush 2
      // 0f2: bipush 3
      // 0f3: ixor
      // 0f4: dup
      // 0f5: dup
      // 0f6: pop2
      // 0f7: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0fa: return
      // 0fb: aload 1
      // 0fc: checkcast org/rusherhack/client/impl/j
      // 0ff: getfield org/rusherhack/client/impl/j.o Lorg/rusherhack/core/setting/BooleanSetting;
      // 102: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 105: checkcast java/lang/Boolean
      // 108: invokestatic java/lang/Boolean.booleanValue ()Z
      // 10b: ifeq 173
      // 10e: aload 0
      // 10f: bipush 3
      // 110: bipush 5
      // 111: iand
      // 112: dup
      // 113: dup
      // 114: pop2
      // 115: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 118: return
      // 119: checkcast net/minecraft/class_151
      // 11c: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11f: athrow
      // 120: goto 051
      // 123: aload 1
      // 124: checkcast org/rusherhack/client/impl/j
      // 127: getfield org/rusherhack/client/impl/j.ResizeableHudElementImpl2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 12a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12d: checkcast java/lang/Boolean
      // 130: aload 4
      // 132: ifnull 159
      // 135: invokestatic java/lang/Boolean.booleanValue ()Z
      // 138: ifeq 173
      // 13b: goto 145
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 1
      // 146: checkcast org/rusherhack/client/impl/j
      // 149: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 14c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14f: goto 159
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: getstatic org/rusherhack/client/impl/C_038C.GRIM Lorg/rusherhack/client/impl/C_038C;
      // 15c: if_acmpeq 173
      // 15f: aload 0
      // 160: bipush 3
      // 161: bipush 1
      // 162: ishr
      // 163: dup
      // 164: dup
      // 165: pop2
      // 166: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 169: goto 173
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: return
   }

   @Subscribe(stage = Stage.PRE, priority = -1000)
   private void Module_B25C0B(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 6
      // 008: aload 6
      // 00a: checkcast org/rusherhack/client/impl/j
      // 00d: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast org/rusherhack/client/impl/C_038C
      // 016: invokestatic org/rusherhack/client/impl/C_038C.ordinal ()I
      // 019: lookupswitch 452 2 1 27 2 129
      // 034: aload 1
      // 035: goto 03f
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: bipush 0
      // 040: ifne 03f
      // 043: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 046: dup
      // 047: astore 0
      // 048: aload 4
      // 04a: ifnull 068
      // 04d: instanceof net/minecraft/class_2828
      // 050: ifeq 083
      // 053: goto 05d
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: aload 0
      // 05e: goto 068
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: checkcast net/minecraft/class_2828
      // 06b: astore 5
      // 06d: aload 4
      // 06f: ifnull 099
      // 072: aload 1
      // 073: invokestatic org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 076: ifeq 08b
      // 079: goto 083
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: return
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 6
      // 08d: aload 5
      // 08f: astore 12
      // 091: checkcast org/rusherhack/client/impl/j
      // 094: aload 12
      // 096: putfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 099: return
      // 09a: aload 1
      // 09b: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 09e: dup
      // 09f: astore 0
      // 0a0: instanceof net/minecraft/class_6374
      // 0a3: aload 4
      // 0a5: ifnull 17e
      // 0a8: ifeq 168
      // 0ab: goto 0b5
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: checkcast net/minecraft/class_6374
      // 0b9: astore 5
      // 0bb: aload 6
      // 0bd: checkcast org/rusherhack/client/impl/j
      // 0c0: getfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 0c3: aload 4
      // 0c5: ifnull 17e
      // 0c8: ifne 168
      // 0cb: goto 0d5
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: aload 6
      // 0d7: checkcast org/rusherhack/client/impl/j
      // 0da: getfield org/rusherhack/client/impl/j.Module_E96276 Ljava/util/Set;
      // 0dd: aload 4
      // 0df: ifnull 11f
      // 0e2: goto 0ec
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: aload 5
      // 0ee: invokestatic java/util/Set.contains (Ljava/lang/Object;)Z
      // 0f1: ifeq 114
      // 0f4: goto 0fe
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: aload 6
      // 100: checkcast org/rusherhack/client/impl/j
      // 103: getfield org/rusherhack/client/impl/j.Module_E96276 Ljava/util/Set;
      // 106: aload 5
      // 108: invokestatic java/util/Set.remove (Ljava/lang/Object;)Z
      // 10b: pop
      // 10c: return
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: aload 6
      // 116: checkcast org/rusherhack/client/impl/j
      // 119: getfield org/rusherhack/client/impl/j.TextHudElementImpl7 Ljava/util/Queue;
      // 11c: invokestatic java/util/Queue.poll ()Ljava/lang/Object;
      // 11f: checkcast net/minecraft/class_6373
      // 122: dup
      // 123: astore 0
      // 124: aload 4
      // 126: ifnull 17b
      // 129: ifnull 168
      // 12c: goto 136
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: new net/minecraft/class_6374
      // 139: dup
      // 13a: aload 0
      // 13b: invokestatic net/minecraft/class_6373.method_36950 ()I
      // 13e: invokespecial net/minecraft/class_6374.<init> (I)V
      // 141: astore 7
      // 143: aload 6
      // 145: checkcast org/rusherhack/client/impl/j
      // 148: getfield org/rusherhack/client/impl/j.Module_E96276 Ljava/util/Set;
      // 14b: aload 7
      // 14d: invokestatic java/util/Set.add (Ljava/lang/Object;)Z
      // 150: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 153: checkcast net/minecraft/class_310
      // 156: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 159: checkcast net/minecraft/class_746
      // 15c: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 15f: aload 7
      // 161: checkcast net/minecraft/class_2596
      // 164: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 167: pop
      // 168: aload 1
      // 169: aload 4
      // 16b: ifnull 182
      // 16e: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 171: goto 17b
      // 174: checkcast net/minecraft/class_151
      // 177: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17a: athrow
      // 17b: instanceof net/minecraft/class_2824
      // 17e: ifeq 1dd
      // 181: aload 1
      // 182: invokestatic org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 185: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 188: if_acmpne 1dd
      // 18b: aload 6
      // 18d: goto 197
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: checkcast org/rusherhack/client/impl/j
      // 19a: getfield org/rusherhack/client/impl/j.TextHudElementImpl7 Ljava/util/Queue;
      // 19d: invokestatic java/util/Queue.poll ()Ljava/lang/Object;
      // 1a0: checkcast net/minecraft/class_6373
      // 1a3: dup
      // 1a4: astore 5
      // 1a6: ifnull 1dd
      // 1a9: new net/minecraft/class_6374
      // 1ac: dup
      // 1ad: aload 5
      // 1af: invokestatic net/minecraft/class_6373.method_36950 ()I
      // 1b2: invokespecial net/minecraft/class_6374.<init> (I)V
      // 1b5: astore 0
      // 1b6: aload 6
      // 1b8: dup
      // 1b9: checkcast org/rusherhack/client/impl/j
      // 1bc: getfield org/rusherhack/client/impl/j.Module_E96276 Ljava/util/Set;
      // 1bf: aload 0
      // 1c0: invokestatic java/util/Set.add (Ljava/lang/Object;)Z
      // 1c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c6: checkcast net/minecraft/class_310
      // 1c9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1cc: checkcast net/minecraft/class_746
      // 1cf: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1d2: aload 0
      // 1d3: checkcast net/minecraft/class_2596
      // 1d6: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 1d9: pop
      // 1da: goto 197
      // 1dd: return
   }

   @Subscribe
   private void q(EventPacket$Receive var1) {
      EventPacket$Receive var9 = var1;
      if (Setting.getValue() != C_038C.JUMP && !class_746.method_6128()) {
         class_2596 var10004 = EventPacket.getPacket();
         EventPacket$Receive var8 = var9;
         C_021A(var10004, var8);
      }
   }

   public j() {
      super(Timer.$("\u001c]&W)Q>A"), InputBuilder.$("fLP\\WLG\t_G[J_KUJ_\tBLXFW@@P"), ModuleCategory.MOVEMENT);
      String var10005 = Timer.$("h?K\"Q$_");
      int var10008 = 2 ^ 3;
      this.Э = new BooleanSetting(var10005, true ^ true);
      String var10004 = InputBuilder.$("qG@@@@QZ");
      int var10007 = 3 & 5;
      this.TextHudElementImpl9 = new BooleanSetting(var10004, true & true);
      String var10003 = Timer.$("o+L/J");
      int var10006 = 3 >> 1;
      (new BooleanSetting(var10003, Boolean.valueOf((3 >> 1 != 0)))).ResizeableHudElementImpl2 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() != C_038C.GRIM) {
            int var1x = 3 & 5;
            return true & true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10005 = InputBuilder.$("vE[J_Z");
      var10008 = 3 >> 1;
      this.o = new BooleanSetting(var10005, Boolean.valueOf((3 >> 1 != 0)));
      this.p = new EnumSetting<>(Timer.$("\u0007W.]"), C_038C.NEW_GRIM);
      var10004 = InputBuilder.$("|FF@NFZ]UE");
      int var4 = 5 >> 3;
      boolean var15 = true;
      Integer var5 = var4;
      var10006 = 3 >> 2;
      int var21 = 1;
      Integer var11 = var10006;
      boolean var10009 = true;
      (new NumberSetting<Integer>(var10004, var5, var11, 100)).Rusherhack$116 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() != C_038C.JUMP) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10004 = Timer.$("\u001c]8L#[+T");
      int var6 = 3 & 4;
      var15 = true;
      Integer var7 = var6;
      int var12 = 5 >> 3;
      var21 = true;
      Integer var13 = var12;
      var10009 = true;
      (new NumberSetting<Integer>(var10004, var7, var13, 100)).BindManagerBaseImpl = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() != C_038C.JUMP) {
            int var1x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10005 = InputBuilder.$("`[UGGHW]]FZmQEUP");
      var21 = true;
      var13 = 50;
      var10009 = true;
      Integer var17 = 10;
      int var10010 = 1;
      new NumberSetting<>(var10005, var13, var17, 200);
      NumberSetting var9 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_038C.NEW_GRIM) {
            int var1x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var21 = 3 >> 1;
      var9.EventCancellableImpl2 = NumberSetting.setHidden((3 >> 1 != 0));
      String var18 = Timer.$("\u001aY?K/l#[!K");
      var10010 = true;
      Integer var25 = 10;
      int var10011 = 5 >> 2;
      Integer var29 = 5 >> 2;
      int var10012 = 1;
      new NumberSetting<>(var18, var25, var29, 200);
      NumberSetting var19 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_038C.NEW_GRIM) {
            int var1x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10010 = 4 ^ 5;
      var19.Ɩ = NumberSetting.setHidden(true ^ true);
      int var26 = 3;
      String var10015 = InputBuilder.$("mQKAN");
      int var10016 = 2 & 5;
      boolean var10018 = true;
      BooleanSetting var10013 = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      var10016 = 5 >> 2;
      var10013.GoalBlock = BooleanSetting.setHidden((5 >> 2 != 0));
      String var51 = Timer.$("\rJ#U\u0007W>Q%V\u001e]9L");
      int var10019 = 4 ^ 5;
      BooleanSetting var10014 = new BooleanSetting(var51, true ^ true);
      int var10017 = 3 & 5;
      var10014.З = BooleanSetting.setHidden(true & true);
      this.TextHudElementImpl7 = new ArrayDeque<>();
      this.Module_E96276 = new HashSet<>();
      this.shutdownCommand = new Timer();
      var10012 = true;
      String[] var32 = new String[this];
      var10012 = true;
      var10012 = 3 & 4;
      boolean var41 = true;
      var32[var10012] = InputBuilder.$("hZ]]bZFWBVHWB");
      int var42 = 3 & 5;
      var32[3 & 5] = Timer.$("\u000bV>Q\u0001z");
      boolean var43 = true;
      var32[2] = InputBuilder.$("zFd\\GA");
      Module.addAliases(var32);
      boolean var38 = true;
      Setting[] var33 = new Setting[3];
      boolean var39 = true;
      int var40 = 5 >> 3;
      boolean var47 = true;
      var33[var40] = this.TextHudElementImpl9;
      int var48 = 5 >> 2;
      var33[5 >> 2] = this.ResizeableHudElementImpl2;
      boolean var49 = true;
      var33[2] = this.o;
      Setting.addSubSettings(var33);
      boolean var44 = true;
      Setting[] var37 = new Setting[8];
      boolean var45 = true;
      int var46 = 3 >> 2;
      int var52 = 1;
      var37[var46] = this.Э;
      var52 = 2 ^ 3;
      var37[2 ^ 3] = this.p;
      boolean var54 = true;
      var37[2] = this.Rusherhack$116;
      var54 = true;
      var37[3] = this.BindManagerBaseImpl;
      var54 = true;
      var37[4] = this.EventCancellableImpl2;
      var54 = true;
      var37[5] = this.Ɩ;
      var54 = true;
      var37[6] = this.GoalBlock;
      var54 = true;
      var37[7] = this.З;
      Module.registerSettings(var37);
   }

   @Subscribe(priority = -1000, stage = Stage.ALL)
   private void RusherhackImpl9(EventPlayerUpdate var1) {
      Setting[] var4 = Ű.Ã();
      j var10 = this;
      EventPlayerUpdate.getStage();
      BooleanSetting var10002 = Stage.equals(Stage.PRE);
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var10.Ƴ;
      }

      label43: {
         if (var4 != null) {
            if (!(var10002 > 0)) {
               return;
            }

            var11 = var10;
            if (var4 == null) {
               break label43;
            }

            var10002 = var10.GoalBlock;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10002 != 0) {
            ChatUtils.print(System.currentTimeMillis() + " sent 2");
         }

         var11 = var10;
      }

      int var10006 = 4 ^ 5;
      int var9 = var11.Ƴ - (4 ^ 5);
      var11.Ƴ = var9;
   }

   private void C_021A(class_2596<?> param1, EventPacket$Receive param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lorg/rusherhack/core/setting/EnumSetting;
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
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 5
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/j
      // 00d: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: getstatic org/rusherhack/client/impl/C_038C.NEW_GRIM Lorg/rusherhack/client/impl/C_038C;
      // 016: if_acmpne 148
      // 019: aload 0
      // 01a: instanceof net/minecraft/class_2708
      // 01d: aload 5
      // 01f: ifnull 088
      // 022: goto 02c
      // 025: checkcast net/minecraft/class_151
      // 028: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02b: athrow
      // 02c: ifeq 06d
      // 02f: goto 039
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 4
      // 03a: bipush 5
      // 03b: ixor
      // 03c: aload 1
      // 03d: dup_x1
      // 03e: dup_x2
      // 03f: bipush 3
      // 040: bipush 2
      // 041: ishr
      // 042: bipush 1
      // 043: dup
      // 044: pop2
      // 045: istore 29
      // 047: checkcast org/rusherhack/client/impl/j
      // 04a: iload 29
      // 04c: putfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: istore 30
      // 054: checkcast org/rusherhack/client/impl/j
      // 057: iload 30
      // 059: putfield org/rusherhack/client/impl/j.Ʉ Z
      // 05c: checkcast org/rusherhack/client/impl/j
      // 05f: getfield org/rusherhack/client/impl/j.shutdownCommand Lorg/rusherhack/core/utils/Timer;
      // 062: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 065: return
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 1
      // 06e: dup
      // 06f: checkcast org/rusherhack/client/impl/j
      // 072: getfield org/rusherhack/client/impl/j.shutdownCommand Lorg/rusherhack/core/utils/Timer;
      // 075: swap
      // 076: checkcast org/rusherhack/client/impl/j
      // 079: getfield org/rusherhack/client/impl/j.Ɩ Lorg/rusherhack/core/setting/NumberSetting;
      // 07c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07f: checkcast java/lang/Integer
      // 082: invokestatic java/lang/Integer.intValue ()I
      // 085: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 088: aload 5
      // 08a: ifnull 0b7
      // 08d: ifne 0b3
      // 090: goto 09a
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: aload 1
      // 09b: bipush 2
      // 09c: bipush 5
      // 09d: iand
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: istore 31
      // 0a3: checkcast org/rusherhack/client/impl/j
      // 0a6: iload 31
      // 0a8: putfield org/rusherhack/client/impl/j.Ʉ Z
      // 0ab: return
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: aload 0
      // 0b4: instanceof net/minecraft/class_6373
      // 0b7: aload 5
      // 0b9: ifnull 14c
      // 0bc: ifeq 148
      // 0bf: goto 0c9
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: checkcast net/minecraft/class_6373
      // 0cd: astore 6
      // 0cf: aload 1
      // 0d0: checkcast org/rusherhack/client/impl/j
      // 0d3: getfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 0d6: aload 5
      // 0d8: ifnull 114
      // 0db: ifeq 10d
      // 0de: goto 0e8
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: aload 1
      // 0e9: dup
      // 0ea: checkcast org/rusherhack/client/impl/j
      // 0ed: getfield org/rusherhack/client/impl/j.EventCancellableImpl2 Lorg/rusherhack/core/setting/NumberSetting;
      // 0f0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f3: checkcast java/lang/Integer
      // 0f6: invokestatic java/lang/Integer.intValue ()I
      // 0f9: istore 32
      // 0fb: checkcast org/rusherhack/client/impl/j
      // 0fe: iload 32
      // 100: putfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 103: goto 10d
      // 106: checkcast net/minecraft/class_151
      // 109: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10c: athrow
      // 10d: aload 1
      // 10e: checkcast org/rusherhack/client/impl/j
      // 111: getfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 114: aload 5
      // 116: ifnull 146
      // 119: ifle 147
      // 11c: goto 126
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: aload 1
      // 127: checkcast org/rusherhack/client/impl/j
      // 12a: getfield org/rusherhack/client/impl/j.TextHudElementImpl7 Ljava/util/Queue;
      // 12d: aload 6
      // 12f: invokestatic java/util/Queue.add (Ljava/lang/Object;)Z
      // 132: aload 2
      // 133: bipush 4
      // 134: bipush 5
      // 135: ixor
      // 136: dup
      // 137: dup
      // 138: pop2
      // 139: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 13c: goto 146
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: pop
      // 147: return
      // 148: aload 0
      // 149: instanceof net/minecraft/class_8042
      // 14c: aload 5
      // 14e: ifnull 182
      // 151: ifeq 17e
      // 154: goto 15e
      // 157: checkcast net/minecraft/class_151
      // 15a: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15d: athrow
      // 15e: aload 0
      // 15f: checkcast net/minecraft/class_8042
      // 162: dup
      // 163: astore 6
      // 165: invokestatic net/minecraft/class_8042.method_48324 ()Ljava/lang/Iterable;
      // 168: aload 1
      // 169: aload 2
      // 16a: astore 41
      // 16c: astore 40
      // 16e: aload 40
      // 170: aload 41
      // 172: invokedynamic accept (Lorg/rusherhack/client/impl/j;Lorg/rusherhack/client/api/events/network/EventPacket$Receive;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/j.lambda$wrap$0 (Lorg/rusherhack/client/impl/j;Lorg/rusherhack/client/api/events/network/EventPacket$Receive;Ljava/lang/Object;)V, (Ljava/lang/Object;)V ]
      // 177: checkcast java/util/function/Consumer
      // 17a: invokestatic java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V
      // 17d: return
      // 17e: aload 0
      // 17f: instanceof net/minecraft/class_2743
      // 182: aload 5
      // 184: ifnull 4fd
      // 187: ifeq 4ea
      // 18a: goto 194
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: aload 0
      // 195: checkcast net/minecraft/class_2743
      // 198: astore 6
      // 19a: aload 1
      // 19b: checkcast org/rusherhack/client/impl/j
      // 19e: getfield org/rusherhack/client/impl/j.Ʉ Z
      // 1a1: aload 5
      // 1a3: ifnull 1eb
      // 1a6: ifeq 1cd
      // 1a9: goto 1b3
      // 1ac: checkcast net/minecraft/class_151
      // 1af: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b2: athrow
      // 1b3: aload 1
      // 1b4: checkcast org/rusherhack/client/impl/j
      // 1b7: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 1ba: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bd: getstatic org/rusherhack/client/impl/C_038C.NEW_GRIM Lorg/rusherhack/client/impl/C_038C;
      // 1c0: if_acmpeq 1fa
      // 1c3: goto 1cd
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: aload 6
      // 1cf: aload 5
      // 1d1: ifnull 204
      // 1d4: goto 1de
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: invokestatic net/minecraft/class_2743.method_11818 ()I
      // 1e1: goto 1eb
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ee: checkcast net/minecraft/class_310
      // 1f1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f4: invokestatic net/minecraft/class_746.method_5628 ()I
      // 1f7: if_icmpeq 202
      // 1fa: return
      // 1fb: checkcast net/minecraft/class_151
      // 1fe: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 201: athrow
      // 202: aload 6
      // 204: checkcast org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket
      // 207: dup
      // 208: astore 7
      // 20a: invokestatic org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket.getMotion ()Lnet/minecraft/class_243;
      // 20d: astore 8
      // 20f: aload 1
      // 210: aload 8
      // 212: dup
      // 213: dup_x1
      // 214: checkcast net/minecraft/class_243
      // 217: getfield net/minecraft/class_243.field_1352 D
      // 21a: dstore 9
      // 21c: checkcast net/minecraft/class_243
      // 21f: getfield net/minecraft/class_243.field_1351 D
      // 222: dstore 11
      // 224: checkcast net/minecraft/class_243
      // 227: getfield net/minecraft/class_243.field_1350 D
      // 22a: dstore 13
      // 22c: checkcast org/rusherhack/client/impl/j
      // 22f: getfield org/rusherhack/client/impl/j.GoalBlock Lorg/rusherhack/core/setting/BooleanSetting;
      // 232: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 235: checkcast java/lang/Boolean
      // 238: invokestatic java/lang/Boolean.booleanValue ()Z
      // 23b: aload 5
      // 23d: ifnull 295
      // 240: ifeq 282
      // 243: goto 24d
      // 246: checkcast net/minecraft/class_151
      // 249: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24c: athrow
      // 24d: invokestatic java/lang/System.currentTimeMillis ()J
      // 250: dload 9
      // 252: ldc2_w 8000.0
      // 255: ddiv
      // 256: dload 11
      // 258: ldc2_w 8000.0
      // 25b: ddiv
      // 25c: dload 13
      // 25e: ldc2_w 8000.0
      // 261: ddiv
      // 262: dstore 19
      // 264: dstore 21
      // 266: dstore 23
      // 268: ldc_w " receive velocity packet "
      // 26b: dload 23
      // 26d: ldc_w " "
      // 270: dload 21
      // 272: ldc_w " "
      // 275: dload 19
      // 277: invokedynamic makeConcatWithConstants (JLjava/lang/String;DLjava/lang/String;DLjava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 27c: checkcast java/lang/String
      // 27f: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 282: dload 9
      // 284: dconst_0
      // 285: aload 5
      // 287: ifnull 2e5
      // 28a: dcmpl
      // 28b: goto 295
      // 28e: checkcast net/minecraft/class_151
      // 291: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 294: athrow
      // 295: ifne 2e0
      // 298: dload 11
      // 29a: dconst_0
      // 29b: aload 5
      // 29d: ifnull 2e5
      // 2a0: goto 2aa
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: dcmpl
      // 2ab: ifne 2e0
      // 2ae: goto 2b8
      // 2b1: checkcast net/minecraft/class_151
      // 2b4: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b7: athrow
      // 2b8: dload 13
      // 2ba: dconst_0
      // 2bb: aload 5
      // 2bd: ifnull 2e5
      // 2c0: goto 2ca
      // 2c3: checkcast net/minecraft/class_151
      // 2c6: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c9: athrow
      // 2ca: dcmpl
      // 2cb: ifne 2e0
      // 2ce: goto 2d8
      // 2d1: checkcast net/minecraft/class_151
      // 2d4: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d7: athrow
      // 2d8: return
      // 2d9: checkcast net/minecraft/class_151
      // 2dc: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2df: athrow
      // 2e0: dload 9
      // 2e2: ldc2_w 8000.0
      // 2e5: ddiv
      // 2e6: invokestatic java/lang/Math.abs (D)D
      // 2e9: dstore 15
      // 2eb: dload 13
      // 2ed: ldc2_w 8000.0
      // 2f0: ddiv
      // 2f1: invokestatic java/lang/Math.abs (D)D
      // 2f4: dstore 17
      // 2f6: dload 15
      // 2f8: ldc2_w 0.01
      // 2fb: dcmpl
      // 2fc: aload 5
      // 2fe: ifnull 390
      // 301: ifgt 382
      // 304: goto 30e
      // 307: checkcast net/minecraft/class_151
      // 30a: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30d: athrow
      // 30e: dload 17
      // 310: ldc2_w 0.01
      // 313: dcmpl
      // 314: aload 5
      // 316: ifnull 390
      // 319: goto 323
      // 31c: checkcast net/minecraft/class_151
      // 31f: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 322: athrow
      // 323: ifgt 382
      // 326: goto 330
      // 329: checkcast net/minecraft/class_151
      // 32c: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32f: athrow
      // 330: aload 1
      // 331: checkcast org/rusherhack/client/impl/j
      // 334: getfield org/rusherhack/client/impl/j.З Lorg/rusherhack/core/setting/BooleanSetting;
      // 337: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 33a: checkcast java/lang/Boolean
      // 33d: invokestatic java/lang/Boolean.booleanValue ()Z
      // 340: aload 5
      // 342: ifnull 394
      // 345: goto 34f
      // 348: checkcast net/minecraft/class_151
      // 34b: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34e: athrow
      // 34f: ifeq 393
      // 352: goto 35c
      // 355: checkcast net/minecraft/class_151
      // 358: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35b: athrow
      // 35c: dload 11
      // 35e: ldc2_w 8000.0
      // 361: ddiv
      // 362: ldc2_w 0.03
      // 365: dcmpl
      // 366: aload 5
      // 368: ifnull 394
      // 36b: goto 375
      // 36e: checkcast net/minecraft/class_151
      // 371: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 374: athrow
      // 375: ifle 393
      // 378: goto 382
      // 37b: checkcast net/minecraft/class_151
      // 37e: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 381: athrow
      // 382: bipush 1
      // 383: dup
      // 384: dup
      // 385: pop2
      // 386: goto 390
      // 389: checkcast net/minecraft/class_151
      // 38c: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38f: athrow
      // 390: goto 397
      // 393: bipush 0
      // 394: bipush 1
      // 395: dup
      // 396: pop2
      // 397: istore 6
      // 399: aload 1
      // 39a: checkcast org/rusherhack/client/impl/j
      // 39d: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 3a0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a3: checkcast org/rusherhack/client/impl/C_038C
      // 3a6: invokestatic org/rusherhack/client/impl/C_038C.ordinal ()I
      // 3a9: lookupswitch 145 2 1 27 2 81
      // 3c4: iload 6
      // 3c6: goto 3d0
      // 3c9: checkcast net/minecraft/class_151
      // 3cc: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3cf: athrow
      // 3d0: bipush 0
      // 3d1: ifne 3f7
      // 3d4: ifne 3e2
      // 3d7: goto 3e1
      // 3da: checkcast net/minecraft/class_151
      // 3dd: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e0: athrow
      // 3e1: return
      // 3e2: aload 1
      // 3e3: dup
      // 3e4: bipush 5
      // 3e5: bipush 2
      // 3e6: ishr
      // 3e7: dup
      // 3e8: dup
      // 3e9: pop2
      // 3ea: istore 33
      // 3ec: checkcast org/rusherhack/client/impl/j
      // 3ef: iload 33
      // 3f1: putfield org/rusherhack/client/impl/j.Ƴ I
      // 3f4: goto 43b
      // 3f7: goto 3d0
      // 3fa: iload 6
      // 3fc: ifne 418
      // 3ff: aload 1
      // 400: bipush 5
      // 401: bipush 3
      // 402: ishr
      // 403: bipush 1
      // 404: dup
      // 405: pop2
      // 406: istore 34
      // 408: checkcast org/rusherhack/client/impl/j
      // 40b: iload 34
      // 40d: putfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 410: return
      // 411: checkcast net/minecraft/class_151
      // 414: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 417: athrow
      // 418: aload 1
      // 419: bipush 2
      // 41a: bipush 5
      // 41b: iand
      // 41c: aload 1
      // 41d: bipush 2
      // 41e: bipush 3
      // 41f: ixor
      // 420: dup
      // 421: dup
      // 422: pop2
      // 423: istore 35
      // 425: checkcast org/rusherhack/client/impl/j
      // 428: iload 35
      // 42a: putfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 42d: bipush 1
      // 42e: dup
      // 42f: pop2
      // 430: istore 36
      // 432: checkcast org/rusherhack/client/impl/j
      // 435: iload 36
      // 437: putfield org/rusherhack/client/impl/j.Ʉ Z
      // 43a: aload 1
      // 43b: checkcast org/rusherhack/client/impl/j
      // 43e: getfield org/rusherhack/client/impl/j.Rusherhack$116 Lorg/rusherhack/core/setting/NumberSetting;
      // 441: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 444: checkcast java/lang/Integer
      // 447: bipush 2
      // 448: bipush 5
      // 449: iand
      // 44a: bipush 1
      // 44b: dup
      // 44c: pop2
      // 44d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 450: invokestatic java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 453: aload 5
      // 455: ifnull 488
      // 458: ifeq 49d
      // 45b: goto 465
      // 45e: checkcast net/minecraft/class_151
      // 461: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 464: athrow
      // 465: aload 1
      // 466: checkcast org/rusherhack/client/impl/j
      // 469: getfield org/rusherhack/client/impl/j.BindManagerBaseImpl Lorg/rusherhack/core/setting/NumberSetting;
      // 46c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 46f: checkcast java/lang/Integer
      // 472: bipush 5
      // 473: bipush 3
      // 474: ishr
      // 475: bipush 1
      // 476: dup
      // 477: pop2
      // 478: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 47b: invokestatic java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 47e: goto 488
      // 481: checkcast net/minecraft/class_151
      // 484: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 487: athrow
      // 488: ifeq 49d
      // 48b: aload 2
      // 48c: bipush 2
      // 48d: bipush 3
      // 48e: ixor
      // 48f: dup
      // 490: dup
      // 491: pop2
      // 492: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 495: return
      // 496: checkcast net/minecraft/class_151
      // 499: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49c: athrow
      // 49d: aload 7
      // 49f: aload 8
      // 4a1: aload 1
      // 4a2: checkcast org/rusherhack/client/impl/j
      // 4a5: getfield org/rusherhack/client/impl/j.Rusherhack$116 Lorg/rusherhack/core/setting/NumberSetting;
      // 4a8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4ab: checkcast java/lang/Integer
      // 4ae: invokestatic java/lang/Integer.intValue ()I
      // 4b1: i2d
      // 4b2: ldc2_w 100.0
      // 4b5: ddiv
      // 4b6: aload 1
      // 4b7: checkcast org/rusherhack/client/impl/j
      // 4ba: getfield org/rusherhack/client/impl/j.BindManagerBaseImpl Lorg/rusherhack/core/setting/NumberSetting;
      // 4bd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c0: checkcast java/lang/Integer
      // 4c3: invokestatic java/lang/Integer.intValue ()I
      // 4c6: i2d
      // 4c7: ldc2_w 100.0
      // 4ca: ddiv
      // 4cb: aload 1
      // 4cc: checkcast org/rusherhack/client/impl/j
      // 4cf: getfield org/rusherhack/client/impl/j.Rusherhack$116 Lorg/rusherhack/core/setting/NumberSetting;
      // 4d2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4d5: checkcast java/lang/Integer
      // 4d8: invokestatic java/lang/Integer.intValue ()I
      // 4db: i2d
      // 4dc: ldc2_w 100.0
      // 4df: ddiv
      // 4e0: invokestatic net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 4e3: checkcast net/minecraft/class_243
      // 4e6: invokestatic org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket.setMotion (Lnet/minecraft/class_243;)V
      // 4e9: return
      // 4ea: aload 0
      // 4eb: aload 5
      // 4ed: ifnull 501
      // 4f0: instanceof net/minecraft/class_2664
      // 4f3: goto 4fd
      // 4f6: checkcast net/minecraft/class_151
      // 4f9: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4fc: athrow
      // 4fd: ifeq 6ef
      // 500: aload 0
      // 501: checkcast net/minecraft/class_2664
      // 504: astore 0
      // 505: aload 1
      // 506: aload 5
      // 508: ifnull 532
      // 50b: checkcast org/rusherhack/client/impl/j
      // 50e: getfield org/rusherhack/client/impl/j.Ʉ Z
      // 511: ifeq 540
      // 514: goto 51e
      // 517: checkcast net/minecraft/class_151
      // 51a: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51d: athrow
      // 51e: aload 1
      // 51f: checkcast org/rusherhack/client/impl/j
      // 522: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 525: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 528: goto 532
      // 52b: checkcast net/minecraft/class_151
      // 52e: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 531: athrow
      // 532: getstatic org/rusherhack/client/impl/C_038C.NEW_GRIM Lorg/rusherhack/client/impl/C_038C;
      // 535: if_acmpne 540
      // 538: return
      // 539: checkcast net/minecraft/class_151
      // 53c: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53f: athrow
      // 540: aload 0
      // 541: invokestatic net/minecraft/class_2664.comp_2884 ()Ljava/util/Optional;
      // 544: astore 7
      // 546: aload 1
      // 547: checkcast org/rusherhack/client/impl/j
      // 54a: getfield org/rusherhack/client/impl/j.GoalBlock Lorg/rusherhack/core/setting/BooleanSetting;
      // 54d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 550: checkcast java/lang/Boolean
      // 553: invokestatic java/lang/Boolean.booleanValue ()Z
      // 556: aload 5
      // 558: ifnull 59d
      // 55b: ifeq 589
      // 55e: goto 568
      // 561: checkcast net/minecraft/class_151
      // 564: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 567: athrow
      // 568: invokestatic java/lang/System.currentTimeMillis ()J
      // 56b: aload 7
      // 56d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 570: ldc_w " receive explosion packet "
      // 573: swap
      // 574: invokedynamic makeConcatWithConstants (JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 579: checkcast java/lang/String
      // 57c: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 57f: goto 589
      // 582: checkcast net/minecraft/class_151
      // 585: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 588: athrow
      // 589: aload 7
      // 58b: aload 5
      // 58d: ifnull 5a6
      // 590: invokestatic java/util/Optional.isEmpty ()Z
      // 593: goto 59d
      // 596: checkcast net/minecraft/class_151
      // 599: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59c: athrow
      // 59d: ifeq 5a1
      // 5a0: return
      // 5a1: aload 7
      // 5a3: invokestatic java/util/Optional.get ()Ljava/lang/Object;
      // 5a6: checkcast net/minecraft/class_243
      // 5a9: checkcast net/minecraft/class_243
      // 5ac: getfield net/minecraft/class_243.field_1352 D
      // 5af: dstore 8
      // 5b1: aload 7
      // 5b3: invokestatic java/util/Optional.get ()Ljava/lang/Object;
      // 5b6: checkcast net/minecraft/class_243
      // 5b9: checkcast net/minecraft/class_243
      // 5bc: getfield net/minecraft/class_243.field_1351 D
      // 5bf: dstore 10
      // 5c1: aload 7
      // 5c3: invokestatic java/util/Optional.get ()Ljava/lang/Object;
      // 5c6: checkcast net/minecraft/class_243
      // 5c9: checkcast net/minecraft/class_243
      // 5cc: getfield net/minecraft/class_243.field_1350 D
      // 5cf: dstore 12
      // 5d1: dload 8
      // 5d3: dconst_0
      // 5d4: dcmpl
      // 5d5: aload 5
      // 5d7: ifnull 638
      // 5da: ifne 628
      // 5dd: goto 5e7
      // 5e0: checkcast net/minecraft/class_151
      // 5e3: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e6: athrow
      // 5e7: dload 10
      // 5e9: dconst_0
      // 5ea: dcmpl
      // 5eb: aload 5
      // 5ed: ifnull 638
      // 5f0: goto 5fa
      // 5f3: checkcast net/minecraft/class_151
      // 5f6: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f9: athrow
      // 5fa: ifne 628
      // 5fd: goto 607
      // 600: checkcast net/minecraft/class_151
      // 603: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 606: athrow
      // 607: dload 12
      // 609: dconst_0
      // 60a: dcmpl
      // 60b: aload 5
      // 60d: ifnull 638
      // 610: goto 61a
      // 613: checkcast net/minecraft/class_151
      // 616: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 619: athrow
      // 61a: ifne 628
      // 61d: goto 627
      // 620: checkcast net/minecraft/class_151
      // 623: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 626: athrow
      // 627: return
      // 628: aload 1
      // 629: checkcast org/rusherhack/client/impl/j
      // 62c: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 62f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 632: checkcast org/rusherhack/client/impl/C_038C
      // 635: invokestatic org/rusherhack/client/impl/C_038C.ordinal ()I
      // 638: lookupswitch 80 2 1 28 2 63
      // 654: aload 1
      // 655: bipush 0
      // 656: ifne 674
      // 659: bipush 5
      // 65a: bipush 2
      // 65b: ishr
      // 65c: dup
      // 65d: dup
      // 65e: pop2
      // 65f: istore 37
      // 661: checkcast org/rusherhack/client/impl/j
      // 664: iload 37
      // 666: putfield org/rusherhack/client/impl/j.Ƴ I
      // 669: aload 0
      // 66a: goto 689
      // 66d: checkcast net/minecraft/class_151
      // 670: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 673: athrow
      // 674: goto 655
      // 677: aload 1
      // 678: bipush 2
      // 679: bipush 3
      // 67a: ixor
      // 67b: dup
      // 67c: dup
      // 67d: pop2
      // 67e: istore 38
      // 680: checkcast org/rusherhack/client/impl/j
      // 683: iload 38
      // 685: putfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 688: aload 0
      // 689: checkcast org/rusherhack/client/api/accessors/packet/IMixinClientboundExplodePacket
      // 68c: astore 14
      // 68e: new net/minecraft/class_243
      // 691: aload 14
      // 693: dup_x1
      // 694: dup
      // 695: pop2
      // 696: dup
      // 697: dload 8
      // 699: aload 1
      // 69a: checkcast org/rusherhack/client/impl/j
      // 69d: getfield org/rusherhack/client/impl/j.Rusherhack$116 Lorg/rusherhack/core/setting/NumberSetting;
      // 6a0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6a3: checkcast java/lang/Integer
      // 6a6: invokestatic java/lang/Integer.intValue ()I
      // 6a9: i2f
      // 6aa: ldc_w 100.0
      // 6ad: fdiv
      // 6ae: f2d
      // 6af: dmul
      // 6b0: dload 10
      // 6b2: aload 1
      // 6b3: checkcast org/rusherhack/client/impl/j
      // 6b6: getfield org/rusherhack/client/impl/j.BindManagerBaseImpl Lorg/rusherhack/core/setting/NumberSetting;
      // 6b9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6bc: checkcast java/lang/Integer
      // 6bf: invokestatic java/lang/Integer.intValue ()I
      // 6c2: i2f
      // 6c3: ldc_w 100.0
      // 6c6: fdiv
      // 6c7: f2d
      // 6c8: dmul
      // 6c9: dload 12
      // 6cb: aload 1
      // 6cc: checkcast org/rusherhack/client/impl/j
      // 6cf: getfield org/rusherhack/client/impl/j.Rusherhack$116 Lorg/rusherhack/core/setting/NumberSetting;
      // 6d2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6d5: checkcast java/lang/Integer
      // 6d8: invokestatic java/lang/Integer.intValue ()I
      // 6db: i2f
      // 6dc: ldc_w 100.0
      // 6df: fdiv
      // 6e0: f2d
      // 6e1: dmul
      // 6e2: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 6e5: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // 6e8: checkcast java/util/Optional
      // 6eb: invokestatic org/rusherhack/client/api/accessors/packet/IMixinClientboundExplodePacket.setPlayerKnockback (Ljava/util/Optional;)V
      // 6ee: return
      // 6ef: aload 1
      // 6f0: bipush 3
      // 6f1: bipush 4
      // 6f2: iand
      // 6f3: bipush 1
      // 6f4: dup
      // 6f5: pop2
      // 6f6: istore 39
      // 6f8: checkcast org/rusherhack/client/impl/j
      // 6fb: iload 39
      // 6fd: putfield org/rusherhack/client/impl/j.Ʉ Z
      // 700: return
   }

   @Subscribe(priority = 1000)
   private void NumberSetting$2(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/j
      // 00d: getfield org/rusherhack/client/impl/j.p Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast org/rusherhack/client/impl/C_038C
      // 016: invokestatic org/rusherhack/client/impl/C_038C.ordinal ()I
      // 019: tableswitch 719 1 3 27 379 457
      // 034: aload 1
      // 035: goto 03f
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: bipush 0
      // 040: ifne 03f
      // 043: checkcast org/rusherhack/client/impl/j
      // 046: getfield org/rusherhack/client/impl/j.Ƴ I
      // 049: aload 4
      // 04b: ifnull 08e
      // 04e: goto 058
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: ifle 2e8
      // 05b: goto 065
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: aload 1
      // 066: aload 4
      // 068: ifnull 0ad
      // 06b: goto 075
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: checkcast org/rusherhack/client/impl/j
      // 078: getfield org/rusherhack/client/impl/j.GoalBlock Lorg/rusherhack/core/setting/BooleanSetting;
      // 07b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07e: checkcast java/lang/Boolean
      // 081: invokestatic java/lang/Boolean.booleanValue ()Z
      // 084: goto 08e
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: ifeq 0ac
      // 091: invokestatic java/lang/System.currentTimeMillis ()J
      // 094: ldc_w " sent 1"
      // 097: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 09c: checkcast java/lang/String
      // 09f: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 0a2: goto 0ac
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: checkcast org/rusherhack/client/impl/j
      // 0b0: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 0b3: ifnull 162
      // 0b6: new net/minecraft/class_2828$class_2830
      // 0b9: dup
      // 0ba: aload 1
      // 0bb: checkcast org/rusherhack/client/impl/j
      // 0be: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 0c1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c4: checkcast net/minecraft/class_310
      // 0c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ca: invokestatic net/minecraft/class_746.method_23317 ()D
      // 0cd: invokestatic net/minecraft/class_2828.method_12269 (D)D
      // 0d0: aload 1
      // 0d1: checkcast org/rusherhack/client/impl/j
      // 0d4: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 0d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0da: checkcast net/minecraft/class_310
      // 0dd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e0: invokestatic net/minecraft/class_746.method_23318 ()D
      // 0e3: invokestatic net/minecraft/class_2828.method_12268 (D)D
      // 0e6: aload 1
      // 0e7: checkcast org/rusherhack/client/impl/j
      // 0ea: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 0ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f0: checkcast net/minecraft/class_310
      // 0f3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f6: invokestatic net/minecraft/class_746.method_23321 ()D
      // 0f9: invokestatic net/minecraft/class_2828.method_12274 (D)D
      // 0fc: aload 1
      // 0fd: checkcast org/rusherhack/client/impl/j
      // 100: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 103: getstatic org/rusherhack/client/C_045F.EventCancellable$4 Lorg/rusherhack/client/C_045F;
      // 106: invokestatic org/rusherhack/client/C_045F.А ()Lorg/rusherhack/client/impl/RotationManagerImpl;
      // 109: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 10c: getfield org/rusherhack/client/impl/RotationManagerImpl.Module_B413A4 F
      // 10f: invokestatic net/minecraft/class_2828.method_12271 (F)F
      // 112: aload 1
      // 113: checkcast org/rusherhack/client/impl/j
      // 116: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 119: getstatic org/rusherhack/client/C_045F.EventCancellable$4 Lorg/rusherhack/client/C_045F;
      // 11c: invokestatic org/rusherhack/client/C_045F.А ()Lorg/rusherhack/client/impl/RotationManagerImpl;
      // 11f: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 122: getfield org/rusherhack/client/impl/RotationManagerImpl.C_0171 F
      // 125: invokestatic net/minecraft/class_2828.method_12270 (F)F
      // 128: aload 1
      // 129: checkcast org/rusherhack/client/impl/j
      // 12c: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 12f: invokestatic net/minecraft/class_2828.method_12273 ()Z
      // 132: aload 1
      // 133: checkcast org/rusherhack/client/impl/j
      // 136: getfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 139: invokestatic net/minecraft/class_2828.method_61225 ()Z
      // 13c: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // 13f: astore 0
      // 140: aload 1
      // 141: aload 0
      // 142: astore 9
      // 144: checkcast org/rusherhack/client/impl/j
      // 147: aload 9
      // 149: putfield org/rusherhack/client/impl/j.Ц Lnet/minecraft/class_2828;
      // 14c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14f: checkcast net/minecraft/class_310
      // 152: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 155: checkcast net/minecraft/class_746
      // 158: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 15b: aload 0
      // 15c: checkcast net/minecraft/class_2596
      // 15f: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 162: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 165: checkcast net/minecraft/class_310
      // 168: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 16b: checkcast net/minecraft/class_746
      // 16e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 171: new net/minecraft/class_2846
      // 174: dup
      // 175: getstatic net/minecraft/class_2846$class_2847.field_12973 Lnet/minecraft/class_2846$class_2847;
      // 178: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17b: checkcast net/minecraft/class_310
      // 17e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 181: invokestatic net/minecraft/class_746.method_24515 ()Lnet/minecraft/class_2338;
      // 184: invokestatic net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 187: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 18a: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 18d: checkcast net/minecraft/class_2596
      // 190: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 193: return
      // 194: aload 1
      // 195: aload 4
      // 197: ifnull 1d1
      // 19a: checkcast org/rusherhack/client/impl/j
      // 19d: getfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 1a0: ifle 1d0
      // 1a3: goto 1ad
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: dup
      // 1af: checkcast org/rusherhack/client/impl/j
      // 1b2: getfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 1b5: bipush 3
      // 1b6: bipush 1
      // 1b7: ishr
      // 1b8: dup
      // 1b9: dup
      // 1ba: pop2
      // 1bb: isub
      // 1bc: istore 10
      // 1be: checkcast org/rusherhack/client/impl/j
      // 1c1: iload 10
      // 1c3: putfield org/rusherhack/client/impl/j.Rusherhack$118 I
      // 1c6: goto 1d0
      // 1c9: checkcast net/minecraft/class_151
      // 1cc: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cf: athrow
      // 1d0: aload 1
      // 1d1: bipush 5
      // 1d2: bipush 3
      // 1d3: ishr
      // 1d4: bipush 1
      // 1d5: dup
      // 1d6: pop2
      // 1d7: istore 11
      // 1d9: checkcast org/rusherhack/client/impl/j
      // 1dc: iload 11
      // 1de: putfield org/rusherhack/client/impl/j.ResizeableHudElementImpl4 Z
      // 1e1: return
      // 1e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e5: checkcast net/minecraft/class_310
      // 1e8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1eb: checkcast net/minecraft/class_746
      // 1ee: getfield net/minecraft/class_746.field_6235 I
      // 1f1: aload 4
      // 1f3: ifnull 2bd
      // 1f6: ifle 2b6
      // 1f9: goto 203
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 206: checkcast net/minecraft/class_310
      // 209: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 20c: checkcast net/minecraft/class_746
      // 20f: getfield net/minecraft/class_746.field_6235 I
      // 212: aload 4
      // 214: ifnull 2bd
      // 217: goto 221
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: bipush 10
      // 223: bipush 1
      // 224: dup
      // 225: pop2
      // 226: if_icmpge 2b6
      // 229: goto 233
      // 22c: checkcast net/minecraft/class_151
      // 22f: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 232: athrow
      // 233: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 236: checkcast net/minecraft/class_310
      // 239: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 23c: invokestatic net/minecraft/class_746.method_5624 ()Z
      // 23f: aload 4
      // 241: ifnull 29c
      // 244: goto 24e
      // 247: checkcast net/minecraft/class_151
      // 24a: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24d: athrow
      // 24e: ifne 281
      // 251: goto 25b
      // 254: checkcast net/minecraft/class_151
      // 257: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25a: athrow
      // 25b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25e: checkcast net/minecraft/class_310
      // 261: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 264: aload 1
      // 265: bipush 2
      // 266: bipush 3
      // 267: ixor
      // 268: dup
      // 269: dup
      // 26a: pop2
      // 26b: dup_x1
      // 26c: istore 12
      // 26e: checkcast org/rusherhack/client/impl/j
      // 271: iload 12
      // 273: putfield org/rusherhack/client/impl/j.JsonConfigurationImpl Z
      // 276: invokestatic net/minecraft/class_746.method_5728 (Z)V
      // 279: return
      // 27a: checkcast net/minecraft/class_151
      // 27d: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 280: athrow
      // 281: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 284: checkcast net/minecraft/class_310
      // 287: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28a: aload 4
      // 28c: ifnull 2b2
      // 28f: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 292: goto 29c
      // 295: checkcast net/minecraft/class_151
      // 298: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29b: athrow
      // 29c: ifeq 2e8
      // 29f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a2: checkcast net/minecraft/class_310
      // 2a5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a8: goto 2b2
      // 2ab: checkcast net/minecraft/class_151
      // 2ae: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b1: athrow
      // 2b2: invokestatic net/minecraft/class_746.method_6043 ()V
      // 2b5: return
      // 2b6: aload 1
      // 2b7: checkcast org/rusherhack/client/impl/j
      // 2ba: getfield org/rusherhack/client/impl/j.JsonConfigurationImpl Z
      // 2bd: ifeq 2e8
      // 2c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c3: checkcast net/minecraft/class_310
      // 2c6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c9: aload 1
      // 2ca: bipush 3
      // 2cb: bipush 4
      // 2cc: iand
      // 2cd: bipush 1
      // 2ce: dup
      // 2cf: pop2
      // 2d0: dup_x1
      // 2d1: istore 13
      // 2d3: checkcast org/rusherhack/client/impl/j
      // 2d6: iload 13
      // 2d8: putfield org/rusherhack/client/impl/j.JsonConfigurationImpl Z
      // 2db: invokestatic net/minecraft/class_746.method_5728 (Z)V
      // 2de: goto 2e8
      // 2e1: checkcast net/minecraft/class_151
      // 2e4: invokestatic org/rusherhack/client/impl/j.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e7: athrow
      // 2e8: return
   }

   @Override
   public void onEnable() {
      int var10002 = 2 & 5;
      boolean var10004 = true;
      int var7;
      int var10001 = var7 = var10002;
      this.Rusherhack$118 = var7;
      int var8 = var10001;
      this.Ƴ = var8;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      int var9;
      var10002 = var9 = var10003;
      this.Ʉ = (var9 != 0);
      int var10;
      var10001 = var10 = var10002;
      this.ResizeableHudElementImpl4 = (var10 != 0);
      int var11 = var10001;
      this.JsonConfigurationImpl = (var11 != 0);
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
