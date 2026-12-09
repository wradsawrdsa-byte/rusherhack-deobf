package org.rusherhack.client.impl;

import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.IPlayerContext;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.local.LocalAccess;

public final class C_F95E74 extends GoalBlock {
   private final IPlayerContext Ɠ;
   private static final long a = C_D10D50.a(8916765361478598470L, -7600750537690049234L, MethodHandles.lookup().lookupClass()).a(160827911960252L);
   private static final long b;
   private static final Object[] c = new Object[27];
   private static final String[] d = new String[27];

   public double heuristic(int var1, int var2, int var3) {
      long var4 = a ^ 31776656114027L;
      int var8 = var1 - a<"q">(this, 7784157809740174840L, var4);
      var8 = var2 - a<"q">(this, 7784439355520755821L, var4);
      var8 = var3 - a<"q">(this, 7783356580356176343L, var4);
      var8 = a<"q">(this, 7784439355520755821L, var4);
      int var10001 = (int)b;
      boolean var10003 = true;
      return (double)(var8 * var10001) + super.heuristic(var1, var2, var3);
   }

   public boolean isInGoal(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_F95E74.a J
      // 003: ldc2_w 23834851547540
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: iload 2
      // 00b: istore 0
      // 00c: astore 2
      // 00d: ldc2_w -5406558655262574067
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/Module_2EA83D.Ǒ ()Ljava/lang/String;
      // 017: aload 2
      // 018: ldc2_w -5406489436263957846
      // 01b: lload 4
      // 01d: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 7
      // 024: astore 6
      // 026: ldc2_w -5404604260071431255
      // 029: lload 4
      // 02b: invokedynamic y (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w -5406271248430360974
      // 033: lload 4
      // 035: invokedynamic Ñ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -5405645237602819113
      // 03d: lload 4
      // 03f: invokedynamic Ñ (Ljava/lang/Object;JJ)Lbaritone/api/utils/IPlayerContext; bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 7
      // 046: ldc2_w -5406142063854687806
      // 049: lload 4
      // 04b: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w -5405521847344738639
      // 053: lload 4
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual java/util/Optional.isPresent ()Z
      // 05a: aload 6
      // 05c: ifnonnull 0cb
      // 05f: ifeq 088
      // 062: goto 073
      // 065: ldc2_w -5406167632480028551
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: bipush 3
      // 074: bipush 1
      // 075: ishr
      // 076: dup
      // 077: dup
      // 078: pop2
      // 079: ireturn
      // 07a: ldc2_w -5406167632480028551
      // 07d: lload 4
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: iload 1
      // 089: aload 2
      // 08a: ldc2_w -5406031480458212089
      // 08d: lload 4
      // 08f: invokedynamic q (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: isub
      // 095: istore 1
      // 096: iload 0
      // 097: aload 2
      // 098: ldc2_w -5406312888791830382
      // 09b: lload 4
      // 09d: invokedynamic q (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: isub
      // 0a3: istore 0
      // 0a4: iload 3
      // 0a5: aload 2
      // 0a6: ldc2_w -5405725993375309528
      // 0a9: lload 4
      // 0ab: invokedynamic q (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_F95E74.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: isub
      // 0b1: istore 3
      // 0b2: iload 1
      // 0b3: ldc2_w -5406423441111708484
      // 0b6: lload 4
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokestatic java/lang/Math.abs (I)I
      // 0bd: iload 3
      // 0be: ldc2_w -5406423441111708484
      // 0c1: lload 4
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokestatic java/lang/Math.abs (I)I
      // 0c8: iadd
      // 0c9: istore 1
      // 0ca: iload 0
      // 0cb: aload 6
      // 0cd: ifnonnull 0fd
      // 0d0: ifge 100
      // 0d3: goto 0e4
      // 0d6: ldc2_w -5406167632480028551
      // 0d9: lload 4
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: iload 0
      // 0e5: bipush 2
      // 0e6: bipush 3
      // 0e7: ixor
      // 0e8: dup
      // 0e9: dup
      // 0ea: pop2
      // 0eb: iadd
      // 0ec: goto 0fd
      // 0ef: ldc2_w -5406167632480028551
      // 0f2: lload 4
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: goto 101
      // 100: iload 0
      // 101: ldc2_w -5406423441111708484
      // 104: lload 4
      // 106: pop2
      // 107: pop2
      // 108: invokestatic java/lang/Math.abs (I)I
      // 10b: istore 0
      // 10c: iload 1
      // 10d: bipush 3
      // 10e: bipush 1
      // 10f: ishr
      // 110: dup
      // 111: dup
      // 112: pop2
      // 113: aload 6
      // 115: ifnonnull 172
      // 118: if_icmpgt 170
      // 11b: goto 12c
      // 11e: ldc2_w -5406167632480028551
      // 121: lload 4
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: iload 0
      // 12d: bipush 3
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: aload 6
      // 133: ifnonnull 172
      // 136: goto 147
      // 139: ldc2_w -5406167632480028551
      // 13c: lload 4
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: if_icmpgt 170
      // 14a: goto 15b
      // 14d: ldc2_w -5406167632480028551
      // 150: lload 4
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: bipush 4
      // 15c: bipush 5
      // 15d: ixor
      // 15e: dup
      // 15f: dup
      // 160: pop2
      // 161: ireturn
      // 162: ldc2_w -5406167632480028551
      // 165: lload 4
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/C_F95E74.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: bipush 0
      // 171: bipush 1
      // 172: dup
      // 173: pop2
      // 174: ireturn
   }

   public C_F95E74(class_2338 var1, IPlayerContext var2) {
      super(var1);
      this.Ɠ = var2;
   }

   static {
      a();
      long var0 = a ^ 74031016001739L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5227971322797068072L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      b = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 1;
               case 1 -> 12;
               case 2 -> 22;
               case 3 -> 16;
               case 4 -> 51;
               case 5 -> 13;
               case 6 -> 20;
               case 7 -> 6;
               case 8 -> 15;
               case 9 -> 19;
               case 10 -> 61;
               case 11 -> 26;
               case 12 -> 48;
               case 13 -> 39;
               case 14 -> 5;
               case 15 -> 41;
               case 16 -> 46;
               case 17 -> 53;
               case 18 -> 49;
               case 19 -> 55;
               case 20 -> 17;
               case 21 -> 36;
               case 22 -> 58;
               case 23 -> 24;
               case 24 -> 50;
               case 25 -> 4;
               case 26 -> 34;
               case 27 -> 27;
               case 28 -> 0;
               case 29 -> 45;
               case 30 -> 59;
               case 31 -> 47;
               case 32 -> 62;
               case 33 -> 44;
               case 34 -> 25;
               case 35 -> 35;
               case 36 -> 57;
               case 37 -> 2;
               case 38 -> 9;
               case 39 -> 14;
               case 40 -> 43;
               case 41 -> 52;
               case 42 -> 60;
               case 43 -> 32;
               case 44 -> 63;
               case 45 -> 28;
               case 46 -> 31;
               case 47 -> 7;
               case 48 -> 18;
               case 49 -> 10;
               case 50 -> 8;
               case 51 -> 3;
               case 52 -> 37;
               case 53 -> 40;
               case 54 -> 42;
               case 55 -> 29;
               case 56 -> 38;
               case 57 -> 30;
               case 58 -> 23;
               case 59 -> 11;
               case 60 -> 56;
               case 61 -> 54;
               case 62 -> 33;
               default -> 21;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "H\u0003:\u001b]eT\u00198GGqD\u001asVCyB\u001f)\u001bF}W\u001dsʹ";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "eN\u0018_qHiJDWuN)m\u000bDlShA\u000fwUn";
      c[3] = "Boeg=\u0016Nk9o9\u0010\u000eGUo;\u0010Tayk\u0019\u000bOx~j,\u000b";
      c[4] = "7iBp\u001d\t;m\u001ex\u0019\u000f{Arx\u001b\u000f!g^|";
      c[5] = "+pX+7\u007f't\u0004#3ygd^+/cgCE6\"d ~D\u00177y%b";
      c[6] = "d:5,?Xh>i$;^(.3,'D(\u0012\u0017)*Nc)\u0004*%Cc#3";
      c[7] = "S\u00165Rp S\u0016\"\u000e|/I]\"\u0010|:N,sO.q";
      c[8] = "\n4\\\u0002k)\u0014<FM\n,\u0014<E\r$0";
      c[9] = "^\u0000hy07U\u000fy6S:@\t";
      c[10] = boolean.class;
      d[10] = "java/lang/Boolean";
      c[11] = "s\u0017&]\u0019\u001es\u00171\u0001\u0015\u0011i\\1\u001f\u0015\u0004n-cFE";
      c[12] = "dAnFK?x[l\u001aQ+hX'\u000bU#n]}FP'{_'Ѩ";
      c[13] = "|G>\t-\u001bwH/FP\u0003dO&\u000f";
      c[14] = "Z\u001fkV\u001b_Q\u0010z\u0019zQZ\u001b~C";
      c[15] = "\\sssz^\u001by#g\u0000I\boFfgX\u0004\u007fsf\u0000\u001c\u001d|wg~I\u001dk \u001c";
      c[16] = ".`3uF\t{`$\"=\u0018yd\u0004f\\\u0012}b-VT\rud;zPw/\"1fVOph,\"=";
      c[17] = "?)OG}=\"h-\u001f\u00113 =K\u001b,ja\"Mv.s;?@Kw2$9-";
      c[18] = "E)\u0017P]_\u001cp\u0001P9D\u0013$\u0016LPT\u001a }\u0010CO@?\u0018ST@\u0007M@MK[\u001bv\u000fCX[~p\r@CZ\u001d$\u0001\u0013G>";
      c[19] = "t\u001d\u0002\u000bY}i\\`J5u+W\u0002Y\b,qU_";
      c[20] = "\u000e\n\\\u001ex\u001aU\u0015\u0011\u0016\u0018Ʋ>\\\\\u001eq\u0016\u0002\n\u0010\u0010ck";
      c[21] = "Va)}\u001c\nK K#\u001dGyv\"((\\M\u0011v-\u0002^S*9#\u0011^6";
      c[22] = "op\u0006\u0003\u0002L!-_\toY;:a@P\n3\"\\\u0019\n\bnAXFUR2|\u0001\u001cW\u000fQ";
      c[23] = "r%lx6\u0000od\u000e8Z\b-ol*gQwm1";
      c[24] = "KQe\u001eAvV\u0010\u0007]-~\u0014\u001beL\u0010'N\u00198";
      c[25] = "dV=si6;\u001c 7\u0002a2\u0010\bmk\u007f2\u0016\u001bndr2\u001c,\t>t.R\"l}c!\u0015P";
      c[26] = "\u001b<\u0018\u001d,sO0K\u0019Hq]\u0014\u000e\n3}@0tY8n\u001c+J\rq!CL";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(1044955463477455L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1044955463477455L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(1044955463477455L, 0L);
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
         if (var8 != 'q' && var8 != 'u' && var8 != 'O' && var8 != 164) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F95E74" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
