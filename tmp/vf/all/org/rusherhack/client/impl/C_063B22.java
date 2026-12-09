package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.local.LocalAccess;

public final class C_063B22 extends ʀ<C_BA9177> {
   private static final long c = C_D10D50.a(-5664473841619608345L, -7626392708619729390L, MethodHandles.lookup().lookupClass()).a(114533523812247L);
   private static final String n;
   private static final Object[] o = new Object[45];
   private static final String[] p = new String[45];

   public boolean Ҁ(class_2248 var1) {
      long var2 = c ^ 118504176183448L;
      String[] var10000 = d<"d">(8763585175830221037L, var2);
      Iterator var6 = d<"£">(d<"£">(this, 8763692979680973652L, var2), 8763920813366082846L, var2);
      String[] var4 = var10000;

      while (d<"£">(var6, 8762879320293347062L, var2)) {
         int var7 = d<"¤">((C_BA9177)d<"£">(var6, 8763531743319146219L, var2), 8759592427323159762L, var2).equals(var1);

         while (var7 != 0) {
            var7 = 4 ^ 5;
            int var10002 = 4 ^ 5;
            if (var4 != null) {
               return (boolean)var7;
            }
         }
      }

      boolean var8 = true;
      return false;
   }

   public C_063B22(String var1, File var2) {
      super(var1, var2);
   }

   public C_063B22(String var1, String var2) {
      super(var1, var2);
   }

   public boolean ɂ(class_2248 var1) {
      long var2 = c ^ 48219615888853L;
      return d<"£">(d<"£">(this, -7722648301090570727L, var2), (Predicate<C_BA9177>)var1x -> {
         long var2x = c ^ 73387063623702L;
         return d<"¤">(var1x, -3378126746153591716L, var2x).equals(var1);
      }, -7719819251021337761L, var2);
   }

   public C_BA9177 ņ(JsonElement var1) {
      long var2 = c ^ 131081387395397L;
      d<"d">(6360101618614432048L, var2);
      JsonObject var6 = d<"£">(var1, 6359648652357324030L, var2);
      class_2248 var7 = (class_2248)d<"£">(
         (class_6883)d<"£">(
            d<"£">(
               d<"ï">(6362633878737798052L, var2),
               d<"d">(
                  d<"£">(d<"£">(var6, d<"d">(n, 6359945417585915787L, var2), 6359760043776881580L, var2), 6362767725357149944L, var2),
                  6362734028395858390L,
                  var2
               ),
               6362502130686509681L,
               var2
            ),
            6359444184546928153L,
            var2
         ),
         6359903608863526854L,
         var2
      );

      try {
         C_BA9177 var10000 = new C_BA9177(var7);
         if (d<"d">(6363193876483850836L, var2)) {
            d<"d">(new String[1], 6359585978293494769L, var2);
         }

         return var10000;
      } catch (class_151 var5) {
         throw d<"d">(var5, 6362586674541177508L, var2);
      }
   }

   public void ȅ(class_2248 var1) {
      long var2 = c ^ 68875724547462L;
      d<"£">(this, var1, 8395551486036289533L, var2);
      d<"£">(d<"£">(this, 8394904551847829066L, var2), new C_BA9177(var1), 8398908518247059740L, var2);
   }

   static {
      d();
      long var0 = c ^ 58012503121799L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("©]D\u001fÉ;\rE".getBytes("ISO-8859-1"));
      String var5 = d(var4).intern();
      byte var10001 = -1;
      n = var5;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 58;
               case 1 -> 27;
               case 2 -> 6;
               case 3 -> 45;
               case 4 -> 43;
               case 5 -> 21;
               case 6 -> 5;
               case 7 -> 26;
               case 8 -> 44;
               case 9 -> 28;
               case 10 -> 18;
               case 11 -> 0;
               case 12 -> 61;
               case 13 -> 29;
               case 14 -> 50;
               case 15 -> 34;
               case 16 -> 60;
               case 17 -> 57;
               case 18 -> 49;
               case 19 -> 11;
               case 20 -> 8;
               case 21 -> 36;
               case 22 -> 1;
               case 23 -> 24;
               case 24 -> 15;
               case 25 -> 32;
               case 26 -> 9;
               case 27 -> 31;
               case 28 -> 40;
               case 29 -> 41;
               case 30 -> 25;
               case 31 -> 42;
               case 32 -> 23;
               case 33 -> 2;
               case 34 -> 33;
               case 35 -> 7;
               case 36 -> 53;
               case 37 -> 4;
               case 38 -> 35;
               case 39 -> 17;
               case 40 -> 12;
               case 41 -> 46;
               case 42 -> 48;
               case 43 -> 30;
               case 44 -> 55;
               case 45 -> 13;
               case 46 -> 39;
               case 47 -> 3;
               case 48 -> 16;
               case 49 -> 59;
               case 50 -> 54;
               case 51 -> 51;
               case 52 -> 10;
               case 53 -> 19;
               case 54 -> 52;
               case 55 -> 38;
               case 56 -> 63;
               case 57 -> 20;
               case 58 -> 22;
               case 59 -> 47;
               case 60 -> 56;
               case 61 -> 37;
               case 62 -> 62;
               default -> 14;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      o[0] = "lf_!g^p|]}}J`\u007f\u0016lyBfzL!|Fsx\u0016υ";
      o[1] = "\u0002\u001e\"|ac\u0002\u001e5 ml\u0018U5>my\u001f$d`82";
      o[2] = "{k3\u0013\u0005wec)\\bvtx$\u0006Dp";
      o[3] = "p\u001e>\u0016F>{\u0011/Y'0p\u001a+\u0003";
      o[4] = "\u0010A%r1g\f['.+s\u001cXl?/{\u001a]6r*\u007f\u000f_l˜";
      o[5] = "+X~z\u000b\u00175Pd5i\u000b2M";
      o[6] = "f`oif{\u0013@dfw4nXwa~}\u0006";
      o[7] = boolean.class;
      p[7] = "java/lang/Boolean";
      o[8] = "\u007fJ\u001c\"]-cP\u001e~G9sSUoC1uV\u000f\"F5`TUѬ";
      o[9] = "\u0000-Nxb'\f%O3+/\u0010-MxO;\f,f:`%\u0006,W";
      o[10] = "1`v\t\f\u001c-ztU\u0016\b=y?D\u0011\u001b;<bB\n\u001d7|v\t-\f*fxI\u0019";
      o[11] = "}Il\u0018C\u000evF}W>\u0016eAt\u001e";
      o[12] = "@:Ri(\u0010@:E5$\u001fZqE+$\n]\u0000\u0017rt";
      o[13] = "7\u001bh6\u0006\u00127\u001b\u007fj\n\u001d-P\u007ft\n\b*!+!YI";
      o[14] = "\u001d*Y-\u0002$\u001d*Nq\u000e+\u0007aNo\u000e>\u0000\u0010\u001f:Y}";
      o[15] = "s\u0015:Ej&m\u001d \n\u000b#m\u001d#J%?";
      o[16] = "%v\n6\u0017X%v\u001dj\u001bW?=\u001dt\u001bB8LI!H\u0002";
      o[17] = "I\f\"/z\u001bU\u0016 s`\u000fE\u0015kbg\u001cCP&ne\u0003G\u0010!/m\u0016E\u001b5ua\u0001H\rkEa\u001dV\u001f1b`+^\u001d q|\u0007I\u0010";
      o[18] = "%i5i\u0019f)a4\"Pn5i6i4z)h\u0017%\u0014l%r";
      o[19] = "E4O1\u00184E4Xm\u0014;_\u007fXs\u0014.X\u000e\r'Mm\u000f2W~\u0006.tg\u0003'F";
      o[20] = "c6P]Pl\u0016\u0016[RA#k\u000eHUHj\u0003";
      o[21] = void.class;
      p[21] = "java/lang/Void";
      o[22] = "\u001d\r\u0010\u0012J\u0002\u0003\u0005\n]\u0002\u0002\u0019\u000f\u0012\u001a\u000b\u0019Y<\u0014\u0016\u0000\u001e\u0014\r\u0012\u0016";
      o[23] = "s?}\u0012\u0011j|ni\u001b(ԂL3d\u0002Ldpv\u007f\u001f\u0019\u0003";
      o[24] = "\tZL-*?TZ\u0016\u0017ȇ\u000f\rU\u001a'2vV\u0017Gg";
      o[25] = "w%|\u0003\u0003L32~\rlM$6\f\u00157^3+#\u0001l\u001d8s&U\\\u001b7%\"n";
      o[26] = "i\u001ctT>\".ChVB=?\u001fnI/\u0006<zgU9z/\u0000u\f'\u007fRGhK& n\u0002sVsG";
      o[27] = "\u0019{PyQ\u0003^$L{-\u000fNq- H\u0004@\"FcB\u0019K\u001d\u0010{Q\u0002E!U`LW\"";
      o[28] = "\u0006x\u0001\u001f_'I9M\u001f0#;9C\u001b\rtT3\\\u001aYJ\u000bwVM\u000e%\u0001hW\u00190";
      o[29] = "::\u0005V\u0007@h<\fY;Tf+]\u0000Wf2o\u0007]\u00001b:\u0004\b^Me1S[;Xd.Z\bK^v5\u0007g";
      o[30] = "D\u0011~-LoC\u001a)~)v@\u0000'%ED\u0014Fwx\u0018\u0013\u0012\r~!\u0012#\u0014\u0002(%)z@E('U}K\u0012{B";
      o[31] = "!;,\u000eN\t(`5\u0013pV*44\u0005'\u0004r`oTp\t&aaU\u0001[ hn";
      o[32] = "gmZX\"5!x_QY.3sA6c-<a\u0002] '!j=";
      o[33] = "l]5K/E=\t<IH\u0005\u0007\u000f!\u0002+\u00127\t.T/)8AiXs\u0019>N?\\H";
      o[34] = "\u001ey5:6\"Clca[Ȗ%)>~84@nab:H";
      o[35] = "\u0018$/kd\u0004E$uQՑ4H);:rZ]$9,\u001b";
      o[36] = "G^;s$8\u0016Ks.J5AYJ/;cO\u001ez)45K%t\u007fs7CK0hq9,";
      o[37] = "\u000fJLm\u0018mK]Ncwl\\Y<{5xVC2j\u0015nZYuk\frRK\u0017:\u0019:\u000f%";
      o[38] = "\u000f\u0014VE\u0012h\u0011\u0017\u0013M#j\u0004\tS~\u0018=Rl\u0011LAc\\\u0007RF\\hc";
      o[39] = "y\t,A\u000b\u0013>V0Cw\u0017>\u0002+K\u000b\u00118ohL\u0010\u00189\u0012.Y\u0015\u0011B";
      o[40] = "d+u.8Mb9nsWR`8\fs2_o{g08BdD";
      o[41] = "\u0011\\br,$WIg{W9AICq'%(\u000fd`3>\u0014J\u007f}fY";
      o[42] = "CxkZ\u001d\u0015\u001ex1`ρ%\u0013u\u007f\u000b\u000bK\u0006x}\u001dbH\u0004/0Y\u0018XNxh`";
      o[43] = "1=d4\u0017Z~|(4xɽ\fufkHPu.$6\b71-$?\u001f\u000bt69jx";
      o[44] = "yX\u0012*]\t6\u0019^*2ĪD\u0017A|_\u000b*SV~Qdy\u0018H\u007fMT$\u0018\u0012E";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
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
               var12 = n(266715053936650L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(266715053936650L, 0L);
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
                     o[var4] = var19;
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
               var23 = n(266715053936650L, 0L);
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
         if (var8 != 164 && var8 != 222 && var8 != 239 && var8 != 208) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_063B22" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
