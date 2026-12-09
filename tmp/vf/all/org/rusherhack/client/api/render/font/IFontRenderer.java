package org.rusherhack.client.api.render.font;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IFontRenderer extends IScissorable {
   long a = C_D10D50.a(-5399151260858958125L, -202908161724040244L, MethodHandles.lookup().lookupClass()).a(166397856148768L);
   Object[] i = new Object[44];
   String[] j = new String[44];

   double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8);

   default double drawWrappedText(class_5348 var1, double var2, double var4, int var6, boolean var7, double var8, double var10) {
      long var12 = a ^ 77764721861272L;
      return c<"a">(this, null, var1, var2, var4, var6, var7, var8, var10, -5048343086684688372L, var12);
   }

   double getFontHeight();

   default double drawString(class_5481 var1, double var2, double var4, int var6) {
      long var7 = a ^ 133526885954780L;
      return c<"a">(this, null, var1, var2, var4, var6, c<"a">(this, 3437936851849664750L, var7), 3437900057233505387L, var7);
   }

   default double drawString(String var1, double var2, double var4, int var6) {
      long var7 = a ^ 85621335234559L;
      return c<"a">(this, null, var1, var2, var4, var6, c<"a">(this, 5518376242336119757L, var7), 5519565501523643603L, var7);
   }

   double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

   void setDefaultShadowState(boolean var1);

   default String trimStringToWidth(String param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/render/font/IFontRenderer.a J
      // 03: ldc2_w 75202139856277
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -4108293522844911796
      // 0c: lload 4
      // 0e: invokedynamic ß (JJ)I bsm=org/rusherhack/client/api/render/font/IFontRenderer.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: istore 6
      // 15: aload 0
      // 16: astore 7
      // 18: aload 7
      // 1a: aload 1
      // 1b: ldc2_w -4111170232182886261
      // 1e: lload 4
      // 20: pop2
      // 21: pop2
      // 22: checkcast java/lang/String
      // 25: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 2a: dload 2
      // 2b: dcmpg
      // 2c: ifgt 3f
      // 2f: aload 1
      // 30: areturn
      // 31: ldc2_w -4111746826433041951
      // 34: lload 4
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: new java/lang/StringBuilder
      // 42: dup
      // 43: invokespecial java/lang/StringBuilder.<init> ()V
      // 46: astore 0
      // 47: bipush 2
      // 48: bipush 5
      // 49: iand
      // 4a: bipush 1
      // 4b: dup
      // 4c: pop2
      // 4d: dup
      // 4e: istore 8
      // 50: aload 1
      // 51: ldc2_w -4108363445275491198
      // 54: lload 4
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/String.length ()I
      // 5b: if_icmpge db
      // 5e: aload 7
      // 60: aload 1
      // 61: iload 8
      // 63: ldc2_w -4111620328787963066
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/String.charAt (I)C
      // 6d: istore 9
      // 6f: aload 0
      // 70: ldc2_w -4110685947854875458
      // 73: lload 4
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 7a: iload 9
      // 7c: invokedynamic makeConcatWithConstants (Ljava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 81: ldc2_w -4111170232182886261
      // 84: lload 4
      // 86: pop2
      // 87: pop2
      // 88: checkcast java/lang/String
      // 8b: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 90: dload 2
      // 91: dcmpl
      // 92: iload 6
      // 94: ifne d8
      // 97: ifle c5
      // 9a: goto ab
      // 9d: ldc2_w -4111746826433041951
      // a0: lload 4
      // a2: pop2
      // a3: pop2
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: aload 0
      // ac: ldc2_w -4110685947854875458
      // af: lload 4
      // b1: pop2
      // b2: pop2
      // b3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // b6: areturn
      // b7: ldc2_w -4111746826433041951
      // ba: lload 4
      // bc: pop2
      // bd: pop2
      // be: checkcast net/minecraft/class_151
      // c1: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c4: athrow
      // c5: aload 0
      // c6: iinc 8 1
      // c9: iload 9
      // cb: ldc2_w -4107327651414949567
      // ce: lload 4
      // d0: pop2
      // d1: pop2
      // d2: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // d5: pop
      // d6: iload 8
      // d8: goto 50
      // db: aload 0
      // dc: ldc2_w -4110685947854875458
      // df: lload 4
      // e1: pop2
      // e2: pop2
      // e3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // e6: areturn
   }

   default double drawString(class_5348 var1, double var2, double var4, int var6) {
      long var7 = a ^ 50594545266622L;
      return c<"a">(
         this,
         null,
         c<"a">(c<"ß">(3808106138813713854L, var7), var1, 3806900633373531591L, var7),
         var2,
         var4,
         var6,
         c<"a">(this, 3806762318554350476L, var7),
         3807662170474129161L,
         var7
      );
   }

   double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8);

   default double drawWrappedText(class_5348 var1, double var2, double var4, int var6, double var7, double var9) {
      long var11 = a ^ 138132895755381L;
      return c<"a">(this, null, var1, var2, var4, var6, c<"a">(this, 3971899489749123143L, var11), var7, var9, 3971495021729660641L, var11);
   }

   default List<String> splitString(String var1, double var2) {
      long var4 = a ^ 43233821285341L;
      IFontRenderer var9 = this;
      int var10000 = c<"ß">(-9170612385380554509L, var4);
      ArrayList var7 = new ArrayList();
      int var6 = var10000;

      label69: {
         String var10001;
         label64: {
            try {
               var22 = var1;
               var10001 = c<"ß">("K", -9172375674255074976L, var4);
               if (var6 == 0) {
                  break label64;
               }

               if (c<"a">(var1, var10001, -9172460460071624790L, var4)) {
                  break label69;
               }
            } catch (class_151 var14) {
               throw c<"ß">(var14, -9171502315293364311L, var4);
            }

            var22 = var1;
            var10001 = c<"ß">("a", -9172375674255074976L, var4);
         }

         String[] var18 = c<"a">(var22, var10001, -9171567898473094645L, var4);
         StringBuilder var16 = new StringBuilder();
         String[] var20 = var18;
         int var21 = var18.length;
         var10000 = 3 ^ 3;
         boolean var27 = true;
         int var17 = var10000;

         while (var10000 < var21) {
            String var19 = var20[var17];

            label51: {
               try {
                  double var28;
                  var10000 = (var28 = c<"a">(var9, c<"ß">(var16, -9171415215468424123L, var4) + var19, -9170926140203829565L, var4) - var2) == 0.0
                     ? 0
                     : (var28 < 0.0 ? -1 : 1);
                  if (var6 == 0) {
                     continue;
                  }

                  if (var10000 <= 0) {
                     break label51;
                  }
               } catch (class_151 var13) {
                  throw c<"ß">(var13, -9171502315293364311L, var4);
               }

               c<"a">(var7, c<"a">(var16, -9170582423854787850L, var4), -9170486552664687619L, var4);
               var16 = new StringBuilder();
            }

            StringBuilder var26 = c<"a">(var16, var19, -9172278887327321375L, var4);
            var17++;
            c<"a">(var26, c<"ß">("\u0001", -9172296188570012520L, var4), -9172278887327321375L, var4);
            var10000 = var17;
         }

         c<"a">(var7, c<"a">(var16, -9170582423854787850L, var4), -9170486552664687619L, var4);
         return var7;
      }

      String[] var8;
      int var15 = (var8 = c<"a">(var1, c<"ß">("+", -9172296188570012520L, var4), -9171567898473094645L, var4)).length;
      var10000 = 3 ^ 3;
      boolean var10002 = true;
      int var10 = var10000;

      while (true) {
         if (var10000 >= var15) {
            var24 = var7;
            break;
         }

         String var11 = var8[var10];

         try {
            var24 = var7;
            if (var6 == 0) {
               break;
            }

            var10++;
            c<"a">(var7, c<"a">(var9, var11, var2, -9170751074251058816L, var4), -9171816695169865864L, var4);
            var10000 = var10;
         } catch (class_151 var12) {
            throw c<"ß">(var12, -9171502315293364311L, var4);
         }
      }

      return var24;
   }

   double getStringWidth(String var1);

   default double drawWrappedText(String var1, double var2, double var4, int var6, boolean var7, double var8, double var10) {
      long var12 = a ^ 83013387607380L;
      return c<"a">(this, null, var1, var2, var4, var6, var7, var8, var10, 446944952450064612L, var12);
   }

   double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

   default double drawString(String var1, double var2, double var4, int var6, boolean var7) {
      long var8 = a ^ 49503216912436L;
      return c<"a">(this, null, var1, var2, var4, var6, var7, 1392192066523239192L, var8);
   }

   default double drawWrappedText(String var1, double var2, double var4, int var6, double var7, double var9) {
      long var11 = a ^ 136850908904151L;
      return c<"a">(this, null, var1, var2, var4, var6, c<"a">(this, 2431104168072337125L, var11), var7, var9, 2427697381496948583L, var11);
   }

   boolean getDefaultShadowState();

   void begin(class_332 var1);

   void end();

   default double drawString(class_5348 var1, double var2, double var4, int var6, boolean var7) {
      long var8 = a ^ 42377366800573L;
      return c<"a">(
         this, null, c<"a">(c<"ß">(-3181207293853619523L, var8), var1, -3181833279624922428L, var8), var2, var4, var6, var7, -3182778192892182518L, var8
      );
   }

   default double drawString(class_5481 var1, double var2, double var4, int var6, boolean var7) {
      long var8 = a ^ 134500330006821L;
      return c<"a">(this, null, var1, var2, var4, var6, var7, -5598857511780474478L, var8);
   }

   boolean isBuilding();

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 4;
               case 2 -> 13;
               case 3 -> 14;
               case 4 -> 39;
               case 5 -> 6;
               case 6 -> 50;
               case 7 -> 44;
               case 8 -> 46;
               case 9 -> 15;
               case 10 -> 29;
               case 11 -> 60;
               case 12 -> 21;
               case 13 -> 49;
               case 14 -> 19;
               case 15 -> 41;
               case 16 -> 1;
               case 17 -> 62;
               case 18 -> 45;
               case 19 -> 42;
               case 20 -> 63;
               case 21 -> 37;
               case 22 -> 8;
               case 23 -> 2;
               case 24 -> 38;
               case 25 -> 47;
               case 26 -> 20;
               case 27 -> 33;
               case 28 -> 32;
               case 29 -> 40;
               case 30 -> 51;
               case 31 -> 9;
               case 32 -> 35;
               case 33 -> 27;
               case 34 -> 10;
               case 35 -> 5;
               case 36 -> 53;
               case 37 -> 61;
               case 38 -> 16;
               case 39 -> 56;
               case 40 -> 48;
               case 41 -> 31;
               case 42 -> 52;
               case 43 -> 24;
               case 44 -> 3;
               case 45 -> 0;
               case 46 -> 7;
               case 47 -> 28;
               case 48 -> 18;
               case 49 -> 34;
               case 50 -> 58;
               case 51 -> 54;
               case 52 -> 26;
               case 53 -> 36;
               case 54 -> 11;
               case 55 -> 55;
               case 56 -> 59;
               case 57 -> 43;
               case 58 -> 23;
               case 59 -> 30;
               case 60 -> 22;
               case 61 -> 57;
               case 62 -> 25;
               default -> 12;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      i[0] = "\u000b\r\u001ev\u0001\u0017\u0017\u0017\u001c*\u001b\u0003\u0007\u0014W;\u001f\u000b\u0001\u0011\rv\u0012\u0012\rQ\u000b=\u001d\u0006\u0001\rW>\u001c\f\u0010Q0\u001e\u001c\f\u0010-\u001c6\u0017\u0007\u0016\u001a\u000b";
      i[1] = "}P\u0004n9R}P\u001325]g\u001b\u0013,5H`jDul\f";
      i[2] = "[A\u001d,h][A\npdRA\n\nndGF{\\6=\u0005";
      i[3] = double.class;
      j[3] = "java/lang/Double";
      i[4] = int.class;
      j[4] = "java/lang/Integer";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = "\u0015P^M]C\u001e_O\u0002 [\rXFK";
      i[7] = "T{\u001b\n\"\u001eT{\fV.\u0011N0\fH.\u0004IA]\u0010x@";
      i[8] = "\u0002\u0018e\u0006$'\u0002\u0018rZ((\u0018SrD(=\u001f\"$\u001b}v";
      i[9] = "i^\u007fQ?Ii^h\r3Fs\u0015h\u00133Std:Jc";
      i[10] = char.class;
      j[10] = "java/lang/Character";
      i[11] = "kV]Jp/`YL\u0005\r7s^EL\u001c6h[ON,";
      i[12] = "\u001bxphV\f\u0007br4L\u0018\u0017a9%H\u0010\u0011dchE\t\u001d$t)J\u001f\u001dm9\fW\u0016\u001aIx(B\u0010\u0013\u007fe'P\u0010\u001bd";
      i[13] = "F\u0000hVRk3 cYC$N8p^Jm&";
      i[14] = "\u0018Vm}h\u001e\u0013Y|2\t\u0010\u0018Rxh";
      i[15] = ",W{?\u000f\\2_apm@5B";
      i[16] = "\f\u00109]\u0010<\u0010\n;\u0001\n(\u0000\tp\u0010\u000e \u0006\f*]\u00039\nL+\u0007\u000b%\u0010L1\u0011\b,\u0000\u0016-]2%\u0002\u001b;\u0001/,\u0010\u0011?\u0014\u0007";
      i[17] = "4oq\u0012\b\r(usN\u0012\u00198v8_\u0015\n>3uS\u0017\u0015:sr\u00129\u00176pwR\u001e-/tzO";
      i[18] = "_Xoq\u0019yTW~>t}TKJuF`PWzu";
      i[19] = "\u0007bqF3\b\u0019jk\t^\u0012\u0001obDi\u0014\u0002m";
      i[20] = "'a\t-tnphB>\u0011yccS0\u0011>}<S)}itw@L 8k`P*)8gd2";
      i[21] = "Z\u0006\u0015X|d\u0018\b\u0010#~]]\u0016G\u0012kl\u0018\u0011\u001bY\u0017c\u001dQO_&&\u001a\r\u0004#";
      i[22] = "T\u001a2!k1\u0003\u0013y2\u000e#\u0001\u0018t-I3h\u00157 j&\u0002\u001cy\"c]T\u001a2!k1\u0003\u0013y2\u000e";
      i[23] = "9\u0007's\u001d\u001cn\u000el`x\u001be\bf[\u0004p?\u001a&y\u0013L8^}qxO?\u001dxs\u0000My\u000f-\u0012";
      i[24] = "vx[\u001e:\u00144v^e=W&ik\u0019+L)y0\u00144W#fZYhSO*V^0H#}_\u0015#-u+\\\u0019kC$t\u000f\u0001Q\u0017rzL_?F-)TekVu}[Yl\u0012.u0^!Ts(NU6P+\u0016\nX=Qux[\u0007nIO";
      i[25] = "\u0017\u0015\u0013^IxM\u001bR\u0004)ɥ'O\u0017YB|\u001bHS\u0002J\u0017";
      i[26] = "FANl\u000e|G\u0007\u0018mdg\u0011'^w\u0005}\u0019|\u001ek_z\u0013\u0010Ib\u0014iv";
      i[27] = "\u0017sLeJ\u007f\u001bb]75f\u0012c/n\u000bo\u001atEgEm\u0013\u000f\u0014wL3@q\u001f`Hk~";
      i[28] = "n\u000en^\u0019-!\u0001r^i\">\u0019rI\u0005\u0010j]/\u0017VGn\u000en^\u0019-!\u0001r^i";
      i[29] = "VL(vMq\u0014B-\rI%\u0013y?wG.\u0000}\"aZ(o\u001e%6G-\u0003I,}THU\u001f/q\u001c&\u0004@|i&";
      i[30] = "G?3<M\u0000\u000516GJC\u0017.\u0007=OA\u0006<4\u001bKI\u0002Q)\"\\U\u000e;d~X9B7c&CU\u0015>(5&\u0003C=$}HR\u001cn<G\u001c\u0004\u0012-b)M[A5X}]\u0003\u0015:dz\u0019X\u001dQc7_\u0005@/h []~ke+Z\u0003\u0010::xB9Dl4;\u001cW\u00153g#&\u0003C=$}HR\u001cn<G";
      i[31] = "f\u0017|\u0019\u0014#$\u0019yb\u0004b;\u0018k9\u0003`>\u001fxbC|d\u0018r\u000e\u0014u/\u000b\u0017XBv#Cy\t\u001d%;y~\u001e\u001cx \tr\u000f\r*_";
      i[32] = "_1x&E#K9id(n5lf\"I'Y;oiZB\t6;xM.^?pk(";
      i[33] = "'ol\u0000)\u0017$~8\rJ[M-;Z+\u0012!z2\u00118wqwf\u0000/\u001b&~-\u0013J";
      i[34] = "&sFtMH'5\u0010u'Fn6GsK/*(\u0011tBC}!Zg'\u001f+\"K\u007f@\u001emtJ\u0015";
      i[35] = "*g]LkXhiX7l\u001bzviMi\u0019kdZkm\u0011o\tGRz\rcc\n\u000e~a.lV\u000f;\u0000)cIF\u0000[.eJ\rn\nq6R7:\\\u007fu\fYk\u0003,m6\r{[xb\n\n?\u0000p\t\rGy]-w\u0006P}\u0005\u00133\u000b[|[}bT\bda)4ZK:\u000fxk\tS\u0000[.eJ\rn\nq6R7";
      i[36] = ">JX;_jdD\u0019a?Ѿ\u000e\u0010\\<Tn2\u0017\u0018g\\\u0005";
      i[37] = "?(\u0001bo\u0011h!Jq\n\u0019n(U\u007fj}95\u0000haA>q[`\n";
      i[38] = "\t|\u0006Z\t+Kr\u0003!\u000ehYm6]\u0018sV}mP\u0007h\\b\u0007\u001d[l0+\u0016P^*\ni\u000f\u0011Y\u0012\n/\u0001]X|[pREb(\r~\u0011\u001b\fyR-\t!Xi\ny\u0006\u001d_-Qqm\u001a\u0012k\f,\u0013\u0011\u0005oT\u0012W\u001c\u000en\n|\u0006C]v0";
      i[39] = "N\u0002v<i9\u0019\u000b=/\f>\u0015\u000214m3\td& tn\u0002\u0007t2shr_=$0k\fT* hU";
      i[40] = "Z\u000e(WQdV\u001f9\u0005.}_\u001e\u0002QJ\u0014_\u000b-E\u0014uP\u000bw\u000b./C\u000bw\u000bP$T\u000f/5";
      i[41] = "D~&o\"\u0014\u0006p#\u0014&@\u0001\\ z P\u0019l\u0016t A\u001ao\u0016h Q\u0010\u0010vd0\u0011Cn}s4I}";
      i[42] = "+T\u000b==k*\u0012]<Wec\u0011\n:;\f$S\u001b86t&\u0015\tmW<&\u0005\u000660=`S\u0007\\";
      i[43] = "V-e#d\u0001\u0019\"y#\u0014\u000e\u0006:y4x<P~(h(kV#yk/\nQ,f\"\u0014R\u00107%k.\u0010\tv\"S";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = b(1033905841712906L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1033905841712906L, 0L);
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
                     i[var4] = var19;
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
               var23 = b(1033905841712906L, 0L);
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
         if (var8 != 204 && var8 != 'e' && var8 != 194 && var8 != 'h') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/render/font/IFontRenderer" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
