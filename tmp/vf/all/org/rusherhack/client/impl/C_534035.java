package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

public final class C_534035 extends TextHudElement {
   private static final long e = C_D10D50.a(3278762071774791386L, 1706137782714573201L, MethodHandles.lookup().lookupClass()).a(21767276347782L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[16];
   private static final String[] u = new String[16];

   @Override
   public String getLabel() {
      long var1 = e ^ 60621952069639L;
      short var10000 = 1689;
      long var10001 = 6661695929374104428L ^ var1;
      var10001 = -7358701072652671070L;
      return "vpGeCnU";
   }

   @Override
   public String getText() {
      long var1 = e ^ 129573515370386L;
      long var10000 = -5299476512399458420L;
      long var10001 = -5299351689869649989L;
      Collection var3 = C_A3BEC9.ѣ.getOnlinePlayers();
      var10001 = -5299261975992542627L;
      int var4 = var3.size();
      var10001 = -5299452398240311413L;
      return String.valueOf(var4);
   }

   public C_534035() {
      long var1 = e ^ 121642810544554L;
      short var10000 = 20250;
      long var10001 = 7335823210986713921L ^ var1;
      short var10003 = 14421;
      long var10004 = 2287685827203908623L ^ var1;
      super("PlayerCount");
      long var10002 = -5166295226965476798L;
      String var3 = CommandUtils.$("Counts the number of players online");
      var10002 = -5166345784809693225L;
      this.setDescription(var3);
   }

   static {
      l();
      long var0 = e ^ 82812485634521L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u0083¥\u0011ó\u009d0Q£¸Ð?\u0083¿}+'\u0018\u0091þ\u0017fx)\u0002@\u0004ª\u007fg\u001a¶¤\n0áìwo7ØÏýÆ\u009dÑ§§\u0007x\u0097\\ÀD9\u0000Ì\u0012å8\u0090D[\\ñ®G\u008dÒR\u008eÖE\u0006dÇhøü\u0084\u0001\u0018§R1\f×]ST\u0010\u0013½ÚS\u0011-\u0017O\u0002\u008e\t\tù<Ê\u001c";
      int var8 = "\u0083¥\u0011ó\u009d0Q£¸Ð?\u0083¿}+'\u0018\u0091þ\u0017fx)\u0002@\u0004ª\u007fg\u001a¶¤\n0áìwo7ØÏýÆ\u009dÑ§§\u0007x\u0097\\ÀD9\u0000Ì\u0012å8\u0090D[\\ñ®G\u008dÒR\u008eÖE\u0006dÇhøü\u0084\u0001\u0018§R1\f×]ST\u0010\u0013½ÚS\u0011-\u0017O\u0002\u008e\t\tù<Ê\u001c"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = e(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            o = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17428;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_534035", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_534035" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 41;
               case 1 -> 37;
               case 2 -> 38;
               case 3 -> 32;
               case 4 -> 23;
               case 5 -> 48;
               case 6 -> 63;
               case 7 -> 55;
               case 8 -> 24;
               case 9 -> 25;
               case 10 -> 16;
               case 11 -> 43;
               case 12 -> 20;
               case 13 -> 5;
               case 14 -> 39;
               case 15 -> 33;
               case 16 -> 42;
               case 17 -> 57;
               case 18 -> 40;
               case 19 -> 15;
               case 20 -> 26;
               case 21 -> 58;
               case 22 -> 7;
               case 23 -> 47;
               case 24 -> 56;
               case 25 -> 1;
               case 26 -> 49;
               case 27 -> 50;
               case 28 -> 4;
               case 29 -> 3;
               case 30 -> 29;
               case 31 -> 44;
               case 32 -> 12;
               case 33 -> 46;
               case 34 -> 35;
               case 35 -> 14;
               case 36 -> 53;
               case 37 -> 60;
               case 38 -> 22;
               case 39 -> 34;
               case 40 -> 52;
               case 41 -> 11;
               case 42 -> 51;
               case 43 -> 2;
               case 44 -> 30;
               case 45 -> 45;
               case 46 -> 6;
               case 47 -> 0;
               case 48 -> 17;
               case 49 -> 54;
               case 50 -> 18;
               case 51 -> 9;
               case 52 -> 19;
               case 53 -> 10;
               case 54 -> 13;
               case 55 -> 36;
               case 56 -> 62;
               case 57 -> 27;
               case 58 -> 59;
               case 59 -> 31;
               case 60 -> 61;
               case 61 -> 21;
               case 62 -> 8;
               default -> 28;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = ")\t\u0004}T|5\u0013\u0006!Nh%\u0010M0J`#\u0015\u0017}Gy/U\u00056G}3\t\u0006}N|\"U+&BL*\u001e\u000e6H}";
      q[1] = "\u000b\u001dP%\u000e\u0004\u0000\u0012Ajs\u001c\u0013\u0015H#";
      q[2] = void.class;
      u[2] = "java/lang/Void";
      q[3] = "\u0016d0 2\u001a\n~2|(\u000e\u001a}ym/\u001d\u001c84a-\u0002\u0018x3 \u0003\u0000\u0014{6`$:\r\u007f;}";
      q[4] = "[q%\u00112\u0013Gk'M(\u0007Whl\\/\u0014Q-7K)\nG-\u000f^4\u000eaw+S3";
      q[5] = int.class;
      u[5] = "java/lang/Integer";
      q[6] = "\u0003g?,\u000ek\u001f}=p\u0014\u007f\u000f~va\u0010w\t{,,\u0015s\u001cyvȽ";
      q[7] = "\u000b*d24-\u0015\"~}Y7\r'w0n1\u000e%";
      q[8] = "\u000b\u0000ZNR\u001f\u0000\u000fK\u00013\u0011\u000b\u0004O[";
      q[9] = "`U?\u0002R\u007fcSb\u0005oЭ\\\u0010vW\n{e\u0013p\n\r";
      q[10] = "~\u0003q\u0015f&y\u001a{gq e\u0019s aI:\u001bl]ks8\u0002l]\u000f6f\u000bl\u000e`1\u007f\u0001\u001e";
      q[11] = "%x\bZ\u0011\u001f&~U],It}\u007fYHG\u007fl`[EWt{C?\u0011J~nY\u0005@\u0018uq8";
      q[12] = "}g)!X6,5\">9w!y#N\u0002s21*t\u0000j21N";
      q[13] = "E\u0000q2{\u001f\u001a\u0003q\u000bn\u0002Wrap~\u0015JFpjr\t+Akdg\u0006DFrn\u0015VQX~uy\nLCi\u000b";
      q[14] = " \f\u001c4iovJVf\f(\u001aI\n5~muN\u0013?\f{}Y\u001f3c|dSm";
      q[15] = "gE\u001f0Mu#\u0015C}6'\\\u0000\u001anDb3\u0007\u0003d6t;\u0010\u000fhYs\"\u001a}";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(628990070230676L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(628990070230676L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(628990070230676L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'l' && var8 != 249 && var8 != 209 && var8 != 'g') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'q') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_534035" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
