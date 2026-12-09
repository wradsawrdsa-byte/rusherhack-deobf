package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_B160FD implements Globals {
   private static int o;
   private static final long a = C_D10D50.a(-1109576434494715338L, 3482498727133767872L, MethodHandles.lookup().lookupClass()).a(260339672806224L);
   private static final Object[] b = new Object[53];
   private static final String[] c = new String[53];

   public static float Ο(class_243 var0) {
      long var1 = a ^ 64356100491377L;
      long var10000 = -4286027066423256621L;
      long var10001 = -4283614624611666998L;
      var10001 = -4287267017670622751L;
      class_243 var3 = Globals.mc.field_1724.method_73189();
      long var10002 = -4283123616340364574L;
      return т(var3, var0);
   }

   public static float т(class_243 var0, class_243 var1) {
      long var2 = a ^ 115297123168651L;
      long var12 = 9041899757451918558L;
      int var13 = Ũ();
      long var10004 = 9041067282999996237L;
      long var10005 = 9041067282999996237L;
      float var9 = (float)(var1.field_1352 - var0.field_1352);
      long var10003 = 9041573244139782653L;
      var10004 = 9041573244139782653L;
      float var5 = (float)(var1.field_1351 - var0.field_1351);
      long var21 = 9041857898610729419L;
      var10003 = 9041857898610729419L;
      float var6 = (float)(var1.field_1350 - var0.field_1350);
      int var4 = var13;

      try {
         float var14 = var9 * var9 + var5 * var5 + var6 * var6;
         long var18 = 9040773161482338382L;
         float var15 = class_3532.method_15355(var14);
         var18 = 9041228552275370993L;
         if (!Setting.ϓ()) {
            var4++;
            var21 = 9042083363924810119L;
            ɨ(var4);
         }

         return var15;
      } catch (class_151 var7) {
         long var17 = 9042802558653425004L;
         throw a(var7);
      }
   }

   public static float ʦ(class_243 param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_B160FD.a J
      // 003: ldc2_w 43244139414899
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 685400795392034854
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/C_B160FD.Ũ ()I
      // 014: ldc2_w 686401882965683589
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 01d: ldc2_w 685346733147323519
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/C_D4316F.А ()Lorg/rusherhack/client/impl/C_89894F;
      // 026: astore 0
      // 027: istore 4
      // 029: iload 1
      // 02a: iload 4
      // 02c: ifeq 071
      // 02f: ifeq 081
      // 032: goto 042
      // 035: ldc2_w 686291570383098260
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: aload 0
      // 043: iload 4
      // 045: ifeq 075
      // 048: goto 058
      // 04b: ldc2_w 686291570383098260
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: ldc2_w 686652323958328979
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // 061: goto 071
      // 064: ldc2_w 686291570383098260
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: ifeq 081
      // 074: aload 0
      // 075: ldc2_w 686307033039619194
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield org/rusherhack/client/impl/C_89894F.ɓ F
      // 07e: goto 09c
      // 081: ldc2_w 686487557863773393
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08a: ldc2_w 688935214076509896
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 093: ldc2_w 685096780208418411
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 09c: fstore 6
      // 09e: iload 1
      // 09f: iload 4
      // 0a1: ifeq 0e6
      // 0a4: ifeq 0f6
      // 0a7: goto 0b7
      // 0aa: ldc2_w 686291570383098260
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: iload 4
      // 0ba: ifeq 0ea
      // 0bd: goto 0cd
      // 0c0: ldc2_w 686291570383098260
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ldc2_w 686652323958328979
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // 0d6: goto 0e6
      // 0d9: ldc2_w 686291570383098260
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: ifeq 0f6
      // 0e9: aload 0
      // 0ea: ldc2_w 688263040307658358
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/C_89894F.ű F
      // 0f3: goto 111
      // 0f6: ldc2_w 686487557863773393
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ff: ldc2_w 688935214076509896
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 108: ldc2_w 684860393514179089
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 111: fstore 1
      // 112: aload 5
      // 114: ldc2_w 684980638625185320
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_243
      // 11d: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;)[F
      // 120: dup
      // 121: astore 0
      // 122: bipush 3
      // 123: bipush 4
      // 124: iand
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: faload
      // 129: fload 6
      // 12b: ldc2_w 688983798758086515
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokestatic net/minecraft/class_3532.method_15356 (FF)F
      // 134: fload 1
      // 135: aload 0
      // 136: bipush 2
      // 137: bipush 3
      // 138: ixor
      // 139: dup
      // 13a: dup
      // 13b: pop2
      // 13c: faload
      // 13d: fsub
      // 13e: ldc2_w 688194476843788337
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokestatic org/rusherhack/core/utils/MathUtils.hypot (FF)F
      // 147: iload 4
      // 149: ifne 183
      // 14c: ldc2_w 685662176593952058
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 155: ifeq 179
      // 158: goto 168
      // 15b: ldc2_w 686291570383098260
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: bipush 0
      // 169: goto 17a
      // 16c: ldc2_w 686291570383098260
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast net/minecraft/class_151
      // 175: invokestatic org/rusherhack/client/C_B160FD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 178: athrow
      // 179: bipush 1
      // 17a: ldc2_w 685121400558691343
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 183: freturn
   }

   public static float Г(class_2382 var0) {
      long var1 = a ^ 75321829519324L;
      long var10001 = -2076231862423298840L;
      class_243 var10000 = class_243.method_24953(var0);
      var10001 = -2079732892429165523L;
      return Ԃ(var10000);
   }

   public static float һ(float var0, float var1, float var2, float var3) {
      long var4 = a ^ 59438262052448L;
      long var10000 = 7682766070280522562L;
      int var12 = đ();
      var0 = var0;
      int var6 = var12;

      label51: {
         label50: {
            try {
               float var17;
               var13 = (var17 = var1 - var0) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
               if (var6 != 0) {
                  break label51;
               }

               if (var13 <= 0) {
                  break label50;
               }
            } catch (class_151 var10) {
               long var10001 = 7680084148339929735L;
               throw a(var10);
            }

            var0 = var1;
         }

         float var18;
         var13 = (var18 = var2 - var0) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
      }

      label41: {
         label40: {
            try {
               if (var6 != 0) {
                  break label41;
               }

               if (var13 <= 0) {
                  break label40;
               }
            } catch (class_151 var9) {
               long var15 = 7680084148339929735L;
               throw a(var9);
            }

            var0 = var2;
         }

         try {
            if (var6 != 0) {
               return var3;
            }

            float var19;
            var13 = (var19 = var3 - var0) == 0.0F ? 0 : (var19 < 0.0F ? -1 : 1);
         } catch (class_151 var8) {
            long var16 = 7680084148339929735L;
            throw a(var8);
         }
      }

      if (var13 > 0) {
         var0 = var3;
      }

      return var0;
   }

   public static float T(class_2382 var0) {
      long var1 = a ^ 97294153579257L;
      long var10001 = -717582094007842355L;
      class_243 var10000 = class_243.method_24953(var0);
      var10001 = -718463543942652434L;
      return Ο(var10000);
   }

   public static float Ԃ(class_243 var0) {
      long var1 = a ^ 28863891747966L;
      long var10000 = 4074589840167937500L;
      long var10001 = 4072006102216839109L;
      var10001 = 4071607564910730305L;
      class_243 var3 = Globals.mc.field_1724.method_33571();
      long var10002 = 4071369563310378733L;
      return т(var3, var0);
   }

   public static class_243 Ƀ(float var0, float var1) {
      long var2 = a ^ 67501189164389L;
      double var10002 = (double)(var0 + 90.0F);
      long var10003 = 7032171769345690668L;
      var10002 = Math.toRadians(var10002);
      var10003 = 7033078361624323359L;
      var10002 = Math.cos(var10002) * (double)var1;
      double var10004 = (double)(var0 + 90.0F);
      long var10005 = 7032171769345690668L;
      var10004 = Math.toRadians(var10004);
      var10005 = 7031934042590754067L;
      return new class_243(var10002, 0.0, Math.sin(var10004) * (double)var1);
   }

   public static void ɨ(int var0) {
      o = var0;
   }

   public static int Ũ() {
      return o;
   }

   public static int đ() {
      int var0 = Ũ();

      try {
         return var0 == 0 ? 118 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 87572719407437L;
      b();
      long var10000 = -7080396844859630568L;
      if (Ũ() == 0) {
         long var10001 = -7080281415875430079L;
         ɨ(7);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 36;
               case 1 -> 7;
               case 2 -> 8;
               case 3 -> 29;
               case 4 -> 28;
               case 5 -> 25;
               case 6 -> 59;
               case 7 -> 52;
               case 8 -> 26;
               case 9 -> 45;
               case 10 -> 37;
               case 11 -> 61;
               case 12 -> 16;
               case 13 -> 40;
               case 14 -> 63;
               case 15 -> 22;
               case 16 -> 48;
               case 17 -> 27;
               case 18 -> 2;
               case 19 -> 1;
               case 20 -> 50;
               case 21 -> 35;
               case 22 -> 20;
               case 23 -> 58;
               case 24 -> 23;
               case 25 -> 54;
               case 26 -> 9;
               case 27 -> 21;
               case 28 -> 19;
               case 29 -> 11;
               case 30 -> 6;
               case 31 -> 4;
               case 32 -> 56;
               case 33 -> 33;
               case 34 -> 14;
               case 35 -> 47;
               case 36 -> 0;
               case 37 -> 18;
               case 38 -> 57;
               case 39 -> 60;
               case 40 -> 30;
               case 41 -> 41;
               case 42 -> 49;
               case 43 -> 55;
               case 44 -> 13;
               case 45 -> 46;
               case 46 -> 51;
               case 47 -> 42;
               case 48 -> 24;
               case 49 -> 34;
               case 50 -> 43;
               case 51 -> 15;
               case 52 -> 31;
               case 53 -> 5;
               case 54 -> 62;
               case 55 -> 38;
               case 56 -> 44;
               case 57 -> 12;
               case 58 -> 3;
               case 59 -> 39;
               case 60 -> 53;
               case 61 -> 10;
               case 62 -> 32;
               default -> 17;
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

   private static void b() {
      b[0] = "5C\u0013}~\u001b5C\u0004!r\u0014/\b\u0004?r\u0001(yTb#";
      b[1] = "xni3\r>xn~o\u00011b%~q\u0001$eT*)V";
      b[2] = "1)iy#E1)~%/J+b~;/_,\u0013/c}";
      b[3] = "\u001d\u0010fDSn\u0001\nd\u0018Iz\u0011\t/\tMr\u0017\fuDc";
      b[4] = float.class;
      c[4] = "java/lang/Float";
      b[5] = "3_X\u0012R\u0018/EZNH\f?F\u0011_L\u00049CK\u0012A\u001d5\u0003xPO\u000f=AL";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "Qh0!w\u0005Qh'}{\nK#'c{\u001fLRw:)^";
      b[9] = double.class;
      c[9] = "java/lang/Double";
      b[10] = "XT\\&@QDN^zZETM\u0015k]VR\bHmFP^H\\&aACRRfU";
      b[11] = boolean.class;
      c[11] = "java/lang/Boolean";
      b[12] = "-bpSh6-bg\u000fd97)g\u0011d,0X5H4";
      b[13] = "Y\u000e>0O$Y\u000e)lC+CE)rC>D4x-\u001a\u007f";
      b[14] = "j3my\\?v)o%F+f*$4A8`o\u007f#G&voG6Z\"P5c;]";
      b[15] = "+S;\u000f\fx7I9S\u0016l'JrB\u0012d!O(\u000f\u0017`4Mrŵ";
      b[16] = "mV,5YfqL.iCraOexGzgJ?5Jck\n>oB\u007fq\n\u0019t_rvM$u~gkH8";
      b[17] = "&-";
      b[18] = "b;N\";;~!L~!/n\"\u0007o%'h']\"Ж";
      b[19] = "`q_-J\u001ak~Nb)\u0017~x";
      b[20] = ">\u0014\u000bU8>5\u001b\u001a\u001aY0>\u0010\u001e@";
      b[21] = "^V\u0013\u001e\u000fI\r\n\bS~U\r\u0014\f\u000b\u0012gYUWQC0Z\u0015\fS\u0002\f\u0002\u0004\u001e\u000e~\n\u001d\bS\u0010BR\f\u001a\u000el";
      b[22] = "__\u001a\u0002v:\f\u0003\u0001O\u0007&\f\u001d\u0005\u0017k\u0014X\\^M9C[\u001c\u0005O{\u007f\u0003\r\u0017\u0012\u0007y\u001c\u0001Z\f;!\r\u0013\u0007p=>\u0001^\u0019Le/\u0013\u0003e";
      b[23] = "I\t\u0006X4$\u0019\u0013D2$\u007f\u0018\u0007\u0016es!O_z\u000brcH\u000fCM!x\u0011";
      b[24] = "o\u0014W\u0005%\u000f)GL\\IS;PJ_%am\u0017\u0017\u0007p6oJ\u0010V%ImOW\u0006I";
      b[25] = ".qv6\u0003\u001bl.*2bն\u0014tup\f\u0010kvp7\\|.0su\u001e@v!a(b";
      b[26] = "\"JxY<qrUdJ\u0003kbJn_\u00031nR6_?i\u007f@k#9vs\ru\u001fagaP\t\u0019~k,N5Aoyq2";
      b[27] = "\u007fD*:\t&qN=dj?t_Df\u000fonY\"\"U;p$z=Q)nB>g\u00057\u0013";
      b[28] = "o-dY;?-r8]ZВU(g\u001f44**bXdXlw;K6'nr|\u001bZb(q>Yf:9cc%";
      b[29] = "\n|Q_5\f\u0002l\u0002\u0004\\Đc?@\u0002c\u0015_gQ\u0010>";
      b[30] = "\u001b\u0011YR \u000fYN\u0005VAϿ!\u0014Z\u0014/\u0004^\u0016_S\u007fh\u001bP\\\u0011=TCANLA";
      b[31] = "\u001dm$\f]#_2x\b<ŝ'm=\u0001G9Y)0@ND";
      b[32] = "\u001f\u001dbs(\u0015\u001d\u0018%#D\u0004G\u0016<q\u0013S\u001dFa\u001dz\u000f\u001d\u0006%{>UI\u0018";
      b[33] = "\u000ew>10yWr91_ǭ1s+{61R*,4'\t\f\"=6erI.<{_";
      b[34] = "\u0016Zs{{g\u0005\r{bEч}Ufgx6\u0018]v4#_";
      b[35] = "u\u0017R`\u000ex3DI9b$!SO:\u000e\u0016s\u0014\u0016mSAuI\u00153\u000e>wLRcb";
      b[36] = "2Gun\u001a\t0B2>v\u0018jL+l!O0\u001cw\u0000H\u00130\\2f\fIdB";
      b[37] = "F7\u0005[\u0016G\u0004hY_wŀ|7\u001cV\f]\u0002s\u0011\u0017\u0005 ";
      b[38] = "HW.\rV\u0000\u0011R)\r9ձwS;GPH\u0014\n<\bAp";
      b[39] = "agqd-\u001f#8-`LȘ[ghi7\u0005%#e(>xf5{$v\u0003#9ziL";
      b[40] = "RO\u0015/\u001e!\\E\u0002q}(_I{s\u0018hCR\u001d7B<]/E(F.CI\u0001r\u00120>";
      b[41] = "b\rQW\u007fA`\b\u0016\u0007\u0013P:\u0006\u000fUD\u0007`VQ9-[`\u0016\u0016_i\u00014\b";
      b[42] = "-Y-g*k/\\j7FqyCwn*C.\u0003&4}\u0014%Tt4!moVw2F-r\u0005ye9/wB)\t";
      b[43] = "2?\u0011 p%k:\u0016 \u001fΎ\r;\u0004jvmnb\u0003%gU";
      b[44] = "[em\u0001EyUoz_&wP_j\u000fGbQ~\u0003]C0Jxe\u0019\u0019dT\u0005=\u0006\u001dvJcy\\Ih7";
      b[45] = "n(!xz#({:!\u0016\u007f:l<\"zMl.`x+\u001amm<zj&5|.'\u0016";
      b[46] = "VUFBJq\u0010\u0006]\u001b&-\u0002\u0011[\u0018J\u001fTS\u0007B\u001aHU\u0010[@Zt\r\u0001I\u001d&";
      b[47] = "I1dtj&G,,%VvN(\u0007(*p_5:)-\u0019\u001a2g!:f\u00187 qVr\u001f.l6$)S$9O";
      b[48] = "^(yz\u0012%V8*!{ț7kh'D<\u000b3y5\u0019";
      b[49] = "8\\t7|lz\u0003(3\u001db\u0002Pqu-h>\u0000/:~\u000b2\u0000/{~7b^`(\u001d";
      b[50] = "^\u000fspY,\u001d\u0004wd26\u000eu!jN9\u001bOqp\f";
      b[51] = "\u001f{>\u001c*S\f,6\u0005\u0014Σtv4\u0000dULec\b}";
      b[52] = "b|P$\u0010\u0011jl\u0003\u007fyո\u000b:Eh\u0010LhcB'\u0001t";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1428819977443694L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1428819977443694L, 0L);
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
               var23 = f(1428819977443694L, 0L);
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
         if (var8 != 240 && var8 != 220 && var8 != 't' && var8 != 170) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 224) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/C_B160FD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
