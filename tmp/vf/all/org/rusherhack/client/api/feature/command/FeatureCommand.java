package org.rusherhack.client.api.feature.command;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class FeatureCommand extends Command {
   private final IFeatureConfigurable Ϩ;
   private static final long b = C_D10D50.a(-4890798185020676513L, 906523003699344273L, MethodHandles.lookup().lookupClass()).a(224546882109256L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final Object[] w = new Object[24];
   private static final String[] x = new String[24];

   @Override
   public boolean isHidden() {
      int var10002 = 4 ^ 5;
      return (boolean)(4 ^ 5);
   }

   public FeatureCommand(IFeatureConfigurable var1) {
      long var2 = b ^ 93527004363936L;
      FeatureCommand var10 = this;
      long var13 = -1777634682090007628L;
      String var14 = Command.Ӌ();
      String var10002 = var1.getName().toLowerCase();
      String var10003 = var1.getName();
      short var10004 = 6013;
      long var10005 = 8227963663466127064L ^ var2;
      short var37 = 28156;
      long var10006 = 2684606836296787032L ^ var2;
      super(var10002, "Configure the " + var10003 + " feature");
      this.Ϩ = var1;
      long var30 = -1778165860102421272L;
      long var31 = -1777495466087827023L;
      List var10001 = this.Ϩ.getSettings();
      long var32 = -1778134601316911162L;
      Iterator var9 = var10001.iterator();
      String var4 = var14;

      label55:
      while (true) {
         long var22 = -1777290431319884120L;
         if (!var9.hasNext()) {
            return;
         }

         long var23 = -1777531867118411395L;
         Object var15 = var9.next();

         while (true) {
            Setting var5;
            Setting var16 = var5 = (Setting)var15;
            long var33 = -1778264820376262121L;
            AbstractCommand var6;
            if ((var6 = var16.createCommand(var10)) != null) {
               long var34 = -1777422338119235449L;
               var10.registerSubCommand(var6);
            }

            long var24 = -1777690284766621727L;
            List var17 = var5.getAllSubSettings();
            long var25 = -1778134601316911162L;
            Iterator var11 = var17.iterator();

            while (true) {
               Iterator var18 = var11;

               do {
                  long var26 = -1777290431319884120L;
                  if (!var18.hasNext()) {
                     continue label55;
                  }

                  var18 = var11;
               } while (var4 == null);

               long var27 = -1777531867118411395L;
               Setting var19 = (Setting)var11.next();
               long var35 = -1778264820376262121L;
               var15 = var6 = var19.createCommand(var10);
               if (var4 == null || var4 == null) {
                  break;
               }

               if (var15 != null) {
                  long var36 = -1777422338119235449L;
                  var10.registerSubCommand(var6);
                  if (var4 == null) {
                     label32: {
                        try {
                           var13 = -1778294369668749429L;
                           if (Setting.ԉ()) {
                              var21 = false;
                              break label32;
                           }
                        } catch (class_151 var7) {
                           long var28 = -1777778498812417484L;
                           throw a(var7);
                        }

                        var21 = true;
                     }

                     long var29 = -1777367952673512061L;
                     Setting.Ǭ(var21);
                     return;
                  }
               }
            }
         }
      }
   }

   public IFeatureConfigurable getFeature() {
      long var1 = b ^ 74431667715967L;
      long var10001 = -1977721061405604041L;
      return this.Ϩ;
   }

   static {
      d();
      long var0 = b ^ 109602357131066L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u0015/`eà\u0093\t\u00147\u0006é\\bÄ&æ$t¦ÇV\u00935ß\u0086?\r\u001a\u009b¸\u0019ª r\b2©6Pm\u0096\u008b4dw\u009c\u0082L\u0017\u0004HÙj\u0003\u000f:û\u0083æ¢~ú¯\u009a@";
      int var8 = "\u0015/`eà\u0093\t\u00147\u0006é\\bÄ&æ$t¦ÇV\u00935ß\u0086?\r\u001a\u009b¸\u0019ª r\b2©6Pm\u0096\u008b4dw\u009c\u0082L\u0017\u0004HÙj\u0003\u000f:û\u0083æ¢~ú¯\u009a@"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            g = var9;
            h = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12020;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (x[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 45;
               case 2 -> 19;
               case 3 -> 18;
               case 4 -> 12;
               case 5 -> 39;
               case 6 -> 6;
               case 7 -> 50;
               case 8 -> 34;
               case 9 -> 16;
               case 10 -> 11;
               case 11 -> 31;
               case 12 -> 2;
               case 13 -> 4;
               case 14 -> 51;
               case 15 -> 53;
               case 16 -> 29;
               case 17 -> 59;
               case 18 -> 33;
               case 19 -> 23;
               case 20 -> 52;
               case 21 -> 3;
               case 22 -> 7;
               case 23 -> 54;
               case 24 -> 1;
               case 25 -> 26;
               case 26 -> 36;
               case 27 -> 20;
               case 28 -> 42;
               case 29 -> 41;
               case 30 -> 32;
               case 31 -> 60;
               case 32 -> 55;
               case 33 -> 49;
               case 34 -> 43;
               case 35 -> 21;
               case 36 -> 14;
               case 37 -> 10;
               case 38 -> 37;
               case 39 -> 61;
               case 40 -> 57;
               case 41 -> 48;
               case 42 -> 17;
               case 43 -> 44;
               case 44 -> 22;
               case 45 -> 24;
               case 46 -> 46;
               case 47 -> 5;
               case 48 -> 35;
               case 49 -> 13;
               case 50 -> 27;
               case 51 -> 40;
               case 52 -> 56;
               case 53 -> 0;
               case 54 -> 58;
               case 55 -> 38;
               case 56 -> 62;
               case 57 -> 47;
               case 58 -> 25;
               case 59 -> 30;
               case 60 -> 9;
               case 61 -> 63;
               case 62 -> 28;
               default -> 8;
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

            x[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      w[0] = ";\u0019X\u0014T;'\u0003ZHN/7\u0000\u0011YI<1EL_R:=\u0005X\u0014u+ \u001fVTA";
      w[1] = boolean.class;
      x[1] = "java/lang/Boolean";
      w[2] = "g6d8}){,fdg=k/-u`.mj`yb1i*g8N>{0qwl(K+n{n2l";
      w[3] = "e\u0006a\"A\u0012y\u001cc~[\u0006i\u001f(o_\u000eo\u001ar\"R\u0017cZ`iR\u0013\u007f\u0006c\"P\bg\u0019gbWIL\u0011gxF\u0015o7ia^\u0006d\u0010";
      w[4] = "\u001bXG:(7\u0007BEf2#\u0017A\u000ew50\u0011\u0004Fq;6\u0001XE:\u0013\u0004\u0011KTa('7ENr3%\u0001XAv6'";
      w[5] = void.class;
      x[5] = "java/lang/Void";
      w[6] = "[V\u001a\u0011@M[V\rMLBA\u001d\rSLWFl_\n\u001c";
      w[7] = "O\u007f\u0000|I@Se\u0002 STCfI1W\\Ec\u0013|ZEI#\u00017ZAU\u007f\u0002|XZM`\u0006<_\u001bcb\n?Z[D";
      w[8] = "5yA}X2>vP2%*-qY{";
      w[9] = "fXg\u0004+3xP}KL2iKp\u0011j4";
      w[10] = "Qg\"r\u0005cZh3=dmQc7g";
      w[11] = "\u0004\u000e/@|0\u001a\u00065\u000f\u001e,\u001d\u001b";
      w[12] = "\u0004Uqz*\\\u001cVr\u0014Փ;T\u0017vsb@\\\u0017.\u007fR";
      w[13] = ")L!\u0019\nI1O\"w\u0019T-W9\u001a9I%[,\u0011\u001e.yE ON\u0010:E!\u0010r\u0017;[}KLT;Z\"w";
      w[14] = "CA/7%dE\u0017-u\u0018Ϫy\u001c7?)0\b\\1({";
      w[15] = "+x.B\u0016n*g*\u000ek0hm;\u0016\u00176n\u0000\u007f\u0013\u000f(%by\u0019\b-\u0014";
      w[16] = "\rWH\u001d:RMQ_O\u0000L[AcA|_W[WW\u0000\u001cNR\u0005Q?\u001dQVI,";
      w[17] = "V\"_O\u0017,\u0015\"^\u0010+h\u00026[\fW\u007f\u0015\u0002G\u001d`u\n<S\u0011G\u0012V\"_O\u0017,\u0015\"^\u0010+)\u000e!\u0006\u001cG|_)Aw";
      w[18] = "\u0000\u0010z?\u0004.\u0018\u0013yQƘIPR}6L2XR%:|r\b\u001a\":\u0010'Y\u0012eQ";
      w[19] = "E9&1= C3!4\f\"\u0012.\u0004%|>{lr+kr\u0000drsgB";
      w[20] = "Ms1@M%K%3\u0002p\"w):F\u001fr\b.)E\u0013KKl=WI4L\u007f>[p";
      w[21] = "#-\u0011PJv;.\u0012>]|6\u0016\u0011Zil \u0004\u0018BNp,0\u000e>\ri%b\b\u0001\fv!.u";
      w[22] = "?nP\u0013\u0005X~g\u0010\u0002lҫ\u0002?R\u0017\u0012X?b\u0013\u0012Th";
      w[23] = "\u000ftg1_l\t~`4nh\\h\u007fHQ2Rq?+\u0002n\u0000)\u0003";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(x[var4]);
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = x[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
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
               var12 = n(723793463499933L, 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = x[var4];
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
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(723793463499933L, 0L);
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
                     w[var4] = var19;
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
               var23 = n(723793463499933L, 0L);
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
         if (var8 != 'Q' && var8 != 254 && var8 != 206 && var8 != 'g') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/command/FeatureCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
