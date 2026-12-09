package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11659;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_12247;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_12247.class_12338;
import net.minecraft.class_327.class_6415;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_A9D0D1 implements class_11659 {
   private final boolean Ĕ;
   private static final class_1921 z;
   private final int Ζ;
   private final Map<class_1921, class_1921> Ɏ = new HashMap<>();
   private final boolean Љ;
   private final class_11659 ľ;
   private static final long a = C_D10D50.a(-2462748813242656747L, -7257061283517139746L, MethodHandles.lookup().lookupClass()).a(15511542119115L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[122];
   private static final String[] f = new String[122];

   static {
      long var9 = a ^ 46139849088087L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[7];
      int var5 = 0;
      String var4 = "(Î1µß\u001c\u000eöAï\u009a³\u0003¯¾Ìq\u0015\u0011òý,¼^((|\u0095\u0087\u0087\u009eêñFÎkÅþç\u009dß2\u0002A\u0083\u0014\u001aF³DÆÝ\u0098\u008b8Ë8\u008e]Æú\u0086ùôi\u0010Ñº\u0010c¢7\u0000\u001dÏ\u008a\u0012Áy\b.¦\u0018u\rw\\Î\u0095\\\u00ad¸1×\u0019AúF\u008eaï!P\u008b\u008f\u0006\u00130\u0094\u0082|2±¨\u009a4j§±À\u0090q8r¸ÅËÚå[}pøqþx£fn\u001cqèAº\u0089\u0095k\\ìHæ¶µvÛî";
      int var6 = "(Î1µß\u001c\u000eöAï\u009a³\u0003¯¾Ìq\u0015\u0011òý,¼^((|\u0095\u0087\u0087\u009eêñFÎkÅþç\u009dß2\u0002A\u0083\u0014\u001aF³DÆÝ\u0098\u008b8Ë8\u008e]Æú\u0086ùôi\u0010Ñº\u0010c¢7\u0000\u001dÏ\u008a\u0012Áy\b.¦\u0018u\rw\\Î\u0095\\\u00ad¸1×\u0019AúF\u008eaï!P\u008b\u008f\u0006\u00130\u0094\u0082|2±¨\u009a4j§±À\u0090q8r¸ÅËÚå[}pøqþx£fn\u001cqèAº\u0089\u0095k\\ìHæ¶µvÛî"
         .length();
      char var3 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[7];
                     z = b<"Ô">(
                        b<"Ô">(a<"i">(27426, 6741399944251090656L ^ var9), 8292164415751891499L, var9),
                        b<"ô">(
                           b<"ô">(
                              b<"ô">(
                                 b<"Ô">(b<"M">(8288022780120303712L, var9), 8290866275440319803L, var9),
                                 b<"Ô">(a<"i">(6156, 4716883838597453263L ^ var9), 8287951856184664705L, var9),
                                 b<"M">(8290131830878361610L, var9),
                                 8290599841930913310L,
                                 var9
                              ),
                              b<"M">(8290841080896263159L, var9),
                              8286672238324740569L,
                              var9
                           ),
                           8289306488275527037L,
                           var9
                        ),
                        8290377771975297646L,
                        var9
                     );
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "k·®\\ØÊ:ÜÄ½\u0006ÅÀ\rþßÐ$óP\u0017ï\u0000iÌ'÷\u0004³\u009d·J0¶·\u0018\u0007!5z8+7\u00ad\u001b\bxÇ\u0098c\u0019\u0091/ \u0003\u009bgD>(Þ\u009f¥ó/®Ü2\bôÇ\u0018üÒ±8ÆÄ´¸&";
                  var6 = "k·®\\ØÊ:ÜÄ½\u0006ÅÀ\rþßÐ$óP\u0017ï\u0000iÌ'÷\u0004³\u009d·J0¶·\u0018\u0007!5z8+7\u00ad\u001b\bxÇ\u0098c\u0019\u0091/ \u0003\u009bgD>(Þ\u009f¥ó/®Ü2\bôÇ\u0018üÒ±8ÆÄ´¸&"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public void method_73494(
      class_630 param1,
      class_4587 param2,
      class_1921 param3,
      int param4,
      int param5,
      @Nullable class_1058 param6,
      boolean param7,
      boolean param8,
      int param9,
      @Nullable class_11792 param10,
      int param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 37763278922706
      // 06: lxor
      // 07: lstore 12
      // 09: ldc2_w -8321012088078433108
      // 0c: lload 12
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 14
      // 15: aload 0
      // 16: iload 11
      // 18: istore 0
      // 19: astore 11
      // 1b: aload 11
      // 1d: aload 14
      // 1f: ifnull 4d
      // 22: ldc2_w -8321987065794969052
      // 25: lload 12
      // 27: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnull 74
      // 2f: goto 3d
      // 32: ldc2_w -8318820785479922713
      // 35: lload 12
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 11
      // 3f: goto 4d
      // 42: ldc2_w -8318820785479922713
      // 45: lload 12
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: dup
      // 4e: ldc2_w -8321987065794969052
      // 51: lload 12
      // 53: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: aload 2
      // 5a: aload 3
      // 5b: iload 4
      // 5d: iload 5
      // 5f: aload 6
      // 61: iload 7
      // 63: iload 8
      // 65: iload 9
      // 67: aload 10
      // 69: iload 0
      // 6a: ldc2_w -8319863421972653540
      // 6d: lload 12
      // 6f: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: return
   }

   public void method_73481(class_4587 param1, class_2680 param2, int param3, int param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 45106444881958
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 4571673458669664088
      // 0c: lload 6
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: ldc2_w 4572938698884772304
      // 20: lload 6
      // 22: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 8
      // 29: ifnull 57
      // 2c: ifnull 67
      // 2f: goto 3d
      // 32: ldc2_w 4573853800210233363
      // 35: lload 6
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 5
      // 3f: ldc2_w 4572938698884772304
      // 42: lload 6
      // 44: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 4573853800210233363
      // 4f: lload 6
      // 51: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: aload 2
      // 59: iload 3
      // 5a: iload 4
      // 5c: iload 0
      // 5d: ldc2_w 4573009646427898065
      // 60: lload 6
      // 62: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: return
   }

   private <S> void œ(
      class_11785 param1,
      class_3879<? super S> param2,
      S param3,
      class_4587 param4,
      class_1921 param5,
      int param6,
      int param7,
      int param8,
      @Nullable class_1058 param9,
      int param10,
      @Nullable class_11792 param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 003: ldc2_w 53724363443158
      // 006: lxor
      // 007: lstore 12
      // 009: ldc2_w -6592776090248237912
      // 00c: lload 12
      // 00e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 14
      // 015: aload 0
      // 016: iload 7
      // 018: istore 0
      // 019: astore 7
      // 01b: aload 7
      // 01d: ldc2_w -6588143285602153761
      // 020: lload 12
      // 022: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 14
      // 029: ifnull 0b2
      // 02c: ifeq 07e
      // 02f: goto 03d
      // 032: ldc2_w -6590580351114976285
      // 035: lload 12
      // 037: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 1
      // 03e: aload 2
      // 03f: aload 3
      // 040: aload 4
      // 042: aload 7
      // 044: aload 5
      // 046: ldc2_w -6591256443777210210
      // 049: lload 12
      // 04b: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: iload 6
      // 052: iload 0
      // 053: aload 7
      // 055: ldc2_w -6591781748223207934
      // 058: lload 12
      // 05a: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 9
      // 061: bipush 5
      // 062: bipush 3
      // 063: ishr
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: aconst_null
      // 068: ldc2_w -6591886313834930994
      // 06b: lload 12
      // 06d: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: return
      // 073: ldc2_w -6590580351114976285
      // 076: lload 12
      // 078: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: aload 1
      // 07f: aload 2
      // 080: aload 3
      // 081: aload 4
      // 083: aload 7
      // 085: aload 5
      // 087: ldc2_w -6588098769805735454
      // 08a: lload 12
      // 08c: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: iload 6
      // 093: iload 0
      // 094: iload 8
      // 096: aload 9
      // 098: iload 10
      // 09a: aload 11
      // 09c: ldc2_w -6591886313834930994
      // 09f: lload 12
      // 0a1: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 7
      // 0a8: ldc2_w -6588887719404745931
      // 0ab: lload 12
      // 0ad: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: aload 14
      // 0b4: ifnull 0f7
      // 0b7: ifeq 122
      // 0ba: goto 0c8
      // 0bd: ldc2_w -6590580351114976285
      // 0c0: lload 12
      // 0c2: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 7
      // 0ca: aload 14
      // 0cc: ifnull 0fb
      // 0cf: goto 0dd
      // 0d2: ldc2_w -6590580351114976285
      // 0d5: lload 12
      // 0d7: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 5
      // 0df: ldc2_w -6589058937719820800
      // 0e2: lload 12
      // 0e4: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: goto 0f7
      // 0ec: ldc2_w -6590580351114976285
      // 0ef: lload 12
      // 0f1: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: ifne 122
      // 0fa: aload 1
      // 0fb: aload 2
      // 0fc: aload 3
      // 0fd: aload 4
      // 0ff: ldc2_w -6591304949011550912
      // 102: lload 12
      // 104: invokedynamic M (JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: iload 6
      // 10b: iload 0
      // 10c: bipush -1
      // 10d: bipush 1
      // 10e: dup
      // 10f: pop2
      // 110: bipush 5
      // 111: bipush 3
      // 112: ishr
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: aconst_null
      // 117: dup_x1
      // 118: ldc2_w -6591886313834930994
      // 11b: lload 12
      // 11d: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: return
   }

   public void method_73484(
      class_4587 param1, class_1921 param2, class_1087 param3, float param4, float param5, float param6, int param7, int param8, int param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 1509326959212
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w 6718227773479736594
      // 0c: lload 10
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: iload 9
      // 18: istore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: ldc2_w 6718385335150285722
      // 20: lload 10
      // 22: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 12
      // 29: ifnull 57
      // 2c: ifnull 6f
      // 2f: goto 3d
      // 32: ldc2_w 6715922116201650777
      // 35: lload 10
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 9
      // 3f: ldc2_w 6718385335150285722
      // 42: lload 10
      // 44: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 6715922116201650777
      // 4f: lload 10
      // 51: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: aload 2
      // 59: aload 3
      // 5a: fload 4
      // 5c: fload 5
      // 5e: fload 6
      // 60: iload 7
      // 62: iload 8
      // 64: iload 0
      // 65: ldc2_w 6716166044961483206
      // 68: lload 10
      // 6a: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFIIIJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: return
   }

   public void method_73485(class_4587 param1, class_11791 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 37152657242275
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 1726233279673540573
      // 0b: lload 3
      // 0c: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: ldc2_w 1725827848441813333
      // 1b: lload 3
      // 1c: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 5
      // 23: ifnull 4d
      // 26: ifnull 58
      // 29: goto 36
      // 2c: ldc2_w 1728431180013490326
      // 2f: lload 3
      // 30: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 2
      // 37: ldc2_w 1725827848441813333
      // 3a: lload 3
      // 3b: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w 1728431180013490326
      // 46: lload 3
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: aload 0
      // 4f: ldc2_w 1729350719715524962
      // 52: lload 3
      // 53: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
   }

   public void method_74315(class_11947 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 49073157701711
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1217980233065699535
      // 0b: lload 2
      // 0c: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1216163063232454215
      // 1b: lload 2
      // 1c: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnull 4d
      // 26: ifnull 57
      // 29: goto 36
      // 2c: ldc2_w -1220314507039725446
      // 2f: lload 2
      // 30: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: ldc2_w -1216163063232454215
      // 3a: lload 2
      // 3b: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w -1220314507039725446
      // 46: lload 2
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w -1216191562829571205
      // 51: lload 2
      // 52: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: return
   }

   public class_11785 method_73529(int var1) {
      long var2 = a ^ 21660924989664L;
      return new C_36600A(this, b<"ô">(b<"y">(this, -4634083955643289322L, var2), var1, -4633738325476739486L, var2));
   }

   public void method_73488(class_4587 param1, class_10017 param2, Quaternionf param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 65179819777951
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -1096403823791376159
      // 0c: lload 4
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w -1094579470620737943
      // 1d: lload 4
      // 1f: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 6
      // 26: ifnull 53
      // 29: ifnull 60
      // 2c: goto 3a
      // 2f: ldc2_w -1098731465261762646
      // 32: lload 4
      // 34: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: ldc2_w -1094579470620737943
      // 3e: lload 4
      // 40: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 53
      // 48: ldc2_w -1098731465261762646
      // 4b: lload 4
      // 4d: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: aload 2
      // 55: aload 0
      // 56: ldc2_w -1096834822745013867
      // 59: lload 4
      // 5b: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: return
   }

   public void method_73483(class_4587 param1, class_1921 param2, class_11660 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 83554918062304
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 4014882316630114206
      // 0c: lload 4
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w 4012766077531715862
      // 1d: lload 4
      // 1f: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 6
      // 26: ifnull 53
      // 29: ifnull 9f
      // 2c: goto 3a
      // 2f: ldc2_w 4017198997477519573
      // 32: lload 4
      // 34: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: ldc2_w 4012766077531715862
      // 3e: lload 4
      // 40: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 53
      // 48: ldc2_w 4017198997477519573
      // 4b: lload 4
      // 4d: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: aload 3
      // 55: aload 6
      // 57: ifnull 84
      // 5a: ldc2_w 4009415007461939689
      // 5d: lload 4
      // 5f: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: ifeq 93
      // 67: goto 75
      // 6a: ldc2_w 4017198997477519573
      // 6d: lload 4
      // 6f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 3
      // 76: goto 84
      // 79: ldc2_w 4017198997477519573
      // 7c: lload 4
      // 7e: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 2
      // 85: ldc2_w 4013089954900687784
      // 88: lload 4
      // 8a: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: aload 0
      // 90: goto 95
      // 93: aload 2
      // 94: aload 0
      // 95: ldc2_w 4013681462120983454
      // 98: lload 4
      // 9a: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: return
   }

   private void Ҵ(
      class_11785 param1,
      class_4587 param2,
      class_811 param3,
      int param4,
      int param5,
      int param6,
      int[] param7,
      List<class_777> param8,
      class_1921 param9,
      class_10445 param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 003: ldc2_w 122599754976469
      // 006: lxor
      // 007: lstore 11
      // 009: ldc2_w -6664590435772421205
      // 00c: lload 11
      // 00e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 13
      // 015: aload 0
      // 016: aload 9
      // 018: astore 0
      // 019: astore 9
      // 01b: aload 9
      // 01d: aload 13
      // 01f: ifnull 088
      // 022: ldc2_w -6660426057548689956
      // 025: lload 11
      // 027: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ifeq 087
      // 02f: goto 03d
      // 032: ldc2_w -6662282580376787744
      // 035: lload 11
      // 037: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 1
      // 03e: aload 2
      // 03f: aload 3
      // 040: iload 4
      // 042: iload 5
      // 044: bipush 2
      // 045: bipush 5
      // 046: iand
      // 047: bipush 1
      // 048: dup
      // 049: pop2
      // 04a: aload 9
      // 04c: aload 7
      // 04e: ldc2_w -6662109343454599806
      // 051: lload 11
      // 053: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)[I bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 8
      // 05a: aload 9
      // 05c: aload 0
      // 05d: ldc2_w -6664069109486538851
      // 060: lload 11
      // 062: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w -6660953070729913135
      // 06a: lload 11
      // 06c: invokedynamic M (JJ)Lnet/minecraft/class_10444$class_10445; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: ldc2_w -6662449798168206632
      // 074: lload 11
      // 076: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: return
      // 07c: ldc2_w -6662282580376787744
      // 07f: lload 11
      // 081: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 1
      // 088: aload 2
      // 089: aload 3
      // 08a: iload 4
      // 08c: iload 5
      // 08e: iload 6
      // 090: aload 7
      // 092: aload 8
      // 094: aload 9
      // 096: aload 0
      // 097: ldc2_w -6660542035947450655
      // 09a: lload 11
      // 09c: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w -6660953070729913135
      // 0a4: lload 11
      // 0a6: invokedynamic M (JJ)Lnet/minecraft/class_10444$class_10445; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w -6662449798168206632
      // 0ae: lload 11
      // 0b0: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: aload 10
      // 0b7: ldc2_w -6660953070729913135
      // 0ba: lload 11
      // 0bc: invokedynamic M (JJ)Lnet/minecraft/class_10444$class_10445; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: if_acmpne 0f4
      // 0c4: aload 9
      // 0c6: ldc2_w -6661722308715787210
      // 0c9: lload 11
      // 0cb: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 13
      // 0d2: ifnull 122
      // 0d5: goto 0e3
      // 0d8: ldc2_w -6662282580376787744
      // 0db: lload 11
      // 0dd: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ifeq 154
      // 0e6: goto 0f4
      // 0e9: ldc2_w -6662282580376787744
      // 0ec: lload 11
      // 0ee: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: aload 9
      // 0f6: aload 13
      // 0f8: ifnull 126
      // 0fb: goto 109
      // 0fe: ldc2_w -6662282580376787744
      // 101: lload 11
      // 103: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: aload 0
      // 10a: ldc2_w -6661480729192830717
      // 10d: lload 11
      // 10f: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: goto 122
      // 117: ldc2_w -6662282580376787744
      // 11a: lload 11
      // 11c: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: ifne 154
      // 125: aload 1
      // 126: aload 2
      // 127: aload 3
      // 128: iload 4
      // 12a: iload 5
      // 12c: bipush 3
      // 12d: bipush 4
      // 12e: iand
      // 12f: bipush 1
      // 130: dup
      // 131: pop2
      // 132: aload 7
      // 134: aload 8
      // 136: ldc2_w -6663739417021814205
      // 139: lload 11
      // 13b: invokedynamic M (JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w -6660953070729913135
      // 143: lload 11
      // 145: invokedynamic M (JJ)Lnet/minecraft/class_10444$class_10445; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc2_w -6662449798168206632
      // 14d: lload 11
      // 14f: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: return
   }

   private int[] Z(int[] param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 88594133538627
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 4041032185142194237
      // 0f: lload 2
      // 10: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: invokevirtual [I.clone ()Ljava/lang/Object;
      // 19: checkcast [I
      // 1c: astore 0
      // 1d: astore 4
      // 1f: bipush 3
      // 20: bipush 3
      // 21: ixor
      // 22: bipush 1
      // 23: dup
      // 24: pop2
      // 25: dup
      // 26: istore 5
      // 28: aload 0
      // 29: arraylength
      // 2a: if_icmpge 5f
      // 2d: aload 0
      // 2e: aload 4
      // 30: ifnull 60
      // 33: goto 40
      // 36: ldc2_w 4043368631698849654
      // 39: lload 2
      // 3a: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: iload 5
      // 42: aload 1
      // 43: ldc2_w 4039774098132437655
      // 46: lload 2
      // 47: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: iinc 5 1
      // 4f: iastore
      // 50: iload 5
      // 52: goto 28
      // 55: ldc2_w 4043368631698849654
      // 58: lload 2
      // 59: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: areturn
   }

   public void method_73482(
      class_4587 param1, @Nullable class_243 param2, int param3, class_2561 param4, boolean param5, int param6, double param7, class_12075 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 109749282549998
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -2325667070122272880
      // 0c: lload 10
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: astore 13
      // 18: aload 13
      // 1a: ldc2_w -2324388117769481960
      // 1d: lload 10
      // 1f: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ifnull e1
      // 27: new org/spongepowered/asm/mixin/injection/callback/CallbackInfo
      // 2a: dup
      // 2b: ldc_w ""
      // 2e: bipush 5
      // 2f: bipush 2
      // 30: ishr
      // 31: dup
      // 32: dup
      // 33: pop2
      // 34: invokespecial org/spongepowered/asm/mixin/injection/callback/CallbackInfo.<init> (Ljava/lang/String;Z)V
      // 37: astore 0
      // 38: ldc2_w -2327881361057716208
      // 3b: lload 10
      // 3d: invokedynamic Ô (JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 4
      // 44: aload 1
      // 45: aload 13
      // 47: ldc2_w -2324388117769481960
      // 4a: lload 10
      // 4c: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: iload 6
      // 53: aload 0
      // 54: bipush -1
      // 55: bipush 1
      // 56: dup
      // 57: pop2
      // 58: ldc2_w -2324761848412338034
      // 5b: lload 10
      // 5d: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: astore 4
      // 64: aload 12
      // 66: ifnull b4
      // 69: aload 0
      // 6a: ldc2_w -2327774926812784000
      // 6d: lload 10
      // 6f: invokedynamic ô (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: ifeq 91
      // 77: goto 85
      // 7a: ldc2_w -2327836425975359269
      // 7d: lload 10
      // 7f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: return
      // 86: ldc2_w -2327836425975359269
      // 89: lload 10
      // 8b: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 13
      // 93: ldc2_w -2324388117769481960
      // 96: lload 10
      // 98: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d: aload 1
      // 9e: aload 2
      // 9f: iload 3
      // a0: aload 4
      // a2: iload 5
      // a4: iload 6
      // a6: dload 7
      // a8: aload 9
      // aa: ldc2_w -2329867548492028535
      // ad: lload 10
      // af: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;ZIDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: ldc2_w -2327881361057716208
      // b7: lload 10
      // b9: invokedynamic Ô (JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: aload 4
      // c0: aload 1
      // c1: aload 13
      // c3: ldc2_w -2324388117769481960
      // c6: lload 10
      // c8: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: iload 6
      // cf: aload 0
      // d0: bipush 5
      // d1: bipush 2
      // d2: ishr
      // d3: dup
      // d4: dup
      // d5: pop2
      // d6: ldc2_w -2324761848412338034
      // d9: lload 10
      // db: invokedynamic Ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: pop
      // e1: return
   }

   private class_1921 Ƹ(class_1921 var1) {
      long var2 = a ^ 140410787858994L;
      return b<"ô">(this, var1, -1912322859591415802L, var2);
   }

   private boolean ͻ(class_1921 var1) {
      long var2 = a ^ 19937773676570L;
      return b<"ô">(
         b<"ô">(b<"ô">(var1, 522433068781921876L, var2), b<"M">(526068511652620651L, var2), 524587593611073387L, var2),
         b<"Ô">(a<"i">(6263, 5974702930612593150L ^ var2), 525095528574703308L, var2),
         525850145428905071L,
         var2
      );
   }

   private void ǹ(
      class_11785 param1,
      class_630 param2,
      class_4587 param3,
      class_1921 param4,
      int param5,
      int param6,
      @Nullable class_1058 param7,
      boolean param8,
      boolean param9,
      int param10,
      @Nullable class_11792 param11,
      int param12
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 003: ldc2_w 22373035653695
      // 006: lxor
      // 007: lstore 13
      // 009: ldc2_w 6154421327443680577
      // 00c: lload 13
      // 00e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 15
      // 015: aload 0
      // 016: iload 8
      // 018: istore 0
      // 019: astore 8
      // 01b: aload 8
      // 01d: ldc2_w 6159536791813749558
      // 020: lload 13
      // 022: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 15
      // 029: ifnull 0b2
      // 02c: ifeq 082
      // 02f: goto 03d
      // 032: ldc2_w 6152104640420876810
      // 035: lload 13
      // 037: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 1
      // 03e: aload 2
      // 03f: aload 3
      // 040: aload 8
      // 042: aload 4
      // 044: ldc2_w 6155861770287798647
      // 047: lload 13
      // 049: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: iload 5
      // 050: iload 6
      // 052: aload 7
      // 054: iload 0
      // 055: bipush 1
      // 056: dup
      // 057: pop2
      // 058: aload 8
      // 05a: ldc2_w 6155415639026460651
      // 05d: lload 13
      // 05f: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aconst_null
      // 065: bipush 3
      // 066: bipush 4
      // 067: iand
      // 068: dup_x2
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: ldc2_w 6152752792767140594
      // 06f: lload 13
      // 071: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: return
      // 077: ldc2_w 6152104640420876810
      // 07a: lload 13
      // 07c: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: aload 1
      // 083: aload 2
      // 084: aload 3
      // 085: aload 8
      // 087: aload 4
      // 089: ldc2_w 6159652805805373451
      // 08c: lload 13
      // 08e: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: iload 5
      // 095: iload 6
      // 097: aload 7
      // 099: iload 0
      // 09a: bipush 3
      // 09b: bipush 4
      // 09c: iand
      // 09d: bipush 1
      // 09e: dup
      // 09f: pop2
      // 0a0: iload 10
      // 0a2: aload 11
      // 0a4: iload 12
      // 0a6: ldc2_w 6152752792767140594
      // 0a9: lload 13
      // 0ab: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: iload 9
      // 0b2: aload 15
      // 0b4: ifnull 127
      // 0b7: ifne 0f8
      // 0ba: goto 0c8
      // 0bd: ldc2_w 6152104640420876810
      // 0c0: lload 13
      // 0c2: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 8
      // 0ca: ldc2_w 6153804964779834076
      // 0cd: lload 13
      // 0cf: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: aload 15
      // 0d6: ifnull 127
      // 0d9: goto 0e7
      // 0dc: ldc2_w 6152104640420876810
      // 0df: lload 13
      // 0e1: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: ifeq 156
      // 0ea: goto 0f8
      // 0ed: ldc2_w 6152104640420876810
      // 0f0: lload 13
      // 0f2: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 8
      // 0fa: aload 15
      // 0fc: ifnull 12b
      // 0ff: goto 10d
      // 102: ldc2_w 6152104640420876810
      // 105: lload 13
      // 107: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 4
      // 10f: ldc2_w 6154117540044218345
      // 112: lload 13
      // 114: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: goto 127
      // 11c: ldc2_w 6152104640420876810
      // 11f: lload 13
      // 121: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: ifne 156
      // 12a: aload 1
      // 12b: aload 2
      // 12c: aload 3
      // 12d: ldc2_w 6156385058470665385
      // 130: lload 13
      // 132: invokedynamic M (JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: iload 5
      // 139: iload 6
      // 13b: iload 0
      // 13c: bipush 1
      // 13d: dup
      // 13e: pop2
      // 13f: bipush -1
      // 140: bipush 1
      // 141: dup
      // 142: pop2
      // 143: aconst_null
      // 144: dup_x2
      // 145: bipush 5
      // 146: bipush 3
      // 147: ishr
      // 148: dup_x2
      // 149: bipush 1
      // 14a: dup
      // 14b: pop2
      // 14c: ldc2_w 6152752792767140594
      // 14f: lload 13
      // 151: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: return
   }

   public C_A9D0D1(class_11659 var1, boolean var2, int var3, boolean var4) {
      this.ľ = var1;
      this.Љ = var2;
      this.Ζ = var3;
      this.Ĕ = var4;
   }

   public void method_73479(class_4587 param1, float param2, List<class_11680> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 7260330946239
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -9085740300789642815
      // 0c: lload 4
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w -9083909875112325303
      // 1d: lload 4
      // 1f: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 6
      // 26: ifnull 53
      // 29: ifnull 60
      // 2c: goto 3a
      // 2f: ldc2_w -9088061394079431030
      // 32: lload 4
      // 34: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: ldc2_w -9083909875112325303
      // 3e: lload 4
      // 40: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 53
      // 48: ldc2_w -9088061394079431030
      // 4b: lload 4
      // 4d: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: fload 2
      // 55: aload 0
      // 56: ldc2_w -9087891465722460081
      // 59: lload 4
      // 5b: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: return
   }

   private class_1921 Đ(class_1921 var1) {
      long var2 = a ^ 68564149310766L;
      class_12247 var4 = b<"ô">((IMixinRenderType)var1, 8825704633643683365L, var2);
      b<"ô">(
         b<"M">(8824957104254012994L, var2), a<"i">(14525, 3175281005849705475L ^ var2) + b<"Ô">(var1, 8822799282098923641L, var2), 8824009485512362189L, var2
      );
      b<"ô">(
         b<"M">(8824957104254012994L, var2),
         a<"i">(6333, 5513113148980157442L ^ var2) + b<"Ô">(b<"y">(var4, 8826901135525578769L, var2), 8822799282098923641L, var2),
         8824009485512362189L,
         var2
      );
      return (class_1921)b<"ô">(
         b<"y">(this, 8824883286475877373L, var2),
         var1,
         (Function<class_1921, class_1921>)var0 -> {
            long var1x = a ^ 92674824676645L;
            return (class_1921)b<"ô">(
               b<"ô">(
                  b<"ô">(
                     b<"ô">(
                        b<"ô">(
                           b<"ô">(
                              b<"y">(b<"ô">((IMixinRenderType)var0, -3859486436464296402L, var1x), -3858430657491617766L, var1x), -3856184379698213008L, var1x
                           ),
                           -3855390942705983370L,
                           var1x
                        ),
                        -3857246374265317120L,
                        var1x
                     ),
                     class_12338::comp_5228,
                     -3858774402048070096L,
                     var1x
                  ),
                  (Function<class_2960, class_1921>)var0x -> {
                     long var1xx = a ^ 18855113838818L;
                     return b<"Ô">(
                        b<"Ô">(a<"i">(7047, 3308335689821199090L ^ var1xx), 4586519618852152990L, var1xx),
                        b<"ô">(
                           b<"ô">(
                              b<"ô">(
                                 b<"ô">(
                                    b<"ô">(
                                       b<"Ô">(b<"M">(4593518552199327154L, var1xx), 4592029102334972302L, var1xx),
                                       b<"Ô">(a<"i">(27572, 6353931283579562692L ^ var1xx), 4589590911199047220L, var1xx),
                                       var0x,
                                       4592291121601702571L,
                                       var1xx
                                    ),
                                    4590277063036847578L,
                                    var1xx
                                 ),
                                 4591238879112700772L,
                                 var1xx
                              ),
                              4592868289989573777L,
                              var1xx
                           ),
                           4592739808862579144L,
                           var1xx
                        ),
                        4591541281803306715L,
                        var1xx
                     );
                  },
                  -3858774402048070096L,
                  var1x
               ),
               var0,
               -3856976334152825405L,
               var1x
            );
         },
         8823280033380738418L,
         var2
      );
   }

   public <S> void method_73490(
      class_3879<? super S> param1,
      S param2,
      class_4587 param3,
      class_1921 param4,
      int param5,
      int param6,
      int param7,
      @Nullable class_1058 param8,
      int param9,
      @Nullable class_11792 param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 40400533360355
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w 7040486801613089181
      // 0c: lload 11
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: aload 10
      // 18: astore 0
      // 19: astore 10
      // 1b: aload 10
      // 1d: aload 13
      // 1f: ifnull 4d
      // 22: ldc2_w 7040069860353027861
      // 25: lload 11
      // 27: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnull 72
      // 2f: goto 3d
      // 32: ldc2_w 7042673740759869142
      // 35: lload 11
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 10
      // 3f: goto 4d
      // 42: ldc2_w 7042673740759869142
      // 45: lload 11
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: dup
      // 4e: ldc2_w 7040069860353027861
      // 51: lload 11
      // 53: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: aload 2
      // 5a: aload 3
      // 5b: aload 4
      // 5d: iload 5
      // 5f: iload 6
      // 61: iload 7
      // 63: aload 8
      // 65: iload 9
      // 67: aload 0
      // 68: ldc2_w 7039530986787122875
      // 6b: lload 11
      // 6d: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: return
   }

   public void method_73486(class_4587 param1, class_10018 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 59367899610042
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -3103608851474621244
      // 0b: lload 3
      // 0c: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: ldc2_w -3104585996538799540
      // 1b: lload 3
      // 1c: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 5
      // 23: ifnull 4d
      // 26: ifnull 58
      // 29: goto 36
      // 2c: ldc2_w -3105923309140241521
      // 2f: lload 3
      // 30: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 2
      // 37: ldc2_w -3104585996538799540
      // 3a: lload 3
      // 3b: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w -3105923309140241521
      // 46: lload 3
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: aload 0
      // 4f: ldc2_w -3103684634559361301
      // 52: lload 3
      // 53: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
   }

   public void method_73478(
      class_4587 param1, float param2, float param3, class_5481 param4, boolean param5, class_6415 param6, int param7, int param8, int param9, int param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 138189463560825
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w -3661835097131531001
      // 0c: lload 11
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: iload 10
      // 18: istore 0
      // 19: astore 10
      // 1b: aload 10
      // 1d: ldc2_w -3663393333522922609
      // 20: lload 11
      // 22: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 13
      // 29: ifnull 57
      // 2c: ifnull 71
      // 2f: goto 3d
      // 32: ldc2_w -3664026408857564596
      // 35: lload 11
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 10
      // 3f: ldc2_w -3663393333522922609
      // 42: lload 11
      // 44: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w -3664026408857564596
      // 4f: lload 11
      // 51: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: fload 2
      // 59: fload 3
      // 5a: aload 4
      // 5c: iload 5
      // 5e: aload 6
      // 60: iload 7
      // 62: iload 8
      // 64: iload 9
      // 66: iload 0
      // 67: ldc2_w -3662699587742840758
      // 6a: lload 11
      // 6c: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;ZLjava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: return
   }

   public void method_73480(
      class_4587 param1, class_811 param2, int param3, int param4, int param5, int[] param6, List<class_777> param7, class_1921 param8, class_10445 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_A9D0D1.a J
      // 03: ldc2_w 80732947182784
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -7235111267098520642
      // 0c: lload 10
      // 0e: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: aload 9
      // 18: astore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: aload 12
      // 1f: ifnull 4d
      // 22: ldc2_w -7237223099038083786
      // 25: lload 10
      // 27: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ifnull 70
      // 2f: goto 3d
      // 32: ldc2_w -7232790177836081931
      // 35: lload 10
      // 37: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 9
      // 3f: goto 4d
      // 42: ldc2_w -7232790177836081931
      // 45: lload 10
      // 47: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: dup
      // 4e: ldc2_w -7237223099038083786
      // 51: lload 10
      // 53: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_11659; bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 1
      // 59: aload 2
      // 5a: iload 3
      // 5b: iload 4
      // 5d: iload 5
      // 5f: aload 6
      // 61: aload 7
      // 63: aload 8
      // 65: aload 0
      // 66: ldc2_w -7234236149679266822
      // 69: lload 10
      // 6b: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_A9D0D1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: return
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16090;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_A9D0D1", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_A9D0D1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 36;
               case 1 -> 49;
               case 2 -> 34;
               case 3 -> 19;
               case 4 -> 58;
               case 5 -> 4;
               case 6 -> 45;
               case 7 -> 29;
               case 8 -> 21;
               case 9 -> 10;
               case 10 -> 15;
               case 11 -> 54;
               case 12 -> 2;
               case 13 -> 16;
               case 14 -> 57;
               case 15 -> 42;
               case 16 -> 48;
               case 17 -> 50;
               case 18 -> 6;
               case 19 -> 40;
               case 20 -> 24;
               case 21 -> 41;
               case 22 -> 0;
               case 23 -> 63;
               case 24 -> 1;
               case 25 -> 5;
               case 26 -> 38;
               case 27 -> 51;
               case 28 -> 23;
               case 29 -> 27;
               case 30 -> 26;
               case 31 -> 52;
               case 32 -> 25;
               case 33 -> 44;
               case 34 -> 62;
               case 35 -> 35;
               case 36 -> 8;
               case 37 -> 13;
               case 38 -> 28;
               case 39 -> 32;
               case 40 -> 46;
               case 41 -> 33;
               case 42 -> 18;
               case 43 -> 17;
               case 44 -> 11;
               case 45 -> 60;
               case 46 -> 22;
               case 47 -> 20;
               case 48 -> 47;
               case 49 -> 56;
               case 50 -> 14;
               case 51 -> 59;
               case 52 -> 30;
               case 53 -> 61;
               case 54 -> 37;
               case 55 -> 3;
               case 56 -> 31;
               case 57 -> 39;
               case 58 -> 12;
               case 59 -> 53;
               case 60 -> 7;
               case 61 -> 9;
               case 62 -> 55;
               default -> 43;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u000b(u\";\u001b\u00172w~!\u000f\u00071<o%\u0007\u00014f\" \u0003\u00146<~,\u0000\u0000?`\"Ƴ";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = "#\u00150Zy\u0000#\u0015'\u0006u\u000f9^'\u0018u\u001a>/uM&X";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "\u0012\r\u0000PN1\u000e\u0017\u0002\fT%\u001e\u0014I\u001dP-\u0018\u0011\u0013PU)\r\u0013I\fY*\u0019\u001a\u0015Pĕ";
      e[5] = "Qo5vY.Z`$9$6Ig-p";
      e[6] = "~Eiqt\u0018~E~-x\u0017d\u000e~3x\u0002c\u007f,n.I%";
      e[7] = "\u0015}O\u0011\u000b!\u0015}XM\u0007.\u000f6XS\u0007;\bG\b\u0007Qq";
      e[8] = "k;\u0013\u001bX3`4\u0002T9=k?\u0006\u000e";
      e[9] = "Qa\u0014%)\u0010Qa\u0003y%\u001fK*\u0003g%\nL[T>|N";
      e[10] = "1\u001d$\u0014]/1\u001d3HQ +V3VQ5,'a\n\u0005~";
      e[11] = "\u001e_\"o)\\\u001e_53%S\u0004\u00145-%F\u0003egpr\rC\u001e5-%F\u0003egps\fB";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "\u000e\u001cCE k\u000e\u001cT\u0019,d\u0014WT\u0007,q\u0013&\u0006^|";
      e[14] = ")r.\u0001UX)r9]YW399CYB4Hb\u001e\t";
      e[15] = ".\u0004";
      e[16] = "\u001aYBgVl\u0004QX(4p\u0003L";
      e[17] = "u\u000f\"\u001aj\ru\u000f5Ff\u0002oD5Xf\u0017h5g\u00043P/N5Xf\u0017h5g\u00043P.";
      e[18] = "5Q";
      e[19] = "\u0017z";
      e[20] = "\u0010wX `\u0007\u000e\u007fBo\u0002\u001d\u0019wB$";
      e[21] = "@\u0004\f6;z\\\u001e\u000ej!nL\u001dE{&}JX\bw$bN\u0018\u000f6,wL\u0013\u001bl `A\u0005E\\ |_\u0017\u001f{!JW\u0015\u000eh=f@\u0018";
      e[22] = "$\u001f/i2C/\u0010>&_G/\f\nmmZ+\u0010:m";
      e[23] = "(l]V<\"(lJ\n0-2'J\u0014085V\u0018Ig~\u007f";
      e[24] = "b]\u0005\u0015F\tb]\u0012IJ\u0006x\u0016\u0012WJ\u0013\u007fg@\u000b\u001bQ;";
      e[25] = "\u0017}z*M$\u0015c3UR*\fjojN$\u0016i";
      e[26] = float.class;
      f[26] = "java/lang/Float";
      e[27] = "b\u0005\u0017p\u001dVb\u0005\u0000,\u0011YxN\u00002\u0011L\u007f?QhH\u000f";
      e[28] = "U w-YtU `qU{Ok`oUnH\u001a21\u0006)\fa`oUnH\u001a21\u0006)\u0003";
      e[29] = "\n]H\u0006\\\u0012\n]_ZP\u001d\u0010\u0016_DP\b\u0017g\u000e\u0011\u0007K";
      e[30] = "#\bmQn~?\u0012o\rtj/\u0011$\u001cpb)\u0014~Q}{%T\u007f\u000bug?TC\u000byf\u0019\u000ec\u0013o";
      e[31] = "D,w~2YD,`\">V^g`<>CY\u00162bm\u0005\u001a";
      e[32] = "'8&\u0011\u0006\u0018;\"$M\u001c\f+!o\\\u0018\u0004-$5\u0011\u001d\u00008&oM\u0011\u0003,/3\u0011$\u00048/-V\u001a\b\u0005+/^\u0013\b:";
      e[33] = "#|}BG9*r~\u000b\u00044,rj\t\u00192ncy\u001cO:)}uBx3.wu\u001ez?0v|\u0005D3";
      e[34] = "!\f[\u0006|\u0019!\fLZp\u0016;GLDp\u0003<6\u001e\u001a#Dx";
      e[35] = "}J!\u0006Ao}J6ZM`g\u00016DMu`pl\u0019\u0014";
      e[36] = "zV\u000e\u00119azV\u0019M5n`\u001d\u0019S5{glO\u000bl9";
      e[37] = "\u0010U\u0014'\u00166\u0010U\u0003{\u001a9\n\u001e\u0003e\u001a,\roS;L{\u001d\\\u0001z\b\u0000H\u0004Q<";
      e[38] = "3\u0003(-:73\u0003?q68)H?o6-.9j0g";
      e[39] = "oH\u000f*[\u0011q@\u0015e8\u0005u";
      e[40] = "wV0F\u001f&i^*\tW&sT2N^=3q3IR'tX(";
      e[41] = "\b\u000f3h\u0013\\\r@\u0015{T[\u0016=1{XT\u000f";
      e[42] = "=D\ns+36K\u001b<V&$Q\u0019\u007f";
      e[43] = "<HwhqY Ru4kM0Q>%oE6Tdhb\\:\u0014q%`I I\u007f4p\u0002!_~\"f^}s]/{E=hu(gI!ni6f";
      e[44] = "L9soL\fL9d3@\u0003Vrd-@\u0016Q\u00036p\u0016\\\u0013";
      e[45] = "f]fGJwf]q\u001bFx|\u0016q\u0005Fm{g#Y\u0017/?\u001cq\u0005Fm{g#Y\u0017/0";
      e[46] = "\u0010\u001bH_\u0002v\u0010\u001b_\u0003\u000ey\nP_\u001d\u000el\r!\r@Y*GZ_\u001d\u000el\r!\r@Y)N";
      e[47] = "\n3Q\u0013\u007fN\u0014;K\\\"O\u00127F\u001f\u007fh\u0014 B\u0013<";
      e[48] = "2\b\u001e%\u001c},\u0000\u0004j}x,\u0000\u0007*Sd";
      e[49] = "V\t\f1CNH\u0001\u0016~.TP\u0004\u001f3\u0019RS\u0006";
      e[50] = "N\u0006\u0000/>uN\u0006\u0017s2zTM\u0017m2oS<F5`";
      e[51] = ";'pd\bH;'g8\u0004G!lg&\u0004R&\u001d6\u007fS\u0010";
      e[52] = double.class;
      f[52] = "java/lang/Double";
      e[53] = "@\f~\u007fv\u0016@\fi#z\u0019ZGi=z\f]6;c+H\u001b";
      e[54] = "^UPj\u0013\t^IP!\u0010\u0016FBE!\u0004WPTZj\r\u0010INYj\t\u0017[BT0\t\u0016_\tT%\f\u0015SFT/N:PK[&\u0001\u001aZnY\"\u000f";
      e[55] = "V+*S1nJ1(\u000f+zZ2c\u0010*cP7c0*cP7\u0005\u0018/k\\+";
      e[56] = "\u00154I|s\u0004\u00154^ \u007f\u000b\u000f\u007f^>\u007f\u001e\b\u000e\f`'Z";
      e[57] = "X7\\FO3X7K\u001aC<B|K\u0004C)E\r\u0019X\u001am";
      e[58] = "GA";
      e[59] = "\u0014\"I5\u0010W\u0014\"^i\u001cX\u000ei^w\u001cM\t\u0018\f*K\u000bCc^w\u001cM\t\u0018\f*D\nM";
      e[60] = "mC$u\u0013:9\u0014?\u0018Ы\u0000eHyiK\u007f3\u0016\"{";
      e[61] = "\u001du>'qWI\"%JŐm\u00150b+.\f\u001d%.7HTSq=,)\\F=!J";
      e[62] = "nt+wMMt5>$\"\u000b\np42CNp%-4H'135*K]d*3!\"";
      e[63] = "\u00018Ni7k\u0007o\u001eo^c\u0003)Gj2QQn\u001b=d\u0006P1^v,v\u0001:\u0019|^t^6Cbb?\t)\u001b\rd=\u00145K4\"\u007f\u000f)'\u007f'>\u0016k^j=t\rU\u001e<aw\u000f*Hb:eno\u001cw>jW)^l\"\u0006WmL4'~\u0013']6/\u0006WmVs7lQ/[u=\u0006^4\u0016w5\u007f\u0017;Nt^";
      e[64] = "\fj\t/R\u0000\u000ft\u0015n<\u0007\rn\u0002/X\u0019w4\u001c*]\u0016\ra\u0005,V\u007fGnU)W\u0006\u000ea\r*<";
      e[65] = "O4\u0013@7xVq\u0013BXvI!O\u0014\u000f$\u0013t\u001bGX{Q5F\u0005b{Sq[";
      e[66] = "\u001dEp\u001a\u0005\u000e\fP E;\u0004\u0010Ur\u0014^\u007f\u0013L}BF\u0019\bKe\u0010;";
      e[67] = ";qs\u0003\u001b0o&hnǓ\n6*n_@op6.U\"su%r\u0014A4u&`n\u001cns0c\u001eMe4:\u0011W]4k-p_HxwK+UXjfrm\u0017Cv\nq*\u0014Bf37h\u000f^\n5{x\u0001\u0012n1:q\u0013\"3;t`\u000f]ee/rn\u001b;5:p\u0011Men(\u0011T\u0019pj'(\u0012[kvK.\u0010P{dt`\u0010\u0018{\nq*\u0014Bf37h\u000f^\n:* \u0014Iss%x\u0017\"";
      e[68] = "/\nt\u0014N\n'\u001f8\b(\u0017q.6\u000fI\ryuq\rQ\n\u007f\u000f$\u0014W\u0001\u0016";
      e[69] = "7I?Y\"%?\\sED!cJa_(\u00131\u000b0\u0004|D5NxY->`W~RD\"r\u000emV :sGe8};0WgYu.|K\u0001";
      e[70] = "\u0004oWv\u0003\u0001P8L\u001b҆;\t4J*X^O(\n :\u0005Q,NiJTZkD\u001b\u000bJ\fhG~EA\r85!\u0001AU9\fgCZIU\u000f @[YlIb[G5o\u000eaZW\f)LzF;\fi^%UUZ1S~F;_jI{\u000b\u0001L1Vp:\u0002JkT}[\n_'H\u001bPKW?Z&TGXi5+[\nO>LbTRLU";
      e[71] = "\u0013i\u007fk\u0010}\u0017ep=\u007f.\u0018tym(}D\"!8\u007f*\t{wnB.\u0005t!";
      e[72] = ";Q9r5\r3\u0006id\u0005\b5\u0016`mi:gW119mc\u0012ykl\u00176\u000b\u007f`\u0005\u000e!\u0013mw?\u000e#Wp\nfVa\u00120jn\u00011\u0004\u0000";
      e[73] = "BJ\u0016\u001dR\u0005W\\VOi\u0003QD\u0017\u001d\u0012}IJ\u0005\u0017W\fX_UHi";
      e[74] = "\tM\u0013f\u0012^]\u001a\b\u000bķd\u0001FNzJ\u001bW\u0018\u0015h";
      e[75] = "%\"9!yX<|e=\u001aZ (1,M\n}}jx\u001aP&)4#vIxu(";
      e[76] = "\u001fSM@@\u001d\u0007R\u0004H.\u001c\u0014S\u0015KB.F\u0012D\u0016\u0011y\u001f\u0010\u0011RCA\u0005\u0010\u000fT.\u001aB\u0016\r\u001cN\u0012\u0015F\u001b,";
      e[77] = ",Bz3Nk*\u0015*5'c.Ss0KQ|\u0014/g\u0017\u0006}Kj,Uv,@-&'i:D+%Zg-\u0017rWG|~\u001e\u007fn\u001f};D\u0013gF79Dj.Io:/";
      e[78] = "d'%KJFbpuM#Nf6,HO|4qp\u001f\u001f+5.5TQ[d%r^#\u0012tt-IB\u001aa81/\u001a\u0010t()BCKnz2/BOf.#MD\u001300LNGFo%.H\u001b\u0010qJ-KNOd(+\u0017\u0018Q\u000bpwUCG265N_+1q6OO\u0012w3-S#\u001100,C\u001aWr+0/\u0013J:0'VZEb3L";
      e[79] = "~9\u000e\u0012FM*n\u0015\u007f̌wv|R\u001e\u0019\u0016~i\u001e\u0002\u007fN~<\u001d\u001e\u0000\u0018 g\u000f\u007f";
      e[80] = "Qb\u001f\nIKY5O\u001cyN_%F\u0015\u0015|\rd\u0017IF+Qb\u001f\nIKY5O\u001cy";
      e[81] = "U@E%8{\u0013\\\u0005/Z{\u0004]Zs6IV\u001a\u0006$b\u001eWECo(n\u0006N\u0004eZ/\u0018\u0018\u0007f?a\u0013\u0019W\u0014`%\u0013AV-&g\b]:.ad\tM\u0003h#\u007f\u0015!\u0000/ ~\u0005\u0018Fm;bi\u0018\u0006\u007fdq\u0007N^r?biK\u0005h:/SX^w1\u001eP^\u0004u<\u007fXKHiZt\u0019CP{gp\u0015L\u0006\u0014j\u007fX[Qm#p\u0000X:";
      e[82] = "5\"R\u001cM^auIq\u001dd5$VHM\u000eo`\u000e\u000etU8~\tH\u001e\u000f|&Oq";
      e[83] = ":-_<3ort\\`#\u000elzN\u001a5tyzT-\u0012ce{_+\u0005h\u007fvN H78{\b r>byI?H";
      e[84] = "Q*:\\9*\u0005}!1R\u0010Y,3\u000fo~\u000ft>T|\u0010Y,3\u000fo~\u000ft>T|\u0010";
      e[85] = "x^>Z\u0002n~\tn\\kfzO7Y\u0007T(\bk\u0001Z\u0003)W.E\u0019sx\\iOkbs^3Q\td/\b->\u0001<kSf\u0004\u0012gtXW\u000e\n2mX.G\u0005jn3";
      e[86] = "\\NafHMT\u00191pxHR\t8y\u0014z\u0000Hi%H-Y\t`r\u0016IA\b)zx";
      e[87] = "/\u0005{-w|z\u001c}&\u001ex}\u0019\u007f!Yh\u0014C8%``v\u0017o'~\u0006/\u0005{-w|z\u001c}&\u001e";
      e[88] = "u{\u00075f5n|\u001fg\u001b=k~\tDz)qdezf.:$\tuf.2\u0018";
      e[89] = "\u000e/\u0001i4u\rfE&\u0005ūk1B<{aS+B\"}";
      e[90] = "\u001fyUEt]J`SN\u001d[CEK[p]ohWI\u001dKZ1VZ-\u0016CgU$&_]`E^sF[k,";
      e[91] = "#\u000b\u0011}2\"e\u0017QwP\"r\u0016\u000e+<\u0010 QR}lGf\u0015\u0000/*$!\u0015\u0003=Py{\u0013\u0015> (pT\u001fLi8!\u000b\b-a-m\u0017nvk=\u007f\u0006W0)&cjTw*'sS\u001251;\u001fU^%?w{Q\u001f,-G&[Q=18p\u0005\n/P~.U\u001f-/(p\u000e\rLj|e\n\u0002u,>~\u0016ns.5n\u0004Q=.}njTw*'sS\u001251;\u001fZ\u000f}*,f\u0013\u0000%)G";
      e[92] = "wfOpZ\u0018xfOxf\u0013}VV;\u000bt9![>\u0000\u0016mvY fJ=rL&\u0004\u001ejpR@";
      e[93] = "*#@s\u007f^r%C~z,rah|gG~~Gxm,*+\u001cd`S|uGv\u0001";
      e[94] = "\\{\u000b^\u0019sImK\f\"`At\u000fN^fg\u007f>YYf@mw\r\u0018bXw\u0015YO`F\u0011\rOD3Ep\u0013ONk&/MZ\\mD{\u001aXB\u000b";
      e[95] = "0\u00106R\u0011(6GfTx 2\u0001?Q\u0014\u0012`Fc\u0006EEa\u0019&M\n50\u0012aGx;c\u00121\u000b\u0017)5D66H$n\u00074O\u0001+6\u0004_";
      e[96] = "\u000e\u0013g3HC\bD75!K\f\u0002n0My^E2g\u001a._\u001aw,S^\u000e\u00110&!\u0017\u001e@o1@\u001f\u000b\fsW^\u001f\u001d\u001e47]S\u000fB\u000eg@\u001f\u001b\u0015w.OG\u0018~";
      e[97] = "\u0007`\u007f$\u0003^S7dIΤd\fag)V]J#|5";
      e[98] = "!~\u0013\u000bOI6bXK\u007fUL<\u001bH\u001e\u00106i\u0002N\u0015yw\u007f\u001aP\u0016\u0003\"f\u001c[\u007f";
      e[99] = "E8Kz\u00075Fq\u000f56® &\b/H!\u0018<\b1N";
      e[100] = "\u001b[J@1[\u001d\f\u001aFXS\u0019JCC4aK\r\u001f\u001bh6JRZ_*F\u001bY\u001dUXW\u0010[GK:QL\rY$9R\u0019RLF?\u000eOL#\\f\f\u001d_\u001eO*U\u001f6\u001a\u0015gG\u0015ILK<UtN]\u001a)\rOICV36N\rYD4\u000f\bOBXX\fOLCHaJ\rW_$b\r\u000eVO\u001d$O\u0015J#\u001ecL\u0014Z\u001aX!W\b6\u0013EiL\u001fOZJ1Ot";
      e[101] = "\u001d+!P_QI|:=Ľk\u0010p<\f\u0004\u000eVl|\u0006fV\u0010z8\u0005\u0005\u000e\u0015w3=XQEo%_\f\u0006GqC\u0003\u0002\u0012Wc3R\tU]\u0011zBX\nJprW\u0014\u0016,+xG\u0006\u0007\u0015m:\\\u001ak\u0016*9]\nRPh\"AfQ\u0017k#Q_\u0017Up?=Y[E~sY]\u001aLlC\u0007]\u0011L}zA\u001f\nP\u0011|C\u0014\u001aB.2C\\\u001a,!\"\f\u001c\u0000Uh-T\u001fk";
      e[102] = "M*_\u0018i~\u0005s\\Dy\u001f\u0013vh\u0018ts\u0019j\u007f\u0013n~\bat\u001cwr\by]u+$\u0018*CO\"~\u001ak\\u`fLh\f\fu|\u0006s2Kvf\u000fbB\u001a}!\u0005\u0010]\u0018{{\u001d}[O+}t*\t\u000frsMlK\u0014n\u001fM)Q\u0013lm\u0015/R\u001ei\u001fN+H\u0015~&\biS\t\u0012m\r(JKkx\u0017bQu";
      e[103] = "o@Xr_u)\\\u0018x=u>]G$QGl\u001a\u001br\u0005\u0010n\u001dL8\u0005s6\u0018A3=.iHY%_z>JGC\u0003t*ZU3R\u007fmP'zB.2GFrWb.!\u001dxGp?\u0018[:\\lS\u001b\u001c9]|j]^\"A\u0010i\u001a]#Q)/XF?=/cHHsY+\"AZC\u0007+)AKzAi2]'|Cb\"O\u00182C*\"!\u0017\"\fj8X^-TiS";
      e[104] = ",#5!Emxt.LǌW$fi-\u001a6,s%1|nb'6*\u001dfwk*L";
      e[105] = "\u0018@\u000b\u0003\u0002\u0018\u0000AB\u000bl\u0012\u001fQW\u0003;BE\r\u0003Pl\u0006\u0014@^T\u0014\u0013\u0002\u0000\f";
      e[106] = "u0V5\u0004~sg\u00063mvw!_6\u0001D%f\u0002k\\\u0013 fE1\u0001*f$^-m/{\"\u000e3\bigb\u0004Q";
      e[107] = "\u0006~\u001b$S\u0002\u000e)K2c\u0007\b9B;\u000f5Zx\u0013fSb\u0006~\u001b$S\u0002\u000e)K2c";
      e[108] = "V'ON%>Pp\u001fHL6T6FM \u0004\u0006v\u001d\u0013qS\u0000w\u001bG>4Wr]U>S\t+\u0017P'*@$OSL";
      e[109] = "H4s@F%\u001cch-ŉ\u001f\u0016cxI\u0016r\u00104(O";
      e[110] = "\"JB;?~$\u001d\u0012=Vv [K8:Dr\u001c\u0017oo\u0013sCR$$c\"H\u0015.Vr4\u0018\u0017/(z6\u001bV_l(7GGf*j,[+emi-K\u0012#/r1'\u0011d,s!\u001eW&7oM\u0017Jn,x4^E6/\u0013";
      e[111] = "\u0002XX\u0001!hV\u000fCljR\n\u001d\u0004\r~3\u0002\bH\u0011";
      e[112] = "W~lDsc_)<RCfY95[/T\u000bxd\u0007x\u0003P\"9] oI|eAC`\u000f|-\f#hX,;<";
      e[113] = "6\u0001\u0000{\u0014>0VP}}64\u0010\tx\u0011\u0004fWU/CSg\b\u0010d\u000f#6\u0003Wn}-:\n\u0011z\u0012b+\u001c\u0007\u001fM2h\u0016\u0002f\u0004=0\u0015i";
      e[114] = "D\u001f\u0019J.TK\u001f\u0019B\u0012]]\u001ad\u0000n^\f\u0001\u0005\u001enTTb\u0014\u0007o\b\b\u000e\u001b\u0007o\u00004";
      e[115] = "d1L5\u0004{$\"\u0011baԞ_a\u000b|\u0000o%4\u0012z\u000b\u0006";
      e[116] = "\u001dxcCG\\HaeH.MAffKO@]\u0000tM\u0017B\u001c:$PGX&9+\u001d_GYouFM&";
      e[117] = "$v\u0016M\u0013%p!\r ɬ\u001fo&\bM\u0011gz0H\u001f";
      e[118] = "9Rb\u000bT\u001b8\u0011b\u00002\u00168\u0013ZKW\u001c9\u0001%HI\u0000x";
      e[119] = "\fj\n5G7Qs\\69]'SfOUyPnD\u007f\b`\u0006m";
      e[120] = "&\u001c\u0007#Nt`\u000bX73t7\u00103(Uw7\u00162(Of\"l\u000f9\u000bw4\b\u00178B\u007fZ";
      e[121] = "$`y7Bf,7)!rc*' (\u001eQxfqtO\u0006$`y7Bf,7)!r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(615854504885345L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(615854504885345L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(615854504885345L, 0L);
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
         if (var8 != 'y' && var8 != 'e' && var8 != 'M' && var8 != 219) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_A9D0D1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
