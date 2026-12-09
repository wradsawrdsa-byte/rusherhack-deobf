package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_1792;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class C_03E77E extends ʀ<C_745ACA> {
   private static final long c = C_D10D50.a(-3658198229759242292L, 8750655286128562908L, MethodHandles.lookup().lookupClass()).a(122002136343948L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[26];
   private static final String[] r = new String[26];

   public C_745ACA к(JsonElement var1) {
      long var2 = c ^ 82126010115012L;
      JsonObject var5 = e<"º">(var1, 1521478465261335826L, var2);
      class_1792 var4 = (class_1792)e<"º">(
         (class_6883)e<"º">(
            e<"º">(
               e<"i">(1522121988171615687L, var2),
               e<"w">(
                  e<"º">(
                     e<"º">(var5, e<"w">(d<"p">(15653, 4541813303334327723L ^ var2), 1522058307285319810L, var2), 1521379279788700365L, var2),
                     1520226454917939427L,
                     var2
                  ),
                  1521765574543771739L,
                  var2
               ),
               1522155811817026063L,
               var2
            ),
            1521968129138795310L,
            var2
         ),
         1520154766351637921L,
         var2
      );
      int var6 = e<"º">(
         e<"º">(var5, e<"w">(d<"p">(9388, 2254894134034615331L ^ var2), 1521886525611344671L, var2), 1521379279788700365L, var2), 1521710590150615660L, var2
      );
      return new C_745ACA(var4, var6);
   }

   public C_03E77E() {
      long var1 = c ^ 102987905788583L;
      super(StringCapture.$(d<"p">(21684, 6708616393596908891L ^ var1)), WindowContentHandlerBase.$(d<"p">(18665, 5349932444549097735L ^ var1)));
   }

   static {
      d();
      long var0 = c ^ 79401893711902L;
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
      String var6 = "¹GÃ\u00907\u0088\u0088Ñ\u0094RÃÍì\u001ct»\u0010Y°ö¯~¯½³^µ@lvalÍ";
      int var8 = "¹GÃ\u00907\u0088\u0088Ñ\u0094RÃÍì\u001ct»\u0010Y°ö¯~¯½³^µ@lvalÍ".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[4];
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

                  var6 = "OÈ?þé\u009a\u0007dAµ!\u0011{#&{\u0010«,!F;\u0085\u007f¡9ÞßP[u\u001d\u0015";
                  var8 = "OÈ?þé\u009a\u0007dAµ!\u0011{#&{\u0010«,!F;\u0085\u007f¡9ÞßP[u\u001d\u0015".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String d(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32148;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_03E77E", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_03E77E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 63;
               case 1 -> 38;
               case 2 -> 58;
               case 3 -> 56;
               case 4 -> 39;
               case 5 -> 9;
               case 6 -> 25;
               case 7 -> 12;
               case 8 -> 16;
               case 9 -> 33;
               case 10 -> 50;
               case 11 -> 55;
               case 12 -> 1;
               case 13 -> 7;
               case 14 -> 28;
               case 15 -> 31;
               case 16 -> 4;
               case 17 -> 51;
               case 18 -> 61;
               case 19 -> 14;
               case 20 -> 62;
               case 21 -> 10;
               case 22 -> 20;
               case 23 -> 53;
               case 24 -> 43;
               case 25 -> 18;
               case 26 -> 29;
               case 27 -> 60;
               case 28 -> 19;
               case 29 -> 35;
               case 30 -> 6;
               case 31 -> 24;
               case 32 -> 22;
               case 33 -> 52;
               case 34 -> 5;
               case 35 -> 37;
               case 36 -> 54;
               case 37 -> 42;
               case 38 -> 17;
               case 39 -> 15;
               case 40 -> 21;
               case 41 -> 3;
               case 42 -> 30;
               case 43 -> 40;
               case 44 -> 11;
               case 45 -> 59;
               case 46 -> 36;
               case 47 -> 23;
               case 48 -> 8;
               case 49 -> 47;
               case 50 -> 45;
               case 51 -> 49;
               case 52 -> 46;
               case 53 -> 26;
               case 54 -> 57;
               case 55 -> 0;
               case 56 -> 2;
               case 57 -> 32;
               case 58 -> 41;
               case 59 -> 27;
               case 60 -> 48;
               case 61 -> 34;
               case 62 -> 44;
               default -> 13;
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

   private static void d() {
      q[0] = "!\u000bR\u0001R:-\u0003SJ\u001b21\u000bQ\u0001\u007f&-\nzCP8'\nK";
      q[1] = "\u0018}\u0002]\u0003\\\u0013r\u0013\u0012~D\u0000u\u001a[";
      q[2] = "#1\u0019~\u0012W#1\u000e\"\u001eX9z\u000e<\u001eM>\u000bZiM\f";
      q[3] = "\u0003{QZc\r\u0003{F\u0006o\u0002\u00190F\u0018o\u0017\u001eA\u0017M8T";
      q[4] = "k\u0014#\u0000|Nu\u001c9O\u001dKu\u001c:\u000f3W";
      q[5] = int.class;
      r[5] = "java/lang/Integer";
      q[6] = "Q,\u007f\u0007AZ]$~L\bRA,|\u0007lF]-]KLPQ7";
      q[7] = "t|F\u00023\u001dt|Q^?\u0012n7Q@?\u0007iF\u0004\u0014fD>z^M-\u0007E/\n\u0014m";
      q[8] = "s5jx-\u001bx:{7L\u0015s1\u007fm";
      q[9] = "g\u0003%\u000b3c{\u0019'W)wk\u001alF.dm_!J,{i\u001f&\u000b do\u0004/@/b&\"6W(xo2#U5cz\u0014";
      q[10] = "6c('\u0003^6c?{\u000fQ,(?e\u000fD+Yk0\\\u0004";
      q[11] = "!\u0017>\u0018va=\r<Dlu-\u000ewUh}+\u000b-\u0018ed'K,_*c'\u000b=Ys:\u0019\f7Rkc\r\n7Baz:-8X`x+\u0017\u001bWwq";
      q[12] = "A\u0006hB\u0014\u0002]\u001cj\u001e\u000e\u0016M\u001f!\u000f\n\u001eK\u001a{B\u000f\u001a^\u0018!ǘ";
      q[13] = "7@!\u001foP+Z#CuD;YhRqL=\\2\u001ftH(^h]";
      q[14] = "P}*J;IW,9G\nH\n%/ 1\u001f\\@j\u000eiZ\u0011;9\u000buNm";
      q[15] = ":\u000bQ\u001b\u001d\u0000h\u0016V$L\u001d*\"A\u007f_\n7\rU$\u001aL.\u0019\u0006\u0014\u001f\tj\u0017:";
      q[16] = "\u0016@k\u001fO\u0007RB|F=\u0019@\u0003\u0019FD\u0015T\u0003b\u0015A\t@\u007f";
      q[17] = "Q[\u0018=\u0005\u0003PY\u0001\u007f~@o\u0005Fu\fP_\u0000\u00031\u0002lV\u0000\u0002\u007fB\\SEFq~";
      q[18] = "zE\u001d\u007f\u00133%Y_t(-$K\u0003b\u007f\u007f|\u001fX>(z>Y\t`H3|\u0018\u001f";
      q[19] = "{m\u0014\u0003D\u00002/U\u0015*\u0005/j\u000b\nF7{.QW\u0011`xvS\u001dM\u001c|)T\n*[}d\u000f\u001f[\u001f\u007fsVm";
      q[20] = "27)|\u0019@`*.CH]\"\u001e9\u0002AL^l$%@B32'\"K0";
      q[21] = "y]D\u001c_B}\u0002C\u000b8[.A\u001c\u000bTiz\u0007LV\t>z\u0001\u0004\u001e\u0004\u000e\u007fD@\u00108\u0004#\u0005\f\u000bD\u0000|\u0002\u001bl";
      q[22] = "b\u0005\r.aI5\f\u000b2[цR\u0005\u0012=dJ\"W\u000f:[E2\u000eN90\n<\f\nV";
      q[23] = "$Q7{\u001btuH**\"&\u001b\u0016dhP6+\u0013!,^\n\"\u0013 b\u001e:'Vdl\"";
      q[24] = "\u0013(P+zwLz\n&@(B8ny|?]x^|9{SD\u0002 +x\u00114P=,G";
      q[25] = "W\u0013\u0015B43\u0005\u000e\u0012}e.G:\u0005?q$]4\u0014\u001fg(GsB\u00114(\u0001C\u001dCn%;";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(582774321845534L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(582774321845534L, 0L);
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
               var23 = n(582774321845534L, 0L);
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
         if (var8 != 250 && var8 != 'c' && var8 != 'i' && var8 != 'e') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_03E77E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
