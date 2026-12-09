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
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public enum Enum_E871E5 {
   EXACT,
   COLOR,
   ITEM;

   // $VF: synthetic field
   private static final Enum_E871E5[] Я;
   private static final long a = C_D10D50.a(7672247452123063199L, 7934725734942312581L, MethodHandles.lookup().lookupClass()).a(43179282026838L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 48818273464374L;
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
      String var5 = "i\u0086ËJFí¹%\bQ«å%\u0083ÏB\u000e\b÷bG\u0002é\u0013ð¨";
      int var7 = "i\u0086ËJFí¹%\bQ«å%\u0083ÏB\u000e\b÷bG\u0002é\u0013ð¨".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 1622915439131548421L;
            String var17 = C_78E698.ġ(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            COLOR = new Enum_E871E5();
            String var18 = var0[0];
            long var24 = 1622537012951227218L;
            String var19 = Pair.$(var18);
            var10005 = 3 >> 1;
            ITEM = new Enum_E871E5();
            String var20 = var0[2];
            long var25 = 1622915439131548421L;
            String var21 = C_78E698.ġ(var20);
            boolean var27 = true;
            EXACT = new Enum_E871E5();
            long var12 = 1622605726217987156L;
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
               case 0 -> 4;
               case 1 -> 8;
               case 2 -> 31;
               case 3 -> 38;
               case 4 -> 10;
               case 5 -> 21;
               case 6 -> 63;
               case 7 -> 44;
               case 8 -> 18;
               case 9 -> 46;
               case 10 -> 61;
               case 11 -> 39;
               case 12 -> 37;
               case 13 -> 12;
               case 14 -> 47;
               case 15 -> 24;
               case 16 -> 60;
               case 17 -> 15;
               case 18 -> 51;
               case 19 -> 22;
               case 20 -> 32;
               case 21 -> 53;
               case 22 -> 0;
               case 23 -> 27;
               case 24 -> 26;
               case 25 -> 50;
               case 26 -> 56;
               case 27 -> 42;
               case 28 -> 20;
               case 29 -> 29;
               case 30 -> 14;
               case 31 -> 28;
               case 32 -> 45;
               case 33 -> 59;
               case 34 -> 23;
               case 35 -> 43;
               case 36 -> 49;
               case 37 -> 58;
               case 38 -> 19;
               case 39 -> 16;
               case 40 -> 6;
               case 41 -> 17;
               case 42 -> 30;
               case 43 -> 5;
               case 44 -> 35;
               case 45 -> 11;
               case 46 -> 36;
               case 47 -> 54;
               case 48 -> 34;
               case 49 -> 9;
               case 50 -> 52;
               case 51 -> 2;
               case 52 -> 57;
               case 53 -> 41;
               case 54 -> 1;
               case 55 -> 55;
               case 56 -> 62;
               case 57 -> 48;
               case 58 -> 25;
               case 59 -> 40;
               case 60 -> 33;
               case 61 -> 3;
               case 62 -> 7;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "P\u001eBRb{L\u0004@\u000exo\\\u0007\u000b\u001f\u007f|ZBP\bybLBu\u001dy|";
      b[1] = "\u0004$UpDw\u000f+D?9o\u001c,Mv";
      b[2] = "nx\u0006OaMrb\u0004\u0013{YbaO\u0002\u007fQdd\u0015OzUqfOё";
      b[3] = "K \u0013VK\u0013b\u0019\u000fLIOx\r\u001fO\u0002^|\u0005\u0019JX\u0013y\u0001\fH\u0002Ѝ+";
      b[4] = "x\u0017Tu\u0019\"d\rV)\u00036t\u000e\u001d8\u0007>r\u000bGu\u0002:g\t\u001dħ";
      b[5] = "\u0001y%C\u001dV\nv4\fvT\u001eu";
      b[6] = "\u00068\u0000J\u0016[\r7\u0011\u0005{[\r*\u0005";
      b[7] = "6fwb\f6\u001f_kx\u000ej\u0005K{{E{\u0001C}~\u001f6\u0004Gh|EШV";
      b[8] = "V`\u0014\u0011\u0018V]o\u0005^yXVd\u0001\u0004";
      b[9] = "N\u001bP,\u0001l\u0010\u001eU\u001dB\u0017G\fP\u007f\u0005zE\u0002[on.\u0015\b]v\u0003,\u001b\u0003M\u001d";
      b[10] = "tR\u0003F%[(Z]\u001fZҜM\b\u001e_?I4Q\u000e\u001e;7";
      b[11] = "u\u000e\u0010^\u0002r)\u0006N\u0007}йLT\rG\u0018`5\r\u001d\u0006\u001c";
      b[12] = "CH \u0005|b\u001f@~\\\u0003C*g\u000b;\u00037\u001cN\"\u0018ok\u0014\u0010{";
      b[13] = "\u0017<^\r\u0004fK4\u0000T{Kr\u0017{oBlN8A\u0003\u001ed\u0010a";
      b[14] = ".[\u0003Y\u0019^{\rM\u0012s\u0019{\u0003@E4\t\u0012[\rT\t\u001dc\u0005EV\u0002g+\fRJ\u0018\n)\u0002YZs[.YLBJ\u000ex\u0017\u0007(";
      b[15] = "\u0012t\u001b]c\u0007[%\u0018\r\u0006ŗ)uL\rd\u0015DwB\u0006t~\u0010'H\u0000m\u0013\u0012)C\u0010\u0006";
      b[16] = "}\u0001)cy`!\tw:\u0006G\u0003#\u000e[\u00065\"\u0007+~ji*Yr";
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
               var12 = b(579521833447008L, 0L);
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
               var23 = b(579521833447008L, 0L);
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
               var23 = b(579521833447008L, 0L);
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
         if (var8 != 211 && var8 != 210 && var8 != 'C' && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 209) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_E871E5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
