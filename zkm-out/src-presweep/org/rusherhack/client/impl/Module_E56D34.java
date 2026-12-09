package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_E56D34 extends ToggleableModule {
   private final BooleanSetting C_015E;
   public final BooleanSetting Module_B25C0B;
   private final BooleanSetting c;
   public static Module_E56D34 կ;
   private static final Map f = new HashMap(13);

   @Subscribe
   private void C_01F9(EventPacket$Send param1) {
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
      // 000: invokestatic org/rusherhack/client/impl/AutoEat.Ō ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 00c: dup
      // 00d: astore 6
      // 00f: instanceof net/minecraft/class_2815
      // 012: iload 4
      // 014: ifne 0a0
      // 017: ifeq 087
      // 01a: goto 024
      // 01d: checkcast net/minecraft/class_151
      // 020: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 023: athrow
      // 024: aload 6
      // 026: checkcast net/minecraft/class_2815
      // 029: invokestatic net/minecraft/class_2815.method_36168 ()I
      // 02c: iload 4
      // 02e: ifne 063
      // 031: goto 03b
      // 034: checkcast net/minecraft/class_151
      // 037: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03a: athrow
      // 03b: ifeq 075
      // 03e: goto 048
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 5
      // 04a: checkcast org/rusherhack/client/impl/Module_E56D34
      // 04d: getfield org/rusherhack/client/impl/Module_E56D34.c Lorg/rusherhack/core/setting/BooleanSetting;
      // 050: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 053: checkcast java/lang/Boolean
      // 056: invokestatic java/lang/Boolean.booleanValue ()Z
      // 059: goto 063
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: iload 4
      // 065: ifne 0a0
      // 068: ifeq 087
      // 06b: goto 075
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 1
      // 076: bipush 3
      // 077: bipush 5
      // 078: iand
      // 079: dup
      // 07a: dup
      // 07b: pop2
      // 07c: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 07f: return
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: aload 1
      // 088: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 08b: dup
      // 08c: astore 6
      // 08e: iload 4
      // 090: ifne 0a5
      // 093: instanceof net/minecraft/class_2813
      // 096: goto 0a0
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: ifeq 3ae
      // 0a3: aload 6
      // 0a5: checkcast net/minecraft/class_2813
      // 0a8: dup
      // 0a9: astore 0
      // 0aa: invokestatic net/minecraft/class_2813.comp_3842 ()I
      // 0ad: iload 4
      // 0af: ifne 0cb
      // 0b2: ifeq 0c0
      // 0b5: goto 0bf
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: return
      // 0c0: getstatic org/rusherhack/client/impl/Ó.Module_8A8ADC [I
      // 0c3: aload 0
      // 0c4: invokestatic net/minecraft/class_2813.comp_3846 ()Lnet/minecraft/class_1713;
      // 0c7: invokestatic net/minecraft/class_1713.ordinal ()I
      // 0ca: iaload
      // 0cb: tableswitch 739 1 3 25 346 575
      // 0e4: aload 5
      // 0e6: bipush 0
      // 0e7: ifne 307
      // 0ea: checkcast org/rusherhack/client/impl/Module_E56D34
      // 0ed: getfield org/rusherhack/client/impl/Module_E56D34.C_015E Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f3: checkcast java/lang/Boolean
      // 0f6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0f9: iload 4
      // 0fb: ifne 123
      // 0fe: goto 108
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: ifeq 15f
      // 10b: goto 115
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: aload 0
      // 116: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 119: goto 123
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: bipush 9
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: iload 4
      // 12a: ifne 14d
      // 12d: if_icmplt 15f
      // 130: goto 13a
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: aload 0
      // 13b: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 13e: bipush 45
      // 140: bipush 1
      // 141: dup
      // 142: pop2
      // 143: goto 14d
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: iload 4
      // 14f: ifne 162
      // 152: if_icmplt 160
      // 155: goto 15f
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: return
      // 160: bipush -1
      // 161: bipush 1
      // 162: dup
      // 163: pop2
      // 164: istore 6
      // 166: bipush 2
      // 167: bipush 3
      // 168: ixor
      // 169: dup
      // 16a: dup
      // 16b: pop2
      // 16c: dup
      // 16d: istore 7
      // 16f: bipush 5
      // 170: bipush 1
      // 171: dup
      // 172: pop2
      // 173: if_icmpge 1cb
      // 176: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 179: checkcast net/minecraft/class_310
      // 17c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 17f: checkcast net/minecraft/class_746
      // 182: getfield net/minecraft/class_746.field_7498 Lnet/minecraft/class_1723;
      // 185: iload 7
      // 187: invokestatic net/minecraft/class_1723.method_7611 (I)Lnet/minecraft/class_1735;
      // 18a: invokestatic net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 18d: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 190: iload 4
      // 192: ifne 1cd
      // 195: goto 19f
      // 198: checkcast net/minecraft/class_151
      // 19b: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19e: athrow
      // 19f: iload 4
      // 1a1: ifne 1c8
      // 1a4: goto 1ae
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: ifeq 1c3
      // 1b1: goto 1bb
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: iload 7
      // 1bd: dup
      // 1be: istore 6
      // 1c0: goto 1cd
      // 1c3: iinc 7 1
      // 1c6: iload 7
      // 1c8: goto 16f
      // 1cb: iload 6
      // 1cd: bipush -1
      // 1ce: bipush 1
      // 1cf: dup
      // 1d0: pop2
      // 1d1: if_icmpne 1dc
      // 1d4: return
      // 1d5: checkcast net/minecraft/class_151
      // 1d8: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1db: athrow
      // 1dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1df: checkcast net/minecraft/class_310
      // 1e2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e5: checkcast net/minecraft/class_746
      // 1e8: getfield net/minecraft/class_746.field_7498 Lnet/minecraft/class_1723;
      // 1eb: aload 0
      // 1ec: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 1ef: invokestatic net/minecraft/class_1723.method_7611 (I)Lnet/minecraft/class_1735;
      // 1f2: invokestatic net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 1f5: checkcast net/minecraft/class_1799
      // 1f8: invokestatic org/rusherhack/client/api/utils/ItemUtils.isArmor (Lnet/minecraft/class_1799;)Z
      // 1fb: iload 4
      // 1fd: ifne 21a
      // 200: ifeq 20e
      // 203: goto 20d
      // 206: checkcast net/minecraft/class_151
      // 209: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20c: athrow
      // 20d: return
      // 20e: aload 1
      // 20f: bipush 5
      // 210: bipush 2
      // 211: ishr
      // 212: dup
      // 213: dup
      // 214: pop2
      // 215: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 218: iload 6
      // 21a: aload 0
      // 21b: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 21e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 221: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 224: return
      // 225: aload 5
      // 227: checkcast org/rusherhack/client/impl/Module_E56D34
      // 22a: getfield org/rusherhack/client/impl/Module_E56D34.Module_B25C0B Lorg/rusherhack/core/setting/BooleanSetting;
      // 22d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 230: checkcast java/lang/Boolean
      // 233: invokestatic java/lang/Boolean.booleanValue ()Z
      // 236: iload 4
      // 238: ifne 256
      // 23b: ifeq 291
      // 23e: goto 248
      // 241: checkcast net/minecraft/class_151
      // 244: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 247: athrow
      // 248: aload 0
      // 249: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 24c: goto 256
      // 24f: checkcast net/minecraft/class_151
      // 252: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 255: athrow
      // 256: bipush 5
      // 257: bipush 1
      // 258: dup
      // 259: pop2
      // 25a: iload 4
      // 25c: ifne 28e
      // 25f: if_icmplt 291
      // 262: goto 26c
      // 265: checkcast net/minecraft/class_151
      // 268: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26b: athrow
      // 26c: aload 0
      // 26d: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 270: iload 4
      // 272: ifne 29b
      // 275: goto 27f
      // 278: checkcast net/minecraft/class_151
      // 27b: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27e: athrow
      // 27f: bipush 9
      // 281: bipush 1
      // 282: dup
      // 283: pop2
      // 284: goto 28e
      // 287: checkcast net/minecraft/class_151
      // 28a: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28d: athrow
      // 28e: if_icmplt 292
      // 291: return
      // 292: aload 5
      // 294: aload 0
      // 295: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 298: invokestatic org/rusherhack/client/impl/Module_E56D34.Ľ (I)Z
      // 29b: iload 4
      // 29d: ifne 2cb
      // 2a0: ifeq 2ae
      // 2a3: goto 2ad
      // 2a6: checkcast net/minecraft/class_151
      // 2a9: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ac: athrow
      // 2ad: return
      // 2ae: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/class_1799.method_7960 ()Z, (Lnet/minecraft/class_1799;)Z ]
      // 2b3: bipush 1
      // 2b4: dup
      // 2b5: pop2
      // 2b6: bipush 3
      // 2b7: bipush 1
      // 2b8: ishr
      // 2b9: dup
      // 2ba: dup_x1
      // 2bb: dup
      // 2bc: pop2
      // 2bd: istore 12
      // 2bf: istore 13
      // 2c1: checkcast java/util/function/Predicate
      // 2c4: iload 13
      // 2c6: iload 12
      // 2c8: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 2cb: dup
      // 2cc: istore 6
      // 2ce: bipush -1
      // 2cf: bipush 1
      // 2d0: dup
      // 2d1: pop2
      // 2d2: iload 4
      // 2d4: ifne 303
      // 2d7: if_icmpne 2e5
      // 2da: goto 2e4
      // 2dd: checkcast net/minecraft/class_151
      // 2e0: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e3: athrow
      // 2e4: return
      // 2e5: aload 1
      // 2e6: bipush 3
      // 2e7: bipush 1
      // 2e8: ishr
      // 2e9: dup
      // 2ea: dup
      // 2eb: pop2
      // 2ec: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 2ef: iload 6
      // 2f1: bipush 5
      // 2f2: bipush 3
      // 2f3: ishr
      // 2f4: bipush 1
      // 2f5: dup
      // 2f6: pop2
      // 2f7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 2fa: iload 6
      // 2fc: aload 0
      // 2fd: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 300: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 303: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 306: return
      // 307: goto 0e6
      // 30a: aload 5
      // 30c: checkcast org/rusherhack/client/impl/Module_E56D34
      // 30f: getfield org/rusherhack/client/impl/Module_E56D34.Module_B25C0B Lorg/rusherhack/core/setting/BooleanSetting;
      // 312: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 315: checkcast java/lang/Boolean
      // 318: invokestatic java/lang/Boolean.booleanValue ()Z
      // 31b: iload 4
      // 31d: ifne 33b
      // 320: ifeq 376
      // 323: goto 32d
      // 326: checkcast net/minecraft/class_151
      // 329: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32c: athrow
      // 32d: aload 0
      // 32e: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 331: goto 33b
      // 334: checkcast net/minecraft/class_151
      // 337: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33a: athrow
      // 33b: bipush 5
      // 33c: bipush 1
      // 33d: dup
      // 33e: pop2
      // 33f: iload 4
      // 341: ifne 373
      // 344: if_icmplt 376
      // 347: goto 351
      // 34a: checkcast net/minecraft/class_151
      // 34d: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 350: athrow
      // 351: aload 0
      // 352: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 355: iload 4
      // 357: ifne 380
      // 35a: goto 364
      // 35d: checkcast net/minecraft/class_151
      // 360: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 363: athrow
      // 364: bipush 9
      // 366: bipush 1
      // 367: dup
      // 368: pop2
      // 369: goto 373
      // 36c: checkcast net/minecraft/class_151
      // 36f: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 372: athrow
      // 373: if_icmplt 377
      // 376: return
      // 377: aload 5
      // 379: aload 0
      // 37a: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 37d: invokestatic org/rusherhack/client/impl/Module_E56D34.Ľ (I)Z
      // 380: iload 4
      // 382: ifne 3a4
      // 385: ifeq 393
      // 388: goto 392
      // 38b: checkcast net/minecraft/class_151
      // 38e: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 391: athrow
      // 392: return
      // 393: aload 1
      // 394: bipush 5
      // 395: bipush 2
      // 396: ishr
      // 397: dup
      // 398: dup
      // 399: pop2
      // 39a: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 39d: aload 0
      // 39e: invokestatic net/minecraft/class_2813.comp_3845 ()B
      // 3a1: invokestatic org/rusherhack/client/api/utils/InventoryUtils.hotbarToInvSlot (I)I
      // 3a4: aload 0
      // 3a5: invokestatic net/minecraft/class_2813.comp_3844 ()S
      // 3a8: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 3ab: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 3ae: return
   }

   public Module_E56D34() {
      super(CommandUtils.$("\u0015b,S?X"), CommandUtils.$("i\"M)\u0001$U(L>\u0001$OmX\"T?\u0001.S,G9H#FmU,C!DmR!N9R"), ModuleCategory.PLAYER);
      String var10008 = CommandUtils.$("\u000e@#B(M");
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      this.c = new BooleanSetting(var10008, Boolean.valueOf((var10009 != 0)));
      String var10007 = CommandUtils.$("\u001eI$G9b!H.J");
      int var6 = 3 >> 2;
      boolean var10010 = true;
      this.C_015E = new BooleanSetting(var10007, Boolean.valueOf((var6 != 0)));
      String var10006 = CommandUtils.$("\fS N?r!N9R");
      int var5 = 3 >> 2;
      boolean var7 = true;
      this.Module_B25C0B = new BooleanSetting(var10006, Boolean.valueOf((var5 != 0)));
      կ = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = true;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = this.c;
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = this.C_015E;
      boolean var4 = true;
      var10001[2] = this.Module_B25C0B;
      Module.registerSettings(var10001);
   }

   private boolean Ľ(int var1) {
      int var4 = AutoEat.Rusherhack$107();
      class_1723.method_7611((int)var1);
      class_1799 var6 = class_1735.method_7677();
      boolean var10003 = class_1799.method_7960();
      if (var4 != 0) {
         label27:
         if (!var10003) {
            class_1304 var7 = (class_1304)var1;
            if (var4 != 0) {
               var7 = InventoryUtils.getEquipmentSlot((int)var1);
               if (Globals.mc.field_1724 == class_746.method_32326(var6)) {
                  break label27;
               }

               boolean var10004 = false;
               boolean var10006 = true;
            }

            return (boolean)var7;
         }

         var10003 = true;
         boolean var10005 = true;
      }

      return var10003;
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
