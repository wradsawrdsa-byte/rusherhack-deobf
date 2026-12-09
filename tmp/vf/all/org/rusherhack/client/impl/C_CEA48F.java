package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_CEA48F extends Logger {
   public static final SimpleDateFormat ӑ;
   private static final long a = C_D10D50.a(4070888799047316696L, -7195009879236847000L, MethodHandles.lookup().lookupClass()).a(22474992968502L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] o = new Object[17];
   private static final String[] r = new String[17];

   public C_CEA48F() {
      long var1 = a ^ 36313596862518L;
      short var10002 = 15742;
      long var10003 = 5974117681901417300L ^ var1;
      super("PacketLogger");
      long var10001 = -5014503240126455652L;
      List var10000 = super.outputs;
      long var10004 = -5014580050217193289L;
      long var10005 = -5014399139562013278L;
      Path var5 = C_D4316F.ˠ.toPath();
      short var7 = 31355;
      long var10006 = 5192681845240525904L ^ var1;
      var10006 = -5014310653565488837L;
      String var8 = "logs";
      var10006 = -5013065508677271219L;
      Path var6 = var5.resolve(var8);
      short var9 = 28462;
      var10006 = 4737604524815081735L ^ var1;
      var10006 = -5014237791889412060L;
      var10006 = -5013065508677271219L;
      C_A36F44 var3 = new C_A36F44(this, var6.resolve("packetlogger"));
      long var4 = -5014470944749828238L;
      var10000.add(var3);
   }

   static {
      long var9 = a ^ 120923063520740L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "N$\n\u0094\u0089DËÁøZ¡ck¬OZ¥Ð\u009e\u0088BetZ\u0080á±ì²åå; îÃ\u009d§Ì×zùH¸U¯\u0094/yqc Z\u009bvè\u008d\u0096\u0096×O<Î\u0081cå";
      int var6 = "N$\n\u0094\u0089DËÁøZ¡ck¬OZ¥Ð\u009e\u0088BetZ\u0080á±ì²åå; îÃ\u009d§Ì×zùH¸U¯\u0094/yqc Z\u009bvè\u008d\u0096\u0096×O<Î\u0081cå".length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     j = var7;
                     k = new String[4];
                     short var22 = 1402;
                     long var23 = 6738479453986989696L ^ var9;
                     long var24 = 1710202356746951913L;
                     ӑ = new SimpleDateFormat("a9\u0013\u001cDKZ\u0002\u0007\"z\"");
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = " ©Õ}ã\u0098IàÐ\u009e´0)\u008ad\u0015 É\b\u009b\u0093\u0082ïC\u0013ÚÆ©óÃÑà\u0096ëE\u000b\u008d\u0087}\u0092ô#6{ú\u008ep*\u0015";
                  var6 = " ©Õ}ã\u0098IàÐ\u009e´0)\u008ad\u0015 É\b\u009b\u0093\u0082ïC\u0013ÚÆ©óÃÑà\u0096ëE\u000b\u008d\u0087}\u0092ô#6{ú\u008ep*\u0015"
                     .length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static String c(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13379;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_CEA48F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_CEA48F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 4;
               case 2 -> 12;
               case 3 -> 55;
               case 4 -> 20;
               case 5 -> 19;
               case 6 -> 40;
               case 7 -> 63;
               case 8 -> 50;
               case 9 -> 37;
               case 10 -> 47;
               case 11 -> 28;
               case 12 -> 26;
               case 13 -> 57;
               case 14 -> 46;
               case 15 -> 0;
               case 16 -> 17;
               case 17 -> 44;
               case 18 -> 54;
               case 19 -> 62;
               case 20 -> 29;
               case 21 -> 22;
               case 22 -> 8;
               case 23 -> 15;
               case 24 -> 56;
               case 25 -> 14;
               case 26 -> 52;
               case 27 -> 18;
               case 28 -> 5;
               case 29 -> 2;
               case 30 -> 23;
               case 31 -> 36;
               case 32 -> 16;
               case 33 -> 60;
               case 34 -> 39;
               case 35 -> 31;
               case 36 -> 59;
               case 37 -> 9;
               case 38 -> 33;
               case 39 -> 58;
               case 40 -> 35;
               case 41 -> 32;
               case 42 -> 1;
               case 43 -> 21;
               case 44 -> 13;
               case 45 -> 6;
               case 46 -> 51;
               case 47 -> 43;
               case 48 -> 61;
               case 49 -> 30;
               case 50 -> 48;
               case 51 -> 45;
               case 52 -> 25;
               case 53 -> 49;
               case 54 -> 42;
               case 55 -> 27;
               case 56 -> 34;
               case 57 -> 24;
               case 58 -> 3;
               case 59 -> 53;
               case 60 -> 7;
               case 61 -> 38;
               case 62 -> 10;
               default -> 41;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      o[0] = ";\u0012\u0005u.\u0000'\b\u0007)4\u00147\u000bL80\u001c1\u000e\u0016u=\u0005=N\u00172r\u0002=\u000e\u00064+[7\u000f\f/9\r N!42\u00011\u0018\u0016\u001a?\u0001=\u000f\f";
      o[1] = "8gINkP3hX\u0001\u0016H oQH";
      o[2] = "*\u0002!\u0011fo4\n;^\u0004s3\u0017";
      o[3] = "gL'Qt$lC6\u001e\u0015*gH2D";
      o[4] = boolean.class;
      r[4] = "java/lang/Boolean";
      o[5] = "\u0005-<4]\u0004\u0000b\f<\u001f\b";
      o[6] = "hr#\u0017^Yk|{\u0010\u0019[g=\u0005\u0017\u0004_";
      o[7] = "{EOJ-Ng_M\u00167Zw\\\u0006\u00073RqY\\J>K}\u0019]\u00106Wg\u0019a\n/N`u]\r3_qE";
      o[8] = "9z\u0010q#V%`\u0012-9B5cY<=J3f\u0003qЎ";
      o[9] = "Dt<P3)Xn>\f)=Hmu\u001d..N(7\u0011&;Bh<P\r3La>\f";
      o[10] = "rF'V\u0004\\.\u0018<\tz˚O\u001b)\u0011\b\n5EhQ\u001c";
      o[11] = "\u000f\u0010_\u0019\u007f)\u0001\u0001\u000e\u0019\u00151L\f\u001d\u0015i-1I\b\u0016x'T\n\u0017\u0015/";
      o[12] = "8s[b\u000fy{lX5~umr%5\u0018e<`^6\u0006dx\u001e\u001ec\u001cfo&O\u007f\u0004s\u0001";
      o[13] = "|\u007f\u0005\u000eSn\">E\u001akh W\u0012\u0000\u000b\u0014{0\t\u0011\bvzp\u0015\u001ak";
      o[14] = "(of\u0015}:%5}/)@p7{L<.+lkH\u0005yplz\u0016k\"+|~/";
      o[15] = "lw\u000b>\u0010A.'\u0003-b\u0000Q/K$\u0001\u0015?t\u00104\u0005,h/\u0010%[B3t\u0000!b";
      o[16] = "\u000eq\u000fU\u0000v\u000f1\u0013^cn_5\u001a\\\u001dy2wDZ\u0000-\\,\u001fJ\u0004\u0014\u000eq\u000fU\u0000v\u000f1\u0013^c";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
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
               var12 = f(270055714947182L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(270055714947182L, 0L);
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
                     o[var4] = var19;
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
               var23 = f(270055714947182L, 0L);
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
         if (var8 != 'z' && var8 != 235 && var8 != 231 && var8 != 'D') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_CEA48F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
