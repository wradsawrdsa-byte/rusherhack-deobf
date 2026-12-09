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
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Enum_FF29F7 {
   OFF,
   HUD,
   CHAT;

   // $VF: synthetic field
   private static final Enum_FF29F7[] ξ;
   private static final long a = C_D10D50.a(-7542448116734614481L, 4779346760620725454L, MethodHandles.lookup().lookupClass()).a(82512315274990L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 27686444364322L;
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
      String var5 = "§\u0007\u0085¯_1\u0090÷\b\u0088\n3æü$èf\bò\u0011\u0002\u0096Ëõõï";
      int var7 = "§\u0007\u0085¯_1\u0090÷\b\u0088\n3æü$èf\bò\u0011\u0002\u0096Ëõõï".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = 1160592236739797993L;
            String var17 = Scrollbar.$(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            OFF = new Enum_FF29F7();
            String var18 = var0[1];
            long var24 = 1161245656719053663L;
            String var19 = Notification.$(var18);
            var10005 = 3 & 5;
            CHAT = new Enum_FF29F7();
            String var20 = var0[0];
            long var25 = 1160592236739797993L;
            String var21 = Scrollbar.$(var20);
            boolean var27 = true;
            HUD = new Enum_FF29F7();
            long var12 = 1161061550929767183L;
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
               case 0 -> 37;
               case 1 -> 17;
               case 2 -> 3;
               case 3 -> 49;
               case 4 -> 48;
               case 5 -> 1;
               case 6 -> 33;
               case 7 -> 56;
               case 8 -> 24;
               case 9 -> 19;
               case 10 -> 10;
               case 11 -> 20;
               case 12 -> 62;
               case 13 -> 0;
               case 14 -> 55;
               case 15 -> 21;
               case 16 -> 22;
               case 17 -> 63;
               case 18 -> 52;
               case 19 -> 41;
               case 20 -> 36;
               case 21 -> 50;
               case 22 -> 32;
               case 23 -> 9;
               case 24 -> 26;
               case 25 -> 18;
               case 26 -> 61;
               case 27 -> 5;
               case 28 -> 25;
               case 29 -> 4;
               case 30 -> 6;
               case 31 -> 8;
               case 32 -> 13;
               case 33 -> 35;
               case 34 -> 14;
               case 35 -> 34;
               case 36 -> 43;
               case 37 -> 29;
               case 38 -> 42;
               case 39 -> 16;
               case 40 -> 40;
               case 41 -> 59;
               case 42 -> 44;
               case 43 -> 46;
               case 44 -> 23;
               case 45 -> 2;
               case 46 -> 15;
               case 47 -> 28;
               case 48 -> 38;
               case 49 -> 31;
               case 50 -> 12;
               case 51 -> 7;
               case 52 -> 39;
               case 53 -> 57;
               case 54 -> 11;
               case 55 -> 45;
               case 56 -> 47;
               case 57 -> 27;
               case 58 -> 51;
               case 59 -> 58;
               case 60 -> 60;
               case 61 -> 53;
               case 62 -> 30;
               default -> 54;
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
      b[0] = "\u0006L\u0016j\u001e*\u001aV\u00146\u0004>\nU_'\u00006\fP\u0005j\u00052\u0019R_А";
      b[1] = "\bqN\u0013[R!HR\tY\u000e;\\B\n\u0012\u001f?TD\u000fHR:PQ\r\u0012Шh";
      b[2] = "\t<qZ1e\u00023`\u0015Zg\u00160";
      b[3] = "\u007f|?W\u001f#ts.\u0018r#tn:";
      b[4] = "}\u0003F\u0005#\u0003v\fWJ^\u001be\u000b^\u0003";
      b[5] = "P\u001cm6\"6y%q, jc1a/k{g9g*16b=r(kь0";
      b[6] = "\u000f9r\u0011vZ\u0013#pMlN\u0003 ;\\k]\u0005e{PpF\u0006\"v^pF\u000f%;K}_\u0005e[PpF\u0006\"v^pF\u000f%";
      b[7] = "p)h\u001b\u001aTl3jG\u0000@|0!V\u0004Hz5{\u001b\tQvuzA\u0001Mlu`W\u0002D|/|\u001b;Bm4cY\n@m";
      b[8] = "}Z2U\u001bxvU#\u001azv}^'@";
      b[9] = "6Qa1~Ab\n#_Τy7Pb5qD2\u0004<8";
      b[10] = "M\fu\u000e|\u0001O\u001c}J\u0012\u0004\u001d\u00168\u0018U\u0014tHxL+\u001e\u0011\u001b4\u000f(zN\u0003;\u0016q\u0004\bB)\u001f\u0012C\nB>\u001biA\u001aJzu";
      b[11] = "S)\u000etSY\fyN{o\u0005o,Nl\fJ\u0011j\u000f~\u0005)UgAq\fW\u0013&Sxo";
      b[12] = "R#rwGJ\u0006x0\u0019`2&GO$\u0013O\u0001wwpH\r";
      b[13] = "I\u001eP\br?\u001dE\u0012fYI:&P^#i\u0018\u001e\u0004\u0005a";
      b[14] = "-9NK>Dyb\f%Я|,8MO1A)l\u0013BR";
      b[15] = "3*\u000fp3xgqM\u001e\u001f\u001dB\u0012\u000f&b.b*[} ";
      b[16] = "eVTD\u0007Mb\u0003N@nQX\u0002ZS\r\u001e&D\u001bA\u0004}bIUN\r\u0003$\bGGn";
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
               var12 = b(585781071403797L, 0L);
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
               var23 = b(585781071403797L, 0L);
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
               var23 = b(585781071403797L, 0L);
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
         if (var8 != 'E' && var8 != 243 && var8 != 'a' && var8 != 255) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_FF29F7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
