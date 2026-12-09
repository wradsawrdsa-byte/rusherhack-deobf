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
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.local.LocalAccess;

public final class C_360478 extends ListItemContent {
   private final int ϵ;
   private String ԥ;
   private static boolean ѳ;
   private static final long c = C_D10D50.a(6313844522735844503L, -7918079064927895413L, MethodHandles.lookup().lookupClass()).a(148415857708837L);
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[21];
   private static final String[] k = new String[21];

   public String ʎ() {
      long var1 = c ^ 18736792990379L;
      long var10001 = 8244451536371519717L;
      return this.ԥ;
   }

   @Override
   public String getAsString(ListView$Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_360478.c J
      // 03: ldc2_w 62593771377919
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7766080780474527090
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_360478.m ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 1
      // 19: ldc2_w -7764518464871350764
      // 1c: lload 2
      // 1d: pop2
      // 1e: pop2
      // 1f: getfield org/rusherhack/client/impl/C_360478.E Lorg/rusherhack/client/impl/C_F0113D;
      // 22: ldc2_w -7766249131535793433
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: getfield org/rusherhack/client/impl/C_F0113D.Ȝ Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 2b: iload 4
      // 2d: ifeq 6f
      // 30: if_acmpne 5b
      // 33: goto 43
      // 36: ldc2_w -7764581519784209281
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_360478.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aload 1
      // 44: ldc2_w -7766137155380210327
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual org/rusherhack/client/impl/C_360478.ʎ ()Ljava/lang/String;
      // 4d: areturn
      // 4e: ldc2_w -7764581519784209281
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/C_360478.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 1
      // 5d: ldc2_w -7764518464871350764
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: getfield org/rusherhack/client/impl/C_360478.E Lorg/rusherhack/client/impl/C_F0113D;
      // 66: ldc2_w -7765917335613884225
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: getfield org/rusherhack/client/impl/C_F0113D.ù Lorg/rusherhack/client/api/ui/window/view/ListView$Column;
      // 6f: if_acmpne 93
      // 72: aload 1
      // 73: ldc2_w -7766217283191689085
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: getfield org/rusherhack/client/impl/C_360478.ϵ I
      // 7c: ldc2_w -7765965045309987717
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 85: areturn
      // 86: ldc2_w -7764581519784209281
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_360478.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: aconst_null
      // 94: areturn
   }

   public C_360478(Window var1, ListView<C_360478> var2, ListView var3) {
      long var4 = c ^ 72159404721740L;
      int var10001 = a<"l">(22029, 6060014238834822194L ^ var4);
      this.E = var1;
      super(var2, var3);
      int var10003 = 1;
      Random var10002 = new Random();
      var10003 = a<"l">(26241, 8370656325126798527L ^ var4);
      boolean var10005 = true;
      long var10004 = 471797639539339501L;
      this.ϵ = var10001 + var10002.nextInt(var10003);
   }

   public static void λ(boolean var0) {
      ѳ = var0;
   }

   public static boolean m() {
      return ѳ;
   }

   public static boolean Ө() {
      boolean var0 = m();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var11 = c ^ 73649198151247L;
      c();
      long var10001 = -5292254082381966664L;
      λ(true);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "q(>¼%Çå\u009cyømÇ<J05";
      int var5 = "q(>¼%Çå\u009cyømÇ<J05".length();
      byte var2 = 0;

      do {
         byte var13 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var13, var2).getBytes("ISO-8859-1");
         int var14 = var3++;
         long var8 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)((int)(var8 >>> 56)),
               (byte)((int)(var8 >>> 48)),
               (byte)((int)(var8 >>> 40)),
               (byte)((int)(var8 >>> 32)),
               (byte)((int)(var8 >>> 24)),
               (byte)((int)(var8 >>> 16)),
               (byte)((int)(var8 >>> 8)),
               (byte)((int)var8)
            }
         );
         long var10004 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         byte var15 = -1;
         var6[var14] = var10004;
      } while (var2 < var5);

      d = var6;
      e = new Integer[2];
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23734;
      if (e[var3] == null) {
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
         long var5 = d[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_360478", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         e[var3] = var15;
      }

      return e[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_360478" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 30;
               case 2 -> 8;
               case 3 -> 34;
               case 4 -> 54;
               case 5 -> 61;
               case 6 -> 42;
               case 7 -> 55;
               case 8 -> 26;
               case 9 -> 32;
               case 10 -> 58;
               case 11 -> 59;
               case 12 -> 51;
               case 13 -> 25;
               case 14 -> 14;
               case 15 -> 17;
               case 16 -> 31;
               case 17 -> 5;
               case 18 -> 3;
               case 19 -> 4;
               case 20 -> 20;
               case 21 -> 1;
               case 22 -> 37;
               case 23 -> 44;
               case 24 -> 13;
               case 25 -> 0;
               case 26 -> 21;
               case 27 -> 60;
               case 28 -> 23;
               case 29 -> 50;
               case 30 -> 56;
               case 31 -> 19;
               case 32 -> 49;
               case 33 -> 45;
               case 34 -> 36;
               case 35 -> 53;
               case 36 -> 39;
               case 37 -> 9;
               case 38 -> 57;
               case 39 -> 22;
               case 40 -> 2;
               case 41 -> 15;
               case 42 -> 6;
               case 43 -> 40;
               case 44 -> 35;
               case 45 -> 38;
               case 46 -> 52;
               case 47 -> 18;
               case 48 -> 10;
               case 49 -> 62;
               case 50 -> 28;
               case 51 -> 48;
               case 52 -> 27;
               case 53 -> 46;
               case 54 -> 16;
               case 55 -> 33;
               case 56 -> 29;
               case 57 -> 41;
               case 58 -> 63;
               case 59 -> 43;
               case 60 -> 24;
               case 61 -> 7;
               case 62 -> 12;
               default -> 11;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      j[0] = ">\u0012\u001f\fi\u001b\"\b\u001dPs\u000f2\u000bVAw\u00074\u000e\f\fr\u0003!\fVĪ";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "',]\u001ewk9$GQ\u000b\u007f#)D\u0012";
      j[4] = int.class;
      k[4] = "java/lang/Integer";
      j[5] = "\u0001A:\u0018P}\u001d[8DJi\rXsUNa\u000b])\u0018Ke\u001e_sȑ";
      j[6] = "\u0011Xb4;C\rB`h!W\u001dA+y%_\u001bDq4(F\u0017\u0004psgA\u0017Dau>\u0018\bC`mgz\u0017YqL S\t\u000eFu%C\u0013D";
      j[7] = "\"\u001a=\u0013mk)\u0015,\\\u0010s:\u0012%\u0015";
      j[8] = ";!\u001e\u007f(:;!\t#$5!j\t=$ &\u001b[dt";
      j[9] = "m\u0007<]Q`f\b-\u00120nm\u0003)H";
      j[10] = "\u0018w*\fuV\\3mpζ;\u001d$.\u001c6BIt;\u001e";
      j[11] = "\u0016aF$\u0019GJa\u0010'uȱ-\"Cx\f[Tz\u0014!\u000b";
      j[12] = "'y,U[qc=k)\u0000\u001c ~2\u0019\u0018`~?-Le";
      j[13] = "B\b\n XZ\u0006LM\\ˠ7@MA%\u0018\u000bFN\u00180f";
      j[14] = "f6H\u0013D&:6\u001e\u0010(µ]uMOQ:$-\u001a\u0016V";
      j[15] = "]a`eF%[b9p8g\bz-q\u007fwa%9cTd\u0018qivV\u0019]a`eF%[b9p8";
      j[16] = "\b\u001e*\u00188\u001dLZmdεp\u000f\u00194T{\fQX+\u0001\u0006IS^6\u000f}\u000bT\u001ajd";
      j[17] = "#T=O%<g\u0010z3ԶQ!\u0011vJem'\u0012/_";
      j[18] = "F!(\u0015\u001bb\u0002eoih\u000fCdh\u0005Im\u001fd>\u0006";
      j[19] = "%\nwFFPaN0:\u0012=&Bg\u0002\u0012Fx\r<Fx\u0000i[4P\u0003^&\u0000p:";
      j[20] = "{+sG x/*qWZ$,j6g<>A!#Y6?8usL4Bzs5J';.# HZ";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = j(642486736240911L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(642486736240911L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = j(642486736240911L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 162 && var8 != 'O' && var8 != 249) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 164) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_360478" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
