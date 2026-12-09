package org.rusherhack.client.impl;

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
import org.rusherhack.client.C_50E836;
import org.rusherhack.local.LocalAccess;

public enum Enum_D87E9F {
   KMH,
   BPS,
   BOTH;

   // $VF: synthetic field
   private static final Enum_D87E9F[] ϭ;
   private static final long a = C_D10D50.a(5161746924048864765L, -1112192440799052556L, MethodHandles.lookup().lookupClass()).a(91952643197380L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 82438085544735L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "Î\u009f\u0003Ý¼LÄ\u0015\bñðJ\u0093:ç¡²\bwþæ\u0004h\u0087\u000e\n";
      int var7 = "Î\u009f\u0003Ý¼LÄ\u0015\bñðJ\u0093:ç¡²\bwþæ\u0004h\u0087\u000e\n".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = -8523945643829143642L;
            String var17 = C_A4B63F.U(var16);
            int var23 = 3 ^ 3;
            int var10005 = 1;
            BPS = new Enum_D87E9F();
            String var18 = var0[2];
            long var24 = -8524449976305382920L;
            String var19 = C_50E836.ˤ(var18);
            var10005 = 4 ^ 5;
            KMH = new Enum_D87E9F();
            String var20 = var0[1];
            long var25 = -8523945643829143642L;
            String var21 = C_A4B63F.U(var20);
            boolean var27 = true;
            BOTH = new Enum_D87E9F();
            long var12 = -8524033840229969278L;
            return;
         }

         var4 = var5.charAt(var3);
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
               case 0 -> 19;
               case 1 -> 30;
               case 2 -> 52;
               case 3 -> 27;
               case 4 -> 2;
               case 5 -> 23;
               case 6 -> 12;
               case 7 -> 43;
               case 8 -> 25;
               case 9 -> 41;
               case 10 -> 49;
               case 11 -> 5;
               case 12 -> 0;
               case 13 -> 44;
               case 14 -> 39;
               case 15 -> 35;
               case 16 -> 22;
               case 17 -> 31;
               case 18 -> 15;
               case 19 -> 58;
               case 20 -> 8;
               case 21 -> 18;
               case 22 -> 6;
               case 23 -> 59;
               case 24 -> 28;
               case 25 -> 7;
               case 26 -> 1;
               case 27 -> 20;
               case 28 -> 3;
               case 29 -> 13;
               case 30 -> 24;
               case 31 -> 45;
               case 32 -> 11;
               case 33 -> 46;
               case 34 -> 14;
               case 35 -> 55;
               case 36 -> 21;
               case 37 -> 33;
               case 38 -> 63;
               case 39 -> 50;
               case 40 -> 26;
               case 41 -> 62;
               case 42 -> 29;
               case 43 -> 37;
               case 44 -> 32;
               case 45 -> 60;
               case 46 -> 51;
               case 47 -> 10;
               case 48 -> 17;
               case 49 -> 61;
               case 50 -> 34;
               case 51 -> 56;
               case 52 -> 16;
               case 53 -> 42;
               case 54 -> 36;
               case 55 -> 57;
               case 56 -> 40;
               case 57 -> 53;
               case 58 -> 9;
               case 59 -> 47;
               case 60 -> 54;
               case 61 -> 4;
               case 62 -> 48;
               default -> 38;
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
      b[0] = "4\u0002Er\u007f\u001d(\u0018G.e\t8\u001b\f?a\u0001>\u001eVrd\u0005+\u001c\fѦ";
      b[1] = "\u0013\u001a\u0015qB\n:#\tk@V 7\u0019h\u000bG$?\u001fmQ\n!;\no\u000bОs";
      b[2] = "\u0016\u0017'\u0005\u007f>\u001d\u00186J\u0014<\t\u001b";
      b[3] = "b>\rO\u007f\u0006i1\u001c\u0000\u0012\u0006i,\b";
      b[4] = "2U+[\u001a\u001b9Z:\u0014g\u0003*]3]";
      b[5] = "\"n\u001f\u001a\nk\u000bW\u0003\u0000\b7\u0011C\u0013\u0003C&\u0015K\u0015\u0006\u0019k\u0010O\u0000\u0004CѿB";
      b[6] = "eJ{\u0010\u0005ayPyL\u001fuiS2]\u001b}oVh\u0010\u001eyzT2Η";
      b[7] = ";g\u0006 6&'}\u0004|,27~Om(:1{\u0015 \u0380";
      b[8] = "\u000b|,\u0017|\u0000\u0000s=X\u001d\u000e\u000bx9\u0002";
      b[9] = "S'o\"\u0018@\f&6]\u0380x\u0006<{&^CCcv6";
      b[10] = "Y:\u0013yW\f\u0006;J\u0006`llC\u0019\u007fNKJ{F~\u0017";
      b[11] = "\u0013\u0011+X5\u0000L\u0010r'\u0002\u007f!(OI1\\\u0002\u0015w\u00160\u0005";
      b[12] = "Z@u:\tu\u001fZ 3sb\n_m14rc\u0001}>\u0018lX@~9\t\u001cX\u0001{;\rcZ_w>s%\u0018^v&\u001a`\u0002\u000b\u007f\\";
      b[13] = "Xii=\u0006-\u0007h0B8Pv\u0010c;\u001fjK(<:F";
      b[14] = "~5)Ci+!4p<Ɔ\u0013+.=G/(nq0W\u0014";
      b[15] = "CFM`vjDM\b1\u000e\u000e\u007f\u0004\fji-\u0000\u0006RflSD\u0005]fp,F[Qc\u000e";
      b[16] = "T=Q\u0002%HW6\b\u0003UˈhtV\u00182Z\u0017v\b\u00147$Su\u0007\u0014+[Q+\u000b\u0011U";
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
               var12 = b(602894766701973L, 0L);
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
               var23 = b(602894766701973L, 0L);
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
               var23 = b(602894766701973L, 0L);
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
         if (var8 != 'n' && var8 != 196 && var8 != 206 && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_D87E9F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
