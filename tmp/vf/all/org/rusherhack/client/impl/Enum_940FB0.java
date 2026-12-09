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
import net.minecraft.class_1934;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_940FB0 {
   CREATIVE,
   SURVIVAL,
   SPECTATOR,
   ADVENTURE;

   public final class_1934 gameType;
   private static final long a = C_D10D50.a(-1108587372370026687L, -6298516194920518566L, MethodHandles.lookup().lookupClass()).a(118092125721175L);
   private static final Object[] b = new Object[23];
   private static final String[] c = new String[23];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 64727492400128L;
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
      String var5 = "ÆgÊ\u0088Çôf+u°m]'\u008a\u0091\u0011\u0010´Ò¢iÜ\u0098\u008aÖ1\u00927¢þ\u0015.¯";
      int var7 = "ÆgÊ\u0088Çôf+u°m]'\u008a\u0091\u0011\u0010´Ò¢iÜ\u0098\u008aÖ1\u00927¢þ\u0015.¯".length();
      char var4 = 16;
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
                     String var23 = var0[0];
                     long var31 = 1544985810427471983L;
                     String var24 = Version.$(var23);
                     int var32 = 3 & 4;
                     int var10005 = 1;
                     long var10004 = 1546924816960486593L;
                     SURVIVAL = new Enum_940FB0(class_1934.field_9215);
                     String var25 = var0[3];
                     long var33 = 1545277952930106164L;
                     String var26 = Timer.$(var25);
                     int var34 = 5 >> 2;
                     var10005 = 5 >> 2;
                     var10004 = 1546904668349415506L;
                     CREATIVE = new Enum_940FB0(class_1934.field_9220);
                     String var27 = var0[2];
                     long var35 = 1544985810427471983L;
                     String var28 = Version.$(var27);
                     boolean var41 = true;
                     var10004 = 1545093679848993626L;
                     SPECTATOR = new Enum_940FB0(class_1934.field_9219);
                     String var29 = var0[1];
                     long var36 = 1545277952930106164L;
                     String var30 = Timer.$(var29);
                     var41 = true;
                     var10004 = 1544798545952113550L;
                     ADVENTURE = new Enum_940FB0(class_1934.field_9216);
                     long var15 = 1546810689879759019L;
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

                  var5 = ".\u00adí2F\u000b¾\r\u000eñÛ«f\u0014ü\u0091\u0010)\u0081mã\u0081\u0083«ôÒ\t\u0083T²LÁG";
                  var7 = ".\u00adí2F\u000b¾\r\u000eñÛ«f\u0014ü\u0091\u0010)\u0081mã\u0081\u0083«ôÒ\t\u0083T²LÁG".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   private Enum_940FB0(class_1934 var3) {
      this.gameType = var3;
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
               case 0 -> 25;
               case 1 -> 21;
               case 2 -> 10;
               case 3 -> 40;
               case 4 -> 49;
               case 5 -> 39;
               case 6 -> 15;
               case 7 -> 29;
               case 8 -> 27;
               case 9 -> 11;
               case 10 -> 16;
               case 11 -> 34;
               case 12 -> 63;
               case 13 -> 31;
               case 14 -> 55;
               case 15 -> 38;
               case 16 -> 52;
               case 17 -> 37;
               case 18 -> 43;
               case 19 -> 54;
               case 20 -> 19;
               case 21 -> 6;
               case 22 -> 33;
               case 23 -> 50;
               case 24 -> 28;
               case 25 -> 30;
               case 26 -> 61;
               case 27 -> 22;
               case 28 -> 45;
               case 29 -> 42;
               case 30 -> 14;
               case 31 -> 13;
               case 32 -> 2;
               case 33 -> 53;
               case 34 -> 5;
               case 35 -> 60;
               case 36 -> 32;
               case 37 -> 7;
               case 38 -> 41;
               case 39 -> 24;
               case 40 -> 8;
               case 41 -> 23;
               case 42 -> 35;
               case 43 -> 62;
               case 44 -> 36;
               case 45 -> 0;
               case 46 -> 9;
               case 47 -> 20;
               case 48 -> 1;
               case 49 -> 58;
               case 50 -> 48;
               case 51 -> 59;
               case 52 -> 46;
               case 53 -> 18;
               case 54 -> 56;
               case 55 -> 57;
               case 56 -> 51;
               case 57 -> 17;
               case 58 -> 4;
               case 59 -> 12;
               case 60 -> 44;
               case 61 -> 47;
               case 62 -> 3;
               default -> 26;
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
      b[0] = "^y\"srwUv3<\u0019uAu";
      b[1] = "r\u00055K#&y\n$\u0004N&y\u00170";
      b[2] = "\u0014\u0005\u0005e N\u001f\n\u0014*]V\f\r\u001dc";
      b[3] = "\u0003l\f#v-\u001fv\u000e\u007fl9\u000fuEnh1\tp\u001f#m5\u001crEʝ";
      b[4] = "-uu[p2\u0004LiArn\u001eXyB9\u007f\u001aP\u007fGc2\u001fTjE9ʌM";
      b[5] = "2\u001b;\b\u001ea\u001b\"'\u0012\u001c=\u000167\u0011W,\u0005>1\u0014\ra\u0000:$\u0016W˟R";
      b[6] = "4\u0000lY`\u00194\u0000{\u0005l\u0016.K{\u001bl\u0003):)N>D";
      b[7] = "86\u001fN\u0011G$,\u001d\u0012\u000bS4/V\u0003\f@2j\r\u0014\n^$j.\u0005\u0011A>+\u0016";
      b[8] = "AKJ{\u001bM]QH'\u0001YMR\u00036\u0006JK\u0017X!\u0000T]\u0017y<\u0004]\\";
      b[9] = "]\u000b\\Z>aV\u0004M\u0015_o]\u000fIO";
      b[10] = "9>\u001dvdan:\ne\u000fKO^9HS_YMt41k{k\u0017c5|h";
      b[11] = "\u001a)O}~\u0007M-Xn\u0015?xZmY\\8gM&?+\rX|Eh/\u001aK";
      b[12] = "8\b^+r>o\fI8\u0019Ӏ\u0002\n\u000bk\"&?\u0007Whi]";
      b[13] = "\u0002.r\u001b*=U*e\bA\u0015b]R?\u0000\u0000u\u0010!](&SsvY?5";
      b[14] = "\u001b={\u000b}BX.$X\u001d\u0011F*&WJN\u001d~\u007f;!\u0005\u001ew\"\u0006b\u0016A$";
      b[15] = "^R+H\u0019X\u001dAt\u001by\u000b\u0003Ev\u0014.TX\u0012*xE\u001f[\u0018rE\u0006\f\u0004K";
      b[16] = "!\u0001#.\u0019xv\u00054=rЉ\u001b\u0003vnI`&\u000e*m\u0002";
      b[17] = "\u000b['\rrRHHx^\u0012\u0001VLzQE^\r\u0018 =.\u0015\u000e\u0011~\u0000m\u0006QB";
      b[18] = "T:\u0004G[;X=PD6{i?B\u001bQ7WmG\u0018RWP}\u0007BVi\u0002x\u0004A6";
      b[19] = "+\u000f=\u0006n?|\u000b*\u0015\u0005\u0007Lk\n?[\u0015U1n@l$zR9D{7";
      b[20] = "*/\u000e$B9i<Qw\"jw8Sxu5,l\u0006\u0014\u001e~/eW)]mp6";
      b[21] = " \u000f)\u000e:uw\u0001(w/z+\u001cz0?\u0013vZr\r2o,\u001cl\u0010Q*4_p\u0017ox1\\sw>}q\u0018|\u0011ispa";
      b[22] = "+=\u007f~ex{(v!\u000f/\u0016`t\"hc(2q!k\u0003/\"1{o=}'2x\u000f";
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
               var12 = b(653487187923360L, 0L);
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
               var23 = b(653487187923360L, 0L);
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
               var23 = b(653487187923360L, 0L);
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
         if (var8 != 'o' && var8 != 243 && var8 != 199 && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_940FB0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
