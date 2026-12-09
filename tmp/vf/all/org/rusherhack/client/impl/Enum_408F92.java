package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public enum Enum_408F92 {
   ALPHABETICAL,
   DISTANCE_CLOSEST,
   LEXICOGRAPHICAL,
   DISTANCE_FURTHEST,
   NONE;

   // $VF: synthetic field
   private static final Enum_408F92[] σ;
   public final Comparator<C_CC85F7> comparator;
   private static final long a = C_D10D50.a(492495889105952551L, -7098411382666037500L, MethodHandles.lookup().lookupClass()).a(7804098460029L);
   private static final Object[] b = new Object[29];
   private static final String[] c = new String[29];

   private Enum_408F92(Comparator<C_CC85F7> var3) {
      this.comparator = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 30092691237538L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[5];
      int var6 = 0;
      String var5 = "\u0006û\u007fÊhHT~hÅ\u0091ýO¤\u0098\u008aìè¿.\u0085(ÀÔ\b\u00ad¬1¯5'\u0014\u0082\u0010y\u001b\u0084ç1ã\u0097áV@Ý°\u0095\u0085\u0095:";
      int var7 = "\u0006û\u007fÊhHT~hÅ\u0091ýO¤\u0098\u008aìè¿.\u0085(ÀÔ\b\u00ad¬1¯5'\u0014\u0082\u0010y\u001b\u0084ç1ã\u0097áV@Ý°\u0095\u0085\u0095:".length();
      char var4 = 24;
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[4];
                     long var33 = 3382853104465173660L;
                     String var24 = Animation.$(var23);
                     int var34 = 5 >> 3;
                     int var10005 = 1;
                     ToDoubleFunction var10004 = var0x -> {
                        long var1x = a ^ 34261428023306L;
                        long var10001x = -838921230401018095L;
                        return -var0x.getWidth();
                     };
                     long var43 = 3382988800851340682L;
                     LEXICOGRAPHICAL = new Enum_408F92(Comparator.comparingDouble(var10004));
                     String var25 = var0[2];
                     long var35 = 3383133951730208011L;
                     String var26 = BlockReference.$(var25);
                     int var36 = 3 & 5;
                     var10005 = 3 & 5;
                     Function var40 = ListHudElement$ListItem::toString;
                     long var45 = 3382387740054850530L;
                     ALPHABETICAL = new Enum_408F92(Comparator.comparing(var40));
                     String var27 = var0[0];
                     long var37 = 3382853104465173660L;
                     String var28 = Animation.$(var27);
                     boolean var46 = true;
                     var10004 = C_CC85F7::Ԙ;
                     long var47 = 3382988800851340682L;
                     DISTANCE_CLOSEST = new Enum_408F92(Comparator.comparingDouble(var10004));
                     String var29 = var0[3];
                     long var38 = 3383133951730208011L;
                     String var30 = BlockReference.$(var29);
                     var46 = true;
                     var10004 = var0x -> {
                        long var1x = a ^ 514371749118L;
                        long var10001x = -4562668433367395924L;
                        return -var0x.Ԙ();
                     };
                     long var49 = 3382988800851340682L;
                     DISTANCE_FURTHEST = new Enum_408F92(Comparator.comparingDouble(var10004));
                     String var31 = var0[1];
                     long var39 = 3382853104465173660L;
                     String var32 = Animation.$(var31);
                     var46 = true;
                     NONE = new Enum_408F92(null);
                     long var15 = 3383065466732896690L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "aÏ\fJ\u00ad{¸\u001d\u0082¦\u009d\u0003^\u0089\u009c\u000e|>\u0014\u009b\u0092'Øã\u0010\u00151\u0007«XIW\u0085A6?yÿÂ[À";
                  var7 = "aÏ\fJ\u00ad{¸\u001d\u0082¦\u009d\u0003^\u0089\u009c\u000e|>\u0014\u009b\u0092'Øã\u0010\u00151\u0007«XIW\u0085A6?yÿÂ[À".length();
                  var4 = 24;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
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
               case 0 -> 26;
               case 1 -> 30;
               case 2 -> 17;
               case 3 -> 27;
               case 4 -> 3;
               case 5 -> 49;
               case 6 -> 51;
               case 7 -> 38;
               case 8 -> 44;
               case 9 -> 8;
               case 10 -> 46;
               case 11 -> 35;
               case 12 -> 22;
               case 13 -> 12;
               case 14 -> 57;
               case 15 -> 40;
               case 16 -> 52;
               case 17 -> 24;
               case 18 -> 0;
               case 19 -> 58;
               case 20 -> 5;
               case 21 -> 55;
               case 22 -> 37;
               case 23 -> 9;
               case 24 -> 1;
               case 25 -> 6;
               case 26 -> 13;
               case 27 -> 14;
               case 28 -> 11;
               case 29 -> 18;
               case 30 -> 61;
               case 31 -> 32;
               case 32 -> 45;
               case 33 -> 20;
               case 34 -> 41;
               case 35 -> 10;
               case 36 -> 29;
               case 37 -> 21;
               case 38 -> 31;
               case 39 -> 4;
               case 40 -> 48;
               case 41 -> 36;
               case 42 -> 59;
               case 43 -> 7;
               case 44 -> 34;
               case 45 -> 47;
               case 46 -> 2;
               case 47 -> 16;
               case 48 -> 25;
               case 49 -> 63;
               case 50 -> 23;
               case 51 -> 39;
               case 52 -> 56;
               case 53 -> 43;
               case 54 -> 28;
               case 55 -> 54;
               case 56 -> 62;
               case 57 -> 15;
               case 58 -> 53;
               case 59 -> 60;
               case 60 -> 50;
               case 61 -> 33;
               case 62 -> 19;
               default -> 42;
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
      b[0] = "m\u000fa\b\u000bpq\u0015cT\u0011da\u0016(E\u0015lg\u0013r\b\u0018ukS`C\u0018qw\u000fc\b\u0011pfSJO\nqJ\bbc\u0015`o\u0018hR]Ik\u000ero\r`o";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "B52\u0002\u0011]I:#Mz_]9";
      b[3] = "oSq\u0012htd\\`]\u0005tdAt";
      b[4] = "a\u00063Z*%j\t\"\u0015W=y\u000e+\\";
      b[5] = " .\u00045L^<4\u0006iVJ,7MxRB*2\u00175WF?0MФ";
      b[6] = "\\\u0007R|Ffu>NfD:o*^e\u000f+k\"X`Ufn&Mb\u000fѷ<";
      b[7] = ",p\u0019Mm=0j\u001b\u0011w) iP\u0000s!&l\nMv%3nPĻ";
      b[8] = "\u0014F[Lq^\b\\Y\u0010kJ\u0018_\u0012\u0001lY\u001e\u001a]\fjF\u001a@U\rm\u0005:ZU\u000fb_\u0012[R";
      b[9] = "q_5\u0001Y'oW/N4=vN\"\u0012\u0016&tL";
      b[10] = "mzV\u0014+tsrL[ctixT\u001cjo)OO1jtewE3podoI\u001ak";
      b[11] = "\u000b+T}F6\"\u0012HgDj8\u0006Xd\u000f{<\u000e^aU69\nKc\u000fЧk";
      b[12] = "ce\u00026e\u0004\u007f\u007f\u0000j\u007f\u0010o|K{{\u0018iy\u00116v\u0001e9\u0003}v\u0005ye\u00006t\u001eaz\u0004vs_me\u00026U\u001dct\u000eJr\u0017ie\u0000vt\u0014";
      b[13] = "\t|r.TA\u0017tha\u001cA\r~p&\u0015ZM[q!\u0019@\nrj";
      b[14] = "\bZG$T>\u0003UVk50\b^R1";
      b[15] = ".\u001c<;n\u0016s\b+x\u0002lR*\u001f@9Z{\u0017>|dNlT";
      b[16] = "b\u0004%\u00022\\\"\u0016s\u000e\u000fճ_R!\bdSf\u0017r\u000e0c";
      b[17] = "y\u001cn359(B+;LnG\u001dn*<+}\u0016u3+B}Xn%%xvCw2L";
      b[18] = "/4H?\u0011ar _|}Ζ\u0014{V(L-o;\u001d;\u0000";
      b[19] = "_28#\u0003\u0007\u0007)(}{\n\u00065=/\u0001\u0000\u0007?\t!\u0006\u000b\u0005=EyK\u0001\u0000j;4\u0012XXP{$\u0006\u0004\u00196#?\u0016Za";
      b[20] = "4r8\u0002\u0016,if/AzӬ\u000f=&\u0015K`t}m\u0006\u0007\u0010";
      b[21] = "dtWJL)-8[X/yT>ZJ_<n5ASHUn{ZEFoe`CR/";
      b[22] = "a\u0016!\u0018L.x\u00147bC(~':\u000eP%\u0002Ad\u0004Gu;\u00047\u0002\u0013E";
      b[23] = ".\u0000O\u001c\u0019Dp\u0000^Sd\u0005~\u0014S@#\u0015\u0017J\u001e\u0014\u001a\u0003q\u0012W\u001c\u001e{-\u000fQ]\rA&\u0014HJdBg\u0011\u001fP[\u001cg\u0000P-";
      b[24] = "[6jle1\u0006\"}/\tI-\u0016E\\NB:\u000f\\WHF)\u0002\u0004,yc\u001b*8qmtX";
      b[25] = "d9\u0011qp\\9-\u00062\u001c)\u001b\u0011?CV-\u0003\b4CX`d9\u0011qp\\9-\u00062";
      b[26] = "\u0004\u0002\u00102E\u0011\\\u0019\u0000l=\u001c]\u0005\u0015>G\u0016\\\u000fmf\\\f]^\u00024C\u0018[`S5@\u0012B\u0006\u000b.PL:";
      b[27] = "tE\u0011EB,)Q\u0006\u0006.\\\u000en#wh[\u0002b1ctL\u000fx$b.+?[\u0004R\u0012v+LG";
      b[28] = "\u000eD492gSP#z^\u0017to\u0006\u000b\u0018\u0010xc\u0011\u0006\u0019\u0000xo\u0006Be+[O6~8?L\f";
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
               var12 = b(1011263083022311L, 0L);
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
               var23 = b(1011263083022311L, 0L);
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
               var23 = b(1011263083022311L, 0L);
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
         if (var8 != 'Q' && var8 != 181 && var8 != 'J' && var8 != 216) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_408F92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
