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
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class C_2B0262 extends Command {
   private static final long b = C_D10D50.a(2045248562116788332L, -4759651453615220308L, MethodHandles.lookup().lookupClass()).a(153129617749391L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[17];
   private static final String[] i = new String[17];

   public C_2B0262() {
      long var1 = b ^ 137168521077168L;
      short var10001 = 23242;
      long var10002 = 5788833564783275405L ^ var1;
      short var3 = 10774;
      long var10003 = 8854099552715152720L ^ var1;
      super("reload", "Reloads RusherHack");
   }

   @CommandExecutor
   private void ր() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_2B0262.b J
      // 03: ldc2_w 111074140607157
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7549171766672105430
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 3
      // 13: ifnull 7a
      // 16: ldc2_w 7549361134821825840
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w 7549251957033162188
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 28: instanceof org/rusherhack/client/impl/C_93551E
      // 2b: ifeq 69
      // 2e: goto 3e
      // 31: ldc2_w 7548939658517112362
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/impl/C_2B0262.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: ldc2_w 7549361134821825840
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 47: ldc2_w 7549251957033162188
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 50: ldc2_w 7549704054469017844
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual net/minecraft/class_437.method_25419 ()V
      // 59: goto 69
      // 5c: ldc2_w 7548939658517112362
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/C_2B0262.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_D4316F.Ѫ ()V, ()V ]
      // 6e: ldc2_w 7549375473118912133
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/lang/Runnable
      // 77: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 7a: return
   }

   static {
      d();
      long var0 = b ^ 115349186992566L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "Ý¥p\u001aê|\rBÚÉFs\u008fÅ\u0016\b(¤\u0013¼\u0016m´ª¾ûfî}fõ\u0082Eyë3¥\u0006ÎÓ6p3\u0088)\u0019L:\u0012^\u0007%,ßâ&Ó";
      int var8 = "Ý¥p\u001aê|\rBÚÉFs\u008fÅ\u0016\b(¤\u0013¼\u0016m´ª¾ûfî}fõ\u0082Eyë3¥\u0006ÎÓ6p3\u0088)\u0019L:\u0012^\u0007%,ßâ&Ó".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11397;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2B0262", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2B0262" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 62;
               case 1 -> 60;
               case 2 -> 42;
               case 3 -> 19;
               case 4 -> 44;
               case 5 -> 29;
               case 6 -> 20;
               case 7 -> 0;
               case 8 -> 37;
               case 9 -> 3;
               case 10 -> 14;
               case 11 -> 51;
               case 12 -> 54;
               case 13 -> 15;
               case 14 -> 24;
               case 15 -> 4;
               case 16 -> 6;
               case 17 -> 47;
               case 18 -> 31;
               case 19 -> 50;
               case 20 -> 26;
               case 21 -> 11;
               case 22 -> 49;
               case 23 -> 38;
               case 24 -> 58;
               case 25 -> 59;
               case 26 -> 9;
               case 27 -> 36;
               case 28 -> 63;
               case 29 -> 8;
               case 30 -> 18;
               case 31 -> 41;
               case 32 -> 13;
               case 33 -> 2;
               case 34 -> 53;
               case 35 -> 39;
               case 36 -> 12;
               case 37 -> 52;
               case 38 -> 40;
               case 39 -> 21;
               case 40 -> 16;
               case 41 -> 45;
               case 42 -> 7;
               case 43 -> 23;
               case 44 -> 10;
               case 45 -> 56;
               case 46 -> 61;
               case 47 -> 5;
               case 48 -> 55;
               case 49 -> 43;
               case 50 -> 1;
               case 51 -> 17;
               case 52 -> 22;
               case 53 -> 35;
               case 54 -> 34;
               case 55 -> 27;
               case 56 -> 48;
               case 57 -> 33;
               case 58 -> 28;
               case 59 -> 30;
               case 60 -> 25;
               case 61 -> 32;
               case 62 -> 46;
               default -> 57;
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
      h[0] = ".i:B5\u0010.i-\u001e9\u001f4\"-\u00009\n3Sz_o";
      h[1] = void.class;
      i[1] = "java/lang/Void";
      h[2] = "#_8il~?E:5vj/Fq$rb)C+iwf<Aqý";
      h[3] = "-\u000b\u001bX\u000f3&\u0004\n\u0017r+5\u0003\u0003^";
      h[4] = "+\\s\u0002\u000bQ7Fq^\u0011E'E:O\u0015M!@`\u0002\u0018T-\u0000FY\nL!\\\\M\u001aO\u0005~]";
      h[5] = "`;XQY$k4I\u001e%=d4OR\u001b-";
      h[6] = ">\u001b\u0003\u001awJ\"\u0001\u0001Fm^2\u0002JWiV4\u0007\u0010\u001alR!\u0005Jȉ";
      h[7] = "`\f\u000f\"l&`\f\u0018~`)zG\u0018``<}6J90";
      h[8] = "K5.q*TK59-&[Q~93&NV\u000finw";
      h[9] = "W\u001e{\u0014v[K\u0004yHlO[\u00072YhG]\u0002h\u0014e^QB[VkLY\u0000o";
      h[10] = "\u0006\u001eGY\u00111\r\u0011V\u0016p?\u0006\u001aRL";
      h[11] = "X\u000b<\u001e\tZB\u001f\"yRGA\u00145\u0015`\u0010\u0000HkH7\u0013\u0001\u000e4\u0007\u000b\u0014RJ.y";
      h[12] = "\f\u001c}/W`K\u0002y)hɕ5\\-+\u0001j\u0004\u000bf*\u000f\u000b";
      h[13] = "\u0017V9L\u0007m\u0019U,[zeH\u0002'X-2\u0016R~4\u001ftG\b}D\u0005`Y";
      h[14] = "8\u0011F9B%lB\u0019!?.m|\u0017gE3{\u001a\u0019dP$";
      h[15] = "1W2?\"\u00193U-$CRa\t8:>Mgin71\u00116\u0015j;9C\nPi,%W6W:h?)";
      h[16] = "/\u001a\u00075o;|M\u0004*\u00018\u0013K\r%n/p\u0010\r+mQ.\u001d\u000f#\u007f2u\u001d\u0001 \u0001";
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
               var12 = n(730773572825989L, 0L);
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
               var23 = n(730773572825989L, 0L);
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
               var23 = n(730773572825989L, 0L);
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
         if (var8 != 'g' && var8 != 'D' && var8 != 'E' && var8 != 'U') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 204) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2B0262" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
