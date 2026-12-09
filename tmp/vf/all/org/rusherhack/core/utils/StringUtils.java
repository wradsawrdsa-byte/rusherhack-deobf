package org.rusherhack.core.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class StringUtils {
   private static String[] Ȁ;
   private static final long a = C_D10D50.a(169270005069117038L, 3370938764093426831L, MethodHandles.lookup().lookupClass()).a(239409565148520L);
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   public static String toTitleCase(String var0) {
      long var1 = a ^ 45424122994981L;
      long var10001 = -2841042813854335288L;
      String var10000 = var0.toLowerCase();
      long var10002 = -2841294521067356492L;
      String var20 = "$";
      long var10003 = -2837732356057249848L;
      String var29 = "'";
      var10003 = -2841693627503824313L;
      var10000 = var10000.replace(var20, var29);
      var10002 = -2841294521067356492L;
      String var21 = "[";
      var10002 = -2840660279592258007L;
      String[] var10 = var10000.split(var21);
      long var13 = -2837480405966618526L;
      int var14 = Timer.Џ();
      StringBuilder var5 = new StringBuilder();
      int var3 = var14;
      String[] var11;
      int var8 = (var11 = var10).length;
      int var15 = 2 & 5;
      boolean var32 = true;
      int var7 = var15;

      while (true) {
         if (var15 >= var8) {
            var18 = var5;
            break;
         }

         String var6 = var11[var7];

         try {
            int var33 = 3 & 4;
            int var10004 = 1;
            int var41 = 5 >> 2;
            int var10005 = 5 >> 2;
            long var43 = -2841472564444461059L;
            String var23 = var6.substring(var33, var41);
            var10002 = -2837272374281793370L;
            String var24 = var23.toUpperCase();
            var10002 = -2841365204957623895L;
            StringBuilder var16 = var5.append(var24);
            int var36 = 3 >> 1;
            var10004 = 3 >> 1;
            var10003 = -2837383738432817286L;
            String var25 = var6.substring(var36);
            var10002 = -2841365204957623895L;
            StringBuilder var17 = var16.append(var25);
            var7++;
            var10002 = -2837732356057249848L;
            String var26 = "'";
            var10002 = -2841365204957623895L;
            var18 = var17.append(var26);
            if (var3 == 0) {
               break;
            }

            var15 = var7;
         } catch (class_151 var9) {
            var10001 = -2840869539081877604L;
            throw a(var9);
         }
      }

      var10001 = -2841082767991920521L;
      var10000 = var18.toString();
      var10001 = -2840988477168401705L;
      return var10000.trim();
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/StringUtils.a J
      // 03: ldc2_w 74062372322641
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 3
      // 0f: ixor
      // 10: bipush 5
      // 11: bipush 4
      // 12: ishl
      // 13: bipush 2
      // 14: bipush 3
      // 15: ixor
      // 16: ixor
      // 17: bipush 3
      // 18: bipush 5
      // 19: ixor
      // 1a: bipush 4
      // 1b: ishl
      // 1c: bipush 2
      // 1d: bipush 4
      // 1e: bipush 5
      // 1f: ixor
      // 20: ishl
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w 4964259422513418603
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 2
      // 3b: bipush 3
      // 3c: ixor
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop
      // 45: istore 4
      // 47: pop
      // 48: iflt 9c
      // 4b: aload 3
      // 4c: aload 5
      // 4e: iload 0
      // 4f: dup_x1
      // 50: ldc2_w 4965215777370157401
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual java/lang/String.charAt (I)C
      // 59: iinc 0 -1
      // 5c: iload 4
      // 5e: ixor
      // 5f: i2c
      // 60: castore
      // 61: iload 0
      // 62: iflt 9c
      // 65: goto 75
      // 68: ldc2_w 4965040740756331496
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/core/utils/StringUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w 4965215777370157401
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/String.charAt (I)C
      // 86: iload 6
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iload 0
      // 8c: goto 48
      // 8f: ldc2_w 4965040740756331496
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/core/utils/StringUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public static int levenshteinDistance(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/utils/StringUtils.a J
      // 003: ldc2_w 139743159767856
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 3064511036858672800
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 014: aload 6
      // 016: ldc2_w 3063724153289821526
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual java/lang/String.toCharArray ()[C
      // 01f: astore 9
      // 021: aload 1
      // 022: ldc2_w 3063724153289821526
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual java/lang/String.toCharArray ()[C
      // 02b: dup
      // 02c: astore 1
      // 02d: arraylength
      // 02e: bipush 3
      // 02f: bipush 5
      // 030: iand
      // 031: dup
      // 032: dup
      // 033: pop2
      // 034: iadd
      // 035: newarray 10
      // 037: bipush 1
      // 038: dup
      // 039: pop2
      // 03a: astore 7
      // 03c: istore 4
      // 03e: bipush 2
      // 03f: bipush 5
      // 040: iand
      // 041: bipush 1
      // 042: dup
      // 043: pop2
      // 044: dup
      // 045: istore 0
      // 046: aload 1
      // 047: arraylength
      // 048: bipush 3
      // 049: bipush 5
      // 04a: iand
      // 04b: dup
      // 04c: dup
      // 04d: pop2
      // 04e: iadd
      // 04f: if_icmpge 080
      // 052: aload 7
      // 054: iload 0
      // 055: dup
      // 056: iinc 0 1
      // 059: iastore
      // 05a: iload 0
      // 05b: iload 4
      // 05d: ifne 084
      // 060: goto 070
      // 063: ldc2_w 3064244885216228745
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/core/utils/StringUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: goto 046
      // 073: ldc2_w 3064244885216228745
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/core/utils/StringUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: bipush 1
      // 081: dup
      // 082: dup
      // 083: pop2
      // 084: dup
      // 085: istore 0
      // 086: aload 9
      // 088: arraylength
      // 089: bipush 2
      // 08a: bipush 3
      // 08b: ixor
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: iadd
      // 090: if_icmpge 15c
      // 093: aload 1
      // 094: arraylength
      // 095: bipush 3
      // 096: bipush 1
      // 097: ishr
      // 098: dup
      // 099: dup
      // 09a: pop2
      // 09b: iadd
      // 09c: newarray 10
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: dup
      // 0a2: astore 8
      // 0a4: bipush 3
      // 0a5: bipush 2
      // 0a6: ishr
      // 0a7: bipush 3
      // 0a8: bipush 5
      // 0a9: iand
      // 0aa: dup_x2
      // 0ab: dup
      // 0ac: pop2
      // 0ad: iload 0
      // 0ae: iastore
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: iload 4
      // 0b4: ifne 161
      // 0b7: dup
      // 0b8: istore 5
      // 0ba: aload 1
      // 0bb: arraylength
      // 0bc: bipush 5
      // 0bd: bipush 2
      // 0be: ishr
      // 0bf: dup
      // 0c0: dup
      // 0c1: pop2
      // 0c2: iadd
      // 0c3: if_icmpge 151
      // 0c6: aload 9
      // 0c8: aload 8
      // 0ca: aload 7
      // 0cc: dup_x1
      // 0cd: iload 5
      // 0cf: iaload
      // 0d0: bipush 5
      // 0d1: bipush 2
      // 0d2: ishr
      // 0d3: dup
      // 0d4: dup
      // 0d5: pop2
      // 0d6: iadd
      // 0d7: istore 10
      // 0d9: iload 5
      // 0db: bipush 3
      // 0dc: bipush 5
      // 0dd: iand
      // 0de: dup
      // 0df: dup
      // 0e0: pop2
      // 0e1: isub
      // 0e2: iaload
      // 0e3: bipush 4
      // 0e4: bipush 5
      // 0e5: ixor
      // 0e6: dup
      // 0e7: dup
      // 0e8: pop2
      // 0e9: iadd
      // 0ea: istore 11
      // 0ec: iload 5
      // 0ee: bipush 3
      // 0ef: bipush 1
      // 0f0: ishr
      // 0f1: dup
      // 0f2: dup
      // 0f3: pop2
      // 0f4: isub
      // 0f5: iaload
      // 0f6: istore 12
      // 0f8: iload 0
      // 0f9: bipush 2
      // 0fa: bipush 3
      // 0fb: ixor
      // 0fc: dup
      // 0fd: dup
      // 0fe: pop2
      // 0ff: isub
      // 100: caload
      // 101: iload 4
      // 103: ifne 14e
      // 106: aload 1
      // 107: iload 5
      // 109: bipush 3
      // 10a: bipush 1
      // 10b: ishr
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: isub
      // 110: caload
      // 111: iload 4
      // 113: ifne 090
      // 116: goto 126
      // 119: ldc2_w 3064244885216228745
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/core/utils/StringUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: if_icmpeq 12c
      // 129: iinc 12 1
      // 12c: aload 8
      // 12e: iload 5
      // 130: iload 10
      // 132: iload 11
      // 134: ldc2_w 3065271878768996464
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokestatic java/lang/Math.min (II)I
      // 13d: iload 12
      // 13f: ldc2_w 3065271878768996464
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokestatic java/lang/Math.min (II)I
      // 148: iinc 5 1
      // 14b: iastore
      // 14c: iload 5
      // 14e: goto 0ba
      // 151: aload 8
      // 153: iinc 0 1
      // 156: astore 7
      // 158: iload 0
      // 159: goto 086
      // 15c: aload 7
      // 15e: aload 1
      // 15f: arraylength
      // 160: iaload
      // 161: ireturn
   }

   public static void Ξ(String[] var0) {
      Ȁ = var0;
   }

   public static String[] բ() {
      return Ȁ;
   }

   static {
      long var0 = a ^ 134773369132383L;
      a();
      long var10000 = 3236496439433157825L;
      if (բ() == null) {
         a<"z">(new String[4], 3236664159177840302L, var0);
      }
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
               case 0 -> 26;
               case 1 -> 7;
               case 2 -> 4;
               case 3 -> 61;
               case 4 -> 46;
               case 5 -> 10;
               case 6 -> 44;
               case 7 -> 55;
               case 8 -> 32;
               case 9 -> 39;
               case 10 -> 62;
               case 11 -> 36;
               case 12 -> 33;
               case 13 -> 12;
               case 14 -> 59;
               case 15 -> 14;
               case 16 -> 48;
               case 17 -> 40;
               case 18 -> 28;
               case 19 -> 15;
               case 20 -> 13;
               case 21 -> 52;
               case 22 -> 38;
               case 23 -> 5;
               case 24 -> 9;
               case 25 -> 34;
               case 26 -> 56;
               case 27 -> 45;
               case 28 -> 43;
               case 29 -> 37;
               case 30 -> 25;
               case 31 -> 54;
               case 32 -> 20;
               case 33 -> 2;
               case 34 -> 27;
               case 35 -> 49;
               case 36 -> 0;
               case 37 -> 50;
               case 38 -> 23;
               case 39 -> 30;
               case 40 -> 1;
               case 41 -> 42;
               case 42 -> 22;
               case 43 -> 35;
               case 44 -> 8;
               case 45 -> 53;
               case 46 -> 11;
               case 47 -> 17;
               case 48 -> 58;
               case 49 -> 18;
               case 50 -> 21;
               case 51 -> 16;
               case 52 -> 41;
               case 53 -> 24;
               case 54 -> 47;
               case 55 -> 51;
               case 56 -> 60;
               case 57 -> 31;
               case 58 -> 3;
               case 59 -> 57;
               case 60 -> 63;
               case 61 -> 19;
               case 62 -> 29;
               default -> 6;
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
      b[0] = "$n05X[8t2iBO(wyxE\\.2\"oCB82\u0004oXG%{\u0002oCB8";
      b[1] = "7=XgYIB\u001dShH\u0006?\u0005@oAOW";
      b[2] = "Z\u007ffXOu/_mW^:RG~PWs:";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "V\u0012gHw\u0010V\u0012p\u0014{\u001fLYp\n{\nK(\"S+";
      b[5] = "b?x0R\u001d~%zlH\tn&1}O\u001ahcjjI\u0004~cKwM\r\u007f";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = "y\u0004!\u0003Uvr\u000b0L(na\f9\u0005";
      b[8] = "\r\u000e";
      b[9] = "\u001f\u0000AW\b\u0001\u0014\u000fP\u0018k\f\u0001\t";
      b[10] = "/\u0006Co\u001b|Z&H`\n3'>[g\u0003zO";
      b[11] = " ]U\fa\"+RDC\u001c:8UM\n\r;#PG\b=";
      b[12] = "<cn%L! ylyV50z'hQ&6?kbP0}S`eZ\u00192\u007fhl[&\u0011pzn";
      b[13] = "\u0000\u0010P\u001e$0\u000b\u001fAQI4\u000b\u0003u\u001a{)\u000f\u001fE\u001a";
      b[14] = "\u0002wNk\u00193\u001emL7\u0003'\u000en\u0007&\u0007/\bk]k\n6\u0004+[ \u0005\"\bw\u0007\u0001\u0019'\u001aHF!\u000e";
      b[15] = char.class;
      c[15] = "java/lang/Character";
      b[16] = "Mb\u0015QmYFm\u0004\u001e\fWMf\u0000D";
      b[17] = "\u0000XU\u0001Z\u0012\u0001[CxNtTD\u000eH\u0018\b\u000b\u000eU\u0002'N\u001c\u0007\u000fG[\u0011V\\Ex";
      b[18] = "=0\u007fFuGyag\u0007JPx=~\u0003J\u0016i9&@&R8!g\u007fuJ? #\u0013/\u0011<(\u001f";
      b[19] = "V\u0017K9\u0005e\u0012FSx:b\u000b\u0017QIF\tW\u0007YzDp\u0000@Tp:`\u001b\u000f\u0017ySq\t\u0001S\u0000";
      b[20] = "\u000fnqjo2^)biU(X\u000fro42PT3|5m\u00008w--,?";
      b[21] = "!QF$\u001e`w_\\}wƢ\u001a\fO3\r\u007fc[\b>\u0007\u0001";
      b[22] = "_\u001d#\u007f\u001b\\\u001bL;>$L\u0018\u0015&F\u0019Y\u0002M|*]\b\u001a\fC";
      b[23] = "R\u007f\u001b\u0003$B\u0016.\u0003B\u001bR\bR\u001cEvT$\u007f\u0000W\u001b\u0013\u0006vB\u0005wWWn\u0003:";
      b[24] = "cn)^,T2):]\u0016[+,;Gz2n=6\u0018)^*l.Y\u0016\u0002i+)\u001bpS.8*!";
      b[25] = "S\u00155\u0007.!\u0017D-F\u00116\u0013\u0016.Bk,\b\u0013U\u0002h?\u0014\u0002,U/2\u001e|iGc7\u0010\u0005>\u0000n=nA<^(r\u0002\u0005mFiM";
      b[26] = "I` `\u0012N\r18!-^\u0013B 0Wk\u000es)(-\u001cOq;%KIOr}Y";
      b[27] = "\t\u001f8~ObD\b'??*9P.\"\u00069U\u0014\u007f:G\u0006\u0004\u0004'{\u0000j@U?:?";
      b[28] = "\"N\u0013~p&f\u001f\u000b?O0r_\u0017.$'\u001f\u0016\u0010?1/.L\u000e?3J.D\u000b9*{tZ\u000b;OwvGJx#3'_\u000bG";
      b[29] = "3QeY@o2Rs \u0557\tb^0Y\u0001e8\u00053Q=";
      b[30] = "q\u0010~\u001f\u001eb5Af^!j!\u001fqZA\u000ep\u0000l\\_w'GaV!";
      b[31] = "\u000e~\u0006\u001a0z\u000f}\u0010cϛ\u001c_qS\u001aqp\u0005*P\u0012M&\ra\u0005Y2&\u0003hRc";
      b[32] = "2\u000e\\\u0010>*}\u0012K\u001b\u0006&m\r']\u007f1v\u0015^\n8<|k\u001b\u0018t9r\u0012L_y3\fW^\u0013|=u\u0000\u0019\u001evC";
      b[33] = "KmA\u0010h$\u001dc[I\u0001тp0H\u0007{;\tg\u000f\nqE";
      b[34] = "C7+\fKy\u0007f3Mti\u0019\u00033M\u0019o570Xt(\u0017>r\n\u0018lF&35";
      b[35] = "_A\u0010N\u0011P\u001b\u0010\b\u000f.G\u001fB\u000b\u000bT]\u0004GpKWN\u0018V\t\u001c\u0010C\u0012(M\u001eN\u0005]D\tOVDb";
      b[36] = "\\\u0004T\u0016fOMTU\u0018\u0016\u001b5\u0002\u0005\n/\bYFT\u0012n7\bV\fS)[L\u0007\u0014\u0012\u0016";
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
               var12 = b(1142547268976754L, 0L);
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
               var23 = b(1142547268976754L, 0L);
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
               var23 = b(1142547268976754L, 0L);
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
         if (var8 != 'g' && var8 != 209 && var8 != 181 && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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
         throw new RuntimeException("org/rusherhack/core/utils/StringUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
