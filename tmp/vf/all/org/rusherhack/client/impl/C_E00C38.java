package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_E00C38 extends TextHudElement {
   private final BooleanSetting ò;
   private final BooleanSetting Ѥ;
   private static final long e = C_D10D50.a(7174627004740464978L, -4119813989921289103L, MethodHandles.lookup().lookupClass()).a(66493801743511L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[47];
   private static final String[] u = new String[47];

   public C_E00C38() {
      long var1 = e ^ 135893546962219L;
      short var10002 = 11860;
      long var10003 = 446094056588582947L ^ var1;
      super("Name");
      int var10004 = 17043;
      long var10005 = 5163070007643786465L ^ var1;
      var10005 = -7867242971489989000L;
      String var22 = "Detect Proxy";
      byte var28 = 6;
      long var10006 = 6195332423247826550L ^ var1;
      var10006 = -7863632460109812649L;
      String var29 = "Show the name of the proxy account";
      int var36 = 2 & 5;
      boolean var10008 = true;
      long var10007 = -7867422186456879818L;
      this.ò = new BooleanSetting(var22, var29, Boolean.valueOf((boolean)var36));
      short var9 = 11045;
      long var23 = 630885269692753235L ^ var1;
      long var24 = -7867242971489989000L;
      String var10 = "Show both";
      var10004 = 3 >> 2;
      boolean var37 = true;
      var10005 = -7867422186456879818L;
      BooleanSetting var10001 = new BooleanSetting(var10, Boolean.valueOf((boolean)var10004));
      var10003 = -7867498199172527052L;
      long var26 = -7863839225980406738L;
      BooleanSupplier var6 = this.ò::getValue;
      var10003 = -7866836565058918222L;
      this.Ѥ = var10001.setVisibility(var6);
      var10002 = 14067;
      var10003 = 3235635473894914176L ^ var1;
      var10003 = -7863632460109812649L;
      String var8 = "Show the player name";
      var10003 = -7867342451825010043L;
      this.setDescription(var8);
      long var3 = -7867498199172527052L;
      BooleanSetting var10000 = this.ò;
      int var16 = 3 >> 1;
      Setting[] var4 = new Setting[3 >> 1];
      boolean var17 = true;
      int var18 = 2 & 5;
      boolean var31 = true;
      var10005 = -7866932255434749863L;
      var4[var18] = this.Ѥ;
      e<"ð">(var10000, var4, -7863769314313235996L, var1);
      int var19 = 3 & 5;
      Setting[] var5 = new Setting[3 & 5];
      boolean var20 = true;
      int var21 = 3 ^ 3;
      boolean var33 = true;
      var10005 = -7867498199172527052L;
      var5[var21] = this.ò;
      e<"ð">(this, var5, -7866709470495749796L, var1);
   }

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E00C38.e J
      // 003: ldc2_w 5180833409412
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -5296897141151881818
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -5296965148086499354
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w -5300522979372926586
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual net/minecraft/class_310.method_1548 ()Lnet/minecraft/class_320;
      // 026: ldc2_w -5297115670314435654
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_320.method_1676 ()Ljava/lang/String;
      // 02f: astore 0
      // 030: astore 3
      // 031: aload 4
      // 033: ldc2_w -5296665011212523365
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: getfield org/rusherhack/client/impl/C_E00C38.ò Lorg/rusherhack/core/setting/BooleanSetting;
      // 03c: ldc2_w -5300240298156278506
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 045: checkcast java/lang/Boolean
      // 048: ldc2_w -5296245624401601323
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 051: ifeq 169
      // 054: ldc2_w -5296965148086499354
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05d: ldc2_w -5300622804761926544
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual net/minecraft/class_310.method_1562 ()Lnet/minecraft/class_634;
      // 066: aload 3
      // 067: ifnonnull 0af
      // 06a: goto 07a
      // 06d: ldc2_w -5296423527987844476
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: ifnull 169
      // 07d: goto 08d
      // 080: ldc2_w -5296423527987844476
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: ldc2_w -5296965148086499354
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 096: ldc2_w -5300622804761926544
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual net/minecraft/class_310.method_1562 ()Lnet/minecraft/class_634;
      // 09f: goto 0af
      // 0a2: ldc2_w -5296423527987844476
      // 0a5: lload 1
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: ldc2_w -5300535270229710104
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual net/minecraft/class_634.method_2879 ()Lcom/mojang/authlib/GameProfile;
      // 0b8: ldc2_w -5296488874182279607
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 0c1: astore 5
      // 0c3: aload 0
      // 0c4: aload 5
      // 0c6: ldc2_w -5296342205251264607
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0cf: aload 3
      // 0d0: ifnonnull 115
      // 0d3: ifeq 0f5
      // 0d6: goto 0e6
      // 0d9: ldc2_w -5296423527987844476
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: areturn
      // 0e8: ldc2_w -5296423527987844476
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 4
      // 0f7: ldc2_w -5297229435058262794
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_E00C38.Ѥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 100: ldc2_w -5300240298156278506
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 109: checkcast java/lang/Boolean
      // 10c: ldc2_w -5296245624401601323
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 115: ifeq 161
      // 118: sipush 15923
      // 11b: ldc2_w 5572025172518376685
      // 11e: lload 1
      // 11f: lxor
      // 120: pop2
      // 121: pop
      // 122: ldc "%s (%s)"
      // 124: ldc2_w -5296638755858109737
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/String
      // 12d: bipush 2
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: anewarray 223
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: dup
      // 138: bipush 2
      // 139: bipush 5
      // 13a: iand
      // 13b: bipush 1
      // 13c: dup
      // 13d: pop2
      // 13e: aload 0
      // 13f: aastore
      // 140: dup
      // 141: bipush 3
      // 142: bipush 5
      // 143: iand
      // 144: dup
      // 145: dup
      // 146: pop2
      // 147: aload 5
      // 149: aastore
      // 14a: ldc2_w -5297026168808688316
      // 14d: lload 1
      // 14e: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E00C38.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: areturn
      // 154: ldc2_w -5296423527987844476
      // 157: lload 1
      // 158: pop2
      // 159: pop2
      // 15a: checkcast net/minecraft/class_151
      // 15d: invokestatic org/rusherhack/client/impl/C_E00C38.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 160: athrow
      // 161: aload 5
      // 163: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001*" ]
      // 168: areturn
      // 169: aload 0
      // 16a: areturn
   }

   static {
      l();
      long var0 = e ^ 20228784766216L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "xÖ\u0091ÞÌ\u001aÝ¶Å¯\u0014éò<\u0014¼°±'¾\b£/¬ÿ\u008c\u008eSb\u0006\fm(\u0017S}\f\u0085Ç³ÉÉ«ðq\\\u001f>-¯`Ñ©hÿïË\u0090kço\u0002v\u009d¢uíñtK©»s@âWñ\u0094\u0005XodøoHÎ\u008a\u001b8\u0012\u001c_fsü$mYØÛÍP*P\u001f\u0001ªÔøãvJVM}Ë\u00002Ü\u009cSAÐ GeT'}g´à\u001e'÷Ô\u0082ú ±i\\\u0090Nl\u000fÈ+\u009f¦\u0011-\u00901\u0003E\u000e\u0086°\u0006¥\u0092i¢\u0082\u0018\u009c²F¥\u0099";
      int var8 = "xÖ\u0091ÞÌ\u001aÝ¶Å¯\u0014éò<\u0014¼°±'¾\b£/¬ÿ\u008c\u008eSb\u0006\fm(\u0017S}\f\u0085Ç³ÉÉ«ðq\\\u001f>-¯`Ñ©hÿïË\u0090kço\u0002v\u009d¢uíñtK©»s@âWñ\u0094\u0005XodøoHÎ\u008a\u001b8\u0012\u001c_fsü$mYØÛÍP*P\u001f\u0001ªÔøãvJVM}Ë\u00002Ü\u009cSAÐ GeT'}g´à\u001e'÷Ô\u0082ú ±i\\\u0090Nl\u000fÈ+\u009f¦\u0011-\u00901\u0003E\u000e\u0086°\u0006¥\u0092i¢\u0082\u0018\u009c²F¥\u0099"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "W²M^p\u0004ÂY\u0098ð\rú\u0099òÐ\u0093õèüµ\u0010\u00ad2\u0094H\u009d\f\u008a»\u009dîn\u0010ÞuÏ\u0084l\u0081\u0097Ô\u0091c¢õU9%\u009c";
                  var8 = "W²M^p\u0004ÂY\u0098ð\rú\u0099òÐ\u0093õèüµ\u0010\u00ad2\u0094H\u009d\f\u008a»\u009dîn\u0010ÞuÏ\u0084l\u0081\u0097Ô\u0091c¢õU9%\u009c"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7339;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E00C38", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E00C38" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 8;
               case 2 -> 32;
               case 3 -> 23;
               case 4 -> 62;
               case 5 -> 16;
               case 6 -> 52;
               case 7 -> 25;
               case 8 -> 38;
               case 9 -> 54;
               case 10 -> 41;
               case 11 -> 49;
               case 12 -> 14;
               case 13 -> 9;
               case 14 -> 36;
               case 15 -> 5;
               case 16 -> 0;
               case 17 -> 11;
               case 18 -> 29;
               case 19 -> 51;
               case 20 -> 46;
               case 21 -> 15;
               case 22 -> 58;
               case 23 -> 34;
               case 24 -> 3;
               case 25 -> 28;
               case 26 -> 17;
               case 27 -> 12;
               case 28 -> 27;
               case 29 -> 59;
               case 30 -> 39;
               case 31 -> 60;
               case 32 -> 40;
               case 33 -> 6;
               case 34 -> 42;
               case 35 -> 20;
               case 36 -> 45;
               case 37 -> 1;
               case 38 -> 7;
               case 39 -> 43;
               case 40 -> 21;
               case 41 -> 13;
               case 42 -> 26;
               case 43 -> 35;
               case 44 -> 19;
               case 45 -> 10;
               case 46 -> 22;
               case 47 -> 55;
               case 48 -> 37;
               case 49 -> 4;
               case 50 -> 33;
               case 51 -> 2;
               case 52 -> 48;
               case 53 -> 50;
               case 54 -> 57;
               case 55 -> 24;
               case 56 -> 56;
               case 57 -> 31;
               case 58 -> 53;
               case 59 -> 47;
               case 60 -> 61;
               case 61 -> 44;
               case 62 -> 30;
               default -> 63;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "gco\u0010EB{ymL_Vkz&]XEm?{[CCa\u007fo\u0010dR|eaPP";
      q[1] = "}\u001a\u0017\u0010%\u0004T#\u000b\n'XN7\u001b\tlII$\u001dL1OR\"\u0011\f%\u0004u3\f\u0016+DAm";
      q[2] = void.class;
      u[2] = "java/lang/Void";
      q[3] = "lzzF10rr`\tP'l~oSl";
      q[4] = "|>+JvIw1:\u0005\u0017G|:>_";
      q[5] = "l~\rqE6pd\u000f-_\"`gD<[*fb\u001eqV3j\"\u0018:Y'f~D\rR-gi\u0018\u001cX-wi\u0012+";
      q[6] = "c4';\u00106h;6tm.{<?=";
      q[7] = "><]M\t}53L\u0002e~;1NMI";
      q[8] = boolean.class;
      u[8] = "java/lang/Boolean";
      q[9] = "R\u001dV wTN\u0007T|m@^\u0004\u001fmiHX\u0001E lLM\u0003\u001fɻ";
      q[10] = "B!&y\u0015\u0006^;$%\u000f\u0012N8o4\b\u0001H}22\u0013\u0007D=&y%\u001cB?$6\t H'5>\t\u0014";
      q[11] = "k,<P+Iw6>\f1]g5u\u001d5Ua0/P8Lmp.\n0Pwp\u0012\u0010)Ip\u001c.\u00175Xa,";
      q[12] = "GBS\u001b\u0013\u0007[XQG\t\u0013K[\u001aV\r\u001bM^@\u001b\u0000\u0002A\u001eRP\u0000\u0006]BQ\u001b\t\u0007L\u001e|@\u00057DUYP\u000f\u0006";
      q[13] = "Z.O&M-D&Ui\u0005-^,M.\f6\u001e\rV(\u000f=Q!j2\u0013(\\&\\5";
      q[14] = "\u0017&\u0005R\u0003<\u000b<\u0007\u000e\u0019(\u001b?L\u001f\u001e;\u001dz\u0004\u0019\u0010=\r&\u0007R8\u000f\u001d5\u0016\t\u0003,;;\f\u001a\u0018.\r&\u0003\u001e\u001d,";
      q[15] = ">8A8I$\u0017\u0001]\"Kx\r\u0015M!\u0000i\n\u0006Kd]o\u0011\u0000G$I$6\u0011Z>Gd\u0002O";
      q[16] = ";ZHV~b;Z_\nrm!\u0011_\u0014rx&`\u000fI#";
      q[17] = "7\u0001\u000e}Mu7\u0001\u0019!Az-J\u0019?Ao*;L`\u0014";
      q[18] = "R\fuo\u0005A[\u0002v&FOD\u0017p-\u0001L\u001f$y,\r~C\f~(\u0004K";
      q[19] = "D9n_\u0007CD9y\u0003\u000bL^ry\u001d\u000bYY\u0003)CZ";
      q[20] = "I\u000ehnV^I\u000e\u007f2ZQSE\u007f,ZDT4-u\n";
      q[21] = "\u0006q\"\u000b2OsQ)\u0004#\u0000\u0012_\"\u000f'Zf";
      q[22] = "\u0000mV^z^\u001cwT\u0002`J\ft\u001f\u0013dB\nqE^i[\u00061v\u001cgI\u000esB";
      q[23] = "}6/!\u0003>a,-}\u0019*q/fl\u001d\"w*<!\u0018&b(fЪ";
      q[24] = "&\u0016>a^=\u000f/\"{\\a\u0015;2x\u0017p\u0012(4=Jv\t.8}^=.?%gP}\u001aa";
      q[25] = "M9$+\u0014rLh-9)nJy/>E\\\u001e8qc)aVis!Xd\u001a~&Y";
      q[26] = "y@\u0019<Vr|\f\u000ei.f~M\u0015gBT)\u0001J1.ha\f\u0012gDloJ\u0015\u0000";
      q[27] = "e\u0011nA.\u001dd@gS\u0013\u0001bQeT\u007f36\u00109\u0003\u0013\bjJh\f\"\u0019>F{3";
      q[28] = "#\u001b\u0010\fbV\"_Fa`\\#y\u0006\u000bR]3^\u001a\u0007fKOB\u0012[bK0I\u0017\u000e90u\u0018\u0016PmA&_\u001c[\t";
      q[29] = "\u0011{:+b\u000b\u00179+!\u0019IF<)%c^m\"2\u0002dWOEo\u007f(IM%-$|V+~oucUK<4!|3";
      q[30] = "th-x\u0010\u0000-r#`o\\O(x~\u0014\u001a0(\u007fw\bpsp{b\u0005\u000fswr~o";
      q[31] = "V\u0011\u0002Sq2WUT>u9Fv\u0000Zg9:\u0013R\u000f`2ZQ\t[\u007fT";
      q[32] = "I@t\u000bOUM\u0006a\r~\u0010\u001d\u001cv]9\u0000tF4RO\u0002JEwB\u0004nI@t\u000bOUM\u0006a\r~";
      q[33] = "0\u001aF}\u001047\u0013Ti* \u000eHHiEfs\u0014XtJ";
      q[34] = "CQ\u0010\u001bw\u001b\u001f\u0005F\u001a\u0007SsW\u0012\r|\u0015\fW\u0015\u0004`\u007fO\u000f\u0011\u0011m\u0000O\b\u0018\r\u0007";
      q[35] = "]\u0010x\t\u0015[\u0014F9Ni^\u0000\u000bNX\u0012N\u0017\u0016zI\bB\u000bw>Q\u000e^\u0007\b>V\u0007BmM8XXA\u001c\u001e\u007fRS%";
      q[36] = "\u000e\u0004\u007fn=c\n\n9iZo\f\u0013/\tfm\u0002\r(vfj\u000b\u0011B";
      q[37] = "8m-\u001f\u0018\u0005?d?\u000b\"\u0001\u0006m!\rM\u0011>q-\u001e\u001ekkn6\u001bXSwb%H\"";
      q[38] = "a\tZ%.'a\u000eS9D5$\u0010T:?XfV\f$\"8$\rX;Dfb\u000f\f2ze!\u001fG^";
      q[39] = "#\u000f.=!U'I;;\u0010\u0004yP5ky\b@^5{}n \b37|P#K#|\u0010";
      q[40] = "R?\n\"tB\u000e/\u0017-HD\u0000/+,3^\u00072\u0011,4Nmb\u0014p,\\R*\u0004\"t?R?\n\"tB\u000e/\u0017-H";
      q[41] = "i\u000b'-(\u0003n\u000259\u0012ЁWY)9}Q*\u00059$r";
      q[42] = "R\u0007\rZs\u0012\u0019\u0016\b_\u001c\u0010\u000e\u0013\u0016\u001f`\u0007\u0019'\u001a\u0018`\u000b\u0005\u0013\fd|\u0003Y\u0017\f\u001bw\u0006\fLw^&\u0007R\u0018\u0006\ra\rY|";
      q[43] = "P0f.U*Adj=j~Q)a$\u0006L\u0005k>}j'X2z)\u0015'_;fC";
      q[44] = "AVCT?~AQJHUo\u001aHAF)\u0001AVCT?~AQJHUl\u000fXY]hf\u001eI]/ie\u001aINPib\u0013U$";
      q[45] = "m\u001fS\rQ|<Y\tVh`h`\\\u000f\u0003w>\u0019]^\ne";
      q[46] = "WO\u000f\u0005fA[\u0001\f\u0012\u001aʱ8\u0010\u0014SqHG\u001b\u0011\u0006*3";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(313908670838974L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(313908670838974L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(313908670838974L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 216 && var8 != 'G' && var8 != 220 && var8 != 198) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E00C38" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
