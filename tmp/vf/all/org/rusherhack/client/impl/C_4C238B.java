package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_4C238B implements EventListener {
   private static final long a = C_D10D50.a(2550413062123173272L, 7403384954248189375L, MethodHandles.lookup().lookupClass()).a(189455992317705L);
   private static final Object[] b = new Object[31];
   private static final String[] c = new String[31];

   @Override
   public boolean isListening() {
      long var1 = a ^ 54415678470047L;
      long var10001 = -4821331790427700877L;
      var10001 = -4821578624020156710L;
      return this.Ե.ҹ;
   }

   @Subscribe(
      stage = Stage.POST,
      priority = 9999,
      ignoreCancelled = true
   )
   private void ʁ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4C238B.a J
      // 03: ldc2_w 30674634226256
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1091185444590191966
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnull 91
      // 1c: aload 0
      // 1d: ldc2_w -1091775804939019613
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 26: instanceof net/minecraft/class_2885
      // 29: ifne 4a
      // 2c: goto 3c
      // 2f: ldc2_w -1091998547133302803
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: return
      // 3d: ldc2_w -1091998547133302803
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: new net/minecraft/class_2846
      // 4d: dup
      // 4e: ldc2_w -1091390660030958812
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: getstatic net/minecraft/class_2846$class_2847.field_12969 Lnet/minecraft/class_2846$class_2847;
      // 57: ldc2_w -1091320870037525604
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 60: ldc2_w -1091033150741987122
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 69: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 6c: ldc2_w -1091576422737424321
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_2596
      // 75: invokestatic org/rusherhack/client/impl/Module_425F2B.Ӳ (Lnet/minecraft/class_2596;)V
      // 78: aload 1
      // 79: ldc2_w -1092093361692603204
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: getfield org/rusherhack/client/impl/C_4C238B.Ե Lorg/rusherhack/client/impl/Module_E4D625;
      // 82: bipush 5
      // 83: bipush 3
      // 84: ishr
      // 85: bipush 1
      // 86: dup
      // 87: pop2
      // 88: ldc2_w -1091730032483949803
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: putfield org/rusherhack/client/impl/Module_E4D625.ҹ Z
      // 91: return
   }

   private C_4C238B(Module_E4D625 var1) {
      this.Ե = var1;
   }

   @Subscribe(
      stage = Stage.PRE,
      priority = -9999,
      ignoreCancelled = true
   )
   private void ӱ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4C238B.a J
      // 03: ldc2_w 19743398574319
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -980554847500568547
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: ldc2_w -980041298179172324
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: aload 4
      // 24: ifnull 4e
      // 27: instanceof net/minecraft/class_2885
      // 2a: ifeq 55
      // 2d: goto 3d
      // 30: ldc2_w -979679109874485934
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 0
      // 3e: goto 4e
      // 41: ldc2_w -979679109874485934
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: checkcast net/minecraft/class_2885
      // 51: astore 1
      // 52: goto 56
      // 55: return
      // 56: new net/minecraft/class_2846
      // 59: dup
      // 5a: ldc2_w -980214706268278373
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: getstatic net/minecraft/class_2846$class_2847.field_12969 Lnet/minecraft/class_2846$class_2847;
      // 63: ldc2_w -980144924854949597
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 6c: ldc2_w -980424415060278671
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 75: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 78: ldc2_w -979819789391998336
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_2596
      // 81: invokestatic org/rusherhack/client/impl/Module_425F2B.Ӳ (Lnet/minecraft/class_2596;)V
      // 84: aload 1
      // 85: ldc2_w -980293129161242435
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: invokevirtual net/minecraft/class_2885.method_12546 ()Lnet/minecraft/class_1268;
      // 8e: aload 4
      // 90: ifnull d1
      // 93: ldc2_w -979904078830780433
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 9c: ldc2_w -979620754514589791
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // a5: ifeq d4
      // a8: goto b8
      // ab: ldc2_w -979679109874485934
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: ldc2_w -980463465954795651
      // bb: lload 2
      // bc: pop2
      // bd: pop2
      // be: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // c1: goto d1
      // c4: ldc2_w -979679109874485934
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/impl/C_4C238B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: goto dd
      // d4: ldc2_w -979904078830780433
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // dd: astore 0
      // de: aload 1
      // df: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundUseItemOnPacket
      // e2: aload 0
      // e3: ldc2_w -980370688606175239
      // e6: lload 2
      // e7: pop2
      // e8: pop2
      // e9: checkcast net/minecraft/class_1268
      // ec: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundUseItemOnPacket.setHand (Lnet/minecraft/class_1268;)V 2
      // f1: return
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 44;
               case 1 -> 56;
               case 2 -> 24;
               case 3 -> 30;
               case 4 -> 58;
               case 5 -> 45;
               case 6 -> 12;
               case 7 -> 15;
               case 8 -> 38;
               case 9 -> 13;
               case 10 -> 40;
               case 11 -> 32;
               case 12 -> 0;
               case 13 -> 20;
               case 14 -> 9;
               case 15 -> 59;
               case 16 -> 36;
               case 17 -> 3;
               case 18 -> 27;
               case 19 -> 35;
               case 20 -> 6;
               case 21 -> 22;
               case 22 -> 17;
               case 23 -> 33;
               case 24 -> 10;
               case 25 -> 18;
               case 26 -> 54;
               case 27 -> 52;
               case 28 -> 4;
               case 29 -> 7;
               case 30 -> 51;
               case 31 -> 42;
               case 32 -> 14;
               case 33 -> 31;
               case 34 -> 11;
               case 35 -> 34;
               case 36 -> 43;
               case 37 -> 19;
               case 38 -> 62;
               case 39 -> 16;
               case 40 -> 41;
               case 41 -> 28;
               case 42 -> 5;
               case 43 -> 29;
               case 44 -> 63;
               case 45 -> 50;
               case 46 -> 23;
               case 47 -> 49;
               case 48 -> 21;
               case 49 -> 1;
               case 50 -> 25;
               case 51 -> 48;
               case 52 -> 57;
               case 53 -> 39;
               case 54 -> 8;
               case 55 -> 55;
               case 56 -> 26;
               case 57 -> 60;
               case 58 -> 53;
               case 59 -> 61;
               case 60 -> 37;
               case 61 -> 47;
               case 62 -> 46;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "\b3PO\u001bc\u0014)R\u0013\u0001w\u0004*\u0019\u0002\u0005\u007f\u0002/CO\u0000{\u0017-\u0019Ǳ";
      b[1] = "1D\u0013`w6Dd\u0018ofy9|\u000bho0Q";
      b[2] = "Z_Bjv\u0002Z_U6z\r@\u0014U(z\u0018Ge\u0004w.[";
      b[3] = "w<\u0015\u0000j\"w<\u0002\\f-mw\u0002Bf8j\u0006S\u00163}=:\rOt8FkY\u001a0";
      b[4] = "SpwCfOSp`\u001fj@I;`\u0001jUNJ1^8\u001e";
      b[5] = "\"xH\u0007?'>bJ[%3.a\u0001J!;(d[\u0007,\"$$J_(<9y\u0001G(&:e]Bc\u0017;oA]\u001d3.aJ]";
      b[6] = "o VXxZo A\u0004tUukA\u001at@r\u001a\u0010C,\u0005";
      b[7] = "dtT-c\bxnVqy\u001chm\u001d`}\u0014nhG-x\u0010{j\u001dɋ";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "|p\u00039qy`j\u0001ekmpiJtoevl\u00109jacnJϿ";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "3G\u00103;i/]\u0012o!}?^Y~%u9[\u00033 q,YYΗ";
      b[12] = "I\u001ak\u0003\u000b\u0010I\u001a|_\u0007\u001fSQ|A\u0007\nT .\u0018W";
      b[13] = "WN8\u0005\u0007>WN/Y\u000b1M\u0005/G\u000b$Jt}\u0019\\o";
      b[14] = "#\u0018u9I*?\u0002weS>/\u0001<tW6)\u0004f9Z/%DstX:?\u0019}eHq<\u000bq|^+b#_~C6\"9weM:>\b}bU;\u0019\u0019w^O:!%|GZ<'\u000ff";
      b[15] = "A(Z\u001fQbA(MC]m[cM]]x\\\u0012\u001c\t\u0004>";
      b[16] = ".EPB\n\u0011%JA\rk\u001f.AEW";
      b[17] = "O`5r\u0015\u001e@ys\u0016ˎo\u0010&wh\u0011^\u0018#;vv";
      b[18] = "\u0005JY<.iP\b]9K`U\u0019\u00074\u001c3\u0004M[Xz0\u000e\u0010\u0006?/r\n\u0015";
      b[19] = ";\u0012a\u0011Shm\u0011k\u0004!<`Ed\u0013vk8\u0010;D!h;In\r\u001b>8C{";
      b[20] = "h^\\X\u0007\u0019<\u0013C_u\bl\u001fgI\u0013\u001f\u0001R\u0019\u001a\u0011\u0016f\u0007[\u001e\u0014s?\u0012YLDIy\u001e\u001b\\u";
      b[21] = "\u0010P\u0014^Fj@\u001cH_z7\u0014^\u0017E\u0016\u0005@\u0018J\u001eDRH\u001cMF\u001f5\u001d^ICz";
      b[22] = "oK9^z\u0005>D/LA[4F\"^\u0016\fo\u001ax\u0003A\u000f5T*\tq^:B8";
      b[23] = "1\becDR5Ti`&]k\bnbq\n2T:6&\bg\nglG\f;\u0006d";
      b[24] = "z(\u0004B}\u000435X\u001fC\u0014,5gH(\u0018,5?\u001d-\u0000~yS\u001d?KxI";
      b[25] = "Izd!!A\u0013~c&\u001dҁtz0'\u007fV\f>11r";
      b[26] = "6*Ri\u0012\u001cchVlw\u0015fy\fa F7,X\rFE=p\rj\u0013\u00079u";
      b[27] = "ii\n+,\f)=_r\u0014ӉW<\u000e2+\u0003;<\u001cy-3iq\u001e%%\t/}\\5\u0014";
      b[28] = "DC\u0019W\r-\u001aZ\b\u000edբ{\u0018]]\u0018c\nBYZ\u001f";
      b[29] = "4\u001f`.kTj\u0006qw\u0002O\u000bIq%<Wj\u001bw'~&;\u0012qpsGi\u0014s2\u0002";
      b[30] = "w]9Y9E\"\u001f=\\\\O?\u001ejY'\",_lMgE/\u0011}A\\\u001cx\u0019a[$Xy\u000fl=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1129769845647401L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1129769845647401L, 0L);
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
               var23 = b(1129769845647401L, 0L);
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
         if (var8 != 205 && var8 != 'U' && var8 != 'e' && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4C238B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
