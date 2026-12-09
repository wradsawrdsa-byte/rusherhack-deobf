package org.rusherhack.client.api.ui.window.content;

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
import org.rusherhack.client.impl.C_86EDD6;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.local.LocalAccess;

public enum ComboContent$AnchorSide {
   LEFT,
   RIGHT;

   // $VF: synthetic field
   private static final ComboContent$AnchorSide[] Ճ;
   private static final long a = C_D10D50.a(6399056419510026807L, -1525445696227765164L, MethodHandles.lookup().lookupClass()).a(44840840705802L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 120502217858744L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "<Nî$ûßE¿\bã£\u0097\u0006Æ¬¢ß";
      int var7 = "<Nî$ûßE¿\bã£\u0097\u0006Æ¬¢ß".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = -4573766897467963888L;
            String var17 = C_86EDD6.p(var16);
            int var21 = 3 & 4;
            int var10005 = 1;
            LEFT = new ComboContent$AnchorSide();
            String var18 = var0[1];
            long var22 = -4573517791151260798L;
            String var19 = SubscriberBase.$(var18);
            var10005 = 3 & 5;
            RIGHT = new ComboContent$AnchorSide();
            long var12 = -4573433121990516011L;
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
               case 0 -> 40;
               case 1 -> 38;
               case 2 -> 37;
               case 3 -> 62;
               case 4 -> 45;
               case 5 -> 60;
               case 6 -> 57;
               case 7 -> 48;
               case 8 -> 30;
               case 9 -> 49;
               case 10 -> 8;
               case 11 -> 46;
               case 12 -> 59;
               case 13 -> 4;
               case 14 -> 39;
               case 15 -> 52;
               case 16 -> 2;
               case 17 -> 29;
               case 18 -> 33;
               case 19 -> 55;
               case 20 -> 32;
               case 21 -> 14;
               case 22 -> 12;
               case 23 -> 9;
               case 24 -> 24;
               case 25 -> 26;
               case 26 -> 31;
               case 27 -> 58;
               case 28 -> 7;
               case 29 -> 22;
               case 30 -> 61;
               case 31 -> 51;
               case 32 -> 47;
               case 33 -> 43;
               case 34 -> 19;
               case 35 -> 3;
               case 36 -> 21;
               case 37 -> 17;
               case 38 -> 63;
               case 39 -> 0;
               case 40 -> 41;
               case 41 -> 15;
               case 42 -> 25;
               case 43 -> 18;
               case 44 -> 5;
               case 45 -> 20;
               case 46 -> 54;
               case 47 -> 6;
               case 48 -> 36;
               case 49 -> 34;
               case 50 -> 27;
               case 51 -> 42;
               case 52 -> 56;
               case 53 -> 16;
               case 54 -> 10;
               case 55 -> 53;
               case 56 -> 11;
               case 57 -> 35;
               case 58 -> 44;
               case 59 -> 23;
               case 60 -> 50;
               case 61 -> 13;
               case 62 -> 28;
               default -> 1;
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
      b[0] = "`\r!oe\b|\u0017#3\u007f\u001cl\u0014h\"{\u0014j\u00112ov\rfQ3(9\nf\u0011\".`Sl\u0010(5r\u0013{Q\u0005.z\u001f`<)/c\u0018a\u000bb\u0000y\u001eg\u00104\u0012~\u0019j";
      b[1] = "\u0005\u00007\u001e_*,9+\u0004]v6-;\u0007\u0016g2%=\u0002L*?<1BMmp;1\u0002\\k)b;\u0003Vp;\",B{k3.7/Wj*)6\u0018\u001cE0/0\u0003JW7(=W";
      b[2] = "\u000bmm\u0012cO\u0000b|]\bM\u0014a";
      b[3] = "mc<E\u0013;fl-\n~;fq9";
      b[4] = "c\u0007\n2O\u0001h\b\u001b}2\u0019{\u000f\u00124";
      b[5] = "~.sS)vb4q\u000f3br7:\u001e7jt2`S2na0:ϵ";
      b[6] = "m\u001cIsv,D%Uitp^1Ej?aZ9Coe,W O/dk\u0018'OoumA~En\u007fvS>R/Rm[2IB~lB5Hu5CX3NncQ_4C:";
      b[7] = "l\u001e2M\n1p\u00040\u0011\u0010%`\u0007{\u0000\u00176fB0\u0015\u001d*wB&\u0016\u001a7`\u001e<\u0001\u001djP\u00197\u0010\u001b6j\u000e0\u0011:%p\t";
      b[8] = "\u001f3Y0!k\u0014<H\u007f@e\u001f7L%";
      b[9] = "@;,\u001f\bs\u001drkp0NcC\fp\u00067Pl2\f[~\u0017";
      b[10] = "\u0001l~D^5\\%9+շIQ/y[P4\u0013/lP";
      b[11] = ".1u$\u0005\u0002(g7&i\u0018\u0015m62\u001b\u000e-:;:\u000f`.jr8\u0007Xygz,i";
      b[12] = "v\fWw[dw\u001a\bo*|&\u000eOkmlOP[yMot\u0003C7\u0011\u0002tVJtD:#[B`*;)\u000fCwL:?P[\u0006";
      b[13] = "p/AZ\u0007J-f\u00065!{RK=Y]JsuA\u0004\u0014\r";
      b[14] = "%2Z!dox{\u001dNʹ\u0013uq]>jn7qH5\u0006";
      b[15] = "@^3;bV\u0013\u0002a5\\@}\\l*.\u0002E\u000ba\":lF[( 2T\u0011V 4\\";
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
               var12 = b(630331218682299L, 0L);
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
               var23 = b(630331218682299L, 0L);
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
               var23 = b(630331218682299L, 0L);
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
         if (var8 != 'I' && var8 != 'f' && var8 != 235 && var8 != 251) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
