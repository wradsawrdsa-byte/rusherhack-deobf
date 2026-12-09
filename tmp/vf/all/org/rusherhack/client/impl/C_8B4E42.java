package org.rusherhack.client.impl;

import com.mojang.datafixers.util.Either;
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
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class C_8B4E42 extends TextHudElement {
   private static final long e = C_D10D50.a(6642580948496053627L, 7173323656898511878L, MethodHandles.lookup().lookupClass()).a(22496229195957L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[33];
   private static final String[] u = new String[33];

   @Override
   public String getText() {
      long var1 = e ^ 75677102822036L;
      long var10000 = -5300188325958651423L;
      long var10001 = -5300614571630394106L;
      class_638 var3 = Globals.mc.field_1687;
      var10001 = -5300188325958651423L;
      long var10002 = -5299743502187760786L;
      var10002 = -5299936839772766324L;
      class_2338 var10 = Globals.mc.field_1724.method_24515();
      var10002 = -5300571629335734979L;
      class_6880 var4 = var3.method_23753(var10);
      var10001 = -5300320386956187466L;
      Either var5 = var4.method_40229();
      Function var12 = var0 -> {
         long var1x = e ^ 12244436349063L;
         long var10001x = 1471919301984657336L;
         class_2960 var10000x = var0.method_29177();
         var10001x = 1469106753008961317L;
         return var10000x.toString();
      };
      Function var17 = var0 -> {
         long var1x = e ^ 56950357821504L;
         long var10001x = 7829241225631227887L;
         String var10000x = String.valueOf(var0);
         short var3x = 21821;
         long var10002x = 7485039043640460401L ^ var1x;
         return "[unregistered " + var10000x + "]";
      };
      long var10003 = -5299882605834083692L;
      String var6 = (String)var5.map(var12, var17);
      var10002 = -5300252617255014027L;
      String var13 = C_78E698.ġ("=");
      var10002 = -5299983348844785398L;
      String[] var7 = var6.split(var13);
      int var20 = 4 ^ 5;
      String var8 = var7[4 ^ 5];
      var10001 = -5300403281990894323L;
      return StringUtils.toTitleCase(var8);
   }

   public C_8B4E42() {
      long var1 = e ^ 31389731969223L;
      short var10000 = 25718;
      long var10001 = 7995502948132087230L ^ var1;
      short var10003 = 215;
      long var10004 = 6449216329775087902L ^ var1;
      super(C_78E698.ġ("E<h8b"));
      long var10002 = -4889891078146551518L;
      String var3 = BindManagerBase.$("The biome the player is currently in");
      var10002 = -4890759418161561826L;
      this.setDescription(var3);
   }

   static {
      l();
      long var0 = e ^ 113174111698552L;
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
      String var6 = "$0_À73\u00adv\u0017\u0085v\u0094\u0000\u000bJ$@Q«ô0éÒ\u009aJûÒ'T\u0092«0çµm\u0081r\u008d¤G\u0098ÙÈÛhR{ D\u009cäå\b'\u0094\u009ff6\u0001Ê½u\u00896\u001bÌkHÃ°_y¯\u001e¬M\u008cô\u001aOÞ Fç8ùð¬½\u0011I\u0013Ê'15Hz\u0091Û1½¡DôÚ¤ìÕï{;)\r";
      int var8 = "$0_À73\u00adv\u0017\u0085v\u0094\u0000\u000bJ$@Q«ô0éÒ\u009aJûÒ'T\u0092«0çµm\u0081r\u008d¤G\u0098ÙÈÛhR{ D\u009cäå\b'\u0094\u009ff6\u0001Ê½u\u00896\u001bÌkHÃ°_y¯\u001e¬M\u008cô\u001aOÞ Fç8ùð¬½\u0011I\u0013Ê'15Hz\u0091Û1½¡DôÚ¤ìÕï{;)\r"
         .length();
      char var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15852;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_8B4E42", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_8B4E42" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 32;
               case 1 -> 7;
               case 2 -> 25;
               case 3 -> 47;
               case 4 -> 22;
               case 5 -> 59;
               case 6 -> 19;
               case 7 -> 58;
               case 8 -> 42;
               case 9 -> 31;
               case 10 -> 44;
               case 11 -> 1;
               case 12 -> 29;
               case 13 -> 45;
               case 14 -> 41;
               case 15 -> 16;
               case 16 -> 14;
               case 17 -> 54;
               case 18 -> 36;
               case 19 -> 37;
               case 20 -> 43;
               case 21 -> 57;
               case 22 -> 38;
               case 23 -> 21;
               case 24 -> 12;
               case 25 -> 28;
               case 26 -> 8;
               case 27 -> 11;
               case 28 -> 20;
               case 29 -> 61;
               case 30 -> 35;
               case 31 -> 4;
               case 32 -> 60;
               case 33 -> 53;
               case 34 -> 5;
               case 35 -> 33;
               case 36 -> 39;
               case 37 -> 63;
               case 38 -> 52;
               case 39 -> 40;
               case 40 -> 51;
               case 41 -> 0;
               case 42 -> 2;
               case 43 -> 18;
               case 44 -> 15;
               case 45 -> 50;
               case 46 -> 34;
               case 47 -> 27;
               case 48 -> 49;
               case 49 -> 24;
               case 50 -> 10;
               case 51 -> 26;
               case 52 -> 13;
               case 53 -> 55;
               case 54 -> 17;
               case 55 -> 48;
               case 56 -> 23;
               case 57 -> 9;
               case 58 -> 30;
               case 59 -> 6;
               case 60 -> 46;
               case 61 -> 62;
               case 62 -> 3;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "G\u0012h[\u000e6G\u0012\u007f\u0007\u00029]Y\u007f\u0019\u0002,Z(.LUo";
      q[1] = "=\u0013>oyc6\u001c/ \u0004{%\u001b&i";
      q[2] = "i{mw7\ri{z+;\u0002s0z5;\u0017tA,jhU";
      q[3] = "\u007flF[eZ\nLMTt\u0015wT^S}\\\u001f";
      q[4] = ",Q|;K`,QkgGo6\u001akyGz1k?!\u0010";
      q[5] = "\u001f\u001f6tO[\u001f\u001f!(CT\u0005T!6CA\u0002%pi\u0011\n";
      q[6] = "C\u0005NR\tCJ\u000bM\u001bJHA\u001eB\u001a\rTE\u0018PR\u0011XI\u0006\r9\rXH\u000fQ";
      q[7] = "F[\u0015\"OeXS\u000fm\u0007eBY\u0017*\u000e~\u0002|\u0016-\u0002dEU\r";
      q[8] = "<&rrA!7)c= /<\"gg";
      q[9] = "sk\u0019S:Ssk\u000e\u000f6\\i \u000e\u00116InQ^Lg";
      q[10] = "\n\u001f$6A\u007f\n\u001f3jMp\u0010T3tMe\u0017%f+\u0014";
      q[11] = "\u0018v\u0018`b[\u0018v\u000f<nT\u0002=\u000f\"nA\u0005LZv7\u0002";
      q[12] = "6C\u001fE\u000f@*Y\u001d\u0019\u0015T:ZV\b\u0012G<\u001f\r\u001f\u0014Y*\u001f+\u001f\u000f\\7V-\u001f\u0014Y*";
      q[13] = "3,\u001ek[\u000e/6\u001c7A\u001a?5W&E\u001290\rk@\u0016,2WĹ";
      q[14] = "9\u000f9\u0016\u0003h%\u0015;J\u0019|5\u0016p[\u001dt3\u0013*\u0016\u0010m?S\u0019T\u001e\u007f7\u0011-";
      q[15] = "#LOd\u000ea?VM8\u0014u/U\u0006)\u0010})P\\d\u001dd%\u0010N/\u001d`9LMd\u0014a(\u0010`?\u0018Q [E/\u0012`";
      q[16] = void.class;
      u[16] = "java/lang/Void";
      q[17] = "6^\u0002=\u001c:*D\u0000a\u0006.:GKp\u0001=<\u0002\u0007z\u0000+wn\f}\n\u00028B\u0004t\u000b=\u001bM\u0016v";
      q[18] = ")\u000bM\u0010:\u0017fKYp?\n3VJp:N,WH\u0015u\u000e87\f@u\u0015n]H\u00025\u000eW";
      q[19] = "\u001aRO3j\u0003LYR?\u000e\u0000LDI=b2\u001b\u0004\u0014c3e\u001aAB!n^Q\u0006\u0014f\u000e";
      q[20] = "\u001a{9'\u0000\\B\u007f=$r^Oa\u0004sKYD!i!N\u0005\u001b\u00199w\u0010Y\u001etkrL\u0006&$vv\u0013J]}?qJ;";
      q[21] = "rt7\u0002\u0014$=4#b\u0014(h5!%\u0004A1:t\u0003\u001b:hssZj?03,\u001c\u000fpp'L";
      q[22] = "G!t\u001f(nC,*\u0000F:\u0018*/\u0001\u0011mF}wm}>\u001f./\u000b+5\u0002\"";
      q[23] = "r\u001asf#n|GuuGwv\u0007Uq<ga\u001aa`&k}{g <le\u001e(`(\fq\u001dzd?6b@%\u007fG";
      q[24] = "kdd;pYk*g\u0005gB]gdd}J\u0006e\"~{[c*bj\u001b";
      q[25] = ",W\u001e,8Z(Z@3V\u000es\\E2\u0001Y,\u0001\u001e^iYo_C''Q)O";
      q[26] = "kO9quU%G\u007fa\u0017I9\n$x{{nM{\",,o\u000f/dw\u0017$Hy#\u0017\u001cm\u0007'zo]m\u001c:\u001f";
      q[27] = "\"\u001d$}\u001d<-H~\"!rI\b|:A ,G<.! u\r ?Do5\u0019@";
      q[28] = ";\u001fP<\u000f7i\u0018F=b;l:M&\u0006*@\u000fW7b97\u001dL$\u0007vw\t,$^<k\u0018Ik\u001e(\u000b";
      q[29] = "4\u007f,=TLu\u007f7 1Qi:=9]c8~gd\u000048$`7CS` d41";
      q[30] = "\bvBU\u0018YH6HY{ŉ93\u0012P\u001b\u001e\\|RD{\u001e\u00056NU\u001eQE\".";
      q[31] = "X%\u0018K<(\t\"\u0003\u0018Y4\u0002ZT\u0015f#\u0007`P\u00188<";
      q[32] = "kF\u000e}j.2Q\u0006n\u0018;?\\\u001fft\th\u0011F>'^?_\u0005?s\"?\u0011\u0006\u0001";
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
               var12 = T(606579916048236L, 0L);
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
               var23 = T(606579916048236L, 0L);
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
               var23 = T(606579916048236L, 0L);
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
         if (var8 != 205 && var8 != 202 && var8 != 'd' && var8 != 212) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_8B4E42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
