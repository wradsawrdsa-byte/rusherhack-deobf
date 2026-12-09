package org.rusherhack.client.api.feature.hud;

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
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public enum HudElement$Alignment {
   TOP_RIGHT,
   BOTTOM_LEFT,
   BOTTOM_RIGHT,
   TOP_LEFT,
   TOP_CENTER;

   private static final long a = C_D10D50.a(-7359612647493249672L, -8992419111698833694L, MethodHandles.lookup().lookupClass()).a(207954033740579L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 33092537890015L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[5];
      int var6 = 0;
      String var5 = "\u009c°õÒN¸u\u009ahãçÕÓz´\u0015\u0010\u0097\u007fÍq·ÿ7%\u0019i¢~eÃ0ñ\u0010(òÉgeiÂDÙ½ç\u009aóÄ+Â";
      int var7 = "\u009c°õÒN¸u\u009ahãçÕÓz´\u0015\u0010\u0097\u007fÍq·ÿ7%\u0019i¢~eÃ0ñ\u0010(òÉgeiÂDÙ½ç\u009aóÄ+Â".length();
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
                     String var23 = var0[3];
                     long var33 = -7101863466895243383L;
                     String var24 = Pair.$(var23);
                     int var34 = 2 & 5;
                     int var10005 = 1;
                     TOP_LEFT = new HudElement$Alignment();
                     String var25 = var0[2];
                     long var35 = -7100094142542352781L;
                     String var26 = PlayerInput.$(var25);
                     var10005 = 3 & 5;
                     TOP_CENTER = new HudElement$Alignment();
                     String var27 = var0[4];
                     long var36 = -7101863466895243383L;
                     String var28 = Pair.$(var27);
                     boolean var40 = true;
                     TOP_RIGHT = new HudElement$Alignment();
                     String var29 = var0[0];
                     long var37 = -7100094142542352781L;
                     String var30 = PlayerInput.$(var29);
                     var40 = true;
                     BOTTOM_LEFT = new HudElement$Alignment();
                     String var31 = var0[1];
                     long var38 = -7101863466895243383L;
                     String var32 = Pair.$(var31);
                     var40 = true;
                     BOTTOM_RIGHT = new HudElement$Alignment();
                     long var15 = -7100174851709675381L;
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

                  var5 = "/\u001eÒ>ö\"gÃ¯\u0001þj\u001a`ñ\u0007\u0010¶\u0011¹sÉ«µW}9\u0005g\u009c_nì";
                  var7 = "/\u001eÒ>ö\"gÃ¯\u0001þj\u001a`ñ\u0007\u0010¶\u0011¹sÉ«µW}9\u0005g\u009c_nì".length();
                  var4 = 16;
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
               case 0 -> 36;
               case 1 -> 28;
               case 2 -> 54;
               case 3 -> 45;
               case 4 -> 22;
               case 5 -> 13;
               case 6 -> 19;
               case 7 -> 2;
               case 8 -> 53;
               case 9 -> 14;
               case 10 -> 38;
               case 11 -> 49;
               case 12 -> 21;
               case 13 -> 43;
               case 14 -> 55;
               case 15 -> 6;
               case 16 -> 5;
               case 17 -> 27;
               case 18 -> 58;
               case 19 -> 34;
               case 20 -> 23;
               case 21 -> 29;
               case 22 -> 9;
               case 23 -> 18;
               case 24 -> 42;
               case 25 -> 1;
               case 26 -> 12;
               case 27 -> 24;
               case 28 -> 17;
               case 29 -> 25;
               case 30 -> 41;
               case 31 -> 46;
               case 32 -> 32;
               case 33 -> 3;
               case 34 -> 7;
               case 35 -> 33;
               case 36 -> 56;
               case 37 -> 0;
               case 38 -> 61;
               case 39 -> 50;
               case 40 -> 4;
               case 41 -> 44;
               case 42 -> 40;
               case 43 -> 20;
               case 44 -> 11;
               case 45 -> 48;
               case 46 -> 37;
               case 47 -> 15;
               case 48 -> 59;
               case 49 -> 26;
               case 50 -> 35;
               case 51 -> 30;
               case 52 -> 52;
               case 53 -> 60;
               case 54 -> 62;
               case 55 -> 16;
               case 56 -> 57;
               case 57 -> 10;
               case 58 -> 31;
               case 59 -> 47;
               case 60 -> 63;
               case 61 -> 8;
               case 62 -> 39;
               default -> 51;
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
      b[0] = "|@\u0001M\u0005\u0015`Z\u0003\u0011\u001f\u0001pYH\u0000\u001b\tv\\\u0012M\u0016\u0010z\u001c\u0000\u0006\u0016\u0014f@\u0003M\u001f\u0015w\u001c.\u0016\u0013%\u007fW\u000b\u0006\u0019\u00147s\n\n\u0010\u000e~W\b\u0017";
      b[1] = "/\u0019\n&P\u00133\u0003\bzJ\u0007#\u0000CkM\u0014%E\u0018|K\n3E=iK\u0014";
      b[2] = "bp8_A:i\u007f)\u0010<\"zx Y";
      b[3] = "\u000b-]/#5\u00177_s9!\u00074\u0014b=)\u00011N/00\rqOu8,\u0017qUc;%\u0007+I/\u0001,\u0005&_s\u0018.\u0014*N";
      b[4] = "TW\u001dPwm}n\u0001Ju1gz\u0011I> cr\u0017Ldmnk\u001b\fv&no\u0007Pumgn\u0016\fX6k^\u001eG}&aoVc|*hu\u001fG~74";
      b[5] = "x*v\u0003\u0015\u001eQ\u0013j\u0019\u0017BK\u0007z\u001a\\SO\u000f|\u001f\u0006\u001eB\u0016p_\u0014UB\u0012l\u0003\u0017\u001eK\u0013}_:EG#u\u0014\u001fUM\u0012=0\u001eYD\bt\u0014\u001cD\u0018";
      b[6] = "}H\u00025<TvG\u0013zWVbD";
      b[7] = "\u000bc\u0000\u001f\"\u0017\u0000l\u0011PO\u0017\u0000q\u0005";
      b[8] = "Z,-\u001b\u0004*Q#<Te$Z(8\u000e";
      b[9] = "X?R+oe\n<I/\u0010yajNt*d\u0000h\\y.UX(V-!4Z:[)\u0010";
      b[10] = "\u0003\u0005E]\u0004#\u0010\fE-ȤSPU]\u0012]4Q\tAM";
      b[11] = "f_.X\u0013euV.()RQa\u0004e3IDlOG\u001ctyP?T\u0015t";
      b[12] = "\u0018\n\f\u000fV@\u000b\u0003\f\u007fzw+?*:gt:-1\u007f_Y\u0016\u0013\u000b\u000fLP\u0016";
      b[13] = "yP@$\u0007\u0001jY@T+6Jef\u00116+Wva\ba\u001e\u007fXQ2\u0011\rvX";
      b[14] = "e\u0017\u001d*\"_v\u001e\u001dZ\u0018hR)&\u001b\u000boV~\u00133%_l\u000e\u0000:%";
      b[15] = "2\u000bJlEn|S]1:ugQ\\?}e\u000e\b\u001b(Qa6WZ+T\u000b7NBh\u000bj5\\Ol:70^\u001f-_yhIBR";
      b[16] = "]//2\r%\u001f)5?=kg)65\u0007v\u0006+$8\u0003G^k.l\f&\\y#h=";
      b[17] = "\u0017X6\b\u0000#\u0004Q6x\u0383SD\b.GY4ET2\u0018f";
      b[18] = "\u0019:78Lj\n37Hv].\u0004\u0012\u0005dFv<?)Z|\u0006/6)";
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
               var12 = b(614695208414711L, 0L);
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
               var23 = b(614695208414711L, 0L);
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
               var23 = b(614695208414711L, 0L);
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
         if (var8 != 198 && var8 != 217 && var8 != 'J' && var8 != 199) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement$Alignment" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
