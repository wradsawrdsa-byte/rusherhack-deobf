package org.rusherhack.client.impl;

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
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public enum Enum_DEDB15 {
   STATIC,
   DYNAMIC;

   // $VF: synthetic field
   private static final Enum_DEDB15[] Ǉ;
   private static final long a = C_D10D50.a(326230695804315483L, 67160180320243347L, MethodHandles.lookup().lookupClass()).a(12844879932609L);
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   public int Җ(class_1792 var1) {
      long var2 = a ^ 24298733374678L;
      class_1792 var5 = var1;
      Enum_DEDB15 var6 = this;

      try {
         long var10 = -1159198614578713375L;
         if (var6 == DYNAMIC) {
            long var8 = -1158845225800804848L;
            var10 = -1160582593845505460L;
            long var10002 = -1158730976302453761L;
            int var9 = Module_1796C2.Ҡ.ժ.ļ(var5);
            var10 = -1158845225800804848L;
            var10002 = -1158662685043011895L;
            var10002 = -1159119977938692625L;
            int var15 = Module_1796C2.Ҡ.Ӻ.getAlpha();
            var10002 = -1160745252992604542L;
            return ColorUtils.transparency(var9, var15);
         }
      } catch (class_151 var4) {
         long var10001 = -1160514557762381574L;
         throw a(var4);
      }

      long var7 = -1158845225800804848L;
      long var11 = -1158662685043011895L;
      var11 = -1158968181963971697L;
      return Module_1796C2.Ҡ.Ӻ.getValueRGB();
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 90712575784671L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "*(\u0003E¯\u008a\f\u008f\b\u009ab\u0082\u009b\u0094_\u0082ì";
      int var7 = "*(\u0003E¯\u008a\f\u008f\b\u009ab\u0082\u009b\u0094_\u0082ì".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = -3034546865188931224L;
            String var17 = WindowViewHandlerBase.$(var16);
            int var21 = 2 & 5;
            int var10005 = 1;
            DYNAMIC = new Enum_DEDB15();
            String var18 = var0[1];
            long var22 = -3034500895711625346L;
            String var19 = PlayerInput.$(var18);
            var10005 = 3 & 5;
            STATIC = new Enum_DEDB15();
            long var12 = -3031518848070204841L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   public int Ƴ(class_1297 var1) {
      long var2 = a ^ 86612348758369L;
      class_1297 var5 = var1;
      Enum_DEDB15 var6 = this;

      try {
         long var11 = 747293931451042134L;
         if (var6 == DYNAMIC) {
            long var8 = 746943016557917095L;
            var11 = 747067239926489968L;
            C_5A93B8 var9 = Module_1796C2.Ҡ.Ǥ;
            long var10002 = 747474382737684612L;
            class_1299 var15 = var5.method_5864();
            var10002 = 746567307690196495L;
            int var10 = var9.Ŧ(var15);
            var11 = 746943016557917095L;
            var10002 = 746685709013363582L;
            var10002 = 747213095788556376L;
            int var17 = Module_1796C2.Ҡ.Ӻ.getAlpha();
            var10002 = 744057698571469621L;
            return ColorUtils.transparency(var10, var17);
         }
      } catch (class_151 var4) {
         long var10001 = 743761307529887053L;
         throw a(var4);
      }

      long var7 = 746943016557917095L;
      long var12 = 746685709013363582L;
      var12 = 746995329086670392L;
      return Module_1796C2.Ҡ.Ӻ.getValueRGB();
   }

   public int ς(int var1) {
      long var2 = a ^ 97424062306712L;
      int var5 = var1;
      Enum_DEDB15 var6 = this;

      try {
         long var8 = -4996746525647930961L;
         if (var6 == DYNAMIC) {
            var8 = -4997664171794168994L;
            long var10002 = -4997354086648145017L;
            var10002 = -4996827318227271519L;
            int var12 = Module_1796C2.Ҡ.Ӻ.getAlpha();
            var10002 = -4996045778895440948L;
            return ColorUtils.transparency(var5, var12);
         }
      } catch (class_151 var4) {
         long var10001 = -4995819463567209036L;
         throw a(var4);
      }

      long var7 = -4997664171794168994L;
      long var9 = -4997354086648145017L;
      var9 = -4997647490435909951L;
      return Module_1796C2.Ҡ.Ӻ.getValueRGB();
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
               case 0 -> 36;
               case 1 -> 20;
               case 2 -> 33;
               case 3 -> 30;
               case 4 -> 46;
               case 5 -> 49;
               case 6 -> 7;
               case 7 -> 40;
               case 8 -> 0;
               case 9 -> 24;
               case 10 -> 51;
               case 11 -> 19;
               case 12 -> 8;
               case 13 -> 11;
               case 14 -> 60;
               case 15 -> 13;
               case 16 -> 53;
               case 17 -> 5;
               case 18 -> 39;
               case 19 -> 45;
               case 20 -> 56;
               case 21 -> 17;
               case 22 -> 54;
               case 23 -> 50;
               case 24 -> 32;
               case 25 -> 2;
               case 26 -> 15;
               case 27 -> 29;
               case 28 -> 37;
               case 29 -> 42;
               case 30 -> 58;
               case 31 -> 31;
               case 32 -> 16;
               case 33 -> 55;
               case 34 -> 35;
               case 35 -> 22;
               case 36 -> 38;
               case 37 -> 44;
               case 38 -> 28;
               case 39 -> 43;
               case 40 -> 18;
               case 41 -> 12;
               case 42 -> 27;
               case 43 -> 57;
               case 44 -> 21;
               case 45 -> 61;
               case 46 -> 62;
               case 47 -> 59;
               case 48 -> 41;
               case 49 -> 52;
               case 50 -> 6;
               case 51 -> 23;
               case 52 -> 4;
               case 53 -> 48;
               case 54 -> 9;
               case 55 -> 3;
               case 56 -> 47;
               case 57 -> 10;
               case 58 -> 26;
               case 59 -> 34;
               case 60 -> 1;
               case 61 -> 14;
               case 62 -> 25;
               default -> 63;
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
      b[0] = "r\\\u0005\u0014EUr\\\u0012HIZh\u0017\u0012VIOof@\b\u0011\u000b";
      b[1] = "P\u0007\u0001(XtP\u0007\u0016tT{JL\u0016jTnM=D4\f$";
      b[2] = "eo%\u000e\u001a)yu'R\u0000=ivlC\u00045os6\u000e\u00011zql͐";
      b[3] = "*\u001dj,2<6\u0007hp((&\u0004#a,  \u0001y,)$5\u0003#ɣ";
      b[4] = "\\\u001fj~IT@\u0005h\"S@P\u0006#3WHV\u0003y~RLC\u0001#\u001c";
      b[5] = "Med5twQ\u007ffincA|-xjkGyw5grK9p~rvKyd5EmNxqHcvV~m|";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = "t\u0019@\u001c\u0001qh\u0003B@\u001bex\u0000\tQ\u001cv~ERF\u001ahhEd]\u001fki>S[\u001fw";
      b[8] = "Q&.d\u0017\bQ&98\u001b\u0007Km9&\u001b\u0012L\u001ck\u007fK";
      b[9] = "\b0!BTk\u0014*#\u001eN\u007f\u0004)h\u000fJw\u0002,2BGn\u000el3\u0018Or\u0014l)\u000eL{\u000465Bvr\u0006;#\u001eop\u001772";
      b[10] = "T\u007fcx\u001e__pr7cGLw{~";
      b[11] = "R\u0003e$\u0001\u0007N\u0019gx\u001b\u0013^\u001a,i\u001f\u001bX\u001fv$\u0012\u0002T_wc]\u0005T\u001ffe\u0004\\j\u0018ln\u001c\u0005k\u0018g};\u0013S\u0015no\u00010\\\u0002g";
      b[12] = "Th4zK\u0015}Q(`IIgE8c\u0002XcM>fX\u0015fI+d\u0002w4";
      b[13] = "\u001c\u0015S=\u0007\u001a5,O'\u0005F/8_$NW+0Y!\u0014\u001a.4L#Nx|";
      b[14] = "\u00014\u00146,d\n;\u0005yGf\u001e8";
      b[15] = "\u0002yx\u007f0E\tvi0]E\tk}";
      b[16] = "\u0002\u001c9'\u0019G\u001e\u0006;{\u0003S\u000e\u0005pj\u0007[\b\u0000*'\u0002_\u001d\u0002pʮ";
      b[17] = "5\u0016\u007f3\u000795\u0016ho\u000b6/]hq\u000b#(,:*Sb";
      b[18] = "7v\u001a\u001c;`<y\u000bSZn7r\u000f\t";
      b[19] = "\u0011a\u001d\u0003ic\u0011m\u001c`60PlA\f\u0004`\u001c2\u001a`!%JoT\u0010:1R\f";
      b[20] = "xo\u0011\u0016&p(+P\u0010\u0016ƀB%UV/-!nTCz";
      b[21] = "\f,\u0015oG8K2\u0013) ǥ5u\u000ft\\vX+Pt\u001b";
      b[22] = "(g$4NJx#e2~9CZ\u0010J?>\u0012&\"rEE-vf3C";
      b[23] = "'\u0007!\u0010W\f`X!Tf\u001aq\u001a\u0012J\u001e\u0015ufg\u001f\u001fDc\u0002gJW\u0016\u001c";
      b[24] = "j\u0014>\u007f>i:M~x@*TJn\"\"gd\u0010;*p\u0006k\u001a8y!61O0+@";
      b[25] = "\u0018Y{m}\u001cU\u0018%xBZ(Zs. \u0017\u0018\u0000&&rv\u0017\n%u#FM_-'B";
      b[26] = "(J\u0003zbWo\u0015\u0003>SA~W'-7S~q6\u000eS\u0012\"RH;7\u0012w\u001a\u001aD";
      b[27] = "\"\u0006\u0019~Pqe\u0018\u001f87Ө\u001b\\\u0002~O'*\u001b\u001cx\t";
      b[28] = "\u0016\u0001p\u001b,\"H^p\\Sġ,\u0011k\u00010=\\\n\u007f\u0019Ss\u001d\u001a\"\u00187sHRpg";
      b[29] = "Ae\u0005a\u001f\u0011RdGncŊ+l\u0006z\u001e\u0017Su@q]~\u00176F/\u001c\u001a\u0017c\u000e}c";
      b[30] = "]7'mH3\u001a)!+/Ӱdo>o\u00113\u001d(aoU";
      b[31] = "/\u001ct\u0019\u0010v\u007fX5\u001f \u0012I.UckI/\u001ct\u0019\u0010v\u007fX5\u001f";
      b[32] = "\u0019|dsM*U+c|v.^$9j\u000e;^ 9z\u0007R\u0018|& \t6\u0018)nrvn\u00154nn\u0012n@|<\u0011Jc]| uJ6\u0015._";
      b[33] = "V\t0\u001d7!@Oy]O/VQ5O\b??\\+N4jAE-LsQ\u0000Zq@.aZ\u000fy\u0012O8\u0003MwZ?.E\u00047\"";
      b[34] = "r,-\u0003;1\"hl\u0005\u000bԏHfiC2l+-hVg\u000e";
      b[35] = "\u0018+{!\r>_5}gjխ!\"ac\u0015sN1`!\u001a";
      b[36] = "6SS\u0010[<f\u0017\u0012\u0016kj\f\u0015PRV{7TGE\u0007\u00031VW\u0016\u00138pA@Gk";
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
               var12 = b(1305646968591262L, 0L);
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
               var23 = b(1305646968591262L, 0L);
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
               var23 = b(1305646968591262L, 0L);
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
         if (var8 != 'f' && var8 != 163 && var8 != 'u' && var8 != 249) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_DEDB15" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
