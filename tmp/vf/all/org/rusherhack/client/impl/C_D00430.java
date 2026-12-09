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
import net.minecraft.class_151;
import net.minecraft.class_1703;
import org.rusherhack.local.LocalAccess;

public final class C_D00430 extends C_900602 {
   private static final long a = C_D10D50.a(-4320557885625325733L, -5166172262409268267L, MethodHandles.lookup().lookupClass()).a(228795670467502L);
   private static final long c;
   private static final Object[] f = new Object[60];
   private static final String[] g = new String[60];

   @Override
   public void ӊ(class_1703 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D00430.a J
      // 03: ldc2_w 136279999130257
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -694062776943797794
      // 0b: lload 2
      // 0c: invokedynamic p (JJ)I bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifeq 78
      // 1c: aload 0
      // 1d: ldc2_w -695387637649025430
      // 20: lload 2
      // 21: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifne 4f
      // 29: goto 36
      // 2c: ldc2_w -694014112279185286
      // 2f: lload 2
      // 30: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w -694461939537625464
      // 39: lload 2
      // 3a: invokedynamic p (JJ)Z bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ifeq 79
      // 42: goto 4f
      // 45: ldc2_w -694014112279185286
      // 48: lload 2
      // 49: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: athrow
      // 4f: aload 1
      // 50: ldc2_w -696396403146643476
      // 53: lload 2
      // 54: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_8EDE0D; bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: ldc2_w -693685180044285231
      // 5c: lload 2
      // 5d: invokedynamic R (JJ)Lorg/rusherhack/client/impl/Enum_B10162; bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ldc2_w -694977914155465009
      // 65: lload 2
      // 66: invokedynamic g (Ljava/lang/Object;Lorg/rusherhack/client/impl/Enum_B10162;JJ)V bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: goto 78
      // 6e: ldc2_w -694014112279185286
      // 71: lload 2
      // 72: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: athrow
      // 78: return
      // 79: aload 1
      // 7a: aload 0
      // 7b: invokedynamic apply (Lorg/rusherhack/client/impl/C_D00430;Lnet/minecraft/class_1703;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/C_D00430.lambda$tick$0 (Lnet/minecraft/class_1703;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 80: bipush 1
      // 81: dup
      // 82: pop2
      // 83: bipush 2
      // 84: bipush 5
      // 85: iand
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: bipush 4
      // 8a: bipush 5
      // 8b: ixor
      // 8c: dup
      // 8d: dup_x2
      // 8e: dup
      // 8f: pop2
      // 90: bipush 3
      // 91: bipush 3
      // 92: ixor
      // 93: bipush 1
      // 94: dup
      // 95: pop2
      // 96: ldc2_w -695641858719274759
      // 99: lload 2
      // 9a: invokedynamic p (Ljava/lang/Object;ZZZZJJ)V bsm=org/rusherhack/client/impl/C_D00430.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: return
   }

   public C_D00430(Module_8EDE0D var1) {
      long var2 = a ^ 64832968122000L;
      this.ñ = var1;
      long var10002 = 169522224434833514L;
      long var10005 = 170548887495064144L;
      var10005 = 168989513979435546L;
      long var10007 = 170334471983645112L;
      var10007 = 169083281138873260L;
      super(var1, Enum_B10162.FILL, var1.ǿ, var1.Ȍ, var1.L, var1.շ);
   }

   static {
      b();
      long var0 = a ^ 2566224299295L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2036050474686872998L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 41;
               case 1 -> 13;
               case 2 -> 44;
               case 3 -> 45;
               case 4 -> 40;
               case 5 -> 11;
               case 6 -> 52;
               case 7 -> 24;
               case 8 -> 17;
               case 9 -> 47;
               case 10 -> 38;
               case 11 -> 10;
               case 12 -> 1;
               case 13 -> 54;
               case 14 -> 30;
               case 15 -> 48;
               case 16 -> 60;
               case 17 -> 57;
               case 18 -> 26;
               case 19 -> 4;
               case 20 -> 27;
               case 21 -> 56;
               case 22 -> 42;
               case 23 -> 6;
               case 24 -> 36;
               case 25 -> 23;
               case 26 -> 18;
               case 27 -> 32;
               case 28 -> 39;
               case 29 -> 9;
               case 30 -> 62;
               case 31 -> 20;
               case 32 -> 0;
               case 33 -> 31;
               case 34 -> 16;
               case 35 -> 28;
               case 36 -> 12;
               case 37 -> 51;
               case 38 -> 21;
               case 39 -> 25;
               case 40 -> 43;
               case 41 -> 19;
               case 42 -> 8;
               case 43 -> 58;
               case 44 -> 5;
               case 45 -> 14;
               case 46 -> 50;
               case 47 -> 33;
               case 48 -> 55;
               case 49 -> 61;
               case 50 -> 35;
               case 51 -> 37;
               case 52 -> 22;
               case 53 -> 29;
               case 54 -> 49;
               case 55 -> 15;
               case 56 -> 63;
               case 57 -> 2;
               case 58 -> 3;
               case 59 -> 34;
               case 60 -> 59;
               case 61 -> 46;
               case 62 -> 53;
               default -> 7;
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

   private static void b() {
      f[0] = "g\n-\r2&{\u0010/Q(2k\u0013d@,:m\u0016>\r)>x\u0014dҢ";
      f[1] = "FUf6bZZOdjxNJL/{\u007f]L\tr}d[@If6\\FZSR}d[@If";
      f[2] = "(V\u001f\u0002\u0018p4L\u001d^\u0002d$OVO\u0005w\"\n\u000bI\u001eq.J\u001f\u0002$p*F\u001d^9`3P\u0011B\r";
      f[3] = "cpj\u007f2\f\u007fjh#(\u0018oi#2,\u0010ily\u007f)\u0014|n#ɽ";
      f[4] = "46O\n?T(,MV%@8/\u0006G\"S>j[A9U2*O\n\bO.){A9U2*O";
      f[5] = "Z/j\u0014K3F5hHQ'V6#YU/P3y\u0014P+E1#Ǉ";
      f[6] = "\u0005\f\u000f\u00184P\u0019\u0016\rD.D\t\u0015FU*L\u000f\u0010\u001c\u0018/H\u001a\u0012Fç";
      f[7] = "t\u0006Bsm\u0015h\u001c@/w\u0001x\u001f\u000b>p\u0012~ZP)v\fhZq4r\u0005i";
      f[8] = "=U\u0018;LO=U\u000fg@@'\u001e\u000fy@U o]\"\u0018\u001f";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = int.class;
      g[10] = "java/lang/Integer";
      f[11] = "&8M\u00163q&8ZJ?~<sZT?k;\u0002\b\ro";
      f[12] = "cu3\t!0\u007fo1U;$olzD?,ii \t:(|kz͛";
      f[13] = "q\\J\u000f\u0019\u0004q\\]S\u0015\u000bk\u0017]M\u0015\u001elf\u000f\u0016D^";
      f[14] = "\u00180Eo\u0012\u0018\u00180R3\u001e\u0017\u0002{R-\u001e\u0002\u0005\n\u0002pO";
      f[15] = "t[l\u0001(.t[{]$!n\u0010{C$4ia/\u001bs";
      f[16] = "]\u001ecT\u0017zA\u0004a\b\rnQ\u0007*\u0019\n}WBw\u001f\u0011{[\u0002cT6jF\u0018m\u0014\u0002";
      f[17] = "Wqd\u0013GY\\~u\\&WWuq\u0006";
      f[18] = "*\r`#}S!\u0002ql\u0011P/\u0000s#=";
      f[19] = "xc\u0013DN\u0006xc\u0004\u0018B\tb(\u0004\u0006B\u001ceYUY\u0014^";
      f[20] = "\u001cor)YF\u001coeuUI\u0006$ekU\\\u0001U04\u0002";
      f[21] = ")1^R_a\">O\u001d8c75OV\u0003";
      f[22] = "`v\u0003JCc`v\u0014\u0016Olz=\u0014\bOy}LFS\u001d?";
      f[23] = "#\u0003\u0014>;z#\u0003\u0003b7u9H\u0003|7`>9Q'g ";
      f[24] = "7gl\u0012f57g{Nj:-,{Pj/*])\n>k";
      f[25] = void.class;
      g[25] = "java/lang/Void";
      f[26] = "e\")l4Zy8+0.Ni;`!*Fo>:l'_c~\t.)Mk<=";
      f[27] = "k<\u000e\u0013\u001c\u0001w&\fO\u0006\u0015g%G^\u0002\u001da \u001d\u0013\u000f\u0004m`\u001cI\u0007\u0018w`*R\u0000\u0000e'\u0007X\u001c!p'\u0005N";
      f[28] = "l\u0007BD[ep\u001d@\u0018Aq`\u001e\u000b\tEyf\u001bQDH`j[P\u001e@|p[l\u0004_um\u0001J\u0018PEw\u001cI\u0019";
      f[29] = "bX$Q-\u001c|P>\u001ee\u001cfZ&Yl\u0007&{;vv\u0007kM;_m";
      f[30] = "k\u0010\u0013ot^6I\u0013=\u0016ÈW\u001d\u0013%t\u000e*QT9";
      f[31] = "\u000fe('\u00102U\").rђ3fggIgT8:n\u001c";
      f[32] = "\u0015`tk\b\u0013O'ubjѣ)cuwP\u0003\u00113wj\u001a}\u0017.;+\u001a\u0013Sd=}j";
      f[33] = "\u007f^7oZE$P5i%G/\u0002oyr\u0016qQ0\u0015\u001b[?\u0011pqX\u0019.\u0001";
      f[34] = ".T\u0018dy\u007fb\u0013\u0004\u0006̹\u0002$]\tkw}{\u0007T|";
      f[35] = "E\u00010Y~v\u0012B;D\u001ew\u0015\u00152PI KBj<w|\u0011\u001c&\rli\u0015\u0013";
      f[36] = "\u000bDA_TT\u0000SHN.W\fWr\\JE\f+G\n\u0015[\u001eJ\u0016\rECa";
      f[37] = ")\u0011$\u001a%vvKy\r\u0014GRd\u0000w.8sMu\bqb.Z";
      f[38] = "u&A4wP\"eJ)\u0017Q%2C=@\u0006{a\u001eQ{M4<Diu_?$";
      f[39] = "\u0010\u001aJfDn\f\u0016Pt6+\u001d\u0003_\f\b\"\r\u000fIhK`\u001c\u001f2";
      f[40] = "\u001a0\u000b\"A\u0016\u0010#D3*\u001b\u0011=$!N\u0007\u001aAD:[\u0004\f%\u0007xJ\u0014w";
      f[41] = "+\u0004\u0002J`6<\f\r\u001c\u0001b(\u001e]\u0017mPz\\\rH\u0001:5\u0007\u0007\u000e9j7\u001aMp?w{[M\u001e{=}\r=";
      f[42] = "rFnT\u00008,\u001bg\u0001;%\"\u0003:\u0013;?$\u00198\u0005[.!\u00141o";
      f[43] = "\u001f\u0001(\u000f6\u001b\u001bPd\u0004\u000e\u0018\u001a\tn%h\u0002\u0010\bj\u0003t\r}\rt\r7\u0007@\u0013l\u000ft|C\u001e(]~\u0012\u0007T.\u000b\u000eB\rP/\u0014`\u0006GVyd0\fCWf\ntFE\u0001\u0016Z~BD\u001ex\u001e4D\u0012nv\u000fo\u0013\u0017\u000eg\nb\u001a}";
      f[44] = "\u0006~?Bvk\u001cz:D\u0012{\u001cO$Zns\u0006b.F\\g\u0003`C\r#&\u001d{/V-$\u001b\u0004}L,#\u0017j9\u0006*ug";
      f[45] = "\u0011T\u001c.!Z]\u0013\u0000LȚ'\\RR2\u007f^B\u0012\u000b";
      f[46] = "G}:\u001c\u000f!\u000b:&~Տ\\N*3FV\"\u001980\u001d";
      f[47] = "ST)\u001b\u001eH\r\t N%S\u000f\u0001s[}F\u0015\u0011}L%\u0011\u001c\u001bn[AR^\n~ \u001b_PS`N_\u0015V\u0005\u0010";
      f[48] = "; \u001b&\u001a\u001bfy\u001btx\u001d\u0007\"]s@Mw}HvEt8cM%A\u0004gvH x";
      f[49] = "$\u001a& =\u0011.Psc@Ұ\u0014V:#>\u0006p\u0015x2.}";
      f[50] = "C`I\f7'K\u007fX\u0000T;AfL\b\u0013+(<A[m5Fx\u000b];EC`I\f7'K\u007fX\u0000T";
      f[51] = "(%;W\b\bs+9Qw\nxycA [&*>-\u001b\u000fa~u\u0013\u0007\u0003{l";
      f[52] = "\u000ewG\n3\u0000UyE\fL\tR:\u001b\u0017 ;\u0000xBILRM7\u0005\u000b(\u0011\u000f&\u0015p\"\n\u0000|\u001aA5\u0002\u000f*{";
      f[53] = "\u000eX\u0017K\u0017,\u0000J\u001cStq\u000fV\u0007O\u0018CX\u001b_\u0016t*\u0010[\u0019S\u0010iRJ\t(Jf\u0013T\u001cL\t$\u0002Dg\u0016\u0006e\u001cQ\u0003UDt\f*\bC\fz\u0019\u0013\u0004Y\u0018dbE\u0019N\b*\u001fWW\u0019\u0006\u0014\u0002A\u0006G\u001et\u0013D\u000bNt";
      f[54] = "QXx\u0011HG]Bl\u000f3\u0010_^d\u0013dA\u0001\u0002<\u007f\\\u0015F]{FP\u000fRC";
      f[55] = " #!D\u0013\u0003\u007fy|S\";T\\A\u0013\u0013\u001cw#>LIA`";
      f[56] = "_\u0010\u0007d1\u001f\u0013W\u001b\u0006Jb\u0012\u0016Ixo\u001b\fV\u0010";
      f[57] = "776{a|n/fp\u000b\"=^6rm\"61a1f?";
      f[58] = ".\u0013h:5!*B$1\r'7=0/` 0\u001b, @#4\u0000'Q36rE&?w|t\u0013V";
      f[59] = "9\"\f[^\tue\u00109Ɩt2&FY\u0000Hj'GI";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1238747842756684L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1238747842756684L, 0L);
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
               var23 = f(1238747842756684L, 0L);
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
         if (var8 != 't' && var8 != 'g' && var8 != 'R' && var8 != 163) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D00430" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
