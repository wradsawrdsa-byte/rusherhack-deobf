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
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public enum Enum_B6BE1E {
   BOX,
   SHADER,
   CSGO,
   IMAGE;

   // $VF: synthetic field
   private static final Enum_B6BE1E[] ľ;
   private static final long a = C_D10D50.a(-1474482068669675822L, -6582070520418025686L, MethodHandles.lookup().lookupClass()).a(161657479678128L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 23868622430328L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "\u007f\nò/8<\u0083£\bUK\u0002\bÕ\u0093i2";
      int var7 = "\u007f\nò/8<\u0083£\bUK\u0002\bÕ\u0093i2".length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[2];
                     long var31 = 6614593396110444885L;
                     String var24 = ContextAction.$(var23);
                     int var32 = 3 ^ 3;
                     int var10005 = 1;
                     SHADER = new Enum_B6BE1E();
                     String var25 = var0[1];
                     long var33 = 6614753743044144277L;
                     String var26 = Timer.$(var25);
                     var10005 = 5 >> 2;
                     BOX = new Enum_B6BE1E();
                     String var27 = var0[0];
                     long var34 = 6614593396110444885L;
                     String var28 = ContextAction.$(var27);
                     boolean var37 = true;
                     CSGO = new Enum_B6BE1E();
                     String var29 = var0[3];
                     long var35 = 6614753743044144277L;
                     String var30 = Timer.$(var29);
                     var37 = true;
                     IMAGE = new Enum_B6BE1E();
                     long var15 = 6614329360084379052L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "0\u001cÝ!\u0016zÖZ\b\u0012\u0010ù\u009e^SîU";
                  var7 = "0\u001cÝ!\u0016zÖZ\b\u0012\u0010ù\u009e^SîU".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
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
               case 0 -> 8;
               case 1 -> 0;
               case 2 -> 38;
               case 3 -> 49;
               case 4 -> 50;
               case 5 -> 11;
               case 6 -> 41;
               case 7 -> 48;
               case 8 -> 53;
               case 9 -> 34;
               case 10 -> 18;
               case 11 -> 37;
               case 12 -> 13;
               case 13 -> 10;
               case 14 -> 57;
               case 15 -> 32;
               case 16 -> 39;
               case 17 -> 46;
               case 18 -> 5;
               case 19 -> 12;
               case 20 -> 1;
               case 21 -> 17;
               case 22 -> 15;
               case 23 -> 19;
               case 24 -> 54;
               case 25 -> 26;
               case 26 -> 31;
               case 27 -> 28;
               case 28 -> 44;
               case 29 -> 58;
               case 30 -> 52;
               case 31 -> 55;
               case 32 -> 2;
               case 33 -> 42;
               case 34 -> 23;
               case 35 -> 9;
               case 36 -> 3;
               case 37 -> 60;
               case 38 -> 51;
               case 39 -> 62;
               case 40 -> 56;
               case 41 -> 7;
               case 42 -> 29;
               case 43 -> 43;
               case 44 -> 24;
               case 45 -> 61;
               case 46 -> 27;
               case 47 -> 14;
               case 48 -> 36;
               case 49 -> 20;
               case 50 -> 35;
               case 51 -> 4;
               case 52 -> 47;
               case 53 -> 21;
               case 54 -> 22;
               case 55 -> 63;
               case 56 -> 16;
               case 57 -> 40;
               case 58 -> 25;
               case 59 -> 30;
               case 60 -> 6;
               case 61 -> 59;
               case 62 -> 33;
               default -> 45;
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
      b[0] = "\u0013b>0hy\u0018m/\u007f\u0003{\fn";
      b[1] = "0\u0004f)]\u0011;\u000bwf0\u0011;\u0016c";
      b[2] = "\u0014bl{PW\u001fm}4-O\fjt}";
      b[3] = "\u0019bI\u0012\u0001\r\u0005xKN\u001b\u0019\u0015{\u0000_\u001f\u0011\u0013~Z\u0012\u001a\u0015\u0006|\u0000հ";
      b[4] = "a8j\u001cHAH\u0001v\u0006J\u001dR\u0015f\u0005\u0001\fV\u001d`\u0000[AS\u0019u\u0002\u0001ԣ\u0001";
      b[5] = "\u0018QWt$!1hKn&}+|[mml/t]h7!*pHjmՃx";
      b[6] = "\u0019HLQVQ\u0005RN\rLE\u0015Q\u0005\u001cHM\u0013T_QET\u001f\u0014^\u0016\nS\u001fTO\u0010S\n\u0015UE\u000bA\\\u0002\u0014h\u0010JP\u0013B_>GP\u001fUE";
      b[7] = "\u0005lTq[P\u0019vV-AD\tu\u001d<FW\u000f0F+@I\u00190g6D@\u0018";
      b[8] = "2Z|(*(9UmgK&2^i=";
      b[9] = "T\u0005%_8`\u001e\u0013'X^\u0018+'\u0001+^c\u0005\u0005w\u0000g)\u0013\u0007p";
      b[10] = "~mF\u0017\u0003!4{D\u0010eS\u001fIj._s/?K\u0017\u0015e-8";
      b[11] = "[)I\u001e\u0018o\u0011?K\u0019~ȳa~\u001fC\u001e6\u0003~E^\u0003V";
      b[12] = "r\u0011\u0013\b\u00189x\u0005]o\u001ciu\u0005\u000f(\f\u0000(\u0011\u0012\u001f\\i}\u001a[\u0013b:(\u0016Y\u001d\u000brwG\u001eo\u0001i`\u001f\u0018V\u000b}.x";
      b[13] = "\u0014kRL3S^}PKUŜ.<\u0004\u00115\nL<^\f(";
      b[14] = "_J\u001e?\u0007\u0004\u0015\\\u001c8aw\"qu<\nV\\GLv\u001cT[";
      b[15] = "o\u007fk=oy-%sj\u001d)S/-h&w:gr9a\u0005i,z=ol!s+z\u001d";
      b[16] = "p\u0007oPh7:\u0011mW\u000eU\n%H$T\u000ep\u0007oPh7:\u0011mW";
      b[17] = "1wI0.S2*\u0019+J\u0015\f,A,qKed\u001e}696/\u0016y8P~pG>J";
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
               var12 = b(580915124165494L, 0L);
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
               var23 = b(580915124165494L, 0L);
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
               var23 = b(580915124165494L, 0L);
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
         if (var8 != 'd' && var8 != 197 && var8 != 221 && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'd') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_B6BE1E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
