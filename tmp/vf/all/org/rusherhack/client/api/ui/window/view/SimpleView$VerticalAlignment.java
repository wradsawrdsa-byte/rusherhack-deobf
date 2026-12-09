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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public enum SimpleView$VerticalAlignment {
   BOTTOM,
   TOP,
   CENTER;

   // $VF: synthetic field
   private static final SimpleView$VerticalAlignment[] ʆ;
   private static final long a = C_D10D50.a(-1432807349809255802L, -5111091979736739880L, MethodHandles.lookup().lookupClass()).a(216178972476234L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 69458599047956L;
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
      String var5 = "!þ\u008e\u009ec¸åë\b»?XêZ\u0098\u008eN\b\u0005\\d\u0086Óµ\u0092\u0080";
      int var7 = "!þ\u008e\u009ec¸åë\b»?XêZ\u0098\u008eN\b\u0005\\d\u0086Óµ\u0092\u0080".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = -3406932795891496867L;
            String var17 = Pair.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            TOP = new SimpleView$VerticalAlignment();
            String var18 = var0[0];
            long var24 = -3406645113949685265L;
            String var19 = BlockReference.$(var18);
            var10005 = 2 ^ 3;
            CENTER = new SimpleView$VerticalAlignment();
            String var20 = var0[1];
            long var25 = -3406932795891496867L;
            String var21 = Pair.$(var20);
            boolean var27 = true;
            BOTTOM = new SimpleView$VerticalAlignment();
            long var12 = -3406469795027174023L;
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
               case 0 -> 23;
               case 1 -> 46;
               case 2 -> 45;
               case 3 -> 52;
               case 4 -> 28;
               case 5 -> 58;
               case 6 -> 22;
               case 7 -> 16;
               case 8 -> 14;
               case 9 -> 41;
               case 10 -> 17;
               case 11 -> 57;
               case 12 -> 49;
               case 13 -> 55;
               case 14 -> 30;
               case 15 -> 59;
               case 16 -> 37;
               case 17 -> 50;
               case 18 -> 35;
               case 19 -> 21;
               case 20 -> 18;
               case 21 -> 53;
               case 22 -> 36;
               case 23 -> 8;
               case 24 -> 20;
               case 25 -> 34;
               case 26 -> 63;
               case 27 -> 25;
               case 28 -> 24;
               case 29 -> 0;
               case 30 -> 27;
               case 31 -> 33;
               case 32 -> 13;
               case 33 -> 51;
               case 34 -> 7;
               case 35 -> 12;
               case 36 -> 10;
               case 37 -> 19;
               case 38 -> 3;
               case 39 -> 48;
               case 40 -> 38;
               case 41 -> 5;
               case 42 -> 4;
               case 43 -> 60;
               case 44 -> 6;
               case 45 -> 42;
               case 46 -> 40;
               case 47 -> 44;
               case 48 -> 31;
               case 49 -> 2;
               case 50 -> 15;
               case 51 -> 39;
               case 52 -> 43;
               case 53 -> 32;
               case 54 -> 54;
               case 55 -> 9;
               case 56 -> 47;
               case 57 -> 29;
               case 58 -> 11;
               case 59 -> 62;
               case 60 -> 61;
               case 61 -> 26;
               case 62 -> 1;
               default -> 56;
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
      b[0] = "'S{l\u001b+,\\j#p)8_";
      b[1] = "%t/\u007f#\u001c.{>0N\u001c.f*";
      b[2] = "\bK \n2y\u0003D1EOa\u0010C8\f";
      b[3] = "5R[4N))HYhT=9K\u0012yS.?\u000eInU0)\u000el{U.";
      b[4] = "ea\u0015\nX\ty{\u0017VB\u001dix\\GF\u0015o}\u0006\nK\fc=\u0014AK\b\u007fa\u0017\nI\u0013g~\u0013JNRka\u0015\nh\u0010ep\u0019vO\u001aoa\u0017JI\u0019";
      b[5] = "$\u0014F^Kw8\u000eD\u0002Qc(\r\u000f\u0013Uk.\bU^Xr\"HT\u0019\u0017u\"\bE\u001fN,=\u000fD\u0007\u0017Q\"\u000bQ\u001c\\T\"\u0003VTog9\u0012H\u0013Xn\n\nH\u0017Wo.\bU";
      b[6] = "-uj\u007f\u00002\u0004Lve\u0002n\u001eXffI\u007f\u001aP`c\u00132\u0017Il#\u0012uXNlc\u0003s\u0001\u0017sd\u0002kXjl`\u0017p\u0013olh\u00108 \\wy\u000e\u007f\u0017UDa\u000e{\u0018T`c\u0013'";
      b[7] = "\u0015`<!^W<Y ;\\\u000b&M08\u0017\u001a\"E6=MW/\\:}L\u0010`[:=]\u00169\u0002%:\\\u000e`\u007f:>I\u0015+z:6N]\u0018I!'P\u001a/@\u0012?P\u001e A6=MB";
      b[8] = "<c\u001c%8\u00187l\rjY\u0016<g\t0";
      b[9] = "~1-A}$z5*\\\u0007aDi;\u0012k,: -U=M},y@f34:>\u0016\u0007";
      b[10] = "ksCHgN)u[\u000bVʯWvO\u001ffX56U\b1";
      b[11] = "M\\5\u001d<6\u000fZ-^\r\u00056<S\u001f5?OU<]3'\f";
      b[12] = "&EF|B0u\u001bL\u0010\f6~]\u0011W\u001c_#KF{B$wBFrrff\u001e\u0010q\f/pYF\u0010N: LL\u007f\u001dd* ";
      b[13] = "@\b$4xtC\u001fe0\u001b2zAgmw\u007f\u0004\bq*!\u001eC\u0004%?z`\n\u0012bi\u001b";
      b[14] = "\bRTXm[JTL\u001b\\Ζ4WX\u000flMV\u0017B\u0018;4";
      b[15] = "\u0000E\u000b?m\"BC\u0013|\\\u0006q;1L\u0006M\u0000E\u000b?m\"BC\u0013|";
      b[16] = "Dc\rFM`\u0006e\u0015\u0005|E?\u00077?9\u000fDc\rFM`\u0006e\u0015\u0005";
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
               var12 = b(628516942551570L, 0L);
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
               var23 = b(628516942551570L, 0L);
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
               var23 = b(628516942551570L, 0L);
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
         if (var8 != 204 && var8 != 255 && var8 != 213 && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
