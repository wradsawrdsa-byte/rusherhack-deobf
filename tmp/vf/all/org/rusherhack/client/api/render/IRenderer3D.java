package org.rusherhack.client.api.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_4587;
import net.minecraft.class_4597.class_4598;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public interface IRenderer3D {
   long a = C_D10D50.a(233266626395779981L, -8240785876234497076L, MethodHandles.lookup().lookupClass()).a(86106668186749L);
   Object[] f = new Object[73];
   String[] g = new String[73];

   default void drawBox(class_2338 var1, boolean var2, boolean var3, int var4, int var5) {
      long var6 = a ^ 78436528893209L;
      b<"ã">(this, var1, 0.0, var2, var3, var4, var5, 648287420121040755L, var6);
   }

   default void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, int var10) {
      long var11 = a ^ 46825452051034L;
      b<"ã">(this, var1, var2, var4, var6, var8, var9, var10, b<"J">(var10, 1.0F, -4636603128055777108L, var11), -4629835851303939157L, var11);
   }

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, int var15, int var16) {
      long var17 = a ^ 4879786010790L;
      long var10012 = 5568146259437068091L;
      this.drawBox(var1, var3, var5, var7, var9, var11, var13, var14, 1.0F, var15, var16);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   default void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, boolean var12, boolean var13, int var14, int var15) {
      long var16 = a ^ 20340215276326L;
      int var20 = var15;
      IRenderer3D var21 = this;

      label46: {
         label54: {
            label43: {
               IRenderer3D var24;
               label55: {
                  try {
                     double var22 = 0.01;
                     long var23 = 5099906111333077705L;
                     long var10002 = 5099836235864043312L;
                     switch (IRenderer3D$1.$SwitchMap$net$minecraft$core$Direction[var11.ordinal()]) {
                        case 1:
                        case 2:
                           var24 = var21;
                           break label55;
                        case 3:
                           break label46;
                        case 4:
                           break label54;
                        case 5:
                           break label43;
                        case 6:
                           break;
                        default:
                           return;
                     }
                  } catch (class_151 var19) {
                     long var10001 = 5104987494474464712L;
                     throw a(var19);
                  }

                  double var25 = var1 + var9;
                  long var10011 = 5099143614848477273L;
                  this.drawBox(var25, var3, var5, 0.01, var9, var7, var12, var13, var14, var15);
                  return;
               }

               while (true) {
                  try {
                     if (true) {
                        long var30 = 5099143614848477273L;
                        var24.drawBox(var1, var3, var5, var7, 0.01, var9, var12, var13, var14, var20);
                        return;
                     }
                  } catch (class_151 var18) {
                     long var26 = 5104987494474464712L;
                     throw a(var18);
                  }
               }
            }

            long var27 = 5099143614848477273L;
            this.drawBox(var1, var3, var5, 0.01, var9, var7, var12, var13, var14, var15);
            return;
         }

         double var10003 = var5 + var9;
         long var28 = 5099143614848477273L;
         this.drawBox(var1, var3, var10003, var7, var9, 0.01, var12, var13, var14, var15);
         return;
      }

      long var29 = 5099143614848477273L;
      this.drawBox(var1, var3, var5, var7, var9, 0.01, var12, var13, var14, var15);
   }

   class_241 projectToScreen(class_243 var1);

   default void drawQuad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      long var26 = a ^ 110849847999058L;
      long var10017 = 2284526384329653948L;
      this.drawQuad(var1, var3, var5, var25, var7, var9, var11, var25, var13, var15, var17, var25, var19, var21, var23, var25);
   }

   default void drawBox(class_1297 var1, float var2, boolean var3, boolean var4, int var5) {
      long var6 = a ^ 42587236059550L;
      long var10008 = -1413155941062710424L;
      b<"ã">(this, var1, var2, var3, var4, var5, ColorUtils.transparency(var5, 1.0F), -1407827815244602105L, var6);
   }

   default void drawLine(class_243 var1, class_243 var2, int var3) {
      long var4 = a ^ 88509608650070L;
      long var10002 = 4662707843668132777L;
      long var10003 = 4661441463352034501L;
      long var10004 = 4662189936325546029L;
      long var10005 = 4662707843668132777L;
      long var10006 = 4661441463352034501L;
      long var10007 = 4662189936325546029L;
      long var10008 = 4662391854010842764L;
      this.drawLine(var1.field_1352, var1.field_1351, var1.field_1350, var2.field_1352, var2.field_1351, var2.field_1350, var3);
   }

   void begin(class_4587 var1, class_4598 var2, class_12075 var3);

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, DrawMode var13) {
      long var14 = a ^ 71018313548279L;
      long var10008 = 2598832593457382740L;
      boolean var10007 = var13.fill();
      long var10009 = 2596789375982040155L;
      boolean var18 = var13.outline();
      long var10010 = 2598726964378448535L;
      int var19 = var13.fillColor();
      long var10011 = 2599931958588687297L;
      int var20 = var13.outlineColor();
      var10011 = 2599314692932029064L;
      this.drawBox(var1, var3, var5, var7, var9, var11, var10007, var18, var19, var20);
   }

   default void drawBox(class_2338 var1, boolean var2, boolean var3, int var4) {
      long var5 = a ^ 66324800347250L;
      b<"ã">(this, var1, var2, var3, var4, b<"J">(var4, 1.0F, 4147653359215623812L, var5), 4147085238352606550L, var5);
   }

   void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12);

   default void drawQuad(class_243 var1, class_243 var2, class_243 var3, class_243 var4, int var5) {
      long var6 = a ^ 126789619755943L;
      long var10002 = 1028060119469067608L;
      long var10003 = 1027356724704004660L;
      long var10004 = 1027469583866568412L;
      long var10005 = 1028060119469067608L;
      long var10006 = 1027356724704004660L;
      long var10007 = 1027469583866568412L;
      long var10008 = 1028060119469067608L;
      long var10009 = 1027356724704004660L;
      long var10010 = 1027469583866568412L;
      long var10011 = 1028060119469067608L;
      long var10012 = 1027356724704004660L;
      long var10013 = 1027469583866568412L;
      long var10014 = 1033895543194583918L;
      this.drawQuad(
         var1.field_1352,
         var1.field_1351,
         var1.field_1350,
         var2.field_1352,
         var2.field_1351,
         var2.field_1350,
         var3.field_1352,
         var3.field_1351,
         var3.field_1350,
         var4.field_1352,
         var4.field_1351,
         var4.field_1350,
         var5
      );
   }

   void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17);

   default void drawLine(class_243 var1, class_243 var2, float var3, int var4) {
      long var5 = a ^ 33420319399980L;
      long var10002 = 418564348043593427L;
      long var10003 = 417297969103782335L;
      long var10004 = 416902997765363031L;
      long var10005 = 418564348043593427L;
      long var10006 = 417297969103782335L;
      long var10007 = 416902997765363031L;
      long var10009 = 418650543254641433L;
      this.drawLine(var1.field_1352, var1.field_1351, var1.field_1350, var2.field_1352, var2.field_1351, var2.field_1350, var3, var4);
   }

   default void drawBox(class_1297 var1, float var2, boolean var3, boolean var4, int var5, int var6) {
      long var7 = a ^ 53410282526178L;
      class_238 var10001 = b<"ã">(var1, -1152753449838696150L, var7);
      double var10002 = -b<"ã">(var1, -1151167289012643342L, var7);
      double var10003 = -b<"ã">(var1, -1151950487025621657L, var7);
      double var10004 = -b<"ã">(var1, -1144609424471135882L, var7);
      long var10005 = -1151026738458965765L;
      class_238 var10 = var10001.method_989(var10002, var10003, var10004);
      double[] var12 = b<"J">(var1, var2, -1149851764532886251L, var7);
      int var16 = 3 >> 2;
      boolean var22 = true;
      double var14 = var12[var16];
      long var19 = -1144981947474642209L;
      double var15 = var14 + var10.field_1323;
      int var25 = 3 >> 1;
      var10002 = var12[3 >> 1];
      long var23 = -1150991297050961928L;
      var10002 += var10.field_1322;
      boolean var10006 = true;
      var10003 = var12[2];
      var10005 = -1152851701637278985L;
      var10003 += var10.field_1321;
      var10005 = -1152050305500934509L;
      var10004 = var10.method_17939();
      long var29 = -1150064394777767027L;
      double var28 = var10.method_17940();
      long var10007 = -1152396357216823614L;
      double var30 = var10.method_17941();
      long var10011 = -1150688440747417955L;
      this.drawBox(var15, var10002, var10003, var10004, var28, var30, var3, var4, var5, var6);
   }

   default void begin(class_4587 var1, class_4598 var2) {
      long var3 = a ^ 78018937400323L;
      b<"ã">(
         this,
         var1,
         var2,
         b<"u">(b<"ã">(b<"u">(b<"r">(-8503770530226981785L, var3), -8503815734922127845L, var3), -8508454633229955682L, var3), -8510790195683045896L, var3),
         -8510996358586798635L,
         var3
      );
   }

   default void drawBox(class_1297 var1, float var2, DrawMode var3) {
      long var4 = a ^ 139150347992345L;
      long var10004 = -2810573408789988934L;
      boolean var10003 = var3.fill();
      long var10005 = -2817115690144692043L;
      boolean var8 = var3.outline();
      long var10006 = -2810608462896804231L;
      int var9 = var3.fillColor();
      long var10007 = -2811672998203310289L;
      b<"ã">(this, var1, var2, var10003, var8, var9, var3.outlineColor(), -2814402070353653376L, var4);
   }

   default void drawBox(class_2338 var1, DrawMode var2) {
      long var3 = a ^ 48564012381850L;
      b<"ã">(
         this,
         var1,
         b<"ã">(var2, -3207261375989353927L, var3),
         b<"ã">(var2, -3214221506258926794L, var3),
         b<"ã">(var2, -3207155727115270662L, var3),
         b<"ã">(var2, -3208325540642310996L, var3),
         -3214030319047204930L,
         var3
      );
   }

   default void drawShape(class_265 var1, double var2, double var4, double var6, DrawMode var8) {
      long var9 = a ^ 67333052874251L;
      b<"ã">(
         this,
         var1,
         var2,
         var4,
         var6,
         b<"ã">(var8, -7211224167904658776L, var9),
         b<"ã">(var8, -7208614252045513817L, var9),
         b<"ã">(var8, -7211118639223075477L, var9),
         b<"ã">(var8, -7212323499749802947L, var9),
         -7210663801472665606L,
         var9
      );
   }

   @Deprecated
   default void setLineWidth(float var1) {
   }

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, int var15) {
      long var16 = a ^ 124228700724534L;
      long var10012 = -519285670746161216L;
      int var10010 = ColorUtils.transparency(var15, 1.0F);
      long var10011 = -516877555746007479L;
      this.drawBox(var1, var3, var5, var7, var9, var11, var13, var14, var15, var10010);
   }

   boolean isBuilding();

   void drawQuad(
      double var1,
      double var3,
      double var5,
      int var7,
      double var8,
      double var10,
      double var12,
      int var14,
      double var15,
      double var17,
      double var19,
      int var21,
      double var22,
      double var24,
      double var26,
      int var28
   );

   default void begin(class_4587 var1) {
      long var2 = a ^ 95941398495694L;
      b<"ã">(this, var1, b<"ã">(b<"ã">(b<"r">(2608033295515261354L, var2), 2605688644509219761L, var2), 2607463998155995800L, var2), 2605481588030157187L, var2);
   }

   void setDepthTest(boolean var1);

   void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15);

   default void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, int var10, int var11) {
      long var12 = a ^ 46888933495730L;
      b<"ã">(this, var1, var2, var4, var6, var8, var9, 1.0F, var10, var11, -5308233472393234432L, var12);
   }

   void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8);

   default void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, DrawMode var12) {
      long var13 = a ^ 106821139957353L;
      b<"ã">(
         this,
         var1,
         var3,
         var5,
         var7,
         var9,
         var11,
         b<"ã">(var12, 2562207105209336522L, var13),
         b<"ã">(var12, 2564667624791929797L, var13),
         b<"ã">(var12, 2562171982347089161L, var13),
         b<"ã">(var12, 2561125314140652639L, var13),
         2561485261435476300L,
         var13
      );
   }

   default void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, int var6, int var7) {
      long var8 = a ^ 25638758442365L;
      b<"ã">(this, var1, var2, var4, var5, 1.0F, var6, var7, -4566706836064444885L, var8);
   }

   void end();

   default void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14) {
      long var15 = a ^ 24888123852183L;
      long var10010 = 2338351704974449942L;
      this.drawLine(var1, var3, var5, var7, var9, var11, var13, var14, var14);
   }

   default void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      long var14 = a ^ 39000986449155L;
      long var10009 = 5827769443790540342L;
      this.drawLine(var1, var3, var5, var7, var9, var11, 1.0F, var13);
   }

   default void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, boolean var12, boolean var13, int var14) {
      long var15 = a ^ 57866030795056L;
      b<"ã">(this, var1, var3, var5, var7, var9, var11, var12, var13, var14, b<"J">(var14, 1.0F, -1383339336944096314L, var15), -1381078130752661995L, var15);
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
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 37;
               case 2 -> 50;
               case 3 -> 41;
               case 4 -> 48;
               case 5 -> 57;
               case 6 -> 13;
               case 7 -> 26;
               case 8 -> 5;
               case 9 -> 2;
               case 10 -> 32;
               case 11 -> 44;
               case 12 -> 36;
               case 13 -> 28;
               case 14 -> 6;
               case 15 -> 29;
               case 16 -> 31;
               case 17 -> 25;
               case 18 -> 4;
               case 19 -> 40;
               case 20 -> 61;
               case 21 -> 12;
               case 22 -> 51;
               case 23 -> 1;
               case 24 -> 30;
               case 25 -> 46;
               case 26 -> 17;
               case 27 -> 45;
               case 28 -> 21;
               case 29 -> 56;
               case 30 -> 35;
               case 31 -> 39;
               case 32 -> 0;
               case 33 -> 11;
               case 34 -> 15;
               case 35 -> 19;
               case 36 -> 9;
               case 37 -> 8;
               case 38 -> 60;
               case 39 -> 42;
               case 40 -> 22;
               case 41 -> 16;
               case 42 -> 24;
               case 43 -> 23;
               case 44 -> 34;
               case 45 -> 18;
               case 46 -> 43;
               case 47 -> 10;
               case 48 -> 20;
               case 49 -> 3;
               case 50 -> 63;
               case 51 -> 27;
               case 52 -> 59;
               case 53 -> 49;
               case 54 -> 38;
               case 55 -> 47;
               case 56 -> 7;
               case 57 -> 58;
               case 58 -> 33;
               case 59 -> 52;
               case 60 -> 55;
               case 61 -> 53;
               case 62 -> 62;
               default -> 54;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "p3&w'wp31++xjx15+mm\tel}";
      f[1] = "\u001b\"]RSc\u001b\"J\u000e_l\u0001iJ\u0010_y\u0006\u0018\u0018M\b?M";
      f[2] = "ua%E\u000b)i{'\u0019\u0011=yxl\b\u00155\u007f}6E\u0018,s=0\u000e\u00178\u007fal\"+9tw'\u0019\u001c.)W";
      f[3] = "^&:\u0004?8^&-X37Dm-F3\"C\u001cz\u001fjf";
      f[4] = "!&\u0017\u001a\u007f7!&\u0000Fs8;m\u0000Xs-<\u001cW\u0001+ik \u000fUa-\u0010wV\r*";
      f[5] = "7\u0002\u0014s\u0001]7\u0002\u0003/\rR-I\u00031\rG*8Qo\\\u0003l";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "s\b\u0018wq:s\b\u000f+}5iC\u000f5} n2_h,";
      f[8] = "}L&L)?aV$\u00103+qUo\u00017#wP5L::{\u0010\u0006\u000e4(sR2";
      f[9] = double.class;
      g[9] = "java/lang/Double";
      f[10] = float.class;
      g[10] = "java/lang/Float";
      f[11] = int.class;
      g[11] = "java/lang/Integer";
      f[12] = "lx{E\u0010\\lxl\u0019\u001cSv3l\u0007\u001cFqB=_N";
      f[13] = "2&Wj h.<U6:|>?\u001e'>t8:Dj3m4zB!<y8&\u001e\u0000 |*\u0019_ 7";
      f[14] = boolean.class;
      g[14] = "java/lang/Boolean";
      f[15] = "\u0003\b\u0015\u001e\u0005d\u0003\b\u0002B\tk\u0019C\u0002\\\t~\u001e2S\u0003]=";
      f[16] = "+\f&u:X+\f1)6W1G176B66`mb";
      f[17] = "(\u00079:1%(\u0007.f=*2L.x=?5=\u007f'ot";
      f[18] = "a[T\u000ea\u0005}AVR{\u0011mB\u001dC|\u0002k\u0007FTz\u001c}\u0007pO\u007f\u001f||GI\u007f\u0003";
      f[19] = ")qn^b\u001d)qy\u0002n\u00123:y\u001cn\u00074K.E6M";
      f[20] = "!S\u0010q=\u0019!S\u0007-1\u0016;\u0018\u000731\u0003<iUmiG";
      f[21] = "&3.n~R:),2dF**g#`N,/=nmW o;%bC,3g\t^B'%,2iUz\u0005mq";
      f[22] = "*7";
      f[23] = "b\u0005]5\t\u000eb\u0005Ji\u0005\u0001xNJw\u0005\u0014\u007f?\u0018.U";
      f[24] = "*S@Hr1*SW\u0014~>0\u0018W\n~+7i\u0006U'";
      f[25] = "G\u0007<;\u0003<[\u001d>g\u0019(K\u001euv\u001d M\u001b/;\u00109A[.a\u0018%[[\u001e{\u0005 \\\f\u000ea\u0018%[";
      f[26] = "\"}";
      f[27] = "z\u001c_\u0000\u0015Nq\u0013NOt@z\u0018J\u0015";
      f[28] = "#d3\u000f\u0017sp-m\u0017n.`|+4\t2\u001axn\u0018\u001fxki/\u001b^B%zl\u0005\b8eo*Dn++e+\u0004Q%zz:~\u0007sjj.A\t\"u{TN^)ws5\u001dS }\u0015dN\u0005/|t7C\f%\u001a)3A\u0016{',,\u0011_B";
      f[29] = "o\u0001q|\\ln\u0005{`,0bCt|@\u00026\u0000%'\u0014U1Xxv\u0014lqBj!,";
      f[30] = "4\u0011&\u001fN\t?I(]7\u00042\n;]O\u00020\u001f*Jz\u0003(\u0017*Vo\u0002/\u0017*FP\u0003T\u001blAF_%\n-B\u0007ek\u0019n\\Q\u001f+\f(\u001d7\u00046\u0015(G\u000b\u0001=Fm'";
      f[31] = "\ny4\u0000\u001b3\u00017<0\u00002\u001df5\\2`[7k\ne'^=;VZ`ZjR";
      f[32] = "FnY~~i\u0015'\u0007f\u00074\u0005vATg1\u0007r>e`:\u0018eP5|'\u0013\u001f\u0000hk5G&@ryb\u007f!Ycj`FaCq=XAxRb?a\u0001b@5\u00071NoAu8?\u001fpP\u000fni\u000f`D0`8\u0010q>0h`\u0004yDp}&E\u001f\u000e?l5\u0019~]2e?\u007f/\u000edj>\u001e|\u0003m`XCx\u0001w>eFgQ>\u0007";
      f[33] = "l-tHq\u00032$vG\u0010\u0004<1vL|6kw'\u0017(a=}{\u0010q_j=|Q\u0010";
      f[34] = "_\u001b2X$K\u0004\u001ap\u0012\u0015\u0019\u000f\u001amir\u0013\t\u0004\t\u0012%\u001c\u0003\u0018hA(\u0015\t~";
      f[35] = "K\u0007\u001a;\u0006}\u0010\u0006Xq7/\u001b\u0006EA^p\n\u001d[~P!\u0015\f!";
      f[36] = ")/\u001fa\u000bYzfAyr\u0004j7\u0007Z\u0015\u0018\u00104\u0005j\n\b*;\u0019)\u0002h.9\u0014}JQn#\u0006*r\u0001!.\u0007jM\u000fp1\u0016\u0010\u001bY`!\u0002/\u0015\b\u007f0x B\u0003}8\u0019sO\nw^H \u0019\u0005v?\u001b-\u0010\u000f\u0010b\u001f/\nQ-g\u0000\u007fCh";
      f[37] = "\u000fS=2k`\\\u001ac*\u0012=LK%\u001ao8Z\"d$~<\u000e\u001b$>lk6\u001c=/\u007fi\u000f\\'=(Q\bE6.*hH_$y\u0012a\u0006I7%s2\u000b@=C,6ZObzl,H\u0018Z}u=[\u001ac=o/\f\"d$~<\u000e\u001b$>lk6\u0012j(\u007f7WAg!uQ\bE6.*hH_$y\u0012oQN7{+/K\\`C,6ZObzl,H\u0018Zs\":[D; /3Q\"d$~<\u000e\u001b$>lk6\u001c=/\u007fi\u000f\\'=(Q\bE6.*hH_$y\u0012a\u0006I7%s2\u000b@=C.6\tZc~+)Y\u0013Z";
      f[38] = "]i\u00131P!\u000e M))z\tw\u0015&)*[q\t{\u0016m\u000ew\u000b@\u0013m\u001e(O<L}\n't|N/\u001c!IyQ\u007fU\u0018";
      f[39] = "\u0017UcM+WXMlEBXF]dS\u0015\u000f\u001c\r9?|QK]8\u0006<KY\n";
      f[40] = "y\u0005:c(\u0017*Ld{QJ:\u001d\"J5O&\u0019],6J-Ldl,Xztcu=KxM#o/\u001c@J:~<\u001ey\n lk&~\u00131\u007fi\u001f>\t#(Q\u0018'\u00180*hX=\ng\u00128]y\bm+!VqL]{`V?\u000ebu1I.t4#!Y:K:r>H@Dmy<@!\u0017`p6&pD6\u007f7G#I?uQ\u001a'K%+l\u001f8\u001bl\u0012";
      f[41] = "1as\u001f\u0005>~y|\u0017l1`it\u0001;f:9(mR8mi(T\u0012\"\u007f>";
      f[42] = "31%\fJW`x{\u00143\np)=7T\u0016\n~%\u0011^^3>?\u0003\tf4'.\u0010\u000b_t=<G3Xm,/E\n\u0018w>x}\r\u0001f-zDM\u001btzBCT\ngx{\u0003N\u00180@|\u001a_\u000b2y<\u0000M\\\n)s\rL\u001c5'\"\u0012]fcq2\u0002IYm -\u00133V:+/\u001bR\u00057\"%}\u0003Va-$\u001cP[h'BATYry\u007fDK\t;@";
      f[43] = "=I\u0006C53n\u0000X[Ln~Q\u001ei,k|UaX+`cB\u000f\b7}h8_U o<\u0001\u001fO28\u0004\u0006\u0006^!:=F\u001cLv\u0002:_\r_t;zE\u001f\bLk5H\u001eHsedW\u000f2%3tG\u001b\r+bkVa\u0002|ii^\u0000Qq`c8Q\u0002'obY\u0002\u000f.e\u0004\u0004\u0006\r4;9\u0001\u0019]}\u0002";
      f[44] = "\u007f<BQ$p,u\u001cI]-<$Zd<'+M\u001bG1,~t[]#{FsBL0y\u007f3X^gAx*IMex80[\u001a]\u007f!!H\u0018d?;3\u001f c&* \u001d\u0019#<8w%\u001e:-+u\u001c^ ?|M\u001aOe: 7ZZ#{F}\u0015K0''.\u0018B:Av}NM; %pGG]}!r]\u0019`x>\"\u0014 ";
      f[45] = "\u0003gF\u0010\u0017(\u0012&EQ-<\u0003!@\u0006A\u000eTf\u001bX\u0012YP:L\f\u0015`\u0010 ^[-";
      f[46] = "\u0017M[s<[\u0016IQoL\f\u0016\u001eZx\u001b[LI\u0004\u0014r\u0005\u001b\u001e\u0006-2\u001f\tI";
      f[47] = "08&\u007fO\r1<,c?Q=z#\u007fSca6r\u0018\u0001S<k{!AI.<C&XX=>zfBJj\u0006}\u007fSYh?=eA\u000ePf}}XDigywD4";
      f[48] = ";3{\u0003l\u0003hz%\u001b\u0015^x+c6tToB\"\u0015y_:{b\u000fk\b\u0002|{\u001ex\n;<a\f/2<%p\u001f-\u000b|?bH\u0015\fe.qJ,L\u007f<&r+Un/$KkO|x\u001cLr^oz%\fhL8B#\u001d-Id8c\bk\b\u0002r,\u0019xTc!!\u0010r2>%#\n,\u000f;:sC\u0015";
      f[49] = "z|g;\u0002\u00045dh3k\u000b+t`%<\\q$>IU\u0002&t<p\u0015\u00184#";
      f[50] = "!a,\u001c5~ e&\u0000E\",#)\u001c)\u0010x`xG|G\u007f8%\u0016}~?\"7AE";
      f[51] = "\u00034ja \u0017X5(+\u0011LO-5zwFy65|k+\u0002a:vwJQl3|\u0011";
      f[52] = "U\u0013R\u000f\u001e\u0011\u0006Z\f\u0017gL\u0016\u000bJ:\u0006F\u0001b\u000b\u0019\u000bMT[K\u0003\u0019\u001al\\R\u0012\n\u0018U\u001cH\u0000] R\u0005Y\u0013_\u0019\u0012\u001fKDg\u001e\u000b\u000eXF^^\u0011\u001c\u000f~YG\u0000\u000f\rG\u0019]\u0012X5@\u0000L\u0001Z\f\u0000\u001a^Vb\u0005N\fM\n\u0003VC\u0005Gl^RA\u001f\u0019Q[M\u0011V ";
      f[53] = "\u001faZ`_m\u001eeP|/:\u001e2[kxmDe\u0006\u0007\u00113\u00132\u0007>Q)\u0001e";
      f[54] = "Gvv\u0007Z\u001e\u0014?(\u001f#C\u0004nn<D_~ml\f[ODbpOS/@`}\u001b\u001b\u0016\u0000zoL#FOwn\f\u001cH\u001eh\u007fvJ\u001e\u000exkIDO\u0011i\u0011IL\u0017\u0005ak\tYQD\u0007!FHB\u0018frKAH~7!\u001dNI\u001fd,\u0014D/B`.\u000e\u001a\u0012G\u007f~G#";
      f[55] = ";\u0000y\r\u001d]*AzL'I;F\u007f\u001bK{k\n%M'Lh_x\f\u001eMlUd|";
      f[56] = "\u0017]I-LG\u0006\u001cJlvS\u0017\u001bO;\u001aa@\\\u0014eF6D\u0000C1N\u000f\u0004\u001aQfv";
      f[57] = "0%q\u001b\u001c41!{\u0007lh=gt\u001b\u0000Zi$%G]\rn|x\u0011T4.fjFl";
      f[58] = "Z7tcL\u0017\rws\"-L[{y?A~\f<!`\u0015)\fzch\u0016USjwg-";
      f[59] = "d\u00157cb=7\\i{\u001bf0\u000b1t\u001b6b\r-)$q7\u000b/\u0012!q'Tkn~a3[P)b3,\\,.&0bdlu$tdYijt=]";
      f[60] = "(7Og\u000em1<G#>3; \u0017}W0A|FpS2 /KyYT";
      f[61] = "X_\u000fW\u0006|\u000b\u0016QO\u007f!\u001bG\u0017l\u0018=a\u0010\u000fJ\u0012uXP\u0015XEM_I\u0004KGt\u001fS\u0016\u001c\u007fs\u0006B\u0005\u001eF3\u001cPR&A*\rCP\u001f\u00010\u001f\u0014h\u0018\u0018!\f\u0016QX\u00023[.VA\u0013 Y\u0017\u0016[\u0001waGYV\u00007^I\bI\u0011M\b\u001f\u0018Y\u0005r\u0006N\u0007H\u007fr\u000e\u0016\u0013@\u00052\u001bPR&O}\nC\u000eG\u001cp\u0003Ih\u0016O&\fH\tEB/\u0006.TA@5X\u0013Q^\u0010|a";
      f[62] = "\t\u0018\rX\bEN\u001cZ1\u0000\u001b\u001cCZfPAI\u0017\f1U\u0003NV\u000eMRGM\u0018";
      f[63] = "9er?\u0016?+0t\"zn\f*p;\u0011\"\u0012<ik\u001c/+yt&\u001c/</x)\u0006n<2k*V\u000e6/|,\u0006#03\u0011)\u001e(75!{\u001e$.";
      f[64] = "l\fu\u001cb|?E+\u0004\u001b!/\u0014m'|=U\u0017o\u0017c-o\u0018sTkM<Lb\u0012ar2\u001d}\u0003\u001b$d\rm\u0017$*5\u0012|m+}>\u0010t\fxp7\u001a\u0012]+&8\u001bs\u000e&/2}.\n$5l@+\u0015t|U";
      f[65] = "+x\tRR\u0019uq\u000b]3\u0015wu\u000f]dB)'P1X\u0004p(\u0015]SJx";
      f[66] = "M\\#9\u0002\u0014\bUs4m\u0018\u001b'/>\u000f\u001e\u0011Eq7\r\u0011";
      f[67] = "8Jr}>,)\u000bq<\u000488\ftkh\noK/6=]k\u0017xa<d+\rj6\u0004";
      f[68] = "\u0004I/V\f0W\u0000qNumGQ7~\bhQ8v@\u0019l\u0005\u00016Z\u000b;=\u0006/K\u00189\u0004F5YO\u0001\u0003_$JM8CE6\u001du?ZT%\u001fL\u007f@Fr'KfQUp\u001e\u000b|C\u0002H\u0019\u0012mP\u0000qY\b\u007f\u00078v@\u0019l\u0005\u00016Z\u000b;=\u0006/K\u00189\u0004F5YO\u0001\u0003_$JM8CE6\u001du?ZT%\u001fL\u007f@Fr'KfQUp\u001e\u000b|C\u0002H\u0019\u0012mP\u0000qY\b\u007f\u00078x\u0017\u001el[Y+\u001a\u0017f=\u0004/\u0018\r8\u0000\u00010HD\u0001";
      f[69] = "<W:(|p=S04\f'=\u0004;#[pgSdO2.0\u0004gvr4\"S";
      f[70] = "\tu\fz(\u0000RtN0\u0019[ElSa\u007fQ8y\u0006pfF\u0007wWow<";
      f[71] = "?\u0006P\u0007NslO\u000e\u001f7+\u0006\u0018\\\u0012\u0007yb\u0018\rN\u000eBi\u001cSF\f&iM\u000fO7";
      f[72] = ">u,\u0013H\u0005-*lYy\b/|w\u0012\u0001\u001d/xw\u0002\bte%z\u0004\u001f\u00156(s\u000eyK:-j\u000f\u0003\u000b/k+iID>xw\b\u001aI7r\u0011";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(1942096104061660L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1942096104061660L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(1942096104061660L, 0L);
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
         if (var8 != 'u' && var8 != 'P' && var8 != 'r' && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/api/render/IRenderer3D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
