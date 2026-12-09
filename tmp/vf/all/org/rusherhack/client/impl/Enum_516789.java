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
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_516789 {
   ANGLE,
   HEALTH,
   DISTANCE;

   // $VF: synthetic field
   private static final Enum_516789[] s;
   private static final long a = C_D10D50.a(7755275395941148494L, 3882360921645788723L, MethodHandles.lookup().lookupClass()).a(136338837963745L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 97795896928554L;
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
      String var5 = "<MEÐF·²ª\b\u008fmn×s3¤F\u0010Ì\u009e\u0019jè\rËüà4M5â\u0011ån";
      int var7 = "<MEÐF·²ª\b\u008fmn×s3¤F\u0010Ì\u009e\u0019jè\rËüà4M5â\u0011ån".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = -5099458128662364528L;
            String var17 = C_7B66BF.Ӿ(var16);
            int var23 = 3 & 4;
            int var10005 = 1;
            ANGLE = new Enum_516789();
            String var18 = var0[2];
            long var24 = -5099519629416902860L;
            String var19 = WindowContentHandlerBase.$(var18);
            var10005 = 5 >> 2;
            DISTANCE = new Enum_516789();
            String var20 = var0[1];
            long var25 = -5099458128662364528L;
            String var21 = C_7B66BF.Ӿ(var20);
            boolean var27 = true;
            HEALTH = new Enum_516789();
            long var12 = -5099557902558936174L;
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
               case 1 -> 55;
               case 2 -> 17;
               case 3 -> 43;
               case 4 -> 42;
               case 5 -> 39;
               case 6 -> 23;
               case 7 -> 52;
               case 8 -> 15;
               case 9 -> 27;
               case 10 -> 10;
               case 11 -> 29;
               case 12 -> 47;
               case 13 -> 38;
               case 14 -> 34;
               case 15 -> 5;
               case 16 -> 35;
               case 17 -> 60;
               case 18 -> 12;
               case 19 -> 1;
               case 20 -> 33;
               case 21 -> 8;
               case 22 -> 18;
               case 23 -> 25;
               case 24 -> 7;
               case 25 -> 14;
               case 26 -> 6;
               case 27 -> 16;
               case 28 -> 63;
               case 29 -> 41;
               case 30 -> 61;
               case 31 -> 24;
               case 32 -> 28;
               case 33 -> 45;
               case 34 -> 4;
               case 35 -> 22;
               case 36 -> 26;
               case 37 -> 9;
               case 38 -> 59;
               case 39 -> 2;
               case 40 -> 44;
               case 41 -> 0;
               case 42 -> 50;
               case 43 -> 32;
               case 44 -> 13;
               case 45 -> 37;
               case 46 -> 51;
               case 47 -> 40;
               case 48 -> 11;
               case 49 -> 53;
               case 50 -> 57;
               case 51 -> 58;
               case 52 -> 62;
               case 53 -> 31;
               case 54 -> 3;
               case 55 -> 48;
               case 56 -> 46;
               case 57 -> 21;
               case 58 -> 30;
               case 59 -> 54;
               case 60 -> 56;
               case 61 -> 20;
               case 62 -> 49;
               default -> 36;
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
      b[0] = "^N\f{\u0013[BT\u000e'\tORWE6\rGTR\u001f{\bCAPEЊ";
      b[1] = "-s\u00032Ry\u0004J\u001f(P%\u001e^\u000f+\u001b4\u001aV\t.Ay\u001fR\u001c,\u001bЈM";
      b[2] = "nG:\u000f\u0003\u001deH+@h\u001fqK";
      b[3] = "<v7|p\"7y&3\u001d\"7d2";
      b[4] = "\"\u0012IKY\t)\u001dX\u0004$\u0011:\u001aQM";
      b[5] = "<0\u0005O\bm\u0015\t\u0019U\n1\u000f\u001d\tVA \u000b\u0015\u000fS\u001bm\u000e\u0011\u001aQAМ\\";
      b[6] = "S\bQ6*~O\u0012Sj0j_\u0011\u0018{4bY\u0014B61fL\u0016\u0018Ù";
      b[7] = "0R~\u001b\u0018\u0007,H|G\u0002\u0013<K7V\u0006\u001b:Nm\u001b\u000b\u00026\u000el\\D\u00056N}Z\u001d\\\bIwQ\u0005\u0005\u001cOwA\u000f\u001c+hx[\u000e\u001e:R[T\u0019\u0017";
      b[8] = "T\"@E\u001b\u0017_-Q\nz\u0019T&UP";
      b[9] = ", VWpWu4\u000eU\u000fӟ\u0010~\u000fS7Wk.JU`)+xX\u0001qR{=^V\u000f";
      b[10] = "\u0003M\u001b\u0015\u001fd\u000bU@\u000bo!SN^\u001d(1:\u0010D\t\u001e1XGAA\u0005_\u0001\u0017IH\u0011$QRO\u001fof]\u0012F\u0000TnEIXp";
      b[11] = "\u0001\b\u0006IodD\rLvl\u001f\u0007\u000b\u0002\u001fj V\u0010\u0001\u001a";
      b[12] = "\u001c\r$]/zY\bnb\u001b@z-W$\u001cL!LbXhyZ\tg\u0012";
      b[13] = "\u000bTq4/%NQ;\u000b\u0017\u0013\u007fl\u0017KWcJ\u0012ts,&OX";
      b[14] = "\u0010\u001eWO\f\u007fIQRWb/,TR[Z}W\u0004\u0017]\r\u0003\u0017R\u0005\t\u001cxG\u0017\u0003^b";
      b[15] = "r:BY4\t7?\bfơrt9F\u000f1M%\"E\nL";
      b[16] = ")w3<@\u0001lry\u0003q<[OD\u0003\u0005\u0006.4qx@\u0003d";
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
               var12 = b(605615792580630L, 0L);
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
               var23 = b(605615792580630L, 0L);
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
               var23 = b(605615792580630L, 0L);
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
         if (var8 != 228 && var8 != 'w' && var8 != 208 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_516789" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
