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
import net.minecraft.class_2338;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_9E759B {
   BEDROCK,
   OBSIDIAN;

   // $VF: synthetic field
   private static final Enum_9E759B[] ӛ;
   private static final long a = C_D10D50.a(-2037662816712024222L, -3626070762995434694L, MethodHandles.lookup().lookupClass()).a(184153305981653L);
   private static final Object[] b = new Object[35];
   private static final String[] c = new String[35];

   public static Enum_9E759B B(class_2338 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Enum_9E759B.a J
      // 003: ldc2_w 107445072502073
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 8
      // 00b: ldc2_w 7322724464182955781
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: ldc2_w 7318834497638469334
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 7322804587637245118
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 026: aload 8
      // 028: ldc2_w 7321802929764462890
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 031: ldc2_w 7322269543106488481
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_2338
      // 03a: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 03d: ldc2_w 7321986146086304765
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 046: astore 4
      // 048: ldc2_w 7318834497638469334
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 051: ldc2_w 7322804587637245118
      // 054: lload 1
      // 055: pop2
      // 056: pop2
      // 057: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 05a: aload 8
      // 05c: bipush 5
      // 05d: bipush 3
      // 05e: ishr
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: bipush 3
      // 063: bipush 4
      // 064: iand
      // 065: bipush 1
      // 066: dup
      // 067: pop2
      // 068: bipush -1
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: ldc2_w 7321785178279651619
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 075: ldc2_w 7322269543106488481
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_2338
      // 07e: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 081: ldc2_w 7321986146086304765
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 08a: astore 5
      // 08c: ldc2_w 7318834497638469334
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 095: ldc2_w 7322804587637245118
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 09e: aload 8
      // 0a0: bipush 1
      // 0a1: dup
      // 0a2: pop2
      // 0a3: bipush 3
      // 0a4: bipush 3
      // 0a5: ixor
      // 0a6: bipush 1
      // 0a7: dup
      // 0a8: pop2
      // 0a9: bipush 3
      // 0aa: bipush 3
      // 0ab: ixor
      // 0ac: bipush 3
      // 0ad: bipush 1
      // 0ae: ishr
      // 0af: dup_x2
      // 0b0: dup
      // 0b1: pop2
      // 0b2: ldc2_w 7321785178279651619
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 0bb: ldc2_w 7322269543106488481
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_2338
      // 0c4: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0c7: ldc2_w 7321986146086304765
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0d0: astore 6
      // 0d2: ldc2_w 7318834497638469334
      // 0d5: lload 1
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0db: ldc2_w 7322804587637245118
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0e4: aload 8
      // 0e6: bipush 3
      // 0e7: bipush 3
      // 0e8: ixor
      // 0e9: bipush 1
      // 0ea: dup
      // 0eb: pop2
      // 0ec: bipush 2
      // 0ed: bipush 5
      // 0ee: iand
      // 0ef: bipush 1
      // 0f0: dup
      // 0f1: pop2
      // 0f2: bipush 5
      // 0f3: bipush 2
      // 0f4: ishr
      // 0f5: dup
      // 0f6: dup
      // 0f7: pop2
      // 0f8: ldc2_w 7321785178279651619
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 101: ldc2_w 7322269543106488481
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_2338
      // 10a: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 10d: ldc2_w 7321986146086304765
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 116: astore 7
      // 118: astore 3
      // 119: ldc2_w 7318834497638469334
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 122: ldc2_w 7322804587637245118
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 12b: aload 8
      // 12d: bipush -1
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: bipush 3
      // 132: bipush 4
      // 133: iand
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: bipush 3
      // 138: bipush 4
      // 139: iand
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: ldc2_w 7321785178279651619
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 146: ldc2_w 7322269543106488481
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_2338
      // 14f: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 152: ldc2_w 7321986146086304765
      // 155: lload 1
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 15b: astore 0
      // 15c: aload 4
      // 15e: ldc2_w 7322460125748514598
      // 161: lload 1
      // 162: pop2
      // 163: pop2
      // 164: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 167: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 16a: aload 3
      // 16b: ifnull 19f
      // 16e: ifeq 257
      // 171: goto 181
      // 174: ldc2_w 7322514834571777653
      // 177: lload 1
      // 178: pop2
      // 179: pop2
      // 17a: checkcast net/minecraft/class_151
      // 17d: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 180: athrow
      // 181: aload 5
      // 183: ldc2_w 7322460125748514598
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 18c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 18f: goto 19f
      // 192: ldc2_w 7322514834571777653
      // 195: lload 1
      // 196: pop2
      // 197: pop2
      // 198: checkcast net/minecraft/class_151
      // 19b: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19e: athrow
      // 19f: aload 3
      // 1a0: ifnull 1d4
      // 1a3: ifeq 257
      // 1a6: goto 1b6
      // 1a9: ldc2_w 7322514834571777653
      // 1ac: lload 1
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast net/minecraft/class_151
      // 1b2: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b5: athrow
      // 1b6: aload 6
      // 1b8: ldc2_w 7322460125748514598
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 1c1: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1c4: goto 1d4
      // 1c7: ldc2_w 7322514834571777653
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: checkcast net/minecraft/class_151
      // 1d0: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d3: athrow
      // 1d4: aload 3
      // 1d5: ifnull 209
      // 1d8: ifeq 257
      // 1db: goto 1eb
      // 1de: ldc2_w 7322514834571777653
      // 1e1: lload 1
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: aload 7
      // 1ed: ldc2_w 7322460125748514598
      // 1f0: lload 1
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 1f6: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1f9: goto 209
      // 1fc: ldc2_w 7322514834571777653
      // 1ff: lload 1
      // 200: pop2
      // 201: pop2
      // 202: checkcast net/minecraft/class_151
      // 205: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 208: athrow
      // 209: aload 3
      // 20a: ifnull 23d
      // 20d: ifeq 257
      // 210: goto 220
      // 213: ldc2_w 7322514834571777653
      // 216: lload 1
      // 217: pop2
      // 218: pop2
      // 219: checkcast net/minecraft/class_151
      // 21c: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21f: athrow
      // 220: aload 0
      // 221: ldc2_w 7322460125748514598
      // 224: lload 1
      // 225: pop2
      // 226: pop2
      // 227: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 22a: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 22d: goto 23d
      // 230: ldc2_w 7322514834571777653
      // 233: lload 1
      // 234: pop2
      // 235: pop2
      // 236: checkcast net/minecraft/class_151
      // 239: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23c: athrow
      // 23d: ifeq 257
      // 240: ldc2_w 7322602376569339572
      // 243: lload 1
      // 244: pop2
      // 245: pop2
      // 246: getstatic org/rusherhack/client/impl/Enum_9E759B.BEDROCK Lorg/rusherhack/client/impl/Enum_9E759B;
      // 249: areturn
      // 24a: ldc2_w 7322514834571777653
      // 24d: lload 1
      // 24e: pop2
      // 24f: pop2
      // 250: checkcast net/minecraft/class_151
      // 253: invokestatic org/rusherhack/client/impl/Enum_9E759B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 256: athrow
      // 257: ldc2_w 7321884946210841807
      // 25a: lload 1
      // 25b: pop2
      // 25c: pop2
      // 25d: getstatic org/rusherhack/client/impl/Enum_9E759B.OBSIDIAN Lorg/rusherhack/client/impl/Enum_9E759B;
      // 260: areturn
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 52174489912670L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "èAL\u0017|Á\u0098d\u0010\u008b£Yr\u008d¸Ã\u0080´£0Ó¬eÑ)";
      int var7 = "èAL\u0017|Á\u0098d\u0010\u008b£Yr\u008d¸Ã\u0080´£0Ó¬eÑ)".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var20 = 9076477217258965454L;
            String var17 = C_78E698.ġ(var16);
            int var21 = 3 >> 2;
            int var10005 = 1;
            BEDROCK = new Enum_9E759B();
            String var18 = var0[1];
            long var22 = 9077414569537183295L;
            String var19 = BindManagerBase.$(var18);
            var10005 = 2 ^ 3;
            OBSIDIAN = new Enum_9E759B();
            long var12 = 9077313286469556563L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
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
               case 0 -> 21;
               case 1 -> 41;
               case 2 -> 2;
               case 3 -> 54;
               case 4 -> 36;
               case 5 -> 46;
               case 6 -> 0;
               case 7 -> 39;
               case 8 -> 50;
               case 9 -> 43;
               case 10 -> 9;
               case 11 -> 51;
               case 12 -> 44;
               case 13 -> 11;
               case 14 -> 58;
               case 15 -> 37;
               case 16 -> 57;
               case 17 -> 49;
               case 18 -> 47;
               case 19 -> 4;
               case 20 -> 40;
               case 21 -> 8;
               case 22 -> 59;
               case 23 -> 19;
               case 24 -> 27;
               case 25 -> 62;
               case 26 -> 55;
               case 27 -> 7;
               case 28 -> 52;
               case 29 -> 48;
               case 30 -> 45;
               case 31 -> 1;
               case 32 -> 38;
               case 33 -> 10;
               case 34 -> 42;
               case 35 -> 5;
               case 36 -> 22;
               case 37 -> 24;
               case 38 -> 25;
               case 39 -> 29;
               case 40 -> 35;
               case 41 -> 31;
               case 42 -> 32;
               case 43 -> 26;
               case 44 -> 18;
               case 45 -> 53;
               case 46 -> 60;
               case 47 -> 12;
               case 48 -> 63;
               case 49 -> 15;
               case 50 -> 20;
               case 51 -> 17;
               case 52 -> 13;
               case 53 -> 34;
               case 54 -> 23;
               case 55 -> 33;
               case 56 -> 6;
               case 57 -> 3;
               case 58 -> 16;
               case 59 -> 61;
               case 60 -> 30;
               case 61 -> 14;
               case 62 -> 56;
               default -> 28;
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
      b[0] = "=ns\u0004>N!tqX$Z1w:I#I72vC\"_|^}D(v3ruM)I\u0010}gO";
      b[1] = "\u007fVH@\\=tYY\u000f!%g^PF";
      b[2] = "\u0016yYhgY\nc[4}M\u001a`\u0010%yE\u001ceJh|A\tg\u0010\u000b";
      b[3] = "h\u0000\u0001CwHA9\u001dYu\u0014[-\rZ>\u0005_%\u000b_dHZ!\u001e]>+\b";
      b[4] = ":f~pI@&||,ST6\u007f7=W\\0zmpRX%x7Ģ";
      b[5] = "$F\u0002dQg\r\u007f\u001e~S;\u0017k\u000e}\u0018*\u0013c\bxBg\u0016g\u001dz\u0018\u0004D";
      b[6] = "c\u0010\u0014@\u00146c\u0010\u0003\u001c\u00189y[\u0003\u0002\u0018,~*V]A";
      b[7] = "M/Wga#M/@;m,Wd@%m9P\u0015\u0011z?r";
      b[8] = "X>o[\u001e\u0005X>x\u0007\u0012\nBux\u0019\u0012\u001fE\u0004)CK\\";
      b[9] = int.class;
      c[9] = "java/lang/Integer";
      b[10] = "yE\u0014\u001fo yE\u0003Cc/c\u000e\u0003]c:d\u007fR\u00036q";
      b[11] = "/6\u001ey-w3,\u001c%7c#/W43k%*\ry6o0(W̧";
      b[12] = "\u0007$BJ\b$\u0007$U\u0016\u0004+\u001doU\b\u0004>\u001a\u001e\u0005UU";
      b[13] = "\u007fS\u0004\ral\u007fS\u0013Qmce\u0018\u0013OmvbiB\u001183";
      b[14] = "Z.\u0013>\u0006\u001dZ.\u0004b\n\u0012@e\u0004|\n\u0007G\u0014V%Z";
      b[15] = "G\u0004\u0012T6*[\u001e\u0010\b,>K\u001d[\u0019(6M\u0018\u0001T%/AX2\u0016+=I\u001a\u0006";
      b[16] = "U\u001e7U'J^\u0011&\u001aLHJ\u0012";
      b[17] = "\u000f\u0019\u0003r~1\u0004\u0016\u0012=\u00131\u0004\u000b\u0006";
      b[18] = "Q_(l\u0002\"ZP9#c,Q[=y";
      b[19] = "UpUuKoX)Llqz\u00042\\{\u001dHYu\u0006$q#\u0018#\\w\be\u000e2U\u001cLy\u00020M%Kv\u000b?<";
      b[20] = ">>\u0005<\u0013`x(\u00145x|o3\b;\u0014N;wPbI\u0019<3P`B}x.\u00188x'~wTf\u001ccc?\f\\Fe:sR8\u0002xr+h`\ttb$\u0011&\u001fekO";
      b[21] = "2htl\u001art~eeqnceyk\u001d\\7!!3M\u000b2htl\u001art~eeq";
      b[22] = "~@OmO&,Z[\u007f~\u0005\rguH?\u000b\u0001<\rx\u0005+vX_b\u00119";
      b[23] = "v\u0006K\b\\|q\tB\u0007- &\u001c@\u0011A\u0012q^\u001aN\u0011Et\u000fF\u001d\u0012!vYR\b-";
      b[24] = "Ie7}:\u0016\u001b\u007f#o\u000b8=U\u0016S@1p 0obC\u0014r*{p";
      b[25] = ")S'<i\b{I3.Xҿ\u0010\u0013gnbRoHd.f";
      b[26] = "9[SGtR`\u001fFU\u0011ԧ\u0006\u001d\u0015Vn\r<HNH~h";
      b[27] = "h6\u0010p\f\u0010%3\u001cq4G90\n#c\u0010fmQO\b\u001714T?\u0005N(-";
      b[28] = "\u0014\u0003vn.U\u001a\fw\u000fa7M\u0001ep(\r\u0018Z{`M\u000eISujw[\u0012Me\u000f";
      b[29] = "\r9'\b2\u0003_#3\u001a\u0003О4ygZ9YK\"d\u001a=g";
      b[30] = "f\u001b>{OxnF:!=y6Jd&j&f\u0017?J\u0002x1L?.\u0000.%Y";
      b[31] = ":%_\u001fr<h?K\rC1\u00030\u0014\rxco=\\\u000f.Xji_Mx4g!]\u001bC";
      b[32] = "n\u001a&|mZkEke\u0004]m\u0019jtCM\u0004\u0016(k:Ot\u0003|!g#=@xfa\u0019h\u001bfv\u0004IcLrp}L<\u0001k\u0019";
      b[33] = "@1\u0002\u000b#\u007f\n6Y\u0007EĴ{d\u0000\u0003:xA1[\u001d*\u001dB`R\u0013 '\u0017;L\u0003E";
      b[34] = "\u0004^\u0006F]\u0010\u001f\t\u001a\u0007$H\u00060[RZ\u0012U\t\u0016WV\u0013";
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
               var12 = b(1287035512480100L, 0L);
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
               var23 = b(1287035512480100L, 0L);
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
               var23 = b(1287035512480100L, 0L);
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
         if (var8 != 224 && var8 != 163 && var8 != 'l' && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_9E759B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
