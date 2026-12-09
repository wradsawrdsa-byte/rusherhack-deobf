package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2837;
import net.minecraft.class_4076;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSectionBlocksUpdatePacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_463632 implements Globals, IChunkProcessor {
   private final ConcurrentNavigableMap<class_1923, Boolean> ç;
   private final LinkedHashSet<IChunkProcessor$Processee> ѐ;
   private final Future<?>[] ƌ;
   private static final long a = C_D10D50.a(2175470054050750103L, -7819961510206747014L, MethodHandles.lookup().lookupClass()).a(260707060229464L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[141];
   private static final String[] f = new String[141];

   private static boolean[] Қ(Predicate<class_2680> var0) {
      long var1 = a ^ 61423784385712L;
      Predicate var6 = var0;
      long var10000 = -6424074729337411205L;
      int[] var9 = C_A49CA6.ȉ();
      long var10001 = -6426533214323499105L;
      long var10002 = -6426208486689637102L;
      boolean[] var11 = new boolean[class_2248.field_10651.method_10204()];
      boolean var10003 = true;
      boolean[] var4 = var11;
      int[] var3 = var9;
      var10000 = -6426533214323499105L;
      var10001 = -6426482347791666140L;
      Iterator var5 = class_2248.field_10651.iterator();

      while (true) {
         var10001 = -6423963026980453791L;
         if (!var5.hasNext()) {
            break;
         }

         var10001 = -6422457687191822759L;
         class_2680 var8 = (class_2680)var5.next();

         label25: {
            try {
               if (var3 == null) {
                  break label25;
               }

               var10002 = -6422895900210685015L;
               if (!var6.test(var8)) {
                  continue;
               }
            } catch (class_151 var7) {
               var10001 = -6423734200719087399L;
               throw a(var7);
            }

            var10001 = -6426533214323499105L;
            long var18 = -6425215489099074230L;
            var4[class_2248.field_10651.method_10206(var8)] = (boolean)(2 ^ 3);
         }

         if (var3 == null) {
            break;
         }
      }

      return var4;
   }

   public static void Ż(class_2826 param0, Predicate<class_2680> param1, BiConsumer<class_2382, class_2680> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_463632.a J
      // 003: ldc2_w 14747160275940
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 1264702963983654447
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 011: astore 5
      // 013: aload 0
      // 014: astore 7
      // 016: aload 7
      // 018: aload 5
      // 01a: ifnull 033
      // 01d: ifnonnull 031
      // 020: goto 030
      // 023: ldc2_w 1265077684862115725
      // 026: lload 3
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: return
      // 031: aload 7
      // 033: ldc2_w 1275051916982029845
      // 036: lload 3
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual net/minecraft/class_2826.method_12265 ()Lnet/minecraft/class_2841;
      // 03c: checkcast org/rusherhack/client/api/accessors/world/IMixinPalettedContainer
      // 03f: ldc2_w 1263985613475383302
      // 042: lload 3
      // 043: pop2
      // 044: pop2
      // 045: invokeinterface org/rusherhack/client/api/accessors/world/IMixinPalettedContainer.getData ()Lnet/minecraft/class_2841$class_6561; 1
      // 04a: dup
      // 04b: astore 13
      // 04d: ldc2_w 1261927351378016676
      // 050: lload 3
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual net/minecraft/class_2841$class_6561.comp_118 ()Lnet/minecraft/class_6490;
      // 056: dup
      // 057: astore 0
      // 058: aload 5
      // 05a: ifnull 071
      // 05d: ifnull 077
      // 060: goto 070
      // 063: ldc2_w 1265077684862115725
      // 066: lload 3
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: instanceof net/minecraft/class_6502
      // 074: ifeq 085
      // 077: return
      // 078: ldc2_w 1265077684862115725
      // 07b: lload 3
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: aload 13
      // 087: ldc2_w 1264624972211142043
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual net/minecraft/class_2841$class_6561.comp_119 ()Lnet/minecraft/class_2837;
      // 090: dup
      // 091: astore 13
      // 093: instanceof net/minecraft/class_6564
      // 096: ifeq 0a7
      // 099: return
      // 09a: ldc2_w 1265077684862115725
      // 09d: lload 3
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: aload 1
      // 0a8: aload 13
      // 0aa: ldc2_w 1265151851659785352
      // 0ad: lload 3
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_2837
      // 0b3: checkcast java/util/function/Predicate
      // 0b6: invokestatic org/rusherhack/client/C_463632.ģ (Ljava/util/function/Predicate;Lnet/minecraft/class_2837;)[Z
      // 0b9: dup
      // 0ba: astore 1
      // 0bb: arraylength
      // 0bc: ifne 0cd
      // 0bf: return
      // 0c0: ldc2_w 1265077684862115725
      // 0c3: lload 3
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: dup
      // 0cf: dup_x1
      // 0d0: ldc2_w 1262421396073591418
      // 0d3: lload 3
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokeinterface net/minecraft/class_6490.method_15212 ()[J 1
      // 0db: astore 0
      // 0dc: ldc2_w 1263848829450155860
      // 0df: lload 3
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokeinterface net/minecraft/class_6490.method_15215 ()I 1
      // 0e7: istore 8
      // 0e9: ldc2_w 1269838121546016661
      // 0ec: lload 3
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokeinterface net/minecraft/class_6490.method_34896 ()I 1
      // 0f4: istore 9
      // 0f6: lconst_1
      // 0f7: iload 9
      // 0f9: lshl
      // 0fa: lconst_1
      // 0fb: lsub
      // 0fc: lstore 10
      // 0fe: bipush 2
      // 0ff: bipush 5
      // 100: iand
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: istore 12
      // 106: bipush 3
      // 107: bipush 2
      // 108: ishr
      // 109: bipush 1
      // 10a: dup
      // 10b: pop2
      // 10c: istore 6
      // 10e: iload 12
      // 110: aload 0
      // 111: arraylength
      // 112: if_icmpge 228
      // 115: iload 6
      // 117: iload 8
      // 119: if_icmpge 228
      // 11c: aload 0
      // 11d: iload 12
      // 11f: laload
      // 120: lstore 14
      // 122: bipush 2
      // 123: bipush 5
      // 124: iand
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: dup
      // 129: istore 16
      // 12b: sipush 12567
      // 12e: ldc2_w 8106969374735935016
      // 131: lload 3
      // 132: lxor
      // 133: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: iload 9
      // 13d: isub
      // 13e: if_icmpgt 220
      // 141: iload 6
      // 143: aload 5
      // 145: ifnull 225
      // 148: goto 158
      // 14b: ldc2_w 1265077684862115725
      // 14e: lload 3
      // 14f: pop2
      // 150: pop2
      // 151: checkcast net/minecraft/class_151
      // 154: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 157: athrow
      // 158: iload 8
      // 15a: aload 5
      // 15c: ifnull 112
      // 15f: goto 16f
      // 162: ldc2_w 1265077684862115725
      // 165: lload 3
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: if_icmpge 220
      // 172: lload 14
      // 174: iload 16
      // 176: lshr
      // 177: lload 10
      // 179: land
      // 17a: l2i
      // 17b: istore 17
      // 17d: aload 1
      // 17e: iload 17
      // 180: baload
      // 181: aload 5
      // 183: ifnull 21d
      // 186: ifeq 211
      // 189: goto 199
      // 18c: ldc2_w 1265077684862115725
      // 18f: lload 3
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: new net/minecraft/class_2382
      // 19c: dup
      // 19d: iload 6
      // 19f: sipush 15794
      // 1a2: ldc2_w 9197176450433690249
      // 1a5: lload 3
      // 1a6: lxor
      // 1a7: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: bipush 1
      // 1ad: dup
      // 1ae: pop2
      // 1af: iand
      // 1b0: sipush 32006
      // 1b3: ldc2_w 2498519877231962683
      // 1b6: lload 3
      // 1b7: lxor
      // 1b8: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: bipush 1
      // 1be: dup
      // 1bf: pop2
      // 1c0: iand
      // 1c1: iload 6
      // 1c3: sipush 9849
      // 1c6: ldc2_w 6695537700737757509
      // 1c9: lload 3
      // 1ca: lxor
      // 1cb: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: bipush 1
      // 1d1: dup
      // 1d2: pop2
      // 1d3: ishr
      // 1d4: iload 6
      // 1d6: sipush 21737
      // 1d9: ldc2_w 3716821430840673239
      // 1dc: lload 3
      // 1dd: lxor
      // 1de: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: bipush 1
      // 1e4: dup
      // 1e5: pop2
      // 1e6: iand
      // 1e7: bipush 4
      // 1e8: bipush 1
      // 1e9: dup
      // 1ea: pop2
      // 1eb: ishr
      // 1ec: invokespecial net/minecraft/class_2382.<init> (III)V
      // 1ef: astore 18
      // 1f1: aload 2
      // 1f2: aload 18
      // 1f4: aload 13
      // 1f6: iload 17
      // 1f8: ldc2_w 1261681225495729685
      // 1fb: lload 3
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokeinterface net/minecraft/class_2837.method_12288 (I)Ljava/lang/Object; 2
      // 203: checkcast net/minecraft/class_2680
      // 206: ldc2_w 1264433875384012224
      // 209: lload 3
      // 20a: pop2
      // 20b: pop2
      // 20c: invokeinterface java/util/function/BiConsumer.accept (Ljava/lang/Object;Ljava/lang/Object;)V 3
      // 211: iload 16
      // 213: iinc 6 1
      // 216: iload 9
      // 218: iadd
      // 219: istore 16
      // 21b: iload 16
      // 21d: goto 12b
      // 220: iinc 12 1
      // 223: iload 12
      // 225: goto 110
      // 228: return
   }

   @Override
   public void scanChunk(class_1923 param1, Predicate<class_2680> param2, Consumer<HashMap<class_2338, class_2680>> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_463632.a J
      // 003: ldc2_w 104449244151361
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -4312069983388120182
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 013: astore 6
      // 015: aload 0
      // 016: astore 10
      // 018: ldc2_w -4316963288645170485
      // 01b: lload 4
      // 01d: pop2
      // 01e: pop2
      // 01f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 022: ldc2_w -4312307731683254180
      // 025: lload 4
      // 027: pop2
      // 028: pop2
      // 029: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02c: aload 1
      // 02d: dup
      // 02e: ldc2_w -4313089122507915724
      // 031: lload 4
      // 033: pop2
      // 034: pop2
      // 035: getfield net/minecraft/class_1923.field_9181 I
      // 038: swap
      // 039: ldc2_w -4312399539167883358
      // 03c: lload 4
      // 03e: pop2
      // 03f: pop2
      // 040: getfield net/minecraft/class_1923.field_9180 I
      // 043: ldc2_w -4310510814332908725
      // 046: lload 4
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual net/minecraft/class_1937.method_8497 (II)Lnet/minecraft/class_2818;
      // 04d: dup
      // 04e: astore 7
      // 050: ldc2_w -4313435950691344669
      // 053: lload 4
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual net/minecraft/class_2818.method_12223 ()Z
      // 05a: aload 6
      // 05c: ifnull 07e
      // 05f: ifeq 074
      // 062: goto 073
      // 065: ldc2_w -4311309454221178328
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: return
      // 074: ldc2_w -4310352449071831004
      // 077: lload 4
      // 079: pop2
      // 07a: pop2
      // 07b: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 07e: istore 8
      // 080: new java/util/HashMap
      // 083: dup
      // 084: invokespecial java/util/HashMap.<init> ()V
      // 087: astore 9
      // 089: bipush 3
      // 08a: bipush 3
      // 08b: ixor
      // 08c: bipush 1
      // 08d: dup
      // 08e: pop2
      // 08f: dup
      // 090: istore 0
      // 091: aload 7
      // 093: ldc2_w -4310422957978840433
      // 096: lload 4
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual net/minecraft/class_2791.method_12006 ()[Lnet/minecraft/class_2826;
      // 09d: arraylength
      // 09e: if_icmpge 16c
      // 0a1: aload 6
      // 0a3: ifnull 17b
      // 0a6: goto 0b7
      // 0a9: ldc2_w -4311309454221178328
      // 0ac: lload 4
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aload 7
      // 0b9: ldc2_w -4310422957978840433
      // 0bc: lload 4
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual net/minecraft/class_2791.method_12006 ()[Lnet/minecraft/class_2826;
      // 0c3: iload 0
      // 0c4: aaload
      // 0c5: dup
      // 0c6: astore 11
      // 0c8: aload 6
      // 0ca: ifnull 0e3
      // 0cd: ifnull 165
      // 0d0: goto 0e1
      // 0d3: ldc2_w -4311309454221178328
      // 0d6: lload 4
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: aload 11
      // 0e3: ldc2_w -4314015580867674828
      // 0e6: lload 4
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual net/minecraft/class_2826.method_38292 ()Z
      // 0ed: aload 6
      // 0ef: ifnull 143
      // 0f2: ifeq 11c
      // 0f5: goto 106
      // 0f8: ldc2_w -4311309454221178328
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 6
      // 108: ifnonnull 165
      // 10b: goto 11c
      // 10e: ldc2_w -4311309454221178328
      // 111: lload 4
      // 113: pop2
      // 114: pop2
      // 115: checkcast net/minecraft/class_151
      // 118: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11b: athrow
      // 11c: iload 8
      // 11e: iload 0
      // 11f: sipush 4503
      // 122: ldc2_w 4762233418097611528
      // 125: lload 4
      // 127: lxor
      // 128: invokedynamic j (IJ)I bsm=org/rusherhack/client/C_463632.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: imul
      // 131: iadd
      // 132: goto 143
      // 135: ldc2_w -4311309454221178328
      // 138: lload 4
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: istore 12
      // 145: aload 11
      // 147: aload 2
      // 148: aload 1
      // 149: iload 12
      // 14b: aload 9
      // 14d: invokedynamic accept (Lnet/minecraft/class_1923;ILjava/util/HashMap;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, org/rusherhack/client/C_463632.lambda$scanChunk$1 (Lnet/minecraft/class_1923;ILjava/util/HashMap;Lnet/minecraft/class_2382;Lnet/minecraft/class_2680;)V, (Lnet/minecraft/class_2382;Lnet/minecraft/class_2680;)V ]
      // 152: ldc2_w -4313591079412761220
      // 155: lload 4
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/util/function/BiConsumer
      // 15c: checkcast java/util/function/Predicate
      // 15f: checkcast net/minecraft/class_2826
      // 162: invokestatic org/rusherhack/client/C_463632.Ż (Lnet/minecraft/class_2826;Ljava/util/function/Predicate;Ljava/util/function/BiConsumer;)V
      // 165: iinc 0 1
      // 168: iload 0
      // 169: goto 091
      // 16c: aload 3
      // 16d: aload 9
      // 16f: ldc2_w -4311237255896017113
      // 172: lload 4
      // 174: pop2
      // 175: pop2
      // 176: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 17b: return
   }

   private static class_2680[] ϰ(class_2837<class_2680> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_463632.a J
      // 03: ldc2_w 95086824237087
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5942072786787720660
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: astore 6
      // 15: aload 6
      // 17: instanceof net/minecraft/class_2816
      // 1a: ifeq 2c
      // 1d: aconst_null
      // 1e: areturn
      // 1f: ldc2_w 5941706277869886582
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: checkcast net/minecraft/class_151
      // 28: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b: athrow
      // 2c: new net/minecraft/class_2540
      // 2f: dup
      // 30: ldc2_w 5940901670785311504
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: invokestatic io/netty/buffer/Unpooled.buffer ()Lio/netty/buffer/ByteBuf;
      // 39: invokespecial net/minecraft/class_2540.<init> (Lio/netty/buffer/ByteBuf;)V
      // 3c: astore 4
      // 3e: aload 6
      // 40: aload 4
      // 42: dup_x1
      // 43: ldc2_w 5944540063806745392
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: getstatic net/minecraft/class_2248.field_10651 Lnet/minecraft/class_2361;
      // 4c: ldc2_w 5944201444600742402
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_2359
      // 55: checkcast net/minecraft/class_2540
      // 58: invokeinterface net/minecraft/class_2837.method_12287 (Lnet/minecraft/class_2540;Lnet/minecraft/class_2359;)V 3
      // 5d: ldc2_w 5943864192980483683
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual net/minecraft/class_2540.method_10816 ()I
      // 66: dup
      // 67: istore 7
      // 69: anewarray 119
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: astore 0
      // 70: bipush 5
      // 71: bipush 3
      // 72: ishr
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: dup
      // 77: istore 5
      // 79: iload 7
      // 7b: if_icmpge cb
      // 7e: aload 0
      // 7f: aload 3
      // 80: ifnull cc
      // 83: goto 93
      // 86: ldc2_w 5941706277869886582
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: iload 5
      // 95: ldc2_w 5944540063806745392
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: getstatic net/minecraft/class_2248.field_10651 Lnet/minecraft/class_2361;
      // 9e: aload 4
      // a0: ldc2_w 5943864192980483683
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: invokevirtual net/minecraft/class_2540.method_10816 ()I
      // a9: ldc2_w 5929468885765998295
      // ac: lload 1
      // ad: pop2
      // ae: pop2
      // af: invokevirtual net/minecraft/class_2361.method_10200 (I)Ljava/lang/Object;
      // b2: checkcast net/minecraft/class_2680
      // b5: iinc 5 1
      // b8: aastore
      // b9: iload 5
      // bb: goto 79
      // be: ldc2_w 5941706277869886582
      // c1: lload 1
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: aload 0
      // cc: areturn
   }

   @Override
   public void reloadChunks() {
      long var1 = a ^ 20763219671494L;
      C_463632 var3 = this;
      long var10000 = -4354115260829936170L;
      List var6 = WorldUtils.getChunks();
      long var10001 = -4350007572113446470L;
      Iterator var5;
      Iterator var7 = var5 = var6.iterator();

      while (true) {
         var10001 = -4346155512545794281L;
         if (!var7.hasNext()) {
            return;
         }

         var10001 = -4347946173408462033L;
         class_2818 var4 = (class_2818)var5.next();
         var7 = var5;
         long var10002 = -4347814495288129544L;
         ConcurrentNavigableMap var10 = var3.ç;
         long var10003 = -4347592349275096092L;
         class_1923 var11 = var4.method_12004();
         int var12 = 3 >> 1;
         int var10005 = 3 >> 1;
         long var10004 = -4348268830140598413L;
         Boolean var13 = Boolean.valueOf((boolean)var12);
         var10004 = -4349690332585412687L;
         var10.putIfAbsent(var11, var13);
      }
   }

   public void ե(class_1923 var1, boolean var2) {
      long var3 = a ^ 124243014742026L;
      long var10000 = -8474827599596714559L;
      int[] var10 = C_A49CA6.ȉ();
      long var10002 = -8475775480461520220L;
      var10002 = -8471825816267333179L;
      Iterator var9 = this.ѐ.iterator();
      int[] var5 = var10;

      while (true) {
         long var10001 = -8474867902576759077L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -8474472813914262813L;
         IChunkProcessor$Processee var7;
         IChunkProcessor$Processee var11 = var7 = (IChunkProcessor$Processee)var9.next();

         label25: {
            try {
               if (var5 == null) {
                  break label25;
               }

               var10001 = -8475434220060252155L;
               if (!var11.isActive()) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -8475764716377521053L;
               throw a(var8);
            }

            var11 = var7;
         }

         b<"Æ">(var11, var1, var2, -8473215825753860934L, var3);
         if (var5 == null) {
            break;
         }
      }
   }

   public static double ƌ(class_1923 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_463632.a J
      // 03: ldc2_w 108260845089214
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 853238317991855221
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: ldc2_w 857984426742236468
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 851183134160641879
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 3
      // 25: ifnull 5c
      // 28: ifnonnull 4a
      // 2b: goto 3b
      // 2e: ldc2_w 852335281803871703
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: dconst_0
      // 3c: dreturn
      // 3d: ldc2_w 852335281803871703
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: ldc2_w 857984426742236468
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 53: ldc2_w 851183134160641879
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5c: aload 0
      // 5d: ldc2_w 852922314187182127
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual net/minecraft/class_1923.method_8326 ()I
      // 66: i2d
      // 67: ldc2_w 857984426742236468
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 70: ldc2_w 851183134160641879
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 79: ldc2_w 858747723769551530
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 82: aload 0
      // 83: ldc2_w 858148402010661991
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual net/minecraft/class_1923.method_8328 ()I
      // 8c: i2d
      // 8d: ldc2_w 858356188056136697
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: invokevirtual net/minecraft/class_1297.method_5649 (DDD)D
      // 96: dreturn
   }

   @Subscribe
   private void в(EventChunk$Unload var1) {
      long var2 = a ^ 83269400817747L;
      long var10001 = -8485858560480784787L;
      ConcurrentNavigableMap var6 = this.ç;
      long var10002 = -8486301071781226112L;
      class_1923 var7 = var1.getChunkPos();
      var10002 = -8486892878240316748L;
      var6.remove(var7);
   }

   @Subscribe(
      stage = Stage.POST
   )
   private void Ĳ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_463632.a J
      // 003: ldc2_w 28775898253595
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8318772928538705104
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 4
      // 019: ifnull 08b
      // 01c: ldc2_w 8308389348731960721
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 025: ldc2_w 8322051924730894086
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02e: ifnull 066
      // 031: goto 041
      // 034: ldc2_w 8318537953038351730
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w 8308389348731960721
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: ldc2_w 8319690926422599666
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 053: ifnonnull 08c
      // 056: goto 066
      // 059: ldc2_w 8318537953038351730
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 1
      // 067: ldc2_w 8319411889979930405
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 070: ldc2_w 8318355868520777977
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: invokeinterface java/util/Map.clear ()V 1
      // 07b: goto 08b
      // 07e: ldc2_w 8318537953038351730
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: return
      // 08c: bipush 0
      // 08d: bipush 1
      // 08e: dup
      // 08f: pop2
      // 090: dup
      // 091: istore 0
      // 092: aload 1
      // 093: ldc2_w 8322001850925029535
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: getfield org/rusherhack/client/C_463632.ƌ [Ljava/util/concurrent/Future;
      // 09c: arraylength
      // 09d: if_icmpge 1e9
      // 0a0: aload 1
      // 0a1: ldc2_w 8319411889979930405
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 0aa: ldc2_w 8320404042687472502
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokeinterface java/util/Map.isEmpty ()Z 1
      // 0b5: aload 4
      // 0b7: ifnull 0fd
      // 0ba: goto 0ca
      // 0bd: ldc2_w 8318537953038351730
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: ifeq 0de
      // 0cd: goto 0dd
      // 0d0: ldc2_w 8318537953038351730
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: return
      // 0de: aload 1
      // 0df: aload 4
      // 0e1: ifnull 102
      // 0e4: ldc2_w 8320635283289855195
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual org/rusherhack/client/C_463632.Q ()Z
      // 0ed: goto 0fd
      // 0f0: ldc2_w 8318537953038351730
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: ifne 101
      // 100: return
      // 101: aload 1
      // 102: aload 4
      // 104: ifnull 199
      // 107: ldc2_w 8322001850925029535
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: getfield org/rusherhack/client/C_463632.ƌ [Ljava/util/concurrent/Future;
      // 110: iload 0
      // 111: aaload
      // 112: ifnull 198
      // 115: goto 125
      // 118: ldc2_w 8318537953038351730
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: aload 1
      // 126: ldc2_w 8322001850925029535
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/C_463632.ƌ [Ljava/util/concurrent/Future;
      // 12f: iload 0
      // 130: aaload
      // 131: aload 4
      // 133: ifnull 175
      // 136: goto 146
      // 139: ldc2_w 8318537953038351730
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: ifnull 1e2
      // 149: goto 159
      // 14c: ldc2_w 8318537953038351730
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 1
      // 15a: ldc2_w 8322001850925029535
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: getfield org/rusherhack/client/C_463632.ƌ [Ljava/util/concurrent/Future;
      // 163: iload 0
      // 164: aaload
      // 165: goto 175
      // 168: ldc2_w 8318537953038351730
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: ldc2_w 8320363491120837260
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: invokeinterface java/util/concurrent/Future.isDone ()Z 1
      // 180: aload 4
      // 182: ifnull 1e6
      // 185: ifeq 1e2
      // 188: goto 198
      // 18b: ldc2_w 8318537953038351730
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: checkcast net/minecraft/class_151
      // 194: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 197: athrow
      // 198: aload 1
      // 199: ldc2_w 8319411889979930405
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 1a2: ldc2_w 8313829006343092812
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokeinterface java/util/NavigableMap.pollFirstEntry ()Ljava/util/Map$Entry; 1
      // 1ad: dup
      // 1ae: astore 5
      // 1b0: ldc2_w 8319163256992787079
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 1bb: checkcast net/minecraft/class_1923
      // 1be: astore 6
      // 1c0: aload 1
      // 1c1: ldc2_w 8322001850925029535
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: getfield org/rusherhack/client/C_463632.ƌ [Ljava/util/concurrent/Future;
      // 1ca: iload 0
      // 1cb: aload 1
      // 1cc: aload 6
      // 1ce: aload 5
      // 1d0: invokedynamic run (Lorg/rusherhack/client/C_463632;Lnet/minecraft/class_1923;Ljava/util/Map$Entry;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_463632.lambda$onTick$0 (Lnet/minecraft/class_1923;Ljava/util/Map$Entry;)V, ()V ]
      // 1d5: ldc2_w 8309089393808122728
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast java/lang/Runnable
      // 1de: invokestatic org/rusherhack/client/C_C4ACF3.Ď (Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
      // 1e1: aastore
      // 1e2: iinc 0 1
      // 1e5: iload 0
      // 1e6: goto 092
      // 1e9: return
   }

   @Override
   public void registerProcessee(IChunkProcessor$Processee var1) {
      long var2 = a ^ 91437521340055L;
      long var10001 = 8989990581545002041L;
      long var10002 = 9006284362903138301L;
      this.ѐ.add(var1);
   }

   public C_463632() {
      long var1 = a ^ 2375151294819L;
      super();
      this.ѐ = new LinkedHashSet<>();
      Function var10003 = C_463632::ƌ;
      long var10004 = 7148645246227234756L;
      this.ç = new ConcurrentSkipListMap<>(Comparator.comparing(var10003));
      boolean var3 = true;
      Future[] var10001 = new Future[4];
      boolean var4 = true;
      this.ƌ = var10001;
      long var10000 = 7134553513990839312L;
      long var10002 = 7135735706596635859L;
      C_D4316F.Վ.subscribe(this);
   }

   private static boolean[] ģ(Predicate<class_2680> param0, class_2837<class_2680> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_463632.a J
      // 03: ldc2_w 137380423081834
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1944621283424605535
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: ldc2_w -1941367901235871945
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: checkcast net/minecraft/class_2837
      // 20: invokestatic org/rusherhack/client/C_463632.ϰ (Lnet/minecraft/class_2837;)[Lnet/minecraft/class_2680;
      // 23: dup
      // 24: astore 1
      // 25: aload 4
      // 27: ifnull 5a
      // 2a: ifnonnull 59
      // 2d: goto 3d
      // 30: ldc2_w -1945549642748646653
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 5
      // 3f: ldc2_w -1943174182099594686
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast java/util/function/Predicate
      // 48: invokestatic org/rusherhack/client/C_463632.Қ (Ljava/util/function/Predicate;)[Z
      // 4b: areturn
      // 4c: ldc2_w -1945549642748646653
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: aload 1
      // 5a: arraylength
      // 5b: dup
      // 5c: istore 7
      // 5e: newarray 4
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: astore 6
      // 65: bipush 2
      // 66: bipush 5
      // 67: iand
      // 68: bipush 1
      // 69: dup
      // 6a: pop2
      // 6b: dup
      // 6c: istore 0
      // 6d: iload 7
      // 6f: if_icmpge a3
      // 72: aload 1
      // 73: iload 0
      // 74: aaload
      // 75: astore 8
      // 77: aload 6
      // 79: aload 4
      // 7b: ifnull a5
      // 7e: iload 0
      // 7f: aload 5
      // 81: aload 8
      // 83: ldc2_w -1943583501275539341
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 8e: iinc 0 1
      // 91: bastore
      // 92: iload 0
      // 93: goto 6d
      // 96: ldc2_w -1945549642748646653
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: aload 6
      // a5: areturn
   }

   @Subscribe(
      stage = Stage.POST
   )
   private void ʩ(EventPacket$Receive var1) {
      long var2 = a ^ 77875301387491L;
      long var10000 = -681614610755487448L;
      int[] var4 = C_A49CA6.ȉ();
      long var10001 = -682698616094562974L;
      class_2596 var8;
      class_2596 var11 = var8 = var1.getPacket();

      label47: {
         label44: {
            label45: {
               try {
                  var12 = var11 instanceof class_2626;
                  if (var4 == null) {
                     break label45;
                  }

                  if (var12) {
                     break label47;
                  }
               } catch (class_151 var7) {
                  var10001 = -681944831434934134L;
                  throw a(var7);
               }

               var10001 = -682698616094562974L;
               var13 = var8 = var1.getPacket();

               try {
                  if (var4 == null) {
                     break label44;
                  }

                  var12 = var13 instanceof class_2637;
               } catch (class_151 var6) {
                  var10001 = -681944831434934134L;
                  throw a(var6);
               }
            }

            if (!var12) {
               return;
            }

            var13 = var8;
         }

         IMixinClientboundSectionBlocksUpdatePacket var10 = (IMixinClientboundSectionBlocksUpdatePacket)((class_2637)var13);
         var10001 = -681132124619230499L;
         ConcurrentNavigableMap var16 = this.ç;
         long var27 = -681519788775305104L;
         class_4076 var24 = var10.getSectionPos();
         var27 = -680315265473047525L;
         class_1923 var25 = var24.method_18692();
         int var29 = 5 >> 2;
         int var34 = 5 >> 2;
         long var32 = -683829467505180074L;
         Boolean var30 = Boolean.valueOf((boolean)var29);
         var32 = -682831683079957422L;
         var16.put(var25, var30);
         return;
      }

      class_2626 var14 = (class_2626)var8;
      var10001 = -668951763061184626L;
      class_2338 var9 = var14.method_11309();
      var10001 = -681132124619230499L;
      ConcurrentNavigableMap var15 = this.ç;
      class_1923 var22 = new class_1923(var9);
      int var10002 = 5 >> 2;
      int var10004 = 5 >> 2;
      long var10003 = -683829467505180074L;
      Boolean var26 = Boolean.valueOf((boolean)var10002);
      var10003 = -682831683079957422L;
      var15.put(var22, var26);
   }

   public boolean Q() {
      long var1 = a ^ 68480633747620L;
      long var10000 = -4409846998874206865L;
      int[] var6 = C_A49CA6.ȉ();
      long var10002 = -4399540006050637302L;
      var10002 = -4413446298049599125L;
      Iterator var5 = this.ѐ.iterator();
      int[] var3 = var6;

      while (true) {
         long var10001 = -4409738457176988043L;
         if (!var5.hasNext()) {
            boolean var13 = true;
            return false;
         }

         var10001 = -4410482709488190899L;
         IChunkProcessor$Processee var7 = (IChunkProcessor$Processee)var5.next();
         var10001 = -4409169390931205973L;
         int var8 = var7.isActive();

         while (var8 != 0) {
            var8 = 4 ^ 5;
            int var12 = 4 ^ 5;
            if (var3 != null) {
               return (boolean)var8;
            }
         }
      }
   }

   @Subscribe
   private void ѡ(EventChunk$Load param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_463632.a J
      // 003: ldc2_w 69271076855744
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 2713720921481488907
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 014: aload 5
      // 016: ldc2_w 2715486006311019006
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 01f: aload 1
      // 020: ldc2_w 2713962591122961939
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/events/world/EventChunk.getChunkPos ()Lnet/minecraft/class_1923;
      // 029: bipush 2
      // 02a: bipush 5
      // 02b: iand
      // 02c: bipush 1
      // 02d: dup
      // 02e: pop2
      // 02f: ldc2_w 2711718291673977205
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 038: ldc2_w 2712681965611632497
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 043: bipush -1
      // 044: bipush 1
      // 045: dup
      // 046: pop2
      // 047: istore 7
      // 049: pop
      // 04a: astore 4
      // 04c: iload 7
      // 04e: bipush 1
      // 04f: dup
      // 050: dup
      // 051: pop2
      // 052: if_icmpgt 18e
      // 055: bipush -1
      // 056: bipush 1
      // 057: dup
      // 058: pop2
      // 059: dup
      // 05a: istore 6
      // 05c: bipush 1
      // 05d: dup
      // 05e: dup
      // 05f: pop2
      // 060: if_icmpgt 186
      // 063: aload 1
      // 064: dup
      // 065: ldc2_w 2713962591122961939
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/client/api/events/world/EventChunk.getChunkPos ()Lnet/minecraft/class_1923;
      // 06e: ldc2_w 2712774143474245557
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield net/minecraft/class_1923.field_9181 I
      // 077: iload 7
      // 079: iadd
      // 07a: istore 0
      // 07b: ldc2_w 2713962591122961939
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/client/api/events/world/EventChunk.getChunkPos ()Lnet/minecraft/class_1923;
      // 084: ldc2_w 2712898195584904739
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getfield net/minecraft/class_1923.field_9180 I
      // 08d: iload 6
      // 08f: iadd
      // 090: istore 8
      // 092: new net/minecraft/class_1923
      // 095: dup
      // 096: iload 0
      // 097: iload 8
      // 099: invokespecial net/minecraft/class_1923.<init> (II)V
      // 09c: astore 9
      // 09e: aload 5
      // 0a0: ldc2_w 2715486006311019006
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 0a9: aload 9
      // 0ab: ldc2_w 2707906180122457365
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0b6: aload 4
      // 0b8: ifnull 18b
      // 0bb: ifeq 0e3
      // 0be: goto 0ce
      // 0c1: ldc2_w 2714059903943109545
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: aload 4
      // 0d0: ifnonnull 17e
      // 0d3: goto 0e3
      // 0d6: ldc2_w 2714059903943109545
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ldc2_w 2708476729731771210
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ec: ldc2_w 2713131844348183005
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0f5: ldc2_w 2715568555813253121
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual net/minecraft/class_638.method_2935 ()Lnet/minecraft/class_631;
      // 0fe: iload 0
      // 0ff: iload 8
      // 101: ldc2_w 2714258513374448652
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual net/minecraft/class_2802.method_21730 (II)Lnet/minecraft/class_2818;
      // 10a: dup
      // 10b: astore 0
      // 10c: aload 4
      // 10e: ifnull 125
      // 111: ifnull 17e
      // 114: goto 124
      // 117: ldc2_w 2714059903943109545
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 0
      // 125: ldc2_w 2712003865830588258
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual net/minecraft/class_2818.method_12223 ()Z
      // 12e: aload 4
      // 130: ifnull 183
      // 133: ifne 17e
      // 136: goto 146
      // 139: ldc2_w 2714059903943109545
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: aload 5
      // 148: ldc2_w 2715486006311019006
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getfield org/rusherhack/client/C_463632.ç Ljava/util/concurrent/ConcurrentNavigableMap;
      // 151: aload 9
      // 153: bipush 4
      // 154: bipush 5
      // 155: ixor
      // 156: dup
      // 157: dup
      // 158: pop2
      // 159: ldc2_w 2711718291673977205
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 162: ldc2_w 2712681965611632497
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 16d: pop
      // 16e: goto 17e
      // 171: ldc2_w 2714059903943109545
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast net/minecraft/class_151
      // 17a: invokestatic org/rusherhack/client/C_463632.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17d: athrow
      // 17e: iinc 6 1
      // 181: iload 6
      // 183: goto 05c
      // 186: iinc 7 1
      // 189: iload 7
      // 18b: goto 04e
      // 18e: return
   }

   static {
      b();
      long var0 = a ^ 4784607100991L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[6];
      int var5 = 0;
      String var6 = "!e\u0005ìMlK|¯¡o\u0088\u0085ÿ\u0002åÙ®f=}\u001fc´jÊx*å\u0089\u00129";
      int var7 = "!e\u0005ìMlK|¯¡o\u0088\u0085ÿ\u0002åÙ®f=}\u001fc´jÊx*å\u0089\u00129".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)((int)(var10 >>> 56)),
                  (byte)((int)(var10 >>> 48)),
                  (byte)((int)(var10 >>> 40)),
                  (byte)((int)(var10 >>> 32)),
                  (byte)((int)(var10 >>> 24)),
                  (byte)((int)(var10 >>> 16)),
                  (byte)((int)(var10 >>> 8)),
                  (byte)((int)var10)
               }
            );
            long var21 = ((long)var12[0] & 255L) << 56
               | ((long)var12[1] & 255L) << 48
               | ((long)var12[2] & 255L) << 40
               | ((long)var12[3] & 255L) << 32
               | ((long)var12[4] & 255L) << 24
               | ((long)var12[5] & 255L) << 16
               | ((long)var12[6] & 255L) << 8
               | (long)var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     b = var8;
                     c = new Integer[6];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "^¤Úw|ñ9&ÖÂ\u0017c\u0085\u008a\u008e\u001e";
                  var7 = "^¤Úw|ñ9&ÖÂ\u0017c\u0085\u008a\u008e\u001e".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = ((long)var9[0] & 255L) << 56
               | ((long)var9[1] & 255L) << 48
               | ((long)var9[2] & 255L) << 40
               | ((long)var9[3] & 255L) << 32
               | ((long)var9[4] & 255L) << 24
               | ((long)var9[5] & 255L) << 16
               | ((long)var9[6] & 255L) << 8
               | (long)var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1710;
      if (c[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = b[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])d.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/C_463632", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         c[var3] = var15;
      }

      return c[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_463632" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 11;
               case 2 -> 55;
               case 3 -> 59;
               case 4 -> 47;
               case 5 -> 29;
               case 6 -> 43;
               case 7 -> 36;
               case 8 -> 49;
               case 9 -> 48;
               case 10 -> 15;
               case 11 -> 54;
               case 12 -> 13;
               case 13 -> 39;
               case 14 -> 5;
               case 15 -> 58;
               case 16 -> 25;
               case 17 -> 16;
               case 18 -> 35;
               case 19 -> 9;
               case 20 -> 63;
               case 21 -> 46;
               case 22 -> 28;
               case 23 -> 1;
               case 24 -> 31;
               case 25 -> 32;
               case 26 -> 41;
               case 27 -> 42;
               case 28 -> 19;
               case 29 -> 7;
               case 30 -> 12;
               case 31 -> 40;
               case 32 -> 45;
               case 33 -> 3;
               case 34 -> 21;
               case 35 -> 23;
               case 36 -> 20;
               case 37 -> 44;
               case 38 -> 4;
               case 39 -> 24;
               case 40 -> 60;
               case 41 -> 50;
               case 42 -> 51;
               case 43 -> 26;
               case 44 -> 0;
               case 45 -> 6;
               case 46 -> 22;
               case 47 -> 10;
               case 48 -> 17;
               case 49 -> 18;
               case 50 -> 53;
               case 51 -> 30;
               case 52 -> 56;
               case 53 -> 33;
               case 54 -> 27;
               case 55 -> 61;
               case 56 -> 52;
               case 57 -> 8;
               case 58 -> 37;
               case 59 -> 57;
               case 60 -> 62;
               case 61 -> 14;
               case 62 -> 38;
               default -> 2;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      e[0] = "pe\u0004\n\f/l\u007f\u0006V\u0016;||MG\u00123zy\u0017\nŇ";
      e[1] = "+\f\u0011;\u001f\u0007+\f\u0006g\u0013\b1G\u0006y\u0013\u001d66T C";
      e[2] = "\r\n\u0007xaC\u0006\u0005\u00167\r@\b\u0007\u0014x!";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "\"I\u001d&\u000ba\"I\nz\u0007n8\u0002\nd\u0007{?s[>T>";
      e[5] = "\u001fi)k=w\u001fi>71x\u0005\">)1m\u0002Sovc&";
      e[6] = "H8V.\u001e\u0001V0LaS\u001bL:U=B\u0011L-\u000e\f_\u001aA,R=U\u001aV\u0017A9Y\u0013C;L*}\u0015R";
      e[7] = "\u0002!QinL\t.@&\u000fB\u0002%D|";
      e[8] = "g]u\u0017je{GwKpqkD<ZtymAf\u0017y`a\u0001wO}~|\\<W}d\u007f@`R6U~J|MHqkDwM";
      e[9] = "i\n<B:\u0007i\n+\u001e6\bsA+\u00006\u001dt0zYnX";
      e[10] = "WG\b\u0002Q\u0000WG\u001f^]\u000fM\f\u001f@]\u001aJ}H\u001c\u000b_";
      e[11] = "]oT__\u001b]oC\u0003S\u0014G$C\u001dS\u0001@U\u0011H\u0000A";
      e[12] = "1Q@h\"k-KB48\u007f=H\t%<w;MShɋ";
      e[13] = "O4";
      e[14] = "/g1\u001d@03}3AZ$#~xP^,%{\"\u001dS5);7PQ 3f9AAk0t5XW1n\\\u001bZJ,.V:ZW+4w9F\\!\u0013p5G[*.W:\\Q.3@&WS1%E7PY 4";
      e[15] = "\nH}%Q\f\u0014@gj\u0019\f\u000eJ\u007f-\u0010\u0017Nyy!\u001b\u0010\u0003H\u007f!";
      e[16] = "T9";
      e[17] = "S\u000e\u000f]=`S\u000e\u0018\u00011oIE\u0018\u001f1zN4IKc>";
      e[18] = "\u0016A?YX\u0002 d?YO^,k%\u0012O@,~\"c\u001e\u001au=j";
      e[19] = "pn,@+npn;\u001c'aj%;\u0002'tmTnZ\u007f7";
      e[20] = int.class;
      f[20] = "java/lang/Integer";
      e[21] = "32";
      e[22] = "xN";
      e[23] = "a\u0002d<9<}\u0018f`#(m\u001b-q' k\u001ew<*9g^bq(,}\u0003l`8gy\u001fq~/gG=jj\"'^\u0011ow?=k\u0014@}%=o\u0019mw9";
      e[24] = "C~j#V7C~}\u007fZ8Y5}aZ-^D,5\u000fo\txrlH-r-+;\n";
      e[25] = "P~G&=YNv]iuYT|E.|B\u0014]X\u0004|BIj\\\"a";
      e[26] = void.class;
      f[26] = "java/lang/Void";
      e[27] = "9\u0014:;BT9\u0014-gN[#_-yNN$.|-\u001d\u000b";
      e[28] = "gA.B5\u0019gA9\u001e9\u0016}\n9\u00009\u0003z{hTlA";
      e[29] = "t_L9M/hENeW;xF\u0005tS3~C_9^*r\u0003NaZ4o^\u0005`P(wI\u0005RI?uYh\u007fJ4p";
      e[30] = "`S7g}[`S ;qTz\u0018 %qA}ipx ";
      e[31] = "}0qL%\u0017}0f\u0010)\u0018g{f\u000e)\r`\n2V~";
      e[32] = double.class;
      f[32] = "java/lang/Double";
      e[33] = "*\u0016i1\rp6\fkm\u0017d&\u000f |\u0013l \nz1\u001eu,JIs\u0010g$\b}";
      e[34] = "u#=h]mk+'':lz0*}\u001cj";
      e[35] = "\u0016Z\u0001m\nK\n@\u00031\u0010_\u001aCH \u0014W\u001cF\u0012m\u0019N\u0010\u0006\u00137\u0011R\n\u00061,\nR\u001d}\u0012*\u0014M";
      e[36] = "(H~L\u0001^6@d\u0003cB1]";
      e[37] = "\u0012\u001fV~\u0015&\u0012\u001fA\"\u0019)\bTA<\u0019<\u000f%\u0010hIw";
      e[38] = "UM6/\u000e#UM!s\u0002,O\u0006!m\u00029Hwp2U{";
      e[39] = "v*\u0011\u0007S6v*\u0006[_9la\u0006E_,k\u0010W\u001b\ng";
      e[40] = "\u0017-p\u001dBY\u0017-gANV\rfg_NC\n\u00176\u0006\u001b\u0000";
      e[41] = "\u0001\u0013\\5\u0011Q\u0001\u0013Ki\u001d^\u001bXKw\u001dK\u001c)\u001a(I\u0001";
      e[42] = "M.g`cpP8glsbB$; SjT.&bc`";
      e[43] = "/\"b\u0011[\u001924b\u001dK\u000b (>Q|\u00142(\u000e\nX";
      e[44] = "%NYhI_%NN4EP?\u0005N*EE8t\u001fu\u001c\u0004";
      e[45] = "\u0013>~\u00070\u0016\r6dHV\u0002\n7E\u0007n";
      e[46] = "\f\u0010B\u0014Xs\f\u0010UHT|\u0016[UVTi\u0011*\u0000\t\u0004";
      e[47] = "|_W\"6H|_@~:Gf\u0014@`:Rae\u0015?c";
      e[48] = "\u000b`ZtQ\u0016\u0015h@;2\u0002\u0011%i{\u000b\u0011\u0018";
      e[49] = "M;\u0012\tFOQ!\u0010U\\[A\"[DXSG'\u0001\tUJKg\u0006^GNG$[nwRW'\u001ewFUA,\u0006T[H\u0006\u0019\u0007HW_Q:\u0010B";
      e[50] = "Br)FX$\\z3\t:8Fx:C>0[{\fB\u0002";
      e[51] = "RC\u001c<g\u0007'z\u00024}Hj`\u0018>d\u0014{j\u0018)? |{\u0003/t]";
      e[52] = "0\u001f)dmB,\u0005+8wV<\u0006`)s^:\u0003:dŋ";
      e[53] = "h\\#CNfcS2\f2\u007flS4@\fo";
      e[54] = "5y\u0005\\ak+q\u001f\u0013,q1{\u0006O={1l]{:j*j\u0016";
      e[55] = "\u0016\u001d*t\u0002a 8*t\u0015=,70?\u0015#,\"7NDw\u007fg\u007f";
      e[56] = "\u0017\u001d\u001ei\u0015w\t\u0015\u0004&]w\u0013\u001f\u001caTlS?\u0007fHw\u0010\u0019\u001a";
      e[57] = "'\fxn\f,;\u0016z2\u00168+\u00151#\u0011+-Pz6\u001b7<PZ6\u001b7<<j3";
      e[58] = "U~6\u000egpKv,A\njRo!\u001d(qPm";
      e[59] = "9X'lx7'P=#07=Z%d9,}\u007f$c56:V?";
      e[60] = "\u0013\u0003\u00029\u001b:\u000f\u0019\u0000e\u0001.\u001f\u001aKt\u0005&\u0019\u001f\u00119ж";
      e[61] = "8\"lF!\u001bl>eHA\u000f9'uO-=og%\u0019\u007fj9dsW%\u0011ma(CA";
      e[62] = "].\u0004\u001f\b\u0004[*[Eh\u0001\u00061^1\t\u0003\u001a)w\u0019\u0014\u0003\u0010UJ\u0006YAZhTF\u0010\u0004a";
      e[63] = "!\u0003\u0017\u0019)Zz\u0004R\u007fԵb!^B\u0001e\u0018n\u000b\u001d\u0014XXt\u0011\u0010\u0005&\u0003{QU\u007f9^q\f\u0011\u000e']pY,";
      e[64] = "*\u0017\n|\u0013wo\u001c\u000b:J\u001bhQ\u00058\u001darF\u0002CJd(\u0010\by\u0016j)\u001do\"J{~\u0011\u001e<Iz+,";
      e[65] = "a%\u0017_\u0018!c%\rP%xos\u0013FY~i\u001e\u000e\u0013Y\"(fWP\u001dd\u0013";
      e[66] = "\u001dN7\u0001H\u0016FIrgρ.F\u00151[YA\u0012\u00175\u00159B\u0011\u0014u\u000b\tL\u0013\u0014}g";
      e[67] = "<\u001a\u0003@?\u0007:\u001e\\\u001a_\u0002}\u001d|N\u0016\u0010{\f[\\_F\u007fZ\u0001Ge\u001aq[\f c\u0005;]Z\u001a?\u000b:P=\u001c A<\u0006\u0007@.@1a";
      e[68] = "YQW4\u001coN\u000eB ~0MCF=\u0012\u0002\u0019\u0007\u001cb@U\u001c@\u001df\u0019o@N\u001ck~8\u001fYY>\u0005l\u001a\u0002MZ";
      e[69] = "k9p\u0003]@m=/Y=E*>N_B\u0006k%t\u0003L\u0007fBr\u001c\u0006\u00010x.\u0012\u0007\fW~1X\u0001Zm\"?Y\f=";
      e[70] = "iFN8U\u001f&\u0013\u0011-h\u000b8\u0014D*?T`I\u0019F\u0005Z?\u0006D=Q_d\u0012";
      e[71] = "\u0005.JH?%W6OR\u00010U+}Yj<U+%\u000egg\u0000m\u001c\u000fabQW";
      e[72] = "X\u001el+@\u0007\u0017K3>}\u0013\tLf9*LQ\u0011:U\u0010B\u000e^f.DGUJ";
      e[73] = "\u001cW,T\u0014\u0015HU(\u001at\u001f\u001a\u0012q\u000f\u0018-NT+XDz\u001aQw\u0017\u0010\u0001NT,\u0003tF\bU-\u000fN\u001a\u0006T h";
      e[74] = "\\~`u.@\u0007y%\u0013Ǜx\u001e~fio\u0017\u001e|!)";
      e[75] = "\u0019bQyrB\u0019a_1\u0003J\u001caGmT\u001dC<\u001c\u0001s\u001b\u000fcB|=HLb";
      e[76] = "\u0000I90m ES=o\u001f ^W6=v,gY6-rJ\u0003U\"le4XZb)\u001f";
      e[77] = "2aomvG/<%a\u0019\u001659/Q Db\\;\u007f`\u00132-oci\u001dR";
      e[78] = ">G\u001e\tz!|A\u001f\n\u0010%:H\u0005\u001el#<%\u0018Kl\u007f}]A\b(9F";
      e[79] = "7TLJCs-VQ\u001c|g'VM@\u0010Us\u0012\u0017\u0019D\u0002'\u0015KX\u0018ys\u0010\u0010L|";
      e[80] = "0IFhjWtH\u0018\u007flkՏt\u0018?7Tl\u0018]46\u00125";
      e[81] = "\u0005Z:4/+E\u001a\"pW.\u001e\r !\u0000yG^ytW9\u0011\u0011*/m.N\u0004>";
      e[82] = "v\u0002I8\u0003\u0016a]\\,aMs\u0001B?\u001dKul_j\u001d\u00174\u0014\u0006)YQ\u000f";
      e[83] = "Q\u001d%7cVMI/j\\\u000e^Y#h0<\b\u0015y>fk\t@33&\u0015ROsv\\";
      e[84] = "\u0019I+-pBMU\"#\u0010V\u0018L2$|dL\rhz*3\u001bQ6syI\u0014O82\u0010";
      e[85] = "\u0018k\u000ekx>Li\n%\u00184\u001e.S0t\u0006Jh\tg'Q\b>Im!8\u000fjY*\u0018*\u0012k\n>})\u001a6\fWym\u0013?\u000e&gn\u0012j3";
      e[86] = "CG>\u001en\u0011T\u0018+\n\fNWU/\u0017`|\u0003\u0011uH0+W\u0016)\u000fhP\u0003\u0013r\u001b\f";
      e[87] = "wFKtKk2\\O+9\u007f'[]y~oN\u0005Ed\u0005{0^J$@\u0001wFKtKk2\\O+9";
      e[88] = "j:}!F\u001d1=8Gҥ%3!8!\u000fYb)}77Keb*'Q\u001a\"a$G";
      e[89] = "3\u001bxa\u0010ph\u001c=\u0007ĒHaA%?^u}\u0015/ba!z\u0007%?\u001dprB3\u0007\u00011zCsw\u000b18ACf](nD2x^);y";
      e[90] = "\u0014\u0007Z\\\rv\u000e\u0005G\n2b\u0004\u0005[V^PPA\u0001\u000f\u000e\u0007\u0004F]NV|PC\u0006Z2";
      e[91] = "Kv/\u001dK\u007fW=d\u0013pt_0>\u001b\u001cF\u000bvdFK\u0011\b).@\noS&n\u0005p";
      e[92] = "LuC:\u0016\u0002Jq\u001c`v\u001e\u000bC\u0018\"\n\u000ep4\u0018*J\u0005\u000eo\u0017j\u000f\u007f";
      e[93] = "^f??weVr6o\u001dlUd6cfo/3b`c)U|7?v\u0014\u0015f-2gjNimw\u001du\u0013c03lk\u0010be\u000e";
      e[94] = "Db\u0005,\u001d=C6\u0015k$1Rr\u001fqH\u0003\u00066O/\u001aTR1\u0019i@/\u00064B}$";
      e[95] = "'c5CW#|dp%\u007f\u001b-d~\u0019\\evk>\\&";
      e[96] = "\u001e\u0002V\u0006zI\u0002I\u001d\bAB\nDG\u0000-p^\u0002\u001f_}'W\u0007I\u0019|]\u0018R\u0016\fA";
      e[97] = "so}\u001aqmv=!\u0018\u001f3!*|\u0016s\u0001uf\"@%V|ir\u000f\",3<-\u001a\u001f";
      e[98] = "V\u0012\u000b\u0006a\u001d\u0018AH\u0007\u0000\u0005KQ\u0019\u000el7\u0016\u0011HV\u0000\r\u0019K\u0006\r{Y\u001c\u0010\u0012im_@R\u001d\u00129Z\u001bFy\u0010:\u0011G\u0016\u0017\fqZI-";
      e[99] = "X$~%(B\u0010%73/.\u0000fC>(Ca'j)rT\u001f|ei7.";
      e[100] = "~\u000eq/R92\u0018a565\u007f\u000br?L_\u007fZ\u007f9O2\u007f\n\".6";
      e[101] = "\u000fOKlj9^G\u000ezR9\u000bMI\nn:]\nR024\\\u00075075ZLKk8u\u001f6";
      e[102] = "\u000e|'1H&Jp<?s2\r1W=\fqL*ma\u0002pAMk~Hv\u0017w7pI{pq(:O-J-&;BJ";
      e[103] = "q\u001d@lZTo]\t)a\u0006l\u0018/=\u0005\u0014ldM+ZUf^\u0011%[X\u0001";
      e[104] = "&P}\tC[rLt\u0007#O'Ud\u0000O}s\u0014>^\u001e*'\u0016b\u0018GQs\u00139\f#";
      e[105] = "L\u000f\"7d\u007fL\f,\u007f\u0015wI\f4#B \u0017[lOq~E\u0000-.jb\u0013\b";
      e[106] = "\f7=Ma\u0006X?#\f\u000e\u000e\u000ez\u0013\u0014r\bcfbEe\u000eY{?\u000fia";
      e[107] = "-#-ZP\u007ft`i\u001cka'o-aWxq#6[\u000bvp.Q";
      e[108] = "cMc\u007fEe\u007f\u0006(q~nw\u000bry\u0012\\#M*&@\u000b#MslE5!\u0012\"q\u0018\u000b";
      e[109] = "\u0017#ok\u0019\u0012L$*\r\u0087*\u001b:jm\bW\u001d>57";
      e[110] = "J\u001auvAG\u0004I6w _WYg~Lm\u0000\u0014<$ E\u0003F;aQK@Ak\u0019";
      e[111] = "\u007fvt(Eebbr2+;usJ-M\u0005\u0018b0*T0c65q@T";
      e[112] = "Aj\u001d FnKj_\"vwJx\tb\n\u001e\u001dl_&\u0011$Ab^+v\"^(X}L~P)U\u001a\u0017\"A~Yk\t!@+d";
      e[113] = "l^e\r!0#\u000b:\u0018\u001c/1\u001dk\u0014p\u001dlZ1M\u001c'c\u0007t\u0017gsf\\`s";
      e[114] = "^j.,\u001cQ@*gi'\u0003Co\\yVl\u0012l$(@VNb%%'";
      e[115] = "b7$W]_\u007fjn[2\u000eeodk\u000b\\3\nw\u0005\u000fYbe#\u0007\u000b\u0017\u0002";
      e[116] = "[\rifI{\u0013\u0000dfpȑkVavA \u000f\u0016b`\u0011\u0010";
      e[117] = "\u0011fis9\u0016H%-5\u0002\u000e\u001f!S%r\u0012v`p8>\u0014\b;\u007fx{n";
      e[118] = "\u0013bWnR;\u001etHg=(Oc}2V;Cx@\u0007Z<\" \u001f>V)\u0019%MbTG";
      e[119] = " (p\u001dG\u0010~,;\u001fz\u0015.k\u000b\u0003\u0007\u001c O'\u0018zJ|y>^\u0000\u0005)&+c";
      e[120] = "v\u001a^\u0011Ai,LN\u0013\u0004T&KH\u001d\u0000(O\u001c\\KD3u@RJIT.\u001cC\u001dE%0\u001fBHx";
      e[121] = ")5.V\u0004Nr2k0\u001cv ;sWN\u0004yooYuOu1r\u000b\u0007\u0016!-|0";
      e[122] = "PK&WIN\u000bLc1ēv\tPcW\u0000\nXX&A8\u001dY\u0014!QWI[\u0010o1VIZE}W\u0007\u000eYK\u001d";
      e[123] = "\u0010bm\tf\u0002\u001e!jY\u001e\u0016\u0002'nRr$Ub1\u000e&s\u0002dhJz\bVa3^\u001e\u001eP=qQeJUfe5gI\u001e:5[{\u0002U4\u000e";
      e[124] = "6\ncn3(0\u000e<4S/g\u0014:p>U6\u000ef24oj\u0000g?SiuJaii5{Kl\u000e";
      e[125] = "{b=\u000b!\u0003sv4[K\u0013qN4F*\fg\u0007e_;Npy>P{\u000b\n";
      e[126] = "nz\f9\u0005yh~Sceo6l[#eena_d\u0014{m`\nY";
      e[127] = "gyf?- ey|0\u0010qy.\u0018so#)%\"/a\"$B\"*`$o<y% a\u0015";
      e[128] = "=7\u0018\b|!}s\u0012\u0001\u0015yj6\b\u0014yK>sSK$\u001c;v\u0005\u000e\u007f`bzYI\u0015";
      e[129] = "$\u001e4%pm\"\u001ak\u007f\u0010{\u007f\u0003v,qvc&g4\u0010,g^6\"*pi_;E*uhYp;qz(\u001c\n";
      e[130] = "EE\u0019#k5^YO+\u00161L^\u0014%z\u0003\u001b\u0019O{&TDE\u00043f4_\u0019\u0012:\u0016";
      e[131] = "\u0007P\u0017\u0017\u000e#FX\u000eR]GĸhITZ8\u000e\u0006\u0013\u0001\u001b{FhIT\u0011;X\u0004\u0001UX-_h";
      e[132] = "2p\nQg\u0000/d\fK\t^8u:UtW6rqMkP+c\u0014\u000fmQ(\t";
      e[133] = "\u0011b'!-\u001f\u000b`:w\u0012\u000b\u0001`&+~9U$|r)n\u0001# 3v\u0015U&{'\u0012";
      e[134] = "\u001b\f\u0006p|\u001e@\u000bC\u0016ѕ&YUCf0\u001e[UYi";
      e[135] = "(^$Z6r4\n.\u0007\t*'\u001a\"\u0005e\u0018s\\x\\4O(\u0002)\u0003o)8\u001f,\u0010\t";
      e[136] = "_,#\u007f\u0015o\u0005t+h\u0011\u0010\rw-h\u001fj\u0007v'\u0010O-\rb!t\u0014w\u0016j6\u0010O,\r\u007f+o\u0015t\u0005h/\u0010";
      e[137] = "(\u0019*\u007f\u0015:r\u0007gyg=%y?w\u0015 ?\u001f?t\u001bh";
      e[138] = "\u0002WHl|eM\u0002\u0017yAz_\u0014Fu-H\u0002S\u001c\"Ar\r\u000eYv:&\bUM\u0012";
      e[139] = "60\u001c8i$!o\t,\u000b{\"\"\r1gIvfWn3\u001e\"a\u000b)oevdP=\u000b\"0eQ11~>d\\V";
      e[140] = "JY;\u0004@AQEm\f=ECB6\u0002Qw\u0013\u0000jT=EIN'\u0015]^\u0015X.eXG^O&\u0005C\u001bHFV\u0000ZP_N6\u001b\u0006FV>3\u0002MQ^^(^[X.";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(496760598718641L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(496760598718641L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(496760598718641L, 0L);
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
         if (var8 != 'U' && var8 != 'k' && var8 != 233 && var8 != 'u') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_463632" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
