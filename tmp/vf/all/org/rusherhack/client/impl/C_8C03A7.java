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
import org.rusherhack.local.LocalAccess;

public final class C_8C03A7 extends C_A218D7 {
   private C_C07718 ȍ;
   private static final long a = C_D10D50.a(2297117606670590072L, -921159563007353151L, MethodHandles.lookup().lookupClass()).a(220739967776076L);
   private static final Object[] g = new Object[40];
   private static final String[] k = new String[40];

   @Override
   public void ц() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_8C03A7.a J
      // 003: ldc2_w 7187083179500
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 3496526725701508088
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 014: aload 5
      // 016: dup
      // 017: ldc2_w 3497468538792480491
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 020: swap
      // 021: ldc2_w 3497468538792480491
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 02a: ldc2_w 3496709985653065800
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.isHidden ()Z
      // 033: ldc2_w 3497863545605472903
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.setVisible (Z)V
      // 03c: astore 3
      // 03d: ldc2_w 3496638383196675220
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 046: ldc2_w 3497338459799211773
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 04f: ldc2_w 3496942889022012261
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 058: dup
      // 059: astore 4
      // 05b: aload 3
      // 05c: ifnull 087
      // 05f: instanceof org/rusherhack/client/impl/C_88FB25
      // 062: ifeq 0a3
      // 065: goto 075
      // 068: ldc2_w 3497033804901774635
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/C_8C03A7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 4
      // 077: goto 087
      // 07a: ldc2_w 3497033804901774635
      // 07d: lload 1
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/C_8C03A7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: checkcast org/rusherhack/client/impl/C_88FB25
      // 08a: dup
      // 08b: astore 0
      // 08c: aload 5
      // 08e: ldc2_w 3497468538792480491
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 097: ldc2_w 3497158379116841767
      // 09a: lload 1
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast org/rusherhack/client/api/ui/ElementBase
      // 0a0: invokevirtual org/rusherhack/client/api/ui/panel/PanelHandlerBase.moveElementToTop (Lorg/rusherhack/client/api/ui/ElementBase;)V
      // 0a3: aload 5
      // 0a5: dup
      // 0a6: dup_x1
      // 0a7: ldc2_w 3497468538792480491
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 0b0: bipush 4
      // 0b1: bipush 5
      // 0b2: ixor
      // 0b3: dup
      // 0b4: dup
      // 0b5: pop2
      // 0b6: ldc2_w 3496862412190356146
      // 0b9: lload 1
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual org/rusherhack/client/impl/C_C07718.ǆ (Z)V
      // 0bf: ldc2_w 3496613186995314402
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c8: ldc2_w 3496787453606270743
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0d1: ldc2_w 3497428657504431106
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual net/minecraft/class_1041.method_4506 ()I
      // 0da: i2f
      // 0db: ldc 1080.0
      // 0dd: fdiv
      // 0de: fstore 0
      // 0df: ldc2_w 3496613186995314402
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: ldc2_w 3496787453606270743
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0f1: ldc2_w 3497801559545598606
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_1041.method_4489 ()I
      // 0fa: i2f
      // 0fb: fconst_2
      // 0fc: fload 0
      // 0fd: fmul
      // 0fe: fdiv
      // 0ff: f2d
      // 100: dstore 6
      // 102: ldc2_w 3497468538792480491
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 10b: dload 6
      // 10d: ldc2_w 2.0
      // 110: ddiv
      // 111: ldc2_w 3497293004347654378
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 11a: ldc2_w 3497468538792480491
      // 11d: lload 1
      // 11e: pop2
      // 11f: pop2
      // 120: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 123: ldc2_w 20.0
      // 126: ldc2_w 3497238223685996044
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 12f: ldc2_w 3497711652114193029
      // 132: lload 1
      // 133: pop2
      // 134: pop2
      // 135: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 138: ifeq 157
      // 13b: bipush 4
      // 13c: newarray 10
      // 13e: ldc2_w 3497605803247118495
      // 141: lload 1
      // 142: invokedynamic ï (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_8C03A7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: goto 157
      // 14a: ldc2_w 3497033804901774635
      // 14d: lload 1
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast net/minecraft/class_151
      // 153: invokestatic org/rusherhack/client/impl/C_8C03A7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 156: athrow
      // 157: return
   }

   @Override
   public String ɤ() {
      long var1 = a ^ 64885194784616L;
      long var10001 = 8794892978660492399L;
      var10001 = 8794438704625558352L;
      return this.ȍ.getDisplayName();
   }

   public C_8C03A7(C_F69EEA var1, C_C07718 var2) {
      long var3 = a ^ 135950877802761L;
      super(var1);
      long var10004 = 4930593008767334926L;
      this.ȍ = null;
      long var10002 = 4930593008767334926L;
      this.ȍ = var2;
   }

   @Override
   public boolean ϕ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8C03A7.a J
      // 03: ldc2_w 78770069283707
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6480282230019289745
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -6476527874850350980
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_8C03A7.ȍ Lorg/rusherhack/client/impl/C_C07718;
      // 1c: ldc2_w -6480242146839617825
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.isHidden ()Z
      // 25: aload 3
      // 26: ifnull 54
      // 29: ifne 50
      // 2c: goto 3c
      // 2f: ldc2_w -6480481286396419140
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_8C03A7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 3
      // 3d: bipush 1
      // 3e: ishr
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w -6480481286396419140
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_8C03A7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 28;
               case 2 -> 40;
               case 3 -> 23;
               case 4 -> 0;
               case 5 -> 59;
               case 6 -> 17;
               case 7 -> 11;
               case 8 -> 38;
               case 9 -> 42;
               case 10 -> 60;
               case 11 -> 39;
               case 12 -> 46;
               case 13 -> 49;
               case 14 -> 13;
               case 15 -> 24;
               case 16 -> 7;
               case 17 -> 16;
               case 18 -> 51;
               case 19 -> 6;
               case 20 -> 8;
               case 21 -> 20;
               case 22 -> 14;
               case 23 -> 50;
               case 24 -> 25;
               case 25 -> 62;
               case 26 -> 57;
               case 27 -> 29;
               case 28 -> 32;
               case 29 -> 3;
               case 30 -> 15;
               case 31 -> 37;
               case 32 -> 45;
               case 33 -> 47;
               case 34 -> 55;
               case 35 -> 19;
               case 36 -> 9;
               case 37 -> 58;
               case 38 -> 2;
               case 39 -> 27;
               case 40 -> 4;
               case 41 -> 12;
               case 42 -> 56;
               case 43 -> 34;
               case 44 -> 26;
               case 45 -> 10;
               case 46 -> 41;
               case 47 -> 33;
               case 48 -> 52;
               case 49 -> 35;
               case 50 -> 63;
               case 51 -> 44;
               case 52 -> 1;
               case 53 -> 18;
               case 54 -> 43;
               case 55 -> 61;
               case 56 -> 22;
               case 57 -> 36;
               case 58 -> 53;
               case 59 -> 30;
               case 60 -> 31;
               case 61 -> 54;
               case 62 -> 5;
               default -> 21;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      g[0] = "OJ)0$\u0010SP+l>\u0004CS`}9\u0017E\u0016={\"\u0011IV)0\u0005\u0000TL'p1";
      g[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      g[2] = "k8\u000bf\u0015}k8\u001c:\u0019rqs\u001c$\u0019gv\u0002NxL%";
      g[3] = int.class;
      k[3] = "java/lang/Integer";
      g[4] = "l\u0013U\u0002\\vp\tW^Fb`\n\u001cOBjf\u000fF\u0002OsjOGE\u0000sb\u000fW@\u0000Sb\u000fW@lbp\u0004";
      g[5] = void.class;
      k[5] = "java/lang/Void";
      g[6] = "\u0005H\f\u001bg]\u0019R\u000eG}I\tQEVyA\u000fT\u001f\u001bъ";
      g[7] = "\u000b\u0000\u0019\f\u0011m\u0017\u001a\u001bP\u000by\u0007\u0019PA\u000fq\u0001\u001c\n\f\nu\u0014\u001eP҂";
      g[8] = "\u0001-B?[|\u001d7@cAh\r4\u000brE`\u000b1Q?@d\u001e3\u000bɺ";
      g[9] = "\"\u0000}PV+>\u001a\u007f\fL?.\u00194\u001dH7(\u001cnPM3=\u001e4\u008e";
      g[10] = "y)5n~ae372duu0|#`}s5&neyf7|Ш";
      g[11] = "M9";
      g[12] = "r-\u001b,?\u001fn7\u0019p%\u000b~4Ra!\u0003x1\b,,\u001atq\tkc\u001a|1\u0019nc:|1\u0019n\u0005\u000bs;\u0010g?(|,\u0019";
      g[13] = "B\nU6QE^\u0010WjKQN\u0013\u001c{OYH\u0016F6B@DVGq\ruA\u001d_}MDo\u0019A}";
      g[14] = double.class;
      k[14] = "java/lang/Double";
      g[15] = "&A\u000eE:T&A\u0019\u00196[<\n\u0019\u00076N;{IZg";
      g[16] = "#a\u0006t1\u0010#a\u0011(=\u001f9*\u00116=\n>[Com";
      g[17] = ":1";
      g[18] = "TWY^j8HM[\u0002p,XN\u0010\u0013t$^KJ^y=R\u000by\u001cw/ZIM";
      g[19] = "#)\u0010@\u001e\u001d(&\u0001\u000fc\u0005;!\bF";
      g[20] = "8\u0019YZ'&3\u0016H\u0015F(8\u001dLO";
      g[21] = "\u000545A+\f\u001d%+3ՍrY3>\u0003u\nXc5UL";
      g[22] = "\u00060g%\u000b\u001f\u0000\u007fa{2\u001aR=l\"^(\u0003}<t2E\u0000|t!H\u0003E=jE";
      g[23] = "%yqe(\u0004g\"\u007fgM\u001as4Ac6\u0000t,r\u0002t\nrx&zuZy.\u001f96Z'%ph?]tH";
      g[24] = "S2`0\t\u0015\u0017-v<tՅojxjNJ\u00030n!\u001az";
      g[25] = "%J\u000f\u0012\u0018\u0015#\u0005\tL!\u0010qG\u0004\u0015M\" \u0006\\L!O#\u0006\u001c\u0016[\tfG\u0002r";
      g[26] = ".H}jI\u001b}A\u007f!rɯ\u0013\u0014ci\u001e\f/W3\"\u0011";
      g[27] = "k?\tY>\u000e8b\fP\u0004ǍTmS[t\u001dng\u0019\u001b|do}R\u001bi\u000b>tUH\u0004";
      g[28] = "f\u0013-\u0017H#$H#\u0015-)0^\u000f\u0011V>9K26D#0\"/\u001fU(,Y$\b_9]";
      g[29] = "\u0001X`16b\tCh}ZnVZd\u0001>fTIo0\u0006lmCqLko\rCxu07\u0001F\tw!0\bIf&(7[$";
      g[30] = "yXav\nH\"\u0000ms{\n%@\f\u0011\u0012K5[ kC\u0000,\u0003]*\u0000JqQ2{\tM\"<";
      g[31] = "2.\u001dM\"Qiv\u0011HS\u0013n6q*:R~-\\Pk\u0019gu!\u0011(S:'N@!TiJ";
      g[32] = "\u0015\u0013\u001b\u001bQh\u0001FL[0l\u0011\u0001\u001cL\\^FGB\u001b\u000b\tE\f\u0017K\tiCC\u0011\u00150";
      g[33] = "K\u0019:+S\u0002\bIq$5ǰuA +\u0005\u0007\r@p S>N\u0003p~XQ\u001f\nw-5";
      g[34] = "\u00012]5V%[$\u0016af&P1'k\u0007\"^\u0002\u0011n& [!\bb\u001cI\r1\u0005r\n \u0005*\r>f";
      g[35] = "_:n\u000b^\u007f\f3l@egb2!\u000b\u0018b\u001fiz\u0018U\u000e\bhc\u0004\tsS3pIe";
      g[36] = "6V\u0004\u0005\u001a+e\u000b\u0001\f %\t\u0004^\u0007P83\u000e\u0014GXA";
      g[37] = "]eu?\\<Y+;47=]\u0015n>PhWtzk\u0007(";
      g[38] = "vdh!k\u00062{~-\u0016ΡJ<k-}\u0014%xt;q";
      g[39] = "uu!;2X7./9W\\5\u0004.0;P(Dv7;\rw<wg0[N";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = n(1459919426984049L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1459919426984049L, 0L);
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
                     g[var4] = var19;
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
               var23 = n(1459919426984049L, 0L);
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
         if (var8 != 'F' && var8 != 'y' && var8 != 't' && var8 != 209) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 239) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8C03A7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
