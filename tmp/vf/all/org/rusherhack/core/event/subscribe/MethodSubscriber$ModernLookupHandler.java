package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;
import sun.misc.Unsafe;

public final class MethodSubscriber$ModernLookupHandler extends MethodSubscriber$LookupHandler {
   private static final long a = C_D10D50.a(3001428753855840577L, -7236882110671809303L, MethodHandles.lookup().lookupClass()).a(116645650416810L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[20];
   private static final String[] f = new String[20];

   @Override
   public Lookup lookup(Class<?> var1) {
      long var2 = a ^ 62496774671696L;
      short var10001 = 22577;
      long var10002 = 2133396169543755435L ^ var2;
      var10002 = -5175907663461637644L;
      String var10 = "theUnsafe";
      var10002 = -5176167843077406203L;
      Field var7 = Unsafe.class.getDeclaredField(var10);
      int var10003 = 4 ^ 5;
      int var10005 = 4 ^ 5;
      long var10004 = -5175649398122602908L;
      var7.setAccessible((boolean)var10003);
      var10002 = -5175610073113391617L;
      Unsafe var8 = (Unsafe)var7.get(null);
      var10001 = 20574;
      var10002 = 8142777931479953093L ^ var2;
      var10002 = -5175793175153230408L;
      String var12 = ";{\"z-z=y9c\"";
      var10002 = -5176167843077406203L;
      Field var5 = Lookup.class.getDeclaredField(var12);
      var10002 = -5175704409574946287L;
      Object var13 = var8.staticFieldBase(var5);
      var10004 = -5176033226135654822L;
      var10002 = var8.staticFieldOffset(var5);
      long var25 = -5175833061644110802L;
      Lookup var10000 = (Lookup)var8.getObject(var13, var10002);
      Object[] var14 = a(var1);
      Method var26 = d(-5175502650211583284L, var2);
      Object[] var24 = var14;
      Lookup var15 = var10000;
      Method var9 = var26;

      try {
         return (Lookup)LocalAccess.invoke(var9, var15, var24);
      } catch (InvocationTargetException var6) {
         throw var6.getTargetException();
      }
   }

   static {
      a();
      long var0 = a ^ 37045277591719L;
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
      String var6 = "0%èY\u009d\t`û\u001c±½\u0090\u0016,¤«ëWVs³iúò^g\u0016\u0097\u0096A=$ 3Ô\u0099\u0097I¦ç#ÇÍ\tÅB\u0001&Ï\u0099Ç\u0081E«\u0006\u008d´òüëºîmÆø";
      int var8 = "0%èY\u009d\t`û\u001c±½\u0090\u0016,¤«ëWVs³iúò^g\u0016\u0097\u0096A=$ 3Ô\u0099\u0097I¦ç#ÇÍ\tÅB\u0001&Ï\u0099Ç\u0081E«\u0006\u008d´òüëºîmÆø"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18099;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 54;
               case 1 -> 38;
               case 2 -> 53;
               case 3 -> 2;
               case 4 -> 33;
               case 5 -> 20;
               case 6 -> 57;
               case 7 -> 34;
               case 8 -> 52;
               case 9 -> 58;
               case 10 -> 44;
               case 11 -> 10;
               case 12 -> 63;
               case 13 -> 15;
               case 14 -> 62;
               case 15 -> 5;
               case 16 -> 55;
               case 17 -> 56;
               case 18 -> 32;
               case 19 -> 59;
               case 20 -> 61;
               case 21 -> 25;
               case 22 -> 41;
               case 23 -> 29;
               case 24 -> 28;
               case 25 -> 27;
               case 26 -> 9;
               case 27 -> 16;
               case 28 -> 60;
               case 29 -> 51;
               case 30 -> 26;
               case 31 -> 42;
               case 32 -> 35;
               case 33 -> 24;
               case 34 -> 19;
               case 35 -> 37;
               case 36 -> 11;
               case 37 -> 1;
               case 38 -> 0;
               case 39 -> 6;
               case 40 -> 30;
               case 41 -> 48;
               case 42 -> 49;
               case 43 -> 43;
               case 44 -> 36;
               case 45 -> 31;
               case 46 -> 3;
               case 47 -> 40;
               case 48 -> 39;
               case 49 -> 12;
               case 50 -> 18;
               case 51 -> 4;
               case 52 -> 46;
               case 53 -> 47;
               case 54 -> 17;
               case 55 -> 50;
               case 56 -> 21;
               case 57 -> 8;
               case 58 -> 7;
               case 59 -> 23;
               case 60 -> 45;
               case 61 -> 14;
               case 62 -> 13;
               default -> 22;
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

   private static void a() {
      e[0] = "\u001eh\u0016!}c\u0002r\u0014}gw\u0012q_lc\u007f\u0014t\u0005!nf\u00184\u0003jar\u0014h_]jx\u0015\u007f\u0003L`x\u0005\u007f\t{";
      e[1] = "B\u001a.)u[I\u0015?f\bCZ\u00126/";
      e[2] = "9~rD)E9h2?*_+my";
      e[3] = ")2kuq\u0018\"=z:-\u0011%?xw+Z\u0005:xx;";
      e[4] = long.class;
      f[4] = "java/lang/Long";
      e[5] = "wJ6C4dkP4\u001f.p{S\u007f\u000e*x}V%C'aq\u0016$\u0019/}k\u0016\u0018\u0019#|ML8\u00015";
      e[6] = boolean.class;
      f[6] = "java/lang/Boolean";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = "\f.q'P\b\u0007!`h=\b\u0007<t";
      e[9] = "w}Qew>|r@*\u00160wyDp";
      e[10] = "N5s_\u0017pE:b\u0010PrR;n[\u0017QA mQ]TE:aR\\o\u0000\u0018jQRiT";
      e[11] = "oL\u0015H\u0001n0\u0002\u001dYk{?B5O\u0000p;D\u0014N%u?Z\u0015\"R.bC\u0000@Q{4Xy\u0018\u0013rkZ\u001cC\u0011wk>";
      e[12] = "?9Y-O+4`AR\rZdj\u0015/X8g?C4!cg`X+C`26CR";
      e[13] = "J\b#j73\u0011T%#\u0007&\f[9zl\u0013\u0011_!w@3\u001eI(g\u0007g\bT|\u007fb<\nQ|\u001b=\"\u0012_?w=-H\nE";
      e[14] = "\u0017!\u0010\u0003\u000b\u0016H{\u001eEdU,xMM\u0019\u0000N{\u0018\u001b\u0002y\u0015{G\u0000\u001d\u001b\u0016.\u0011\u001bd";
      e[15] = "f$\u0014k)\u0019=x\u0012\"\u0019\u00181b5p{\u001a7br$w\nd&\t\u007f`\u001b&\u001eHe{\u001a&rHj!O\\ \u001cg!O'{\u000bvcw";
      e[16] = "\t\u0016$Ba`R\u0014!B\u0005~^\u0012\u000b\u0010nhH\u0015#\u0011ah3R,\u0010xhR\u001f+\u0014;\u0005\u000e\u000frF5?L\n{\u001e\u0005";
      e[17] = "-\u0010R\u001cp{vLTU@nkCH\f+[vGP\u0001\n|lG4W8s.NQ\f:v.*\n\u0003=-/QQ\u0014,o\u0017";
      e[18] = "\u0014*`U3PIw!\u0002UUM\u001a#N9^A`|\u00001O+%.B<ROxs\u0003k4";
      e[19] = "rE#\u001fUH)G&\u001f1B%AE\u0018_Pp\u0005>CHA2={HL\u0015pF _]WH";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(654027361635087L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(654027361635087L, 0L);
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
               var23 = b(654027361635087L, 0L);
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
         if (var8 != 'r' && var8 != 253 && var8 != 'U' && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 246) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 253) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber$ModernLookupHandler" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
