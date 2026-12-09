package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_DB147B extends Command {
   private static final long b = C_D10D50.a(-8929384469581848500L, -2713882637058137581L, MethodHandles.lookup().lookupClass()).a(111830307702198L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[13];
   private static final String[] i = new String[13];

   public C_DB147B() {
      long var1 = b ^ 51242542888148L;
      short var10001 = 24448;
      long var10002 = 7568017927001592420L ^ var1;
      short var3 = 25847;
      long var10003 = 5367666276227148048L ^ var1;
      super("drawn", "Toggle visibility of a module in the FeatureList");
   }

   @CommandExecutor
   @CommandExecutor$Argument({"module"})
   public String ӫ(Module param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DB147B.b J
      // 03: ldc2_w 131186707709211
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2196273765054793070
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: dup
      // 19: ldc2_w -2196144714431024377
      // 1c: lload 2
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual org/rusherhack/client/api/feature/module/Module.isDrawn ()Z
      // 22: aload 4
      // 24: ifnull 51
      // 27: ifne 50
      // 2a: goto 3a
      // 2d: ldc2_w -2196517046445015049
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/client/impl/C_DB147B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: bipush 3
      // 3b: bipush 1
      // 3c: ishr
      // 3d: dup
      // 3e: dup
      // 3f: pop2
      // 40: goto 54
      // 43: ldc2_w -2196517046445015049
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_DB147B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ldc2_w -2196334768125281725
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual org/rusherhack/client/api/feature/module/Module.setDrawn (Z)V
      // 5d: aload 0
      // 5e: ldc2_w -2196075525857153689
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual org/rusherhack/client/api/feature/module/Module.getName ()Ljava/lang/String;
      // 67: aload 0
      // 68: ldc2_w -2196144714431024377
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/client/api/feature/module/Module.isDrawn ()Z
      // 71: aload 4
      // 73: ifnull a0
      // 76: ifne 9f
      // 79: goto 89
      // 7c: ldc2_w -2196517046445015049
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/C_DB147B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: bipush 4
      // 8a: bipush 5
      // 8b: ixor
      // 8c: dup
      // 8d: dup
      // 8e: pop2
      // 8f: goto a3
      // 92: ldc2_w -2196517046445015049
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: checkcast net/minecraft/class_151
      // 9b: invokestatic org/rusherhack/client/impl/C_DB147B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9e: athrow
      // 9f: bipush 0
      // a0: bipush 1
      // a1: dup
      // a2: pop2
      // a3: sipush 11333
      // a6: ldc2_w 1147620829031884911
      // a9: lload 2
      // aa: lxor
      // ab: pop2
      // ac: pop
      // ad: ldc "Set visibility of "
      // af: dup_x2
      // b0: pop
      // b1: sipush 18551
      // b4: ldc2_w 1335780628995738718
      // b7: lload 2
      // b8: lxor
      // b9: pop2
      // ba: pop
      // bb: ldc " to "
      // bd: swap
      // be: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // c3: areturn
   }

   static {
      d();
      long var0 = b ^ 40063877075407L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "TÞ½ÍÍk\u0097Íióð\u0081\u001d\u00ad3,XoÐE\\8\u0099ú\u0017ôÐ\u0088qôÙ\u0095ÉweíUH\u000eÊÚBU\\/AúF=\u009b×d\u009f¼´à-Ò|_#\u0081ù¹\u0019m\u0083áp\u0014\u008d#ÆSH\u0084!È?µ'oñ+ø\u0082\u0083\u0014\u0014¡ù¢!É\u009f\u000b.\u0018Ò[\u008fùè-ß";
      int var8 = "TÞ½ÍÍk\u0097Íióð\u0081\u001d\u00ad3,XoÐE\\8\u0099ú\u0017ôÐ\u0088qôÙ\u0095ÉweíUH\u000eÊÚBU\\/AúF=\u009b×d\u009f¼´à-Ò|_#\u0081ù¹\u0019m\u0083áp\u0014\u008d#ÆSH\u0084!È?µ'oñ+ø\u0082\u0083\u0014\u0014¡ù¢!É\u009f\u000b.\u0018Ò[\u008fùè-ß"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0098\\ùÞ\u0007péò[[Ä\u0011&ÿ\u009eö(\u009f\f\u0007\u000bíNd%\u0091Ï\u0016`)\u0082Í\u0019\u008eÝ\"±Í_È\u0002\f\u0091øÇ\b(EQ\u008e>o\"×¥d-";
                  var8 = "\u0098\\ùÞ\u0007péò[[Ä\u0011&ÿ\u009eö(\u009f\f\u0007\u000bíNd%\u0091Ï\u0016`)\u0082Í\u0019\u008eÝ\"±Í_È\u0002\f\u0091øÇ\b(EQ\u008e>o\"×¥d-"
                     .length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9646;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_DB147B", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DB147B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 25;
               case 2 -> 45;
               case 3 -> 9;
               case 4 -> 13;
               case 5 -> 43;
               case 6 -> 46;
               case 7 -> 8;
               case 8 -> 32;
               case 9 -> 51;
               case 10 -> 40;
               case 11 -> 53;
               case 12 -> 12;
               case 13 -> 0;
               case 14 -> 59;
               case 15 -> 47;
               case 16 -> 44;
               case 17 -> 10;
               case 18 -> 48;
               case 19 -> 2;
               case 20 -> 19;
               case 21 -> 26;
               case 22 -> 24;
               case 23 -> 11;
               case 24 -> 22;
               case 25 -> 30;
               case 26 -> 58;
               case 27 -> 60;
               case 28 -> 36;
               case 29 -> 37;
               case 30 -> 57;
               case 31 -> 41;
               case 32 -> 49;
               case 33 -> 38;
               case 34 -> 21;
               case 35 -> 14;
               case 36 -> 17;
               case 37 -> 50;
               case 38 -> 35;
               case 39 -> 31;
               case 40 -> 23;
               case 41 -> 33;
               case 42 -> 54;
               case 43 -> 61;
               case 44 -> 5;
               case 45 -> 3;
               case 46 -> 34;
               case 47 -> 52;
               case 48 -> 55;
               case 49 -> 4;
               case 50 -> 15;
               case 51 -> 29;
               case 52 -> 6;
               case 53 -> 28;
               case 54 -> 20;
               case 55 -> 16;
               case 56 -> 62;
               case 57 -> 27;
               case 58 -> 1;
               case 59 -> 42;
               case 60 -> 18;
               case 61 -> 56;
               case 62 -> 39;
               default -> 63;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "\reT\u000fh7\u0011\u007fVSr#\u0001|\u001dBv+\u0007yG\u000fs/\u0012{\u001d\u009b";
      h[1] = "\u0018}n:\u0003`\u0013r\u007fu~x\u0000uv<";
      h[2] = "L@D\u0013\u0004\u001bPZFO\u001e\u000f@Y\r^\u001a\u0007F\\W\u0013\u0017\u001eJ\u001cEX\u0017\u001aV@F\u0013\u001b\u0001GGOXX#LVVQ\u0013";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "h;i3F6t!ko\\\"d\" ~X*b'z3].w% ϙ";
      h[5] = "1'SZPC1'D\u0006\\L+lD\u0018\\Y,\u001d\u0016A\f";
      h[6] = void.class;
      i[6] = "java/lang/Void";
      h[7] = "_ D<*$T/UsK*_$Q)";
      h[8] = "\u0003,!\ty\u000bNf#mɞo\u00057*\u0010k_C2,P\u0000";
      h[9] = "q\u0019E\u001eL\t:\u001d]Q,B%\u001esYEF.b\u0005\u0012]G2X\u000fCC@H^UYGA!]\u000fN]9";
      h[10] = "vW}\n\u0010\u0007=SeEpX\"PA^\u0015ZO\u0015m^\r\\\u007fShXM7";
      h[11] = "*\u0006\u0010kb]a\u0002\b$\u0002\fh1\u0010?}\u000b\u0013G['|\u0017)M\n9{m";
      h[12] = "lsX8pC21Fq\tTWqLw3\u0004+qL1l=l%]30Al%\u001bl\t";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(503735377398231L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(503735377398231L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = n(503735377398231L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 238 && var8 != 'a' && var8 != 213) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_DB147B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
