package org.rusherhack.client;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList.Builder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.class_10185;
import net.minecraft.class_10914;
import net.minecraft.class_117;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_182;
import net.minecraft.class_186;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_2073;
import net.minecraft.class_223;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2430;
import net.minecraft.class_259;
import net.minecraft.class_2596;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2784;
import net.minecraft.class_2851;
import net.minecraft.class_2885;
import net.minecraft.class_2960;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_5321;
import net.minecraft.class_5341;
import net.minecraft.class_55;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_69;
import net.minecraft.class_746;
import net.minecraft.class_7887;
import net.minecraft.class_79;
import net.minecraft.class_7922;
import net.minecraft.class_85;
import net.minecraft.class_9304;
import net.minecraft.class_9323;
import net.minecraft.class_9326;
import net.minecraft.class_9329;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9360;
import net.minecraft.class_9361;
import net.minecraft.class_94;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_9304.class_9305;
import net.minecraft.class_9323.class_9324;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.world.level.storage.loot.IMixinLootPool;
import org.rusherhack.client.api.accessors.world.level.storage.loot.IMixinLootTable$Builder;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinCompositeEntryBase;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinLootPoolEntryContainer;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinLootPoolSingletonContainer;
import org.rusherhack.client.api.accessors.world.level.storage.loot.functions.IMixinApplyBonusCount;
import org.rusherhack.client.api.accessors.world.level.storage.loot.predicates.IMixinCompositeLootItemCondition;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.Á;
import org.rusherhack.core.logging.ILog;

public final class GlobalsImpl7 implements Globals {
   private static final HashSet<class_2248> Ҥ = new HashSet<>();
   private static final HashSet<class_2248> Rusherhack$150 = new HashSet<>();

   public static boolean ɭ(class_2338 var0, class_1268 var1, boolean var2, boolean var3) {
      int var6 = GlobalsImpl11.Ĳ();
      boolean var17 = var2;
      class_2338 var19 = var0;
      double var11 = PlayerUtils.getBlockReach();
      boolean var13 = var3;
      boolean var14 = var17;
      class_3965 var18;
      if ((var18 = ArgImpl11(var19, var14, var13, var11)) == null) {
         int var20 = 3 & 4;
         boolean var21 = true;
         return (var20 != 0);
      } else {
         int var10002 = 3 & 4;
         boolean var10004 = true;
         int var15 = var10002;
         class_1268 var16 = var1;
         return Rusherhack$53(var18, var16, (var15 != 0));
      }
   }

   static {
      class_2430 var11 = new class_2430(class_7887.method_46817());

      try {
         class_2430.method_10399((var0, var1) -> {
            int var4 = GlobalsImpl11.Վ();

            try {
               class_5321.method_29177();
               class_5321.method_29177();
               class_2960.method_12832();
               String var10006x = Á.Ӿ("5+8$<4x");
               String var11x = "";
               class_7922.method_10223(class_2960.method_45136(String.replace(var10006x, var11x)));
               class_6883 var20x = (class_6883)Optional.get();
               class_2248 var16 = (class_2248)class_6883.comp_349();
               IMixinLootTable$Builder.getPools();
               Builder.build();
               UnmodifiableIterator var17x = ImmutableList.iterator();

               while (Iterator.hasNext()) {
                  class_55 var6;
                  class_55 var10013 = var6 = (class_55)Iterator.next();
                  class_5321 var12 = class_1893.field_9130;
                  boolean var21 = AutoCloseableImpl(var10013, var12);
                  if (var4 == 0) {
                     if (var21) {
                        HashSet.add(var16);
                     }

                     class_5321 var13 = class_1893.field_9099;
                     var21 = AutoCloseableImpl(var6, var13);
                  }

                  if (var4 == 0 && var21) {
                     HashSet.add(var16);
                  }
               }
            } catch (Throwable var15) {
               String var10002x = "Failed to load data for block: " + class_5321.method_29177();
               int var10005 = 2 ^ 3;
               Object[] var10003 = new Object[2 ^ 3];
               int var18x = 1;
               var18x = 5 >> 3;
               boolean var10007 = true;
               var10003[var18x] = var15;
               Object[] var14 = var10003;
               ILog.warn(var10002x, var14);
            }
         });
      } catch (Throwable var18) {
         String var10001 = RusherhackImpl15.Rusherhack$125("[TtYxQ=Ar\u0015qZ|Q=WqZ~^=Q|A|");
         int var10004 = 2 ^ 3;
         Object[] var10002 = new Object[2 ^ 3];
         int var19 = 1;
         var19 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var19] = var18;
         Object[] var17 = var10002;
         ILog.warn(var10001, var17);
      }
   }

   public static boolean EventImpl8(class_1799 param0, @Nullable class_239 param1) {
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
      // 000: aload 0
      // 001: astore 5
      // 003: invokestatic org/rusherhack/client/GlobalsImpl11.Վ ()I
      // 006: aload 5
      // 008: invokestatic net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 00b: astore 0
      // 00c: istore 4
      // 00e: aload 1
      // 00f: ifnull 0f4
      // 012: getstatic org/rusherhack/client/Rusherhack$105.ē [I
      // 015: aload 1
      // 016: invokestatic net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 019: invokestatic net/minecraft/class_239$class_240.ordinal ()I
      // 01c: iaload
      // 01d: lookupswitch 215 2 1 34 2 65
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: aload 1
      // 040: goto 04a
      // 043: checkcast java/lang/Throwable
      // 046: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 049: athrow
      // 04a: bipush 0
      // 04b: ifne 04a
      // 04e: checkcast net/minecraft/class_3966
      // 051: dup
      // 052: astore 6
      // 054: invokestatic net/minecraft/class_3966.method_17782 ()Lnet/minecraft/class_1297;
      // 057: astore 7
      // 059: aload 5
      // 05b: goto 0f6
      // 05e: aload 1
      // 05f: checkcast net/minecraft/class_3965
      // 062: dup
      // 063: astore 6
      // 065: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 068: astore 7
      // 06a: aload 5
      // 06c: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 06f: iload 4
      // 071: ifne 0a6
      // 074: ifne 0b5
      // 077: goto 081
      // 07a: checkcast java/lang/Throwable
      // 07d: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 080: athrow
      // 081: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 084: iload 4
      // 086: ifne 0b8
      // 089: goto 093
      // 08c: checkcast java/lang/Throwable
      // 08f: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 092: athrow
      // 093: checkcast net/minecraft/class_310
      // 096: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 099: invokestatic net/minecraft/class_746.method_21823 ()Z
      // 09c: goto 0a6
      // 09f: checkcast java/lang/Throwable
      // 0a2: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a5: athrow
      // 0a6: ifeq 0b5
      // 0a9: aload 5
      // 0ab: goto 0f6
      // 0ae: checkcast java/lang/Throwable
      // 0b1: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b4: athrow
      // 0b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b8: checkcast net/minecraft/class_310
      // 0bb: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0be: aload 7
      // 0c0: checkcast net/minecraft/class_2338
      // 0c3: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0c6: astore 1
      // 0c7: getstatic org/rusherhack/client/impl/Module_150758.AutoCloseableImpl Ljava/util/HashSet;
      // 0ca: aload 1
      // 0cb: invokestatic net/minecraft/class_2680.method_26204 ()Lnet/minecraft/class_2248;
      // 0ce: invokestatic java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 0d1: iload 4
      // 0d3: ifne 0f3
      // 0d6: ifeq 0f4
      // 0d9: goto 0e3
      // 0dc: checkcast java/lang/Throwable
      // 0df: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e2: athrow
      // 0e3: bipush 2
      // 0e4: bipush 3
      // 0e5: ixor
      // 0e6: dup
      // 0e7: dup
      // 0e8: pop2
      // 0e9: goto 0f3
      // 0ec: checkcast java/lang/Throwable
      // 0ef: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f2: athrow
      // 0f3: ireturn
      // 0f4: aload 5
      // 0f6: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 0f9: iload 4
      // 0fb: ifne 124
      // 0fe: ifeq 119
      // 101: goto 10b
      // 104: checkcast java/lang/Throwable
      // 107: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10a: athrow
      // 10b: bipush 3
      // 10c: bipush 2
      // 10d: ishr
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: ireturn
      // 112: checkcast java/lang/Throwable
      // 115: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 118: athrow
      // 119: aload 5
      // 11b: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 11e: checkcast net/minecraft/class_9331
      // 121: invokestatic net/minecraft/class_1799.method_57826 (Lnet/minecraft/class_9331;)Z
      // 124: iload 4
      // 126: ifne 172
      // 129: ifeq 15b
      // 12c: goto 136
      // 12f: checkcast java/lang/Throwable
      // 132: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 135: athrow
      // 136: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 139: checkcast net/minecraft/class_310
      // 13c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 13f: aload 5
      // 141: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 144: checkcast net/minecraft/class_9331
      // 147: invokestatic net/minecraft/class_1799.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object;
      // 14a: checkcast net/minecraft/class_4174
      // 14d: invokestatic net/minecraft/class_4174.comp_2493 ()Z
      // 150: invokestatic net/minecraft/class_746.method_7332 (Z)Z
      // 153: ireturn
      // 154: checkcast java/lang/Throwable
      // 157: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15a: athrow
      // 15b: aload 5
      // 15d: iload 4
      // 15f: ifne 1c3
      // 162: checkcast net/minecraft/class_1799
      // 165: invokestatic org/rusherhack/client/api/utils/ItemUtils.isArmor (Lnet/minecraft/class_1799;)Z
      // 168: goto 172
      // 16b: checkcast java/lang/Throwable
      // 16e: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 171: athrow
      // 172: ifne 199
      // 175: aload 5
      // 177: checkcast net/minecraft/class_1799
      // 17a: invokestatic org/rusherhack/client/api/utils/ItemUtils.isElytra (Lnet/minecraft/class_1799;)Z
      // 17d: iload 4
      // 17f: ifne 222
      // 182: goto 18c
      // 185: checkcast java/lang/Throwable
      // 188: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18b: athrow
      // 18c: ifeq 21e
      // 18f: goto 199
      // 192: checkcast java/lang/Throwable
      // 195: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 198: athrow
      // 199: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19c: checkcast net/minecraft/class_310
      // 19f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a5: checkcast net/minecraft/class_310
      // 1a8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ab: aload 5
      // 1ad: checkcast net/minecraft/class_1799
      // 1b0: invokestatic net/minecraft/class_746.method_32326 (Lnet/minecraft/class_1799;)Lnet/minecraft/class_1304;
      // 1b3: checkcast net/minecraft/class_1304
      // 1b6: invokestatic net/minecraft/class_746.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 1b9: goto 1c3
      // 1bc: checkcast java/lang/Throwable
      // 1bf: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c2: athrow
      // 1c3: dup
      // 1c4: astore 6
      // 1c6: checkcast net/minecraft/class_1799
      // 1c9: invokestatic org/rusherhack/client/GlobalsImpl14.Rusherhack$15 (Lnet/minecraft/class_1799;)Z
      // 1cc: iload 4
      // 1ce: ifne 21d
      // 1d1: ifne 219
      // 1d4: goto 1de
      // 1d7: checkcast java/lang/Throwable
      // 1da: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1dd: athrow
      // 1de: aload 5
      // 1e0: aload 6
      // 1e2: astore 12
      // 1e4: checkcast net/minecraft/class_1799
      // 1e7: aload 12
      // 1e9: checkcast net/minecraft/class_1799
      // 1ec: invokestatic net/minecraft/class_1799.method_7973 (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z
      // 1ef: iload 4
      // 1f1: ifne 21d
      // 1f4: goto 1fe
      // 1f7: checkcast java/lang/Throwable
      // 1fa: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1fd: athrow
      // 1fe: ifne 219
      // 201: goto 20b
      // 204: checkcast java/lang/Throwable
      // 207: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20a: athrow
      // 20b: bipush 5
      // 20c: bipush 2
      // 20d: ishr
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: ireturn
      // 212: checkcast java/lang/Throwable
      // 215: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 218: athrow
      // 219: bipush 0
      // 21a: bipush 1
      // 21b: dup
      // 21c: pop2
      // 21d: ireturn
      // 21e: aload 0
      // 21f: instanceof net/minecraft/class_1749
      // 222: iload 4
      // 224: ifne 287
      // 227: ifeq 283
      // 22a: goto 234
      // 22d: checkcast java/lang/Throwable
      // 230: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 233: athrow
      // 234: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 237: checkcast net/minecraft/class_310
      // 23a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 23d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 240: checkcast net/minecraft/class_310
      // 243: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 246: getstatic net/minecraft/class_3959$class_242.field_1347 Lnet/minecraft/class_3959$class_242;
      // 249: astore 13
      // 24b: astore 14
      // 24d: checkcast net/minecraft/class_1937
      // 250: aload 14
      // 252: checkcast net/minecraft/class_1657
      // 255: aload 13
      // 257: checkcast net/minecraft/class_3959$class_242
      // 25a: invokestatic net/minecraft/class_1792.method_7872 (Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_3959$class_242;)Lnet/minecraft/class_3965;
      // 25d: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 260: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 263: if_acmpeq 27e
      // 266: goto 270
      // 269: checkcast java/lang/Throwable
      // 26c: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26f: athrow
      // 270: bipush 4
      // 271: bipush 5
      // 272: ixor
      // 273: dup
      // 274: dup
      // 275: pop2
      // 276: ireturn
      // 277: checkcast java/lang/Throwable
      // 27a: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27d: athrow
      // 27e: bipush 0
      // 27f: bipush 1
      // 280: dup
      // 281: pop2
      // 282: ireturn
      // 283: aload 0
      // 284: instanceof net/minecraft/class_1754
      // 287: iload 4
      // 289: ifne 341
      // 28c: ifeq 33d
      // 28f: goto 299
      // 292: checkcast java/lang/Throwable
      // 295: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 298: athrow
      // 299: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29c: checkcast net/minecraft/class_310
      // 29f: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2a2: iload 4
      // 2a4: ifne 306
      // 2a7: goto 2b1
      // 2aa: checkcast java/lang/Throwable
      // 2ad: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b0: athrow
      // 2b1: ldc_w net/minecraft/class_1295
      // 2b4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b7: checkcast net/minecraft/class_310
      // 2ba: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2bd: invokestatic net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 2c0: ldc2_w 2.0
      // 2c3: invokestatic net/minecraft/class_238.method_1014 (D)Lnet/minecraft/class_238;
      // 2c6: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/GlobalsImpl7.lambda$willItemInteract$0 (Lnet/minecraft/class_1295;)Z, (Lnet/minecraft/class_1295;)Z ]
      // 2cb: astore 15
      // 2cd: astore 16
      // 2cf: checkcast java/lang/Class
      // 2d2: aload 16
      // 2d4: checkcast net/minecraft/class_238
      // 2d7: aload 15
      // 2d9: checkcast java/util/function/Predicate
      // 2dc: invokestatic net/minecraft/class_638.method_8390 (Ljava/lang/Class;Lnet/minecraft/class_238;Ljava/util/function/Predicate;)Ljava/util/List;
      // 2df: invokestatic java/util/List.isEmpty ()Z
      // 2e2: ifne 2fd
      // 2e5: goto 2ef
      // 2e8: checkcast java/lang/Throwable
      // 2eb: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ee: athrow
      // 2ef: bipush 4
      // 2f0: bipush 5
      // 2f1: ixor
      // 2f2: dup
      // 2f3: dup
      // 2f4: pop2
      // 2f5: ireturn
      // 2f6: checkcast java/lang/Throwable
      // 2f9: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2fc: athrow
      // 2fd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 300: checkcast net/minecraft/class_310
      // 303: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 306: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 309: checkcast net/minecraft/class_310
      // 30c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 30f: getstatic net/minecraft/class_3959$class_242.field_1345 Lnet/minecraft/class_3959$class_242;
      // 312: astore 17
      // 314: astore 18
      // 316: checkcast net/minecraft/class_1937
      // 319: aload 18
      // 31b: checkcast net/minecraft/class_1657
      // 31e: aload 17
      // 320: checkcast net/minecraft/class_3959$class_242
      // 323: invokestatic net/minecraft/class_1792.method_7872 (Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_3959$class_242;)Lnet/minecraft/class_3965;
      // 326: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 329: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 32c: if_acmpeq 33d
      // 32f: bipush 4
      // 330: bipush 5
      // 331: ixor
      // 332: dup
      // 333: dup
      // 334: pop2
      // 335: ireturn
      // 336: checkcast java/lang/Throwable
      // 339: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 33c: athrow
      // 33d: aload 0
      // 33e: instanceof net/minecraft/class_1753
      // 341: iload 4
      // 343: ifne 39a
      // 346: ifeq 396
      // 349: goto 353
      // 34c: checkcast java/lang/Throwable
      // 34f: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 352: athrow
      // 353: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 356: checkcast net/minecraft/class_310
      // 359: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 35c: aload 5
      // 35e: checkcast net/minecraft/class_1799
      // 361: invokestatic net/minecraft/class_746.method_18808 (Lnet/minecraft/class_1799;)Lnet/minecraft/class_1799;
      // 364: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 367: iload 4
      // 369: ifne 395
      // 36c: goto 376
      // 36f: checkcast java/lang/Throwable
      // 372: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 375: athrow
      // 376: ifne 391
      // 379: goto 383
      // 37c: checkcast java/lang/Throwable
      // 37f: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 382: athrow
      // 383: bipush 2
      // 384: bipush 3
      // 385: ixor
      // 386: dup
      // 387: dup
      // 388: pop2
      // 389: ireturn
      // 38a: checkcast java/lang/Throwable
      // 38d: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 390: athrow
      // 391: bipush 0
      // 392: bipush 1
      // 393: dup
      // 394: pop2
      // 395: ireturn
      // 396: aload 0
      // 397: instanceof net/minecraft/class_1755
      // 39a: iload 4
      // 39c: ifne 416
      // 39f: ifeq 412
      // 3a2: goto 3ac
      // 3a5: checkcast java/lang/Throwable
      // 3a8: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3ab: athrow
      // 3ac: aload 0
      // 3ad: checkcast net/minecraft/class_1755
      // 3b0: astore 6
      // 3b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3b5: checkcast net/minecraft/class_310
      // 3b8: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 3bb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3be: checkcast net/minecraft/class_310
      // 3c1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3c4: aload 6
      // 3c6: checkcast org/rusherhack/client/api/accessors/world/IMixinBucketItem
      // 3c9: invokestatic org/rusherhack/client/api/accessors/world/IMixinBucketItem.getContent ()Lnet/minecraft/class_3611;
      // 3cc: getstatic net/minecraft/class_3612.field_15906 Lnet/minecraft/class_3611;
      // 3cf: if_acmpne 3df
      // 3d2: getstatic net/minecraft/class_3959$class_242.field_1345 Lnet/minecraft/class_3959$class_242;
      // 3d5: goto 3e2
      // 3d8: checkcast java/lang/Throwable
      // 3db: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3de: athrow
      // 3df: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 3e2: astore 19
      // 3e4: astore 20
      // 3e6: checkcast net/minecraft/class_1937
      // 3e9: aload 20
      // 3eb: checkcast net/minecraft/class_1657
      // 3ee: aload 19
      // 3f0: checkcast net/minecraft/class_3959$class_242
      // 3f3: invokestatic net/minecraft/class_1792.method_7872 (Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_3959$class_242;)Lnet/minecraft/class_3965;
      // 3f6: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 3f9: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 3fc: if_acmpeq 40d
      // 3ff: bipush 2
      // 400: bipush 3
      // 401: ixor
      // 402: dup
      // 403: dup
      // 404: pop2
      // 405: ireturn
      // 406: checkcast java/lang/Throwable
      // 409: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 40c: athrow
      // 40d: bipush 0
      // 40e: bipush 1
      // 40f: dup
      // 410: pop2
      // 411: ireturn
      // 412: aload 0
      // 413: instanceof net/minecraft/class_5537
      // 416: iload 4
      // 418: ifne 479
      // 41b: ifeq 475
      // 41e: goto 428
      // 421: checkcast java/lang/Throwable
      // 424: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 427: athrow
      // 428: aload 5
      // 42a: getstatic net/minecraft/class_9334.field_49650 Lnet/minecraft/class_9331;
      // 42d: checkcast net/minecraft/class_9331
      // 430: invokestatic net/minecraft/class_1799.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object;
      // 433: checkcast net/minecraft/class_9276
      // 436: dup
      // 437: astore 6
      // 439: iload 4
      // 43b: ifne 44d
      // 43e: ifnull 470
      // 441: goto 44b
      // 444: checkcast java/lang/Throwable
      // 447: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 44a: athrow
      // 44b: aload 6
      // 44d: invokestatic net/minecraft/class_9276.method_57429 ()Z
      // 450: iload 4
      // 452: ifne 474
      // 455: ifne 470
      // 458: goto 462
      // 45b: checkcast java/lang/Throwable
      // 45e: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 461: athrow
      // 462: bipush 3
      // 463: bipush 1
      // 464: ishr
      // 465: dup
      // 466: dup
      // 467: pop2
      // 468: ireturn
      // 469: checkcast java/lang/Throwable
      // 46c: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 46f: athrow
      // 470: bipush 0
      // 471: bipush 1
      // 472: dup
      // 473: pop2
      // 474: ireturn
      // 475: aload 0
      // 476: instanceof net/minecraft/class_1764
      // 479: iload 4
      // 47b: ifne 4f7
      // 47e: ifeq 4f3
      // 481: goto 48b
      // 484: checkcast java/lang/Throwable
      // 487: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 48a: athrow
      // 48b: aload 5
      // 48d: checkcast net/minecraft/class_1799
      // 490: invokestatic net/minecraft/class_1764.method_7781 (Lnet/minecraft/class_1799;)Z
      // 493: iload 4
      // 495: ifne 4ed
      // 498: goto 4a2
      // 49b: checkcast java/lang/Throwable
      // 49e: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4a1: athrow
      // 4a2: ifne 4df
      // 4a5: goto 4af
      // 4a8: checkcast java/lang/Throwable
      // 4ab: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4ae: athrow
      // 4af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4b2: checkcast net/minecraft/class_310
      // 4b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4b8: aload 5
      // 4ba: checkcast net/minecraft/class_1799
      // 4bd: invokestatic net/minecraft/class_746.method_18808 (Lnet/minecraft/class_1799;)Lnet/minecraft/class_1799;
      // 4c0: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 4c3: iload 4
      // 4c5: ifne 4f2
      // 4c8: goto 4d2
      // 4cb: checkcast java/lang/Throwable
      // 4ce: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d1: athrow
      // 4d2: ifne 4ee
      // 4d5: goto 4df
      // 4d8: checkcast java/lang/Throwable
      // 4db: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4de: athrow
      // 4df: bipush 1
      // 4e0: dup
      // 4e1: dup
      // 4e2: pop2
      // 4e3: goto 4ed
      // 4e6: checkcast java/lang/Throwable
      // 4e9: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4ec: athrow
      // 4ed: ireturn
      // 4ee: bipush 0
      // 4ef: bipush 1
      // 4f0: dup
      // 4f1: pop2
      // 4f2: ireturn
      // 4f3: aload 0
      // 4f4: instanceof net/minecraft/class_1781
      // 4f7: iload 4
      // 4f9: ifne 521
      // 4fc: ifeq 51d
      // 4ff: goto 509
      // 502: checkcast java/lang/Throwable
      // 505: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 508: athrow
      // 509: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 50c: checkcast net/minecraft/class_310
      // 50f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 512: invokestatic net/minecraft/class_746.method_6128 ()Z
      // 515: ireturn
      // 516: checkcast java/lang/Throwable
      // 519: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 51c: athrow
      // 51d: aload 0
      // 51e: instanceof net/minecraft/class_1758
      // 521: iload 4
      // 523: ifne 54e
      // 526: ifeq 54a
      // 529: goto 533
      // 52c: checkcast java/lang/Throwable
      // 52f: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 532: athrow
      // 533: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 536: checkcast net/minecraft/class_310
      // 539: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 53c: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 53f: instanceof net/minecraft/class_4981
      // 542: ireturn
      // 543: checkcast java/lang/Throwable
      // 546: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 549: athrow
      // 54a: aload 0
      // 54b: instanceof net/minecraft/class_7430
      // 54e: iload 4
      // 550: ifne 58d
      // 553: ifeq 589
      // 556: goto 560
      // 559: checkcast java/lang/Throwable
      // 55c: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 55f: athrow
      // 560: aload 0
      // 561: checkcast net/minecraft/class_7430
      // 564: dup
      // 565: astore 6
      // 567: checkcast org/rusherhack/client/api/accessors/world/IMixinInstrumentItem
      // 56a: aload 5
      // 56c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 56f: checkcast net/minecraft/class_310
      // 572: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 575: invokestatic net/minecraft/class_746.method_56673 ()Lnet/minecraft/class_5455;
      // 578: astore 21
      // 57a: checkcast net/minecraft/class_1799
      // 57d: aload 21
      // 57f: checkcast net/minecraft/class_7225$class_7874
      // 582: invokestatic org/rusherhack/client/api/accessors/world/IMixinInstrumentItem.invokeGetInstrument (Lnet/minecraft/class_1799;Lnet/minecraft/class_7225$class_7874;)Ljava/util/Optional;
      // 585: invokestatic java/util/Optional.isPresent ()Z
      // 588: ireturn
      // 589: aload 0
      // 58a: instanceof net/minecraft/class_1801
      // 58d: iload 4
      // 58f: ifne 5ea
      // 592: ifeq 5e6
      // 595: goto 59f
      // 598: checkcast java/lang/Throwable
      // 59b: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 59e: athrow
      // 59f: aload 5
      // 5a1: getstatic net/minecraft/class_9334.field_49613 Lnet/minecraft/class_9331;
      // 5a4: invokestatic java/util/List.of ()Ljava/util/List;
      // 5a7: astore 22
      // 5a9: checkcast net/minecraft/class_9331
      // 5ac: aload 22
      // 5ae: invokestatic net/minecraft/class_1799.method_58695 (Lnet/minecraft/class_9331;Ljava/lang/Object;)Ljava/lang/Object;
      // 5b1: checkcast java/util/List
      // 5b4: invokestatic java/util/List.isEmpty ()Z
      // 5b7: iload 4
      // 5b9: ifne 5e5
      // 5bc: goto 5c6
      // 5bf: checkcast java/lang/Throwable
      // 5c2: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5c5: athrow
      // 5c6: ifne 5e1
      // 5c9: goto 5d3
      // 5cc: checkcast java/lang/Throwable
      // 5cf: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5d2: athrow
      // 5d3: bipush 3
      // 5d4: bipush 5
      // 5d5: iand
      // 5d6: dup
      // 5d7: dup
      // 5d8: pop2
      // 5d9: ireturn
      // 5da: checkcast java/lang/Throwable
      // 5dd: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5e0: athrow
      // 5e1: bipush 0
      // 5e2: bipush 1
      // 5e3: dup
      // 5e4: pop2
      // 5e5: ireturn
      // 5e6: aload 0
      // 5e7: instanceof net/minecraft/class_1841
      // 5ea: iload 4
      // 5ec: ifne 64f
      // 5ef: ifeq 64b
      // 5f2: goto 5fc
      // 5f5: checkcast java/lang/Throwable
      // 5f8: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5fb: athrow
      // 5fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5ff: checkcast net/minecraft/class_310
      // 602: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 605: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 608: checkcast net/minecraft/class_310
      // 60b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60e: getstatic net/minecraft/class_3959$class_242.field_1345 Lnet/minecraft/class_3959$class_242;
      // 611: astore 23
      // 613: astore 24
      // 615: checkcast net/minecraft/class_1937
      // 618: aload 24
      // 61a: checkcast net/minecraft/class_1657
      // 61d: aload 23
      // 61f: checkcast net/minecraft/class_3959$class_242
      // 622: invokestatic net/minecraft/class_1792.method_7872 (Lnet/minecraft/class_1937;Lnet/minecraft/class_1657;Lnet/minecraft/class_3959$class_242;)Lnet/minecraft/class_3965;
      // 625: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 628: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 62b: if_acmpeq 646
      // 62e: goto 638
      // 631: checkcast java/lang/Throwable
      // 634: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 637: athrow
      // 638: bipush 2
      // 639: bipush 3
      // 63a: ixor
      // 63b: dup
      // 63c: dup
      // 63d: pop2
      // 63e: ireturn
      // 63f: checkcast java/lang/Throwable
      // 642: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 645: athrow
      // 646: bipush 0
      // 647: bipush 1
      // 648: dup
      // 649: pop2
      // 64a: ireturn
      // 64b: aload 0
      // 64c: instanceof net/minecraft/class_1835
      // 64f: iload 4
      // 651: ifne 6f2
      // 654: ifeq 6ee
      // 657: goto 661
      // 65a: checkcast java/lang/Throwable
      // 65d: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 660: athrow
      // 661: aload 5
      // 663: invokestatic net/minecraft/class_1799.method_7919 ()I
      // 666: aload 5
      // 668: invokestatic net/minecraft/class_1799.method_7936 ()I
      // 66b: bipush 4
      // 66c: bipush 5
      // 66d: ixor
      // 66e: dup
      // 66f: dup
      // 670: pop2
      // 671: isub
      // 672: iload 4
      // 674: ifne 6eb
      // 677: goto 681
      // 67a: checkcast java/lang/Throwable
      // 67d: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 680: athrow
      // 681: if_icmpge 6e9
      // 684: goto 68e
      // 687: checkcast java/lang/Throwable
      // 68a: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 68d: athrow
      // 68e: aload 5
      // 690: checkcast net/minecraft/class_1799
      // 693: invokestatic org/rusherhack/client/GlobalsImpl14.C_03B5 (Lnet/minecraft/class_1799;)Z
      // 696: iload 4
      // 698: ifne 6e8
      // 69b: goto 6a5
      // 69e: checkcast java/lang/Throwable
      // 6a1: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6a4: athrow
      // 6a5: ifeq 6da
      // 6a8: goto 6b2
      // 6ab: checkcast java/lang/Throwable
      // 6ae: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6b1: athrow
      // 6b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6b5: checkcast net/minecraft/class_310
      // 6b8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6bb: invokestatic net/minecraft/class_746.method_5721 ()Z
      // 6be: iload 4
      // 6c0: ifne 6ed
      // 6c3: goto 6cd
      // 6c6: checkcast java/lang/Throwable
      // 6c9: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6cc: athrow
      // 6cd: ifeq 6e9
      // 6d0: goto 6da
      // 6d3: checkcast java/lang/Throwable
      // 6d6: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6d9: athrow
      // 6da: bipush 1
      // 6db: dup
      // 6dc: dup
      // 6dd: pop2
      // 6de: goto 6e8
      // 6e1: checkcast java/lang/Throwable
      // 6e4: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6e7: athrow
      // 6e8: ireturn
      // 6e9: bipush 0
      // 6ea: bipush 1
      // 6eb: dup
      // 6ec: pop2
      // 6ed: ireturn
      // 6ee: aload 0
      // 6ef: instanceof net/minecraft/class_1771
      // 6f2: iload 4
      // 6f4: ifne 8b8
      // 6f7: ifne 8aa
      // 6fa: goto 704
      // 6fd: checkcast java/lang/Throwable
      // 700: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 703: athrow
      // 704: aload 0
      // 705: instanceof net/minecraft/class_1773
      // 708: iload 4
      // 70a: ifne 8b8
      // 70d: goto 717
      // 710: checkcast java/lang/Throwable
      // 713: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 716: athrow
      // 717: ifne 8aa
      // 71a: goto 724
      // 71d: checkcast java/lang/Throwable
      // 720: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 723: athrow
      // 724: aload 0
      // 725: instanceof net/minecraft/class_1777
      // 728: iload 4
      // 72a: ifne 8b8
      // 72d: goto 737
      // 730: checkcast java/lang/Throwable
      // 733: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 736: athrow
      // 737: ifne 8aa
      // 73a: goto 744
      // 73d: checkcast java/lang/Throwable
      // 740: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 743: athrow
      // 744: aload 0
      // 745: instanceof net/minecraft/class_1776
      // 748: iload 4
      // 74a: ifne 8b8
      // 74d: goto 757
      // 750: checkcast java/lang/Throwable
      // 753: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 756: athrow
      // 757: ifne 8aa
      // 75a: goto 764
      // 75d: checkcast java/lang/Throwable
      // 760: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 763: athrow
      // 764: aload 0
      // 765: instanceof net/minecraft/class_1779
      // 768: iload 4
      // 76a: ifne 8b8
      // 76d: goto 777
      // 770: checkcast java/lang/Throwable
      // 773: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 776: athrow
      // 777: ifne 8aa
      // 77a: goto 784
      // 77d: checkcast java/lang/Throwable
      // 780: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 783: athrow
      // 784: aload 0
      // 785: instanceof net/minecraft/class_1787
      // 788: iload 4
      // 78a: ifne 8b8
      // 78d: goto 797
      // 790: checkcast java/lang/Throwable
      // 793: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 796: athrow
      // 797: ifne 8aa
      // 79a: goto 7a4
      // 79d: checkcast java/lang/Throwable
      // 7a0: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7a3: athrow
      // 7a4: aload 0
      // 7a5: getstatic net/minecraft/class_1802.field_20417 Lnet/minecraft/class_1792;
      // 7a8: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 7ab: iload 4
      // 7ad: ifne 8b8
      // 7b0: goto 7ba
      // 7b3: checkcast java/lang/Throwable
      // 7b6: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7b9: athrow
      // 7ba: ifne 8aa
      // 7bd: goto 7c7
      // 7c0: checkcast java/lang/Throwable
      // 7c3: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7c6: athrow
      // 7c7: aload 0
      // 7c8: instanceof net/minecraft/class_1812
      // 7cb: iload 4
      // 7cd: ifne 8b8
      // 7d0: goto 7da
      // 7d3: checkcast java/lang/Throwable
      // 7d6: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7d9: athrow
      // 7da: ifne 8aa
      // 7dd: goto 7e7
      // 7e0: checkcast java/lang/Throwable
      // 7e3: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7e6: athrow
      // 7e7: aload 0
      // 7e8: getstatic net/minecraft/class_1802.field_8103 Lnet/minecraft/class_1792;
      // 7eb: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 7ee: iload 4
      // 7f0: ifne 8b8
      // 7f3: goto 7fd
      // 7f6: checkcast java/lang/Throwable
      // 7f9: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7fc: athrow
      // 7fd: ifne 8aa
      // 800: goto 80a
      // 803: checkcast java/lang/Throwable
      // 806: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 809: athrow
      // 80a: aload 0
      // 80b: instanceof net/minecraft/class_1819
      // 80e: iload 4
      // 810: ifne 8b8
      // 813: goto 81d
      // 816: checkcast java/lang/Throwable
      // 819: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 81c: athrow
      // 81d: ifne 8aa
      // 820: goto 82a
      // 823: checkcast java/lang/Throwable
      // 826: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 829: athrow
      // 82a: aload 0
      // 82b: instanceof net/minecraft/class_1823
      // 82e: iload 4
      // 830: ifne 8b8
      // 833: goto 83d
      // 836: checkcast java/lang/Throwable
      // 839: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 83c: athrow
      // 83d: ifne 8aa
      // 840: goto 84a
      // 843: checkcast java/lang/Throwable
      // 846: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 849: athrow
      // 84a: aload 0
      // 84b: instanceof net/minecraft/class_5538
      // 84e: iload 4
      // 850: ifne 8b8
      // 853: goto 85d
      // 856: checkcast java/lang/Throwable
      // 859: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 85c: athrow
      // 85d: ifne 8aa
      // 860: goto 86a
      // 863: checkcast java/lang/Throwable
      // 866: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 869: athrow
      // 86a: aload 0
      // 86b: instanceof net/minecraft/class_1840
      // 86e: iload 4
      // 870: ifne 8b8
      // 873: goto 87d
      // 876: checkcast java/lang/Throwable
      // 879: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 87c: athrow
      // 87d: ifne 8aa
      // 880: goto 88a
      // 883: checkcast java/lang/Throwable
      // 886: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 889: athrow
      // 88a: aload 0
      // 88b: instanceof net/minecraft/class_1843
      // 88e: iload 4
      // 890: ifne 8bd
      // 893: goto 89d
      // 896: checkcast java/lang/Throwable
      // 899: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 89c: athrow
      // 89d: ifeq 8b9
      // 8a0: goto 8aa
      // 8a3: checkcast java/lang/Throwable
      // 8a6: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8a9: athrow
      // 8aa: bipush 1
      // 8ab: dup
      // 8ac: dup
      // 8ad: pop2
      // 8ae: goto 8b8
      // 8b1: checkcast java/lang/Throwable
      // 8b4: invokestatic org/rusherhack/client/GlobalsImpl7.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8b7: athrow
      // 8b8: ireturn
      // 8b9: bipush 0
      // 8ba: bipush 1
      // 8bb: dup
      // 8bc: pop2
      // 8bd: ireturn
   }

   @Nullable
   public static class_3965 ArgImpl11(class_2338 var0, boolean var1, boolean var2, double var3) {
      class_2338 var14 = var0;
      class_243 var8 = class_746.method_33571();
      class_3965 var9 = null;
      var3 = var3;
      class_2680 var10 = class_638.method_8320(var14);
      int var10002 = GlobalsImpl11.Վ();
      class_2350[] var11;
      int var12 = (var11 = class_2350.values()).length;
      int var7 = var10002;
      class_243 var34 = 3 >> 2;
      boolean var10004 = true;

      for (class_243 var13 = var34; var34 < var12; var13++) {
         class_2350 var31 = var11[var13];
         boolean var22 = var2;
         class_2350 var23 = var31;
         class_243 var15 = GlobalsImpl11.Rusherhack$17(var14, var23, var22);
         var34 = var8;
         double var16;
         double var36;
         int var10003 = (var36 = (var16 = class_243.method_1022(var15)) - var3) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
         if (var7 == 0) {
            if (var10003 > 0 && var7 == 0) {
               continue;
            }

            var10003 = var1;
         }

         label52: {
            if (var7 == 0) {
               if (var10003 == 0) {
                  break label52;
               }

               class_2350 var24 = var31;
               var10003 = GlobalsImpl11.disconnectCommand(var14, var24);
            }

            if (var10003 == 0 && var7 == 0) {
               continue;
            }
         }

         class_3960 var10007 = class_3960.field_17559;
         class_242 var10008 = class_242.field_1345;
         class_3726 var25 = class_3726.method_16195(Globals.mc.field_1724);
         class_242 var26 = var10008;
         class_3960 var27 = var10007;
         class_2680 var28 = var10;
         class_2338 var29 = var14;
         class_243 var30 = var15;
         class_3965 var32;
         class_3965 var35 = var32 = GlobalsImpl11.ό(var8, var30, var29, var28, var27, var26, var25);
         if (var7 == 0) {
            if (var35 == null && var7 == 0) {
               continue;
            }

            var35 = var32;
         }

         var9 = var35;
         var3 = var16;
      }

      return var9;
   }

   private static boolean AutoCloseableImpl(class_55 var0, class_5321<class_1887> var1) {
      GlobalsImpl11.Վ();
      List var10002 = IMixinLootPool.getEntries();
      Iterator var12 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         class_79 var10004 = (class_79)Iterator.next();
         class_5321 var10 = var1;
         int var14 = ͱ(var10004, var10);

         while (var14 != 0) {
            var14 = 5 >> 2;
            int var10006 = 5 >> 2;
            if (var4 == false) {
               return (var14 != 0);
            }
         }
      }

      IMixinLootPool.getConditions();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         class_5341 var10007 = (class_5341)Iterator.next();
         class_5321 var11 = var1;
         int var15 = Ͷ(var10007, var11);

         while (var15 != 0) {
            var15 = 2 ^ 3;
            int var10009 = 2 ^ 3;
            if (var4 == false) {
               return (var15 != 0);
            }
         }
      }

      boolean var10008 = true;
      return false;
   }

   @Nullable
   public static class_3965 D(class_243 var0, class_2338 var1, class_265 var2, boolean var3, double var4, double var6) {
      int var10 = GlobalsImpl11.Վ();
      class_243 var17 = var0;
      boolean var10000 = WorldUtils.isReplaceble(var1);
      if (var10 == 0) {
         if (!var10000) {
            return null;
         }

         Object var28 = null;
         class_265 var29 = var2;
         var10000 = WorldUtils.checkCollision(var1, var29, (Predicate<class_1297>)var28);
      }

      if (var10000) {
         class_3965 var39 = null;
         double var11 = var4;
         class_2350[] var13;
         int var14 = (var13 = class_2350.values()).length;
         class_2338 var42 = 3 >> 2;
         boolean var10002 = true;
         class_2338 var15 = var42;

         while (var42 < var14) {
            label175: {
               class_2350 var16 = var13[var15];
               var42 = var1;
               class_2338 var38 = class_2338.method_10093(var16);
               class_2350 var18 = class_2350.method_10153();
               class_638.method_8621();
               boolean var10004 = class_2784.method_11952(var38);
               if (var10 == 0) {
                  if (!var10004 && var10 == 0) {
                     break label175;
                  }

                  var10004 = var3;
               }

               label155: {
                  if (var10 == 0) {
                     if (!var10004) {
                        break label155;
                     }

                     class_2350 var30 = var18;
                     var10004 = GlobalsImpl11.disconnectCommand(var38, var30);
                  }

                  if (!var10004 && var10 == 0) {
                     break label175;
                  }
               }

               class_2680 var19 = class_638.method_8320(var38);
               boolean var10006 = class_2680.method_45474();
               if (var10 != 0) {
                  continue;
               }

               if (!var10006) {
                  class_2338 var31 = var38;
                  class_2680.method_26220(Globals.mc.field_1687, var31);
                  label144:
                  if (!class_265.method_1110() || var10 != 0) {
                     int var10010;
                     label140: {
                        double var49;
                        var10010 = (var49 = var6 - var4) == 0.0 ? 0 : (var49 < 0.0 ? -1 : 1);
                        if (var10 == 0) {
                           if (var10010 < 0) {
                              var10010 = 3 >> 1;
                              int var45 = 3 >> 1;
                              break label140;
                           }

                           var10010 = 0;
                        }

                        boolean var10012 = true;
                     }

                     double var43;
                     label177: {
                        int var32 = var10010;
                        class_2350 var33 = var18;
                        class_243 var41 = GlobalsImpl11.Rusherhack$17(var38, var33, (var32 != 0));
                        double var20;
                        double var50;
                        int var10009 = (var50 = (var20 = class_243.method_1022(var41)) - var11) == 0.0 ? 0 : (var50 < 0.0 ? -1 : 1);
                        if (var10 == 0) {
                           if (var10009 > 0 && var10 == 0) {
                              break label144;
                           }

                           var43 = var20;
                           if (var10 != 0) {
                              break label177;
                           }

                           double var51;
                           var10009 = (var51 = var20 - var6) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
                        }

                        label127: {
                           if (var10009 > 0) {
                              int var10011;
                              label124: {
                                 class_746 var34 = Globals.mc.field_1724;
                                 class_242 var35 = class_242.field_1348;
                                 class_3960 var36 = class_3960.field_17559;
                                 class_243 var37 = var41;
                                 class_3965 var22;
                                 var44 = var22 = GlobalsImpl11.C_0271(var17, var37, var36, var35, var34);
                                 class_3965.method_17777();
                                 var10011 = class_2338.equals(var38);
                                 if (var10 == 0) {
                                    if (var10011 == 0) {
                                       var10011 = 5 >> 2;
                                       int var46 = 5 >> 2;
                                       break label124;
                                    }

                                    var10011 = 0;
                                 }

                                 boolean var10013 = true;
                              }

                              int var23 = var10011;
                              class_3965.method_17780();
                              int var47;
                              if (var16 != class_2350.method_10153()) {
                                 var47 = 3 & 5;
                                 int var10015 = 3 & 5;
                              } else {
                                 var47 = 0;
                                 boolean var48 = true;
                              }

                              int var40 = var47;
                              if (var10 != 0) {
                                 break label127;
                              }

                              if (class_3965.method_17783() == class_240.field_1332) {
                                 if (var10 != 0) {
                                    continue;
                                 }

                                 if (var23 != 0 || var40 != 0 && var10 == 0) {
                                    break label144;
                                 }
                              }
                           }

                           int var10014 = 3 ^ 3;
                           boolean var10016 = true;
                           var44 = new class_3965(var41, var18, var38, (var10014 != 0));
                        }

                        var39 = var44;
                        var43 = var20;
                     }

                     var11 = var43;
                  }
               }
            }

            var15++;
         }

         return var39;
      } else {
         return null;
      }
   }

   @Nullable
   public static class_3965 RusherhackImpl15(class_2338 var0, boolean var1, double var2, double var4) {
      boolean var18 = var1;
      class_2338 var19 = var0;
      class_265 var10001 = class_259.method_1077();
      double var12 = var4;
      double var14 = var2;
      boolean var16 = var18;
      class_265 var17 = var10001;
      return Ǜ(var19, var17, var16, var14, var12);
   }

   public static boolean Rusherhack$53(class_3965 var0, class_1268 var1, boolean var2) {
      boolean var13 = var2;
      class_3965 var14 = var0;
      boolean var10004 = true;
      int var10003 = 3 & 4;
      int var10005 = 2 ^ 3;
      int var9 = var10003;
      int var10 = var10005;
      boolean var11 = var13;
      class_1268 var12 = var1;
      return Ǜ(var14, var12, var11, (var10 != 0), var9);
   }

   private static boolean ͱ(class_79 var0, class_5321<class_1887> var1) {
      int var4 = GlobalsImpl11.Վ();
      class_79 var6 = var0;
      if (var4 == 0 && var6 instanceof class_69 var5) {
         IMixinCompositeEntryBase.getChildren();
         Iterator var14 = List.iterator();

         while (Iterator.hasNext()) {
            class_79 var10004 = (class_79)Iterator.next();
            class_5321 var12 = var1;
            int var18 = ͱ(var10004, var12);

            while (var18 != 0) {
               var18 = 3 >> 1;
               int var10006 = 3 >> 1;
               if (var4 == 0) {
                  return (var18 != 0);
               }
            }
         }
      }

      IMixinLootPoolEntryContainer.getConditions();
      Iterator var16 = List.iterator();

      while (Iterator.hasNext()) {
         class_5341 var19 = (class_5341)Iterator.next();
         class_5321 var13 = var1;
         int var20 = Ͷ(var19, var13);

         while (var20 != 0) {
            var20 = 2 ^ 3;
            int var21 = 2 ^ 3;
            if (var4 == 0) {
               return (var20 != 0);
            }
         }
      }

      boolean var10003 = var6 instanceof class_85;
      if (var4 == 0) {
         if (var10003) {
            class_85 var17 = (class_85)var6;
            IMixinLootPoolSingletonContainer.getFunctions();
            Iterator var15 = List.iterator();

            label53:
            while (Iterator.hasNext()) {
               class_117 var7;
               class_94 var10007 = (var7 = (class_117)Iterator.next()) instanceof class_94;

               do {
                  if (var4 == 0) {
                     if (var10007 == false) {
                        continue label53;
                     }

                     var10007 = (class_94 & IMixinApplyBonusCount)var7;
                     IMixinApplyBonusCount.getEnchantment();
                     class_6880.method_40225(var1);
                  }

                  if (var10007 == false) {
                     continue label53;
                  }

                  var10007 = 4 ^ 5;
                  int var10009 = 4 ^ 5;
               } while (var4 != 0);

               return (boolean)var10007;
            }
         }

         var10003 = false;
         boolean var10005 = true;
      }

      return var10003;
   }

   public static boolean C_01D4(class_2680 var0, class_1799 var1) {
      class_2680 var5 = var0;
      GlobalsImpl11.Ĳ();
      class_2248 var11 = class_2680.method_26204();
      class_2680 var4 = var5;
      class_2680 var10002 = HashSet.contains(var11);
      if (var4 != false) {
         if (var10002 == false) {
            int var13 = 5 >> 3;
            boolean var15 = true;
            return (var13 != 0);
         }

         var10002 = var5;
         class_2680.method_29291();
      }

      if (var4 != false) {
         label38:
         if (var10002 != false) {
            class_2680 var10 = var5;
            boolean var12 = ItemUtils.isCorrectToolForDrops(var1, var10);
            if (var4 != false) {
               if (var12) {
                  break label38;
               }

               var12 = false;
               boolean var10004 = true;
            }

            return var12;
         }

         var10002 = true;
         boolean var14 = true;
      }

      return (boolean)var10002;
   }

   @Nullable
   public static class_3965 Ǜ(class_2338 var0, class_265 var1, boolean var2, double var3, double var5) {
      boolean var20 = var2;
      class_2338 var21 = var0;
      class_243 var10001 = class_746.method_33571();
      double var13 = var5;
      double var15 = var3;
      boolean var17 = var20;
      class_265 var18 = var1;
      class_2338 var19 = var21;
      return D(var10001, var19, var18, var17, var15, var13);
   }

   @Nullable
   public static class_3965 Rusherhack$284(class_2338 var0, boolean var1, boolean var2, double var3) {
      boolean var16 = var2;
      class_2338 var17 = var0;
      class_265 var10001 = class_259.method_1077();
      double var11 = var3;
      boolean var13 = var16;
      boolean var14 = var1;
      class_265 var15 = var10001;
      return CommandImpl8(var17, var15, var14, var13, var11);
   }

   public static boolean Š(class_2338 var0, class_1268 var1, boolean var2, boolean var3) {
      int var6 = GlobalsImpl11.Ĳ();
      boolean var17 = var2;
      class_2338 var19 = var0;
      double var11 = PlayerUtils.getBlockReach();
      boolean var13 = var3;
      boolean var14 = var17;
      class_3965 var18;
      if ((var18 = Rusherhack$284(var19, var14, var13, var11)) == null) {
         int var20 = 3 >> 2;
         boolean var10002 = true;
         return (var20 != 0);
      } else {
         int var15 = 3 & 5;
         class_1268 var16 = var1;
         return Rusherhack$53(var18, var16, (var15 != 0));
      }
   }

   @Nullable
   public static class_3965 CommandImpl8(class_2338 var0, class_265 var1, boolean var2, boolean var3, double var4) {
      boolean var18 = var3;
      class_2338 var19 = var0;
      class_243 var10001 = class_746.method_33571();
      double var12 = var4;
      boolean var14 = var18;
      boolean var15 = var2;
      class_265 var16 = var1;
      class_2338 var17 = var19;
      return LogImpl(var10001, var17, var16, var15, var14, var12);
   }

   public static boolean Rusherhack$12(class_1297 var0, class_1268 var1) {
      class_1297 var5 = var0;
      int var10000 = GlobalsImpl11.Ĳ();
      int var10 = 3 >> 1;
      class_3966 var16 = new class_3966(var5, GlobalsImpl11.Module_0FEF57(var5, (var10 != 0)));
      int var4 = var10000;
      class_1268 var11 = var1;
      class_3966 var12 = var16;
      class_1297 var13 = var5;
      class_1269 var17 = class_636.method_2917(Globals.mc.field_1724, var13, var12, var11);
      boolean var10002 = class_1269.method_23665();
      if (var4 != 0) {
         if (!var10002) {
            class_1268 var14 = var1;
            class_1297 var15 = var5;
            var17 = class_636.method_2905(Globals.mc.field_1724, var15, var14);
         }

         var10002 = var17 instanceof class_9860;
      }

      if (var4 != 0) {
         if (var10002 && class_9860.comp_2909() == class_9861.field_52427) {
            class_746.method_6104(var1);
            int var10006 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10002 = false;
         boolean var10004 = true;
      }

      return var10002;
   }

   public static boolean Ǜ(class_3965 var0, class_1268 var1, boolean var2, boolean var3, int var4) {
      int var7;
      class_3965 var10;
      class_746 var10000;
      label91: {
         var7 = GlobalsImpl11.Ĳ();
         var10 = var0;
         var10000 = (class_746)var2;
         label90:
         if (var7 != 0) {
            if (var2 != false) {
               var10000 = Globals.mc.field_1724;
               class_1799 var10001 = class_746.method_5998(var1);
               class_3965 var15 = var10;
               boolean var20 = EventImpl8(var10001, var15);
               if (var7 == 0) {
                  break label90;
               }

               if (var20) {
                  int var10003 = 3 >> 1;
                  break label91;
               }
            }

            var10000 = false;
         }

         boolean var10002 = true;
      }

      Object var8;
      class_10185 var9;
      label81: {
         var19 = var10000;
         RusherHackAPI.getServerState();
         var8 = IServerState.isPlayerSneaking();
         RusherHackAPI.getServerState();
         var9 = IServerState.getInput();
         class_746 var21 = var19;
         if (var7 != 0) {
            if (var19 == false) {
               break label81;
            }

            var21 = (class_746)var8;
         }

         if (var21 == false) {
            new class_2851();
            InputBuilder var10005 = new InputBuilder(var9);
            int var10008 = 3 >> 1;
            this(InputBuilder.build());
            class_634.method_52787((class_2596<?>)var10005);
         }
      }

      Object var22;
      label75: {
         var18 = class_1269.field_5812;
         if (var7 != 0) {
            if (var3) {
               var22 = Globals.mc.field_1761;
               class_3965 var16 = var10;
               class_1268 var17 = var1;
               var18 = class_636.method_2896(Globals.mc.field_1724, var17, var16);
               break label75;
            }

            IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem();
            class_634.method_52787(new class_2885(var1, var10, var4));
         }

         var22 = var18;
      }

      var22 = var22 instanceof class_9860;
      if (var7 != 0) {
         if (var22 != 0 && class_9860.comp_2909() == class_9861.field_52427) {
            class_746.method_6104(var1);
         }

         var22 = var19;
      }

      if (var7 != 0) {
         if (var22 != 0) {
            if (var7 == 0) {
               return (boolean)var8;
            }

            if (var8 == false) {
               class_634.method_52787(new class_2851(var9));
            }
         }

         var22 = var18;
         class_1269.method_23665();
      }

      return (boolean)var22;
   }

   public static boolean Rusherhack$35(class_2680 var0, class_1799 var1) {
      class_2680 var5 = var0;
      GlobalsImpl11.Վ();
      class_2248 var11 = class_2680.method_26204();
      class_2680 var4 = var5;
      class_2680 var10002 = HashSet.contains(var11);
      if (var4 == false) {
         if (var10002 == false) {
            int var13 = 5 >> 3;
            boolean var15 = true;
            return (var13 != 0);
         }

         var10002 = var5;
         class_2680.method_29291();
      }

      if (var4 == false) {
         label38:
         if (var10002 != false) {
            class_2680 var10 = var5;
            boolean var12 = ItemUtils.isCorrectToolForDrops(var1, var10);
            if (var4 == false) {
               if (var12) {
                  break label38;
               }

               var12 = false;
               boolean var10004 = true;
            }

            return var12;
         }

         var10002 = true;
         boolean var14 = true;
      }

      return (boolean)var10002;
   }

   @Nullable
   public static class_3965 LogImpl(class_243 var0, class_2338 var1, class_265 var2, boolean var3, boolean var4, double var5) {
      boolean var20 = var4;
      class_243 var21 = var0;
      double var13 = var20 ? -1.0 : var5;
      double var15 = var5;
      boolean var17 = var3;
      class_265 var18 = var2;
      class_2338 var19 = var1;
      return D(var21, var19, var18, var17, var15, var13);
   }

   private static boolean Ͷ(class_5341 var0, class_5321<class_1887> var1) {
      int var4 = GlobalsImpl11.Վ();
      class_5341 var6 = var0;
      class_223 var10000 = var6 instanceof class_186;
      if (var4 == 0) {
         if (var10000 != false) {
            IMixinCompositeLootItemCondition.getTerms();
            Iterator var8 = List.iterator();

            while (Iterator.hasNext()) {
               class_5341 var10004 = (class_5341)Iterator.next();
               class_5321 var15 = var1;
               int var27 = Ͷ(var10004, var15);

               while (var27 != 0) {
                  var27 = 3 & 5;
                  int var10006 = 3 & 5;
                  if (var4 == 0) {
                     return (var27 != 0);
                  }
               }
            }
         }

         var10000 = var6 instanceof class_223;
      }

      label194:
      if (var4 == 0) {
         if (var10000 != false) {
            var10000 = (class_223)var6;
            Optional var23 = class_223.comp_1884();
            boolean var10002 = Optional.isPresent();
            if (var4 != 0) {
               break label194;
            }

            if (var10002) {
               class_2073 var19 = (class_2073)Optional.get();
               class_9305 var7 = new class_9305(class_9304.field_49385);
               Optional var5;
               Optional var10003 = var5 = GlobalsImpl14.ColorSetting$9(var1);
               if (var4 == 0) {
                  if (Optional.isEmpty()) {
                     int var28 = 3 >> 2;
                     boolean var30 = true;
                     return (var28 != 0);
                  }

                  Optional.get();
               }

               class_9323 var9;
               class_2073 var10012;
               var20 = (class_6883)var10003;
               int var16 = 3 & 5;
               class_9305.method_57547(var20, var16);
               class_9323.method_57827();
               class_9304 var17 = class_9305.method_57549();
               class_9324.method_57840((class_9331<class_9304>)var7, var17);
               var9 = class_9324.method_57838();
               class_9323.method_57827();
               class_9304 var18 = class_9305.method_57549();
               class_9324.method_57840((class_9331<class_9304>)var7, var18);
               var22 = class_9324.method_57838();
               class_2073.comp_2374();
               var10012 = class_10914.method_68680();
               label186:
               if (var4 == 0) {
                  if (var10012 == false) {
                     var10012 = var19;
                     class_2073.comp_2374();
                     boolean var10014 = class_10914.method_68682(var9);
                     if (var4 != 0) {
                        break label186;
                     }

                     if (var10014) {
                        int var10016 = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }

                  var10012 = var19;
                  class_2073.comp_2374();
                  class_10914.method_68680();
               }

               if (var4 != 0) {
                  break label194;
               }

               if (var10012 == false) {
                  Optional var10;
                  Object var31;
                  class_2073.comp_2374();
                  class_10914.comp_3833();
                  class_9329.method_57870();
                  var31 = var10 = class_9326.method_57845(class_9334.field_49633);
                  label176:
                  if (var4 == 0) {
                     if (var31 != null) {
                        var31 = var10;
                        if (var4 != 0) {
                           break label176;
                        }

                        if (Optional.isPresent()) {
                           if (var4 != 0) {
                              break label176;
                           }

                           class_9304 var10018 = (class_9304)Optional.get();
                           if (class_9304.method_57536(var20) > 0) {
                              int var10021 = 3 >> 1;
                              return (3 >> 1 != 0);
                           }
                        }
                     }

                     var31 = var19;
                     class_2073.comp_2374();
                     class_10914.comp_3833();
                     class_9329.method_57870();
                     var10 = class_9326.method_57845(class_9334.field_49643);
                  }

                  label165:
                  if (var4 == 0) {
                     if (var31 != null) {
                        var31 = var10;
                        if (var4 != 0) {
                           break label165;
                        }

                        if (Optional.isPresent()) {
                           class_9304 var33 = (class_9304)Optional.get();
                           if (var4 != 0) {
                              break label165;
                           }

                           if (class_9304.method_57536(var20) > 0) {
                              int var36 = 3 >> 1;
                              return (3 >> 1 != 0);
                           }
                        }
                     }

                     var31 = var19;
                     class_2073.comp_2374();
                     class_10914.comp_3834();
                     Map.get(class_9361.field_49807);
                  }

                  class_9360 var21;
                  var31 = var21 = (class_9360)var31;
                  label154:
                  if (var4 == 0) {
                     if (var31 != null) {
                        var31 = var21;
                        if (var4 != 0) {
                           break label154;
                        }

                        if (class_9360.method_58161(var9)) {
                           int var34 = 3 & 5;
                           return true & true;
                        }
                     }

                     var31 = var19;
                     class_2073.comp_2374();
                     class_10914.comp_3834();
                     class_9360 var10019 = (class_9360)Map.get(class_9361.field_49808);
                  }

                  if (var4 != 0 || var31 != null) {
                     boolean var10017 = class_9360.method_58161(var22);
                     if (var4 != 0) {
                        break label194;
                     }

                     if (var10017) {
                        int var35 = 2 ^ 3;
                        return true ^ true;
                     }
                  }
               }
            }
         }

         var10000 = var6 instanceof class_182;
      }

      if (var4 == 0) {
         if (var10000 != false) {
            class_182 var37 = (class_182)var6;
            class_6880 var24 = class_182.comp_1867();
            boolean var25 = class_6880.method_40225(var1);
            if (var4 != 0) {
               return (boolean)var37;
            }

            if (var25) {
               int var29 = 2 ^ 3;
               return true ^ true;
            }
         }

         var10000 = false;
         boolean var26 = true;
      }

      return (boolean)var10000;
   }

   private static Throwable a(Throwable var0) {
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
