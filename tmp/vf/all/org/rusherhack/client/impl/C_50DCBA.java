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
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class C_50DCBA {
   private static final Object[] a = new Object[23];
   private static final String[] b = new String[23];

   static {
      long var7 = C_D10D50.a(-2964968094483560621L, 5195354665299946011L, MethodHandles.lookup().lookupClass()).a(245241234379376L) ^ 79518186098310L;
      a();
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var7 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var7 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3756526755427143748L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var32 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      int var10001 = -1;
      long var0 = var32;
      int[] var18 = new int[a<"ª">(3752041313603815997L, var7).length];
      boolean var33 = true;
      i = var18;

      try {
         a<"Ö">(3751740124666231867L, var7)[a<"N">(a<"Ö">(3753591763917704010L, var7), 3751966369467225098L, var7)] = 3 >> 1;
      } catch (NoSuchFieldError var17) {
      }

      try {
         int[] var19 = a<"Ö">(3751740124666231867L, var7);
         var10001 = a<"N">(a<"Ö">(3751669823119788968L, var7), 3751966369467225098L, var7);
         boolean var10004 = true;
         var19[var10001] = 2;
      } catch (NoSuchFieldError var16) {
      }

      int[] var20 = new int[a<"ª">(3753674021495784594L, var7).length];
      boolean var34 = true;
      Ù = var20;

      try {
         a<"Ö">(3753240367787438607L, var7)[a<"N">(a<"Ö">(3751811706779991081L, var7), 3753698908433564525L, var7)] = 2 ^ 3;
      } catch (NoSuchFieldError var15) {
      }

      try {
         int[] var21 = a<"Ö">(3753240367787438607L, var7);
         var10001 = a<"N">(a<"Ö">(3753308321658833978L, var7), 3753698908433564525L, var7);
         boolean var36 = true;
         var21[var10001] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         int[] var22 = a<"Ö">(3753240367787438607L, var7);
         var10001 = a<"N">(a<"Ö">(3753443858329826176L, var7), 3753698908433564525L, var7);
         boolean var37 = true;
         var22[var10001] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         int[] var23 = a<"Ö">(3753240367787438607L, var7);
         var10001 = a<"N">(a<"Ö">(3753505127811651655L, var7), 3753698908433564525L, var7);
         boolean var38 = true;
         var23[var10001] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         int[] var24 = a<"Ö">(3753240367787438607L, var7);
         var10001 = a<"N">(a<"Ö">(3751632047699979208L, var7), 3753698908433564525L, var7);
         boolean var39 = true;
         var24[var10001] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         int[] var25 = a<"Ö">(3753240367787438607L, var7);
         var10001 = a<"N">(a<"Ö">(3751542433045868954L, var7), 3753698908433564525L, var7);
         int var35 = (int)var0;
         boolean var40 = true;
         var25[var10001] = var35;
      } catch (NoSuchFieldError var10) {
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 2;
               case 2 -> 59;
               case 3 -> 0;
               case 4 -> 15;
               case 5 -> 44;
               case 6 -> 53;
               case 7 -> 4;
               case 8 -> 18;
               case 9 -> 22;
               case 10 -> 29;
               case 11 -> 6;
               case 12 -> 8;
               case 13 -> 50;
               case 14 -> 5;
               case 15 -> 46;
               case 16 -> 56;
               case 17 -> 35;
               case 18 -> 61;
               case 19 -> 55;
               case 20 -> 32;
               case 21 -> 54;
               case 22 -> 13;
               case 23 -> 14;
               case 24 -> 47;
               case 25 -> 45;
               case 26 -> 21;
               case 27 -> 34;
               case 28 -> 40;
               case 29 -> 26;
               case 30 -> 11;
               case 31 -> 25;
               case 32 -> 38;
               case 33 -> 24;
               case 34 -> 19;
               case 35 -> 7;
               case 36 -> 52;
               case 37 -> 43;
               case 38 -> 1;
               case 39 -> 39;
               case 40 -> 31;
               case 41 -> 17;
               case 42 -> 51;
               case 43 -> 28;
               case 44 -> 12;
               case 45 -> 3;
               case 46 -> 36;
               case 47 -> 57;
               case 48 -> 42;
               case 49 -> 9;
               case 50 -> 58;
               case 51 -> 23;
               case 52 -> 30;
               case 53 -> 16;
               case 54 -> 10;
               case 55 -> 63;
               case 56 -> 41;
               case 57 -> 48;
               case 58 -> 20;
               case 59 -> 33;
               case 60 -> 27;
               case 61 -> 37;
               case 62 -> 60;
               default -> 49;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "i%z\u001b\tCu?xG\u0013We<3V\u0017_c9i\u001b\u0012[v;3P\rSh#n\u001b\u001cWk23G\u001eXb2o\u001bԸ";
      a[1] = "b\u0019\"\u0001\u0005r~\u0003 ]\u001ffn\u0000kL\u001bnh\u00051\u0001\u0016wdE Y\u0012iy\u0018k]\u0012ii\u000e7\u00012qh\u00051}\u0012ii\u000e7j\u0019sd\u001f<\u000b>sh\u0006\u0003]\u0016jh;$]\u0003t);$]\u0003";
      a[2] = "\u0006lI<\u00009/UU&\u0002e5AE%It1IC \u00139<PO`\u0002a8NR=Ie8NB+\u00159\u0018VC \u0013E8NB+\u0015R3TO:\u001e3\u0014TC#!e<MC\u001e\u0006e)S\u0002\u001e\u0006e)\u001b";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "qe'_2 m\u007f%\u0003(4}|n\u0012,<{y4_)8n{nļ";
      a[5] = "3i";
      a[6] = "M.X\u0006\nOd\u0017D\u001c\b\u0013~\u0003T\u001fC\u0002z\u000bR\u001a\u0019O\u007f\u000fG\u0018C\u0004`\u0007Y\u0000\u001eOq\u0003Z\u0011C\u0013s\fS\u0011\u001fOՕY";
      a[7] = "g;";
      a[8] = "R){Zz*Y&j\u0015\u001b$R-nO";
      a[9] = "<LaP`TuX}n@\u007f@hF.Bd]3&\u0011w\u001blBo\u0005k";
      a[10] = "\r4\u000b\r'H\u0007\u007f\u000bq?\u001a\u00128\u001d\nAJ\u001a5\u0010\u0000>\u0003\u0018:\u001cq";
      a[11] = "fr.HqKl9.4p\nqb3]sp'ae\u000es\t`d?]\u0017";
      a[12] = "I\u000f+\u000frT\u0000\u001b71Bn5*\u001a{^l(<W\nfYL\u001b&CrE";
      a[13] = "yP]\u000e?#0DA0\b\u0015\u000bt}g\u0012\u0015\u001enoq\u001f\u001b\u001enfvTi=S\u001f[% )O";
      a[14] = "k\n<C\u0011n-U<FahP\fm\u0004]l6K?W\u0011";
      a[15] = "M%j?.OGnjC\t({\u0011\u001189\u000fJ2*2r\u000f";
      a[16] = "\u0013\u0010\u000b!\u000f\u000f\u0019[\u000b]$r4 ,\fiO\u0019\u001a\f;RER\u001a";
      a[17] = "IWyIH^\u0000Cew{h.iB1tb<fH<\u007ft%iC)ni.o_&#\u0014\rT;\u001cR]\u0019H";
      a[18] = "74\f< *~ \u0010\u0002,!`*\u0016k/[6)@8/\"q,\u001akK";
      a[19] = "\u0011!}ZS)X5adF1N#l\u001f8dL0c\u000fJ2P!md";
      a[20] = "\u001a\u007fbI0uSk~w\u0011Cz[I7\u0016Me\\^w`{]>u\u0006)oA";
      a[21] = "U\\4:\nm\u0013\u00034?zÛnZe}Fo\b\u001d7.\n";
      a[22] = "!,,5\u0010\u000eh80\u000b#8F\u0012\u0017M,2T\u001d\u001d@'$\u001ah/wE\u0014k!;k";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(600701171626840L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(600701171626840L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(600701171626840L, 0L);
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
         if (var8 != 'L' && var8 != 230 && var8 != 214 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_50DCBA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
