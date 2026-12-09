package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_CDCC0A() implements class_11244 {
   private final class_8030 ơ;
   private final RenderPipeline Ў;
   private final class_8030 ҟ;
   private final class_11231 ɦ;
   private final int η;
   private final List<C_06B19D> Β;
   private final Matrix3x2f Ǐ;
   private final int ұ;
   private static final long a = C_D10D50.a(-3178943731848862131L, -26877300796055706L, MethodHandles.lookup().lookupClass()).a(214549679234285L);
   private static final Object[] b = new Object[42];
   private static final String[] c = new String[42];

   public int ȫ() {
      long var1 = a ^ 21749613834058L;
      long var10001 = 6044534281039699665L;
      return this.ұ;
   }

   public class_8030 comp_4274() {
      long var1 = a ^ 27658032849376L;
      long var10001 = -2500945583055349601L;
      return this.ҟ;
   }

   public class_8030 comp_4069() {
      long var1 = a ^ 94774155774002L;
      long var10001 = 8402022521727206202L;
      return this.ơ;
   }

   private C_CDCC0A(RenderPipeline var1, class_11231 var2, class_8030 var3, class_8030 var4, Matrix3x2f var5, int var6, int var7, List<C_06B19D> var8) {
      this.Ў = var1;
      this.ɦ = var2;
      this.ơ = var3;
      this.ҟ = var4;
      this.Ǐ = var5;
      this.ұ = var6;
      this.η = var7;
      this.Β = var8;
   }

   public void method_70917(class_4588 var1) {
      long var2 = a ^ 101177374340626L;
      C_CDCC0A var4 = this;
      Iterator var6;
      Iterator var10000 = var6 = a<"Ñ">(a<"p">(this, 773303701280769669L, var2), 772435963632942987L, var2);

      while (a<"Ñ">(var10000, 772491487749077446L, var2)) {
         C_06B19D var5;
         C_06B19D var16 = var5 = (C_06B19D)a<"Ñ">(var6, 773270304321936604L, var2);
         C_FA591D var14 = a<"Ñ">(var16, 772362570278077976L, var2);
         float var7 = (float)(a<"Ñ">(var16, 772225928733085848L, var2) + a<"Ñ">(var14, 773050368311941457L, var2));
         float var8 = (float)(a<"Ñ">(var16, 773082837663719974L, var2) + a<"Ñ">(var14, 771859873193069214L, var2));
         float var9 = (float)((double)var7 + a<"Ñ">(var14, 771259697929323539L, var2));
         float var10 = (float)((double)var8 + a<"Ñ">(var14, 772717681959555014L, var2));
         var10000 = var6;
         float var11 = ((float)a<"Ñ">(var14, 771327717977995165L, var2) + 0.5F) / (float)a<"p">(var4, 772983225638160265L, var2);
         float var12 = ((float)a<"Ñ">(var14, 772820707575573557L, var2) + 0.5F) / (float)a<"p">(var4, 773166518623028637L, var2);
         float var13 = ((float)(a<"Ñ">(var14, 771327717977995165L, var2) + a<"Ñ">(var14, 772612182778361119L, var2)) - 0.5F)
            / (float)a<"p">(var4, 772983225638160265L, var2);
         float var15 = ((float)(a<"Ñ">(var14, 772820707575573557L, var2) + a<"Ñ">(var14, 772719558967058172L, var2)) - 0.5F)
            / (float)a<"p">(var4, 773166518623028637L, var2);
         a<"Ñ">(
            a<"Ñ">(a<"Ñ">(var1, a<"p">(var4, 771971488781637219L, var2), var7, var8, 773358129970952446L, var2), var11, var12, 773489964884886965L, var2),
            a<"Ñ">(var5, 771892088181101454L, var2),
            772021140075127485L,
            var2
         );
         a<"Ñ">(
            a<"Ñ">(a<"Ñ">(var1, a<"p">(var4, 771971488781637219L, var2), var7, var10, 773358129970952446L, var2), var11, var15, 773489964884886965L, var2),
            a<"Ñ">(var5, 771892088181101454L, var2),
            772021140075127485L,
            var2
         );
         a<"Ñ">(
            a<"Ñ">(a<"Ñ">(var1, a<"p">(var4, 771971488781637219L, var2), var9, var10, 773358129970952446L, var2), var13, var15, 773489964884886965L, var2),
            a<"Ñ">(var5, 771892088181101454L, var2),
            772021140075127485L,
            var2
         );
         a<"Ñ">(
            a<"Ñ">(a<"Ñ">(var1, a<"p">(var4, 771971488781637219L, var2), var9, var8, 773358129970952446L, var2), var13, var12, 773489964884886965L, var2),
            a<"Ñ">(var5, 771892088181101454L, var2),
            772021140075127485L,
            var2
         );
      }
   }

   public Matrix3x2f Һ() {
      long var1 = a ^ 126685023244693L;
      long var10001 = -1355098845688303132L;
      return this.Ǐ;
   }

   public int ʑ() {
      long var1 = a ^ 100802193981142L;
      long var10001 = 179811326074441049L;
      return this.η;
   }

   public RenderPipeline comp_4055() {
      long var1 = a ^ 52146335577275L;
      long var10001 = 585170958453885948L;
      return this.Ў;
   }

   public class_11231 comp_4056() {
      long var1 = a ^ 78368526367213L;
      long var10001 = 380600549801297866L;
      return this.ɦ;
   }

   public List<C_06B19D> ɼ() {
      long var1 = a ^ 44304572553867L;
      long var10001 = -1863883518158951908L;
      return this.Β;
   }

   static {
      a();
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
               case 0 -> 11;
               case 1 -> 52;
               case 2 -> 39;
               case 3 -> 1;
               case 4 -> 8;
               case 5 -> 51;
               case 6 -> 38;
               case 7 -> 28;
               case 8 -> 2;
               case 9 -> 62;
               case 10 -> 13;
               case 11 -> 40;
               case 12 -> 5;
               case 13 -> 24;
               case 14 -> 61;
               case 15 -> 18;
               case 16 -> 60;
               case 17 -> 26;
               case 18 -> 57;
               case 19 -> 41;
               case 20 -> 21;
               case 21 -> 20;
               case 22 -> 30;
               case 23 -> 29;
               case 24 -> 22;
               case 25 -> 10;
               case 26 -> 53;
               case 27 -> 19;
               case 28 -> 9;
               case 29 -> 49;
               case 30 -> 54;
               case 31 -> 50;
               case 32 -> 27;
               case 33 -> 25;
               case 34 -> 58;
               case 35 -> 3;
               case 36 -> 34;
               case 37 -> 45;
               case 38 -> 47;
               case 39 -> 16;
               case 40 -> 35;
               case 41 -> 6;
               case 42 -> 42;
               case 43 -> 43;
               case 44 -> 46;
               case 45 -> 31;
               case 46 -> 7;
               case 47 -> 4;
               case 48 -> 17;
               case 49 -> 12;
               case 50 -> 33;
               case 51 -> 48;
               case 52 -> 59;
               case 53 -> 36;
               case 54 -> 32;
               case 55 -> 56;
               case 56 -> 14;
               case 57 -> 63;
               case 58 -> 37;
               case 59 -> 44;
               case 60 -> 0;
               case 61 -> 55;
               case 62 -> 23;
               default -> 15;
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
      b[0] = "I~\u000b\u007fF\\Ud\t#\\HEgB2X@Cb\u0018\u007f]DV`B#QGBi\u001e\u007fЧ";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "\bQ\u000fsk\b\u0016Y\u0015<\t\u0014\u0011D";
      b[3] = "&\\1A`?&\\&\u001dl0<\u0017&\u0003l%;f}_>f";
      b[4] = "\u007f\n!:]@v\u0004\"s\u001eMp\u00046q\u0003K2\u0015%dUCu\u000b):bJr\u0001)f`Fl\u0000 }^J";
      b[5] = "y\u0006\u0001\u0006$\u0011{\u0018He/\nd\u001d\u001e\u001b6Lp";
      b[6] = "A\u0018nKKCA\u0018y\u0017GL[Sy\tGY\\\"+T\u0014\u0019\u001e";
      b[7] = "\\+HphO@1J,r[P2\u0001=vSV7[psWC5\u0001,\u007fTW<]pȥ";
      b[8] = double.class;
      c[8] = "java/lang/Double";
      b[9] = "~\u001fN\u0011gKb\u0005LM}_r\u0006\u0007\\yWt\u0003]\u0011|Sa\u0001\u0007MpPu\b[\u0011Н";
      b[10] = ",)WW0i2!M\u0018Wh#:@Bqn";
      b[11] = "[HXI\buPGI\u0006i{[LM\\";
      b[12] = "\u000ej\u001eM\u0011D\u000ej\t\u0011\u001dK\u0014!\t\u000f\u001d^\u0013P^VD\u0015";
      b[13] = "y?SE\u0014\u0011{!\u001a&\u001f\nd$LX\u0006Lp.";
      b[14] = float.class;
      c[14] = "java/lang/Float";
      b[15] = boolean.class;
      c[15] = "java/lang/Boolean";
      b[16] = ")d\u0019w\u0015e8$@\u0014Ӆ\u0019\u007f7\u0007jL|+!\u000f,";
      b[17] = "\t\u0001\u0010%{4\u0005@\b\u007f\u0005Ņ4\u0004\u0001(e=\r^\u0019{j]";
      b[18] = "2G{4K\f5L}l&ɳ\f\u001ftfF\u001d5El5I}";
      b[19] = "{B]En`j\u0002\u0004&θ\u001c-\u0011CX7yy\u0007K\u001e";
      b[20] = "\fR\u000fu\u007f\u007fBQ\f \u0018(^HLN'7R\u0004O?%\u007fBI0";
      b[21] = "*/\u0000^\u0003q;oY=ϰ\r|lY@Uc#wWO";
      b[22] = "\u0010Q\u0006q\u000ba\u001eY\f-1xM]\\.]J\u001f\u0019\fp\f\u001d\u0011EQ2\\eNGB;1,]OS3RbR\\RI\u0000`NNF*No]O<yA'\u0018\u001b@wI-D!";
      b[23] = "\u0014d3\\H\u0013\u001al9\u0000r\nIhi\u0003\u001e8\u001e.8]Io\u0015ig\u000b\b\f[ft\nr^Yzf\u001e\u0011\u0010VigdB\u001f\u001e,3\u0018L\u0017\u0014p\t";
      b[24] = ";(r5\u0000dd3|:?k~96!CmxTs\"\u00001ee=!\u0003d\u0002";
      b[25] = "x\u0006\u0018F'c6\u0005\u001b\u0013@2.\u0017a\u00100.G\u0005X\u0003$jw\u0013KCxR";
      b[26] = "sy\u0010\u001c\r@b9I\u007fӳ<&)\u001c\u0002\u0002[|>H\u0018";
      b[27] = "[\u0013{\u001b>\u000bWRcA@Џf\u0012w\u0006>R\u0003Fa\u000exb";
      b[28] = "Do\u0016p!$H.\u000e*_\u0080yj\u0007}?-@0\u001f.0M";
      b[29] = "s]1L\u0005l\u007f\u001c)\u0016{öN\\=Q\u00055+\b+YC\u0005";
      b[30] = "n\u001b\u0000_X\rbZ\u0018\u0005&ҘS\u001a\fBXT6N\u001aJ\u001ed";
      b[31] = "/<?-.p>|fNǮ\fzl33!k {g)";
      b[32] = "-\u0001\t\u000e,\u001b!@\u0011TRΡ\u0010\u0004\u0018\u00032\u0012)^\u0000P=r";
      b[33] = "H~\u0010aM_Ou\u00169 Ơv\"\u0002#^\u001e\u0013v\u0014+\u0018.";
      b[34] = "l<8\u0017T-}|atǺQ8c'\u0006\u0007?zbc\u001d";
      b[35] = "\u0010%CL\u0016#\u001e-I\u0010,:M)\u0019\u0013@\b\u001bdEM\u0011_\u00199\u0000\n\u001c:M/\bL,oPoANPaXe\u001dt";
      b[36] = "Pz\u0019\u007f>\u0011A:@\u001cȹm\u0003(\u001dl<PT/\u0010v";
      b[37] = ">?\u0016\u000eEk94\u0010V(ϲ\u0000g\u0019\\Hz9=\u0001\u000fG\u001a";
      b[38] = "\u0010R\u001bv<5\u0001\u0012B\u0015ѓIDR\u0002u5 \u0001\u0003\u0018r";
      b[39] = "|%e$;\u0012{.c|VӠB}#\u007f2\u001d+qbghc";
      b[40] = "\u0013k=\u000f\u0016\u0011\u001f*%UhƩ.n,\u0002\b\u0018\u001744Q\u0007x";
      b[41] = "\u0000\u001c\n,\u0006x\f]\u0012vxԼ=\u001d\u00061\u0006!XI\u00109@\u0011";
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
               var12 = b(785689808626618L, 0L);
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
               var23 = b(785689808626618L, 0L);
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
               var23 = b(785689808626618L, 0L);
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
         if (var8 != 'p' && var8 != 225 && var8 != 228 && var8 != 'h') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_CDCC0A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
