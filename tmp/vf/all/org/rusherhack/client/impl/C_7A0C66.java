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
import net.minecraft.class_10017;
import net.minecraft.class_11246;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_332;
import net.minecraft.class_332.class_8214;
import net.minecraft.class_4597.class_4598;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.accessors.render.IMixinGuiRenderer;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.events.game.C_EA0288;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class C_7A0C66 extends ResizeableHudElement {
   private final BooleanSetting Ϗ;
   private double Ƕ;
   private double Ɨ;
   public static boolean Ǵ;
   private static Setting[] ŏ;
   private static final long e = C_D10D50.a(-7573856936659036258L, 3653953512431316337L, MethodHandles.lookup().lookupClass()).a(262465315051086L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] q;
   private static final Integer[] r;
   private static final Map s;
   private static final Object[] v = new Object[121];
   private static final String[] w = new String[121];

   static {
      long var20 = e ^ 118668314095239L;
      l();
      p<"ð">(null, 1890712786638135396L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "\u0013L\u0015d\u0082\u0085\u0007.z8v5þ\u001b\u0092\u0007\u0003á\u0096+½C\u0093j\u008bqf\u0089dØ\u009d(óÄx\u0089Q\u0016\u000f\u0081\u0011+6C|ñ Ñ\u0018ow\u0010±Ð`B]¨_\u0083\u0091$A]Ù¹3W\u0092[)µ»\u0010\u0088ç¸Õ½Þ\u0013]À\u0083*ÛlB\u0019E";
      int var17 = "\u0013L\u0015d\u0082\u0085\u0007.z8v5þ\u001b\u0092\u0007\u0003á\u0096+½C\u0093j\u008bqf\u0089dØ\u009d(óÄx\u0089Q\u0016\u000f\u0081\u0011+6C|ñ Ñ\u0018ow\u0010±Ð`B]¨_\u0083\u0091$A]Ù¹3W\u0092[)µ»\u0010\u0088ç¸Õ½Þ\u0013]À\u0083*ÛlB\u0019E"
         .length();
      char var14 = '0';
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var29 = e(var19).intern();
         int var10001 = -1;
         var18[var16++] = var29;
         if ((var13 += var14) >= var17) {
            n = var18;
            o = new String[3];
            s = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "@yº\u0015ýT\u0080p<ÆDõ¹\u0085Ñ\u0014a\u001eV[fúº\u0016";
            int var5 = "@yº\u0015ýT\u0080p<ÆDõ¹\u0085Ñ\u0014a\u001eV[fúº\u0016".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var34 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            q = var6;
            r = new Integer[3];
            int var24 = 5 >> 3;
            boolean var32 = true;
            long var28 = 1891357149128883709L;
            Ǵ = (boolean)var24;
            return;
         }

         var14 = var15.charAt(var13);
      }
   }

   public static void χ(
      class_332 param0, int param1, int param2, int param3, int param4, int param5, float param6, float param7, float param8, class_1309 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7A0C66.e J
      // 003: ldc2_w 6566937118333
      // 006: lxor
      // 007: lstore 10
      // 009: aload 0
      // 00a: astore 15
      // 00c: ldc2_w 8271765666340137062
      // 00f: lload 10
      // 011: invokedynamic ð (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: iload 1
      // 017: iload 3
      // 018: iadd
      // 019: i2f
      // 01a: fconst_2
      // 01b: fdiv
      // 01c: fstore 13
      // 01e: iload 2
      // 01f: iload 4
      // 021: iadd
      // 022: i2f
      // 023: fconst_2
      // 024: fdiv
      // 025: fstore 14
      // 027: fload 13
      // 029: fload 7
      // 02b: fsub
      // 02c: ldc 40.0
      // 02e: fdiv
      // 02f: f2d
      // 030: ldc2_w 8272077635801403736
      // 033: lload 10
      // 035: invokedynamic ð (DJJ)D bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: d2f
      // 03b: fstore 7
      // 03d: astore 12
      // 03f: fload 14
      // 041: fload 8
      // 043: fsub
      // 044: ldc 40.0
      // 046: fdiv
      // 047: f2d
      // 048: ldc2_w 8272077635801403736
      // 04b: lload 10
      // 04d: invokedynamic ð (DJJ)D bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: d2f
      // 053: fstore 8
      // 055: new org/joml/Quaternionf
      // 058: dup
      // 059: invokespecial org/joml/Quaternionf.<init> ()V
      // 05c: ldc 3.1415927
      // 05e: ldc2_w 8269909691899668839
      // 061: lload 10
      // 063: invokedynamic µ (Ljava/lang/Object;FJJ)Lorg/joml/Quaternionf; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: astore 13
      // 06a: new org/joml/Quaternionf
      // 06d: dup
      // 06e: invokespecial org/joml/Quaternionf.<init> ()V
      // 071: fload 8
      // 073: ldc 20.0
      // 075: fmul
      // 076: ldc 0.017453292
      // 078: fmul
      // 079: ldc2_w 8270618442682462604
      // 07c: lload 10
      // 07e: invokedynamic µ (Ljava/lang/Object;FJJ)Lorg/joml/Quaternionf; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: astore 14
      // 085: aload 13
      // 087: aload 14
      // 089: ldc2_w 8272256310019958498
      // 08c: lload 10
      // 08e: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/joml/Quaternionf; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc2_w 8269596543802527414
      // 096: lload 10
      // 098: invokedynamic ÿ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: ldc2_w 8270386391078849703
      // 0a0: lload 10
      // 0a2: invokedynamic µ (Ljava/lang/Object;JJ)Lnet/minecraft/class_898; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 9
      // 0a9: ldc2_w 8271134096942987707
      // 0ac: lload 10
      // 0ae: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_897; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: aload 9
      // 0b5: fconst_1
      // 0b6: ldc2_w 8272630507581602840
      // 0b9: lload 10
      // 0bb: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;FJJ)Lnet/minecraft/class_10017; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: astore 9
      // 0c2: bipush 5
      // 0c3: bipush 3
      // 0c4: ishr
      // 0c5: aload 9
      // 0c7: dup
      // 0c8: dup_x2
      // 0c9: sipush 22681
      // 0cc: ldc2_w 4970080923687816134
      // 0cf: lload 10
      // 0d1: lxor
      // 0d2: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_7A0C66.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w 8271821467309070556
      // 0da: lload 10
      // 0dc: invokedynamic Ã (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w 8271164522877659721
      // 0e4: lload 10
      // 0e6: invokedynamic m (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: ldc2_w 8269994979333769450
      // 0ee: lload 10
      // 0f0: invokedynamic µ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: bipush 1
      // 0f6: dup
      // 0f7: pop2
      // 0f8: ldc2_w 8271572254254522854
      // 0fb: lload 10
      // 0fd: invokedynamic Ã (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: pop
      // 103: aload 9
      // 105: aload 12
      // 107: ifnonnull 12e
      // 10a: instanceof net/minecraft/class_10042
      // 10d: ifeq 1fe
      // 110: goto 11e
      // 113: ldc2_w 8269533092426713659
      // 116: lload 10
      // 118: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 9
      // 120: goto 12e
      // 123: ldc2_w 8269533092426713659
      // 126: lload 10
      // 128: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: checkcast net/minecraft/class_10042
      // 131: astore 0
      // 132: fload 7
      // 134: aload 0
      // 135: dup_x1
      // 136: dup_x2
      // 137: ldc_w 180.0
      // 13a: fload 7
      // 13c: ldc 20.0
      // 13e: fmul
      // 13f: fadd
      // 140: ldc2_w 8271891958436667458
      // 143: lload 10
      // 145: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: ldc 20.0
      // 14c: fmul
      // 14d: ldc2_w 8272445893342900093
      // 150: lload 10
      // 152: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 12
      // 159: ifnonnull 1a2
      // 15c: ldc2_w 8268693560369417009
      // 15f: lload 10
      // 161: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_4050; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w 8272281955559678063
      // 169: lload 10
      // 16b: invokedynamic ÿ (JJ)Lnet/minecraft/class_4050; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: if_acmpeq 1a1
      // 173: goto 181
      // 176: ldc2_w 8269533092426713659
      // 179: lload 10
      // 17b: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: athrow
      // 181: aload 0
      // 182: dup
      // 183: fload 8
      // 185: fneg
      // 186: ldc 20.0
      // 188: fmul
      // 189: ldc2_w 8270863667358348254
      // 18c: lload 10
      // 18e: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: goto 1ae
      // 196: ldc2_w 8269533092426713659
      // 199: lload 10
      // 19b: invokedynamic ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: aload 0
      // 1a2: dup
      // 1a3: fconst_0
      // 1a4: ldc2_w 8270863667358348254
      // 1a7: lload 10
      // 1a9: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 0
      // 1af: dup
      // 1b0: ldc2_w 8273497541494377353
      // 1b3: lload 10
      // 1b5: invokedynamic m (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: swap
      // 1bb: ldc2_w 8270532440944349928
      // 1be: lload 10
      // 1c0: invokedynamic m (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: fdiv
      // 1c6: ldc2_w 8273497541494377353
      // 1c9: lload 10
      // 1cb: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: fconst_1
      // 1d1: aload 0
      // 1d2: dup
      // 1d3: dup_x2
      // 1d4: ldc2_w 8269203558088809670
      // 1d7: lload 10
      // 1d9: invokedynamic m (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 0
      // 1df: ldc2_w 8270532440944349928
      // 1e2: lload 10
      // 1e4: invokedynamic m (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: fdiv
      // 1ea: ldc2_w 8269203558088809670
      // 1ed: lload 10
      // 1ef: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w 8270532440944349928
      // 1f7: lload 10
      // 1f9: invokedynamic Ã (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: new org/joml/Vector3f
      // 201: dup
      // 202: aload 9
      // 204: ldc2_w 8273080953556885497
      // 207: lload 10
      // 209: invokedynamic m (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: fconst_2
      // 20f: fdiv
      // 210: fload 6
      // 212: fadd
      // 213: fconst_0
      // 214: dup_x1
      // 215: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 218: astore 0
      // 219: aload 15
      // 21b: aload 9
      // 21d: iload 5
      // 21f: i2f
      // 220: aload 0
      // 221: aload 13
      // 223: aload 14
      // 225: iload 1
      // 226: sipush 10895
      // 229: ldc2_w 9111123370185292243
      // 22c: lload 10
      // 22e: lxor
      // 22f: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_7A0C66.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: bipush 1
      // 235: dup
      // 236: pop2
      // 237: isub
      // 238: iload 2
      // 239: sipush 28402
      // 23c: ldc2_w 2075023214775090604
      // 23f: lload 10
      // 241: lxor
      // 242: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_7A0C66.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: bipush 1
      // 248: dup
      // 249: pop2
      // 24a: isub
      // 24b: iload 3
      // 24c: sipush 28402
      // 24f: ldc2_w 2075023214775090604
      // 252: lload 10
      // 254: lxor
      // 255: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_7A0C66.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: bipush 1
      // 25b: dup
      // 25c: pop2
      // 25d: iadd
      // 25e: iload 4
      // 260: sipush 28402
      // 263: ldc2_w 2075023214775090604
      // 266: lload 10
      // 268: lxor
      // 269: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_7A0C66.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: bipush 1
      // 26f: dup
      // 270: pop2
      // 271: iadd
      // 272: ldc2_w 8269521968649259761
      // 275: lload 10
      // 277: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;FLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: return
   }

   @Subscribe
   private void ȱ(C_EA0288 var1) {
      long var2 = e ^ 65123783803756L;
      long var10002 = 4017418826749748697L;
      double var4 = var1.Ȭ() / 360.0;
      long var10001 = 4017601432055953526L;
      double var6 = var1.Ԡ() / 360.0;
      long var10004 = 4023022921544715016L;
      double var10003 = this.Ƕ + var6;
      long var10006 = 4024246205828873476L;
      var10003 = MathUtils.clamp(var10003, -2.0, 2.0);
      var10004 = 4023022921544715016L;
      this.Ƕ = var10003;
      var10002 = 4017979125402009841L;
      double var10 = this.Ɨ + var4;
      var10004 = 4024246205828873476L;
      double var11 = MathUtils.clamp(var10, -2.0, 2.0);
      var10002 = 4017979125402009841L;
      this.Ɨ = var11;
   }

   @Override
   public double getHeight() {
      return 70.0;
   }

   private static void Ԛ(
      class_332 var0, class_10017 var1, float var2, Vector3f var3, Quaternionf var4, Quaternionf var5, int var6, int var7, int var8, int var9
   ) {
      long var10 = e ^ 23576691724650L;
      long var10000 = -1884635291344958185L;
      Ӑ();
      IMixinGuiGraphics var13;
      IMixinGuiGraphics var14 = var13 = (IMixinGuiGraphics)var0;
      long var10001 = -1890118116130392079L;
      class_11246 var15 = var14.getGuiRenderState();
      long var10013 = -1885633784116733893L;
      class_8214 var10012 = var13.getScissorStack();
      var10013 = -1882580826995572680L;
      C_C80A42 var16 = new C_C80A42(var1, var3, var4, var5, var6, var7, var8, var9, var2, var10012.method_70863());
      long var10002 = -1883089585736682928L;
      var15.method_70922(var16);
   }

   @Override
   public double getWidth() {
      return 50.0;
   }

   public C_7A0C66() {
      long var1 = e ^ 38531451506408L;
      int var10001 = 3 >> 1;
      short var10003 = 28844;
      long var10004 = 8371941992058248262L ^ var1;
      short var10009 = 955;
      long var10010 = 7229303953686048592L ^ var1;
      super("PlayerView");
      short var10011 = 10443;
      long var10012 = 210238896698819619L ^ var1;
      var10012 = -413182827331415079L;
      String var11 = C_1DE792.Ǥ("s7G/T*Q");
      int var13 = 3 ^ 3;
      boolean var10014 = true;
      long var10013 = -407122753488775600L;
      this.Ϗ = new BooleanSetting(var11, Boolean.valueOf((boolean)var13));
      long var10008 = -412463609080230539L;
      this.Ɨ = 0.0;
      long var10006 = -409618410367383924L;
      this.Ƕ = 0.0;
      var10004 = -408820082168889224L;
      String var4 = BindManagerBase.$("A smaller version of the player");
      var10004 = -407609176960773590L;
      this.setDescription(var4);
      int var5 = 1;
      Setting[] var3 = new Setting[var10001];
      var5 = (boolean)1;
      var5 = 3 ^ 3;
      boolean var10005 = true;
      long var10 = -405508342602533441L;
      var3[var5] = this.Ϗ;
      p<"µ">(this, var3, -406551582679690755L, var1);
   }

   private static void Ӑ() {
      long var0 = e ^ 44845432672366L;
      long var10000 = -6570559374911858523L;
      long var10001 = -6568191371194938103L;
      IMixinGameRenderer var6 = (IMixinGameRenderer)Globals.mc.field_1773;
      var10001 = -6568981715202224394L;
      IMixinGuiRenderer var2;
      IMixinGuiRenderer var7 = var2 = (IMixinGuiRenderer)var6.getGuiRenderer();
      var10001 = -6567037132788586460L;
      Map var3;
      Map var8 = var3 = var7.getPictureInPictureRenderers();

      try {
         long var10002 = -6574402319903740968L;
         if (var8.containsKey(C_C80A42.class)) {
            return;
         }
      } catch (class_151 var4) {
         var10001 = -6570640010023838680L;
         throw b(var4);
      }

      HashMap var5;
      HashMap var9 = var5 = new HashMap(var3);
      long var10005 = -6566548453567155614L;
      class_4598 var10004 = var2.getBufferSource();
      var10005 = -6570559374911858523L;
      long var10006 = -6569206307308758348L;
      C_FDBE74 var13 = new C_FDBE74(var10004, Globals.mc.method_1561());
      long var10003 = -6568828130993933600L;
      var9.put(C_C80A42.class, var13);
      var10003 = -6566679841407500117L;
      var2.setPictureInPictureRenderers(var5);
   }

   @Override
   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7A0C66.e J
      // 003: ldc2_w 111237706715955
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -6374875725542055774
      // 010: lload 6
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/api/utils/InputUtils.getMouseX ()D
      // 017: dneg
      // 018: dstore 9
      // 01a: ldc2_w -6375593080850793176
      // 01d: lload 6
      // 01f: pop2
      // 020: pop2
      // 021: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 024: ldc2_w -6376704327780885795
      // 027: lload 6
      // 029: pop2
      // 02a: pop2
      // 02b: invokestatic org/rusherhack/client/api/utils/InputUtils.getMouseY ()D
      // 02e: dneg
      // 02f: dstore 11
      // 031: astore 8
      // 033: aload 1
      // 034: ldc2_w -6375937708963682204
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: getfield org/rusherhack/client/impl/C_7A0C66.Ϗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 03e: ldc2_w -6368409862762434811
      // 041: lload 6
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 048: checkcast java/lang/Boolean
      // 04b: ldc2_w -6376912177529745411
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 055: aload 8
      // 057: ifnonnull 085
      // 05a: ifeq 09a
      // 05d: goto 06e
      // 060: ldc2_w -6373393522856009867
      // 063: lload 6
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/C_7A0C66.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: bipush 3
      // 06f: bipush 1
      // 070: ishr
      // 071: dup
      // 072: dup
      // 073: pop2
      // 074: goto 085
      // 077: ldc2_w -6373393522856009867
      // 07a: lload 6
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/C_7A0C66.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ldc2_w -6373862822455852983
      // 088: lload 6
      // 08a: pop2
      // 08b: pop2
      // 08c: putstatic org/rusherhack/client/impl/C_7A0C66.Ǵ Z
      // 08f: dconst_0
      // 090: dstore 9
      // 092: dconst_0
      // 093: dstore 11
      // 095: aload 8
      // 097: ifnull 133
      // 09a: ldc2_w -6373188388024017928
      // 09d: lload 6
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a4: ldc2_w -6374161362811503373
      // 0a7: lload 6
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0ae: ifnull 10b
      // 0b1: goto 0c2
      // 0b4: ldc2_w -6373393522856009867
      // 0b7: lload 6
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/impl/C_7A0C66.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: dload 9
      // 0c4: aload 1
      // 0c5: ldc2_w -6374295340901218867
      // 0c8: lload 6
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 0cf: aload 1
      // 0d0: ldc2_w -6374276474733470569
      // 0d3: lload 6
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 0da: ldc2_w 2.0
      // 0dd: ddiv
      // 0de: dadd
      // 0df: dadd
      // 0e0: dstore 9
      // 0e2: dload 11
      // 0e4: aload 1
      // 0e5: ldc2_w -6375496075475102608
      // 0e8: lload 6
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 0ef: aload 1
      // 0f0: ldc2_w -6375352849553081315
      // 0f3: lload 6
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 0fa: ldc2_w 2.0
      // 0fd: ddiv
      // 0fe: dadd
      // 0ff: ldc2_w 20.0
      // 102: dsub
      // 103: dadd
      // 104: dstore 11
      // 106: aload 8
      // 108: ifnull 133
      // 10b: aload 1
      // 10c: dup
      // 10d: ldc2_w -6368682884882296658
      // 110: lload 6
      // 112: pop2
      // 113: pop2
      // 114: getfield org/rusherhack/client/impl/C_7A0C66.Ɨ D
      // 117: ldc2_w 100.0
      // 11a: dmul
      // 11b: dneg
      // 11c: d2i
      // 11d: i2d
      // 11e: dstore 9
      // 120: ldc2_w -6373728060917425321
      // 123: lload 6
      // 125: pop2
      // 126: pop2
      // 127: getfield org/rusherhack/client/impl/C_7A0C66.Ƕ D
      // 12a: ldc2_w 100.0
      // 12d: dmul
      // 12e: dneg
      // 12f: d2i
      // 130: i2d
      // 131: dstore 11
      // 133: ldc_w 0.0625
      // 136: fstore 2
      // 137: ldc2_w -6373188388024017928
      // 13a: lload 6
      // 13c: pop2
      // 13d: pop2
      // 13e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 141: ldc2_w -6375056767567519503
      // 144: lload 6
      // 146: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -6368446580615173871
      // 14e: lload 6
      // 150: invokedynamic µ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ifeq 15a
      // 158: fconst_1
      // 159: fstore 2
      // 15a: aload 1
      // 15b: dup
      // 15c: ldc2_w -6374295340901218867
      // 15f: lload 6
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 166: dstore 13
      // 168: ldc2_w -6375496075475102608
      // 16b: lload 6
      // 16d: pop2
      // 16e: pop2
      // 16f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 172: dstore 15
      // 174: dload 13
      // 176: aload 1
      // 177: ldc2_w -6374276474733470569
      // 17a: lload 6
      // 17c: pop2
      // 17d: pop2
      // 17e: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 181: dadd
      // 182: dstore 17
      // 184: dload 15
      // 186: aload 1
      // 187: ldc2_w -6375352849553081315
      // 18a: lload 6
      // 18c: pop2
      // 18d: pop2
      // 18e: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 191: dadd
      // 192: dstore 19
      // 194: dload 13
      // 196: dload 17
      // 198: dadd
      // 199: ldc2_w 2.0
      // 19c: ddiv
      // 19d: dload 9
      // 19f: dsub
      // 1a0: d2f
      // 1a1: fstore 3
      // 1a2: dload 15
      // 1a4: dload 19
      // 1a6: dadd
      // 1a7: ldc2_w 2.0
      // 1aa: ddiv
      // 1ab: dload 11
      // 1ad: dsub
      // 1ae: d2f
      // 1af: fstore 4
      // 1b1: bipush 2
      // 1b2: bipush 3
      // 1b3: ixor
      // 1b4: dup
      // 1b5: dup
      // 1b6: pop2
      // 1b7: ldc2_w 30.0
      // 1ba: aload 1
      // 1bb: ldc2_w -6376414978627942517
      // 1be: lload 6
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.getScale ()D
      // 1c5: dmul
      // 1c6: ldc2_w -6373438175055911920
      // 1c9: lload 6
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokestatic java/lang/Math.round (D)J
      // 1d0: l2i
      // 1d1: ldc2_w -6374733685291960678
      // 1d4: lload 6
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: invokestatic java/lang/Math.max (II)I
      // 1db: istore 5
      // 1dd: bipush 5
      // 1de: bipush 3
      // 1df: ishr
      // 1e0: aload 0
      // 1e1: ldc2_w -6368200112399843183
      // 1e4: lload 6
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual org/rusherhack/client/api/render/RenderContext.graphics ()Lnet/minecraft/class_332;
      // 1eb: dload 13
      // 1ed: ldc2_w -6376601509305867002
      // 1f0: lload 6
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokestatic java/lang/Math.floor (D)D
      // 1f7: d2i
      // 1f8: dload 15
      // 1fa: ldc2_w -6376601509305867002
      // 1fd: lload 6
      // 1ff: pop2
      // 200: pop2
      // 201: invokestatic java/lang/Math.floor (D)D
      // 204: d2i
      // 205: dload 17
      // 207: ldc2_w -6373700542174711874
      // 20a: lload 6
      // 20c: pop2
      // 20d: pop2
      // 20e: invokestatic java/lang/Math.ceil (D)D
      // 211: d2i
      // 212: dload 19
      // 214: ldc2_w -6373700542174711874
      // 217: lload 6
      // 219: pop2
      // 21a: pop2
      // 21b: invokestatic java/lang/Math.ceil (D)D
      // 21e: d2i
      // 21f: iload 5
      // 221: fload 2
      // 222: fload 3
      // 223: fload 4
      // 225: ldc2_w -6373188388024017928
      // 228: lload 6
      // 22a: pop2
      // 22b: pop2
      // 22c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22f: ldc2_w -6375056767567519503
      // 232: lload 6
      // 234: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w -6374355761351972270
      // 23c: lload 6
      // 23e: invokedynamic ð (Ljava/lang/Object;IIIIIFFFLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7A0C66.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: bipush 1
      // 244: dup
      // 245: pop2
      // 246: ldc2_w -6373862822455852983
      // 249: lload 6
      // 24b: pop2
      // 24c: pop2
      // 24d: putstatic org/rusherhack/client/impl/C_7A0C66.Ǵ Z
      // 250: return
   }

   public static void ԑ(Setting[] var0) {
      ŏ = var0;
   }

   public static Setting[] ʊ() {
      return ŏ;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22177;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_7A0C66", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7A0C66" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 8576;
      if (r[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = q[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])s.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7A0C66", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         r[var3] = var15;
      }

      return r[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7A0C66" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 50;
               case 2 -> 55;
               case 3 -> 10;
               case 4 -> 49;
               case 5 -> 33;
               case 6 -> 9;
               case 7 -> 58;
               case 8 -> 26;
               case 9 -> 44;
               case 10 -> 1;
               case 11 -> 59;
               case 12 -> 29;
               case 13 -> 35;
               case 14 -> 12;
               case 15 -> 0;
               case 16 -> 54;
               case 17 -> 36;
               case 18 -> 56;
               case 19 -> 8;
               case 20 -> 24;
               case 21 -> 23;
               case 22 -> 57;
               case 23 -> 45;
               case 24 -> 15;
               case 25 -> 28;
               case 26 -> 22;
               case 27 -> 5;
               case 28 -> 53;
               case 29 -> 13;
               case 30 -> 41;
               case 31 -> 51;
               case 32 -> 42;
               case 33 -> 31;
               case 34 -> 40;
               case 35 -> 27;
               case 36 -> 52;
               case 37 -> 18;
               case 38 -> 19;
               case 39 -> 21;
               case 40 -> 16;
               case 41 -> 30;
               case 42 -> 14;
               case 43 -> 43;
               case 44 -> 32;
               case 45 -> 47;
               case 46 -> 11;
               case 47 -> 63;
               case 48 -> 48;
               case 49 -> 39;
               case 50 -> 61;
               case 51 -> 6;
               case 52 -> 4;
               case 53 -> 34;
               case 54 -> 37;
               case 55 -> 38;
               case 56 -> 46;
               case 57 -> 25;
               case 58 -> 60;
               case 59 -> 7;
               case 60 -> 3;
               case 61 -> 62;
               case 62 -> 20;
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

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      v[0] = " :s?+;< qc1/,#:r5'*&`?8>&fur:+<;{c*`=-zu<<a\u0001Yx!'!\u000fax\u001e<.8|x:=";
      v[1] = "U@~*h=U@ivd2O\u000bihd'Hz;57`\r";
      v[2] = "(\u001e:,,;(\u001e-p 42U-n !5$}1sv%\u0017/q2\r~I\u007f6";
      v[3] = "h8\u0001j!Ih8\u00166-Frs\u0016(-Su\u0002Mt\u007f\u0010";
      v[4] = "fFi+\u001a.z\\kw\u0000:j_ f\u00042lZz+\u00016yX Р";
      v[5] = void.class;
      w[5] = "java/lang/Void";
      v[6] = "\u0005\u001fh@9G\u0005\u001f\u007f\u001c5H\u001fT\u007f\u00025]\u0018%-_f\u001b]";
      v[7] = double.class;
      w[7] = "java/lang/Double";
      v[8] = "_r*ZOyT};\u0015#zZ\u007f9Z\u000f";
      v[9] = boolean.class;
      w[9] = "java/lang/Boolean";
      v[10] = "NI\u0019M\t\u0001RS\u001b\u0011\u0013\u0015BPP\u0000\u0017\u001dDU\nM\u0012\u0019QWP\u0011\u001e\u001aE^\fM՚";
      v[11] = "\u0001M\u0000\u001a97\nB\u0011UD/\u0019E\u0018\u001c";
      v[12] = "$<c<\u0010\t8&a`\n\u001d(%*q\u000e\u0015. p<\u0003\f\"`bw\u0003\b><a<\n\t/`Lg\u00069'+iw\f\b";
      v[13] = "\u0002@ad8&\u001eZc8\"2\u000eY()%!\b\u001cd#$7Cpo$.\u001e\f\\g-/!/Su/";
      v[14] = "qo\u0007\\Y\u001amu\u0005\u0000C\u000e}vN\u0011D\u001d{3\u0013\u0017_\u001bws\u0007\\i\u0000qq\u0005\u0013E<{i\u0014\u001bE\b";
      v[15] = "n\u0016yz0\u007fr\f{&*kb\u000f07-xdJx1#~t\u0016{z\u000bLd\u0005j!0oB\u000bp2+mt\u0016\u007f6.o";
      v[16] = "(RRPxO\u0001kNJz\u0013\u001b\u007f^I1\u0002\u001clX\fl\u0004\u0007jTLxO {IVv\u000f\u0014%";
      v[17] = "\b\u0018@si\u0012\u0014\u0002B/s\u0006\u0004\u0001\t>w\u000e\u0002\u0004Ssz\u0017\u000eDR454\u0004\u000bK8\u007f\"\u000b\u000fJ8u\u0013%\u000bT8";
      v[18] = "@=l]e6@={\u0001i9Zv{\u001fi,]\u0007/G>";
      v[19] = " B(8Oy B?dCv:\t?zCc=xo'\u0012";
      v[20] = "\u0002\u000e;\u0007\u0018\u001f\u001e\u00149[\u0002\u000b\u000e\u0017rJ\u0005\u0018\bR/L\u001e\u001e\u0004\u0012;\u00079\u000f\u0019\b5G\r";
      v[21] = "\f&F0\u001eN\u0007)W\u007f\u007f@\f\"S%";
      v[22] = "\u0019\n/A#7\u0005\u0010-\u001d9#\u0015\u0013f\f=+\u0013\u0016<A02\u001fV:\n?&\u0013\nf=4,\u0012\u001d:,>,\u0002\u001d0\u001b";
      v[23] = ",\u001bwv<J,\u001b`*0E6P`40P1!0kc";
      v[24] = "/\u007fk\ns\\3eiViH#f\"Gm@%cx\n`Y)#yPhE3#EJq\\4XxMmZ";
      v[25] = "#_9@s\u000e(P(\u000f\u0010\u0003=V";
      v[26] = int.class;
      w[26] = "java/lang/Integer";
      v[27] = float.class;
      w[27] = "java/lang/Float";
      v[28] = ";\u001fc\u0010`];\u001ftLlR!TtRlG&%&\r=\r";
      v[29] = "rNM1'5rNZm+:h\u0005Zs+/ot\r,}";
      v[30] = "u?$NvAi%&\u0012lUy&m\u0003h]\u007f#7NeDsc%\u0005e@o?&NlA~c\u0011\u0005w]`(\"\u0002hQR8'%hQw(-\u0014";
      v[31] = long.class;
      w[31] = "java/lang/Long";
      v[32] = "+RKU8r+R\\\t4}1\u0019\\\u00174h6h\u000eNd";
      v[33] = "WB\u0010GYmKX\u0012\u001bCy[[Y\nGq]^\u0003GJhQ\u001e0\u0005DzY\\\u0004";
      v[34] = " u\u001f\f\b<\tL\u0003\u0016\n`\u0013X\u0013\u0015Aq\u0014K\u0015P\u001cw\u000fM\u0019\u0010\b<(\\\u0004\n\u0006|\u001c\u0002";
      v[35] = "=u\"\"\u000bG=u5~\u0007H'>5`\u0007] Og<V\u001aa";
      v[36] = ":'a\r$u:'vQ(z lvO(o'\u001d-\u001aq";
      v[37] = "\u001f\u0013<)7\\\u001f\u0013+u;S\u0005X+k;F\u0002)y5c\u0002";
      v[38] = "OrPmk'OrG1g(U9G/g=RH\u001cz1";
      v[39] = "\u0010\\^|\"m\u0012B\u0017\u0003=c\u000bKK<!m\u0011H";
      v[40] = "'\u0016(7S\u0019%\baHL\u0017<\u0001=wP\u0019&\u0002,";
      v[41] = "FGr\u001c)~FGe@%q\\\fe^%d[}7\u0002t&\u001f";
      v[42] = "F\r'E\u001d\fX\u0005=\n\u007f\u0010_\u0018";
      v[43] = "\u0011Tm98\u000e\u0011Tze4\u0001\u000b\u001fz{4\u0014\fn-'`W";
      v[44] = "\u0005\u0007Rl9\u001a\u0007\u0019\u001b\u00146\u0016\u001e\u001aGq5";
      v[45] = "dt^9{ixn\\ea}hm\u0017teunhM9`q{j\u0017r\u007fyerJ9n}fc\u0017π";
      v[46] = "QXB\tJ\u0012MB@UP\u0006]A\u000bDW\u0015[\u0004PSQ\u000bM\u0004hFL\u000fk^LKK";
      v[47] = "o\u0010\u0000\u001d}{q\u0018\u001aR\u001eou";
      v[48] = "gNUCq7{TW\u001fk#kW\u001c\u000eo+mRFCb2a\u0012S\u000e`'{O]\u001fplzY\\\tf0&u\u007f\u0004{+f{G\u0004Q'fXW\u001ff0";
      v[49] = "u\u001ebWMEu\u001eu\u000bAJoUu\u0015A_h$\"L\u0019\u001b?\u0018z\u0018S_DO#@\u0018";
      v[50] = "Ua3i%JUa$5)EO*$+)PH[pr\u007f";
      v[51] = "\u0010u\"A\u0006\u0007\fo \u001d\u001c\u0013\u001clk\f\u0018\u001b\u001ai1A\u0015\u0002\u0016)$\f\u0017\u0017\ft*\u001d\u0007\\\rb+\u000b\u0011\u0000QN\b\u0006\f\u001b\u0011@$\u0002\u0011 \u001ai!\n\u0006\u0017\r";
      v[52] = "\u0016T3>Zf\u0016T$bVi\f\u001f$|V|\u000bnv!\u0005=@";
      v[53] = " }yb`%\tDexby\u0013Pu{)h\u0014Cs>tn\u000fE\u007f~`%(Tbdne\u001c\n";
      v[54] = "d\u00014i\fhd\u0019~\u0003\u0012l!-;b'l;\u000e+y&}4\u001e+\u0003\u0000o#\u000f/2\f:2b";
      v[55] = "V#i^\\IS?=\u000ebƭlci\u0016[L\u0014!o\u0013\u0019";
      v[56] = "T\u0012,+\u001a7G\u0001;|`Ԣ*LdkYtR\u000ebn\u001b\n";
      v[57] = "~sB\u0017\u0000\rz8I\u001dc\u0001fdG\u000e\u0002\fzAV\u0016c\u0004<bC\f\u001a\rpc\u0004g][>oG\u001e\\U:g;";
      v[58] = "\u0017',\u0017p\n\u0018t\"\f\n\u000b\u00119,\nf9B|v]\nPMz!\u0011sQC~)m";
      v[59] = "C/Z6,`\u0011,^e]>Ciyn9,C\u0015I:=)El@v<n.";
      v[60] = "\u0004wRX\nN\u001cs\r\u000e3F\u0002fW^d\u0015X0\t\u00033JS2JW\t\u0017\u0003o\f";
      v[61] = "/\t\u0010$G\u0003iZ\u00062?ƒ\u0010\n\u00152\u000e\u001fw\b\u0016dG~/H\u0003h^\u0019-KU!?";
      v[62] = "9\u0002]q\u0010 j\u0014R\u007f+1-\u0012O{J5,{XvVf;\u0005Id\u0013 W";
      v[63] = "\u000f$<dpA\u001c7+3\nɘqzt$3\u0002\t8r!q|";
      v[64] = "h1[t\u0017yshGqka\u007fuU/\u0007S,3\trV\u0004ju\u000f3U\u007fh1K8kf\"0L-Q;rm\nH\u0010jocI!\u0017~#q5";
      v[65] = "!\u0006*\fSA!\u001b>SiV<\u0005\tS\u0002E,\u0003<s\u000fa0\u0012-O\u0013T\u000b\u00147^\u0004C<\u0003*2\u0016H(\t2U\u0012\u0003#\u0003Q";
      v[66] = "V^'`O(P])43:\fB.<Z65L.,^PU\u0014u<O)T\u001aq43";
      v[67] = "3sm|>\u0002+mm6[@7ba|'W Vm{'[<b{\u0007b\u0002#hi{ \u00055`1\u0007`B5m<\u007f>T*3\u0000";
      v[68] = "\u001d\u000bErf.\u0018\u0017\u0011\"Xҍ'M\u0007-8i_\u0013\u00112fU";
      v[69] = "+R*iWXw\u0012;,jR&\u0013\u0006s\u0017F&>C)PEr\u0011;kV@0o";
      v[70] = ",D6\u0005_\u0019+Pz\u0017#\u001e6G/\u0003tMl\u0011pW#\u0012g\u00132\n\u0019O7Nt";
      v[71] = "\u0005\u0002\n\u001cpk\u0006\f\u000eTO>\u0001\u0019\u0015\\Om_\u0006KX7/Y\u0003\t&rj\u001dG\f^0l\u0018\u0005r";
      v[72] = "dEe4\"ggKa|\u001d5xP{\u000e f|\u0000cvb`yB\u001d3'$=Geq!!\u007f9";
      v[73] = "V)\u0015\t0\u0016\\)\u0016\u0002\u000f\u0005X(-\u0007f\u000eXTKVwSK,\tPr\u00115";
      v[74] = "LWm@*MW\u001fj\u0000\u0010AK\t\u0011J(CQ\f~^wXMmk\u000blU\f\u0004pCk\u00156";
      v[75] = "\u0007\u0012\u001eo%d\u0001\u0011\u0010;YbS\r\u000e3\u001er:WBa4`CVLe<\u001c\u0007\u0012\u001eo%d\u0001\u0011\u0010;Y";
      v[76] = "\\.\u000bV\f,\\3\u001f\t6/A-(\t](Q+\u001d)P\fM:\f\u0015L9v<\u0016\u0004[.A+\u000bhI%U!\u0013\u000fMn^+pSN;Lm\b\rX$\u0012Q";
      v[77] = "NStT[\u0001K\u001db\u000ed\u001eR\u000eo\b3I\u0003[4[d\r\u0003\u001c;[\u0015\bM\na";
      v[78] = "t(\u007fz)mt5k%\u0013zi+N9}{i-_#noo:\u00045)yij;&#{4W";
      v[79] = "|\u000e\u0001WL\u000bd\n^\u0001u\u0003z\u001f\u0004Q\"P N\\\u0002u\u000f+K\u0019XOR{\u0016_";
      v[80] = "\u001dQ\u000e\u007f(\u0000\u0018MZ/\u0016μ'\u001dFrd\u0014N^Sr{";
      v[81] = "#N4l5B!I<aLS.\u001c?r\u001b\u0004pN`\u001e>\u0006)\f<'+O+\u001d";
      v[82] = "+<=\u0016eW'i,{i\u000b*2$\u0017[YncyA\fZi9-FaZ'0z{7\u001e92\u007f\u0003i\b&lC";
      v[83] = "\f2K\u0006VU\u000b&\u0007\u0014*R\u00161R\u0000}\u0002Nl\fU*]\u001a?\u000f\nS\u0002\u000e?\u000b";
      v[84] = "-G2n c*S~|\\d7D+h\u000b4o\u0019u<\\k;Jvb%4/Jr";
      v[85] = "E`b\u0003\u0010Z@|6S.ʣ\u007f$`JKH\u0003fg\\C\u0010\u007f";
      v[86] = "gNyw/94Zl4@&:WKr)3+z\u00103z1nUhq|4,+";
      v[87] = "&,\u0002B%e>(]\u0014\u001cm =\u0007DK>zl_\u0016\u001caqi\u001aM&<!4\\";
      v[88] = "g_{*u-`\u0011$(\r<a\u0012\u001d#d7a\u0002\u0006%l<l\u0012Fu7+5\u0010>71.wn";
      v[89] = "t\tP\u0004Z\u0007l\r\u000fRc\u000fr\u0018U\u00024\\(I\r^c\u0003#LH\u000bY^s\u0011\u000e";
      v[90] = "8\f'\u0010SX~Vv\u0015cW-@(\u000e\u000fe{\ruRcJ<\u00063W\u0018HxB8i\u0019\n.\u00004\u0014\u0002S2\u0005H";
      v[91] = ">\u007f\fR^Umo\u000bW2\rj~\r\f^?8:]U\th=e\u001f\u0005[\r;a\u0016W2";
      v[92] = "6gYu&]4`Qx_L;5Rk\b\u001beb\n\u00074@:\"Lc;\u001349";
      v[93] = "K\u0001\u0018?\u000f\u0000L\u0015T-s\u0007Q\u0002\u00019$W\t__ns\u0015\\\u0015\u0006*\u001e\u0013Q_\u000e";
      v[94] = "-{\"hmM4(ij\u000bZ6/=,\u000b\fh>a*sNn;#T6\u000b*\u007f&,t\r/=Xi1Ik8 +7L)Fens\b,>'hvJR";
      v[95] = "\u00180\u0017O?CDp\u0006\n\u0002I\u0015q;U\u007f]\u0015]~\u000f8^As\u0006M>[\u0003\r";
      v[96] = "&-jn;0$*bcB*'ne{.\u0018s/;%B7z}|,(q ,y\u001c";
      v[97] = "RrO\u000e=AQ|KF\u0002\u001f[~7Uo\u0019\u000bhN\n{\u0019\u000f\u000eVYaCTw\tMaG2oZW;\u001cK0NW?z";
      v[98] = "O\u0000\t-'bW\u0004V{\u001ejI\u0011\f+I9\u0013@U|\u001ef\u0018E\u0011\"$;H\u0018W";
      v[99] = ".Ft\u0015<*f\u0016b\u0000S>\u001fBt\u0011bsx@wG+\u0012 \u0000bK2u\"\u00034\u0002S";
      v[100] = "n:m*u|k&9zKԞT~oc.n(<hu&6T|/u+;,\"9ju\u0007";
      v[101] = "t6BdK$o~E$q7ipWi\u001c\u001d\u000en\u000e,\b(43^qNMt6BdK$o~E$q";
      v[102] = "\u0001.kLEi\u00042?\u001c{ϝ;<<\u0001C~E-.D\u0005\u0012Z>2E\u001dk\u0005*2A{sV0h\u001a\u0002,B0l|\u001a\u007fXj7\u0005EkXnQ\u001d\u0016q\u00025(B\u0002q\u0006S0\u0011\u0018+]*o\u0005\u0018/;1aE\u0002w\u0001l1\u0018D\u0012Ych\u0005\u001e(\u000435C{p\u000bj(\u0019A-[7n|\u0019l\u00011+F\u000b(\u0006#QG\u0003}[o)\u0019\u0015b\u0005S";
      v[103] = "pB\u0014\u0018sU#V\u0001[\u001cJ-[&\u001du_<w}\\&]yY\u0005\u001e X;'";
      v[104] = "Y\u0012w\u000e)\u001c^\\(\fQ\r__\u0011\u00078\u0006_O\u0015\r=\u001eR#wV)[L[5P,\u00192";
      v[105] = "`\u001e ]\f]b\u0019(PuLmL+C\"\u001b3\u001cr/\u0016D6A\"J\u0004S2Y";
      v[106] = "\u001d\u00186\u0019\u001eL\u001b\u0015|\u0011aJ\u0005\u0019%\u0000a\u001a\u0019\u001b,F\u0019D\u000f\u0004rz";
      v[107] = ";@,bH\u001d \b+\"r\u000e&\u00069o\u001f&A\u0018`*\u000b\u0011{E0wMt;@,bH\u001d \b+\"r";
      v[108] = "%\u0015\u0002T[thG\u0015P?y:\u00063\u0015^L:\u001c\u0010\u0005E{-zEP\u0000j>\u0000\u0017\u0011U{0z";
      v[109] = "&j=+!R#vi{\u001fǕ\u001c)6$rUe(8 z";
      v[110] = "0\u000b=\u0004jm4@6\u000e\tr2\u0006D\u001a4j7\u0011=\u0013xkpz*Iir$\u0003#\u0005h5O\u0014y\u0014qa6\u001d5\u00156\n";
      v[111] = "JN\\{E2OR\b+{Ʒp\u000e\\3B7\bLZ6\u0000";
      v[112] = "E\\W\u0000S1FRSHlaHAK:Q0]\u0019QB\u00136X[/\u0007Vr\u001c^WEPw^ ";
      v[113] = "*eO\u0019\u0015\u000e2a\u0010O,\u0006,tJ\u001f{Uv\"\u0015K,\n} W\u0016\u0016W-}\u0011";
      v[114] = "n2}S{U=&h\u0010\u0014^3+XGoN$6lVuB8W+W\u007f\u0014?0)T)]^llEt\u0019&2zZ*%";
      v[115] = "%\u001d^z}p&\u0013Z2B1\"\u001c@,Bv\u007f\u0019\u001f>:4y\u001c]@&;\"]\u001d}.v,^&";
      v[116] = "\u000eF_e\u0001X\u000bZ\u000b5?I4^\u00042\u0007JMQ\u0014'\u000e#QZ\u0002mVZ^J\u0017d?";
      v[117] = "&BQ lj#^\u0005pRԃ\u001cP\u0006mj}bA\u0014(,\u0011gQ\u0016z.x`EZhRs,\u0006\u0012uh.|[T\u0010/wyRQ)9qn\u0004kjhmm\u0005\u0002q j-?\u0011*.`&V\nb) \u001c^\u0006skwe\u0001\u0012so\u0011}R\b)4h\"F\b-Rpq\\Rv+/e\\V\u00103|\u007f\u0006\rilh\u007f\u0002k+*~|\u0003\u0013u<a\"?";
      v[118] = "'6h[$5'.\"1:1b\u000eqP.'y/AM<7}U#L4erhp\\3`\u001e";
      v[119] = "\u0010\u0007Dh&$F\u001c[y^+\u001dmO/1<\u000f\u0012M(91";
      v[120] = "\u0000%gB[\b\u0018!8\u0014b\u0000\u00064bD5S\\e8\u0015b\u0013W&6\u0017\u0013\u0016\u00190l";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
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
               var12 = T(1538892280340143L, 0L);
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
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
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(1538892280340143L, 0L);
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
                     v[var4] = var19;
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
               var23 = T(1538892280340143L, 0L);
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
         if (var8 != 'm' && var8 != 195 && var8 != 255 && var8 != 'F') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static CallSite p(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7A0C66" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
