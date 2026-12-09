package org.rusherhack.client.api.ui.window.view;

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
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public enum SimpleView$Alignment {
   LEFT,
   CENTER,
   RIGHT;

   // $VF: synthetic field
   private static final SimpleView$Alignment[] ǆ;
   private static final long a = C_D10D50.a(8227253149817072389L, -2331185701721206150L, MethodHandles.lookup().lookupClass()).a(98322477419236L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 15474667345415L;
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
      String var5 = "\u00ad\u0010|u*3\u0092¯\b´ÙY\u0086^\u0092\f\u0087\b\u0090\\èèâ\"¡s";
      int var7 = "\u00ad\u0010|u*3\u0092¯\b´ÙY\u0086^\u0092\f\u0087\b\u0090\\èèâ\"¡s".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = 2013934609380420374L;
            String var17 = WindowViewHandlerBase.$(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            LEFT = new SimpleView$Alignment();
            String var18 = var0[1];
            long var24 = 2013721476649113810L;
            String var19 = ContextAction.$(var18);
            var10005 = 2 ^ 3;
            CENTER = new SimpleView$Alignment();
            String var20 = var0[2];
            long var25 = 2013934609380420374L;
            String var21 = WindowViewHandlerBase.$(var20);
            boolean var27 = true;
            RIGHT = new SimpleView$Alignment();
            long var12 = 2014184700149994909L;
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
               case 0 -> 47;
               case 1 -> 11;
               case 2 -> 26;
               case 3 -> 5;
               case 4 -> 16;
               case 5 -> 35;
               case 6 -> 31;
               case 7 -> 34;
               case 8 -> 40;
               case 9 -> 17;
               case 10 -> 53;
               case 11 -> 4;
               case 12 -> 33;
               case 13 -> 41;
               case 14 -> 9;
               case 15 -> 28;
               case 16 -> 58;
               case 17 -> 19;
               case 18 -> 51;
               case 19 -> 48;
               case 20 -> 56;
               case 21 -> 44;
               case 22 -> 60;
               case 23 -> 1;
               case 24 -> 42;
               case 25 -> 54;
               case 26 -> 6;
               case 27 -> 38;
               case 28 -> 20;
               case 29 -> 36;
               case 30 -> 18;
               case 31 -> 0;
               case 32 -> 29;
               case 33 -> 21;
               case 34 -> 50;
               case 35 -> 12;
               case 36 -> 30;
               case 37 -> 24;
               case 38 -> 39;
               case 39 -> 27;
               case 40 -> 22;
               case 41 -> 8;
               case 42 -> 10;
               case 43 -> 59;
               case 44 -> 63;
               case 45 -> 14;
               case 46 -> 13;
               case 47 -> 37;
               case 48 -> 57;
               case 49 -> 3;
               case 50 -> 25;
               case 51 -> 23;
               case 52 -> 15;
               case 53 -> 45;
               case 54 -> 43;
               case 55 -> 7;
               case 56 -> 49;
               case 57 -> 52;
               case 58 -> 61;
               case 59 -> 32;
               case 60 -> 2;
               case 61 -> 62;
               case 62 -> 46;
               default -> 55;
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
      b[0] = "p+/wZ${$>81&o'";
      b[1] = "\u0007\u0018f\";\u007f\f\u0017wmV\u007f\f\nc";
      b[2] = "J_sqUgAPb>(\u007fRWkw";
      b[3] = "\u000b0\n`m3\u0017*\b<w'\u0007)C-s/\u0001,\u0019`~6\rl\u0018'11\r,\t!hh\u0012+\b91\u0015\r/\u001d\"z\u0010\r'\u001aj^*\r%\u0003#z(\u0010";
      b[4] = "9H\u000fR)\u0010\u0010q\u0013H+L\ne\u0003K`]\u000em\u0005N:\u0010\u0003t\t\u000e;WLs\tN*Q\u0015*\u0016I+ILW\tM>R\u0007R\tE9\u001a#h\tG S\u0007j\u0014\u001b";
      b[5] = "\u001b6+\u0016\nf\u0007,)J\u0010r\u0017/b[\u0014z\u0011*8\u0016\u0019c\u001dj9QVd\u001d*(W\u000f=\u0017+\"L\u001dk\u0000j\u000fW\u0016g\u0011<8y\u001bg\u001d+\"";
      b[6] = "O\u000eVUe\"S\u0014T\t\u007f6C\u0017\u001f\u0018{>E\u0012EUv'IRD\u00129 I\u0012U\u0014`yw\u0015_\u001fx v\u0015T\f_6N\u0018]\u001ee\u0015A\u000fT";
      b[7] = "Nt\u001eF\u0016<gM\u0002\\\u0014`}Y\u0012__qyQ\u0014Z\u0005<tH\u0018\u001a\u0004{;O\u0018Z\u0015}b\u0016\u0007]\u0014e;k\u0018Y\u0001~pn\u0018Q\u00066TT\u0018S\u001f\u007fpV\u0005\u000f";
      b[8] = "\t\u0018I_fC\u0002\u0017X\u0010\u0007M\t\u001c\\J";
      b[9] = "%=\u007f\u000fwT}j!\u0003\u0005/R\u0015\u001a2_d%=\u007f\u000fwT}j!\u0003";
      b[10] = "\u001cA^\u0017\u000f}D\u0016\u0000\u001b}Ԣ&\u0013\u0018\b\u001b&\u001bJ]\u000e\u0011M";
      b[11] = "+aO|\n\u007fd7N\u0013\u0010|r&\u0012T\u0000\u0015/f\u000e)Qkq&\u000fwn,j)\u0002(\u0015,i4\u001b\u0013S/&4\u001by\u001cy'[";
      b[12] = "y;$\u0014;\f!lz\u0018If\u0002\u001a]8I\u0006-lm\u0016y^z2a";
      b[13] = ":J5\u00197\u00150V:\rXI\u0001\u000f*\u0007%^z\u000f)\u001a<e8J$\bc\u001e8I9\u0011X";
      b[14] = "\bK\u0019\u0006)8H\u0017\u001cTQ{4C\u001eJ,lOC\u001dW5W\r\u0006\u0010Ej,\r\u0005\r\\Q";
      b[15] = "=Q;c%\u001be\u0006eoWoJq^\u0013mE>Op#5\u0012`C";
      b[16] = "\nDq.,iR\u0013/\"^Ɨ0\u00167182\rOr72";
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
               var12 = b(598521358694487L, 0L);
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
               var23 = b(598521358694487L, 0L);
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
               var23 = b(598521358694487L, 0L);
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
         if (var8 != 'p' && var8 != 'm' && var8 != 195 && var8 != 206) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'm') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SimpleView$Alignment" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
