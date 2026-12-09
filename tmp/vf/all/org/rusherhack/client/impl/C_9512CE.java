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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_9512CE extends TextHudElement {
   private final EnumSetting<Enum_56844A> P;
   private final BooleanSetting γ;
   private static final long e = C_D10D50.a(-817329665762546073L, 8264400005647062552L, MethodHandles.lookup().lookupClass()).a(100152296521747L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[39];
   private static final String[] u = new String[39];

   @Override
   public String getLabel() {
      long var1 = e ^ 96601904722901L;

      try {
         long var6 = -7355517307246284360L;
         var6 = -7357193213314335607L;
         Enum_56844A var10000 = this.P.getValue();
         var6 = -7357027512817456196L;
         long var10002 = -7357564805247644698L;
         if (var10000.equals(Enum_56844A.TICKS)) {
            short var5 = 7042;
            var6 = 3836313152343277418L ^ var1;
            var6 = -7357523726702676612L;
            return "TPS";
         }
      } catch (class_151 var3) {
         long var10001 = -7357352017165522792L;
         throw b(var3);
      }

      short var4 = 24428;
      long var9 = 4499472294565264257L ^ var1;
      var9 = -7357278530633379711L;
      return PlayerInput.$("Tick-Length");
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
      // 000: getstatic org/rusherhack/client/impl/C_9512CE.e J
      // 003: ldc2_w 23235379272768
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -5296552173735109518
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 014: ldc2_w -5296697729956897346
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 01d: aload 4
      // 01f: ldc2_w -5296376970675100635
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: getfield org/rusherhack/client/impl/C_9512CE.γ Lorg/rusherhack/core/setting/BooleanSetting;
      // 028: ldc2_w -5300528701878054116
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 031: checkcast java/lang/Boolean
      // 034: ldc2_w -5296765604420638284
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03d: ldc2_w -5300658974366855066
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getTPS (Z)F
      // 046: fstore 0
      // 047: astore 3
      // 048: aload 4
      // 04a: ldc2_w -5296601494006997459
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/C_9512CE.P Lorg/rusherhack/core/setting/EnumSetting;
      // 053: ldc2_w -5300528701878054116
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05c: checkcast org/rusherhack/client/impl/Enum_56844A
      // 05f: ldc2_w -5299658626828516311
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: getstatic org/rusherhack/client/impl/Enum_56844A.TICKS Lorg/rusherhack/client/impl/Enum_56844A;
      // 068: ldc2_w -5300192294283221901
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 071: aload 3
      // 072: ifnonnull 0d5
      // 075: ifeq 0d2
      // 078: goto 088
      // 07b: ldc2_w -5300686560563804403
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/C_9512CE.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: sipush 30655
      // 08b: ldc2_w 398487929200327873
      // 08e: lload 1
      // 08f: lxor
      // 090: pop2
      // 091: pop
      // 092: ldc "%.2f"
      // 094: ldc2_w -5300471976122548460
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/String
      // 09d: bipush 5
      // 09e: bipush 2
      // 09f: ishr
      // 0a0: dup
      // 0a1: dup
      // 0a2: pop2
      // 0a3: anewarray 138
      // 0a6: bipush 1
      // 0a7: dup
      // 0a8: pop2
      // 0a9: dup
      // 0aa: bipush 3
      // 0ab: bipush 2
      // 0ac: ishr
      // 0ad: bipush 1
      // 0ae: dup
      // 0af: pop2
      // 0b0: fload 0
      // 0b1: ldc2_w -5299724265771825184
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ba: aastore
      // 0bb: ldc2_w -5296340538432485739
      // 0be: lload 1
      // 0bf: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_9512CE.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: areturn
      // 0c5: ldc2_w -5300686560563804403
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/C_9512CE.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: fload 0
      // 0d3: fconst_0
      // 0d4: fcmpl
      // 0d5: ifle 125
      // 0d8: sipush 29637
      // 0db: ldc2_w 3862260157900208316
      // 0de: lload 1
      // 0df: lxor
      // 0e0: pop2
      // 0e1: pop
      // 0e2: ldc "%.2fms"
      // 0e4: ldc2_w -5300294907899880727
      // 0e7: lload 1
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast java/lang/String
      // 0ed: bipush 2
      // 0ee: bipush 3
      // 0ef: ixor
      // 0f0: dup
      // 0f1: dup
      // 0f2: pop2
      // 0f3: anewarray 138
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: dup
      // 0fa: bipush 3
      // 0fb: bipush 2
      // 0fc: ishr
      // 0fd: bipush 1
      // 0fe: dup
      // 0ff: pop2
      // 100: ldc 1000.0
      // 102: fload 0
      // 103: fdiv
      // 104: ldc2_w -5299724265771825184
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 10d: aastore
      // 10e: ldc2_w -5296340538432485739
      // 111: lload 1
      // 112: invokedynamic e (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_9512CE.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: areturn
      // 118: ldc2_w -5300686560563804403
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/C_9512CE.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: sipush 4533
      // 128: ldc2_w 5923017625120824006
      // 12b: lload 1
      // 12c: lxor
      // 12d: pop2
      // 12e: pop
      // 12f: ldc "null"
      // 131: ldc2_w -5300471976122548460
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/String
      // 13a: areturn
   }

   public C_9512CE() {
      long var1 = e ^ 23742119503678L;
      short var10003 = 10525;
      long var10004 = 530444675597572383L ^ var1;
      short var10006 = 27016;
      long var10007 = 9067209514325924236L ^ var1;
      super("TPS");
      int var10008 = 26309;
      long var10009 = 7253180445061994180L ^ var1;
      var10009 = -3670555282438708841L;
      String var15 = "Mode";
      var10009 = -3671044780880347305L;
      this.P = new EnumSetting<>(var15, Enum_56844A.TICKS);
      short var13 = 23680;
      long var16 = 8152040892434181253L ^ var1;
      long var17 = -3670732333212564374L;
      String var14 = PlayerInput.$("Clamped");
      var10008 = 2 & 5;
      boolean var10010 = true;
      var10009 = -3670662996070991626L;
      this.γ = new BooleanSetting(var14, Boolean.valueOf((boolean)var10008));
      var10004 = -3670555282438708841L;
      String var3 = PlayerMessage.$("The number of ticks the server is processing per second");
      var10004 = -3670609382507231571L;
      this.setDescription(var3);
      int var4 = 1;
      Setting[] var10001 = new Setting[2];
      var4 = (boolean)1;
      var4 = 2 & 5;
      int var10005 = 1;
      long var10 = -3674741896582355629L;
      var10001[var4] = this.P;
      var4 = 5 >> 2;
      var10005 = 5 >> 2;
      long var12 = -3674517819660722341L;
      var10001[var4] = this.γ;
      e<"ç">(this, var10001, -3674646774949281825L, var1);
   }

   static {
      l();
      long var0 = e ^ 47077289135241L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "N¿\u0094fÊ\u001fî\u000e\u0012\u0003¥w\u0000\u001aüÖ\u0010«jZ\u0004Âdv\u0004³ÃT\"¸CqÑ\u0010C\u001dÐ\u001aê\u0087Ù¹Üè³\"\n'Ü\u007f ¬ë\u0005\u001eBC\u0006¬ª=\bdr¤\u008d@\u0081.â(-\u0005\u007f§\u0086+¢|\u0099\u001fqÊ\u0010¡{õcþÉ×\u0099¤ú\u001b^Z\u0098Q\u001d\u0010.sJº\u00110@eB§CEL¬>Ò\u0010%§ìÜzT\u0089+&\u0006\u0014ë\tw%\u008c";
      int var8 = "N¿\u0094fÊ\u001fî\u000e\u0012\u0003¥w\u0000\u001aüÖ\u0010«jZ\u0004Âdv\u0004³ÃT\"¸CqÑ\u0010C\u001dÐ\u001aê\u0087Ù¹Üè³\"\n'Ü\u007f ¬ë\u0005\u001eBC\u0006¬ª=\bdr¤\u008d@\u0081.â(-\u0005\u007f§\u0086+¢|\u0099\u001fqÊ\u0010¡{õcþÉ×\u0099¤ú\u001b^Z\u0098Q\u001d\u0010.sJº\u00110@eB§CEL¬>Ò\u0010%§ìÜzT\u0089+&\u0006\u0014ë\tw%\u008c"
         .length();
      char var5 = 16;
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
                     o = new String[9];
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

                  var6 = "+ùíÔ¦\u009c\u0018üZ\u0013\u00887Lñ\u0099ÌüL}³Tq½[ô0\u0004÷ã\u008aþN\u001b*¬äeÀ7Ûªi ì.ÔG\u0007\u008eù}áÕ;6\u000f-¤£\u000eY\u0093®m}n\u0015\u0081\u009an»â\"\u0092/\u0085ÉÞu*\u008f§\u0013Ô\u0003h\u008fªf²©rú\u0086\u0015ËRD\u001aòN^ã¢\u0010Y\u0002:a`\u0002áe\u0019ceÆ8\u008fq%";
                  var8 = "+ùíÔ¦\u009c\u0018üZ\u0013\u00887Lñ\u0099ÌüL}³Tq½[ô0\u0004÷ã\u008aþN\u001b*¬äeÀ7Ûªi ì.ÔG\u0007\u008eù}áÕ;6\u000f-¤£\u000eY\u0093®m}n\u0015\u0081\u009an»â\"\u0092/\u0085ÉÞu*\u008f§\u0013Ô\u0003h\u008fªf²©rú\u0086\u0015ËRD\u001aòN^ã¢\u0010Y\u0002:a`\u0002áe\u0019ceÆ8\u008fq%"
                     .length();
                  var5 = 'h';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32013;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_9512CE", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9512CE" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 17;
               case 1 -> 42;
               case 2 -> 49;
               case 3 -> 34;
               case 4 -> 52;
               case 5 -> 46;
               case 6 -> 60;
               case 7 -> 53;
               case 8 -> 25;
               case 9 -> 12;
               case 10 -> 13;
               case 11 -> 48;
               case 12 -> 3;
               case 13 -> 16;
               case 14 -> 19;
               case 15 -> 33;
               case 16 -> 31;
               case 17 -> 36;
               case 18 -> 54;
               case 19 -> 20;
               case 20 -> 7;
               case 21 -> 27;
               case 22 -> 30;
               case 23 -> 15;
               case 24 -> 9;
               case 25 -> 56;
               case 26 -> 23;
               case 27 -> 29;
               case 28 -> 2;
               case 29 -> 37;
               case 30 -> 14;
               case 31 -> 47;
               case 32 -> 43;
               case 33 -> 63;
               case 34 -> 21;
               case 35 -> 8;
               case 36 -> 51;
               case 37 -> 57;
               case 38 -> 59;
               case 39 -> 45;
               case 40 -> 11;
               case 41 -> 55;
               case 42 -> 10;
               case 43 -> 62;
               case 44 -> 18;
               case 45 -> 0;
               case 46 -> 50;
               case 47 -> 44;
               case 48 -> 6;
               case 49 -> 22;
               case 50 -> 38;
               case 51 -> 40;
               case 52 -> 28;
               case 53 -> 39;
               case 54 -> 61;
               case 55 -> 1;
               case 56 -> 41;
               case 57 -> 58;
               case 58 -> 26;
               case 59 -> 24;
               case 60 -> 4;
               case 61 -> 5;
               case 62 -> 35;
               default -> 32;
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
      q[0] = "O\u0018\u0006\u0014VRS\u0002\u0004HLFC\u0001OYHNE\u0004\u0015\u0014MJP\u0006OΥ";
      q[1] = "dn\ry3Sxt\u000f%)GhwD4-Onr\u001ey(K{pDӦ";
      q[2] = "jZ\u0012,:EjZ\u0005p6Jp\u0011\u0005n6_w`W7f";
      q[3] = "]ftp\f\u0014A|v,\u0016\u0000Q\u007f==\u0011\u0013W:`;\n\u0015[ztp-\u0004F`z0\u0019";
      q[4] = "9H\u0019\\z\u000f2G\b\u0013\u001b\u00019L\fI";
      q[5] = "<\u0006Y/u\u0017 \u001c[so\u00030\u001f\u0010bk\u000b6\u001aJ/f\u0012:ZKun\u000e ZQcm\u00070\u0000M/W\u000e2\r[sN\f#\u0001J";
      q[6] = "]>\u0016\fpcV1\u0007C\r{E6\u000e\n";
      q[7] = "\u0019S\u0013;0\u0007\u0005I\u0011g*\u0013\u0015JZv.\u001b\u0013O\u0000;#\u0002\u001f\u000f\u0001a+\u001e\u0005\u000f\u001bw(\u0017\u0015U\u0007;\u0012\u001e\u0017X\u0011g\u000f\u0017\u0005R\u0015r'";
      q[8] = boolean.class;
      u[8] = "java/lang/Boolean";
      q[9] = "ku8T{\rwo:\ba\u0019glq\u0019f\na),\u001f}\fmi8TL\u0016qj\f\u001f}\fmi8";
      q[10] = "\u007fX2w_vtW#83uzU!w\u001f";
      q[11] = "@\\f\u0016lf\\FdJvrLE/[rzJ@u\u0016\u007fcF\u0000g]\u007fgZ\\d\u0016vfK\u0000IMzVCKl]pg";
      q[12] = void.class;
      u[12] = "java/lang/Void";
      q[13] = "\u0016\u0005x?<Z\n\u001fzc&N\u001a\u001c1r!]\u001cYyt/[\f\u0005z?\u0007i\u001c\u0016kd<J:\u0018qw'H\f\u0005~s\"J";
      q[14] = "2;]m\u001e\u0010\u001b\u0002Aw\u001cL\u0001\u0016QtW]\u0006\u0005W1\n[\u001d\u0003[q\u001e\u0010:\u0012Fk\u0010P\u000eL";
      q[15] = "<\bxCUt \u0012z\u001fO`0\u00111\u000eHs6Tl\bSu:\u0014xCen<\u0016z\fIR6\u000ek\u0004If";
      q[16] = "\u000f\u0014(.\u001eZ\u0004\u001b9avZ\n\u0014*";
      q[17] = float.class;
      u[17] = "java/lang/Float";
      q[18] = "JX=JVxVB?\u0016LlFAt\u0007Hd@D.JM`UFtɛ";
      q[19] = "yzb?B\u0014e``cX\u0000uc+r\\\bsfq?Y\ffd+ӏ";
      q[20] = "O\rfYG-:-mVVbG5~Q_+/";
      q[21] = ",\u001dqjMfY=ze\\)83qnXsL";
      q[22] = "R\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>\u001fQ\u0000\u0005\by\u000f8\u000f\u0014\u0017A\u001aY\u001eE\u0017TaR\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>";
      q[23] = "\t~}m}wR\u007f|\u001f\u001c\nxRC\u001fz$Vc%#!%W";
      q[24] = "Wc=k!\u0018\u0007h%\u007f]\fna&x3\u0018\u0003??s%fW8,|#\u000b\t!'j]";
      q[25] = "\u0016:`\u0002\u0019\u0006B=aP%\u0016\u0017\u007fD5~yD;)\u0010\u001c\u0006\u0004xz]%\u0012\u0016qg\u0016D\u0003Gqrm";
      q[26] = "\u001d1\u0010Dp\u0001\u001cx\r\u0004\u0010_J56\u0016tMJISAaLW$Q\u0019iV'";
      q[27] = "d\u001cx\u0016`*f\u001dlK\u0005y_B1@~55\u0000pJ|UcNg]e?!\u000fm_\u0005";
      q[28] = "\u0006@J\u0017l\u0012R\u001a\u000fRV\u0007P\u0015\n\u0004\u0011\u00179OOX+@F\u000f\f\u000bfy\u0006@J\u0017l\u0012R\u001a\u000fRV";
      q[29] = ")m5l8\u001d|,)pW\u001e{h\u001ba,\u000elu/p6\u0002p\u0014k<1\u001ev~)};\u001c\u0016$,e%\u0006{-<s<e";
      q[30] = "p'%mW\bs7$8(BLd)bS\u000e&&hhQnph\u007f\u007fH\u00042)u}(";
      q[31] = "4^\u001c'?_o_\u001dUo\u001asX\u001d.\u0002X0@\u0005%oZhH\u001fU<[?L@*|\u0018l\u0001y";
      q[32] = "KM*'8n\u001f\u0017ob\u0002o\u0013\u001bs4kc*\u0015s$o\u0005JD&$;z\n\u0007ui\u0002";
      q[33] = ">_?D|NjX>\u0016@њR\n~S/\r-^yR}";
      q[34] = "We0T$-\u0007n(@X\u000bn`$Jb>\u0000$0R:";
      q[35] = "$k\u0001cb-+-Aw\u001fΰH8[dm\u007fu+\u0000rtO";
      q[36] = "\f\u0010-\u00059TE\u0002%\u0019KGP\u001f+\u00197PG+'\u001e7\\[\u001f1bzACL,\fr\u0002\\\nJR0TO\u0013'[ BVp";
      q[37] = "c:{\"b331c6\u001e϶Zh~ax5!ai\"|";
      q[38] = "eL\\\\NJ'\rV^.N>\u0006_NR eL\\\\NJ'\rV^.Nf\u001aEHL\u0019c\u0010\u0000'\u0012\u0010?\u0007ZMPQ5\u0005:";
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
               var12 = T(324336056692847L, 0L);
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
               var23 = T(324336056692847L, 0L);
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
               var23 = T(324336056692847L, 0L);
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
         if (var8 != 230 && var8 != 'q' && var8 != 192 && var8 != 207) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9512CE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
