package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class SubscriberBase {
   private final int ӵ;
   private final boolean ĕ;
   private Stage ĩ;
   private final EventListener Č;
   private final Object Ή;
   private final boolean Ƕ;
   private static Setting[] Z;
   private static final long b = C_D10D50.a(-8470117396247556737L, -5297654973664979865L, MethodHandles.lookup().lookupClass()).a(132536789364671L);
   private static final Object[] d = new Object[37];
   private static final String[] e = new String[37];

   public SubscriberBase(Object var1, Subscribe var2) {
      long var3 = b ^ 99058458936319L;
      long var10000 = -6733756666621821904L;
      Setting[] var5 = ҭ();
      Subscribe var7 = var2;
      SubscriberBase var8 = this;
      super();
      this.Ή = var1;
      SubscriberBase var10;
      if (var1 instanceof EventListener) {
         this.Č = (EventListener)var1;
         var10 = this;
         this.Ƕ = (boolean)(3 & 5);
      } else {
         var10 = this;
         int var10002 = 3 & 4;
         this.Č = null;
         boolean var10004 = true;
         this.Ƕ = (boolean)var10002;
      }

      try {
         long var13 = -6736430574678934158L;
         var10.ӵ = var7.priority();
         long var16 = -6733391002962025577L;
         var8.ĕ = var7.ignoreCancelled();
         var13 = -6736694302196677261L;
         Stage var12 = var7.stage();
         var13 = -6733719584578142290L;
         var8.ĩ = var12;
         var10000 = -6733318471779420621L;
         if (!Setting.ϓ()) {
            a<"Ü">(new Setting[4], -6733521725347981178L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -6733480516522042222L;
         throw b(var6);
      }
   }

   public boolean shouldInvoke(Event param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/event/subscribe/SubscriberBase.b J
      // 003: ldc2_w 32578564396571
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8604307732462676436
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.ҭ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 8603951610360208053
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/core/event/subscribe/SubscriberBase.ĕ Z
      // 021: ifeq 07f
      // 024: aload 1
      // 025: dup
      // 026: astore 6
      // 028: aload 4
      // 02a: ifnonnull 080
      // 02d: instanceof org/rusherhack/core/event/type/EventCancellable
      // 030: ifeq 07f
      // 033: goto 043
      // 036: ldc2_w 8604576323940338038
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_151
      // 03f: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 042: athrow
      // 043: aload 6
      // 045: checkcast org/rusherhack/core/event/type/EventCancellable
      // 048: dup
      // 049: astore 0
      // 04a: aload 4
      // 04c: ifnonnull 080
      // 04f: ldc2_w 8604377650449384777
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 058: ifeq 07f
      // 05b: goto 06b
      // 05e: ldc2_w 8604576323940338038
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: bipush 3
      // 06c: bipush 2
      // 06d: ishr
      // 06e: bipush 1
      // 06f: dup
      // 070: pop2
      // 071: ireturn
      // 072: ldc2_w 8604576323940338038
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: aload 1
      // 080: ldc2_w 8605176350566219958
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 089: astore 0
      // 08a: aload 5
      // 08c: ldc2_w 8604481132473559626
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: getfield org/rusherhack/core/event/subscribe/SubscriberBase.ĩ Lorg/rusherhack/core/event/stage/Stage;
      // 095: ldc2_w 8604247875128723995
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/core/event/stage/Stage.DEFAULT Lorg/rusherhack/core/event/stage/Stage;
      // 09e: aload 4
      // 0a0: ifnonnull 104
      // 0a3: if_acmpne 0db
      // 0a6: goto 0b6
      // 0a9: ldc2_w 8604576323940338038
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: aload 5
      // 0b8: aload 1
      // 0b9: ldc2_w 8605036809993314709
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokevirtual org/rusherhack/core/event/type/Event.getPreferredStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 0c2: ldc2_w 8604481132473559626
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: putfield org/rusherhack/core/event/subscribe/SubscriberBase.ĩ Lorg/rusherhack/core/event/stage/Stage;
      // 0cb: goto 0db
      // 0ce: ldc2_w 8604576323940338038
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 5
      // 0dd: aload 4
      // 0df: ifnonnull 16e
      // 0e2: ldc2_w 8604481132473559626
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/core/event/subscribe/SubscriberBase.ĩ Lorg/rusherhack/core/event/stage/Stage;
      // 0eb: ldc2_w 8604924719417261062
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getstatic org/rusherhack/core/event/stage/Stage.ALL Lorg/rusherhack/core/event/stage/Stage;
      // 0f4: goto 104
      // 0f7: ldc2_w 8604576323940338038
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: if_acmpeq 16c
      // 107: aload 0
      // 108: ldc2_w 8604924719417261062
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/core/event/stage/Stage.ALL Lorg/rusherhack/core/event/stage/Stage;
      // 111: aload 4
      // 113: ifnonnull 155
      // 116: goto 126
      // 119: ldc2_w 8604576323940338038
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: if_acmpeq 16c
      // 129: goto 139
      // 12c: ldc2_w 8604576323940338038
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: aload 0
      // 13a: aload 5
      // 13c: ldc2_w 8604481132473559626
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield org/rusherhack/core/event/subscribe/SubscriberBase.ĩ Lorg/rusherhack/core/event/stage/Stage;
      // 145: goto 155
      // 148: ldc2_w 8604576323940338038
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: if_acmpeq 16c
      // 158: bipush 3
      // 159: bipush 2
      // 15a: ishr
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: ireturn
      // 15f: ldc2_w 8604576323940338038
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: aload 5
      // 16e: ldc2_w 8604838273329373815
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: getfield org/rusherhack/core/event/subscribe/SubscriberBase.Ƕ Z
      // 177: aload 4
      // 179: ifnonnull 1b7
      // 17c: ifeq 1b3
      // 17f: goto 18f
      // 182: ldc2_w 8604576323940338038
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: aload 5
      // 191: ldc2_w 8604008850805302020
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: getfield org/rusherhack/core/event/subscribe/SubscriberBase.Č Lorg/rusherhack/core/event/listener/EventListener;
      // 19a: ldc2_w 8604117361235751197
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokeinterface org/rusherhack/core/event/listener/EventListener.isListening ()Z 1
      // 1a5: ireturn
      // 1a6: ldc2_w 8604576323940338038
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_151
      // 1af: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b2: athrow
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: dup
      // 1b6: pop2
      // 1b7: ireturn
   }

   public int getPriority() {
      long var1 = b ^ 118690705465657L;
      long var10001 = 20746790260064449L;
      return this.ӵ;
   }

   public Object getClassObject() {
      long var1 = b ^ 137705410169869L;
      long var10001 = -1333268586110894157L;
      return this.Ή;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/event/subscribe/SubscriberBase.b J
      // 03: ldc2_w 90104968351145
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 5
      // 0f: bipush 2
      // 10: ishr
      // 11: ixor
      // 12: bipush 4
      // 13: dup
      // 14: ishl
      // 15: bipush 2
      // 16: bipush 5
      // 17: ixor
      // 18: ixor
      // 19: bipush 4
      // 1a: dup
      // 1b: ishl
      // 1c: bipush 4
      // 1d: bipush 2
      // 1e: bipush 3
      // 1f: ixor
      // 20: ishl
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -1379673572865760395
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 3
      // 3b: bipush 1
      // 3c: ishr
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop
      // 45: istore 4
      // 47: pop
      // 48: iflt 9c
      // 4b: aload 3
      // 4c: aload 5
      // 4e: iload 0
      // 4f: dup_x1
      // 50: ldc2_w -1380016623547872989
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual java/lang/String.charAt (I)C
      // 59: iinc 0 -1
      // 5c: iload 4
      // 5e: ixor
      // 5f: i2c
      // 60: castore
      // 61: iload 0
      // 62: iflt 9c
      // 65: goto 75
      // 68: ldc2_w -1379274932708388156
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w -1380016623547872989
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/String.charAt (I)C
      // 86: iload 6
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iload 0
      // 8c: goto 48
      // 8f: ldc2_w -1379274932708388156
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public abstract void invoke(Event var1);

   public boolean shouldIgnoreCancelledEvents() {
      long var1 = b ^ 114894237960367L;
      long var10001 = -1597909559415667711L;
      return this.ĕ;
   }

   public static void ư(Setting[] var0) {
      Z = var0;
   }

   public static Setting[] ҭ() {
      return Z;
   }

   static {
      long var0 = b ^ 126560074685674L;
      a();
      long var10000 = 4438802047711372069L;
      if (ҭ() != null) {
         a<"Ü">(new Setting[2], 4438456477178955667L, var0);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 47;
               case 2 -> 61;
               case 3 -> 12;
               case 4 -> 25;
               case 5 -> 15;
               case 6 -> 62;
               case 7 -> 5;
               case 8 -> 29;
               case 9 -> 46;
               case 10 -> 1;
               case 11 -> 55;
               case 12 -> 49;
               case 13 -> 24;
               case 14 -> 8;
               case 15 -> 53;
               case 16 -> 23;
               case 17 -> 51;
               case 18 -> 41;
               case 19 -> 6;
               case 20 -> 7;
               case 21 -> 37;
               case 22 -> 58;
               case 23 -> 35;
               case 24 -> 59;
               case 25 -> 32;
               case 26 -> 9;
               case 27 -> 4;
               case 28 -> 20;
               case 29 -> 0;
               case 30 -> 60;
               case 31 -> 18;
               case 32 -> 52;
               case 33 -> 21;
               case 34 -> 57;
               case 35 -> 63;
               case 36 -> 10;
               case 37 -> 39;
               case 38 -> 17;
               case 39 -> 16;
               case 40 -> 33;
               case 41 -> 27;
               case 42 -> 22;
               case 43 -> 34;
               case 44 -> 56;
               case 45 -> 36;
               case 46 -> 31;
               case 47 -> 30;
               case 48 -> 13;
               case 49 -> 48;
               case 50 -> 28;
               case 51 -> 45;
               case 52 -> 40;
               case 53 -> 19;
               case 54 -> 44;
               case 55 -> 43;
               case 56 -> 2;
               case 57 -> 3;
               case 58 -> 42;
               case 59 -> 26;
               case 60 -> 54;
               case 61 -> 14;
               case 62 -> 11;
               default -> 50;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      d[0] = "y%k[^ve?i\u0007Dbu<\"\u0016Cqsyi\u0003Imbyx\f\\f8\u0012z\u0010Bw";
      d[1] = "Z+\u0007y\u0004YF1\u0005%\u001eMV2N4\u0019^Pw\u0005!\u0013BAw\u0013#\u0017KPw3#\u0017KP";
      d[2] = "Yv(~2OEl*\"([Uoa3/HS**&%TB*<%\"IUv&2%\u0014eq-##H_f*\"\u0002[Ea";
      d[3] = boolean.class;
      e[3] = "java/lang/Boolean";
      d[4] = ":{zh|m:{m4pb 0m*pw'A?s ";
      d[5] = "+W\n\u0004Xt\u0002n\u0016\u001eZ(\u0018z\u0006\u001d\u00119\u001fi\u0000XL?\u0004o\f\u0018Xt#~\u0011\u0002V4\u0017 ";
      d[6] = "v/JERJj5H\u0019H^z6\u0003\bOM|sH\u001dEQmsY\u0012PZ7\u0018[\u000eNKZ<C\bESu<O\u0007E";
      d[7] = "Z\u007fjv\u0005\u000eFeh*\u001f\u001aVf#;\u0018\tP#h.\u0012\u0015A#a1\u0004\u000fPch*Y>Chc,;\u0012Fyh6\u0012\t";
      d[8] = "6\u0010\u0005Y\u0003O=\u001f\u0014\u0016~W.\u0018\u001d_";
      d[9] = int.class;
      e[9] = "java/lang/Integer";
      d[10] = char.class;
      e[10] = "java/lang/Character";
      d[11] = "'!\u00182\u0004\u0006\u000e\u0018\u0004(\u0006Z\u0014\f\u0014+MK\u0013\u001f\u0012n\u0010M\b\u0019\u001e.\u0004\u0006/\b\u00034\nF\u001bV";
      d[12] = void.class;
      e[12] = "java/lang/Void";
      d[13] = "7\u0014\u001dN\u001c[<\u001b\f\u0001}U7\u0010\b[";
      d[14] = "i\u001b)k7]u\u0001+7-Ie\u0002`&*ZcG= 1\\o\u0007)k\u0016Mr\u001d'+\"";
      d[15] = "\u00196R`de\u0005,P<~q\u0015/\u001b-yb\u0013jP8s~\u0002jF;tc\u00156\\,s>%1W=ub\u001f&P";
      d[16] = "*4\u001c_B\u0016{6D-K\u001c7W[@J\u001c1uLA\u007f\r\"`L-XN%r\u001aJ\u0015@r\u000f";
      d[17] = "UoBDu\u0012Tg\u0019EO\u0019\bd[t3rVn]\u0005uJ\u0005|\u001aGOM\f`YA7\u001eR\u007f\u001e=";
      d[18] = "\"TKK7,sV\u00139>&?4\nP>&C\u0013IW,p$^G\u0000Q";
      d[19] = "(\u001bE<,\u0007)\u000bZ0Qґ\u0011UV=iV)\u0006Dz+";
      d[20] = "\u00019W\u0006\u0014d\u0004s\u000b[sϙh;\\\u0003Lp\rlW\u0001\t\u0002";
      d[21] = "Nj\u0010M\u0004\u0012Jt\u0016\u001fj\u0015HqJ\b\u0007?NqF\u001f\u000e\u0010J{-H\f\u0010\u0018eH\u001f\u0007\u0012]\u0017";
      d[22] = "z\u0002\u0018%v\u0012{\u0012\u0007)\u000bƇCH\u000e<4\u000b&\u001f\u0005>q";
      d[23] = "\"M\u0014cUVoCC\u001e'u\u001ar\u0006!\u0000Le\u0015K/W";
      d[24] = "\u000bPGvxQ\n@Xz\u0005λ2\u0011SlhY_C\nz{";
      d[25] = "PMR{F}Q]Mw;ķiA\u001dhF-\u000e\f\u0013?";
      d[26] = "06tn6\u00031&kbK\u0002\t}9nw\u0011c;ax:h2{y/2\u0002t#obK";
      d[27] = "`'Xq/\u0010a7G}RǃYhMmk\u001eb9Cnc{i(Vo=\u0014h8\u0017nR";
      d[28] = "y\u0000n@5xx\b5A\u000f|)\u0004bEo\u0018z\u0001q\u00015 )\u00136C\u000f";
      d[29] = "u5+N[\r8;|3,'GC\u0018w<ju5+N[\r8;|";
      d[30] = "L&D^ltM6[R\u0011ҺuiQB(zN8_A \u001f";
      d[31] = "*8p,A\n)j+s&\u0019m\u001e)+M\u0015r1-!&Bp1\u007f?C\u0015{3:M";
      d[32] = "J %Ih&N>#\u001b\u00068Y<\u007f\fg<R]&\u0015zx\u0019eu\u0007=:#";
      d[33] = "!@\u0011V2% P\u000eZOœ\u0018\n\u0007Op<}]\fM5";
      d[34] = " D;=f5!T$1\u001bŚ\u0019\t&%u`|\u000f$2&";
      d[35] = "|.\u0007\u000b?\u0002z,\u0010X\u0001\u0006:\u0007\u0003\u001e}\n'\"\u0004\n\u0001]'']\u0017d\n,%\u0018e";
      d[36] = "][I)T5YEO{:(HO\u001b{:/\u000bH\t-]b\u0005\u001ft";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = b(975195366742327L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(975195366742327L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     d[var4] = var19;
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
               var23 = b(975195366742327L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'z' && var8 != 'k' && var8 != 'B' && var8 != 'Q') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'k') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/event/subscribe/SubscriberBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
