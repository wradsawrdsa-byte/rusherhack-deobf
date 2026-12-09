package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.local.LocalAccess;

public final class C_7FFF53 extends C_8509E6 {
   private final C_93551E ϴ;
   private static final long a = C_D10D50.a(-2141236420928009683L, 670431375187960869L, MethodHandles.lookup().lookupClass()).a(26798742914307L);
   private static final Object[] c = new Object[44];
   private static final String[] e = new String[44];

   @Override
   public boolean ϕ() {
      long var1 = a ^ 129983420267907L;

      try {
         long var10000 = -6479997318514253749L;
         long var4 = -6480271278510376450L;
         long var10002 = -6480636838881480012L;
         if (Globals.mc.field_1755 == this.ϴ) {
            int var6 = 3 & 5;
            return (boolean)(3 & 5);
         }
      } catch (class_151 var3) {
         long var10001 = -6476414191362520968L;
         throw a(var3);
      }

      boolean var5 = true;
      return false;
   }

   public C_7FFF53(C_75C3F6 var1, C_93551E var2) {
      super(var1);
      this.ϴ = var2;
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 115962094268196L;
      long var10001 = 8410849172534823271L;
      return this.getHeight();
   }

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7FFF53.a J
      // 03: ldc2_w 131090911271630
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4513583055816484314
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 68
      // 17: ldc2_w -4513409331054717447
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_7FFF53.ϴ Lorg/rusherhack/client/impl/C_93551E;
      // 20: ldc2_w -4513513302798254493
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_93551E.Ƚ ()Lorg/rusherhack/client/api/render/graphic/IGraphic;
      // 29: ifnull 67
      // 2c: goto 3c
      // 2f: ldc2_w -4516505030661132491
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_7FFF53.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ldc2_w 30.0
      // 3f: aload 0
      // 40: ldc2_w -4516962629909912638
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: invokevirtual org/rusherhack/client/impl/C_8509E6.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 49: ldc2_w -4512851547559417512
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 54: ldc2_w 2.0
      // 57: ddiv
      // 58: dadd
      // 59: dreturn
      // 5a: ldc2_w -4516505030661132491
      // 5d: lload 1
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/C_7FFF53.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: aload 0
      // 68: ldc2_w -4516962629909912638
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/client/impl/C_8509E6.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 71: ldc2_w -4512851547559417512
      // 74: lload 1
      // 75: pop2
      // 76: pop2
      // 77: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 7c: ldc2_w 2.0
      // 7f: dadd
      // 80: dreturn
   }

   @Override
   public void ц() {
      long var1 = a ^ 60564774775572L;
      long var10000 = 3496251161219757788L;
      long var10001 = 3496537919681556329L;
      class_437 var3 = Globals.mc.field_1755;
      long var10002 = 3496875840864330787L;
      if (Globals.mc.field_1755 != this.ϴ) {
         var10001 = 3496875840864330787L;
         C_93551E var5;
         C_93551E var6 = var5 = this.ϴ;
         var10002 = 3497272549169030260L;
         var6.ʰ(var3);
         var10000 = 3496251161219757788L;
         var10002 = 3496948658956851981L;
         Globals.mc.method_1507(var5);
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = a ^ 96013212021448L;
      int[] var19 = a<"À">(-6243492713879014880L, var6);
      IRenderer2D var15 = a<"s">(this, -6245056744975250276L, var6);
      IFontRenderer var3 = a<"s">(this, -6244621311439074364L, var6);
      Matrix3x2fStack var13 = a<"s">(var1, -6244838186418145661L, var6);
      IGraphic var16 = a<"s">(a<"Á">(this, -6243389537970897409L, var6), -6243422865020692891L, var6);
      String var5 = a<"s">(a<"Á">(this, -6243389537970897409L, var6), -6245094595505076599L, var6);
      int[] var8 = var19;

      label27: {
         try {
            if (var8 == null) {
               return;
            }

            if (var16 != null) {
               break label27;
            }
         } catch (class_151 var11) {
            throw a<"À">(var11, -6245359148691896525L, var6);
         }

         boolean var10006 = true;
         int var10007 = 3 >> 1;
         a<"s">(var3, var5, 1.0, 1.0, -1, (boolean)(3 >> 1), -6243187564349806923L, var6);
         return;
      }

      double var20 = 24.0;
      double var9 = a<"s">(this, -6244969963403520885L, var6) / 2.0 - 12.0;
      a<"s">(var15, var16, var9, var9 - 3.0, 24.0, 24.0, -6243745963016250842L, var6);
      var9 = a<"s">(var3, var5, -6244942410252461107L, var6) * 0.6;
      var9 = 0.5 + a<"s">(this, -6243758529458418803L, var6) / 2.0 - var9 / 2.0;
      a<"s">(var13, -6243635279116788706L, var6);
      a<"s">(var13, (float)var9, 28.0F, -6243288351065861671L, var6);
      a<"s">(var13, 0.6F, 0.6F, -6245260906692949440L, var6);
      boolean var10010 = true;
      int var10011 = 3 & 5;
      a<"s">(var3, var5, 0.0, 0.0, -1, (boolean)(3 & 5), -6243187564349806923L, var6);
      a<"s">(var13, -6244570843142499764L, var6);
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 42;
               case 2 -> 55;
               case 3 -> 52;
               case 4 -> 18;
               case 5 -> 59;
               case 6 -> 41;
               case 7 -> 13;
               case 8 -> 2;
               case 9 -> 57;
               case 10 -> 43;
               case 11 -> 61;
               case 12 -> 3;
               case 13 -> 37;
               case 14 -> 15;
               case 15 -> 25;
               case 16 -> 53;
               case 17 -> 31;
               case 18 -> 46;
               case 19 -> 16;
               case 20 -> 6;
               case 21 -> 54;
               case 22 -> 4;
               case 23 -> 48;
               case 24 -> 39;
               case 25 -> 8;
               case 26 -> 10;
               case 27 -> 32;
               case 28 -> 24;
               case 29 -> 30;
               case 30 -> 23;
               case 31 -> 11;
               case 32 -> 22;
               case 33 -> 35;
               case 34 -> 1;
               case 35 -> 50;
               case 36 -> 29;
               case 37 -> 38;
               case 38 -> 47;
               case 39 -> 20;
               case 40 -> 27;
               case 41 -> 40;
               case 42 -> 63;
               case 43 -> 60;
               case 44 -> 14;
               case 45 -> 21;
               case 46 -> 0;
               case 47 -> 12;
               case 48 -> 56;
               case 49 -> 19;
               case 50 -> 26;
               case 51 -> 36;
               case 52 -> 5;
               case 53 -> 33;
               case 54 -> 51;
               case 55 -> 44;
               case 56 -> 17;
               case 57 -> 49;
               case 58 -> 28;
               case 59 -> 62;
               case 60 -> 58;
               case 61 -> 7;
               case 62 -> 45;
               default -> 9;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "8<?\u0018\u0010u:\"v{\u001bn%' \u0005\u0002(1\u001d,W\u0019q";
      c[1] = "xopfb\u0012dur:x\u0006tv9+|\u000erscfy\ngq9»";
      c[2] = "*=@5cq6'Biye&$\tx}m !S5pt,aU~\u007f` =\t}~j1an]~j1\u001dBuua7*U";
      c[3] = "A51;\u001ck]/3g\u0006\u007fM,xv\u0002wK)\";\u0007s^+xç";
      c[4] = double.class;
      e[4] = "java/lang/Double";
      c[5] = "\t\u0018U\baG\u0015\u0002WT{S\u0005\u0001\u001cE\u007f[\u0003\u0004F\brB\u000fD@C}V\u0003\u0018\u001coAW\b\u000eWTv@T.";
      c[6] = "7g\r|Z\\+}\u000f @H;~D1D@={\u001e|IY1;\u00187FM=gD\u0000MG<p\u0018\u0011GG,p\u0012&";
      c[7] = "W\u00186c\u00154\\\u0017',h,O\u0010.e";
      c[8] = float.class;
      e[8] = "java/lang/Float";
      c[9] = "{\u0012\u000ei`'y\fG\nk<f\t\u0011trzr";
      c[10] = "b_ZIYHb_M\u0015UGx\u0014M\u000bUR\u007fe\u001fR\u0005";
      c[11] = "(\u0016N2t\u001d4\fLnn\t$\u000f\u0007\u007fj\u0001\"\n]2o\u00057\b\u0007ď";
      c[12] = int.class;
      e[12] = "java/lang/Integer";
      c[13] = boolean.class;
      e[13] = "java/lang/Boolean";
      c[14] = "VU\u0018-}XJO\u001aqgLZLQ`cD\\I\u000b-n]P\t\rfaI\\UQd}LIO\u0016`!d~U\u001esgDZ";
      c[15] = "IP_;\u001f\u0018UJ]g\u0005\fEI\u0016v\u0001\u0004CLL;\u0004\u0000VN\u0016ѽ";
      c[16] = "#h";
      c[17] = void.class;
      e[17] = "java/lang/Void";
      c[18] = "\u001bY-^\u0002\u001c\u001bY:\u0002\u000e\u0013\u0001\u0012:\u001c\u000e\u0006\u0006cmCX";
      c[19] = "F|}_^`F|j\u0003Ro\\7j\u001dRz[F:@\u0003";
      c[20] = "t\u001a\u000b\u0007<*h\u0000\t[&>x\u0003BJ\"6~\u0006\u0018\u0007//rF+E!=z\u0004\u001f";
      c[21] = "L\u0004_$$2G\u000bNkE<L\u0000J1";
      c[22] = "d\u0012.AZY}\b:~G\u000f{--\u0002E\tsh#\u0004UWfY:\u001eAh";
      c[23] = "?\t81-[(B.^~\u000e>|;8m9/T03k\u000e82e:{\u00192_31)\u0013B";
      c[24] = "*F\"\u0018[0iI1Ca!}\u000b\u001aL\u0000!p\u000bZ\u001a\u000eujH%H\u001d6iw";
      c[25] = "\u0017\u0010\u007f=\u0010\u0018\u0000[iRCM\u0016qv4@M\u0010FaR\u0017@SPe(FJTU\u001b";
      c[26] = "K \u000bG\"\u0014G \u0010\u0007\u0018Q\u00106\u00148\u007fS\u001dr\u001c\tfI\tM";
      c[27] = "j\u0003\u0018\\@\u0014<\bJV0\u0016>\u001b)ZJ\u00185\b-G\\\u00053gO\u0017B\u0010l^IF\t\u001dS\\\u001d\u001dJF,\u000e\u000e^Iy";
      c[28] = "y]:\u000bpS`G.4n\twC=4(\u0013\"\u0017=_i\u000e!YP\td^.J;Hy]`'nSz\u0002xZ=D~\u0003\u001e";
      c[29] = "oPr\u0017c#,_aLY4U^:W'1/\u001ekC%]jQsP5'*\u0000gRY";
      c[30] = "-=x;^Jcg%5%OppQ0^Xyel\u0017LEp\f `WI\"5&1\u001cD\u001d";
      c[31] = "|$!\u0004{82~|\n\u0000˪L~$Rdk&$.\u0016fR&e6P0lwg*\n\u0000";
      c[32] = "<lN\u001c%X%vZ#<\u00132p_G)\u00156\u0016\u0019R|Y6}XO\u007f\u0017[+U\u001fp\u00040jH\u001c>ieqKC&\u00146fOB@";
      c[33] = "Fte\u0018,W\u0005{vC\u0016ϕ|u,D|R\u0016;v\u0019r";
      c[34] = "L&%?$\u0007\u00193`yA\u0019M#?\"-+\u0019bgzA\u0017@c;|+MJ'9E+\fRao{z\u000eN;_";
      c[35] = "G|?-t6\u0011wm'\u00047\u0004q*\fx!\u001f~:W9j\fqjn?;G|Ulk`\u0004'*>x#\u0007\u0018n8?!Ag<+|\"~(>iae\u0004);n\u007f[O}?%h9\u0002ei%\u0004`\u0011#/h{2\u0002`,W";
      c[36] = "Y6G8yH\f#\u0002~\u001c]T\"Y.K\n\nr\u0000BwS\t+\u0004(-YM)";
      c[37] = "P]m/W$IGy\u0010JhLGByNoVW\u0007wH\u007f\bB6nRk7";
      c[38] = "\rzx_\u0019@C %Qbȟ=zgJ\b\u0017W)q^\r*";
      c[39] = "Rb?kT\rBq4)9\u0002;y'3E\u0019Yo2kCf";
      c[40] = ";GO\u007fQJ2\u0013I!oC=z\u0019?\u0015\\3\u0001L*P\u001a";
      c[41] = "N\u001e`zA\u0013\u0018\u00152p1\u0011\u001a\u0006DgW\u00027\u0017koQ\u0002wAe;KA\b\u0013vxH~";
      c[42] = "A\r2!\u0010\u0007\u0010\u00075$n\u0011\u0000\u0004t\u0015\u0014\u0014\u0002\rj14\u0010\u0011\u0011b<\u0001\u0019\u0017m: \u0011\u0017G\u0007i6\u0005\u0012zVda\u0014B\u0005\u0004w\"\u0017}A\u00020 Q\u0002\u0013\u0011s#nF\u0015Vqe\u0011\u0014\u0006\u0015rZU\u0012A\u00174%\u0007\u0001\u0002\u0014\u000b0\u001e\u000fD]5a\u001c\u0013\u001em";
      c[43] = "\u000e%@H\u0013LM*S\u0013)]Yhg\u0010ENT\u0014\u0003\u001e\u0012H\u000bkQ\rQK4";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(1541445644652789L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1541445644652789L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     c[var4] = var19;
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
               var23 = f(1541445644652789L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != '$' && var8 != 210 && var8 != 213) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7FFF53" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
