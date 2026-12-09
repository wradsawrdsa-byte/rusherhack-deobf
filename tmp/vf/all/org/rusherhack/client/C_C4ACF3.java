package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_78E698;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public final class C_C4ACF3 {
   public static final ScheduledThreadPoolExecutor Ŷ;
   public static final ExecutorService Χ;
   public static final ExecutorService Ò;
   private static boolean Ƈ;
   private static final long a = C_D10D50.a(-2754304807616086910L, -8840860924320405312L, MethodHandles.lookup().lookupClass()).a(279602582275483L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   static {
      long var9 = a ^ 97953472422655L;
      a();
      long var10000 = 8786068282470407179L;
      if (!ɫ()) {
         long var10001 = 8786467434861502038L;
         ζ(true);
      }

      Cipher var1;
      Cipher var12 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "vUW\u009a\u008eÖÏµqK®mNù¥ö\u0010\u000e\u009ff«JW|]~ ¶ø\u0001{\r\u0013\u0010\u000e\u009ff«JW|]õ¯·ùD\u001e\u0002o";
      int var7 = "vUW\u009a\u008eÖÏµqK®mNù¥ö\u0010\u000e\u009ff«JW|]~ ¶ø\u0001{\r\u0013\u0010\u000e\u009ff«JW|]õ¯·ùD\u001e\u0002o".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var19 = a(var8).intern();
         int var14 = -1;
         var0[var6++] = var19;
         if ((var3 += var4) >= var7) {
            boolean var21 = true;
            String var26 = var0[2];
            long var10004 = 8786255333430776692L;
            C_77144F var16 = new C_77144F(C_78E698.ġ(var26));
            long var22 = 8786176946237882684L;
            Ò = Executors.newFixedThreadPool(3, var16);
            boolean var23 = true;
            String var27 = var0[0];
            var10004 = 8784496039937097018L;
            C_77144F var17 = new C_77144F(Animation.$(var27));
            long var24 = 8786176946237882684L;
            Χ = Executors.newFixedThreadPool(3, var17);
            boolean var30 = true;
            String var10005 = var0[1];
            long var10006 = 8786255333430776692L;
            Ŷ = new ScheduledThreadPoolExecutor(3, new C_77144F(C_78E698.ġ(var10005)));
            var10000 = 8786377911045629110L;
            var14 = 5 >> 2;
            int var28 = 5 >> 2;
            long var25 = 8786112126504818016L;
            Ŷ.setRemoveOnCancelPolicy((boolean)var14);
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   public static Future<?> ľ(Runnable var0) {
      long var1 = a ^ 93367052770116L;
      long var10000 = 4635624245206140778L;
      long var10002 = 4635193578651067052L;
      return Ò.submit(var0);
   }

   public static Future<?> Ď(Runnable var0) {
      long var1 = a ^ 108691230190384L;
      long var10000 = -5755397167284618745L;
      long var10002 = -5753434077826723112L;
      return Χ.submit(var0);
   }

   public static void ζ(boolean var0) {
      Ƈ = var0;
   }

   public static boolean Ŏ() {
      return Ƈ;
   }

   public static boolean ɫ() {
      boolean var0 = Ŏ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 32;
               case 1 -> 16;
               case 2 -> 7;
               case 3 -> 37;
               case 4 -> 43;
               case 5 -> 10;
               case 6 -> 14;
               case 7 -> 5;
               case 8 -> 61;
               case 9 -> 41;
               case 10 -> 53;
               case 11 -> 18;
               case 12 -> 40;
               case 13 -> 6;
               case 14 -> 26;
               case 15 -> 30;
               case 16 -> 54;
               case 17 -> 9;
               case 18 -> 60;
               case 19 -> 21;
               case 20 -> 0;
               case 21 -> 23;
               case 22 -> 3;
               case 23 -> 46;
               case 24 -> 12;
               case 25 -> 39;
               case 26 -> 17;
               case 27 -> 19;
               case 28 -> 52;
               case 29 -> 24;
               case 30 -> 4;
               case 31 -> 48;
               case 32 -> 36;
               case 33 -> 11;
               case 34 -> 47;
               case 35 -> 49;
               case 36 -> 33;
               case 37 -> 45;
               case 38 -> 29;
               case 39 -> 22;
               case 40 -> 42;
               case 41 -> 28;
               case 42 -> 62;
               case 43 -> 15;
               case 44 -> 59;
               case 45 -> 20;
               case 46 -> 51;
               case 47 -> 8;
               case 48 -> 1;
               case 49 -> 56;
               case 50 -> 13;
               case 51 -> 2;
               case 52 -> 35;
               case 53 -> 25;
               case 54 -> 31;
               case 55 -> 34;
               case 56 -> 58;
               case 57 -> 27;
               case 58 -> 50;
               case 59 -> 38;
               case 60 -> 55;
               case 61 -> 63;
               case 62 -> 44;
               default -> 57;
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
      b[0] = "pWpBv?n_j\r;%tUsQ*/tB(f /yCrL*\u0019\u007fDpJ;/";
      b[1] = "5\u001e$y;H>\u001156GQ1\u00113zyA";
      b[2] = "}6KgQXc>Q(\u001cBy4Ht\rHy#\u0013@\nYb%X";
      b[3] = "YamKmZE{o\u0017wNUx$\u0006sFS}~Kŋ";
      b[4] = "(~vF~M4dt\u001adY$g?\u000bcJ\"\"p\u0006eU&xx\u0007b\u0016\u0006bx\u0005mL.c\u007f";
      b[5] = "z\u0006\u0013~}\"q\t\u00021\u0000:b\u000e\u000bx";
      b[6] = "&NYb\u0015_8FC-XE\"LZqIO\"[\u0001PXB)KZo^N\u0018G]fZN\u001c@@o~R)LZwTX";
      b[7] = "}\u0005FzO\u000ec\r\\5\u0002\u0014y\u0007Ei\u0013\u001ey\u0010\u001e^\u0019\u001et\u0011Dt\u0013\b";
      b[8] = int.class;
      c[8] = "java/lang/Integer";
      b[9] = "}VGpUqc^]?\u0018kyTDc\tayC\u001fE\u0013vrVUW\u001agcXCh";
      b[10] = "E$K$xnY>IxbzI=\u0002ifrO8X$cvZ:\u0002Ŷ";
      b[11] = boolean.class;
      c[11] = "java/lang/Boolean";
      b[12] = void.class;
      c[12] = "java/lang/Void";
      b[13] = "\u001cf\u0010R\r\u0014\u0017i\u0001\u001dl\u001a\u001cb\u0005G";
      b[14] = "\n\u0003;0{'H\u000f:bC70Boa-\u007f[Nmq\"\u001b\fG6o'p\u0000E&`C";
      b[15] = "\u0001{\u0014\u0013/$\\,\u0000+l#Vq\u001fW\u0017g\u0003j\u000fGw;@lB+..Xz\u0005T/c@(~";
      b[16] = "`\u001f\u001f\u001f_\"?@\n\u0014$ĹZFQ\u0018M\"%\u0010\u0007\u001cH";
      b[17] = "h[lTvk/TiULįW\n<Q\"b<\u0006>A-\u0006k\u000fe_(mg\ruPL";
      b[18] = "+iy-b\u0012t6l&\u0019ω\u00113}!dG 0m!cw!kx|r\fp|;!\u0019";
      b[19] = "[\u0017$\u001c\ne\u0004H1\u0017qίaO5\u0018I8\u001b\u0012b\f";
      b[20] = "\u0016-\u0007MH=Ir\u0012F3Ȼ,w\u0003ANh\u001dt\u0013AIX";
      b[21] = "\u0012..zqCMq;q\nü(v?~2\u001eR+hj";
      b[22] = "*\u0014\u0015:\u007fGf\u0000]cOCz\u0005+k?H{&\u0005p\"L{\"\u0002m+%*\u0006\u0006t=W)\u0018\u000beO\u001bh\u0000_o~To\u0010\u0002\nrJ}B]p/\u001diz";
      b[23] = "6\u000ei\u000f^\u0012`Xm\n;\u0016gBZ\u000b^\ntSG\u0000p\u0004lUm\u0002c\nn_k\u0017;Rp\\}V\nQ`\\zf\u000b\nu\u0001k\u001dZ\u001d6\\\u0000";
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
               var12 = b(980561389540348L, 0L);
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
               var23 = b(980561389540348L, 0L);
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
               var23 = b(980561389540348L, 0L);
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
         if (var8 != 251 && var8 != 194 && var8 != 'l' && var8 != 'E') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/C_C4ACF3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
