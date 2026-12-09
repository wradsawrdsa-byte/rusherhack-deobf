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
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public enum HudElement$SnapPoint {
   TOP_RIGHT,
   BOTTOM_LEFT,
   BOTTOM_RIGHT,
   TOP_CENTER,
   TOP_LEFT;

   // $VF: synthetic field
   private static final HudElement$SnapPoint[] ю;
   public final double x;
   public final double y;
   private static final long a = C_D10D50.a(7985983309597074314L, 7275493723478636654L, MethodHandles.lookup().lookupClass()).a(113480992037437L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 54504824916994L;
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
      String var5 = "Åt½ÙÈ\u001ePÑ\u0017ã\u0002\u000b57ný\u0010R¥L¨atêGë\u008aÁÖ\u0011R'Ý\u0010N\u0086\u0083\u000eÃ\u0083r|Í\\ÙáÕá\u001f ";
      int var7 = "Åt½ÙÈ\u001ePÑ\u0017ã\u0002\u000b57ný\u0010R¥L¨atêGë\u008aÁÖ\u0011R'Ý\u0010N\u0086\u0083\u000eÃ\u0083r|Í\\ÙáÕá\u001f ".length();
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
                     String var23 = var0[2];
                     long var33 = -1804476208334383554L;
                     String var24 = Pair.$(var23);
                     int var34 = 3 & 4;
                     int var10005 = 1;
                     TOP_LEFT = new HudElement$SnapPoint(0.0, 0.0);
                     String var25 = var0[0];
                     long var35 = -1804856521721393053L;
                     String var26 = ElementBase.$(var25);
                     var10005 = 5 >> 2;
                     TOP_CENTER = new HudElement$SnapPoint(0.5, 0.0);
                     String var27 = var0[4];
                     long var36 = -1804476208334383554L;
                     String var28 = Pair.$(var27);
                     boolean var40 = true;
                     TOP_RIGHT = new HudElement$SnapPoint(1.0, 0.0);
                     String var29 = var0[1];
                     long var37 = -1804856521721393053L;
                     String var30 = ElementBase.$(var29);
                     var40 = true;
                     BOTTOM_LEFT = new HudElement$SnapPoint(0.0, 1.0);
                     String var31 = var0[3];
                     long var38 = -1804476208334383554L;
                     String var32 = Pair.$(var31);
                     var40 = true;
                     BOTTOM_RIGHT = new HudElement$SnapPoint(1.0, 1.0);
                     long var15 = -1804341152598688239L;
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

                  var5 = "\u001e\u0093\u009dgY\u0013 ôBü6\u0006VÖ\u0000M\u0010Q#\u009dQÈ\u001e\u0090¨\u001fÖÛâho;\u009f";
                  var7 = "\u001e\u0093\u009dgY\u0013 ôBü6\u0006VÖ\u0000M\u0010Q#\u009dQÈ\u001e\u0090¨\u001fÖÛâho;\u009f".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   private HudElement$SnapPoint(double var3, double var5) {
      this.x = var3;
      this.y = var5;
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
               case 1 -> 34;
               case 2 -> 33;
               case 3 -> 23;
               case 4 -> 29;
               case 5 -> 31;
               case 6 -> 37;
               case 7 -> 19;
               case 8 -> 2;
               case 9 -> 42;
               case 10 -> 28;
               case 11 -> 41;
               case 12 -> 39;
               case 13 -> 27;
               case 14 -> 16;
               case 15 -> 5;
               case 16 -> 35;
               case 17 -> 12;
               case 18 -> 62;
               case 19 -> 7;
               case 20 -> 46;
               case 21 -> 63;
               case 22 -> 1;
               case 23 -> 53;
               case 24 -> 58;
               case 25 -> 6;
               case 26 -> 38;
               case 27 -> 0;
               case 28 -> 47;
               case 29 -> 57;
               case 30 -> 40;
               case 31 -> 20;
               case 32 -> 17;
               case 33 -> 13;
               case 34 -> 26;
               case 35 -> 11;
               case 36 -> 61;
               case 37 -> 21;
               case 38 -> 55;
               case 39 -> 10;
               case 40 -> 22;
               case 41 -> 25;
               case 42 -> 51;
               case 43 -> 36;
               case 44 -> 52;
               case 45 -> 8;
               case 46 -> 24;
               case 47 -> 32;
               case 48 -> 3;
               case 49 -> 54;
               case 50 -> 50;
               case 51 -> 43;
               case 52 -> 9;
               case 53 -> 18;
               case 54 -> 14;
               case 55 -> 48;
               case 56 -> 60;
               case 57 -> 59;
               case 58 -> 56;
               case 59 -> 49;
               case 60 -> 30;
               case 61 -> 44;
               case 62 -> 45;
               default -> 15;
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
      b[0] = "y\u0018nyUGe\u0002l%OSu\u0001'4K[s\u0004}yFB\u007fDo2FFc\u0018lyOGrDA\"Cwz\u000fd2IF29g6Wby\u0003g#";
      b[1] = "1&e\u0001\u001fX-<g]\u0005L=?,L\u0002_;zw[\u0004A-zRN\u0004_";
      b[2] = "\u0003\u0017`)s4\b\u0018qf\u000e,\u001b\u001fx/";
      b[3] = "\u00136\u001d\u0018\u0017x:\u000f\u0001\u0002\u0015$ \u001b\u0011\u0001^5$\u0013\u0017\u0004\u0004x)\n\u001bD\u00163)\u000e\u0007\u0018\u0015x \u000f\u0016D8#,?\u001e\u000f\u001d3&\u000eV9\u001e78*\u001d\u0003\u001e\"s";
      b[4] = "Hoj2VeTuhnLqDv#\u007fHyBsy2E`N3xu\nUKx`yJde|~y";
      b[5] = "eQOF~en^^\t\u0015gz]";
      b[6] = "5+?\u0013Qh>$.\\<h>9:";
      b[7] = "4\u0016M\u001a\u0013\u000f\u001d/Q\u0000\u0011S\u0007;A\u0003ZB\u00033G\u0006\u0000\u000f\u000e*KF\u0012D\u000e.W\u001a\u0011\u000f\u0007/FF<T\u000b\u001fN\r\u0019D\u0001.\u0006;\u001a@\u001f\nM\u0001\u001aUT";
      b[8] = "\u001ei\r6 \b\u0015f\u001cyA\u0006\u001em\u0018#";
      b[9] = "\u0001\u0012x\u0012\u0005o\u000f\u0006c}\u0016\u0012_\u0003=\u001e\u0007sV[\u007fG:+\u0006Zg@[\"^\u0018>}";
      b[10] = "dz|XU\u001d{rn){dYD]hhc]\u0013b@\\Rs-}HN";
      b[11] = "#i\u0015/\u007f\f<a\u0007^ձ2{1S3=[&iQf\r";
      b[12] = "CIc}ka\\Aq\fS\u0018z|_IN\u0005goXP\u0019:O[i~'%GI";
      b[13] = " \u00133d@o$\u001bz()jr\u0006wxnz\u001b^p+Wy#RihJ\u0014\"\u00023v\u0014u+Zq/)/j[{|R+b\u00127\u0015";
      b[14] = "d)9\u0018]R{!+is+Y\u0017\u0006$a0\u0001%+\u0012^\u001e?:#\u0000";
      b[15] = "\u000ep\u0007\u0016yM\u0011x\u0015gэsV(A\n;\u001a\u000bpC_";
      b[16] = "\u001bt\u0014\rhH\u0004|\u0006|P1\"A(9M23S3|\u007f\u001f\u0005l\u001dB`\u0017\u0017";
      b[17] = "l@\u0000\u0016/vsH\u0012g\u0001\u000fQ~0*\u001b\u0014Ds{\u000243x[E\u001d<!";
      b[18] = "9`R0\u0005(\u007fjV`>y\u0003(Od]hb!\u0017&\u0004U:q\u0016>\u000343)Tg>";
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
               var12 = b(572478667495301L, 0L);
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
               var23 = b(572478667495301L, 0L);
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
               var23 = b(572478667495301L, 0L);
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
         if (var8 != 201 && var8 != 225 && var8 != 164 && var8 != 'w') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement$SnapPoint" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
