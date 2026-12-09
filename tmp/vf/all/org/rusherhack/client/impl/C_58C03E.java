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
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.local.LocalAccess;

public final class C_58C03E extends TextHudElement {
   private static final long e = C_D10D50.a(864687304165792373L, -8276368545383503111L, MethodHandles.lookup().lookupClass()).a(118650438336810L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[20];
   private static final String[] u = new String[20];

   public C_58C03E() {
      long var1 = e ^ 85330357988224L;
      short var10001 = 24562;
      long var10002 = 2480830501698098310L ^ var1;
      super("ServerBrand");
   }

   @Override
   public String getLabel() {
      long var1 = e ^ 111521256396839L;
      short var10000 = 18569;
      long var10001 = 8492290986595004504L ^ var1;
      var10001 = -7358821913006553800L;
      return "Brand";
   }

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_58C03E.e J
      // 03: ldc2_w 43532084541362
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5299080696244976408
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -5300015463417811296
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnonnull 54
      // 1f: ldc2_w -5299913176024572114
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 28: ifnull 67
      // 2b: goto 3b
      // 2e: ldc2_w -5300109523274441969
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_58C03E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w -5300015463417811296
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: goto 54
      // 47: ldc2_w -5300109523274441969
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_58C03E.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w -5299286491807298974
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual net/minecraft/class_310.method_1562 ()Lnet/minecraft/class_634;
      // 5d: ldc2_w -5300065610122403729
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual net/minecraft/class_8673.method_52790 ()Ljava/lang/String;
      // 66: areturn
      // 67: sipush 3535
      // 6a: ldc2_w 613145337313745546
      // 6d: lload 1
      // 6e: lxor
      // 6f: pop2
      // 70: pop
      // 71: ldc "Vanilla"
      // 73: ldc2_w -5299168164206243051
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: checkcast java/lang/String
      // 7c: areturn
   }

   static {
      l();
      long var0 = e ^ 108181507344483L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "ß\u0094\u008e\u00ad/e\u0098@rÄ\u0015a½þe\u0083\u0010A\u0003â\u0091\u0082\u001b|²\u009d7}ìèrß\u000e ÍbúnÉ0r\u0004!ëNwEmd&]k\u0084\u0097þc 3\u0090$\u008féúµñ\u0012";
      int var8 = "ß\u0094\u008e\u00ad/e\u0098@rÄ\u0015a½þe\u0083\u0010A\u0003â\u0091\u0082\u001b|²\u009d7}ìèrß\u000e ÍbúnÉ0r\u0004!ëNwEmd&]k\u0084\u0097þc 3\u0090$\u008féúµñ\u0012"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = e(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            o = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24882;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_58C03E", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_58C03E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 21;
               case 2 -> 57;
               case 3 -> 28;
               case 4 -> 32;
               case 5 -> 37;
               case 6 -> 15;
               case 7 -> 40;
               case 8 -> 46;
               case 9 -> 51;
               case 10 -> 33;
               case 11 -> 50;
               case 12 -> 39;
               case 13 -> 25;
               case 14 -> 11;
               case 15 -> 54;
               case 16 -> 27;
               case 17 -> 20;
               case 18 -> 5;
               case 19 -> 7;
               case 20 -> 6;
               case 21 -> 9;
               case 22 -> 55;
               case 23 -> 43;
               case 24 -> 10;
               case 25 -> 63;
               case 26 -> 23;
               case 27 -> 8;
               case 28 -> 12;
               case 29 -> 13;
               case 30 -> 26;
               case 31 -> 59;
               case 32 -> 52;
               case 33 -> 53;
               case 34 -> 56;
               case 35 -> 0;
               case 36 -> 34;
               case 37 -> 1;
               case 38 -> 61;
               case 39 -> 29;
               case 40 -> 19;
               case 41 -> 42;
               case 42 -> 49;
               case 43 -> 48;
               case 44 -> 18;
               case 45 -> 24;
               case 46 -> 60;
               case 47 -> 14;
               case 48 -> 41;
               case 49 -> 3;
               case 50 -> 22;
               case 51 -> 36;
               case 52 -> 62;
               case 53 -> 47;
               case 54 -> 16;
               case 55 -> 38;
               case 56 -> 30;
               case 57 -> 45;
               case 58 -> 2;
               case 59 -> 44;
               case 60 -> 35;
               case 61 -> 4;
               case 62 -> 17;
               default -> 58;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "k'b\u001c\u0002Kw=`@\u0018_g>+Q\u001fLa{g[\u001eZ*\u0017l\\\u0014se;dU\u0015LF4vW";
      q[1] = "z\u0014[:^Wq\u001bJu#Ob\u001cC<";
      q[2] = "\n:+/#w\n:<s/x\u0010q<m/m\u0017\u0000l0~";
      q[3] = ">\u0013\u0007pi]>\u0013\u0010,eR$X\u00102eG#)Em0";
      q[4] = "\u0018}@n@\u0001\u0004gB2Z\u0015\u0014d\t#]\u0006\u0012!F.[\u0019\u0016{N/\\Z6aN-S\u0000\u001e`I";
      q[5] = "\u00123\f;m\u0002\u000e)\u000egw\u0016\u001e*Evs\u001e\u0018/\u001f;v\u001a\r-Eǂ";
      q[6] = "\u0018\u0007X|\u0002s\u0018\u0007O \u000e|\u0002LO>\u000ei\u0005=\u001dg^";
      q[7] = "-vT\u001dZI-vCAVF7=C_VS0L\u0016\u0007\u0005";
      q[8] = ")&\"pw 5< ,m4%?k=i<#:1pl868kҀ";
      q[9] = "f0\u0019p\u001fg\u0013\u0010\u0012\u007f\u000e(n\b\u0001x\u0007a\u0006";
      q[10] = "/\u0018/\u0005Kl3\u0002-YQx#\u0001fHUp%\u0004<\u0005Xi)D\u000fGV{!\u0006;";
      q[11] = "^y9\b5dUv(GTj^},\u001d";
      q[12] = "J\fGt-\f\r]\u00015B\u000b\u001dH\u001ch.9I\tB5BT@DLb3\u0013N\u000f\u0017\u000f";
      q[13] = "rN\u00175\u0015?2M\u0016K\tGz\u0011\n4I,/C\u0006u%~xZ\u0005'N+*VDK";
      q[14] = "#4\u001fB.\u0015d?\u0007\\AF\u0019|MW>\u0006r)\u001f[\u007fj ~\u0006X-\u0001u,\n\u0019A";
      q[15] = "cnk}\r\u000b94*i0Ά^3k)\u0001Fb5 \u007fIy";
      q[16] = "`Ojl]$aO2v,![\u00133:\u00111jR00LKgNc6Vz&Mik,";
      q[17] = "~)\u0000r\b#9'K)e7)e\u0010%\t\u0005y#Os]R}\"\u0000=\t9(p\f|e";
      q[18] = "r*\u0003,J95/\u0006k88&\u0014\u0000*\u0003&\"vG{Eg";
      q[19] = "WU|a7<\u0010\u0004: X;\u0000\u0011'}4\tTPz*Xc\u0007T,a;8\u000b\u0013\"\u001a";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(790290329984940L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(790290329984940L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(790290329984940L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 'V' && var8 != 'h' && var8 != 'k') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_58C03E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
