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
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2591;
import net.minecraft.class_2960;
import net.minecraft.class_5250;
import net.minecraft.class_7923;
import org.rusherhack.local.LocalAccess;

public final class C_B986D1 implements C_7CE394 {
   private final class_2586 ջ;
   private static final long a = C_D10D50.a(-1787934314313120136L, -9097416862835969925L, MethodHandles.lookup().lookupClass()).a(123563145545037L);
   private static final Object[] b = new Object[55];
   private static final String[] c = new String[55];

   @Override
   public int ը() {
      long var1 = a ^ 35153676717451L;
      long var10000 = 850563086333767846L;
      Module_6E4AC5 var3 = Module_6E4AC5.ü;
      class_2586 var10001 = a<"Ý">(this, 846832505459892652L, var1);
      long var10003 = 848398902509514827L;
      var10003 = 847792848810064042L;
      var10003 = 847254306782972226L;
      Color var4 = a<"ó">(var3, var10001, this.Є.с.getValue(), 847643685177003699L, var1);
      long var5 = 847027269703359242L;
      return var4.getRGB();
   }

   public class_2586 П() {
      long var1 = a ^ 83749662343993L;
      long var10001 = 392620754417938206L;
      return this.ջ;
   }

   @Override
   public class_238 b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_B986D1.a J
      // 03: ldc2_w 5198863529945
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3572349438580041593
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w 3572083411964189694
      // 1a: lload 1
      // 1b: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ldc2_w 3571461843990603352
      // 23: lload 1
      // 24: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w 3572759332164782576
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 32: ldc2_w 3571616655448738553
      // 35: lload 1
      // 36: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 4
      // 3d: ldc2_w 3572083411964189694
      // 40: lload 1
      // 41: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 3572432334622249837
      // 49: lload 1
      // 4a: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ldc2_w 3572604841667802674
      // 52: lload 1
      // 53: invokedynamic ó (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: dup
      // 59: astore 0
      // 5a: aload 3
      // 5b: ifnull bb
      // 5e: ldc2_w 3572668170936356747
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 67: ifeq ba
      // 6a: goto 7a
      // 6d: ldc2_w 3572281194627954754
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_B986D1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: ldc2_w 3571554100614577246
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 83: ldc2_w 3571704423999081368
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 8c: aload 4
      // 8e: ldc2_w 3572083411964189694
      // 91: lload 1
      // 92: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ldc2_w 3572432334622249837
      // 9a: lload 1
      // 9b: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ldc2_w 3572775345879304998
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_2338
      // a9: invokevirtual net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // ac: areturn
      // ad: ldc2_w 3572281194627954754
      // b0: lload 1
      // b1: pop2
      // b2: pop2
      // b3: checkcast net/minecraft/class_151
      // b6: invokestatic org/rusherhack/client/impl/C_B986D1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b9: athrow
      // ba: aload 0
      // bb: ldc2_w 3571704423999081368
      // be: lload 1
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // c4: aload 4
      // c6: ldc2_w 3572083411964189694
      // c9: lload 1
      // ca: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: ldc2_w 3572432334622249837
      // d2: lload 1
      // d3: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_B986D1.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8: ldc2_w 3572775345879304998
      // db: lload 1
      // dc: pop2
      // dd: pop2
      // de: checkcast net/minecraft/class_2338
      // e1: invokevirtual net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // e4: areturn
   }

   @Override
   public String getName() {
      long var1 = a ^ 2433631148904L;
      long var10000 = -7120611938685835748L;
      class_2378 var3 = class_7923.field_41181;
      long var10002 = -7123691430326732977L;
      var10002 = -7123744660993132540L;
      class_2591 var10001 = this.ջ.method_11017();
      var10002 = -7123597236199185363L;
      class_2960 var4 = var3.method_10221(var10001);
      long var7 = -7123493422527251530L;
      String var5 = var4.method_42094();
      long var8 = -7123376946020545452L;
      class_5250 var6 = class_2561.method_43471(var5);
      long var9 = -7124540403756947023L;
      return var6.getString();
   }

   @Override
   public class_243 È() {
      long var1 = a ^ 39158776392612L;
      long var10001 = 3310059727293892483L;
      var10001 = 3309850373192830736L;
      class_2338 var10000 = this.ջ.method_11016();
      var10001 = 3309881677519595783L;
      return var10000.method_46558();
   }

   public C_B986D1(Module_4CD29A var1, class_2586 var2) {
      this.Є = var1;
      this.ջ = var2;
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
               case 0 -> 37;
               case 1 -> 16;
               case 2 -> 24;
               case 3 -> 15;
               case 4 -> 62;
               case 5 -> 41;
               case 6 -> 14;
               case 7 -> 48;
               case 8 -> 52;
               case 9 -> 1;
               case 10 -> 7;
               case 11 -> 13;
               case 12 -> 23;
               case 13 -> 33;
               case 14 -> 36;
               case 15 -> 54;
               case 16 -> 21;
               case 17 -> 63;
               case 18 -> 2;
               case 19 -> 22;
               case 20 -> 17;
               case 21 -> 9;
               case 22 -> 38;
               case 23 -> 53;
               case 24 -> 6;
               case 25 -> 49;
               case 26 -> 59;
               case 27 -> 60;
               case 28 -> 57;
               case 29 -> 56;
               case 30 -> 12;
               case 31 -> 30;
               case 32 -> 27;
               case 33 -> 0;
               case 34 -> 34;
               case 35 -> 45;
               case 36 -> 42;
               case 37 -> 19;
               case 38 -> 55;
               case 39 -> 43;
               case 40 -> 28;
               case 41 -> 31;
               case 42 -> 32;
               case 43 -> 61;
               case 44 -> 40;
               case 45 -> 35;
               case 46 -> 26;
               case 47 -> 11;
               case 48 -> 51;
               case 49 -> 18;
               case 50 -> 29;
               case 51 -> 8;
               case 52 -> 5;
               case 53 -> 10;
               case 54 -> 44;
               case 55 -> 47;
               case 56 -> 20;
               case 57 -> 39;
               case 58 -> 3;
               case 59 -> 46;
               case 60 -> 58;
               case 61 -> 25;
               case 62 -> 4;
               default -> 50;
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
      b[0] = "\u001f\u001b7F7S\u0003\u00015\u001a-G\u0013\u0002~\u000b)O\u0015\u0007$F,K\u0000\u0005~\u0081";
      b[1] = "xg\tc3Kxg\u001e??Db,\u001e!?Qe]Oxf\u0014";
      b[2] = "\u00135U\u0018&\"\u00135BD*-\t~BZ*8\u000e\u000f\u0010\u0003z";
      b[3] = "D\f\u0012>:BD\f\u0005b6M^G\u0005|6XY6T&o\u001b";
      b[4] = "QII\t[\fQI^UW\u0003K\u0002^KW\u0016Ls\u000f\u0012\u000f";
      b[5] = "WzMk bWzZ7,mM1Z),xJ@\u000bsx";
      b[6] = "d\n~\u0007\"\u0003x\u0010|[8\u0017h\u00137J<\u001fn\u0016m\u00079\u001b{\u00147͙";
      b[7] = "+.\u0015\u0010\u001d{ !\u0004_`c3&\r\u0016";
      b[8] = "Y-6O_FY-!\u0013SICf!\rS\\D\u0017pR\u0001\u0017";
      b[9] = "d;S\u007f\u0004`d;D#\bo~pD=\bzy\u0001\u0014`Y";
      b[10] = "E\u0004\u0018\u001az>E\u0004\u000fFv1_O\u000fXv$X>Z\u0007/";
      b[11] = "\u0017(S,^\u001b\u0017(DpR\u0014\rcDnR\u0001\n\u0012\u00151\u000b";
      b[12] = "\u0005\u000b\u000f]G\b\u0005\u000b\u0018\u0001K\u0007\u001f@\u0018\u001fK\u0012\u00181JJ\u0018S";
      b[13] = boolean.class;
      c[13] = "java/lang/Boolean";
      b[14] = "\u0012$r\u000b\u001d\u0016\u000e>pW\u0007\u0002\u001e=;F\u0003\n\u00188a\u000b\u000e\u0013\u0014xRI\u0000\u0001\u001c:f";
      b[15] = "J\u0005+<\u0003\u001cV\u001f)`\u0019\bF\u001cbq\u001d\u0000@\u00198<\u0018\u0004U\u001bbŴ";
      b[16] = "|:\u0014IdH` \u0016\u0015~\\p#]\u0004yOvf\u0000\u0002bIz&\u0014IEXg<\u001a\tq";
      b[17] = ">Z\u001b-({5U\nbIu>^\u000e8";
      b[18] = "\u0012Gb\u0016\u000f\u001e\u000fR:4N\u0013\u0017T";
      b[19] = int.class;
      c[19] = "java/lang/Integer";
      b[20] = "EE'TKhY_%\bQ|I\\n\u0019UtOY4TPpZ[nƫ";
      b[21] = "NG\u0018f\u000fhR]\u001a:\u0015|B^Q+\u0011tD[\u000bf\u001cmH\u001b\f1\u000eiDXQ\u000b\u0012qNG\fl>rMZ\r\u0005\u0012yD";
      b[22] = "}:U0W6a WlM\"q#\u001c}J1wfA{Q7{&U0`-g%a{Q7{&U";
      b[23] = ",,\u0013N\u007fC,,\u0004\u0012sL6g\u0004\fsY1\u0016PY \u0019";
      b[24] = "ukE`(\"ukR<$-o R\"$8hQ\u0003}rs";
      b[25] = "\u0011\t\u0012|\u0013o\u0011\t\u0005 \u001f`\u000bB\u0005>\u001fu\f3TkH6";
      b[26] = "9{3m \u00159{$1,\u001a#0$/,\u000f$ArqxL";
      b[27] = "FNr\u0011.\u0019FNeM\"\u0016\\\u0005eS\"\u0003[t4\nzA";
      b[28] = "{&1\"2d{&&~>kam&`>~f\u001cw9i<";
      b[29] = "oD{jB?oDl6N0u\u000fl(N%r~=p\u001c";
      b[30] = "\u0014\u0003g\u000f9b\u0017\u00048\u0003^s\u001a\u000bb\f\t!B_6Y^r\u0004\u0007:_>}E\u001b?";
      b[31] = "9K25F\u00059Dv5z\u0094PS{s\u0004\\5St7\u0004";
      b[32] = "`6 J\u001b\u0012g0=\u0012i\u0003g*\u0012E\r\u0011gV'\u0012TRg&0M\tP\n";
      b[33] = "\u000fL\t\t\u007fGML\tD\u0011G[\r\b\u001e}u\u000fHP@)\"\f\u0017\u0017\u0006~OPKR\u0002\u0011";
      b[34] = "-L8f\u0014~.U glbzM1|\u0000P.\tn$l<gH`p\bc*S8\u001b";
      b[35] = "A2%tv@\u0002b:3KH\u001eo?a\u001c\u001fA2d\rt\u001b\r} urT\ro";
      b[36] = "Q(CsU.\u000eeX+>/\u0007$Z%R\u001dSa\u0002}>u\rbK)\u0001s\u0018$\u0002B";
      b[37] = "ZHK$P>ZG\u000f$l4^E9>\u000b0Pt\u0015&\r'Br\u0014>\u000b!3\u0000N;\u001c5VBN;Q[^G\b0\u0014bVY\u0003'l0MP\f\"\u0006#QI\u001aZ";
      b[38] = "v\u0011\u001f1/\u001auN\u001e!B\u001ezT4#8\u0010qGoc=IqY\u001f '\u0012n(";
      b[39] = "\\ViYCL\n\fu[;Ѭ1XlQW\u001bUUt\u0003F";
      b[40] = "]\u007fC/\u001e`\u0000uP!q?\rq\\'\u001d\r\\3\u0001}AZ\u0003w\u0000<\u001a5\u001e4\u0005xq";
      b[41] = " G\u0001rt\u0018bG\u0001?\u001a\u0018t\u0006\u0000ev* CX;%}{F\u00002gDg@Y`\u001a";
      b[42] = "K\u001c\r3C\u007fM\u0019XYՁD\u0011AW)\\!SAWd";
      b[43] = "\b%}@]\u0014\u0007daEb\u0011\n&|\u001b\u000e#^b&F[t\fd!B\u000f\u0004\u001b;|@b\u0014\u001a(r\u0019\u000bN\u00064'|";
      b[44] = "^3=4yJM/$\"\u0001OX1\u000e\u0004K Y+/';G^&9*\u0001";
      b[45] = "gSwv\u001b\u001aaV\"\u001c\u0003!=W2c\u0015\u0010}\u000b6}j\u0018`M3c[X<I-\u001c";
      b[46] = "hB\u001dct5?F\u0013e\u0006ԅT\u0010\u001e=`;$S\u0004f\u007fJ";
      b[47] = "Z>vI'\u001c\u0018>v\u0004I\u001c\u000e\u007fw^%.Z:/\u0000wy^qhV&C\u0003{{XI";
      b[48] = "TDLg\tIRA\u0019\rѴrZD\u0011k\u0000\u001b\f\u001e\ri";
      b[49] = "?fRX=\u0010c:\u0017\\R\u0018h|M@>*?>\u0017\u001eb}5r\u0011\u001c9\u0003zmC]R@w\u007fBHh\u001d}lL'i\r|1FC6@gi-";
      b[50] = "\fU0\u0017\u001f\u007fS\u0018+Ot~ZY)A\u0018L\u000e\u001cp\u001et*\b\u0014,W\u000bkZXr&";
      b[51] = ",/\nOY\b:~\\\u0005c\u000e.\u0012\t\u000e\u001d\u0012xtJ^\u0002U";
      b[52] = "\u001b<\u001c.\"=\u001d)ZgIgI'F8%U\u0015j\u0018_tp[4Ie)zH:&`.8U0\u0019f;~\u001c[";
      b[53] = "\u0015\u001b2}|\u0002O\u0007.(\u0019\u000e\u0018\u001a tu<I\\x\"%kI\u0019xuh\u001b\n\u0003#j\u0019";
      b[54] = "\u0011S\u001a`\u0014H\u0001\rJo*\u0010\u001eAFuF\"O\u0006\u001a-\u0013uOB\u001et[\u0005\fXEk*\u0014JMH\u007fA\u0017\u0015LX\u0012";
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
               var12 = b(1236051924310984L, 0L);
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
               var23 = b(1236051924310984L, 0L);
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
               var23 = b(1236051924310984L, 0L);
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
         if (var8 != 221 && var8 != 212 && var8 != 202 && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_B986D1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
