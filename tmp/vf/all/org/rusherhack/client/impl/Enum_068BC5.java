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
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Enum_068BC5 {
   HORIZONTAL,
   VERTICAL;

   // $VF: synthetic field
   private static final Enum_068BC5[] ŏ;
   private static String[] Д;
   private static final long a = C_D10D50.a(7906642997764442235L, -1688074822907844940L, MethodHandles.lookup().lookupClass()).a(278395225550798L);
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 65412868429629L;
      a();
      long var10000 = -8227031844525855064L;
      if (ĥ() != null) {
         a<"µ">(new String[3], -8227425217694571592L, var9);
      }

      Cipher var1;
      Cipher var12 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "IÃ-Aé'Ã`\u0096\u0012¥¯\f·Iô\u0010\u0084 2ÕÄ\u0093¦Gí\u0084\\àV\u009e_ ";
      int var7 = "IÃ-Aé'Ã`\u0096\u0012¥¯\f·Iô\u0010\u0084 2ÕÄ\u0093¦Gí\u0084\\àV\u009e_ ".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var15 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var15;
         if ((var3 += var4) >= var7) {
            String var17 = var0[0];
            long var21 = -8227135537430305752L;
            String var18 = PlayerMessage.$(var17);
            int var22 = 2 & 5;
            int var10005 = 1;
            HORIZONTAL = new Enum_068BC5();
            String var19 = var0[1];
            long var23 = -8226738864167834285L;
            String var20 = Notification.$(var19);
            var10005 = 5 >> 2;
            VERTICAL = new Enum_068BC5();
            var10000 = -8227185328044944123L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   public static void Ϗ(String[] var0) {
      Д = var0;
   }

   public static String[] ĥ() {
      return Д;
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
               case 0 -> 49;
               case 1 -> 38;
               case 2 -> 58;
               case 3 -> 20;
               case 4 -> 37;
               case 5 -> 39;
               case 6 -> 32;
               case 7 -> 53;
               case 8 -> 23;
               case 9 -> 35;
               case 10 -> 57;
               case 11 -> 30;
               case 12 -> 54;
               case 13 -> 10;
               case 14 -> 42;
               case 15 -> 63;
               case 16 -> 55;
               case 17 -> 40;
               case 18 -> 26;
               case 19 -> 24;
               case 20 -> 17;
               case 21 -> 16;
               case 22 -> 27;
               case 23 -> 8;
               case 24 -> 21;
               case 25 -> 52;
               case 26 -> 56;
               case 27 -> 19;
               case 28 -> 9;
               case 29 -> 13;
               case 30 -> 14;
               case 31 -> 45;
               case 32 -> 11;
               case 33 -> 2;
               case 34 -> 46;
               case 35 -> 0;
               case 36 -> 6;
               case 37 -> 60;
               case 38 -> 43;
               case 39 -> 47;
               case 40 -> 7;
               case 41 -> 36;
               case 42 -> 28;
               case 43 -> 62;
               case 44 -> 15;
               case 45 -> 12;
               case 46 -> 41;
               case 47 -> 61;
               case 48 -> 34;
               case 49 -> 31;
               case 50 -> 59;
               case 51 -> 4;
               case 52 -> 5;
               case 53 -> 1;
               case 54 -> 22;
               case 55 -> 18;
               case 56 -> 44;
               case 57 -> 29;
               case 58 -> 33;
               case 59 -> 50;
               case 60 -> 48;
               case 61 -> 51;
               case 62 -> 3;
               default -> 25;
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
      b[0] = "\b:G\u001e Y\u0014 EB:M\u0004#\u000eS>E\u0002&T\u001e;A\u0017$\u000eϾ";
      b[1] = "3\u0014Z47\u00008\u001bK{\\\u0002,\u0018";
      b[2] = "5\u0016'0J.>\u00196\u007f'.>\u0004\"";
      b[3] = "\u0005\u001926W'\u000e\u0016#y*?\u001d\u0011*0";
      b[4] = "qRPnw`XkLtu<B\u007f\\w>-FwZrd`CsOp>\u0380\u0011";
      b[5] = "]U:!TtAO8}N`QLslJhWI)!Gq[\t({OmA\t2mLdQS.!vmS^8}kdAT<hC";
      b[6] = "Oc\f\u0003ydfZ\u0010\u0019{8|N\u0000\u001a0)xF\u0006\u001fjd}B\u0013\u001d0΄/";
      b[7] = "T@O\u001c\u0000[HZM@\u001aOXY\u0006Q\u001d\\^\u001cF]\u0006G][KS\u0006GT\\\u0006F\u000b^^\u001cf]\u0006G][KS\u0006GT\\";
      b[8] = "q\u0004k\n1\u0001\u0004$`\u0005 Ny<s\u0002)\u0007\u0011";
      b[9] = "\ftPv\u000e<yT[y\u001fs\u0004LH~\u0016:l";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "\u0019*p.B5\u0012%aa#;\u0019.e;";
      b[12] = "p\u000b&DVVdFZų(\u0007}\u00066\u000fYRg\u0000d";
      b[13] = "\fj\u0019 s^\u0017w\nDfI\u0015e\u0004\u0003v He\u001bz'[\n%Q)\u0018\u001a\u001f}\u0017~\u007fF\u000e(\u000fDeR\u0001|\u0002:~O\u0012\u0018";
      b[14] = "I5\u0005n]\u0013\u0005-Vj:Qu}U6DG\u0012!Dc\\}O)^-\u0000\u001a\u00138\u000b5:";
      b[15] = "YQ+\u0010>jM\u001cW>\r]l`\u001c)\u0004\u0007YQ+\u0010>jM\u001c";
      b[16] = "r\u007f\u0017[B)$#U\u001f8xI$A\u0001Fn.xPT^TspJ\u001a\u00023/a\u001f\u00028";
      b[17] = "Us\u0006t`RA>zǱ\u001e\u0003X~\u0016?oVBxD\u0004";
      b[18] = "A\u001f\u0006eb'URzU[\u0010i==S@\u0003lo\u0013e`:V\u0002\u0007(";
      b[19] = "ZtEeQ\u0005N99ĸ/VOvW|F\u0013A9\u0007\u0015";
      b[20] = "\u001f\u0011-\u00003=\u000b\\QηMn\n\u0013?\u0019$+\u0004\\oprj\u0007_j\nv/G[Q";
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
               var12 = b(814216352826614L, 0L);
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
               var23 = b(814216352826614L, 0L);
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
               var23 = b(814216352826614L, 0L);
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
         if (var8 != 226 && var8 != 211 && var8 != 222 && var8 != 'z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_068BC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
