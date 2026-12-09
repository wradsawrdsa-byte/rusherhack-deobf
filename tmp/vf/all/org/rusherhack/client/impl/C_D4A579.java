package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_5913;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_D4A579 extends class_5913 {
   private static final long a = C_D10D50.a(-4858620478966992393L, -2597955363863155932L, MethodHandles.lookup().lookupClass()).a(152036277582414L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[28];
   private static final String[] f = new String[28];

   public C_D4A579(Module_A06682 var1) {
   }

   public List<String> method_34229(String var1) {
      long var2 = a ^ 6300125062414L;
      long var10000 = 6678954892237098616L;
      Setting[] var4 = C_0737C0.ʋ();
      Object var10;
      Object var13 = var10 = super.method_34229(var1);

      int var19;
      label39: {
         label38: {
            try {
               long var18 = 6679390692636570171L;
               var14 = var13.size();
               var19 = 3 & 5;
               int var10003 = 3 & 5;
               if (var4 == null) {
                  break label39;
               }

               if (var14 != var19) {
                  break label38;
               }
            } catch (class_151 var8) {
               long var10001 = 6679217754858241583L;
               throw a(var8);
            }

            long var39 = 6678839160975363597L;
            String var10002 = (String)var10.getFirst();
            var39 = 6679123384382793115L;
            Stream var26 = var10002.lines();
            var39 = 6679873354829974147L;
            var10 = new ArrayList(var26.toList());
         }

         var14 = 0;
         boolean var27 = true;
         var19 = 0;
      }

      int var5 = var19;

      while (true) {
         long var28 = 6679390692636570171L;
         if (var14 >= var10.size()) {
            int var10009 = 4 ^ 5;
            int var10011 = 4 ^ 5;
            short var10010 = 15450;
            long var78 = 7353798125066743379L ^ var2;
            long var79 = 6680758401948703328L;
            String var77 = "layout(std140) uniform MainMenuUniforms {";
            long var80 = 6680707523237401409L;
            var10.add(var10009, var77);
            boolean var73 = true;
            short var10008 = 4331;
            long var74 = 3947221497135547108L ^ var2;
            long var75 = 6680758401948703328L;
            String var72 = "    float time;";
            long var76 = 6680707523237401409L;
            var10.add(2, var72);
            boolean var10007 = true;
            short var10006 = 21045;
            long var69 = 5009621317547917368L ^ var2;
            long var70 = 6680758401948703328L;
            String var68 = "    vec2 resolution;";
            long var71 = 6680707523237401409L;
            var10.add(3, var68);
            boolean var64 = true;
            short var60 = 17840;
            long var65 = 4249791710212396978L ^ var2;
            long var66 = 6680758401948703328L;
            String var61 = "    vec2 mouse;";
            long var67 = 6680707523237401409L;
            var10.add(4, var61);
            boolean var51 = true;
            short var36 = 21311;
            long var52 = 1827849567757992245L ^ var2;
            long var53 = 6680758401948703328L;
            String var37 = "};";
            long var54 = 6680707523237401409L;
            var10.add(5, var37);
            break;
         }

         var28 = 6679102833042089267L;
         String var15 = (String)var10.get(var5);
         int var20 = 7088;
         var28 = 7943518236236106171L ^ var2;
         var28 = 6680758401948703328L;
         String var21 = "\\\\s+";
         long var42 = 6680758401948703328L;
         String var32 = "\t";
         var42 = 6679266944163026385L;
         String var6 = var15.replaceAll(var21, var32);

         try {
            var20 = var5;
            short var44 = 9076;
            long var10004 = 2222377493334520188L ^ var2;
            var10004 = 6680758401948703328L;
            String var45 = "uniform float time;";
            long var10005 = 6679709690884140466L;
            String var33 = var6.replace(var45, "");
            short var46 = 14679;
            var10004 = 2948478856474880857L ^ var2;
            var10004 = 6680758401948703328L;
            String var47 = "uniform vec2 resolution;";
            var10005 = 6679709690884140466L;
            String var34 = var33.replace(var47, "");
            short var48 = 15282;
            var10004 = 2509316587399965118L ^ var2;
            var10004 = 6680758401948703328L;
            String var49 = "uniform vec2 mouse;";
            var5++;
            var10005 = 6679709690884140466L;
            String var35 = var34.replace(var49, "");
            var42 = 6679025762949028541L;
            var10.set(var20, var35);
            if (var4 == null) {
               break;
            }

            var14 = var5;
         } catch (class_151 var7) {
            long var22 = 6679217754858241583L;
            throw a(var7);
         }
      }

      long var24 = 6680758401948703328L;
      String var16 = "#";
      long var38 = 6679915660441916542L;
      String var17 = String.join(var16, (Iterable)var10);
      long var25 = 6679813201707413734L;
      return Collections.singletonList(var17);
   }

   public String method_34233(boolean var1, String var2) {
      return "";
   }

   static {
      a();
      long var0 = a ^ 59377607060730L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = " \u0092¼\u0099Ñ!>¯+\t)J\u001b\u001ch«\u0010òµðk\u00912¬¸H]B²¥\fµ\u0089(T}J{ã?GZ:\u0081\u009dònxN\u008d¨[î$3\u001cß É\u0098·øï\u008dÏ\u0095ß\u0087CØÜ\u0006\u009a$H¥\u0003\u001bÙðOÃçß\u008a\u0081(*Ð<v\u0016f*Þ\u000bç[\u001cë+Í®Î°%\u009fº¡o\u0012®ýrÕ`Õ»¸\u0007`C07æ ó¿\u0089[ïQ°|0\u0012>UÂWa\u009c\u0000\u001e â%8áJ>\u000b:\u0011^:LGI\u0006§\u009c*\u0019â\u000f\u009e\u0082\u0013÷4\u0085Æh\u0013B\u0082Ù8\u0014pÕlù{\u008dÿÉ\u0000óÇ£\u0001²°S¾ß\u0016ß8/ÿ\u008d öÖ\u0017»º#\u0010\u009bâFKÍ±[Sì°\u008f3\u0016¼\u009d>\u0088\u0000{\u0018\u008e\u000b+8W(Üy\u0098\u000bÉGÝ%\u000br\u009500ÅA\u009aRc\u008dd/üóH«\u001bÛÒ\u008a\u0097ËÊhé½\u009dVÇ*\u0001";
      int var8 = " \u0092¼\u0099Ñ!>¯+\t)J\u001b\u001ch«\u0010òµðk\u00912¬¸H]B²¥\fµ\u0089(T}J{ã?GZ:\u0081\u009dònxN\u008d¨[î$3\u001cß É\u0098·øï\u008dÏ\u0095ß\u0087CØÜ\u0006\u009a$H¥\u0003\u001bÙðOÃçß\u008a\u0081(*Ð<v\u0016f*Þ\u000bç[\u001cë+Í®Î°%\u009fº¡o\u0012®ýrÕ`Õ»¸\u0007`C07æ ó¿\u0089[ïQ°|0\u0012>UÂWa\u009c\u0000\u001e â%8áJ>\u000b:\u0011^:LGI\u0006§\u009c*\u0019â\u000f\u009e\u0082\u0013÷4\u0085Æh\u0013B\u0082Ù8\u0014pÕlù{\u008dÿÉ\u0000óÇ£\u0001²°S¾ß\u0016ß8/ÿ\u008d öÖ\u0017»º#\u0010\u009bâFKÍ±[Sì°\u008f3\u0016¼\u009d>\u0088\u0000{\u0018\u008e\u000b+8W(Üy\u0098\u000bÉGÝ%\u000br\u009500ÅA\u009aRc\u008dd/üóH«\u001bÛÒ\u008a\u0097ËÊhé½\u009dVÇ*\u0001"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[9];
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

                  var6 = "Ý\u0015DL¶\u0096\u0004q\u0094º£Ïß¹å\u0013Àõ\u0080\u0007º\u0090\u0087CÖ°2K\u008ej\u0086ö\u0001e#s\u0017qÿÉ\u0007¢K0vÚ\t9\u0018asr¢CÓüñ¤¥ldN^6KKW;ËdJ\u007fc";
                  var8 = "Ý\u0015DL¶\u0096\u0004q\u0094º£Ïß¹å\u0013Àõ\u0080\u0007º\u0090\u0087CÖ°2K\u008ej\u0086ö\u0001e#s\u0017qÿÉ\u0007¢K0vÚ\t9\u0018asr¢CÓüñ¤¥ldN^6KKW;ËdJ\u007fc"
                     .length();
                  var5 = '0';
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3775;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_D4A579", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D4A579" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 37;
               case 1 -> 44;
               case 2 -> 53;
               case 3 -> 10;
               case 4 -> 2;
               case 5 -> 21;
               case 6 -> 51;
               case 7 -> 16;
               case 8 -> 18;
               case 9 -> 31;
               case 10 -> 50;
               case 11 -> 46;
               case 12 -> 7;
               case 13 -> 48;
               case 14 -> 54;
               case 15 -> 22;
               case 16 -> 14;
               case 17 -> 19;
               case 18 -> 17;
               case 19 -> 35;
               case 20 -> 38;
               case 21 -> 8;
               case 22 -> 26;
               case 23 -> 12;
               case 24 -> 36;
               case 25 -> 58;
               case 26 -> 25;
               case 27 -> 11;
               case 28 -> 34;
               case 29 -> 55;
               case 30 -> 28;
               case 31 -> 29;
               case 32 -> 60;
               case 33 -> 39;
               case 34 -> 40;
               case 35 -> 20;
               case 36 -> 27;
               case 37 -> 3;
               case 38 -> 56;
               case 39 -> 32;
               case 40 -> 45;
               case 41 -> 9;
               case 42 -> 0;
               case 43 -> 30;
               case 44 -> 62;
               case 45 -> 61;
               case 46 -> 52;
               case 47 -> 41;
               case 48 -> 13;
               case 49 -> 42;
               case 50 -> 4;
               case 51 -> 1;
               case 52 -> 23;
               case 53 -> 63;
               case 54 -> 43;
               case 55 -> 57;
               case 56 -> 6;
               case 57 -> 5;
               case 58 -> 47;
               case 59 -> 15;
               case 60 -> 49;
               case 61 -> 33;
               case 62 -> 24;
               default -> 59;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u0006`*TlL\u001az(\bvX\nyc\u0019qK\f<8\u000ewU\u001a<\u001d\u001bwK";
      e[1] = ".Gp6Y\u0011%Hay$\t6Oh0";
      e[2] = "\\LplWSBDj#5OEY";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\\J}AN)WEl\u000e/'\\NhT";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "a\u0001v;XK}\u001btgB_m\u0018?vFWk\u001de;CS~\u001f?ʻ";
      e[7] = "KF\u0010sbLKF\u0007/nCQ\r\u00071nVV|Uh>";
      e[8] = "`1,\u001fs}~96P.|x5;\u0013s[~\"?\u001f0";
      e[9] = "Ks`2$zWibn>nGj)\u007f:fAos2?bTm)Ʌ";
      e[10] = "<\u0013l8\u0005>\u0015*p\"\u0007b\u000f>`!Ls\b-fd\u0011u\u0013+j$\u0005>4:w>\u000b~\u0000d";
      e[11] = "3'(\u0006\u0006\r-/2Ik\u00175*;\u0004\\\u00116(-";
      e[12] = "1Y6@\u0003d:V'\u000fn`:J\u0013D\\}>V#D";
      e[13] = "&q\n=D\u0014-~\u001br#\f)b\u001d>\u0006\u001d";
      e[14] = "@RaEd+I\u001c9zu\u0011\u001eHwB;|ME7\u001eY(MS>\u00184{@\u0013bz";
      e[15] = "3/X\r\u0007#m.K\u001ev2f;%M\u000efd&_F\u001b*eW\u001f\f\ta6+Y\u0006\t2\nk\u001c\u0014N*r1E\u000f\u0015[";
      e[16] = "d.Cr|\u001c8#I3\u0018\u0004X{Gqf\u001c`)Z+amd9\u00060iU6$\\7\u0018";
      e[17] = "\u0015yR\u001b&mFt\u0012GDdMuNXD=J}E@ ;I}\u001a#";
      e[18] = "TPQ&-u\nQB5\\v\fZA\\fuPF]&m`\u001cG,";
      e[19] = "ls\u0016T9@?~V\b[W8a\u0003\u00050@\u001c}\u0003lbG$!\u0005\u00011Jd}gU1\\m{\n\u0006<\u001c1\u0019^\u0006*\u00157t\r\u000bjIU";
      e[20] = "\u001a_\u001bPX{ER\u000eJgʜ$\u0001\u0014W\u000e!I\u0003\u0001MV\u001f";
      e[21] = "%j$K\u0006b{k7Xwuqn\u0017P\ra`\u0012cJ\b  n%@\bs\u001c";
      e[22] = "6t<]?)hu/NN>bpA\u001d6la};\u0016# `\f{\\1k3p=V18\u000f";
      e[23] = "hVgB\r\u00006WtQ|\u0003<R\u001a\u0002\u0004E?_`\t\u0011\t>. C\u0003BmRfI\u0003\u0011Q\u0014aGFD-RkG\u0015x";
      e[24] = "`-l~IW2hzp1G>7q~\\@87Z{J@_kee\u000b\u0000#-oeX<f)c`@D8(ps1";
      e[25] = "\u0010mo\b;\u0013C`/TY\u0004D\u007fzY2\u0013)7tZ+FW?tP!~\u0019mtBa\u0000\u0011m~HYGCv&R4\u0014N6z0";
      e[26] = "\u0011ITk?jBD\u00147]eOBCSmmBQ\u001d-emH[%b0<W\u001cB6dxC#\u001c9,?JNO4lc(";
      e[27] = "gk \u0019\u001a\u0017ah Fy\u000f=I/\u0004\u0005scu3\u0005\b\u000b=t \u0016y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(284623289533162L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(284623289533162L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(284623289533162L, 0L);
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
         if (var8 != 'A' && var8 != 'U' && var8 != 196 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D4A579" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
