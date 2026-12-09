package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1914;
import net.minecraft.class_2371;
import net.minecraft.class_2561;
import net.minecraft.class_3850;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_492;
import net.minecraft.class_5250;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_9304;
import net.minecraft.class_4185.class_4241;
import net.minecraft.class_4185.class_7840;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_C1821F extends ToggleableModule {
   private final BooleanSetting C_045C;
   private class_3850 Ŧ;
   private int Module_77BB41;
   private final NumberSetting<Float> У;
   private class_4185 Rusherhack$123;
   private final BooleanSetting ȑ;
   public final Rusherhack$123 EventCancellableImpl5;
   private final EnumSetting<f> C_0449 = new EnumSetting<>(CommandException.$("w}^w"), f.WHITELIST);
   public static Module_C1821F ǣ;
   public final Int2ObjectMap<Rusherhack$98> C_0121;
   private final BooleanSetting Rusherhack$9;
   private final Timer Module_6562B6;
   private String C_026D;
   private final BooleanSetting Module_5A0BAB;
   private final NumberSetting<Integer> g;
   private static final long a = 123323743320594L;
   private static final Map e = new HashMap(13);
   private static final long k;

   @Subscribe
   public void Module_B25C0B(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Lorg/rusherhack/client/impl/Module_C1821F;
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
      // 000: getstatic org/rusherhack/client/impl/Module_C1821F.a J
      // 003: ldc2_w 81808298467773
      // 006: lxor
      // 007: lstore 2
      // 008: invokestatic org/rusherhack/client/impl/RusherhackImpl33.Ӆ ()I
      // 00b: istore 4
      // 00d: aload 0
      // 00e: astore 5
      // 010: aload 5
      // 012: checkcast org/rusherhack/client/impl/Module_C1821F
      // 015: getfield org/rusherhack/client/impl/Module_C1821F.Rusherhack$123 Lnet/minecraft/class_4185;
      // 018: iload 4
      // 01a: ifeq 124
      // 01d: ifnull 119
      // 020: goto 02a
      // 023: checkcast net/minecraft/class_151
      // 026: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 029: athrow
      // 02a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02d: checkcast net/minecraft/class_310
      // 030: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 033: dup
      // 034: astore 0
      // 035: instanceof net/minecraft/class_492
      // 038: iload 4
      // 03a: ifeq 12a
      // 03d: ifeq 119
      // 040: goto 04a
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: aload 0
      // 04b: checkcast net/minecraft/class_492
      // 04e: astore 1
      // 04f: bipush -1
      // 050: bipush 1
      // 051: dup
      // 052: pop2
      // 053: istore 0
      // 054: aload 1
      // 055: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 058: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getTradeOfferButtons ()[Lnet/minecraft/class_492$class_493;
      // 05b: dup
      // 05c: astore 9
      // 05e: arraylength
      // 05f: istore 7
      // 061: bipush 5
      // 062: bipush 3
      // 063: ishr
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: dup
      // 068: istore 8
      // 06a: iload 7
      // 06c: if_icmpge 0b6
      // 06f: aload 9
      // 071: iload 8
      // 073: aaload
      // 074: dup
      // 075: astore 6
      // 077: invokestatic net/minecraft/class_492$class_493.method_25370 ()Z
      // 07a: iload 4
      // 07c: ifeq 12a
      // 07f: iload 4
      // 081: ifeq 0b3
      // 084: goto 08e
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: ifeq 0ae
      // 091: goto 09b
      // 094: checkcast net/minecraft/class_151
      // 097: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09a: athrow
      // 09b: aload 6
      // 09d: invokestatic net/minecraft/class_492$class_493.method_20228 ()I
      // 0a0: aload 1
      // 0a1: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 0a4: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getScrollOff ()I
      // 0a7: iadd
      // 0a8: istore 0
      // 0a9: aload 5
      // 0ab: goto 0b8
      // 0ae: iinc 8 1
      // 0b1: iload 8
      // 0b3: goto 06a
      // 0b6: aload 5
      // 0b8: checkcast org/rusherhack/client/impl/Module_C1821F
      // 0bb: getfield org/rusherhack/client/impl/Module_C1821F.Rusherhack$123 Lnet/minecraft/class_4185;
      // 0be: iload 0
      // 0bf: iload 4
      // 0c1: ifeq 10c
      // 0c4: iflt 10b
      // 0c7: goto 0d1
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: aload 1
      // 0d2: invokestatic net/minecraft/class_492.method_17577 ()Lnet/minecraft/class_1703;
      // 0d5: checkcast net/minecraft/class_1728
      // 0d8: invokestatic net/minecraft/class_1728.method_17438 ()Lnet/minecraft/class_1916;
      // 0db: invokestatic net/minecraft/class_1916.size ()I
      // 0de: iload 0
      // 0df: iload 4
      // 0e1: ifeq 10d
      // 0e4: goto 0ee
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: if_icmple 10b
      // 0f1: goto 0fb
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 4
      // 0fc: bipush 5
      // 0fd: ixor
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: goto 10f
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: bipush 0
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: istore 18
      // 111: checkcast net/minecraft/class_4185
      // 114: iload 18
      // 116: putfield net/minecraft/class_4185.field_22763 Z
      // 119: aload 5
      // 11b: checkcast org/rusherhack/client/impl/Module_C1821F
      // 11e: getfield org/rusherhack/client/impl/Module_C1821F.Rusherhack$9 Lorg/rusherhack/core/setting/BooleanSetting;
      // 121: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 124: checkcast java/lang/Boolean
      // 127: invokestatic java/lang/Boolean.booleanValue ()Z
      // 12a: ifeq 551
      // 12d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 130: checkcast net/minecraft/class_310
      // 133: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 136: iload 4
      // 138: ifeq 55a
      // 13b: goto 145
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: ifnonnull 551
      // 148: goto 152
      // 14b: checkcast net/minecraft/class_151
      // 14e: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 151: athrow
      // 152: new it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap
      // 155: dup
      // 156: invokespecial it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.<init> ()V
      // 159: astore 1
      // 15a: aload 5
      // 15c: iload 4
      // 15e: ifeq 186
      // 161: checkcast org/rusherhack/client/impl/Module_C1821F
      // 164: getfield org/rusherhack/client/impl/Module_C1821F.C_0449 Lorg/rusherhack/core/setting/EnumSetting;
      // 167: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16a: getstatic org/rusherhack/client/impl/f.WHITELIST Lorg/rusherhack/client/impl/f;
      // 16d: if_acmpne 1c6
      // 170: goto 17a
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 5
      // 17c: goto 186
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: checkcast org/rusherhack/client/impl/Module_C1821F
      // 189: getfield org/rusherhack/client/impl/Module_C1821F.EventCancellableImpl5 Lorg/rusherhack/client/impl/Rusherhack$123;
      // 18c: invokestatic org/rusherhack/client/impl/JsonConfigurationImpl.ɖ ()Ljava/util/List;
      // 18f: invokestatic java/util/List.isEmpty ()Z
      // 192: iload 4
      // 194: ifeq 1c4
      // 197: ifeq 1c6
      // 19a: goto 1a4
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: aload 1
      // 1a5: getstatic org/rusherhack/client/impl/C_01B2.EMPTY_WHITELIST Lorg/rusherhack/client/impl/C_01B2;
      // 1a8: bipush 4
      // 1a9: bipush 5
      // 1aa: ixor
      // 1ab: dup
      // 1ac: dup
      // 1ad: pop2
      // 1ae: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 1b1: aload 5
      // 1b3: aload 1
      // 1b4: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap
      // 1b7: invokestatic org/rusherhack/client/impl/Module_C1821F.ό (Lit/unimi/dsi/fastutil/objects/Object2IntMap;)V
      // 1ba: goto 1c4
      // 1bd: checkcast net/minecraft/class_151
      // 1c0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c3: athrow
      // 1c4: pop
      // 1c5: return
      // 1c6: aconst_null
      // 1c7: astore 0
      // 1c8: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_C1821F.lambda$onUpdate$0 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 1cd: checkcast java/util/function/Predicate
      // 1d0: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities (Ljava/util/function/Predicate;)Ljava/util/List;
      // 1d3: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 1d6: dup
      // 1d7: astore 9
      // 1d9: invokestatic java/util/Iterator.hasNext ()Z
      // 1dc: ifeq 437
      // 1df: aload 9
      // 1e1: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 1e4: goto 1ee
      // 1e7: checkcast net/minecraft/class_151
      // 1ea: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ed: athrow
      // 1ee: checkcast net/minecraft/class_1297
      // 1f1: dup
      // 1f2: astore 7
      // 1f4: checkcast net/minecraft/class_1646
      // 1f7: dup
      // 1f8: astore 8
      // 1fa: invokestatic net/minecraft/class_1646.method_7231 ()Lnet/minecraft/class_3850;
      // 1fd: astore 6
      // 1ff: iload 4
      // 201: ifeq 551
      // 204: aload 5
      // 206: checkcast org/rusherhack/client/impl/Module_C1821F
      // 209: getfield org/rusherhack/client/impl/Module_C1821F.C_0121 Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 20c: aload 8
      // 20e: invokestatic net/minecraft/class_1646.method_5628 ()I
      // 211: iload 4
      // 213: ifeq 23d
      // 216: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.containsKey (I)Z
      // 219: ifeq 2dd
      // 21c: goto 226
      // 21f: checkcast net/minecraft/class_151
      // 222: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 225: athrow
      // 226: aload 5
      // 228: checkcast org/rusherhack/client/impl/Module_C1821F
      // 22b: getfield org/rusherhack/client/impl/Module_C1821F.C_0121 Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 22e: aload 8
      // 230: invokestatic net/minecraft/class_1646.method_5628 ()I
      // 233: goto 23d
      // 236: checkcast net/minecraft/class_151
      // 239: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23c: athrow
      // 23d: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.get (I)Ljava/lang/Object;
      // 240: checkcast org/rusherhack/client/impl/Rusherhack$98
      // 243: astore 10
      // 245: invokestatic java/lang/System.currentTimeMillis ()J
      // 248: aload 10
      // 24a: checkcast org/rusherhack/client/impl/Rusherhack$98
      // 24d: getfield org/rusherhack/client/impl/Rusherhack$98.Ԧ J
      // 250: lsub
      // 251: getstatic org/rusherhack/client/impl/Module_C1821F.k J
      // 254: lcmp
      // 255: ifgt 2cc
      // 258: aload 10
      // 25a: checkcast org/rusherhack/client/impl/Rusherhack$98
      // 25d: getfield org/rusherhack/client/impl/Rusherhack$98.Ƶ Lnet/minecraft/class_3850;
      // 260: dup
      // 261: astore 11
      // 263: iload 4
      // 265: ifeq 2dc
      // 268: invokestatic net/minecraft/class_3850.comp_3522 ()I
      // 26b: aload 6
      // 26d: invokestatic net/minecraft/class_3850.comp_3522 ()I
      // 270: if_icmpne 2cc
      // 273: goto 27d
      // 276: checkcast net/minecraft/class_151
      // 279: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27c: athrow
      // 27d: aload 11
      // 27f: invokestatic net/minecraft/class_3850.comp_3521 ()Lnet/minecraft/class_6880;
      // 282: iload 4
      // 284: ifeq 2dc
      // 287: goto 291
      // 28a: checkcast net/minecraft/class_151
      // 28d: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 290: athrow
      // 291: aload 6
      // 293: invokestatic net/minecraft/class_3850.comp_3521 ()Lnet/minecraft/class_6880;
      // 296: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 29b: ifeq 2cc
      // 29e: goto 2a8
      // 2a1: checkcast net/minecraft/class_151
      // 2a4: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a7: athrow
      // 2a8: getstatic org/rusherhack/client/impl/C_01B2.ALREADY_CHECKED Lorg/rusherhack/client/impl/C_01B2;
      // 2ab: astore 12
      // 2ad: aload 9
      // 2af: aload 12
      // 2b1: aload 1
      // 2b2: dup_x1
      // 2b3: aload 12
      // 2b5: bipush 3
      // 2b6: bipush 3
      // 2b7: ixor
      // 2b8: bipush 1
      // 2b9: dup
      // 2ba: pop2
      // 2bb: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I
      // 2be: bipush 5
      // 2bf: bipush 2
      // 2c0: ishr
      // 2c1: dup
      // 2c2: dup
      // 2c3: pop2
      // 2c4: iadd
      // 2c5: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 2c8: pop
      // 2c9: goto 1d9
      // 2cc: aload 5
      // 2ce: checkcast org/rusherhack/client/impl/Module_C1821F
      // 2d1: getfield org/rusherhack/client/impl/Module_C1821F.C_0121 Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 2d4: aload 8
      // 2d6: invokestatic net/minecraft/class_1646.method_5628 ()I
      // 2d9: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.remove (I)Ljava/lang/Object;
      // 2dc: pop
      // 2dd: aload 6
      // 2df: invokestatic net/minecraft/class_3850.comp_3521 ()Lnet/minecraft/class_6880;
      // 2e2: getstatic net/minecraft/class_3852.field_17051 Lnet/minecraft/class_5321;
      // 2e5: if_acmpne 30c
      // 2e8: getstatic org/rusherhack/client/impl/C_01B2.NO_PROFESSION Lorg/rusherhack/client/impl/C_01B2;
      // 2eb: astore 10
      // 2ed: aload 9
      // 2ef: aload 10
      // 2f1: aload 1
      // 2f2: dup_x1
      // 2f3: aload 10
      // 2f5: bipush 2
      // 2f6: bipush 5
      // 2f7: iand
      // 2f8: bipush 1
      // 2f9: dup
      // 2fa: pop2
      // 2fb: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I
      // 2fe: bipush 3
      // 2ff: bipush 1
      // 300: ishr
      // 301: dup
      // 302: dup
      // 303: pop2
      // 304: iadd
      // 305: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 308: pop
      // 309: goto 1d9
      // 30c: aload 7
      // 30e: iload 4
      // 310: ifeq 367
      // 313: checkcast net/minecraft/class_1297
      // 316: invokestatic org/rusherhack/client/Module_CC334E.Ʀ (Lnet/minecraft/class_1297;)F
      // 319: aload 5
      // 31b: checkcast org/rusherhack/client/impl/Module_C1821F
      // 31e: getfield org/rusherhack/client/impl/Module_C1821F.У Lorg/rusherhack/core/setting/NumberSetting;
      // 321: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 324: checkcast java/lang/Float
      // 327: invokestatic java/lang/Float.floatValue ()F
      // 32a: fcmpl
      // 32b: ifle 35c
      // 32e: goto 338
      // 331: checkcast net/minecraft/class_151
      // 334: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 337: athrow
      // 338: getstatic org/rusherhack/client/impl/C_01B2.OUT_OF_RANGE Lorg/rusherhack/client/impl/C_01B2;
      // 33b: astore 10
      // 33d: aload 9
      // 33f: aload 10
      // 341: aload 1
      // 342: dup_x1
      // 343: aload 10
      // 345: bipush 5
      // 346: bipush 3
      // 347: ishr
      // 348: bipush 1
      // 349: dup
      // 34a: pop2
      // 34b: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I
      // 34e: bipush 5
      // 34f: bipush 2
      // 350: ishr
      // 351: dup
      // 352: dup
      // 353: pop2
      // 354: iadd
      // 355: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 358: pop
      // 359: goto 1d9
      // 35c: getstatic net/minecraft/class_3853.field_17067 Ljava/util/Map;
      // 35f: aload 6
      // 361: invokestatic net/minecraft/class_3850.comp_3521 ()Lnet/minecraft/class_6880;
      // 364: invokestatic java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 367: checkcast it/unimi/dsi/fastutil/ints/Int2ObjectMap
      // 36a: dup
      // 36b: astore 10
      // 36d: iload 4
      // 36f: ifeq 381
      // 372: ifnull 387
      // 375: goto 37f
      // 378: checkcast net/minecraft/class_151
      // 37b: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37e: athrow
      // 37f: aload 10
      // 381: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.isEmpty ()Z
      // 384: ifeq 3ab
      // 387: getstatic org/rusherhack/client/impl/C_01B2.EMPTY_TRADE_MAP Lorg/rusherhack/client/impl/C_01B2;
      // 38a: astore 11
      // 38c: aload 9
      // 38e: aload 11
      // 390: aload 1
      // 391: dup_x1
      // 392: aload 11
      // 394: bipush 3
      // 395: bipush 2
      // 396: ishr
      // 397: bipush 1
      // 398: dup
      // 399: pop2
      // 39a: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I
      // 39d: bipush 3
      // 39e: bipush 1
      // 39f: ishr
      // 3a0: dup
      // 3a1: dup
      // 3a2: pop2
      // 3a3: iadd
      // 3a4: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 3a7: pop
      // 3a8: goto 1d9
      // 3ab: new java/util/ArrayList
      // 3ae: dup
      // 3af: invokespecial java/util/ArrayList.<init> ()V
      // 3b2: astore 11
      // 3b4: bipush 3
      // 3b5: bipush 2
      // 3b6: ishr
      // 3b7: bipush 1
      // 3b8: dup
      // 3b9: pop2
      // 3ba: dup
      // 3bb: istore 12
      // 3bd: aload 6
      // 3bf: invokestatic net/minecraft/class_3850.comp_3522 ()I
      // 3c2: if_icmpge 404
      // 3c5: aload 10
      // 3c7: iload 12
      // 3c9: bipush 2
      // 3ca: bipush 3
      // 3cb: ixor
      // 3cc: dup
      // 3cd: dup
      // 3ce: pop2
      // 3cf: iadd
      // 3d0: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.get (I)Ljava/lang/Object;
      // 3d3: checkcast [Lnet/minecraft/class_3853$class_1652;
      // 3d6: dup
      // 3d7: astore 13
      // 3d9: iload 4
      // 3db: ifeq 1ee
      // 3de: ifnull 3fc
      // 3e1: aload 11
      // 3e3: aload 13
      // 3e5: checkcast [Ljava/lang/Object;
      // 3e8: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 3eb: checkcast java/util/Collection
      // 3ee: invokestatic java/util/List.addAll (Ljava/util/Collection;)Z
      // 3f1: pop
      // 3f2: goto 3fc
      // 3f5: checkcast net/minecraft/class_151
      // 3f8: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3fb: athrow
      // 3fc: iinc 12 1
      // 3ff: iload 12
      // 401: goto 3bd
      // 404: aload 11
      // 406: invokestatic java/util/List.isEmpty ()Z
      // 409: ifeq 430
      // 40c: getstatic org/rusherhack/client/impl/C_01B2.EMPTY_TRADE_LIST Lorg/rusherhack/client/impl/C_01B2;
      // 40f: astore 12
      // 411: aload 9
      // 413: aload 12
      // 415: aload 1
      // 416: dup_x1
      // 417: aload 12
      // 419: bipush 5
      // 41a: bipush 3
      // 41b: ishr
      // 41c: bipush 1
      // 41d: dup
      // 41e: pop2
      // 41f: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.getOrDefault (Ljava/lang/Object;I)I
      // 422: bipush 3
      // 423: bipush 5
      // 424: iand
      // 425: dup
      // 426: dup
      // 427: pop2
      // 428: iadd
      // 429: invokestatic it/unimi/dsi/fastutil/objects/Object2IntMap.put (Ljava/lang/Object;I)I
      // 42c: pop
      // 42d: goto 1d9
      // 430: aload 8
      // 432: dup
      // 433: astore 0
      // 434: goto 438
      // 437: aload 0
      // 438: ifnull 511
      // 43b: aload 5
      // 43d: checkcast org/rusherhack/client/impl/Module_C1821F
      // 440: getfield org/rusherhack/client/impl/Module_C1821F.C_045C Lorg/rusherhack/core/setting/BooleanSetting;
      // 443: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 446: checkcast java/lang/Boolean
      // 449: invokestatic java/lang/Boolean.booleanValue ()Z
      // 44c: iload 4
      // 44e: ifeq 4b5
      // 451: goto 45b
      // 454: checkcast net/minecraft/class_151
      // 457: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45a: athrow
      // 45b: ifeq 499
      // 45e: goto 468
      // 461: checkcast net/minecraft/class_151
      // 464: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 467: athrow
      // 468: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 46b: aload 0
      // 46c: checkcast net/minecraft/class_1297
      // 46f: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_1297;)V
      // 472: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 475: aload 0
      // 476: checkcast net/minecraft/class_1297
      // 479: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_1297;)Z
      // 47c: iload 4
      // 47e: ifeq 4b5
      // 481: goto 48b
      // 484: checkcast net/minecraft/class_151
      // 487: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48a: athrow
      // 48b: ifne 499
      // 48e: goto 498
      // 491: checkcast net/minecraft/class_151
      // 494: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 497: athrow
      // 498: return
      // 499: aload 5
      // 49b: dup
      // 49c: checkcast org/rusherhack/client/impl/Module_C1821F
      // 49f: getfield org/rusherhack/client/impl/Module_C1821F.Module_6562B6 Lorg/rusherhack/core/utils/Timer;
      // 4a2: swap
      // 4a3: checkcast org/rusherhack/client/impl/Module_C1821F
      // 4a6: getfield org/rusherhack/client/impl/Module_C1821F.g Lorg/rusherhack/core/setting/NumberSetting;
      // 4a9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4ac: checkcast java/lang/Integer
      // 4af: invokestatic java/lang/Integer.intValue ()I
      // 4b2: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 4b5: iload 4
      // 4b7: ifeq 50b
      // 4ba: ifeq 551
      // 4bd: goto 4c7
      // 4c0: checkcast net/minecraft/class_151
      // 4c3: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c6: athrow
      // 4c7: aload 0
      // 4c8: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 4cb: astore 19
      // 4cd: checkcast net/minecraft/class_1297
      // 4d0: aload 19
      // 4d2: checkcast net/minecraft/class_1268
      // 4d5: invokestatic org/rusherhack/client/GlobalsImpl7.Rusherhack$12 (Lnet/minecraft/class_1297;Lnet/minecraft/class_1268;)Z
      // 4d8: aload 0
      // 4d9: aload 5
      // 4db: dup_x1
      // 4dc: dup_x2
      // 4dd: aload 0
      // 4de: invokestatic net/minecraft/class_1646.method_5628 ()I
      // 4e1: istore 20
      // 4e3: checkcast org/rusherhack/client/impl/Module_C1821F
      // 4e6: iload 20
      // 4e8: putfield org/rusherhack/client/impl/Module_C1821F.Module_77BB41 I
      // 4eb: invokestatic net/minecraft/class_1646.method_7231 ()Lnet/minecraft/class_3850;
      // 4ee: astore 21
      // 4f0: checkcast org/rusherhack/client/impl/Module_C1821F
      // 4f3: aload 21
      // 4f5: putfield org/rusherhack/client/impl/Module_C1821F.Ŧ Lnet/minecraft/class_3850;
      // 4f8: checkcast org/rusherhack/client/impl/Module_C1821F
      // 4fb: getfield org/rusherhack/client/impl/Module_C1821F.Module_6562B6 Lorg/rusherhack/core/utils/Timer;
      // 4fe: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 501: goto 50b
      // 504: checkcast net/minecraft/class_151
      // 507: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50a: athrow
      // 50b: pop
      // 50c: iload 4
      // 50e: ifne 551
      // 511: aload 5
      // 513: iload 4
      // 515: ifeq 54a
      // 518: goto 522
      // 51b: checkcast net/minecraft/class_151
      // 51e: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 521: athrow
      // 522: checkcast org/rusherhack/client/impl/Module_C1821F
      // 525: getfield org/rusherhack/client/impl/Module_C1821F.Module_5A0BAB Lorg/rusherhack/core/setting/BooleanSetting;
      // 528: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 52b: checkcast java/lang/Boolean
      // 52e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 531: ifeq 551
      // 534: goto 53e
      // 537: checkcast net/minecraft/class_151
      // 53a: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53d: athrow
      // 53e: aload 5
      // 540: goto 54a
      // 543: checkcast net/minecraft/class_151
      // 546: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 549: athrow
      // 54a: aload 1
      // 54b: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap
      // 54e: invokestatic org/rusherhack/client/impl/Module_C1821F.ό (Lit/unimi/dsi/fastutil/objects/Object2IntMap;)V
      // 551: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 554: checkcast net/minecraft/class_310
      // 557: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 55a: dup
      // 55b: astore 0
      // 55c: iload 4
      // 55e: ifeq 57c
      // 561: instanceof net/minecraft/class_492
      // 564: ifeq 8bf
      // 567: goto 571
      // 56a: checkcast net/minecraft/class_151
      // 56d: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 570: athrow
      // 571: aload 0
      // 572: goto 57c
      // 575: checkcast net/minecraft/class_151
      // 578: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57b: athrow
      // 57c: checkcast net/minecraft/class_492
      // 57f: dup
      // 580: astore 1
      // 581: invokestatic net/minecraft/class_492.method_17577 ()Lnet/minecraft/class_1703;
      // 584: checkcast net/minecraft/class_1728
      // 587: astore 0
      // 588: aconst_null
      // 589: astore 9
      // 58b: bipush -1
      // 58c: bipush 1
      // 58d: dup
      // 58e: pop2
      // 58f: istore 7
      // 591: aload 0
      // 592: invokestatic net/minecraft/class_1728.method_17438 ()Lnet/minecraft/class_1916;
      // 595: invokestatic net/minecraft/class_1916.iterator ()Ljava/util/Iterator;
      // 598: astore 8
      // 59a: aload 8
      // 59c: invokestatic java/util/Iterator.hasNext ()Z
      // 59f: ifeq 6b4
      // 5a2: aload 8
      // 5a4: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 5a7: checkcast net/minecraft/class_1914
      // 5aa: dup
      // 5ab: astore 6
      // 5ad: invokestatic net/minecraft/class_1914.method_8255 ()Z
      // 5b0: iload 4
      // 5b2: ifeq 6d0
      // 5b5: iload 4
      // 5b7: ifeq 5fa
      // 5ba: goto 5c4
      // 5bd: checkcast net/minecraft/class_151
      // 5c0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c3: athrow
      // 5c4: ifne 59a
      // 5c7: goto 5d1
      // 5ca: checkcast net/minecraft/class_151
      // 5cd: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d0: athrow
      // 5d1: aload 5
      // 5d3: aload 6
      // 5d5: aload 0
      // 5d6: checkcast net/minecraft/class_1728
      // 5d9: getfield net/minecraft/class_1728.field_7761 Lnet/minecraft/class_2371;
      // 5dc: bipush 3
      // 5dd: bipush 1
      // 5de: dup
      // 5df: pop2
      // 5e0: bipush 39
      // 5e2: bipush 1
      // 5e3: dup
      // 5e4: pop2
      // 5e5: istore 22
      // 5e7: astore 23
      // 5e9: astore 24
      // 5eb: checkcast net/minecraft/class_1914
      // 5ee: aload 24
      // 5f0: checkcast net/minecraft/class_2371
      // 5f3: aload 23
      // 5f5: iload 22
      // 5f7: invokestatic org/rusherhack/client/impl/Module_C1821F.Module_AB1B82 (Lnet/minecraft/class_1914;Lnet/minecraft/class_2371;II)Z
      // 5fa: iload 4
      // 5fc: ifeq 629
      // 5ff: ifne 618
      // 602: goto 60c
      // 605: checkcast net/minecraft/class_151
      // 608: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60b: athrow
      // 60c: aload 8
      // 60e: goto 59c
      // 611: checkcast net/minecraft/class_151
      // 614: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 617: athrow
      // 618: aload 5
      // 61a: checkcast org/rusherhack/client/impl/Module_C1821F
      // 61d: getfield org/rusherhack/client/impl/Module_C1821F.C_0449 Lorg/rusherhack/core/setting/EnumSetting;
      // 620: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 623: checkcast org/rusherhack/client/impl/f
      // 626: invokestatic org/rusherhack/client/impl/f.ordinal ()I
      // 629: lookupswitch 117 2 0 27 1 51
      // 644: aload 6
      // 646: bipush 0
      // 647: ifne 652
      // 64a: dup
      // 64b: astore 9
      // 64d: iload 4
      // 64f: ifne 6a0
      // 652: goto 646
      // 655: checkcast net/minecraft/class_151
      // 658: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65b: athrow
      // 65c: aload 5
      // 65e: checkcast org/rusherhack/client/impl/Module_C1821F
      // 661: getfield org/rusherhack/client/impl/Module_C1821F.EventCancellableImpl5 Lorg/rusherhack/client/impl/Rusherhack$123;
      // 664: invokestatic org/rusherhack/client/impl/JsonConfigurationImpl.ɖ ()Ljava/util/List;
      // 667: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 66a: astore 10
      // 66c: aload 10
      // 66e: invokestatic java/util/Iterator.hasNext ()Z
      // 671: ifeq 69e
      // 674: aload 10
      // 676: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 679: checkcast org/rusherhack/client/impl/Rusherhack$73
      // 67c: dup
      // 67d: astore 11
      // 67f: aload 6
      // 681: invokestatic org/rusherhack/client/impl/Rusherhack$73.equals (Ljava/lang/Object;)Z
      // 684: ifeq 66c
      // 687: aload 6
      // 689: dup
      // 68a: astore 9
      // 68c: aload 11
      // 68e: checkcast org/rusherhack/client/impl/Rusherhack$73
      // 691: getfield org/rusherhack/client/impl/Rusherhack$73.Ѐ I
      // 694: istore 7
      // 696: iload 4
      // 698: ifeq 679
      // 69b: goto 6a0
      // 69e: aload 9
      // 6a0: ifnull 59a
      // 6a3: aload 5
      // 6a5: iload 4
      // 6a7: ifeq 6b6
      // 6aa: goto 6b6
      // 6ad: checkcast net/minecraft/class_151
      // 6b0: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b3: athrow
      // 6b4: aload 5
      // 6b6: checkcast org/rusherhack/client/impl/Module_C1821F
      // 6b9: getfield org/rusherhack/client/impl/Module_C1821F.Module_6562B6 Lorg/rusherhack/core/utils/Timer;
      // 6bc: aload 5
      // 6be: checkcast org/rusherhack/client/impl/Module_C1821F
      // 6c1: getfield org/rusherhack/client/impl/Module_C1821F.g Lorg/rusherhack/core/setting/NumberSetting;
      // 6c4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6c7: checkcast java/lang/Integer
      // 6ca: invokestatic java/lang/Integer.intValue ()I
      // 6cd: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 6d0: ifne 6d4
      // 6d3: return
      // 6d4: aload 9
      // 6d6: ifnull 838
      // 6d9: aload 1
      // 6da: aload 0
      // 6db: invokestatic net/minecraft/class_1728.method_17438 ()Lnet/minecraft/class_1916;
      // 6de: aload 9
      // 6e0: invokestatic net/minecraft/class_1916.indexOf (Ljava/lang/Object;)I
      // 6e3: istore 8
      // 6e5: bipush 2
      // 6e6: bipush 3
      // 6e7: ixor
      // 6e8: dup
      // 6e9: dup
      // 6ea: pop2
      // 6eb: istore 6
      // 6ed: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 6f0: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getTradeOfferButtons ()[Lnet/minecraft/class_492$class_493;
      // 6f3: dup
      // 6f4: astore 10
      // 6f6: arraylength
      // 6f7: istore 11
      // 6f9: bipush 5
      // 6fa: bipush 3
      // 6fb: ishr
      // 6fc: bipush 1
      // 6fd: dup
      // 6fe: pop2
      // 6ff: dup
      // 700: istore 12
      // 702: iload 11
      // 704: if_icmpge 743
      // 707: aload 10
      // 709: iload 12
      // 70b: aaload
      // 70c: dup
      // 70d: astore 13
      // 70f: invokestatic net/minecraft/class_492$class_493.method_25370 ()Z
      // 712: iload 4
      // 714: ifeq 759
      // 717: iload 4
      // 719: ifeq 740
      // 71c: goto 726
      // 71f: checkcast net/minecraft/class_151
      // 722: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 725: athrow
      // 726: ifeq 73b
      // 729: goto 733
      // 72c: checkcast net/minecraft/class_151
      // 72f: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 732: athrow
      // 733: bipush 3
      // 734: bipush 3
      // 735: ixor
      // 736: bipush 1
      // 737: dup
      // 738: pop2
      // 739: istore 6
      // 73b: iinc 12 1
      // 73e: iload 12
      // 740: goto 702
      // 743: aload 1
      // 744: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 747: iload 4
      // 749: ifeq 78a
      // 74c: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I
      // 74f: goto 759
      // 752: checkcast net/minecraft/class_151
      // 755: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 758: athrow
      // 759: iload 8
      // 75b: if_icmpne 77c
      // 75e: iload 6
      // 760: iload 4
      // 762: ifeq 7d7
      // 765: goto 76f
      // 768: checkcast net/minecraft/class_151
      // 76b: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76e: athrow
      // 76f: ifeq 7c8
      // 772: goto 77c
      // 775: checkcast net/minecraft/class_151
      // 778: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77b: athrow
      // 77c: aload 1
      // 77d: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 780: goto 78a
      // 783: checkcast net/minecraft/class_151
      // 786: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 789: athrow
      // 78a: iload 8
      // 78c: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.setShopItem (I)V
      // 78f: aload 0
      // 790: aload 1
      // 791: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 794: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I
      // 797: invokestatic net/minecraft/class_1728.method_7650 (I)V
      // 79a: aload 0
      // 79b: aload 1
      // 79c: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 79f: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I
      // 7a2: invokestatic net/minecraft/class_1728.method_20215 (I)V
      // 7a5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7a8: checkcast net/minecraft/class_310
      // 7ab: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7ae: checkcast net/minecraft/class_746
      // 7b1: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 7b4: new net/minecraft/class_2863
      // 7b7: dup
      // 7b8: aload 1
      // 7b9: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen
      // 7bc: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantScreen.getShopItem ()I
      // 7bf: invokespecial net/minecraft/class_2863.<init> (I)V
      // 7c2: checkcast net/minecraft/class_2596
      // 7c5: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 7c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7cb: checkcast net/minecraft/class_310
      // 7ce: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7d1: invokestatic net/minecraft/class_746.method_31548 ()Lnet/minecraft/class_1661;
      // 7d4: invokestatic net/minecraft/class_1661.method_7376 ()I
      // 7d7: bipush -1
      // 7d8: bipush 1
      // 7d9: dup
      // 7da: pop2
      // 7db: iload 4
      // 7dd: ifeq 829
      // 7e0: if_icmpeq 806
      // 7e3: goto 7ed
      // 7e6: checkcast net/minecraft/class_151
      // 7e9: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7ec: athrow
      // 7ed: bipush 2
      // 7ee: bipush 1
      // 7ef: dup
      // 7f0: pop2
      // 7f1: bipush 5
      // 7f2: bipush 2
      // 7f3: ishr
      // 7f4: dup
      // 7f5: dup
      // 7f6: pop2
      // 7f7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 7fa: aload 5
      // 7fc: goto 82e
      // 7ff: checkcast net/minecraft/class_151
      // 802: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 805: athrow
      // 806: bipush 2
      // 807: bipush 1
      // 808: dup
      // 809: pop2
      // 80a: bipush 3
      // 80b: bipush 2
      // 80c: ishr
      // 80d: bipush 1
      // 80e: dup
      // 80f: pop2
      // 810: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 813: sipush 18326
      // 816: ldc2_w 3853134473925259470
      // 819: lload 2
      // 81a: lxor
      // 81b: pop2
      // 81c: pop
      // 81d: sipush -999
      // 820: bipush 1
      // 821: dup
      // 822: pop2
      // 823: bipush 2
      // 824: bipush 5
      // 825: iand
      // 826: bipush 1
      // 827: dup
      // 828: pop2
      // 829: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 82c: aload 5
      // 82e: checkcast org/rusherhack/client/impl/Module_C1821F
      // 831: getfield org/rusherhack/client/impl/Module_C1821F.Module_6562B6 Lorg/rusherhack/core/utils/Timer;
      // 834: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 837: return
      // 838: aload 0
      // 839: checkcast org/rusherhack/client/api/accessors/gui/IMixinMerchantMenu
      // 83c: invokestatic org/rusherhack/client/api/accessors/gui/IMixinMerchantMenu.getTrader ()Lnet/minecraft/class_1915;
      // 83f: dup
      // 840: astore 6
      // 842: iload 4
      // 844: ifeq 863
      // 847: instanceof net/minecraft/class_1646
      // 84a: ifeq 88c
      // 84d: goto 857
      // 850: checkcast net/minecraft/class_151
      // 853: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 856: athrow
      // 857: aload 6
      // 859: goto 863
      // 85c: checkcast net/minecraft/class_151
      // 85f: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 862: athrow
      // 863: checkcast net/minecraft/class_1646
      // 866: astore 8
      // 868: aload 5
      // 86a: dup
      // 86b: checkcast org/rusherhack/client/impl/Module_C1821F
      // 86e: getfield org/rusherhack/client/impl/Module_C1821F.C_0121 Lit/unimi/dsi/fastutil/ints/Int2ObjectMap;
      // 871: aload 8
      // 873: invokestatic net/minecraft/class_1646.method_5628 ()I
      // 876: new org/rusherhack/client/impl/Rusherhack$98
      // 879: dup
      // 87a: invokestatic java/lang/System.currentTimeMillis ()J
      // 87d: aload 8
      // 87f: invokestatic net/minecraft/class_1646.method_7231 ()Lnet/minecraft/class_3850;
      // 882: invokespecial org/rusherhack/client/impl/Rusherhack$98.<init> (JLnet/minecraft/class_3850;)V
      // 885: invokestatic it/unimi/dsi/fastutil/ints/Int2ObjectMap.put (ILjava/lang/Object;)Ljava/lang/Object;
      // 888: pop
      // 889: goto 892
      // 88c: aload 5
      // 88e: dup
      // 88f: invokestatic org/rusherhack/client/impl/Module_C1821F.ѹ ()V
      // 892: checkcast org/rusherhack/client/impl/Module_C1821F
      // 895: getfield org/rusherhack/client/impl/Module_C1821F.ȑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 898: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 89b: checkcast java/lang/Boolean
      // 89e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 8a1: ifeq 8bf
      // 8a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8a7: checkcast net/minecraft/class_310
      // 8aa: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8ad: invokestatic net/minecraft/class_746.method_7346 ()V
      // 8b0: aload 5
      // 8b2: invokestatic org/rusherhack/client/impl/Module_C1821F.B ()V
      // 8b5: goto 8bf
      // 8b8: checkcast net/minecraft/class_151
      // 8bb: invokestatic org/rusherhack/client/impl/Module_C1821F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8be: athrow
      // 8bf: return
   }

   @Override
   public void onEnable() {
      Int2ObjectMap.clear();
      B();
   }

   private void ό(Object2IntMap<C_01B2> var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_C1821F var14 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         StringJoiner var5 = new StringJoiner(RusherhackImpl25.C_0121("y'"));
         Object2IntMap.object2IntEntrySet();
         ObjectIterator var12 = ObjectSet.iterator();

         Object var10005;
         do {
            if (!Iterator.hasNext()) {
               var10005 = var5;
               break;
            }

            var10005 = var12;
            Entry var6 = (Entry)Iterator.next();
            C_01B2 var10008 = (C_01B2)Entry.getKey();
            StringUtils.toTitleCase(C_01B2.name());
            StringJoiner.add(var6 + ": " + Entry.getIntValue());
         } while (var4 == 0);

         String var13 = String.valueOf(var10005);
         if (!String.equals(var14.C_026D)) {
            ChatUtils.print(var13);
            String var11 = var13;
            var14.C_026D = var11;
         }
      }
   }

   private void ѹ() {
      int var3 = RusherhackImpl33.Ӆ();
      Module_C1821F var10000 = this;
      if (var3 != 0) {
         if (this.Module_77BB41 < 0) {
            return;
         }

         var10000 = this;
      }

      if (var3 != 0 && var10000.Ŧ != null) {
         Int2ObjectMap.put(this.Module_77BB41, new Rusherhack$98(System.currentTimeMillis(), this.Ŧ));
      }
   }

   @Subscribe
   private void Ľ(EventScreen$BuildButtons var1) {
      long var2 = a ^ 13439340965258L;
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_C1821F var17 = this;
      class_437 var5;
      if ((var5 = EventScreen.getScreen()) instanceof class_492) {
         class_492 var16 = (class_492)var5;
         int var10002 = (IMixinAbstractContainerScreen)var16 - IMixinAbstractContainerScreen.getImageWidth();
         boolean var10005 = true;
         int var18 = var10002 / 2;
         var10002 = 8880;
         int var10004 = (IMixinAbstractContainerScreen)var16 - IMixinAbstractContainerScreen.getImageHeight();
         boolean var10007 = true;
         int var6 = var10004 / 2;
         long var20 = 5881808755583782832L ^ var2;
         class_5250 var21 = class_2561.method_43470(CommandException.$("SOfUFHs^w"));
         class_492 var15 = var16;
         Module_C1821F var14 = var17;
         class_4241 var11 = var2x -> var14.lambda$onGuiButtonInit$1(var15, var2x);
         class_4185.method_46430(var21, var11);
         var10007 = true;
         boolean var10008 = true;
         class_7840.method_46437(88, 15);
         int var10009 = 1;
         int var10006 = var18 + 5;
         class_7840 var23 = class_7840.method_46433(var6, (IMixinAbstractContainerScreen)var16 + IMixinAbstractContainerScreen.getImageHeight());
         class_4185 var12 = class_7840.method_46431();
         ((Module_C1821F)var23).Rusherhack$123 = var12;
         var10009 = 2 & 5;
         boolean var10011 = true;
         int var13 = var10009;
         var17.Rusherhack$123.field_22763 = (var13 != 0);
         IMixinScreen.invokeAddRenderableWidget(var17.Rusherhack$123);
      }
   }

   public Module_C1821F() {
      super(CommandException.$("{gN}n`[v_`"), RusherhackImpl25.C_0121("F s:j4s<d4k9~us'f1b&'\"n!ouq<k9f2b't"), ModuleCategory.MISC);
      String var10017 = RusherhackImpl25.C_0121("\u0014r!h\u001aw0i");
      int var10020 = 5 >> 2;
      this.Rusherhack$9 = new BooleanSetting(var10017, Boolean.valueOf((5 >> 2 != 0)));
      this.У = new NumberSetting<>(CommandException.$("@[|]w"), 3.0F, 0.1F, 6.0F);
      String var10015 = RusherhackImpl25.C_0121("\u0007h!f!b");
      int var10018 = 5 >> 2;
      this.C_045C = new BooleanSetting(var10015, Boolean.valueOf((5 >> 2 != 0)));
      String var10014 = CommandException.$("SOfUQV}Iw");
      int var26 = 2 ^ 3;
      this.ȑ = new BooleanSetting(var10014, true ^ true);
      String var10013 = RusherhackImpl25.C_0121("C0k4~");
      int var10016 = 4 ^ 5;
      Integer var22 = 4 ^ 5;
      int var23 = 3 ^ 3;
      boolean var27 = true;
      Integer var24 = var23;
      boolean var28 = true;
      this.g = new NumberSetting<>(var10013, var22, var24, 20);
      String var10012 = CommandException.$("V_pOu");
      int var20 = 3 & 4;
      boolean var25 = true;
      BooleanSetting var10010 = new BooleanSetting(var10012, Boolean.valueOf((var20 != 0)));
      int var21 = 4 ^ 5;
      var10010.Module_5A0BAB = BooleanSetting.setHidden(true ^ true);
      this.EventCancellableImpl5 = new Rusherhack$123(this, RusherhackImpl25.C_0121("\"o<s0k<t!)?t:i"));
      this.C_0121 = new Int2ObjectOpenHashMap();
      this.Module_6562B6 = new Timer();
      Module_C1821F var7 = this;
      ((Module_C1821F)"").C_026D = var7;
      int var10006 = 1;
      Module_C1821F var8 = this;
      ((Module_C1821F)-1).Module_77BB41 = (int)var8;
      ǣ = this;
      int var10004 = 1;
      Setting[] var10002 = new Setting[2];
      var10004 = true;
      var10004 = 2 & 5;
      var10006 = true;
      var10002[var10004] = this.У;
      var10006 = 5 >> 2;
      var10002[5 >> 2] = this.C_045C;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[5];
      var10005 = true;
      var10005 = 5 >> 3;
      int var10007 = 1;
      var10003[var10005] = this.C_0449;
      var10007 = 2 ^ 3;
      var10003[2 ^ 3] = this.Rusherhack$9;
      boolean var17 = true;
      var10003[2] = this.ȑ;
      var17 = true;
      var10003[3] = this.g;
      var17 = true;
      var10003[4] = this.Module_5A0BAB;
      Module.registerSettings(var10003);
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      Rusherhack$123 var9 = this.EventCancellableImpl5;
      ConfigManagerImpl.registerConfig(this.EventCancellableImpl5, var9);
   }

   @Subscribe
   private void ResizeableWindowImpl8(EventLoadWorld var1) {
      Int2ObjectMap.clear();
      B();
   }

   private void B() {
      boolean var10005 = true;
      int var7 = -1;
      this.Module_77BB41 = var7;
      Object var8 = null;
      this.Ŧ = (class_3850)var8;
   }

   public ModuleCommand Rusherhack$90() {
      return new RenderImpl8(this, this);
   }

   @Override
   public AbstractCommand createCommand() {
      return Rusherhack$90();
   }

   private boolean Module_AB1B82(class_1914 var1, class_2371<class_1735> var2, int var3, int var4) {
      Object var10000 = RusherhackImpl33.Ӆ();
      Object var10001 = 3 ^ 3;
      boolean var10003 = true;
      Object var8 = var10001;
      var10001 = 3 >> 2;
      class_1799 var23 = 1;
      Object var7 = var10000;
      Object var18;
      var10000 = var18 = var3;

      while (true) {
         if (var10000 < var4) {
            var10000 = var2;
            var10001 = (class_1735)class_2371.get((int)var18);
            class_1799 var17 = class_1735.method_7677();
            var23 = class_1799.method_7960();
            if (var7 != 0) {
               label88: {
                  if (var7 != 0) {
                     if (var23 != 0) {
                        var23 = (class_1799)var7;
                        if (var7 != false) {
                           break label88;
                        }
                     }

                     var23 = var17;
                     class_1799 var15 = class_1914.method_19272();
                     class_1799.method_31577((class_1799)var1, var15);
                  }

                  if (var7 != 0) {
                     if (var23 != false) {
                        var8 = var17 + class_1799.method_7947();
                     }

                     var23 = var17;
                     class_1799 var16 = class_1914.method_8247();
                     class_1799.method_31577((class_1799)var1, var16);
                  }

                  if (var7 != false) {
                     if (var23 != false) {
                        int var9 = var17 + class_1799.method_7947();
                     }

                     var23 = (class_1799)var8;
                  }

                  if (var7 == false) {
                     continue;
                  }

                  label71:
                  if (class_1914.method_19272() >= class_1799.method_7947()) {
                     class_1914.method_8247();
                     boolean var10007 = class_1799.method_7960();
                     if (var7 == false) {
                        return var10007;
                     }

                     if (!var10007) {
                        if (var7 == false) {
                           continue;
                        }

                        if (!(class_1914.method_8247() >= class_1799.method_7947())) {
                           break label71;
                        }
                     }

                     boolean var10009 = true;
                     return true;
                  }
               }

               var18++;
               continue;
            }
         } else {
            var10000 = false;
            boolean var10002 = true;
         }

         return (boolean)var23;
      }
   }

   public static Object2IntOpenHashMap<class_5321<class_1887>> Զ(class_9304 var0) {
      int var10000 = RusherhackImpl33.Ӆ();
      Object2IntOpenHashMap var4 = new Object2IntOpenHashMap();
      int var3 = var10000;
      class_9304.method_57539();
      Iterator var5 = Set.iterator();

      Object var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            var10003 = var4;
            break;
         }

         var10003 = var5;
         Entry var7 = (Entry)Iterator.next();
         if (var3 == 0) {
            break;
         }

         class_6880 var10006 = (class_6880)Entry.getKey();
         class_6880.method_40230();
         class_5321 var10008 = (class_5321)Optional.get();
         Object2IntOpenHashMap.put(var7, Entry.getIntValue());
      }

      return (Object2IntOpenHashMap<class_5321<class_1887>>)var10003;
   }

   static {
      long var16 = a ^ 133360550020486L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -7746426992342707972L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var18 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      k = var18;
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
