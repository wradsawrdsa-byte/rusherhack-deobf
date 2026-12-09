package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4050;
import net.minecraft.class_9779;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.local.LocalAccess;

public final class C_314053 implements C_7CE394 {
   private final class_1297 ʳ;
   private static final long a = C_D10D50.a(6626197981263345226L, 1837461890835467586L, MethodHandles.lookup().lookupClass()).a(128629031058819L);
   private static final Object[] b = new Object[48];
   private static final String[] c = new String[48];

   @Override
   public class_243 È() {
      long var1 = a ^ 138331901123550L;
      class_1297 var10000 = a<"Ó">(this, 3309763557905865955L, var1);
      long var10001 = 3309633857003048460L;
      long var10002 = 3306697271270794389L;
      class_9779 var3 = Globals.mc.method_61966();
      int var4 = 3 ^ 3;
      boolean var10004 = true;
      long var10003 = 3306469786728024763L;
      return a<"P">(var10000, var3.method_60637((boolean)var4), 3309887805896327969L, var1);
   }

   @Override
   public class_238 b() {
      long var1 = a ^ 99955956959139L;
      long var10000 = 3571564408158134081L;
      String var3 = Module_1796C2.Շ();
      class_238 var10001 = a<"D">(a<"Ó">(this, 3572343294813667486L, var1), 3571774204893049504L, var1);
      double var10002 = -a<"D">(a<"Ó">(this, 3572343294813667486L, var1), 3575386198627268654L, var1);
      double var10003 = -a<"D">(a<"Ó">(this, 3572343294813667486L, var1), 3571800158391664233L, var1);
      double var10004 = -a<"D">(a<"Ó">(this, 3572343294813667486L, var1), 3572301626734444213L, var1);
      long var10005 = 3575626389009276575L;
      class_238 var4 = var10001.method_989(var10002, var10003, var10004);
      class_1297 var6;
      Object var11 = var6 = a<"Ó">(this, 3572343294813667486L, var1);

      label34: {
         label38: {
            try {
               if (var3 == null) {
                  break label34;
               }

               if (!(var11 instanceof class_1309)) {
                  break label38;
               }
            } catch (class_151 var8) {
               long var12 = 3572167367947919832L;
               throw a(var8);
            }

            class_1309 var9;
            var11 = var9 = (class_1309)var6;

            try {
               if (var3 == null) {
                  break label34;
               }

               if (!a<"D">(var11, 3572068679908716290L, var1)) {
                  break label38;
               }
            } catch (class_151 var7) {
               long var13 = 3572167367947919832L;
               throw a(var7);
            }

            long var14 = 3571623160866656935L;
            var4 = a<"D">(var9, class_4050.field_18076, 3571902243452240900L, var1);
         }

         var11 = a<"Ó">(this, 3572343294813667486L, var1);
      }

      long var15 = 3572209177358553713L;
      long var18 = 3575462834555091176L;
      class_9779 var16 = Globals.mc.method_61966();
      int var19 = 5 >> 3;
      boolean var24 = true;
      long var22 = 3575814018488686278L;
      double[] var10 = a<"P">(var11, var16.method_60637((boolean)var19), 3575524854664690409L, var1);
      int var20 = 3 ^ 3;
      boolean var25 = true;
      double var17 = var10[var20];
      int var27 = 5 >> 2;
      var10002 = var10[5 >> 2];
      boolean var10006 = true;
      var10003 = var10[2];
      long var26 = 3575626389009276575L;
      return var4.method_989(var17, var10002, var10003);
   }

   public C_314053(Module_4CD29A var1, class_1297 var2) {
      this.Ӥ = var1;
      this.ʳ = var2;
   }

   @Override
   public String getName() {
      long var1 = a ^ 101585180912402L;
      long var10001 = -7123984599712027601L;
      var10001 = -7124654765946563422L;
      return EntityUtils.getNameForEntity(this.ʳ);
   }

   @Override
   public int ը() {
      long var1 = a ^ 72200032812529L;
      long var10000 = 850500421879408918L;
      Module_6E4AC5 var3 = Module_6E4AC5.ü;
      class_1297 var10001 = a<"Ó">(this, 847125390838086348L, var1);
      long var10003 = 846755608162888096L;
      var10003 = 850473310980051240L;
      var10003 = 847262807810527675L;
      Color var4 = a<"D">(var3, var10001, this.Ӥ.ɑ.getValue(), 847189916713077609L, var1);
      long var5 = 847318064271281746L;
      return var4.getRGB();
   }

   public class_1297 ú() {
      long var1 = a ^ 89411816351999L;
      long var10001 = -7003228306738925630L;
      return this.ʳ;
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 39;
               case 1 -> 18;
               case 2 -> 23;
               case 3 -> 36;
               case 4 -> 13;
               case 5 -> 10;
               case 6 -> 29;
               case 7 -> 20;
               case 8 -> 2;
               case 9 -> 35;
               case 10 -> 58;
               case 11 -> 52;
               case 12 -> 61;
               case 13 -> 32;
               case 14 -> 9;
               case 15 -> 51;
               case 16 -> 37;
               case 17 -> 46;
               case 18 -> 7;
               case 19 -> 44;
               case 20 -> 41;
               case 21 -> 33;
               case 22 -> 34;
               case 23 -> 26;
               case 24 -> 22;
               case 25 -> 5;
               case 26 -> 19;
               case 27 -> 40;
               case 28 -> 49;
               case 29 -> 14;
               case 30 -> 17;
               case 31 -> 24;
               case 32 -> 1;
               case 33 -> 12;
               case 34 -> 11;
               case 35 -> 0;
               case 36 -> 25;
               case 37 -> 15;
               case 38 -> 48;
               case 39 -> 57;
               case 40 -> 31;
               case 41 -> 62;
               case 42 -> 16;
               case 43 -> 4;
               case 44 -> 30;
               case 45 -> 63;
               case 46 -> 28;
               case 47 -> 54;
               case 48 -> 42;
               case 49 -> 43;
               case 50 -> 27;
               case 51 -> 6;
               case 52 -> 53;
               case 53 -> 59;
               case 54 -> 60;
               case 55 -> 47;
               case 56 -> 8;
               case 57 -> 56;
               case 58 -> 38;
               case 59 -> 45;
               case 60 -> 3;
               case 61 -> 50;
               case 62 -> 21;
               default -> 55;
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
      b[0] = "FPdX\u0010\u001aFPs\u0004\u001c\u0015\\\u001bs\u001a\u001c\u0000[j#GM";
      b[1] = "c\u0004n3U[c\u0004yoYTyOyqYA~>#*\u000f\u000b";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = float.class;
      c[3] = "java/lang/Float";
      b[4] = "h{BM$\u000bta@\u0011>\u001fdb\u000b\u0000:\u0017bgQM7\u000en'P\u0017?\u0012t'`\r\"\u0017spp\u0017?\u0012t";
      b[5] = "W\u0015QnU\u001eW\u0015F2Y\u0011M^F,Y\u0004J/\u0014r\u0001@";
      b[6] = "ZAA\u0019q\\ZAVE}S@\nV[}FG{\u0007\u0003/";
      b[7] = "6&R fO*<P||[:?\u001bmxS<:A uJ0zrb{X88F";
      b[8] = "\u000b\u001f\u0013\u0004#e\u0017\u0005\u0011X9q\u0007\u0006ZI=y\u0001\u0003\u0000\u00048}\u0014\u0001Zƚ";
      b[9] = "\rX>.\u0019|\u0006W/add\u0015P&(";
      b[10] = "B'q4L_^=shVKN>8yRCH;b4WG]98ǋ";
      b[11] = "\u007fN\u0004@bycT\u0006\u001cxmsWM\r\u007f~u\u0012\u0010\u000bdxyR\u0004@UbeQ0\u000bdxyR\u0004";
      b[12] = "^|w\u001dqwBfuAkcRe>PokT`d\u001djoAb>ŕ";
      b[13] = "m@\\{cgqZ^'ysaY\u00156~`g\u001cH0efk\\\\{BwvFR;v";
      b[14] = "Pr\u0010q$2[}\u0001>E<Pv\u0005d";
      b[15] = "^=I$\b\u000bC(\u0011\u0006I\u0006[.";
      b[16] = int.class;
      c[16] = "java/lang/Integer";
      b[17] = "xjY)\u0010kdp[u\n\u007fts\u0010d\u000ewrvJ)\u0003n~6M~\u0011jru\u0010D\rrxjM#!q{wLJ\rzr";
      b[18] = double.class;
      c[18] = "java/lang/Double";
      b[19] = "\\.";
      b[20] = "{8\u0018c\u001bT{8\u000f?\u0017[as\u000f!\u0017Nf\u0002^~N";
      b[21] = "\u0003l{$o%\u001fvyxu1\u000fu2iq9\tph$t=\u001cr2ͺ";
      b[22] = "E?1\u0003_\u001fE?&_S\u0010_t&AS\u0005X\u0005q\u001d\u0007F";
      b[23] = "\u000eks$\u00157\u000ekdx\u00198\u0014 df\u0019-\u0013Q69Hg";
      b[24] = "`\u0006\u001e{\u0010U`\u0006\t'\u001cZzM\t9\u001cO}<[`L";
      b[25] = "\u0015d'gIpN%i9ssCbyc\u001fA\u0014%\"=L\u0016E\u007f'd\nd\u0011|r|s";
      b[26] = "A]\u0000\f9Y_El\u00176EPK\u0000%e\u0000\u0001\u0012Rrb\t]TPJ:UQFl";
      b[27] = "p\u001d\u0010u0]$XT\u007fWS-ZEh/U/OT\u007f\u001aT7GTc\u000fU0GTs0TK\u001dR,4\b-F\u0013bj2q\u001dMy0^q\u001dXyW^\"\\Wq+N2AU\u0012";
      b[28] = "M'@\nE\u0003RpC\\?\rM5[\nS?\u0011y\nmT\t\u001e)B\u001f\u0000\nK1;\u0006^V@0IR]\u0003XIP\f\u0001\bY;\u0004\u000fT\u0010 $U\u0016X\u0012K;\u0002\u0015\u000eh";
      b[29] = "><o\nF6hgf\u0017&Ȋ\u0001a0\u0014\u001e\":noN\u001d";
      b[30] = "$^.<K\tuB97.Á\u0014\n/ WP([37\\";
      b[31] = "7LLh\ryo\u0010@z1$c\u0000Aw]\u00160D\u001f+\u000eA7\u0007N(Z0~\u0002^|1{5\u0019Jw]{5\fJ\u0010";
      b[32] = "\u00158=8Y\u0018_>t(:\bI'\u001a>^\u001aI[-<\u0001Y]2%f]\u000e$";
      b[33] = "T4\u0005$/\u0004T,\u000f3R\u0000P:9\u001b\u0018oWy\u000f,#\u0003\u0004>\u0000&R";
      b[34] = "D\"+`>tOa`9Lԇ)n{,5,\u0014 r>vH";
      b[35] = "W*o\u001230R-\"\u0006\u0002eX.y\u000fU2\t{\"]\u0002eP1lR9`W|x";
      b[36] = ">x }\u0000\u0000j=dwg\u0000h?^s\u0002\u0002K$bW\u0001\u0013d?i\u001a\\\u0015; \"|\u0007Tu~\u0018$\u0007\u001e|'%j\u000e\f?C";
      b[37] = "\u001b%\u0012\u001eoa@d\\@UbM#L\u001a9P\u001do\u0016LUjN$K\u0007>u\u0019'\u001d}";
      b[38] = "\u0002!?^1;Y`q\u0000\u000b8T'aZg\n\u0003`:\u0004;]R:?]r/\u00069jE\u000b";
      b[39] = "\u0014DWc\u000f\n\t\u001bQz4\u0000\u0016\\[eX2A\u001c\u000b9\u000fe\u0015IIs\u0005^\u0010N\u0004g4\b\u0015[\\x_\u0017BX\n\u0002";
      b[40] = ")\u0000\u0007K&W}ECAAYtGRV9_vRCA\f^nZC]\u001fUy;\u0004V\u007f[(]_\u00171\u0005\u0012\u0001\u0004I*_~\u0001\u0004\\*8.\u000b\u0007\u0012-\u0002t\\MHA";
      b[41] = "r,~\u0018 \u000f&hyP\u001bӝOi\"\u0010bQ*?y\u0019\u007f";
      b[42] = "\u007f]Q\u0018L;b\u0002W\u0001w1}E]\u001e\u001b\u0003.\u0000\u0004BwmkV\u0005\u0012\u0006$nFQy";
      b[43] = "=1?\u0016)\fiu8^\u0012[\u0000$sLtS0/o\u001dc2o9k@s\u0002d%:W\u0012";
      b[44] = "\u001f\u0016\u0001MM6]M@Q,+I&\rQ@0@F\u0013I";
      b[45] = ")=n\u000b_\u0012r| Ue\u0011\u007f;0\u000f\t#(|kR\\ty&n\b\u001c\u0006-%;\u0010e";
      b[46] = "?E{tm4k\u0001|<Vʱ\u0002\u0004?z50d_~4k";
      b[47] = "\u0018&;f$_I:,mA\fE>\u0013y=\u0002T3\u0015x%\u0004RBee\u007f\u0000\u0012$>$1^()e|y\u0011\u00109`n.cA08o<\bA(2xA";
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
               var12 = b(1049702628529018L, 0L);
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
               var23 = b(1049702628529018L, 0L);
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
               var23 = b(1049702628529018L, 0L);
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
         if (var8 != 211 && var8 != 163 && var8 != 229 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'D') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_314053" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
