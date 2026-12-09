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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public final class C_24AC8F extends Command {
   private static final long b = C_D10D50.a(-6893327625793075666L, 3927070568029738214L, MethodHandles.lookup().lookupClass()).a(271604745901865L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[32];
   private static final String[] i = new String[32];

   @CommandExecutor
   private String ȗ() {
      long var1 = b ^ 67870590917180L;
      long var10000 = -2055822252439936970L;
      String var9 = C_BA455E.ɖ();
      long var10001 = -2055120929245484670L;
      long var10002 = -2055268684740027189L;
      C_C0940A var16 = C_D4316F.π.Ū();
      var10002 = -2055629600508933558L;
      List var17 = var16.ҽ();
      var10002 = -2055039063784992993L;
      Iterator var4 = var17.iterator();
      String var3 = var9;

      while (true) {
         var10001 = -2055249967468625565L;
         if (!var4.hasNext()) {
            break;
         }

         var10001 = -2054929046184761814L;
         IModule var8;
         IModule var10 = var8 = (IModule)var4.next();

         label46: {
            label37: {
               try {
                  var10001 = -2054898103482277063L;
                  ModuleCategory var11 = var10.getCategory();
                  var10001 = -2055356156149686503L;
                  var12 = var11.equals(ModuleCategory.CLIENT);
                  if (var3 == null) {
                     break label37;
                  }

                  if (var12) {
                     continue;
                  }
               } catch (class_151 var7) {
                  var10001 = -2055090750344010437L;
                  throw a(var7);
               }

               try {
                  var13 = var8;
                  if (var3 == null) {
                     break label46;
                  }

                  var12 = var8 instanceof IToggleable;
               } catch (class_151 var6) {
                  var10001 = -2055090750344010437L;
                  throw a(var6);
               }
            }

            if (!var12) {
               continue;
            }

            var13 = var8;
         }

         IToggleable var14 = (IToggleable)var13;
         int var24 = 5 >> 3;
         boolean var10003 = true;
         var10002 = -2055442837228415801L;
         var14.setToggled((boolean)var24);
         if (var3 == null) {
            break;
         }
      }

      short var15 = 12575;
      var10001 = 7499337209326506522L ^ var1;
      var10001 = -2054798710753278422L;
      return C_78E698.ġ("S:`2k0cuh3auf9kuj:c k0t");
   }

   public C_24AC8F() {
      long var1 = b ^ 110042107874124L;
      short var10003 = 17202;
      long var10004 = 2430701765346439494L ^ var1;
      String var3 = C_78E698.ġ("w4i<d");
      short var8 = 814;
      long var10005 = 8838347635227849054L ^ var1;
      super(var3, "Turn off all modules");
      int var4 = 1;
      String[] var10001 = new String[2];
      var4 = (boolean)1;
      var4 = 5 >> 3;
      boolean var11 = true;
      short var9 = 8315;
      var10005 = 273951963891257868L ^ var1;
      var10005 = -5617190660753287334L;
      var10001[var4] = C_78E698.ġ("4k9h3a");
      var4 = 2 ^ 3;
      int var14 = 2 ^ 3;
      short var10 = 1122;
      var10005 = 9210007661528741396L ^ var1;
      var10005 = -5618125564289894634L;
      var10001[var4] = "disable";
      b<"è">(this, var10001, -5617990730363991150L, var1);
   }

   static {
      d();
      long var0 = b ^ 83054401828628L;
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
      String var6 = "¨ZÙg\u009f \u0098\\«ºU\u0015\u0000Òº*0&Ì\u009bK\u008b\u001f\u0090\u0000\u0088n\rìu\u007f/Ô\u009f\u0093r5÷Ò@¯\u008bÿeÙ\u0080ÚÌK÷x¤Ù\u0002ôo\u009eq\u0083\u007f©÷Â\fQ\u0010óígö\u0089P\u0000\u0083b\u008d\u007fO*\u0012SK";
      int var8 = "¨ZÙg\u009f \u0098\\«ºU\u0015\u0000Òº*0&Ì\u009bK\u008b\u001f\u0090\u0000\u0088n\rìu\u007f/Ô\u009f\u0093r5÷Ò@¯\u008bÿeÙ\u0080ÚÌK÷x¤Ù\u0002ôo\u009eq\u0083\u007f©÷Â\fQ\u0010óígö\u0089P\u0000\u0083b\u008d\u007fO*\u0012SK"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[5];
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

                  var6 = "ÿàaEÔÆÊOÀF\u0001çÛ\u0090K:0\u007f9[ZÌxF|G\u008fQ,Jll¹ \u0097§bêK\u009e\u0015H{=Ïnæ\u0082Æ\u0093Ç7wßdûÕS¦èQ\u0093!\u008b[";
                  var8 = "ÿàaEÔÆÊOÀF\u0001çÛ\u0090K:0\u007f9[ZÌxF|G\u008fQ,Jll¹ \u0097§bêK\u009e\u0015H{=Ïnæ\u0082Æ\u0093Ç7wßdûÕS¦èQ\u0093!\u008b[".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16505;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_24AC8F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_24AC8F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 55;
               case 2 -> 13;
               case 3 -> 17;
               case 4 -> 12;
               case 5 -> 59;
               case 6 -> 44;
               case 7 -> 49;
               case 8 -> 23;
               case 9 -> 37;
               case 10 -> 56;
               case 11 -> 3;
               case 12 -> 29;
               case 13 -> 45;
               case 14 -> 32;
               case 15 -> 62;
               case 16 -> 2;
               case 17 -> 38;
               case 18 -> 19;
               case 19 -> 9;
               case 20 -> 40;
               case 21 -> 34;
               case 22 -> 47;
               case 23 -> 15;
               case 24 -> 8;
               case 25 -> 18;
               case 26 -> 63;
               case 27 -> 0;
               case 28 -> 6;
               case 29 -> 31;
               case 30 -> 50;
               case 31 -> 36;
               case 32 -> 21;
               case 33 -> 27;
               case 34 -> 41;
               case 35 -> 48;
               case 36 -> 42;
               case 37 -> 54;
               case 38 -> 14;
               case 39 -> 5;
               case 40 -> 60;
               case 41 -> 10;
               case 42 -> 43;
               case 43 -> 61;
               case 44 -> 30;
               case 45 -> 28;
               case 46 -> 11;
               case 47 -> 33;
               case 48 -> 53;
               case 49 -> 20;
               case 50 -> 1;
               case 51 -> 51;
               case 52 -> 25;
               case 53 -> 52;
               case 54 -> 24;
               case 55 -> 22;
               case 56 -> 26;
               case 57 -> 16;
               case 58 -> 46;
               case 59 -> 57;
               case 60 -> 58;
               case 61 -> 35;
               case 62 -> 4;
               default -> 39;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "\rZ\u001b++\u0010\u0011@\u0019w1\u0004\u0001CRf5\f\u0007F\b+8\u0015\u000b\u0006\u001a`8\u0011\u0017Z\u0019+4\n\u0006]\u0010`w(\rL\ti<&\u0003\\\u0019b6\u0017\u001b";
      h[1] = "\u0013\u00000\u000bzn\u000f\u001a2W`z\u001f\u0019yFgi\u0019\\>K|~\u000e\u00146FmhR;\u0003Jo|\u0010\u00176Gd~";
      h[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      h[3] = void.class;
      i[3] = "java/lang/Void";
      h[4] = "\u001e\u001a\u0001\f\u001ev\u0002\u0000\u0003P\u0004b\u0012\u0003HA\u0000j\u0014\u0006\u0012\f\u0005n\u0001\u0004H\u0098";
      h[5] = "+X(\u0013g\u0013 W9\\\u001a\u000b3P0\u0015";
      h[6] = "cj1r$\u001d\u007fp3.>\tosx?:\u0001iv\"r?\u0005|tx˝";
      h[7] = "l.1|#Pr&+3ALu;";
      h[8] = "3yS.[\u000e-qIa<\u000f<jD;\u001a\t";
      h[9] = "m\u0007b\u001f0xf\bsPQvm\u0003w\n";
      h[10] = "9\u001f'\u0010_*%\u0005%LE>5\u0006n]A63\u00034\u0010D2&\u0001nł";
      h[11] = ".:\u0005\u001bV\u00072 \u0007GL\u0013\"#LVH\u001b$&\u0016\u001bE\u0002(f\u0004PE\u00064:\u0007\u001bI\u001d%=\u000eP\n;\f'\u0006@H\u0017";
      h[12] = "IUF\"C}UOD~YiEL\u000fo]aCIU\"Ѯ";
      h[13] = "a\u001b\u0004~\u0006{}\u0001\u0006\"\u001com\u0002M3\u0018gk\u0007\u0017~\u001dc~\u0005MΫ";
      h[14] = "fpk\u007fcVfp|#oY|;|=oL{J.d?";
      h[15] = "\u0018Ti)[L\u0004NkuAX\u0014M dEP\u0012Hz)HI\u001e\b{s@U\u0004\bGsLT\"RgkZ";
      h[16] = "\u0019\u0013+Q5i\u0005\t)\r/}\u0015\nb\u001c(n\u0013O/\u0010*q\u0017\u000f(Q\u0006~\u0005\u0015>\u001e$h5\u000e!\u0012&r\u0012";
      h[17] = "km1W\u001c[\u001eM:X\r\u0014cU)_\u0004]\u000b";
      h[18] = "\u001cbX\n,X\u0007/Hg\u000bx>\u001es;@_N>X\u000b$D\u0003.";
      h[19] = "\f>\u0003m%w\u00045\u0004\u0010;v\u0002\u0010\u0002\u007f/\u007f\u0013 e); \f \u001bt+}\u001dL_ .tD7\u0018/?t~";
      h[20] = " HuV\rP~F6\tiɰ\u001bJrZ\u0003\u0016zM4M\u0007.";
      h[21] = "\r\u001a(g\u001fO\u0003\u0003!|`]dVzq\nI\u0005Q<f\u000eqXW,pX\u0010_\u0011;t`";
      h[22] = "\u001cdJ~\u001fz\u001be\\g!ҳ ;\u000by_`F~Z{]\u0006";
      h[23] = "\u0006pXK(c]t\\DUh\u0000rhJ4h\u0017sZ.?z\n|_D5c\u001d\"!\u0014eo\u0003$ZSj~\u0003\u001e";
      h[24] = "\u0011\u0000E-\u0011yF\u0006Uzu$BKF\u001dK>\u001f\u0003C \u001as\u0017I:";
      h[25] = "\u0007\u0000\b`6\fBQ\nbP\u000bF]\rw,\r@0I%/Z^\u000b\u001e#?\r:";
      h[26] = "\u001bgxTML\\v5\u0016'ĝ$2yFM\fE5?QI4\u00183/G\u001fU\u001fu8C'";
      h[27] = "w/9)%e'zq8Ol*9K!3n(\"z9O`v(m$+{;8\u0000";
      h[28] = "3{\n'-(d}\u001apIsd;3z9o\ry\u000e,;\u007fs$\u001eq*\u0013";
      h[29] = "\"q{9\u0000Twlvlxō\u0012)~-\u0000\u0011n.\u007f;\u0019/";
      h[30] = "H%\u0002]\u001d\u0015\u0002/\u0007\u0007cDy%S\r\u000eU@|Q\u0003\u0006-\u0010q\u0000\u000e\u001b\u0014Is\u000e\u0006c";
      h[31] = "u\u0018zV\r\u0014 \u0005w\u0003uΧELyT\u0010\u0017>\u0019dYE";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(691800421916339L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(691800421916339L, 0L);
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
                     h[var4] = var19;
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
               var23 = n(691800421916339L, 0L);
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
         if (var8 != 218 && var8 != 'g' && var8 != 255 && var8 != 'b') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_24AC8F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
