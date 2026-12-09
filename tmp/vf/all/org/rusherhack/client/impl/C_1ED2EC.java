package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_2248;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.local.LocalAccess;

@Deprecated
public final class C_1ED2EC extends ʀ<C_7E79E8> {
   private static final long c = C_D10D50.a(209887330376035594L, -4512169486411261886L, MethodHandles.lookup().lookupClass()).a(50406942039880L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[26];
   private static final String[] r = new String[26];

   public C_1ED2EC() {
      long var1 = c ^ 67628709111908L;
      super(CommandUtils.$(d<"b">(21707, 8723799765990565164L ^ var1)), Animation.$(d<"b">(30650, 1465237362475976286L ^ var1)));
   }

   public C_7E79E8 ё(JsonElement var1) {
      long var2 = c ^ 125961676218575L;
      JsonObject var5 = e<"Û">(var1, -2889282439353118009L, var2);
      class_2248 var4 = (class_2248)e<"Û">(
         (class_6883)e<"Û">(
            e<"Û">(
               e<"£">(-2889938320722055087L, var2),
               e<"s">(
                  e<"Û">(
                     e<"Û">(var5, e<"s">(d<"b">(19771, 5460978379601671285L ^ var2), -2890028618590232911L, var2), -2889252715126784295L, var2),
                     -2889823973524167160L,
                     var2
                  ),
                  -2890165334895009556L,
                  var2
               ),
               -2889754422241670593L,
               var2
            ),
            -2889901706160016172L,
            var2
         ),
         -2890526660496602212L,
         var2
      );
      int var6 = e<"Û">(
         e<"Û">(var5, e<"s">(d<"b">(19481, 1056180522568250708L ^ var2), -2890552200506094108L, var2), -2889252715126784295L, var2),
         -2890057016483225713L,
         var2
      );
      return new C_7E79E8(var4, var6);
   }

   static {
      d();
      long var0 = c ^ 23136903806568L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "M}Ö¦'#\u009b\u0001±v_\u0014\u0007^«Ü\u0010ÕCíÜ\u0081½¾Vm~\u009dS\u0011þ¤â";
      int var8 = "M}Ö¦'#\u009b\u0001±v_\u0014\u0007^«Ü\u0010ÕCíÜ\u0081½¾Vm~\u009dS\u0011þ¤â".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[4];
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

                  var6 = "O¥Vÿ¼\u0016\u001d\u0084\u0017ÖÖ± \u0003\u001e\u0096\u0010óHs ê_Iò©3\u0091\"&ð\r\u0010";
                  var8 = "O¥Vÿ¼\u0016\u001d\u0084\u0017ÖÖ± \u0003\u001e\u0096\u0010óHs ê_Iò©3\u0091\"&ð\r\u0010".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String d(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28334;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_1ED2EC", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_1ED2EC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 49;
               case 1 -> 16;
               case 2 -> 55;
               case 3 -> 22;
               case 4 -> 23;
               case 5 -> 56;
               case 6 -> 10;
               case 7 -> 21;
               case 8 -> 62;
               case 9 -> 36;
               case 10 -> 40;
               case 11 -> 61;
               case 12 -> 6;
               case 13 -> 52;
               case 14 -> 35;
               case 15 -> 29;
               case 16 -> 51;
               case 17 -> 26;
               case 18 -> 38;
               case 19 -> 12;
               case 20 -> 63;
               case 21 -> 28;
               case 22 -> 30;
               case 23 -> 43;
               case 24 -> 15;
               case 25 -> 53;
               case 26 -> 2;
               case 27 -> 24;
               case 28 -> 20;
               case 29 -> 18;
               case 30 -> 27;
               case 31 -> 33;
               case 32 -> 14;
               case 33 -> 39;
               case 34 -> 25;
               case 35 -> 4;
               case 36 -> 1;
               case 37 -> 44;
               case 38 -> 34;
               case 39 -> 17;
               case 40 -> 9;
               case 41 -> 7;
               case 42 -> 11;
               case 43 -> 60;
               case 44 -> 19;
               case 45 -> 50;
               case 46 -> 8;
               case 47 -> 32;
               case 48 -> 37;
               case 49 -> 0;
               case 50 -> 3;
               case 51 -> 41;
               case 52 -> 5;
               case 53 -> 58;
               case 54 -> 42;
               case 55 -> 47;
               case 56 -> 46;
               case 57 -> 59;
               case 58 -> 57;
               case 59 -> 54;
               case 60 -> 45;
               case 61 -> 13;
               case 62 -> 31;
               default -> 48;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      q[0] = "I{%upgUa')jsEbl8m`C'#5k\u007fG}+4l<gg+6cfOf,";
      q[1] = "CY\u0003\u000e@\u001eHV\u0012A=\u0006[Q\u001b\b";
      q[2] = "\u001b}U\u007f\u00011\u0017uT4H9\u000b}V\u007f,-\u0017|}=\u00033\u001d|L";
      q[3] = "b|_*gYb|HvkVx7HhkC\u007fF\u001c=8\u0002";
      q[4] = "\u0014'#jC\u0014\u0014'46O\u001b\u000el4(O\u000e\t\u001de}\u0018M";
      q[5] = "\u007f4\u001c\u0014z\u001ba<\u0006[\u001b\u001ea<\u0005\u001b5\u0002";
      q[6] = int.class;
      r[6] = "java/lang/Integer";
      q[7] = "~@f\u0011zM~@qMvBd\u000bqSvWcz%\u0006%\u0017";
      q[8] = "`t\\\u0005\u000f3|n^Y\u0015'lm\u0015H\u00124j(XD\u0010+nh_\u0005>)bkZE\u0019\u0013{oWX";
      q[9] = "xd_\u0006\txtl^M@phd\\\u0006$dte}J\u0004rx\u007f";
      q[10] = "\u001cMK|.^\u001cM\\ \"Q\u0006\u0006\\>\"D\u0001w\tj{\u0007VKS30D-\u001e\u0007jp";
      q[11] = ":l\u0011/l}1c\u0000`\rs:h\u0004:";
      q[12] = "+K3\u0010t\u00157Q1Ln\u0001'Rz]j\t!W \u0010o\r4UzΚ";
      q[13] = "&+\u0001F|}:1\u0003\u001afi*2H\u000bba,7\u0012Fge95HЌ";
      q[14] = "qq0P[^- lH\"\f)),}\u0019[\u007fLd\u001bAWrr%I\u001c\u0000N";
      q[15] = "y{\u0003'!_.=\t_1noiCd S|3R_g\u0004o8\u0004bt^~\u0003";
      q[16] = "sk[=\u0002\ftaM2:_'fuyaL0{Zm:J `\u0007?\u0007Yzq<";
      q[17] = "\u0011\u001fe\u0019\u0014lX@k\u000f(hG\u0000\u0006D\u0019d\u001a@8\u0005K9M|";
      q[18] = "HWO^7A\u0015Z\\N\u000eѩx\bTE1\bD\u000f^S>0IR\u0019\u00133KE\u000fBY\u000e";
      q[19] = "PZ=\u0013dQ\u0007[;\u001b\u001aX\u0007@0\u0010vjS\u0004jM!=PC6\u0014\u007fCU\u0007h\u0005\u001a\u0006\t_=KqOVQ+w";
      q[20] = "b\u0014]NCee\u001eKA{66\u0019s\n:?'e\u0006\u0010\u00154b\u0014@\u0000Da[";
      q[21] = "\u0010Y\u0003w=\u0019\u0015\u001d]fX\u0002GZ\u0005s40\u0013\u001cU.igPL\u001f/eZC\u0016\u000e\u0014b\u0018LE\u0000jg\\\u0012Te";
      q[22] = "]Vk8=Q\u001cZszLC\u0001Zu&\u001b\u0011Y\u000e.wL\u0017\u0006Zu4 @\u0007\\}";
      q[23] = "\u0001zh2d8D)l1\u001at?:c(!e\u0002)99\u001a\"U:2o'1\u000f+\t";
      q[24] = "F#C!(M\u0005\"NaJO\u0015n,f ZC/\u0011uzKx+]{u\u0018D,Wmz ";
      q[25] = "s\u0007,\u0006Y1t\r:\tab'\n\u0002B#v-\u0010\fS\u0003`!\nK\u0007Pbw\u0014&DQo7v";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(839454593609904L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(839454593609904L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(839454593609904L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 237 && var8 != 195 && var8 != 163 && var8 != 'z') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 163) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_1ED2EC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
