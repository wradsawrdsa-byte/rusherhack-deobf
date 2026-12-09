package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_6880;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.local.LocalAccess;

public final class C_BA48D5 extends TextHudElement {
   private static final long e = C_D10D50.a(3089217891259800290L, -5044149933674511573L, MethodHandles.lookup().lookupClass()).a(3375956108539L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[32];
   private static final String[] u = new String[32];

   @Override
   public String getText() {
      long var1 = e ^ 74811378848350L;
      long var10000 = -5300503018628548723L;
      String[] var10 = C_3677EA.Ϸ();
      short var10001 = 2159;
      long var10002 = 7833900582654669110L ^ var1;
      var10002 = -5300667107967510999L;
      String var8 = "Clear";
      String[] var3 = var10;

      label44: {
         label39: {
            try {
               var10000 = -5300313207844352962L;
               var12 = WorldUtils.isThundering();
               if (var3 != null) {
                  break label39;
               }

               if (var12) {
                  break label44;
               }
            } catch (class_151 var7) {
               long var22 = -5300202001361875011L;
               throw b(var7);
            }

            var10000 = -5299735920871977376L;
            var12 = WorldUtils.isRaining();
         }

         if (var12) {
            var10000 = -5300324224649924904L;
            class_2338 var5 = e<"M">(e<"G">(Globals.mc, -5299796223498434329L, var1), -5299898350667269228L, var1);

            label27: {
               try {
                  var10000 = -5300324224649924904L;
                  class_6880 var17 = e<"M">(e<"G">(Globals.mc, -5300598492388098156L, var1), var5, -5300551716336730889L, var1);
                  long var26 = -5299988802130372379L;
                  class_1959 var18 = (class_1959)var17.comp_349();
                  var10002 = -5300324224649924904L;
                  if (e<"M">(var18, var5, e<"M">(e<"G">(Globals.mc, -5300598492388098156L, var1), -5300433702226479855L, var1), -5299860036393791678L, var1)) {
                     short var21 = 413;
                     long var29 = 9214385963959351494L ^ var1;
                     long var30 = -5300667107967510999L;
                     var20 = "Raining";
                     break label27;
                  }
               } catch (class_151 var6) {
                  long var25 = -5300202001361875011L;
                  throw b(var6);
               }

               short var19 = 28224;
               long var27 = 7438738118323509016L ^ var1;
               long var28 = -5299674624369394379L;
               var20 = "Snowing";
            }

            var8 = var20;
         }

         return var8;
      }

      short var14 = 15927;
      long var23 = 4132748318587930475L ^ var1;
      long var24 = -5299674624369394379L;
      String var9;
      return var9 = "Thundering";
   }

   public C_BA48D5() {
      long var1 = e ^ 122978352905809L;
      short var10001 = 2783;
      long var10002 = 5112938977247764362L ^ var1;
      super("Weather");
   }

   static {
      l();
      long var0 = e ^ 128757902770260L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u008fÅå\u0014£<!ÿ¢Ï\u0013ïÐ#°¡Õ\u0099é;\u0013ùåÊéSÁjèÁ\u0086?\u0010(wù\u0086\u0013\u0015\u008cO\u000bBßx>ï\u001fD\u00107%ÅWgb®j5²Ø\fC\u0016\r¦";
      int var8 = "\u008fÅå\u0014£<!ÿ¢Ï\u0013ïÐ#°¡Õ\u0099é;\u0013ùåÊéSÁjèÁ\u0086?\u0010(wù\u0086\u0013\u0015\u008cO\u000bBßx>ï\u001fD\u00107%ÅWgb®j5²Ø\fC\u0016\r¦"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\\¡#\u0006«\u0002Ë\u0096ùUôß¢%²È ±ßL1\r\u001a\u0017º©ýöÑ\rN¿ÜÍ|G¯\u009fË\u009aªÏåÒØ\u0087Ì°a";
                  var8 = "\\¡#\u0006«\u0002Ë\u0096ùUôß¢%²È ±ßL1\r\u001a\u0017º©ýöÑ\rN¿ÜÍ|G¯\u009fË\u009aªÏåÒØ\u0087Ì°a".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20270;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_BA48D5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_BA48D5" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 21;
               case 2 -> 32;
               case 3 -> 58;
               case 4 -> 10;
               case 5 -> 56;
               case 6 -> 51;
               case 7 -> 1;
               case 8 -> 44;
               case 9 -> 5;
               case 10 -> 27;
               case 11 -> 37;
               case 12 -> 39;
               case 13 -> 45;
               case 14 -> 24;
               case 15 -> 41;
               case 16 -> 3;
               case 17 -> 20;
               case 18 -> 49;
               case 19 -> 8;
               case 20 -> 12;
               case 21 -> 40;
               case 22 -> 31;
               case 23 -> 33;
               case 24 -> 15;
               case 25 -> 50;
               case 26 -> 16;
               case 27 -> 19;
               case 28 -> 17;
               case 29 -> 22;
               case 30 -> 23;
               case 31 -> 52;
               case 32 -> 63;
               case 33 -> 18;
               case 34 -> 29;
               case 35 -> 34;
               case 36 -> 38;
               case 37 -> 9;
               case 38 -> 43;
               case 39 -> 60;
               case 40 -> 47;
               case 41 -> 42;
               case 42 -> 36;
               case 43 -> 46;
               case 44 -> 54;
               case 45 -> 61;
               case 46 -> 26;
               case 47 -> 6;
               case 48 -> 13;
               case 49 -> 25;
               case 50 -> 53;
               case 51 -> 2;
               case 52 -> 7;
               case 53 -> 0;
               case 54 -> 62;
               case 55 -> 4;
               case 56 -> 48;
               case 57 -> 30;
               case 58 -> 55;
               case 59 -> 59;
               case 60 -> 35;
               case 61 -> 14;
               case 62 -> 28;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "\u001e2A\u001fKx\u001e2VCGw\u0004yV]Gb\u0003\b\u0003\t\u001e!";
      q[1] = "\u0018[`\u0012jO\u0013Tq]\u000bA\u0018_u\u0007";
      q[2] = "\\\u0012{OR;\\\u0012l\u0013^4FYl\r^!A(8U\t";
      q[3] = "\u0018j\b|#x\u0018j\u001f /w\u0002!\u001f>/b\u0005PNa})";
      q[4] = "\u007f|4'(6\u007f|#{$9e7#e$,bFq0pf";
      q[5] = int.class;
      u[5] = "java/lang/Integer";
      q[6] = boolean.class;
      u[6] = "java/lang/Boolean";
      q[7] = "]bfS\u001fP]bq\u000f\u0013_G)q\u0011\u0013J@X!LB";
      q[8] = "}ujZS\u0003aoh\u0006I\u0017ql#\u0017M\u001fwiyZ@\u0006{)x\u0000H\u001aa)Z\u001bS\u001avRy\u001dM\u0005";
      q[9] = "\u0000U\u0001 \u001f\u001f\u001cO\u0003|\u0005\u000b\fLHm\u0001\u0003\nI\u0012 \f\u001a\u0006\t\u0013gC\u001d\u0006I\u0002a\u001aD8N\bj\u0002\u001d9N\u0003y%\u000b\u0001C\nk\u001f(\u000eT\u0003";
      q[10] = "\u001b5\n\u0015m\u000e\u0010:\u001bZ\u0010\u0016\u0003=\u0012\u0013";
      q[11] = "8\u0019_\u001epD$\u0003]BjP4\u0000\u0016SmC2EMDk]$EnUpB>\u0004V";
      q[12] = "{V^\u0017\u001c9{VIK\u00106a\u001dIU\u0010#fl\u001c\nI";
      q[13] = "L1QC>!P+S\u001f$5@(\u0018\u000e =F-BC%9S/\u0018ҳ";
      q[14] = "!\u0002~\b]@T\"u\u0007L\u000f):f\u0000EFA";
      q[15] = " \u001f\trE\u0000<\u0005\u000b._\u0014,\u0006@?[\u001c*\u0003\u001arV\u0005&C)0X\u0017.\u0001\u001d";
      q[16] = "^\u0011\u001ct'\u0012B\u000b\u001e(=\u0006R\bU99\u000eT\r\u000ft<\nA\u000fUƊ";
      q[17] = "o>+\u000b>4o><W2;uu<I2.r\u0004n\u0010b";
      q[18] = "\u0018W&_EPN\u0002(>L\nMFN\u0005\u001b\\(\u0007'\u0003\\R\u0010\u0006(PNm";
      q[19] = "l\u000e@\t\u0017Jh\u000e\u0001NjD8\u001d\u0011\u0011\u0006vo]LOW!o\u0002\u0015N[Z6\u0002\u0010Jj";
      q[20] = "\u0004\u001d^lMbRQ\u0014z7lR_\u0004r[^\u0004\u0012U/\b\t\u0005@\u0000-\u0006r\\@\u0005)72YJ\u000evI9X^X\u0015\u000bu\u0000L\u001c,\ro@\u001dd";
      q[21] = "*\u00079(\u0006wg\u0001<fycv\b7{.4(_o\u0017@b&\u001a.|Dbg]";
      q[22] = "D1N(?\u001a\u0014-\u001do[\u0010\u0002\rNs=\u0010\u001f8'.'N\u0016/\u001e(=\u000eGW";
      q[23] = "O\u0005Q[}X\u001f\u0015Y\u0017\u0001\u0012q[\fO8\\\u0010\u0014UXj>N\u0001\u0000\u001fc_\u0001X\u0017M\u0001";
      q[24] = "-\u000fr\u000e\u001c-e\u0004|\u0000 c\u001d\u0001f\u0000\u0019-|N?\u0017KO\"[jPB.m\u0002}\u0002 ";
      q[25] = "R\\lW\u000b9\u001fZi\u0019t-\u000eSb\u0004#zQ\u000e9hD&\u000eU9\u0014N,\f\u0007";
      q[26] = "\u0019\u0000N\u0016P'\u0013\nLDo>D\u0019O\u001a\u0003\f\u0013^\u0010@T[\u0013\u0006KE^ J\u0006NAok@ZN\u001fR=\u0015T/";
      q[27] = "t\u0005:=\u000f\u0003}D:\u007ft\u0383EVe}\u000b\u0003}B x\u001e|";
      q[28] = "B{o\ry[Hqm_FB\u001fbn\u0001*pB 7[F\u001c\u0014wd\u00058\u0017\u0015c2f";
      q[29] = "n4u\u007f\u0011.\u007fm{8(plQ8\"B*x+u$Gd";
      q[30] = "z%\u0012G\u000eU*9A\u0000j_<\u001f\u001b\u0000\fR*9\u001a\u001b\u0005>{?D\u0012\u0012\u0007}%\u0004Cj";
      q[31] = "?\u0005cjpn8Rc<KyU\u0002m'{a%Yxi&\u0013>\u0000ve9ce\u001588K";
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
               var12 = T(118939810114486L, 0L);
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
               var23 = T(118939810114486L, 0L);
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
               var23 = T(118939810114486L, 0L);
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
         if (var8 != 'G' && var8 != 237 && var8 != 198 && var8 != 225) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_BA48D5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
