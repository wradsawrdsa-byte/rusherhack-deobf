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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_B10162 {
   FILL,
   STEAL,
   OFF,
   DROP;

   // $VF: synthetic field
   private static final Enum_B10162[] Ǉ;
   private static final long a = C_D10D50.a(-7353657520573740947L, -4458415923676609917L, MethodHandles.lookup().lookupClass()).a(61837352619424L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 43797988429641L;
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
      String var5 = "\u0080\u009bâ\u008aW\u009aºÄ\bH¤ ¼\u0096÷\u000b5";
      int var7 = "\u0080\u009bâ\u008aW\u009aºÄ\bH¤ ¼\u0096÷\u000b5".length();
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
                     String var23 = var0[1];
                     long var31 = 3950928880586481817L;
                     String var24 = Version.$(var23);
                     int var32 = 5 >> 3;
                     int var10005 = 1;
                     STEAL = new Enum_B10162();
                     String var25 = var0[3];
                     long var33 = 3950529266137250108L;
                     String var26 = Scrollbar.$(var25);
                     var10005 = 3 >> 1;
                     FILL = new Enum_B10162();
                     String var27 = var0[2];
                     long var34 = 3950928880586481817L;
                     String var28 = Version.$(var27);
                     boolean var37 = true;
                     DROP = new Enum_B10162();
                     String var29 = var0[0];
                     long var35 = 3950529266137250108L;
                     String var30 = Scrollbar.$(var29);
                     var37 = true;
                     OFF = new Enum_B10162();
                     long var15 = 3951258220020866652L;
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

                  var5 = "\u0085ï\u008d6\u0003\u0015\u0007±\bÌ\u008e6cÆ\u008b1<";
                  var7 = "\u0085ï\u008d6\u0003\u0015\u0007±\bÌ\u008e6cÆ\u008b1<".length();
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
               case 0 -> 39;
               case 1 -> 52;
               case 2 -> 10;
               case 3 -> 50;
               case 4 -> 37;
               case 5 -> 22;
               case 6 -> 34;
               case 7 -> 55;
               case 8 -> 47;
               case 9 -> 5;
               case 10 -> 7;
               case 11 -> 28;
               case 12 -> 44;
               case 13 -> 58;
               case 14 -> 46;
               case 15 -> 36;
               case 16 -> 9;
               case 17 -> 11;
               case 18 -> 6;
               case 19 -> 23;
               case 20 -> 4;
               case 21 -> 24;
               case 22 -> 48;
               case 23 -> 27;
               case 24 -> 30;
               case 25 -> 1;
               case 26 -> 40;
               case 27 -> 59;
               case 28 -> 0;
               case 29 -> 14;
               case 30 -> 19;
               case 31 -> 62;
               case 32 -> 45;
               case 33 -> 63;
               case 34 -> 17;
               case 35 -> 2;
               case 36 -> 33;
               case 37 -> 41;
               case 38 -> 38;
               case 39 -> 49;
               case 40 -> 31;
               case 41 -> 29;
               case 42 -> 32;
               case 43 -> 43;
               case 44 -> 20;
               case 45 -> 56;
               case 46 -> 3;
               case 47 -> 57;
               case 48 -> 42;
               case 49 -> 25;
               case 50 -> 18;
               case 51 -> 61;
               case 52 -> 21;
               case 53 -> 35;
               case 54 -> 53;
               case 55 -> 51;
               case 56 -> 54;
               case 57 -> 26;
               case 58 -> 15;
               case 59 -> 12;
               case 60 -> 16;
               case 61 -> 13;
               case 62 -> 60;
               default -> 8;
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
      b[0] = "ax\u0005](X}b\u0007\u00012LmaL\u00106Dkd\u0016]3@~fLɟ";
      b[1] = "O\u0004]\u000e_\u0015S\u001e_RE\u0001C\u001d\u0014CB\u0012EXOTD\fSXlE_\u0013I\u0019T";
      b[2] = "\"\u0003F-\u0002\u0017)\fWb\u007f\u000f:\u000b^+";
      b[3] = "%\u000fU`\u0006p\f6Iz\u0004,\u0016\"YyO=\u0012*_|\u0015p\u0017.J~OɲE";
      b[4] = "A;}+1&]!\u007fw+2M\"4f/:K'n+\"#Ggoq*?]gug)6M=i+\u00100\\&vi!2\\";
      b[5] = "TEfhD]_Jw'/_KI";
      b[6] = "9Br\"nJ2Mcm\u0003J2Pw";
      b[7] = "\u0011\u0015F#E\u00138,Z9GO\"8J:\f^&0L?V\u0013#4Y=\fȑq";
      b[8] = "(nE?:b#aTp[l(jP*";
      b[9] = "$$\u0019\u00053r|1\u0013h\u0003B\u000b\u0003fh:p}'I\u0004bew";
      b[10] = "a\u001f?\u001aq(9\n5wӧD>\u0010v\u0007x5m\u001ce\u000b\u001a";
      b[11] = "+::\u0015fYs/0xAo\u000e\f\u0001\u001ac\u000e$?mBv\u0004";
      b[12] = "/\u0011\u000er]-w\u0004\u0004\u001fq\u000f\u0003\u007fWq\r,&\u0013\u000fd\u0007";
      b[13] = "H\u001d%P5!I] \u0016V/\u001a\t;\u0007\u0011?sQ?P58\u0013\f)\u0006?QJ\u0014w\u001a< NS\"\rVj\u0003\u000e|\t&kC\u000b:j";
      b[14] = "v\u0014R[t\u0003$\u0012Y^\u0010\u001eO\u0010F\u0014`X>\u0014\u0001Aw2vP\u000eUzCr\u0017[B\u0010";
      b[15] = "^}q=\u0003!\u0006h{P&\fxWJ2\u0006vQx&j\u0013|";
      b[16] = "}40\u001bv{v41\f\u000bkF`0A{-7dw\u0014lG\u007f x\u0000a6{g-\u0017\u000b";
      b[17] = "zxg'p)\"mmJǔE%w.:y4v{=6";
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
               var12 = b(609444708306325L, 0L);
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
               var23 = b(609444708306325L, 0L);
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
               var23 = b(609444708306325L, 0L);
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
         if (var8 != 'o' && var8 != 236 && var8 != 255 && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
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
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_B10162" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
