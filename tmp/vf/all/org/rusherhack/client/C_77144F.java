package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_77144F implements ThreadFactory {
   private final ThreadGroup ǐ;
   private final String Ŀ;
   private final AtomicInteger Ã;
   private static final AtomicInteger Ϟ;
   private static final long a = C_D10D50.a(3327700418596124941L, 2154086637795325839L, MethodHandles.lookup().lookupClass()).a(169456011717300L);
   private static final String b;
   private static final Object[] c = new Object[25];
   private static final String[] d = new String[25];

   @Override
   public Thread newThread(Runnable param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_77144F.a J
      // 003: ldc2_w 118379983245645
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1082445520507854871
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_C4ACF3.Ŏ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: new java/lang/Thread
      // 01a: dup
      // 01b: aload 1
      // 01c: ldc2_w -1081093150995343937
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getfield org/rusherhack/client/C_77144F.ǐ Ljava/lang/ThreadGroup;
      // 025: aload 0
      // 026: aload 1
      // 027: dup
      // 028: ldc2_w -1081821626324859771
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield org/rusherhack/client/C_77144F.Ŀ Ljava/lang/String;
      // 031: swap
      // 032: ldc2_w -1082390901478895395
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getfield org/rusherhack/client/C_77144F.Ã Ljava/util/concurrent/atomic/AtomicInteger;
      // 03b: ldc2_w -1081588096043852557
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual java/util/concurrent/atomic/AtomicInteger.getAndIncrement ()I
      // 044: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 049: lconst_0
      // 04a: invokespecial java/lang/Thread.<init> (Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;J)V
      // 04d: dup
      // 04e: astore 0
      // 04f: ldc2_w -1082281959520983929
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual java/lang/Thread.isDaemon ()Z
      // 058: iload 4
      // 05a: ifne 0af
      // 05d: ifeq 090
      // 060: goto 070
      // 063: ldc2_w -1081664833415258234
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: bipush 3
      // 072: bipush 3
      // 073: ixor
      // 074: bipush 1
      // 075: dup
      // 076: pop2
      // 077: ldc2_w -1081709565564224944
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual java/lang/Thread.setDaemon (Z)V
      // 080: goto 090
      // 083: ldc2_w -1081664833415258234
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: aload 0
      // 091: iload 4
      // 093: ifne 0d5
      // 096: ldc2_w -1081558652820789135
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual java/lang/Thread.getPriority ()I
      // 09f: goto 0af
      // 0a2: ldc2_w -1081664833415258234
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: bipush 5
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: if_icmpeq 0d4
      // 0b6: aload 0
      // 0b7: bipush 5
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: pop2
      // 0bb: ldc2_w -1081887654523418085
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/lang/Thread.setPriority (I)V
      // 0c4: goto 0d4
      // 0c7: ldc2_w -1081664833415258234
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: iload 4
      // 0d7: ifeq 111
      // 0da: ldc2_w -1082525878457475281
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 0e3: ifeq 107
      // 0e6: goto 0f6
      // 0e9: ldc2_w -1081664833415258234
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: goto 108
      // 0fa: ldc2_w -1081664833415258234
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/C_77144F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: bipush 1
      // 108: ldc2_w -1081938440740744910
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 111: areturn
   }

   public C_77144F(String var1) {
      long var2 = a ^ 123066925821366L;
      super();
      int var10009 = 2 ^ 3;
      this.Ã = new AtomicInteger(2 ^ 3);
      this.ǐ = null;
      long var10002 = -3745027564189332902L;
      long var10003 = -3745190467596197880L;
      this.Ŀ = var1 + Ϟ.getAndIncrement() + b;
   }

   static {
      a();
      long var0 = a ^ 14020161612610L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("~7n´í&|ÄÚ÷\u0013¶6¨X\u007f".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
      int var10004 = 5 >> 2;
      Ϟ = new AtomicInteger(5 >> 2);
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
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
               case 0 -> 3;
               case 1 -> 12;
               case 2 -> 1;
               case 3 -> 48;
               case 4 -> 34;
               case 5 -> 59;
               case 6 -> 62;
               case 7 -> 47;
               case 8 -> 54;
               case 9 -> 61;
               case 10 -> 27;
               case 11 -> 63;
               case 12 -> 32;
               case 13 -> 57;
               case 14 -> 16;
               case 15 -> 50;
               case 16 -> 13;
               case 17 -> 10;
               case 18 -> 40;
               case 19 -> 51;
               case 20 -> 19;
               case 21 -> 28;
               case 22 -> 17;
               case 23 -> 8;
               case 24 -> 44;
               case 25 -> 11;
               case 26 -> 53;
               case 27 -> 46;
               case 28 -> 42;
               case 29 -> 29;
               case 30 -> 52;
               case 31 -> 21;
               case 32 -> 35;
               case 33 -> 39;
               case 34 -> 41;
               case 35 -> 43;
               case 36 -> 15;
               case 37 -> 36;
               case 38 -> 22;
               case 39 -> 60;
               case 40 -> 2;
               case 41 -> 7;
               case 42 -> 45;
               case 43 -> 26;
               case 44 -> 33;
               case 45 -> 38;
               case 46 -> 0;
               case 47 -> 30;
               case 48 -> 14;
               case 49 -> 49;
               case 50 -> 5;
               case 51 -> 58;
               case 52 -> 56;
               case 53 -> 23;
               case 54 -> 18;
               case 55 -> 4;
               case 56 -> 37;
               case 57 -> 20;
               case 58 -> 9;
               case 59 -> 31;
               case 60 -> 55;
               case 61 -> 24;
               case 62 -> 25;
               default -> 6;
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
      c[0] = "\u000bc\t\u0001\u00168\u0015k\u0013N[\"\u000fa\n\u0012J(\u000fvQ\u0001L\"\fk\u001cNy9\u000eo\u0016\u0003q#\u0015g\u0018\u0005J";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = "kST\u0015\u007f\u0004wIVIe\u0010gJ\u001dXa\u0018aOG\u0015ϳ";
      c[3] = "\u001fEqE[`\u0003_s\u0019At\u0013\\8\bFg\u0015\u0019e\u000e]a\u0019YqEzp\u0004C\u007f\u0005N";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = "c-P*\u000f&\u007f7Rv\u00152o4\u0019g\u0011:i1C*ĩ";
      c[6] = "\u0018\\'m\u0000}\u0013S6\"zy\u0000X0h";
      c[7] = ")]\u001bN1[)]\f\u0012=T3\u0016\f\f=A4g^Um";
      c[8] = void.class;
      d[8] = "java/lang/Void";
      c[9] = "P\u0014\u0010\u0011u6[\u001b\u0001^\b.H\u001c\b\u0017";
      c[10] = "x[\nHV\u001csT\u001b\u0007,\u0018`_\u001dM?\u0002}O\f";
      c[11] = "^\u0007EQqWU\bT\u001e\u0010Y^\u0003PD";
      c[12] = "\u0013l2I+}Ey1Q[Ճ)16\u000b'3\u0012w0SjB";
      c[13] = "I'H}0\u000eD \u0015{Aĵu$V?=\u0002NbPgps";
      c[14] = "+*\u001eq,Jrd\r\"\u001dº\u0012;\u0000,q\by#\u000fv";
      c[15] = "U5rW'C\u000fekV\u0017\u001c\u0012Fy\u000br\u001a\u000f\n*\u0018(\u0001\u00181l\u001epLi";
      c[16] = "pcnLw\\)-}\u001fF\u000eI-dK9Vwsf\\yguaqQwY+cf\u0011F";
      c[17] = "5\u00003j_\u0003-\u000fi\u0006I\u0005*-jjg\u000e=\u001eacK\u000e*d5mAQ5_7\u007fI\rV";
      c[18] = "7P.%5Rm\u00007$\u0005\u0003f\u0013\u0014nd\u000bq\u000e0e\u0005U`\buw>Wr\u0000)\u0014";
      c[19] = "^\u0016&\u0012Aw\u0007X5ApΚg\u00078O\u001c5\f\u001f7\u0015";
      c[20] = "fhZ\u0019[\u001c0}Y\u0001+Ǉ\\5^[WRgsX\u0003\u001a#atP\u0014A\u001a.r\u001b]+";
      c[21] = "\u0005\u0014m\u0010Pc_Dt\u0011`&TWW[\u0001:CJsP`dRL6B[f@Dj!]&I[e\u0018\u0012 \u0002\u0012\u000f";
      c[22] = "'ea=xf~+rnIŪ\u001e)}3r'!&x<-";
      c[23] = "n#\u0002>H24s\u001b?xw?`,f\u0015i5z`5\u00063.m[s\u0000kc\u001c]t\b|8%\u0012rC5R";
      c[24] = "\u0002fb?\u0013\u0015[(ql\"Ƕ;+vaD\u001eUti$\u0018";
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
               var12 = b(802882004760781L, 0L);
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
               var23 = b(802882004760781L, 0L);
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
               var23 = b(802882004760781L, 0L);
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
         if (var8 != 210 && var8 != 'W' && var8 != 'L' && var8 != 209) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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
         throw new RuntimeException("org/rusherhack/client/C_77144F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
