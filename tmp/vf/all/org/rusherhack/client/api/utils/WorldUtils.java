package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_3532;
import net.minecraft.class_5577;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinLevel;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class WorldUtils implements Globals {
   private static boolean ҩ;
   private static final long a = C_D10D50.a(-7235889997966448180L, -6052380878997524209L, MethodHandles.lookup().lookupClass()).a(192063188279386L);
   private static final Object[] b = new Object[118];
   private static final String[] c = new String[118];

   public static List<class_1297> getEntities() {
      long var0 = a ^ 93478844076350L;
      long var10001 = -5695866918225590172L;
      return getEntities((Predicate<class_1297>)null);
   }

   public static boolean isRaining() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/WorldUtils.a J
      // 03: ldc2_w 12007173598145
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 720591067867096902
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w 722525649070187308
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 727162375224298620
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 24: checkcast org/rusherhack/client/api/accessors/world/IMixinLevel
      // 27: ldc2_w 720797089850008708
      // 2a: lload 0
      // 2b: pop2
      // 2c: pop2
      // 2d: invokeinterface org/rusherhack/client/api/accessors/world/IMixinLevel.getRainLevel ()F 1
      // 32: f2d
      // 33: ldc2_w 0.2
      // 36: dcmpl
      // 37: aload 2
      // 38: ifnonnull 66
      // 3b: ifle 62
      // 3e: goto 4e
      // 41: ldc2_w 722292178305398492
      // 44: lload 0
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: bipush 4
      // 4f: bipush 5
      // 50: ixor
      // 51: dup
      // 52: dup
      // 53: pop2
      // 54: ireturn
      // 55: ldc2_w 722292178305398492
      // 58: lload 0
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: bipush 0
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: ireturn
   }

   public static List<class_1297> getEntitiesSorted() {
      long var0 = a ^ 100849738466520L;
      long var10000 = 7286749896943111221L;
      long var10001 = 7285541342237232719L;
      class_1297 var2 = Globals.mc.method_1560();
      var10001 = 7281249674607887431L;
      return getEntitiesSorted(var2);
   }

   public static List<class_2338> getCircle(class_2382 var0, float var1) {
      long var2 = a ^ 6415890025383L;
      class_2382 var16 = var0;
      ArrayList var9 = new ArrayList();
      long var17 = -6168239356822681824L;
      String var18 = ItemUtils.ү();
      long var10002 = -6167862978692097104L;
      int var15 = class_3532.method_15386(var1);
      String var4 = var18;
      var10002 = -6169806364083596714L;
      int var6 = var0.method_10263();
      long var10001 = -6164845611318376797L;
      int var7 = var0.method_10260();
      int var8;
      int var19 = var8 = var6 - var15;

      label49:
      while (true) {
         int var22 = var6 + var15;

         label46:
         while (var19 <= var22) {
            int var5;
            var19 = var5 = var7 - var15;

            while (var19 <= var7 + var15) {
               int var20 = var6 - var8;
               var10001 = -6168292922130500587L;
               int var10 = class_3532.method_34954(var20);
               int var21 = var7 - var5;
               var10001 = -6168292922130500587L;
               int var11 = class_3532.method_34954(var21);

               try {
                  var19 = var10 + var11;
                  if (var4 != null) {
                     continue;
                  }

                  var10002 = -6168292922130500587L;
                  var22 = class_3532.method_34954(var15);
                  if (var4 != null) {
                     continue label46;
                  }
               } catch (class_151 var13) {
                  var10001 = -6169905278580549958L;
                  throw a(var13);
               }

               try {
                  if (var19 <= var22) {
                     long var10005 = -6166254730159250617L;
                     class_2338 var27 = new class_2338(var8, var16.method_10264(), var5);
                     var10002 = -6168354065370299656L;
                     var9.add(var27);
                  }
               } catch (class_151 var12) {
                  var10001 = -6169905278580549958L;
                  throw a(var12);
               }

               var19 = ++var5;
            }

            var19 = ++var8;
            continue label49;
         }

         return var9;
      }
   }

   public static List<class_1297> getEntitiesSorted(class_1297 var0, Predicate<class_1297> var1) {
      long var2 = a ^ 70827868863108L;
      class_1297 var6 = var0;
      long var10001 = -7255824183530167330L;
      List var5;
      List var7 = var5 = getEntities(var1);
      ToDoubleFunction var8 = var1x -> {
         long var2x = a ^ 135572902035558L;
         long var10002x = -2183745153204584643L;
         return var1x.method_5858(var6);
      };
      long var10002 = -7253906717981954047L;
      Comparator var9 = Comparator.comparingDouble(var8);
      var10002 = -7259169676899474588L;
      var7.sort(var9);
      return var5;
   }

   public static boolean checkCollision(class_2338 var0) {
      long var1 = a ^ 113866480466016L;
      long var10001 = -7372859792987460985L;
      class_265 var3 = class_259.method_1077();
      long var10003 = -7370788488399754754L;
      return checkCollision(var0, var3, (Predicate)null);
   }

   public static List<class_2818> getChunks() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/WorldUtils.a J
      // 03: ldc2_w 103066820336746
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -167940966795292435
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: new java/util/ArrayList
      // 14: dup
      // 15: invokespecial java/util/ArrayList.<init> ()V
      // 18: astore 3
      // 19: astore 2
      // 1a: ldc2_w -167272649607080825
      // 1d: lload 0
      // 1e: pop2
      // 1f: pop2
      // 20: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23: ldc2_w -163201587284411433
      // 26: lload 0
      // 27: pop2
      // 28: pop2
      // 29: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2c: aload 2
      // 2d: ifnonnull 65
      // 30: ifnull db
      // 33: goto 43
      // 36: ldc2_w -167389931641486985
      // 39: lload 0
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: ldc2_w -167272649607080825
      // 46: lload 0
      // 47: pop2
      // 48: pop2
      // 49: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4c: ldc2_w -163201587284411433
      // 4f: lload 0
      // 50: pop2
      // 51: pop2
      // 52: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 55: goto 65
      // 58: ldc2_w -167389931641486985
      // 5b: lload 0
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: ldc2_w -168906666307027748
      // 68: lload 0
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual net/minecraft/class_638.method_2935 ()Lnet/minecraft/class_631;
      // 6e: checkcast org/rusherhack/client/api/accessors/world/IMixinClientChunkCache
      // 71: ldc2_w -162370341228870751
      // 74: lload 0
      // 75: pop2
      // 76: pop2
      // 77: invokeinterface org/rusherhack/client/api/accessors/world/IMixinClientChunkCache.getStorage ()Lnet/minecraft/class_631$class_3681; 1
      // 7c: ldc2_w -169418670177618183
      // 7f: lload 0
      // 80: pop2
      // 81: pop2
      // 82: getfield net/minecraft/class_631$class_3681.field_16251 Ljava/util/concurrent/atomic/AtomicReferenceArray;
      // 85: astore 4
      // 87: bipush 3
      // 88: bipush 3
      // 89: ixor
      // 8a: bipush 1
      // 8b: dup
      // 8c: pop2
      // 8d: dup
      // 8e: istore 5
      // 90: aload 4
      // 92: ldc2_w -170030320907039736
      // 95: lload 0
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.length ()I
      // 9b: if_icmpge db
      // 9e: aload 4
      // a0: iload 5
      // a2: ldc2_w -163803731379114091
      // a5: lload 0
      // a6: pop2
      // a7: pop2
      // a8: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.get (I)Ljava/lang/Object;
      // ab: checkcast net/minecraft/class_2818
      // ae: dup
      // af: astore 6
      // b1: ifnull d3
      // b4: aload 3
      // b5: aload 6
      // b7: ldc2_w -168670854506736331
      // ba: lload 0
      // bb: pop2
      // bc: pop2
      // bd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // c2: pop
      // c3: goto d3
      // c6: ldc2_w -167389931641486985
      // c9: lload 0
      // ca: pop2
      // cb: pop2
      // cc: checkcast net/minecraft/class_151
      // cf: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d2: athrow
      // d3: iinc 5 1
      // d6: iload 5
      // d8: goto 90
      // db: aload 3
      // dc: areturn
   }

   public static List<class_1297> getEntitiesSorted(class_1297 var0) {
      long var1 = a ^ 108285920268986L;
      long var10002 = -904665496913091268L;
      return getEntitiesSorted(var0, (Predicate)null);
   }

   public static int getMaxY() {
      long var0 = a ^ 47046559340325L;
      long var10000 = 3954948950171836360L;
      long var10001 = 3959585951208059032L;
      var10001 = 3956229274354682313L;
      return Globals.mc.field_1687.method_31600();
   }

   public static boolean checkCollision(class_2338 param0, class_265 param1, Predicate<class_1297> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/WorldUtils.a J
      // 003: ldc2_w 2629119403741
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 5123976307069348442
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: aload 5
      // 019: ifnonnull 07a
      // 01c: ldc2_w 5121758261288937360
      // 01f: lload 3
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 025: ifeq 04c
      // 028: goto 038
      // 02b: ldc2_w 5123425561846545344
      // 02e: lload 3
      // 02f: pop2
      // 030: pop2
      // 031: checkcast net/minecraft/class_151
      // 034: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 037: athrow
      // 038: bipush 5
      // 039: bipush 2
      // 03a: ishr
      // 03b: dup
      // 03c: dup
      // 03d: pop2
      // 03e: ireturn
      // 03f: ldc2_w 5123425561846545344
      // 042: lload 3
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 1
      // 04d: aload 6
      // 04f: ldc2_w 5122308931523629881
      // 052: lload 3
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 058: i2d
      // 059: aload 6
      // 05b: ldc2_w 5123718571792274783
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 064: i2d
      // 065: aload 6
      // 067: ldc2_w 5121336684045728434
      // 06a: lload 3
      // 06b: pop2
      // 06c: pop2
      // 06d: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 070: i2d
      // 071: ldc2_w 5118996636063515459
      // 074: lload 3
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual net/minecraft/class_265.method_1096 (DDD)Lnet/minecraft/class_265;
      // 07a: astore 1
      // 07b: ldc2_w 5123660071993388592
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 084: ldc2_w 5119307294180196704
      // 087: lload 3
      // 088: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/utils/WorldUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: aconst_null
      // 08e: aload 1
      // 08f: ldc2_w 5119404047384028475
      // 092: lload 3
      // 093: pop2
      // 094: pop2
      // 095: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 098: ldc2_w 5124111146806799517
      // 09b: lload 3
      // 09c: invokedynamic Ì (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/utils/WorldUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 5119340928557716294
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ac: astore 0
      // 0ad: aload 0
      // 0ae: ldc2_w 5121123950138371845
      // 0b1: lload 3
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b9: ifeq 1b5
      // 0bc: aload 0
      // 0bd: ldc2_w 5121660209971958439
      // 0c0: lload 3
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c8: checkcast net/minecraft/class_1297
      // 0cb: dup
      // 0cc: astore 7
      // 0ce: ldc2_w 5124130797140131508
      // 0d1: lload 3
      // 0d2: invokedynamic Ì (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/WorldUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 5
      // 0d9: ifnonnull 1b9
      // 0dc: aload 5
      // 0de: ifnonnull 10f
      // 0e1: goto 0f1
      // 0e4: ldc2_w 5123425561846545344
      // 0e7: lload 3
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: ifne 0ad
      // 0f4: goto 104
      // 0f7: ldc2_w 5123425561846545344
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 7
      // 106: ldc2_w 5121578915954734575
      // 109: lload 3
      // 10a: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/WorldUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ifne 123
      // 112: aload 0
      // 113: goto 0ae
      // 116: ldc2_w 5123425561846545344
      // 119: lload 3
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: aload 2
      // 124: aload 5
      // 126: ifnonnull 13d
      // 129: ifnull 173
      // 12c: goto 13c
      // 12f: ldc2_w 5123425561846545344
      // 132: lload 3
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: aload 2
      // 13d: aload 7
      // 13f: ldc2_w 5122254452652276892
      // 142: lload 3
      // 143: pop2
      // 144: pop2
      // 145: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 14a: aload 5
      // 14c: ifnonnull 1a6
      // 14f: ifne 173
      // 152: goto 162
      // 155: ldc2_w 5123425561846545344
      // 158: lload 3
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: aload 0
      // 163: goto 0ae
      // 166: ldc2_w 5123425561846545344
      // 169: lload 3
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: aload 1
      // 174: aload 7
      // 176: ldc2_w 5124532885655765916
      // 179: lload 3
      // 17a: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/api/utils/WorldUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w 5122828742002308000
      // 182: lload 3
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_238
      // 188: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 18b: ldc2_w 5121789426724884609
      // 18e: lload 3
      // 18f: pop2
      // 190: pop2
      // 191: getstatic net/minecraft/class_247.field_16896 Lnet/minecraft/class_247;
      // 194: ldc2_w 5124735962469369327
      // 197: lload 3
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_247
      // 19d: checkcast net/minecraft/class_265
      // 1a0: checkcast net/minecraft/class_265
      // 1a3: invokestatic net/minecraft/class_259.method_1074 (Lnet/minecraft/class_265;Lnet/minecraft/class_265;Lnet/minecraft/class_247;)Z
      // 1a6: ifeq 0ad
      // 1a9: bipush 3
      // 1aa: bipush 3
      // 1ab: ixor
      // 1ac: bipush 1
      // 1ad: dup
      // 1ae: pop2
      // 1af: aload 5
      // 1b1: ifnonnull 0b9
      // 1b4: ireturn
      // 1b5: bipush 1
      // 1b6: dup
      // 1b7: dup
      // 1b8: pop2
      // 1b9: ireturn
   }

   public static int getMinY() {
      long var0 = a ^ 30207176973324L;
      long var10000 = -4770441558586338079L;
      long var10001 = -4766365583361262671L;
      var10001 = -4772872051479337126L;
      return Globals.mc.field_1687.method_31607();
   }

   public static boolean isThundering() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/WorldUtils.a J
      // 003: ldc2_w 85984034368759
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w 952028748059484272
      // 00b: lload 0
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 011: astore 2
      // 012: ldc2_w 950446335162442778
      // 015: lload 0
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01b: ldc2_w 946075380505381706
      // 01e: lload 0
      // 01f: pop2
      // 020: pop2
      // 021: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 024: ldc2_w 954614649172878912
      // 027: lload 0
      // 028: pop2
      // 029: pop2
      // 02a: invokevirtual net/minecraft/class_1937.method_8597 ()Lnet/minecraft/class_2874;
      // 02d: ldc2_w 954759837454550337
      // 030: lload 0
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual net/minecraft/class_2874.comp_642 ()Z
      // 036: aload 2
      // 037: ifnonnull 0ac
      // 03a: ifeq 098
      // 03d: goto 04d
      // 040: ldc2_w 950360886150541802
      // 043: lload 0
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: ldc2_w 950446335162442778
      // 050: lload 0
      // 051: pop2
      // 052: pop2
      // 053: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 056: ldc2_w 946075380505381706
      // 059: lload 0
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 05f: ldc2_w 954614649172878912
      // 062: lload 0
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual net/minecraft/class_1937.method_8597 ()Lnet/minecraft/class_2874;
      // 068: ldc2_w 953645169588759441
      // 06b: lload 0
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual net/minecraft/class_2874.comp_643 ()Z
      // 071: aload 2
      // 072: ifnonnull 0f3
      // 075: goto 085
      // 078: ldc2_w 950360886150541802
      // 07b: lload 0
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ifeq 0ad
      // 088: goto 098
      // 08b: ldc2_w 950360886150541802
      // 08e: lload 0
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: bipush 0
      // 099: bipush 1
      // 09a: dup
      // 09b: pop2
      // 09c: goto 0ac
      // 09f: ldc2_w 950360886150541802
      // 0a2: lload 0
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ireturn
      // 0ad: ldc2_w 950446335162442778
      // 0b0: lload 0
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b6: ldc2_w 946075380505381706
      // 0b9: lload 0
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0bf: checkcast org/rusherhack/client/api/accessors/world/IMixinLevel
      // 0c2: ldc2_w 951565791568875646
      // 0c5: lload 0
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokeinterface org/rusherhack/client/api/accessors/world/IMixinLevel.getThunderLevel ()F 1
      // 0cd: ldc2_w 950446335162442778
      // 0d0: lload 0
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6: ldc2_w 946075380505381706
      // 0d9: lload 0
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0df: checkcast org/rusherhack/client/api/accessors/world/IMixinLevel
      // 0e2: ldc2_w 952104477377635250
      // 0e5: lload 0
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokeinterface org/rusherhack/client/api/accessors/world/IMixinLevel.getRainLevel ()F 1
      // 0ed: fmul
      // 0ee: f2d
      // 0ef: ldc2_w 0.9
      // 0f2: dcmpl
      // 0f3: aload 2
      // 0f4: ifnonnull 122
      // 0f7: ifle 11e
      // 0fa: goto 10a
      // 0fd: ldc2_w 950360886150541802
      // 100: lload 0
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: bipush 4
      // 10b: bipush 5
      // 10c: ixor
      // 10d: dup
      // 10e: dup
      // 10f: pop2
      // 110: ireturn
      // 111: ldc2_w 950360886150541802
      // 114: lload 0
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_151
      // 11a: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11d: athrow
      // 11e: bipush 0
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: ireturn
   }

   public static List<class_1297> getEntities(Predicate<class_1297> var0) {
      long var1 = a ^ 38470378119325L;
      long var10000 = -4513691131604603878L;
      String var3 = ItemUtils.ү();
      Predicate var5 = var0;

      try {
         var10000 = -4514078895065651088L;
         long var21 = -4518431741078157536L;
         if (Globals.mc.field_1687 == null) {
            return new ArrayList<>();
         }
      } catch (class_151 var10) {
         long var10001 = -4514241807101035136L;
         throw a(var10);
      }

      ArrayList var4 = new ArrayList();
      var10000 = -4514078895065651088L;
      long var22 = -4518431741078157536L;
      IMixinLevel var14 = (IMixinLevel)Globals.mc.field_1687;
      var22 = -4514942909904707671L;
      class_5577 var15 = var14.getEntities();
      var22 = -4515195853674097913L;
      Iterable var16 = var15.method_31803();
      var22 = -4517050523496996056L;
      Iterator var11 = var16.iterator();

      while (true) {
         Iterator var17 = var11;

         class_1297 var6;
         while (true) {
            var22 = -4516613993594574523L;
            if (!var17.hasNext()) {
               return var4;
            }

            var22 = -4516008395808762649L;
            class_1297 var18 = var6 = (class_1297)var11.next();

            try {
               if (var18 != null) {
                  break;
               }

               var17 = var11;
            } catch (class_151 var9) {
               var22 = -4514241807101035136L;
               throw a(var9);
            }
         }

         label49: {
            label48: {
               label47: {
                  try {
                     var19 = var5;
                     if (var3 != null) {
                        break label47;
                     }

                     if (var5 == null) {
                        break label48;
                     }
                  } catch (class_151 var8) {
                     var22 = -4514241807101035136L;
                     throw a(var8);
                  }

                  var19 = var5;
               }

               try {
                  long var10002 = -4515483354715194660L;
                  boolean var20 = var19.test(var6);
                  if (var3 != null) {
                     break label49;
                  }

                  if (!var20) {
                     continue;
                  }
               } catch (class_151 var7) {
                  var22 = -4514241807101035136L;
                  throw a(var7);
               }
            }

            long var31 = -4512679942384506430L;
            var4.add(var6);
         }

         if (var3 != null) {
            return var4;
         }
      }
   }

   public static List<class_2586> getBlockEntities(boolean var0) {
      long var1 = a ^ 129000159665129L;
      boolean var4 = var0;
      ArrayList var9 = new ArrayList();
      long var10000 = 8802411343084377966L;
      String var10 = ItemUtils.ү();
      long var10001 = 8802847444769664616L;
      List var15 = getChunks();
      long var10002 = 8809034567899295346L;
      Iterator var5 = var15.iterator();
      String var3 = var10;

      label38:
      while (true) {
         Iterator var11 = var5;

         label36:
         while (true) {
            var10001 = 8801603974633689649L;
            if (!var11.hasNext()) {
               try {
                  if (var4) {
                     ToDoubleFunction var25 = var0x -> {
                        long var1x = a ^ 4046613004421L;
                        long var10001x = 7009056921356966964L;
                        class_2338 var10000x = var0x.method_11016();
                        var10001x = 7012414010334465732L;
                        class_243 var3x = var10000x.method_46558();
                        var10001x = 7008415184428501096L;
                        long var10002x = 7009335322886605330L;
                        class_1297 var6x = Globals.mc.method_1560();
                        var10002x = 7013396597159951863L;
                        class_243 var7x = var6x.method_73189();
                        var10002x = 7013549258802892293L;
                        return var3x.method_1022(var7x);
                     };
                     var10002 = 8807289881917804908L;
                     Comparator var26 = Comparator.comparingDouble(var25);
                     var10002 = 8804267454841307657L;
                     var9.sort(var26);
                  }

                  return var9;
               } catch (class_151 var8) {
                  var10001 = 8804087916261263092L;
                  throw a(var8);
               }
            }

            var10001 = 8802212785022480275L;
            class_2818 var12 = (class_2818)var5.next();
            var10001 = 8800208276093914350L;
            Map var13 = var12.method_12214();
            var10001 = 8808665002846493960L;
            Set var14 = var13.entrySet();
            var10001 = 8801652598513024570L;
            var11 = var14.iterator();

            while (true) {
               Iterator var6 = var11;

               while (true) {
                  var10001 = 8801603974633689649L;
                  if (!var11.hasNext()) {
                     continue label38;
                  }

                  var10001 = 8802212785022480275L;
                  Entry var7 = (Entry)var6.next();
                  var10002 = 8801891256756887262L;
                  class_2586 var23 = (class_2586)var7.getValue();
                  var10002 = 8803387381201605302L;
                  var9.add(var23);
                  var11 = var6;
                  if (var3 != null) {
                     break;
                  }

                  if (var3 != null) {
                     continue label36;
                  }
               }
            }
         }
      }
   }

   public static List<class_2338> getSphere(class_2382 var0, float var1) {
      long var2 = a ^ 909270583152L;
      long var10003 = 2789900101874723422L;
      return getSphere(var0, var1, (Predicate)null);
   }

   public static class_2338 getBlockPos(class_243 var0) {
      long var1 = a ^ 12521415557873L;
      long var10003 = -2079048644572604401L;
      var10003 = -2072186996362352181L;
      int var10002 = class_3532.method_15357(var0.field_1352);
      long var10004 = -2079380967784294951L;
      var10004 = -2072186996362352181L;
      int var4 = class_3532.method_15357(var0.field_1351);
      long var10005 = -2075518905907181871L;
      var10005 = -2072186996362352181L;
      return new class_2338(var10002, var4, class_3532.method_15357(var0.field_1350));
   }

   public static boolean isReplaceble(class_2338 var0) {
      long var1 = a ^ 40990032393686L;
      long var10000 = -3165535122373001925L;
      long var10001 = -3170452774843919765L;
      long var10002 = -3164841919745064852L;
      class_2680 var3 = Globals.mc.field_1687.method_8320(var0);
      var10001 = -3162824167750291165L;
      return var3.method_45474();
   }

   public static List<class_2338> getSphere(class_2382 param0, float param1, Predicate<class_2338> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/WorldUtils.a J
      // 003: ldc2_w 110942230017024
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: fload 1
      // 00a: fstore 0
      // 00b: astore 1
      // 00c: ldc2_w -3044042131209619321
      // 00f: lload 3
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 015: new java/util/ArrayList
      // 018: dup
      // 019: invokespecial java/util/ArrayList.<init> ()V
      // 01c: astore 15
      // 01e: astore 5
      // 020: fload 0
      // 021: ldc2_w -3044371227252939753
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokestatic net/minecraft/class_3532.method_15386 (F)I
      // 02a: istore 0
      // 02b: aload 1
      // 02c: dup
      // 02d: dup_x1
      // 02e: ldc2_w -3042444339768250895
      // 031: lload 3
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 037: istore 7
      // 039: ldc2_w -3041496770805474080
      // 03c: lload 3
      // 03d: pop2
      // 03e: pop2
      // 03f: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 042: istore 8
      // 044: ldc2_w -3038398509505873660
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 04d: istore 9
      // 04f: iload 8
      // 051: iload 0
      // 052: isub
      // 053: ldc2_w -3040973367500435850
      // 056: lload 3
      // 057: pop2
      // 058: pop2
      // 059: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 05c: ldc2_w -3040564296148899933
      // 05f: lload 3
      // 060: pop2
      // 061: pop2
      // 062: invokestatic java/lang/Math.max (II)I
      // 065: istore 10
      // 067: iload 8
      // 069: iload 0
      // 06a: iadd
      // 06b: ldc2_w -3042145004161101054
      // 06e: lload 3
      // 06f: pop2
      // 070: pop2
      // 071: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMaxY ()I
      // 074: ldc2_w -3038605550857906742
      // 077: lload 3
      // 078: pop2
      // 079: pop2
      // 07a: invokestatic java/lang/Math.min (II)I
      // 07d: istore 11
      // 07f: new net/minecraft/class_2338$class_2339
      // 082: dup
      // 083: invokespecial net/minecraft/class_2338$class_2339.<init> ()V
      // 086: astore 12
      // 088: iload 7
      // 08a: iload 0
      // 08b: isub
      // 08c: dup
      // 08d: istore 13
      // 08f: iload 7
      // 091: iload 0
      // 092: iadd
      // 093: if_icmpgt 1b4
      // 096: iload 9
      // 098: iload 0
      // 099: isub
      // 09a: dup
      // 09b: istore 14
      // 09d: iload 9
      // 09f: iload 0
      // 0a0: iadd
      // 0a1: if_icmpgt 1ac
      // 0a4: iload 10
      // 0a6: dup
      // 0a7: aload 5
      // 0a9: ifnonnull 093
      // 0ac: istore 6
      // 0ae: iload 11
      // 0b0: if_icmpgt 1a4
      // 0b3: iload 7
      // 0b5: iload 13
      // 0b7: isub
      // 0b8: ldc2_w -3043673071761781838
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic net/minecraft/class_3532.method_34954 (I)I
      // 0c1: istore 16
      // 0c3: iload 8
      // 0c5: iload 6
      // 0c7: isub
      // 0c8: ldc2_w -3043673071761781838
      // 0cb: lload 3
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokestatic net/minecraft/class_3532.method_34954 (I)I
      // 0d1: istore 17
      // 0d3: iload 9
      // 0d5: iload 14
      // 0d7: isub
      // 0d8: ldc2_w -3043673071761781838
      // 0db: lload 3
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokestatic net/minecraft/class_3532.method_34954 (I)I
      // 0e1: istore 18
      // 0e3: iload 16
      // 0e5: iload 17
      // 0e7: iadd
      // 0e8: iload 18
      // 0ea: iadd
      // 0eb: aload 5
      // 0ed: ifnonnull 1a1
      // 0f0: iload 0
      // 0f1: ldc2_w -3043673071761781838
      // 0f4: lload 3
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokestatic net/minecraft/class_3532.method_34954 (I)I
      // 0fa: aload 5
      // 0fc: ifnonnull 0a1
      // 0ff: goto 10f
      // 102: ldc2_w -3042332294585292515
      // 105: lload 3
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: if_icmpgt 19c
      // 112: aload 2
      // 113: aload 12
      // 115: iload 13
      // 117: iload 6
      // 119: iload 14
      // 11b: ldc2_w -3037833631154616188
      // 11e: lload 3
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual net/minecraft/class_2338$class_2339.method_10103 (III)Lnet/minecraft/class_2338$class_2339;
      // 124: pop
      // 125: aload 5
      // 127: ifnonnull 14e
      // 12a: goto 13a
      // 12d: ldc2_w -3042332294585292515
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: ifnull 173
      // 13d: goto 14d
      // 140: ldc2_w -3042332294585292515
      // 143: lload 3
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: aload 2
      // 14e: aload 12
      // 150: ldc2_w -3042038836053938623
      // 153: lload 3
      // 154: pop2
      // 155: pop2
      // 156: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 15b: aload 5
      // 15d: ifnonnull 1a1
      // 160: ifeq 19c
      // 163: goto 173
      // 166: ldc2_w -3042332294585292515
      // 169: lload 3
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: aload 15
      // 175: aload 12
      // 177: ldc2_w -3040457633424171314
      // 17a: lload 3
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual net/minecraft/class_2338$class_2339.method_10062 ()Lnet/minecraft/class_2338;
      // 180: ldc2_w -3043593751853712033
      // 183: lload 3
      // 184: pop2
      // 185: pop2
      // 186: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 18b: pop
      // 18c: goto 19c
      // 18f: ldc2_w -3042332294585292515
      // 192: lload 3
      // 193: pop2
      // 194: pop2
      // 195: checkcast net/minecraft/class_151
      // 198: invokestatic org/rusherhack/client/api/utils/WorldUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19b: athrow
      // 19c: iinc 6 1
      // 19f: iload 6
      // 1a1: goto 0ae
      // 1a4: iinc 14 1
      // 1a7: iload 14
      // 1a9: goto 09d
      // 1ac: iinc 13 1
      // 1af: iload 13
      // 1b1: goto 08f
      // 1b4: aload 15
      // 1b6: areturn
   }

   public static void ԑ(boolean var0) {
      ҩ = var0;
   }

   public static boolean ĭ() {
      return ҩ;
   }

   public static boolean Ͷ() {
      boolean var0 = ĭ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 57859924151839L;
      b();
      long var10000 = -1166456449880521039L;
      if (!Ͷ()) {
         long var10001 = -1168356134272249367L;
         ԑ(true);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 6;
               case 2 -> 43;
               case 3 -> 31;
               case 4 -> 51;
               case 5 -> 57;
               case 6 -> 58;
               case 7 -> 47;
               case 8 -> 53;
               case 9 -> 60;
               case 10 -> 7;
               case 11 -> 12;
               case 12 -> 2;
               case 13 -> 4;
               case 14 -> 23;
               case 15 -> 45;
               case 16 -> 33;
               case 17 -> 25;
               case 18 -> 55;
               case 19 -> 8;
               case 20 -> 20;
               case 21 -> 9;
               case 22 -> 56;
               case 23 -> 41;
               case 24 -> 52;
               case 25 -> 50;
               case 26 -> 36;
               case 27 -> 13;
               case 28 -> 49;
               case 29 -> 61;
               case 30 -> 3;
               case 31 -> 11;
               case 32 -> 16;
               case 33 -> 39;
               case 34 -> 28;
               case 35 -> 0;
               case 36 -> 26;
               case 37 -> 59;
               case 38 -> 29;
               case 39 -> 35;
               case 40 -> 62;
               case 41 -> 30;
               case 42 -> 5;
               case 43 -> 32;
               case 44 -> 44;
               case 45 -> 19;
               case 46 -> 38;
               case 47 -> 14;
               case 48 -> 18;
               case 49 -> 46;
               case 50 -> 27;
               case 51 -> 15;
               case 52 -> 24;
               case 53 -> 40;
               case 54 -> 22;
               case 55 -> 63;
               case 56 -> 42;
               case 57 -> 17;
               case 58 -> 34;
               case 59 -> 10;
               case 60 -> 54;
               case 61 -> 48;
               case 62 -> 37;
               default -> 1;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "\u0012\u0001qj()\u0012\u0001f6$&\bJf($3\u000f;7q|";
      b[1] = "x=V\u0019\u0005Mx=AE\tBbvA[\tWe\u0007\u0010\u0001]";
      b[2] = "\tz\u0016Ui@\u0015`\u0014\tsT\u0005c_\u0018w\\\u0003f\u0005UzE\u000f&\u0004\u000frY\u0015&&\u0014iY\u0002]\u0005\u0012wF";
      b[3] = "*E\u0019Gw\u0013*E\u000e\u001b{\u001c0\u000e\u000e\u0005{\t7\u007f_Z)B";
      b[4] = "50@L\u0017E+8Z\u0003_E12BDV^q\u0001DH]Y<0BH";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "Hj\u001c\u0016$XHj\u000bJ(WR!\u000bT(BUP[\rz\u0003";
      b[7] = double.class;
      c[7] = "java/lang/Double";
      b[8] = int.class;
      c[8] = "java/lang/Integer";
      b[9] = "\u0015K'87r\u0015K0d;}\u000f\u00000z;h\bqa\"i";
      b[10] = ";&\u001d>Wg;&\nb[h!m\n|[}&\u001cZ!\n";
      b[11] = "JO1V\u000e\tJO&\n\u0002\u0006P\u0004&\u0014\u0002\u0013WusK[";
      b[12] = "\u0005V\u00115u\u000f\u0019L\u0013io\u001b\tOXxk\u0013\u000fJ\u00025f\n\u0003\n1wh\u0018\u000bH\u0005";
      b[13] = "Z\u0014#l\u0013oZ\u001440\u001f`@_4.\u001fuG.ezI2";
      b[14] = "+1czO*7+a&U>'(*7Q6!-pz\\/-mq T37mM X2\u00117m8N";
      b[15] = ",%K6DU'*Zy9M4-S0";
      b[16] = "\u0013k\u0017\u0015\u0003]\u000fq\u0015I\u0019I\u001fr^X\u001dA\u0019w\u0004\u0015\u0010X\u00157\u0011X\u0012M\u000fj\u001fI\u0002\u0006\u000bv\u0002W\u0015\u00065T\u0019C\u0018F0|\u0006^\u001d";
      b[17] = float.class;
      c[17] = "java/lang/Float";
      b[18] = "pv\u0016O\u0017wpv\u0001\u0013\u001bxj=\u0001\r\u001bmmLSTK";
      b[19] = "@\t\u0006\u0012\u0011{@\t\u0011N\u001dtZB\u0011P\u001da]3@\nD\"";
      b[20] = "\u001c\u0005\u0000%]O\u0002\r\u001aj?S\u0005\u0010";
      b[21] = "\u0016!\"-\u001ex\u001d.3b\u007fv\u0016%78";
      b[22] = "\\0\fVZ\nB8\u0016\u0019\u0017\u0010X2\u000fE\u0006\u001aX%TV\u0000\u0010[8\u0019\u00195\u000bY<\u0013T&\u001aP4\bR\u001a\u001cS\u0010\bE\u0015\u0006";
      b[23] = "\fAAr&:\fAV.*5\u0016\nV0* \u0011{\u0003oz";
      b[24] = "FEQ\u000ej\u0005FEFRf\n\\\u000eFLf\u001f[\u007f\u0013\u00136HKLDSt3\u001b\u0016\u001d\u0011";
      b[25] = "2\\\u000b~Ew.F\t\"_c>EB3[k8@\u0018~Vr4\u0000\r3Tg.]\u0003\"D,*A\u001e<S,\u0014c\u0005(^l\u001eB\u00055Yv\u001eF\u0019>\\A<M\u00045";
      b[26] = void.class;
      c[26] = "java/lang/Void";
      b[27] = "\u0018z#\u001563\u0018z4I:<\u000214W:)\u0005@f\tbm";
      b[28] = "\u0003\u001d9p[\u0015\u0003\u001d.,W\u001a\u0019V.2W\u000f\u001e'\u007fk\u000eJ";
      b[29] = "\ro\u0007vt\u0001\ro\u0010*x\u000e\u0017$\u00104x\u001b\u0010UFm._";
      b[30] = "\u001c@OdH'\u0017O^+/?\u0013SXg\n.";
      b[31] = "\u0010e!)W;\u000em;f0:\u001fv6<\u0016<";
      b[32] = "u[F\u0005RBu[QY^Mo\u0010QG^Xha\u0000\u0018\f\u0013?]^JLXD\f\u0001\u0018\u0006";
      b[33] = "O=p$\u00101O=gx\u001c>Uvgf\u001c+R\u000769Ej";
      b[34] = "h1?|'\u0011c>.3D\u001cv8";
      b[35] = "\beMF\u0019\u0018\u0016mW\tt\u0002\u000ftZUV\u0019\rv";
      b[36] = "S8$H~MM0>\u00076MW:&@?V\u0017\r=m?M[57o%VZ-;F>";
      b[37] = "oG\u0005OldoG\u0012\u0013`ku\f\u0012\r`~r}CR9";
      b[38] = "{G_t$7{GH((8a\fH6(-f}\u0019n~";
      b[39] = "\u001c\u0019`//t\u0002\u0011z`L`\u0006\\S us\u000f";
      b[40] = "}\u0017#Q\u0006=c\u001f9\u001ee)g";
      b[41] = "5MO\u0012p`+EU]\rp+";
      b[42] = "oE\b\u0019#0oE\u001fE/?u\u000e\u001f[/*r\u007fN\u000f\u007fa";
      b[43] = "Uo[\u0010T'Vv\u0019\u0010/zYn\u0004\u0007CH\u000b)]P\u001e\u001f\n{\r\u001eL`Pm\u001a\u0007/";
      b[44] = "&&\bs&(!9Ia\u0016y%#y1*o9`\u00072k)p_\u00174,d);\u0017`dnH";
      b[45] = "`uHHJi:c_Q)s3`AQEAg$\u001b\f)(7u_UVr!bF6\u0014-/zO\u000b\u0017/fu!";
      b[46] = "]\u0017M8Wm\u0002IMj>̯dNM7\u000e2^J\u0017tYQ";
      b[47] = "a\u0006}\r5$7\u0016dZM.a\u001fd\u00027$`\u0015P\f0/b\u0017\u001c\u0013}<8\u0019~V1\u007f\u007fz{\u0017,#~\u001b-\u00075t\u0006";
      b[48] = "6%[\u001b\u0003\u0006s!\bO{]bgYD\u0017o6#\b\u001d{\u00054j_MF\u00066#P#F\u0003~}W\u001eE\u00017r9\u001e@Iiu\u0004\u001dB\u0000f\u001b\u0000\u001d\u0019\u0000w%E\u0019JT\u000f";
      b[49] = "\u0007\u0016\u001ar-Z\u0019\u001a\u000bg\u0011S\u000f\f\u0006n}a[H_1*6\\L\u001fx.H_\rY1\u0011\b^\t\u00176o\u000b\u001fO^\t/\n\u001b\u0001Yw,K]HflwJ\u0019L\nr{[\fp";
      b[50] = "kk\u000eC\u0007nbs\u0005\u000b:{v~\u001fJa{l\u0002\u001eK^spa\nA^g\u0010";
      b[51] = "_\u0019\u0016 hn\\\u0000T \u00133S\u0018I7\u007f\u0001\u0003T\u0014`\u00137C[Y++4Z\u0019YP.mO\u0002Gm-o\u0006\r)";
      b[52] = "\u0001\r\u0014U\u0000!F\u000bU\u0002})_\u0005I\t*~\u0000X\u0012eMv\u0005\u000fU\u0000\u001d|\u0002U";
      b[53] = "x\u000eYh$B'PY:MէAWYg}\u001d{S\u0003$*~ \u0005\u0010'5\u001c(\u000f\u00047M";
      b[54] = "\u0002]\r=Z\u0015GY^i\"NV\u001f\u000fbN|\u0002ZW:\"SB\u001aV8LMA^\u0010\u0005";
      b[55] = "F\u0019A\u0001|X\u0012Z\u0002\t\u001aCV\n\u0003\u000efEPg\u001c]#KO\u0007\u001e\bhC*";
      b[56] = "(F\"\u001e\u0018kp[e\u0007xc%VE\u0019\u001fv!Ese\u0017k2S X\ng(G\u001e";
      b[57] = "_x\u0018QLD[|L\u00190ST<\u0012N\\a\u0000xH\u0017\b6\u0007|\u000bX\u000fH\u0004=M\u00110";
      b[58] = "WTD\u00181\u0001\b\nDJXV\u000e\\\u0014J\u0013Z\nU\u001eR9Z\b1E@fM\u0016\u0001\u0019H6Xn\bAK`EPME\u00184=TOGY(\u0001\u001f]\u0004SX\u0001U\u000fOJb\u0005\u000fL\u0018)";
      b[59] = "hqUD>,2gB]]=7uXV\njm%\u0005:`h'~R\u0007cjnq";
      b[60] = "q#;7t#.};e\u001dp%:M`a~4'm}Fx2:mj\u001d~5yp}%},;p\u0006qap f|%\"3(\u0000";
      b[61] = "IB:T'*\u0015JjA_\u007f\u001eWdC3MO\u00159\u0019o\u001aMBmZ<e\u0017TzC_";
      b[62] = "In\r\u0005n\u0005W=\u000fHQ\u0007O7j\u0004m\u001b_n\u0014\u0007,]\u0016QT\u0006(\u0013\u0011/WGnZ.oVC ]Pl\u0017\u0005ib";
      b[63] = "\"\u0010\bg'\fx\u0006\u001f~D\u001d}\u0014\u0005u\u0013J'D[\u0019yHm\u001f\u000f$zJ$\u0010";
      b[64] = "u]}9l?6@o4\u0016m#_k\u000f(:\u007f:/c(6'\u0000+9kaD";
      b[65] = "6\u0003EZP\u000fj\u000b\u0015O(Za\u0016\u001bMDh5RA\u0014\u0013?2V\u0002[\u0017A1\u0017D\u0012(";
      b[66] = "m^vfK}4\u0001},vvc\u0019x;\u001aD5\\(dM\u0013jTa7\r~u\u0005\">v";
      b[67] = "g(M*|z8vMx\u0015)31;}i'\",\u001b`N!$1\u001bw\u0015'#r\u0006`-$:0\u0006\u001b/8f=\u0006'd*%7vwk~8+\f#(=0M";
      b[68] = ")&\u000bL\fIvx\u000b\u001ee\u001a}?}\u001b\u0019\u0014l\"]\u0006eOn{@\rY\u0004|8J}\t\u000b(%V\u0007]Hk-0";
      b[69] = "\u0018\u0015m\u0005\u001dh\u001c\u00119Ma\u007f\u0013Qg\u001a\rMG\u0015=C]\u001a@\u0011~\f^dCP8Ea";
      b[70] = "j;:p?ai\u007f0N&msa=\"\u001497>jN;yv8g %z2~Zw}b7yd2y1c\u0001";
      b[71] = "\"\u001a\u0018\rbw!\u0017\u001d\u0001\u0007&%\u00009[{(4\u001d\u0019F\u0007*s\u0012N\u0000is,\u0019\u0004=";
      b[72] = "\u0015wd-\u0000\u007f\\bd$~(\rff9)\u007fR;3k~?\u0010mz+Gv\u0005ms";
      b[73] = "T<fb`S\u0011856\u0018\b\u0000~d=t:T;=b\u0018QV<49\"U\f\u007fcZ";
      b[74] = "oo\u001cMn*zm\u0018\u0018W#~v\u0003\u001b;\u0011*0YEkFhc\b\u0004j>a{\u0003LW";
      b[75] = "p\fgmj\u001ew\u0013&\u007fZDs\u0013ym:  Io`e^#\b))Z";
      b[76] = "\u001fO\u000e\u0007;\u0012@\u0011\u000eURAKVp_\"\u007f&\u0014\tO#\u0011X\u0017H\tj.";
      b[77] = "v=\u0017bRU&7\u00108*U+pLbFgv1\u001d:*\u0001!bM\u007f\u0013B<p@\u0005";
      b[78] = "a\u0002Q|3Z*\u0010\u0012vC\u001a6\u0007\u0015\f-]a\u000e\bh-\t)\u0004i0xXk\u001fS4\"\u001b<|";
      b[79] = "\u0012\u0004aK\rmQ\u0019sFw?D\u0006w}Ih\u0019c3\u0011Id@Y7K\n3#";
      b[80] = "\u000f\u001e\u001fv\f9_\u0014\u0018,t9RSDv\u0018\u000b\u0004\u0016\u001a)K\\\u0001\u0013]`K\"\u0002R\u001b)t";
      b[81] = "=dR\u001c\u000e7b!\u0007O|-lc\\B\u0010\u001f8\"\u0007\u0018CH<$MC\u0012u?&\u0004L|v=fM\u001a\u0002u| \u0004%";
      b[82] = "Jbv>\u0012u_p|q+!]wA'O3]\u000bqu\u0011<Qoq!Y60";
      b[83] = "|% d5F -pqM\u0013+0~s!!\u007ft$*uvxpger\b{1!,M";
      b[84] = "C=,r>m]1=g\u0002dK'0nnV\u001fch78\u0001\u001c2nyz1@:>l\u0002";
      b[85] = "z k9@cyda\u0007Yoczlkk;'%4\u0007\u0005<}\"s9@8.v\u000b";
      b[86] = "DQ\u0018ue\u0016F\u0004S}\u0000\u0010L\u001b]\u001cnM\u001b\u0019@xn\u0019S\u0013!";
      b[87] = "\u000b\u0017\ncNq\b\u000eHc5'\u000b\u0007Q\u007fbsQZ\r,5uQT\u0005p\u000fq\u000b\u0017R";
      b[88] = "ZB6,sFF\u001ep'\u0019\u0018[Rn-u*\n\u00132u%}\n\u00150zzG\u000eOs-\u0019";
      b[89] = "EH$YP(Z\u0019gP+$]\u0014'[W\"[y8\b\u0012,D\u0019:]Y$!";
      b[90] = "u6x\u0004S\u0017kezIl\u0015{y\u001f\u0005P\tc6a\u0006\u0011O*\t!\u0007\u0015\u0001-w\"FSH\u00127#B\u001dOl4b\u0004Tp";
      b[91] = "k+SX\u00011;!T\u0002y16f\bX\u0015\u0003a+S\u0002y;9\u007f\u0004Z\u001a)e{\u0007?";
      b[92] = "l$G6U q(]\"ksb.Y#<$=y\u0000vksz2A\u007fUtesS";
      b[93] = "(,fkU\u001ewrf9<M|5\u0018;Zs\u0011wa#M\u001dot e\u0004\"";
      b[94] = "\u000f%@WP\u0018\rp\u000b_5\u0018\u0003d?SE\u0004j#B\u0000\u0005\u001bP'\u0018CRx";
      b[95] = "!v\u0019\n655|\u0019\u001eV7&k\u0007\u0006*1 \u0006\u0018Uo??f\u001a\u0000$7Z";
      b[96] = "\u001b=%Ez6A+2\\\u0019'D9(WNp\u001eit;$rT2\"\u0006'p\u001d=";
      b[97] = "M\u0019/b>/\n\u001fn5C,\u001f\u0000v5/\u001eKA(jC(\u000fCf){+\u0016\u0001fR";
      b[98] = "m\fs?Arn\u0001v3$#j\u0016CoY*k\u0007eKI2j\u000e\u001fdH-}P\"}\\0bj";
      b[99] = "k]R1\u000f6h\u0019X\u000f\u0016:r\u0007Uc$n6X\u000e\u000fJil_J1\u000fm?\u000b26M56\u001f\fsIfbgKs\u0015/p^\u0002f\u0015&\u000e[\t1C44_Sr\u0014W";
      b[100] = "M\u0015/\u00012\u0016\u001d\u001f([J\u0016\u0010Xt\u0001&$F\u001d*^rsC\u0018m\u0017u\r@Y+^J";
      b[101] = "$INy\u0001GtCI#yGy\u0004\u0015y\u0015u$CO&y\u0018}F\u0005fIDu\u0016\u0010\u001e\u0015N,\u001e\u001f%\t\u0012j\u0015u";
      b[102] = ",%RpV.s`\u0007#$4}\"\\.H\u0006+b\rt\u0018Q.bE8\u001b/-#\u0003q$o,'MvZlma\u0004I";
      b[103] = "~z!~X\u001b*9bv>\b~h\u0019v\u0005[`e}vQ\u0013j\u0004%#\u0000Qq>!yC\u0006\u0012";
      b[104] = "Y\u0017Q` y\t\u001dV:Xy\u0004Z\n`4KY\u001dQ:X}\u0014\u0019\u001a|`~\r[\u001a\u0007 e\u0010\u001fWi>fTYjk&$\u000f@\u0010?eg\u0007&";
      b[105] = "Ja.\u001409\u0018,<\u001eNӧ#52L*p_#,V2@";
      b[106] = "\nZ\u0014uOU\tW\u0011y*\u0004\r@\",K\r$Q\u0006(Nk\u000bP\u0019?\u0010V\u0012D\u0004 *";
      b[107] = "hoe/64kv'/Midn:8![2+fot\f5)do.61s'8M";
      b[108] = "*HOIBVu\r\u001a\u001a0L{OA\u0017\\~/\u000e\u001a@\u000e)}_@\n\n\u0014dK]\u00150\u0017*JPON\u0014k\f\u0019p";
      b[109] = "C\u0003%o\u0014UPRi1\u007f\nMEyk\u00138\u0019\u0000!5Ao\u001aP'|\u0007_FXwi\u007f";
      b[110] = "\bya\tw%\u000b`#\t\fx\u0004x>\u001e`JT4dH\fe\u0010}gDb{\u00139!y";
      b[111] = "e!P(\b/:\u007fPza|18 y\u001cu??ku\u001f+:\"\u0011!\\h2D";
      b[112] = "Jx]nO\u000fN|\t&3\u0018A<Wq_*\u0015x\r(\b}\u0012|Ng\f\u0003\u0011=\b.3";
      b[113] = "0@c0\u0001\u0019o\u001ecbhL\tIcgWCyL`q\u0017%e\u001e>>\u000eU`\u001d(~h";
      b[114] = "Lo9@\u0015~\u0000o\u007f\u0013.g\u0017\u0000:\u001a\u00172\u0001f}\u001cVe";
      b[115] = "0\u000f{M\u000e\u007foQ{\u001fg,d\u0016\u001b\u0004\u0007.s\u0007@\u001a_)q\u00162\u001e[}9j+\u0010\u000693W2\u0004\u001b&\tP>D\u001735\u001b,\u0007\u001dCe\u0014x\u001a\u000191W;\u0012g";
      b[116] = "x(L\u001f\u0007F,k\u000f\u0017aGs,\by\u0006@u0\f\u0018PPlgt\u0018\u000fNj.\u0016\u0010\u0005ZzV";
      b[117] = "p\u00149Qli,\u001ciD\u0014<'\u0001gFx\u000esE=\u001f(YtA~P+'w\u00008\u0019\u0014";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = f(1532096719843525L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1532096719843525L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1532096719843525L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 'Q' && var8 != 197 && var8 != 198) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/WorldUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
