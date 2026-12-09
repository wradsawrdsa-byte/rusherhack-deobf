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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public enum Enum_CC76AD {
   RELATIONS,
   STATIC,
   DYNAMIC;

   // $VF: synthetic field
   private static final Enum_CC76AD[] դ;
   private static final long a = C_D10D50.a(432916856870912792L, 2898455943615524401L, MethodHandles.lookup().lookupClass()).a(187173618091807L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 112579310976674L;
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
      String var5 = "ê\u0096ëÃÜlIö¿îsø²Ót\u000b\b\u000f7ÿ\u008aQ\u0004\u0087\u008c\bæÔ+\u000bby\u0096-";
      int var7 = "ê\u0096ëÃÜlIö¿îsø²Ót\u000b\b\u000f7ÿ\u008aQ\u0004\u0087\u008c\bæÔ+\u000bby\u0096-".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = -8994273033701809061L;
            String var17 = DispatchException.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            STATIC = new Enum_CC76AD();
            String var18 = var0[1];
            long var24 = -8994413165671310193L;
            String var19 = BlockReference.$(var18);
            var10005 = 5 >> 2;
            DYNAMIC = new Enum_CC76AD();
            String var20 = var0[0];
            long var25 = -8994273033701809061L;
            String var21 = DispatchException.$(var20);
            boolean var27 = true;
            RELATIONS = new Enum_CC76AD();
            long var12 = -8995346339540783010L;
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
               case 0 -> 28;
               case 1 -> 41;
               case 2 -> 14;
               case 3 -> 60;
               case 4 -> 6;
               case 5 -> 52;
               case 6 -> 10;
               case 7 -> 40;
               case 8 -> 38;
               case 9 -> 20;
               case 10 -> 5;
               case 11 -> 29;
               case 12 -> 44;
               case 13 -> 24;
               case 14 -> 55;
               case 15 -> 62;
               case 16 -> 56;
               case 17 -> 53;
               case 18 -> 46;
               case 19 -> 15;
               case 20 -> 43;
               case 21 -> 47;
               case 22 -> 54;
               case 23 -> 25;
               case 24 -> 39;
               case 25 -> 31;
               case 26 -> 12;
               case 27 -> 23;
               case 28 -> 50;
               case 29 -> 48;
               case 30 -> 33;
               case 31 -> 30;
               case 32 -> 19;
               case 33 -> 3;
               case 34 -> 36;
               case 35 -> 57;
               case 36 -> 7;
               case 37 -> 17;
               case 38 -> 26;
               case 39 -> 22;
               case 40 -> 59;
               case 41 -> 4;
               case 42 -> 27;
               case 43 -> 34;
               case 44 -> 8;
               case 45 -> 42;
               case 46 -> 32;
               case 47 -> 61;
               case 48 -> 49;
               case 49 -> 9;
               case 50 -> 21;
               case 51 -> 37;
               case 52 -> 58;
               case 53 -> 2;
               case 54 -> 11;
               case 55 -> 51;
               case 56 -> 63;
               case 57 -> 18;
               case 58 -> 13;
               case 59 -> 1;
               case 60 -> 45;
               case 61 -> 16;
               case 62 -> 35;
               default -> 0;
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
      b[0] = "x$\u001ec!9s+\u000f,J;g(";
      b[1] = "\f[A8b`\u0007TPw\u000f`\u0007ID";
      b[2] = "|y=\u0019r+wv,V\u000f3dq%\u001f";
      b[3] = "/jd\u0013H93pfOR-#s-^V%%vw\u0013S!0t-Ϟ";
      b[4] = "=$\u0003+Y\u0017\u0014\u001d\u001f1[K\u000e\t\u000f2\u0010Z\n\u0001\t7J\u0017\u000f\u0005\u001c5\u0010Ϛ]";
      b[5] = ":?'@5I&%%\u001c/]6&n\r+U0#4@&L<c&\u000b&H ?%@$S8 !\u0000#\u00124?'@\u0005P:.+<\"Z0?%\u0000$Y";
      b[6] = "\u001f\\\u0000s@X\u0003F\u0002/ZL\u0013EI>]_\u0015\u0000\u00042_@\u0011@\u0003sWU\u0013K\u0017)[B\u001e]I\u0019[^\u0000O\u0013>Zh\bM\u0002-FD\u001f@";
      b[7] = "Y7\u0005+2\u0002p\u000e\u001910^j\u001a\t2{On\u0012\u000f7!\u0002k\u0016\u001a5{Ϗ9";
      b[8] = "&i^L>\u0011-fO\u0003_\u001f&mKY";
      b[9] = "'\u0015\bJi7o\rMHYԸ\u001dO]M$5|K\b_#";
      b[10] = "P\u001dH_]'\u0018\u0005\r]m\u001e'>;z,\u0003,!r\u001c\n~\u0013J\u0011T\u0012;\u0011";
      b[11] = "(HS oL`P\u0016\"_tNf5\u0018\u0014/(HS oL`P\u0016\"";
      b[12] = "6Ig2zYq\\bX:Yh]f\u001f*05\u0019h*#VtC;:D\ti\u001dp$9\u0000cL7X~Y`J519Le ";
      b[13] = "%V`PSkr\u0017v\u0000(&\u001e\u0014w\u0004Svc\u001d}U\u0014\n'H/BTw.B~\u0005(";
      b[14] = "-x{\t0Ye`>\u000b\u0000vFY\b5Aq\u0017%&Jy\ntm>\u000f{";
      b[15] = "%fa\u0003W\u000f|rqQ4G\u00193d\u0005O\u0017d:nT\bk o<CH\u0016)em\u00044";
      b[16] = "Jt\u000f\t\nW\u0002lJ\u000b:Łp.Z\u000eGU\u0011*\u000f\u001c@4";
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
               var12 = b(597735062723621L, 0L);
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
               var23 = b(597735062723621L, 0L);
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
               var23 = b(597735062723621L, 0L);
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
         if (var8 != 'M' && var8 != 250 && var8 != 227 && var8 != 229) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_CC76AD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
