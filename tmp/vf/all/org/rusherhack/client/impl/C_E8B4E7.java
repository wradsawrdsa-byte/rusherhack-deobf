package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_357;
import net.minecraft.class_5250;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class C_E8B4E7 extends class_357 {
   private static final long a = C_D10D50.a(2954391209181823623L, -5240586187687930004L, MethodHandles.lookup().lookupClass()).a(269002124406158L);
   private static final String b;
   private static final Object[] c = new Object[31];
   private static final String[] d = new String[31];

   public void method_25346() {
      long var1 = a ^ 122849467486887L;
      long var10001 = -1648455458564104342L;
      var10001 = -1649303109892749038L;
      DecimalFormat var4 = this.ý.ǒ;
      long var10003 = -1648455458564104342L;
      var10003 = -1648707601084837813L;
      var10003 = -1648765259858195523L;
      Object var10002 = this.ý.Ē.getValue();
      var10003 = -1648555714100493583L;
      String var5 = b + var4.format(var10002) + "s";
      long var7 = -1649052718071808399L;
      class_5250 var6 = class_2561.method_43470(var5);
      long var8 = -1648996472056924592L;
      this.method_25355((class_2561)var6);
   }

   public C_E8B4E7(Module_7A6F06 var1, int var2, int var3, int var4, int var5, class_2561 var6, double var7) {
      super(var2, var3, var4, var5, var6, var7);
      this.ý = var1;
   }

   public void method_25344() {
      long var1 = a ^ 72877123236652L;
      long var10002 = -3993373946930020639L;
      Module_7A6F06 var10001 = this.ý;
      var10002 = -3993308459581218721L;
      var10002 = System.currentTimeMillis();
      long var10003 = -3992707841215567013L;
      var10001.đ = var10002;
      long var6 = -3993373946930020639L;
      long var7 = -3993091022450183744L;
      long var8 = -3993054698256915953L;
      Double var10000 = this.ý.Ē.getMaximum();
      long var9 = -3992748500099380816L;
      double var3 = var10000;
      long var10 = -3993373946930020639L;
      long var11 = -3993091022450183744L;
      NumberSetting var5 = this.ý.Ē;
      var10002 = -3992994020963863572L;
      double var12 = super.field_22753 * var3;
      var10003 = -3993373946930020639L;
      var10003 = -3993091022450183744L;
      var10003 = -3993471951490384904L;
      Double var17 = this.ý.Ē.getMinimum();
      var10003 = -3992748500099380816L;
      double var18 = var17;
      long var10004 = -3993373946930020639L;
      var10004 = -3993091022450183744L;
      var10004 = -3993054698256915953L;
      Double var24 = this.ý.Ē.getMaximum();
      var10004 = -3992748500099380816L;
      double var25 = var24;
      var10004 = -3993246618670088046L;
      double var13 = MathUtils.clamp(var12, var18, var25);
      var10002 = -3992496881530524466L;
      var5.setValue(var13);
   }

   static {
      a();
      long var0 = a ^ 42550412563050L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0084ÿÉªþ¬\bç".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 63;
               case 1 -> 10;
               case 2 -> 39;
               case 3 -> 36;
               case 4 -> 15;
               case 5 -> 7;
               case 6 -> 40;
               case 7 -> 16;
               case 8 -> 26;
               case 9 -> 0;
               case 10 -> 57;
               case 11 -> 58;
               case 12 -> 38;
               case 13 -> 12;
               case 14 -> 1;
               case 15 -> 51;
               case 16 -> 2;
               case 17 -> 21;
               case 18 -> 27;
               case 19 -> 56;
               case 20 -> 19;
               case 21 -> 28;
               case 22 -> 35;
               case 23 -> 53;
               case 24 -> 14;
               case 25 -> 45;
               case 26 -> 31;
               case 27 -> 54;
               case 28 -> 8;
               case 29 -> 29;
               case 30 -> 11;
               case 31 -> 17;
               case 32 -> 44;
               case 33 -> 5;
               case 34 -> 9;
               case 35 -> 30;
               case 36 -> 4;
               case 37 -> 23;
               case 38 -> 43;
               case 39 -> 22;
               case 40 -> 13;
               case 41 -> 59;
               case 42 -> 24;
               case 43 -> 20;
               case 44 -> 33;
               case 45 -> 60;
               case 46 -> 25;
               case 47 -> 55;
               case 48 -> 42;
               case 49 -> 61;
               case 50 -> 47;
               case 51 -> 48;
               case 52 -> 49;
               case 53 -> 32;
               case 54 -> 37;
               case 55 -> 50;
               case 56 -> 41;
               case 57 -> 62;
               case 58 -> 6;
               case 59 -> 18;
               case 60 -> 46;
               case 61 -> 34;
               case 62 -> 52;
               default -> 3;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "]'h\u0013\u0006\u0006R>j\\l\u0017T/s\u0013D4X4s\u0013\\";
      c[1] = "\u0006op*Jh\r`ae+f\u0006ke?";
      c[2] = "ht\u0015LZPc{\u0004\u0003'Hp|\rJ";
      c[3] = "Hg\nW\u0004\"T}\b\u000b\u001e6D~C\u001a\u001a>B{\u0019W\u001f:WyCȄ";
      c[4] = "\u001d\u0004F7Y\u0013\u0001\u001eDkC\u0007\u0011\u001d\u000fzG\u000f\u0017\u0018U7B\u000b\u0002\u001a\u000fĬ";
      c[5] = "@O/eJE\\U-9PQLVf(WBJ\u0013;.LDFS/ekU[I!%_";
      c[6] = "ms\u0006`Rlqi\u0004<HxajO-Okg/\u0012+Tmko\u0006`nloc\u0004<s|vu\b G";
      c[7] = "h\u00018\u0016`\u0004h\u0001/Jl\u000brJ/Tl\u001eu;~\r;\\";
      c[8] = "(*F-D\u001c(*QqH\u00132aQoH\u00065\u0010\u00071\u001cE";
      c[9] = void.class;
      d[9] = "java/lang/Void";
      c[10] = "e|tBh~nse\r\bgb\u007fgQ";
      c[11] = "\u0011\n~*\u0017\u001b\u001a\u0005oej\u000e\b\u001fm&";
      c[12] = long.class;
      d[12] = "java/lang/Long";
      c[13] = "gNCpn\u001b{TA,t\u000fkW\n=s\u001cm\u0012Q*u\u0002{\u0012i?h\u0006]HM2o";
      c[14] = double.class;
      d[14] = "java/lang/Double";
      c[15] = "\u0011Eh\u0019\u001f^\u001aJyVu]\u000eFr\u001d";
      c[16] = "g\u0002P_FL;\\OB%H6NjNCF>OJ/\u001aNj\u000e\u0011S\\\u001c8L/";
      c[17] = "\u0018\u0006R7\u000f+\u0003\u001bML\\\"\u000b\u0002A02|IVJsQ~\u0012\u0017LL\u000b#\n\u0002Q!\r.@\u0015(";
      c[18] = "3\u0019\u0002.]H~\u0019\u0007z2[~\t\u0012~TL_\u0012\r~wQg\u0017\th2\u0000aI\u0014*HBq\u001d\u0015\u0013";
      c[19] = "M]7\u000bV*\u0016[cA3½wY5HUw\t\t0O\r";
      c[20] = "T3!`v\u0011R1.:LB\u00021\u0001n(P\u0002Mf?}OP.dd<Io";
      c[21] = "L}\fA*:\u0007)SZS.\u0019$\bSSt\fp\u0013\u001bh~\u001f\"\u0000+b4@3]\u0010h'\u0012 m\u001a\"x\u0003}V\u00101*\u0010M\\Zn;MvVI<(}";
      c[22] = "\\\tQ\u0007*h\u0000WN\u001aIl\rEk\u001e9b\u0005DKwvjQ\u0005\u0010\u000b08\u0003G.";
      c[23] = "\u00191/QuVI4(\tJĲ\"7gH:KIk9W'";
      c[24] = "EL?kc!\u0019\u001b/t\u0000)\u0015^4}l\u001bD\u0019h%8LAD/\u007fy!GIeh\u0000q\u001aGlwju\u0005F+\u001a";
      c[25] = "t\u0017yK45/\u0011-\u0001Q9/E%\u001c\u0006mt\u0017|KQf?\u0015?@jl,G,";
      c[26] = "W\u0004g\u0017_zR\u0012b\u0013cmY\u0002rK\u000e_W\u001beBc0OBf\u001fX:\\\u0010u/";
      c[27] = "F!\u0013Kld\u001d'G\u0001\tc\u0011bK\u0017eQF#\u0010M4\u0006Ap@\u0001jk\u001d'P\u001e\t8\u001feS\u001aq}\u0004eNp";
      c[28] = "g~\\6197{[n\u000eƝ\\-E*uz26X5";
      c[29] = "Q\u001e<6\b5\u0001\u001b;n7Œj\u0014&jKr\u0010V6>J";
      c[30] = "qMM\\L^-\u0013RA/N \u0001lEKH }\u0003]\u0012K}F\tN@XMCQWW_5\u0006JWJ5";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(102307050032313L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(102307050032313L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(102307050032313L, 0L);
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
         if (var8 != 224 && var8 != 236 && var8 != 'V' && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E8B4E7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
