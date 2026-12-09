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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11228;
import net.minecraft.class_11233;
import net.minecraft.class_11234;
import net.minecraft.class_11235;
import net.minecraft.class_11236;
import net.minecraft.class_11237;
import net.minecraft.class_11238;
import net.minecraft.class_11246;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_11697;
import net.minecraft.class_332;
import net.minecraft.class_8030;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.duck.ExtBufferBuilder;

public final class C_779829 implements IRenderer2D {
   private final class_11684 պ;
   private IFontRenderer ч;
   private int ҋ;
   private final class_11228 ǟ;
   public static final C_779829 ɚ;
   private boolean ɍ;
   private boolean ȇ;
   private class_332 ǹ;
   private final class_11246 ˢ;
   private final class_11661 ŕ;
   private static final long b = C_D10D50.a(675770972823201544L, -9202428870549059799L, MethodHandles.lookup().lookupClass()).a(62682828492402L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[157];
   private static final String[] i = new String[157];

   @Override
   public void end() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 003: ldc2_w 122347763478431
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7227171068691830477
      // 00b: lload 1
      // 00c: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: aload 3
      // 018: ifnonnull 05e
      // 01b: ldc2_w 7228899025520618296
      // 01e: lload 1
      // 01f: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ifne 05c
      // 027: goto 034
      // 02a: ldc2_w 7226428820024256417
      // 02d: lload 1
      // 02e: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: athrow
      // 034: new java/lang/IllegalStateException
      // 037: dup
      // 038: sipush 23631
      // 03b: ldc2_w 1654768456106115656
      // 03e: lload 1
      // 03f: lxor
      // 040: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: ldc2_w 7226087531522638791
      // 048: lload 1
      // 049: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 051: athrow
      // 052: ldc2_w 7226428820024256417
      // 055: lload 1
      // 056: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: aload 5
      // 05e: ldc2_w 7240642117569173732
      // 061: lload 1
      // 062: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: astore 4
      // 069: bipush 3
      // 06a: bipush 3
      // 06b: ixor
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: dup
      // 070: istore 0
      // 071: aload 5
      // 073: ldc2_w 7224818824493345923
      // 076: lload 1
      // 077: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: if_icmpge 0ac
      // 07f: iinc 0 1
      // 082: aload 4
      // 084: ldc2_w 7228060542737914453
      // 087: lload 1
      // 088: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: iload 0
      // 08e: aload 3
      // 08f: ifnonnull 13d
      // 092: goto 09f
      // 095: ldc2_w 7226428820024256417
      // 098: lload 1
      // 099: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: goto 071
      // 0a2: ldc2_w 7226428820024256417
      // 0a5: lload 1
      // 0a6: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: aload 5
      // 0ae: aload 3
      // 0af: ifnonnull 12d
      // 0b2: ldc2_w 7240763636807745015
      // 0b5: lload 1
      // 0b6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ifnull 0ec
      // 0be: goto 0cb
      // 0c1: ldc2_w 7226428820024256417
      // 0c4: lload 1
      // 0c5: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 5
      // 0cd: ldc2_w 7240763636807745015
      // 0d0: lload 1
      // 0d1: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 7226241356195574093
      // 0d9: lload 1
      // 0da: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: goto 0ec
      // 0e2: ldc2_w 7226428820024256417
      // 0e5: lload 1
      // 0e6: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 5
      // 0ee: dup
      // 0ef: dup2
      // 0f0: dup2
      // 0f1: aconst_null
      // 0f2: ldc2_w 7240763636807745015
      // 0f5: lload 1
      // 0f6: invokedynamic º (Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w 7240711996840048846
      // 0fe: lload 1
      // 0ff: invokedynamic ¢ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: istore 0
      // 105: bipush 3
      // 106: bipush 2
      // 107: ishr
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: ldc2_w 7225278967119640821
      // 10e: lload 1
      // 10f: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aconst_null
      // 115: ldc2_w 7240642117569173732
      // 118: lload 1
      // 119: invokedynamic º (Ljava/lang/Object;Lnet/minecraft/class_332;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: bipush 5
      // 11f: bipush 3
      // 120: ishr
      // 121: bipush 1
      // 122: dup
      // 123: pop2
      // 124: ldc2_w 7240711996840048846
      // 127: lload 1
      // 128: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: bipush 3
      // 12e: bipush 3
      // 12f: ixor
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: ldc2_w 7224818824493345923
      // 136: lload 1
      // 137: invokedynamic º (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iload 0
      // 13d: ifne 141
      // 140: return
      // 141: ldc2_w 7241307869634925217
      // 144: lload 1
      // 145: invokedynamic Å (JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: dup
      // 14b: astore 4
      // 14d: ifnonnull 178
      // 150: new java/lang/IllegalStateException
      // 153: dup
      // 154: sipush 3628
      // 157: ldc2_w 8583332744194707497
      // 15a: lload 1
      // 15b: lxor
      // 15c: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w 7224059463243318512
      // 164: lload 1
      // 165: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 16d: athrow
      // 16e: ldc2_w 7226428820024256417
      // 171: lload 1
      // 172: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: athrow
      // 178: aload 5
      // 17a: dup
      // 17b: dup2
      // 17c: ldc2_w 7227943495015338842
      // 17f: lload 1
      // 180: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11228; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: aload 4
      // 187: ldc2_w 7239985650779786246
      // 18a: lload 1
      // 18b: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w 7227943495015338842
      // 193: lload 1
      // 194: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11228; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ldc2_w 7226211377586427582
      // 19c: lload 1
      // 19d: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w 7226134983380419291
      // 1a5: lload 1
      // 1a6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w 7241218258856431767
      // 1ae: lload 1
      // 1af: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w 7224155025953727881
      // 1b7: lload 1
      // 1b8: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11684; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ldc2_w 7229036563667124242
      // 1c0: lload 1
      // 1c1: invokedynamic õ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: return
   }

   @Override
   public void begin(class_332 var1) {
      long var2 = b ^ 56033050292982L;
      c<"õ">(this, var1, c<"k">(-5105986052964434311L, var2), -5102842862080603623L, var2);
   }

   @Override
   public void drawEllipse(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      long var12 = b ^ 49433342228837L;
      Matrix3x2f var14 = new Matrix3x2f(c<"õ">(c<"¢">(this, -972304629028631010L, var12), -972233535876806913L, var12));
      float var17 = (float)(var1 - var5);
      float var2 = (float)(var3 - var7);
      float var18 = (float)var5 * 2.0F;
      float var4 = (float)var7 * 2.0F;
      C_511948 var16 = new C_511948(
         c<"k">(-971427378588292788L, var12),
         c<"Å">(-956562206200380161L, var12),
         c<"¢">(this, -972304629028631010L, var12),
         c<"õ">(this, (double)var17, (double)var2, (double)var18, (double)var4, -957244452757253359L, var12),
         var8 -> {
            long var9x = b ^ 46460204738706L;
            ExtBufferBuilder var12x;
            c<"õ">(var12x = (ExtBufferBuilder)var8, var14, var17, var2 + var4, -6680500592490391428L, var9x);
            c<"õ">(var12x, 0.0F, 0.0F, -6678995899752055749L, var9x);
            c<"õ">(var12x, var18, var4, -6669117073266231797L, var9x);
            c<"õ">(var12x, var9, -6681421345078808230L, var9x);
            c<"õ">(var12x, var10, -6681523141581023930L, var9x);
            c<"õ">(var12x, var11, -6680415468532872574L, var9x);
            c<"õ">(var12x, var14, var17 + var18, var2 + var4, -6680500592490391428L, var9x);
            c<"õ">(var12x, var18, 0.0F, -6678995899752055749L, var9x);
            c<"õ">(var12x, var18, var4, -6669117073266231797L, var9x);
            c<"õ">(var12x, var9, -6681421345078808230L, var9x);
            c<"õ">(var12x, var10, -6681523141581023930L, var9x);
            c<"õ">(var12x, var11, -6680415468532872574L, var9x);
            c<"õ">(var12x, var14, var17 + var18, var2, -6680500592490391428L, var9x);
            c<"õ">(var12x, var18, var4, -6678995899752055749L, var9x);
            c<"õ">(var12x, var18, var4, -6669117073266231797L, var9x);
            c<"õ">(var12x, var9, -6681421345078808230L, var9x);
            c<"õ">(var12x, var10, -6681523141581023930L, var9x);
            c<"õ">(var12x, var11, -6680415468532872574L, var9x);
            c<"õ">(var12x, var14, var17, var2, -6680500592490391428L, var9x);
            c<"õ">(var12x, 0.0F, var4, -6678995899752055749L, var9x);
            c<"õ">(var12x, var18, var4, -6669117073266231797L, var9x);
            c<"õ">(var12x, var9, -6681421345078808230L, var9x);
            c<"õ">(var12x, var10, -6681523141581023930L, var9x);
            c<"õ">(var12x, var11, -6680415468532872574L, var9x);
         }
      );
      c<"õ">(c<"õ">((IMixinGuiGraphics)c<"¢">(this, -972304629028631010L, var12), -960961209102143123L, var12), var16, -958043109348788228L, var12);
   }

   @Override
   public void drawGradientRectangle(double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      long var15 = b ^ 5036437526101L;
      Matrix3x2f var17 = new Matrix3x2f(c<"õ">(c<"¢">(this, -7083732895925558994L, var15), -7083662343203509809L, var15));
      float var20 = (float)(var5 - var1);
      float var6 = (float)(var7 - var3);
      C_511948 var19 = new C_511948(
         c<"k">(-7093214109926605615L, var15),
         c<"Å">(-7094941976478307377L, var15),
         c<"¢">(this, -7083732895925558994L, var15),
         c<"õ">(this, var1, var3, var9, var11, -7095694592591479775L, var15),
         var13x -> {
            long var14x = b ^ 6668908474418L;
            ExtBufferBuilder var17x;
            c<"õ">(var17x = (ExtBufferBuilder)var13x, var17, (float)var1, (float)var3, -294365328966254372L, var14x);
            c<"õ">(var17x, 0.0F, 0.0F, -292971580816931857L, var14x);
            c<"õ">(var17x, var20, var6, -300996759081095509L, var14x);
            c<"õ">(var17x, var13, -295449444263490074L, var14x);
            c<"õ">(var17x, var14, -294341635925962206L, var14x);
            c<"õ">(var17x, var17, (float)var1, (float)(var3 + var11), -294365328966254372L, var14x);
            c<"õ">(var17x, 0.0F, (float)var11, -292971580816931857L, var14x);
            c<"õ">(var17x, var20, var6, -300996759081095509L, var14x);
            c<"õ">(var17x, var13, -295449444263490074L, var14x);
            c<"õ">(var17x, var14, -294341635925962206L, var14x);
            c<"õ">(var17x, var17, (float)(var1 + var9), (float)(var3 + var11), -294365328966254372L, var14x);
            c<"õ">(var17x, (float)var9, (float)var11, -292971580816931857L, var14x);
            c<"õ">(var17x, var20, var6, -300996759081095509L, var14x);
            c<"õ">(var17x, var13, -295449444263490074L, var14x);
            c<"õ">(var17x, var14, -294341635925962206L, var14x);
            c<"õ">(var17x, var17, (float)(var1 + var9), (float)var3, -294365328966254372L, var14x);
            c<"õ">(var17x, (float)var9, 0.0F, -292971580816931857L, var14x);
            c<"õ">(var17x, var20, var6, -300996759081095509L, var14x);
            c<"õ">(var17x, var13, -295449444263490074L, var14x);
            c<"õ">(var17x, var14, -294341635925962206L, var14x);
         }
      );
      c<"õ">(c<"õ">((IMixinGuiGraphics)c<"¢">(this, -7083732895925558994L, var15), -7090404424508170659L, var15), var19, -7096423147051853620L, var15);
   }

   @Override
   public void drawLine(double param1, double param3, double param5, double param7, float param9, int param10) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 003: ldc2_w 84957570455051
      // 006: lxor
      // 007: lstore 11
      // 009: aload 0
      // 00a: astore 20
      // 00c: ldc2_w -7072846275071266983
      // 00f: lload 11
      // 011: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: new org/joml/Matrix3x2f
      // 019: dup
      // 01a: aload 20
      // 01c: ldc2_w -7066200977304149648
      // 01f: lload 11
      // 021: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -7066271574049674863
      // 029: lload 11
      // 02b: invokedynamic õ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: invokespecial org/joml/Matrix3x2f.<init> (Lorg/joml/Matrix3x2fc;)V
      // 033: astore 14
      // 035: astore 13
      // 037: dload 1
      // 038: d2f
      // 039: fstore 15
      // 03b: dload 3
      // 03c: d2f
      // 03d: fstore 16
      // 03f: dload 5
      // 041: d2f
      // 042: fstore 17
      // 044: dload 7
      // 046: d2f
      // 047: fstore 18
      // 049: fload 17
      // 04b: fload 15
      // 04d: fsub
      // 04e: fstore 19
      // 050: fload 18
      // 052: fload 16
      // 054: fsub
      // 055: fstore 0
      // 056: fload 19
      // 058: dup
      // 059: fmul
      // 05a: fload 0
      // 05b: dup
      // 05c: fmul
      // 05d: fadd
      // 05e: f2d
      // 05f: ldc2_w -7068046967267143788
      // 062: lload 11
      // 064: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: d2f
      // 06a: dup
      // 06b: fstore 21
      // 06d: ldc_w 1.0E-5
      // 070: aload 13
      // 072: ifnonnull 098
      // 075: fcmpg
      // 076: ifge 093
      // 079: goto 087
      // 07c: ldc2_w -7071411471526846923
      // 07f: lload 11
      // 081: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: return
      // 088: ldc2_w -7071411471526846923
      // 08b: lload 11
      // 08d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: fload 9
      // 095: ldc_w 0.5
      // 098: fmul
      // 099: fstore 22
      // 09b: fload 0
      // 09c: fneg
      // 09d: fload 21
      // 09f: fdiv
      // 0a0: fload 22
      // 0a2: fmul
      // 0a3: fstore 0
      // 0a4: fload 19
      // 0a6: fload 21
      // 0a8: fdiv
      // 0a9: fload 22
      // 0ab: fmul
      // 0ac: fstore 19
      // 0ae: fload 15
      // 0b0: fload 0
      // 0b1: fadd
      // 0b2: fstore 21
      // 0b4: fload 16
      // 0b6: fload 19
      // 0b8: fadd
      // 0b9: fstore 22
      // 0bb: fload 15
      // 0bd: fload 0
      // 0be: fsub
      // 0bf: fstore 15
      // 0c1: fload 16
      // 0c3: fload 19
      // 0c5: fsub
      // 0c6: fstore 16
      // 0c8: fload 17
      // 0ca: fload 0
      // 0cb: fadd
      // 0cc: fstore 23
      // 0ce: fload 18
      // 0d0: fload 19
      // 0d2: fadd
      // 0d3: fstore 24
      // 0d5: fload 17
      // 0d7: fload 0
      // 0d8: fsub
      // 0d9: fstore 17
      // 0db: fload 18
      // 0dd: fload 19
      // 0df: fsub
      // 0e0: fstore 18
      // 0e2: fload 9
      // 0e4: f2d
      // 0e5: ldc2_w -7067199863987592078
      // 0e8: lload 11
      // 0ea: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w 2.0
      // 0f2: dadd
      // 0f3: dstore 25
      // 0f5: dload 1
      // 0f6: dload 5
      // 0f8: ldc2_w -7074360138708993847
      // 0fb: lload 11
      // 0fd: invokedynamic Å (DDJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: dload 25
      // 104: dsub
      // 105: dstore 27
      // 107: dload 3
      // 108: dload 7
      // 10a: ldc2_w -7074360138708993847
      // 10d: lload 11
      // 10f: invokedynamic Å (DDJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: dload 25
      // 116: dsub
      // 117: dstore 29
      // 119: dload 5
      // 11b: dload 1
      // 11c: dsub
      // 11d: ldc2_w -7067468392616661907
      // 120: lload 11
      // 122: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: dload 25
      // 129: ldc2_w 2.0
      // 12c: dmul
      // 12d: dadd
      // 12e: dstore 1
      // 12f: dload 7
      // 131: dload 3
      // 132: dsub
      // 133: ldc2_w -7067468392616661907
      // 136: lload 11
      // 138: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: dload 25
      // 13f: ldc2_w 2.0
      // 142: dmul
      // 143: dadd
      // 144: dstore 3
      // 145: new org/rusherhack/client/impl/render/C_511948
      // 148: dup
      // 149: ldc2_w -7070971471936950281
      // 14c: lload 11
      // 14e: invokedynamic k (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w -7072909756207223919
      // 156: lload 11
      // 158: invokedynamic Å (JJ)Lnet/minecraft/class_11231; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 20
      // 15f: ldc2_w -7066200977304149648
      // 162: lload 11
      // 164: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: aload 20
      // 16b: dload 27
      // 16d: dload 29
      // 16f: dload 1
      // 170: dload 3
      // 171: ldc2_w -7072535373129991041
      // 174: lload 11
      // 176: invokedynamic õ (Ljava/lang/Object;DDDDJJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: aload 14
      // 17d: fload 21
      // 17f: fload 22
      // 181: iload 10
      // 183: fload 23
      // 185: fload 24
      // 187: fload 17
      // 189: fload 18
      // 18b: fload 15
      // 18d: fload 16
      // 18f: invokedynamic accept (Lorg/joml/Matrix3x2f;FFIFFFFFF)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_779829.lambda$drawLine$5 (Lorg/joml/Matrix3x2f;FFIFFFFFFLnet/minecraft/class_4588;)V, (Lnet/minecraft/class_4588;)V ]
      // 194: invokespecial org/rusherhack/client/impl/render/C_511948.<init> (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_11231;Lnet/minecraft/class_332;Lnet/minecraft/class_8030;Ljava/util/function/Consumer;)V
      // 197: astore 9
      // 199: aload 20
      // 19b: ldc2_w -7066200977304149648
      // 19e: lload 11
      // 1a0: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 1a8: ldc2_w -7077517392480690685
      // 1ab: lload 11
      // 1ad: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11246; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: aload 9
      // 1b4: ldc2_w -7072277115613063022
      // 1b7: lload 11
      // 1b9: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: return
   }

   private void ւ(class_332 param1, Matrix3x2fStack param2, IFontRenderer param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 003: ldc2_w 45643302516496
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 8990125002535030338
      // 00c: lload 5
      // 00e: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: aload 7
      // 01c: ifnonnull 0c6
      // 01f: ldc2_w 8997474728897475511
      // 022: lload 5
      // 024: invokedynamic õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ifeq 065
      // 02c: goto 03a
      // 02f: ldc2_w 8990918219571068718
      // 032: lload 5
      // 034: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: new java/lang/IllegalStateException
      // 03d: dup
      // 03e: sipush 25367
      // 041: ldc2_w 6160666228353344924
      // 044: lload 5
      // 046: lxor
      // 047: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w 8993201423626067071
      // 04f: lload 5
      // 051: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 059: athrow
      // 05a: ldc2_w 8990918219571068718
      // 05d: lload 5
      // 05f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 1
      // 066: dup
      // 067: aload 0
      // 068: ldc2_w 9004009991700430955
      // 06b: lload 5
      // 06d: invokedynamic º (Ljava/lang/Object;Lnet/minecraft/class_332;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: ldc2_w 9004009991700430955
      // 075: lload 5
      // 077: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 07f: aload 2
      // 080: ldc2_w 8992105729114584417
      // 083: lload 5
      // 085: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 3
      // 08b: aload 1
      // 08c: dup_x1
      // 08d: dup_x2
      // 08e: bipush 3
      // 08f: bipush 4
      // 090: iand
      // 091: iload 4
      // 093: aload 1
      // 094: dup_x1
      // 095: bipush 5
      // 096: bipush 2
      // 097: ishr
      // 098: dup
      // 099: dup
      // 09a: pop2
      // 09b: ldc2_w 8992032819390341242
      // 09e: lload 5
      // 0a0: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w 9003658792312856641
      // 0a8: lload 5
      // 0aa: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: ldc2_w 8992827213285241868
      // 0b5: lload 5
      // 0b7: invokedynamic º (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w 9003569695929116024
      // 0bf: lload 5
      // 0c1: invokedynamic º (Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w 9003569695929116024
      // 0c9: lload 5
      // 0cb: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 7
      // 0d2: ifnonnull 0ff
      // 0d5: ifnull 10a
      // 0d8: goto 0e6
      // 0db: ldc2_w 8990918219571068718
      // 0de: lload 5
      // 0e0: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: athrow
      // 0e6: aload 1
      // 0e7: ldc2_w 9003569695929116024
      // 0ea: lload 5
      // 0ec: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: goto 0ff
      // 0f4: ldc2_w 8990918219571068718
      // 0f7: lload 5
      // 0f9: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: athrow
      // 0ff: aload 0
      // 100: ldc2_w 9004501923589082795
      // 103: lload 5
      // 105: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: return
   }

   public C_779829() {
      long var1 = b ^ 45460661371890L;
      int var10001 = 5 >> 3;
      int var10008 = 3 ^ 3;
      int var10012 = 2 & 5;
      super();
      boolean var10014 = true;
      c<"º">(this, (boolean)var10012, -4023932257052011368L, var1);
      c<"º">(this, null, -4028843999688592247L, var1);
      boolean var10010 = true;
      c<"º">(this, (boolean)var10008, -4030322353439845213L, var1);
      c<"º">(this, null, -4030411376750751334L, var1);
      this.ˢ = new class_11246();
      this.ŕ = new class_11661();
      boolean var10004 = true;
      c<"º">(this, var10001, -4022013053971037970L, var1);
      class_4598 var5 = c<"õ">(c<"õ">(c<"k">(-4028716597596460901L, var1), -4017342292733772507L, var1), -4025128390224926877L, var1);
      class_11697 var4 = c<"õ">(c<"k">(-4028716597596460901L, var1), -4028986348177156664L, var1);
      this.պ = new class_11684(
         c<"¢">(this, -4024769573529030986L, var1),
         c<"õ">(c<"k">(-4028716597596460901L, var1), -4023606901168009642L, var1),
         var5,
         var4,
         c<"õ">(c<"õ">(c<"k">(-4028716597596460901L, var1), -4017342292733772507L, var1), -4025991524473969761L, var1),
         c<"õ">(c<"õ">(c<"k">(-4028716597596460901L, var1), -4017342292733772507L, var1), -4024989194918230024L, var1),
         c<"¢">(c<"k">(-4028716597596460901L, var1), -4024158681825532532L, var1)
      );
      this.ǟ = new class_11228(
         c<"¢">(this, -4025624428490581639L, var1),
         var5,
         c<"¢">(this, -4024769573529030986L, var1),
         c<"¢">(this, -4022808866244097564L, var1),
         c<"Å">(
            new class_11235(var5, c<"õ">(c<"k">(-4028716597596460901L, var1), -4029715233999111433L, var1)),
            new class_11238(var5),
            new class_11234(var5),
            new class_11233(var5, var4),
            new class_11237(var5, var4),
            new class_11236(var5),
            -4023684058873020819L,
            var1
         )
      );
   }

   @Override
   public void drawRectangle(double var1, double var3, double var5, double var7, float var9, int var10, int var11) {
      long var12 = b ^ 135962422287831L;
      Matrix3x2f var14 = new Matrix3x2f(c<"õ">(c<"¢">(this, 6211582410692782764L, var12), 6211512397727326797L, var12));
      C_511948 var16 = new C_511948(
         c<"k">(6211783414144641487L, var12),
         c<"Å">(6200274576513130573L, var12),
         c<"¢">(this, 6211582410692782764L, var12),
         c<"õ">(this, var1, var3, var5, var7, 6198492816950130595L, var12),
         var12x -> {
            long var13 = b ^ 128574939641117L;
            ExtBufferBuilder var16x;
            c<"õ">(var16x = (ExtBufferBuilder)var12x, var14, (float)var1, (float)(var3 + var7), -88586919915059725L, var13);
            c<"õ">(var16x, 0.0F, 0.0F, -90021222702014028L, var13);
            c<"õ">(var16x, (float)var5, (float)var7, -72664617635255420L, var13);
            c<"õ">(var16x, var9, -87384653929370411L, var13);
            c<"õ">(var16x, var10, -87494002048792375L, var13);
            c<"õ">(var16x, var11, -88599506455128307L, var13);
            c<"õ">(var16x, var14, (float)(var1 + var5), (float)(var3 + var7), -88586919915059725L, var13);
            c<"õ">(var16x, (float)var5, 0.0F, -90021222702014028L, var13);
            c<"õ">(var16x, (float)var5, (float)var7, -72664617635255420L, var13);
            c<"õ">(var16x, var9, -87384653929370411L, var13);
            c<"õ">(var16x, var10, -87494002048792375L, var13);
            c<"õ">(var16x, var11, -88599506455128307L, var13);
            c<"õ">(var16x, var14, (float)(var1 + var5), (float)var3, -88586919915059725L, var13);
            c<"õ">(var16x, (float)var5, (float)var7, -90021222702014028L, var13);
            c<"õ">(var16x, (float)var5, (float)var7, -72664617635255420L, var13);
            c<"õ">(var16x, var9, -87384653929370411L, var13);
            c<"õ">(var16x, var10, -87494002048792375L, var13);
            c<"õ">(var16x, var11, -88599506455128307L, var13);
            c<"õ">(var16x, var14, (float)var1, (float)var3, -88586919915059725L, var13);
            c<"õ">(var16x, 0.0F, (float)var7, -90021222702014028L, var13);
            c<"õ">(var16x, (float)var5, (float)var7, -72664617635255420L, var13);
            c<"õ">(var16x, var9, -87384653929370411L, var13);
            c<"õ">(var16x, var10, -87494002048792375L, var13);
            c<"õ">(var16x, var11, -88599506455128307L, var13);
         }
      );
      c<"õ">(c<"õ">((IMixinGuiGraphics)c<"¢">(this, 6211582410692782764L, var12), 6204743687766201823L, var12), var16, 6198658995070079822L, var12);
   }

   @Override
   public boolean isBuilding() {
      long var1 = b ^ 1374218151983L;
      return c<"¢">(this, -6632334910881808571L, var1);
   }

   static {
      b();
      long var0 = b ^ 34743319242507L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u009caøÔÉ«\u00890\u0002ýöj\u0013¬\u0081(óÑÅr\u009fL\fPuoîÌÚ\u009e\u009b±6³\u001a\u009c\u008a\u00ad\u008b»0Ë\u0095Ö;\u0092DE@\u0010ÿÐ`30\u009fj«\u001d\u001eÛ}'\u001bh\u0015\báºvwÑÁþ\u0091Û\u0084´Ü\u0092\u000e°>\u0012éâUê\u001a\u000b\f\u0084}Ý{` Í\u0002u\u001a\u009f.3\u0090îÁå fÂZ>";
      int var8 = "\u009caøÔÉ«\u00890\u0002ýöj\u0013¬\u0081(óÑÅr\u009fL\fPuoîÌÚ\u009e\u009b±6³\u001a\u009c\u008a\u00ad\u008b»0Ë\u0095Ö;\u0092DE@\u0010ÿÐ`30\u009fj«\u001d\u001eÛ}'\u001bh\u0015\báºvwÑÁþ\u0091Û\u0084´Ü\u0092\u000e°>\u0012éâUê\u001a\u000b\f\u0084}Ý{` Í\u0002u\u001a\u009f.3\u0090îÁå fÂZ>"
         .length();
      char var5 = '0';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[4];
                     ɚ = new C_779829();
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

                  var6 = "\u0082§W\u001c©\u008cÚ\u0003¨¸g'÷\u0011Þx\u007f$\u0087¬½?\u008b=ÑÑÃúE¬Àâ»¿*+\fÛÖÛ ñO÷¬®Nï»Û\u0082äNí[õ\u00848ßÔ\u007fZÛ·á\u0081ËÏ¹\u008a\u0081\u001aæ";
                  var8 = "\u0082§W\u001c©\u008cÚ\u0003¨¸g'÷\u0011Þx\u007f$\u0087¬½?\u008b=ÑÑÃúE¬Àâ»¿*+\fÛÖÛ ñO÷¬®Nï»Û\u0082äNí[õ\u00848ßÔ\u007fZÛ·á\u0081ËÏ¹\u008a\u0081\u001aæ"
                     .length();
                  var5 = '(';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   @Override
   public void popScissorBox() {
      long var1 = b ^ 64976166005030L;

      try {
         c<"õ">(c<"¢">(this, 7116454846953250397L, var1), 7131008670767848684L, var1);
         int var10002 = c<"¢">(this, 7132261651650914874L, var1);
         int var10005 = 2 ^ 3;
         c<"º">(this, var10002 - (2 ^ 3), 7132261651650914874L, var1);
         if (c<"¢">(this, 7132261651650914874L, var1) < 0) {
            throw new IllegalStateException(c<"Å">(a<"p">(31449, 3697512301331784294L ^ var1), 7129598488999445886L, var1));
         }
      } catch (IllegalStateException var3) {
         throw c<"Å">(var3, 7129262975071871256L, var1);
      }
   }

   @Override
   public void drawGraphicRectangle(IGraphic param1, double param2, double param4, double param6, double param8, float param10, double param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 003: ldc2_w 25048174904062
      // 006: lxor
      // 007: lstore 13
      // 009: ldc2_w 661299387551529900
      // 00c: lload 13
      // 00e: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 15
      // 015: aload 0
      // 016: astore 16
      // 018: aload 1
      // 019: ifnull 081
      // 01c: dload 6
      // 01e: dconst_0
      // 01f: dcmpl
      // 020: aload 15
      // 022: ifnonnull 056
      // 025: goto 033
      // 028: ldc2_w 659802878073539264
      // 02b: lload 13
      // 02d: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: athrow
      // 033: ifeq 081
      // 036: goto 044
      // 039: ldc2_w 659802878073539264
      // 03c: lload 13
      // 03e: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: dload 8
      // 046: dconst_0
      // 047: dcmpl
      // 048: goto 056
      // 04b: ldc2_w 659802878073539264
      // 04e: lload 13
      // 050: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 15
      // 058: ifnonnull 07e
      // 05b: ifeq 081
      // 05e: goto 06c
      // 061: ldc2_w 659802878073539264
      // 064: lload 13
      // 066: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: fload 10
      // 06e: fconst_0
      // 06f: fcmpg
      // 070: goto 07e
      // 073: ldc2_w 659802878073539264
      // 076: lload 13
      // 078: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: ifgt 082
      // 081: return
      // 082: aload 1
      // 083: ldc2_w 661439483012378664
      // 086: lload 13
      // 088: invokedynamic Å (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_00BF5B; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: dup
      // 08e: astore 0
      // 08f: aload 15
      // 091: ifnonnull 0a6
      // 094: ifnull 0b3
      // 097: goto 0a5
      // 09a: ldc2_w 659802878073539264
      // 09d: lload 13
      // 09f: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: ldc2_w 657713216016270089
      // 0a9: lload 13
      // 0ab: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ifnonnull 0bf
      // 0b3: return
      // 0b4: ldc2_w 659802878073539264
      // 0b7: lload 13
      // 0b9: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ldc2_w 656153381433846167
      // 0c2: lload 13
      // 0c4: invokedynamic k (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w 661329631329617728
      // 0cc: lload 13
      // 0ce: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1060; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 0
      // 0d4: ldc2_w 657713216016270089
      // 0d7: lload 13
      // 0d9: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w 658020645662222541
      // 0e1: lload 13
      // 0e3: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1044; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: astore 17
      // 0ea: new org/joml/Matrix3x2f
      // 0ed: dup
      // 0ee: aload 16
      // 0f0: ldc2_w 655999582472975749
      // 0f3: lload 13
      // 0f5: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w 656070833395711332
      // 0fd: lload 13
      // 0ff: invokedynamic õ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: invokespecial org/joml/Matrix3x2f.<init> (Lorg/joml/Matrix3x2fc;)V
      // 107: astore 18
      // 109: aload 1
      // 10a: dup
      // 10b: dup2
      // 10c: ldc2_w 658536504843373587
      // 10f: lload 13
      // 111: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: i2f
      // 117: aload 0
      // 118: ldc2_w 662906981060937298
      // 11b: lload 13
      // 11d: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: i2f
      // 123: fdiv
      // 124: fstore 19
      // 126: ldc2_w 661111343063221844
      // 129: lload 13
      // 12b: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: i2f
      // 131: aload 0
      // 132: ldc2_w 659367497184322653
      // 135: lload 13
      // 137: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: i2f
      // 13d: fdiv
      // 13e: fstore 20
      // 140: ldc2_w 658536504843373587
      // 143: lload 13
      // 145: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: aload 1
      // 14b: ldc2_w 659732481642278492
      // 14e: lload 13
      // 150: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: iadd
      // 156: i2f
      // 157: aload 0
      // 158: ldc2_w 662906981060937298
      // 15b: lload 13
      // 15d: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: i2f
      // 163: fdiv
      // 164: fstore 21
      // 166: ldc2_w 661111343063221844
      // 169: lload 13
      // 16b: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 1
      // 171: ldc2_w 657893253044562692
      // 174: lload 13
      // 176: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: iadd
      // 17c: i2f
      // 17d: aload 0
      // 17e: ldc2_w 659367497184322653
      // 181: lload 13
      // 183: invokedynamic õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: i2f
      // 189: fdiv
      // 18a: fstore 1
      // 18b: fload 10
      // 18d: ldc2_w 661739838891416057
      // 190: lload 13
      // 192: invokedynamic Å (FJJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: istore 10
      // 199: dload 11
      // 19b: dconst_0
      // 19c: dcmpg
      // 19d: ifgt 22f
      // 1a0: new org/rusherhack/client/impl/render/C_511948
      // 1a3: dup
      // 1a4: ldc2_w 659114160820305279
      // 1a7: lload 13
      // 1a9: invokedynamic k (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 17
      // 1b0: ldc2_w 659931525084496402
      // 1b3: lload 13
      // 1b5: invokedynamic õ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: aload 17
      // 1bc: ldc2_w 655443190322830244
      // 1bf: lload 13
      // 1c1: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w 661038296458175436
      // 1c9: lload 13
      // 1cb: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_11231; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aload 16
      // 1d2: ldc2_w 655999582472975749
      // 1d5: lload 13
      // 1d7: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: aload 16
      // 1de: dload 2
      // 1df: dload 4
      // 1e1: dload 6
      // 1e3: dload 8
      // 1e5: ldc2_w 660926401857988746
      // 1e8: lload 13
      // 1ea: invokedynamic õ (Ljava/lang/Object;DDDDJJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 18
      // 1f1: dload 2
      // 1f2: dload 4
      // 1f4: fload 19
      // 1f6: fload 20
      // 1f8: iload 10
      // 1fa: dload 8
      // 1fc: fload 1
      // 1fd: dload 6
      // 1ff: fload 21
      // 201: invokedynamic accept (Lorg/joml/Matrix3x2f;DDFFIDFDF)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_779829.lambda$drawGraphicRectangle$6 (Lorg/joml/Matrix3x2f;DDFFIDFDFLnet/minecraft/class_4588;)V, (Lnet/minecraft/class_4588;)V ]
      // 206: invokespecial org/rusherhack/client/impl/render/C_511948.<init> (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_11231;Lnet/minecraft/class_332;Lnet/minecraft/class_8030;Ljava/util/function/Consumer;)V
      // 209: astore 0
      // 20a: aload 16
      // 20c: ldc2_w 655999582472975749
      // 20f: lload 13
      // 211: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 219: ldc2_w 662804220588952310
      // 21c: lload 13
      // 21e: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11246; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: aload 0
      // 224: ldc2_w 661856437351074919
      // 227: lload 13
      // 229: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: return
      // 22f: new org/rusherhack/client/impl/render/C_511948
      // 232: dup
      // 233: ldc2_w 657867016361153581
      // 236: lload 13
      // 238: invokedynamic k (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: aload 17
      // 23f: ldc2_w 659931525084496402
      // 242: lload 13
      // 244: invokedynamic õ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: aload 17
      // 24b: ldc2_w 655443190322830244
      // 24e: lload 13
      // 250: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ldc2_w 661038296458175436
      // 258: lload 13
      // 25a: invokedynamic Å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_11231; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: aload 16
      // 261: ldc2_w 655999582472975749
      // 264: lload 13
      // 266: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: aload 16
      // 26d: dload 2
      // 26e: dload 4
      // 270: dload 6
      // 272: dload 8
      // 274: ldc2_w 660926401857988746
      // 277: lload 13
      // 279: invokedynamic õ (Ljava/lang/Object;DDDDJJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: aload 18
      // 280: dload 2
      // 281: dload 4
      // 283: fload 19
      // 285: fload 20
      // 287: dload 6
      // 289: dload 8
      // 28b: dload 11
      // 28d: iload 10
      // 28f: fload 1
      // 290: fload 21
      // 292: invokedynamic accept (Lorg/joml/Matrix3x2f;DDFFDDDIFF)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_779829.lambda$drawGraphicRectangle$7 (Lorg/joml/Matrix3x2f;DDFFDDDIFFLnet/minecraft/class_4588;)V, (Lnet/minecraft/class_4588;)V ]
      // 297: invokespecial org/rusherhack/client/impl/render/C_511948.<init> (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_11231;Lnet/minecraft/class_332;Lnet/minecraft/class_8030;Ljava/util/function/Consumer;)V
      // 29a: astore 0
      // 29b: aload 16
      // 29d: ldc2_w 655999582472975749
      // 2a0: lload 13
      // 2a2: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 2aa: ldc2_w 662804220588952310
      // 2ad: lload 13
      // 2af: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11246; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: aload 0
      // 2b5: ldc2_w 661856437351074919
      // 2b8: lload 13
      // 2ba: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: return
   }

   private class_8030 н(double param1, double param3, double param5, double param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 03: ldc2_w 48775916728553
      // 06: lxor
      // 07: lstore 9
      // 09: aload 0
      // 0a: astore 13
      // 0c: aload 13
      // 0e: ldc2_w -356436662366320750
      // 11: lload 9
      // 13: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 1b: ldc2_w -346266090906748807
      // 1e: lload 9
      // 20: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332$class_8214; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: ldc2_w -357283887784206362
      // 28: lload 9
      // 2a: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: astore 12
      // 31: ldc2_w -343871362033464901
      // 34: lload 9
      // 36: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: dload 1
      // 3c: ldc2_w -343057916198485114
      // 3f: lload 9
      // 41: invokedynamic Å (DJJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: istore 0
      // 47: astore 11
      // 49: dload 3
      // 4a: ldc2_w -343057916198485114
      // 4d: lload 9
      // 4f: invokedynamic Å (DJJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: istore 14
      // 56: dload 1
      // 57: dload 5
      // 59: dadd
      // 5a: ldc2_w -357512209572016570
      // 5d: lload 9
      // 5f: invokedynamic Å (DJJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: istore 1
      // 65: dload 3
      // 66: dload 7
      // 68: dadd
      // 69: ldc2_w -357512209572016570
      // 6c: lload 9
      // 6e: invokedynamic Å (DJJ)I bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: istore 2
      // 74: new net/minecraft/class_8030
      // 77: dup
      // 78: iload 14
      // 7a: iload 1
      // 7b: iload 0
      // 7c: dup_x2
      // 7d: isub
      // 7e: iload 2
      // 7f: iload 14
      // 81: isub
      // 82: invokespecial net/minecraft/class_8030.<init> (IIII)V
      // 85: aload 13
      // 87: ldc2_w -356436662366320750
      // 8a: lload 9
      // 8c: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w -356366660473827469
      // 94: lload 9
      // 96: invokedynamic õ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w -344058590510776114
      // 9e: lload 9
      // a0: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: astore 0
      // a6: aload 12
      // a8: aload 11
      // aa: ifnonnull d8
      // ad: ifnull d7
      // b0: goto be
      // b3: ldc2_w -342504865500792617
      // b6: lload 9
      // b8: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: athrow
      // be: aload 12
      // c0: aload 0
      // c1: ldc2_w -356177433881644574
      // c4: lload 9
      // c6: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: areturn
      // cc: ldc2_w -342504865500792617
      // cf: lload 9
      // d1: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d6: athrow
      // d7: aload 0
      // d8: areturn
   }

   @Override
   public void begin(class_332 var1, IFontRenderer var2) {
      long var3 = b ^ 98689455209912L;
      Matrix3x2fStack var10002 = c<"õ">(var1, -694508768193330654L, var3);
      int var10004 = 2 & 5;
      boolean var10006 = true;
      c<"õ">(this, var1, var10002, var2, (boolean)var10004, -689773695765839156L, var3);
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
      long var9 = b ^ 1839616900488L;
      c<"õ">(
         c<"¢">(this, 8533339767880567539L, var9),
         c<"Å">(var1, 8528721843419090663L, var9),
         c<"Å">(var3, 8528721843419090663L, var9),
         c<"Å">(var1 + var5, 8532335004487697191L, var9),
         c<"Å">(var3 + var7, 8532335004487697191L, var9),
         8525701264840598722L,
         var9
      );
      int var10001 = c<"¢">(this, 8526678155542806164L, var9);
      int var10004 = 3 & 5;
      c<"º">(this, var10001 + (3 & 5), 8526678155542806164L, var9);
   }

   @Override
   public void queue(Runnable var1) {
   }

   @Override
   public void drawTriangle(double param1, double param3, double param5, double param7, float param9, int param10, int param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_779829.b J
      // 003: ldc2_w 37069432894339
      // 006: lxor
      // 007: lstore 12
      // 009: aload 0
      // 00a: astore 23
      // 00c: new org/joml/Matrix3x2f
      // 00f: dup
      // 010: aload 23
      // 012: ldc2_w 8676082788793533688
      // 015: lload 12
      // 017: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01c: ldc2_w 8676153360845098009
      // 01f: lload 12
      // 021: invokedynamic õ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: invokespecial org/joml/Matrix3x2f.<init> (Lorg/joml/Matrix3x2fc;)V
      // 029: astore 15
      // 02b: dload 7
      // 02d: ldc2_w 8675141423084885653
      // 030: lload 12
      // 032: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: dstore 7
      // 039: dload 5
      // 03b: ldc2_w 2.0
      // 03e: ddiv
      // 03f: ldc2_w 3.0
      // 042: ldc2_w 8674263051012942364
      // 045: lload 12
      // 047: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: dmul
      // 04d: ldc2_w 2.0
      // 050: dmul
      // 051: ldc2_w 3.0
      // 054: ddiv
      // 055: dstore 21
      // 057: dload 1
      // 058: dload 21
      // 05a: dload 7
      // 05c: ldc2_w 1.5707963267948966
      // 05f: dadd
      // 060: ldc2_w 8674636527294389479
      // 063: lload 12
      // 065: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: dmul
      // 06b: dadd
      // 06c: d2f
      // 06d: fstore 17
      // 06f: dload 3
      // 070: dload 21
      // 072: dload 7
      // 074: ldc2_w 1.5707963267948966
      // 077: dadd
      // 078: ldc2_w 8673001551155745649
      // 07b: lload 12
      // 07d: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dmul
      // 083: dsub
      // 084: d2f
      // 085: fstore 18
      // 087: dload 1
      // 088: dload 21
      // 08a: dload 7
      // 08c: ldc2_w 1.5707963267948966
      // 08f: dadd
      // 090: ldc2_w 2.0943951023931953
      // 093: dadd
      // 094: ldc2_w 8674636527294389479
      // 097: lload 12
      // 099: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: dmul
      // 09f: dadd
      // 0a0: d2f
      // 0a1: fstore 19
      // 0a3: dload 3
      // 0a4: dload 21
      // 0a6: dload 7
      // 0a8: ldc2_w 1.5707963267948966
      // 0ab: dadd
      // 0ac: ldc2_w 2.0943951023931953
      // 0af: dadd
      // 0b0: ldc2_w 8673001551155745649
      // 0b3: lload 12
      // 0b5: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: dmul
      // 0bb: dsub
      // 0bc: d2f
      // 0bd: fstore 20
      // 0bf: dload 1
      // 0c0: dload 21
      // 0c2: dload 7
      // 0c4: ldc2_w 1.5707963267948966
      // 0c7: dadd
      // 0c8: ldc2_w 4.1887902047863905
      // 0cb: dadd
      // 0cc: ldc2_w 8674636527294389479
      // 0cf: lload 12
      // 0d1: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: dmul
      // 0d7: dadd
      // 0d8: d2f
      // 0d9: fstore 0
      // 0da: dload 3
      // 0db: dload 21
      // 0dd: dload 7
      // 0df: ldc2_w 1.5707963267948966
      // 0e2: dadd
      // 0e3: ldc2_w 4.1887902047863905
      // 0e6: dadd
      // 0e7: ldc2_w 8673001551155745649
      // 0ea: lload 12
      // 0ec: invokedynamic Å (DJJ)D bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: dmul
      // 0f2: dsub
      // 0f3: d2f
      // 0f4: fstore 16
      // 0f6: fload 17
      // 0f8: fload 19
      // 0fa: fload 0
      // 0fb: ldc2_w 8671559664184266897
      // 0fe: lload 12
      // 100: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w 8671559664184266897
      // 108: lload 12
      // 10a: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: f2d
      // 110: dstore 1
      // 111: fload 18
      // 113: fload 20
      // 115: fload 16
      // 117: ldc2_w 8671559664184266897
      // 11a: lload 12
      // 11c: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w 8671559664184266897
      // 124: lload 12
      // 126: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: f2d
      // 12c: dstore 3
      // 12d: fload 17
      // 12f: fload 19
      // 131: fload 0
      // 132: ldc2_w 8671922760120419688
      // 135: lload 12
      // 137: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w 8671922760120419688
      // 13f: lload 12
      // 141: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: f2d
      // 147: dstore 7
      // 149: fload 18
      // 14b: fload 20
      // 14d: fload 16
      // 14f: ldc2_w 8671922760120419688
      // 152: lload 12
      // 154: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w 8671922760120419688
      // 15c: lload 12
      // 15e: invokedynamic Å (FFJJ)F bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: f2d
      // 164: dstore 21
      // 166: dload 7
      // 168: dload 1
      // 169: dsub
      // 16a: dstore 7
      // 16c: dload 21
      // 16e: dload 3
      // 16f: dsub
      // 170: dstore 21
      // 172: new org/rusherhack/client/impl/render/C_511948
      // 175: dup
      // 176: ldc2_w 8671100144355058009
      // 179: lload 12
      // 17b: invokedynamic k (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w 8673817427880988185
      // 183: lload 12
      // 185: invokedynamic Å (JJ)Lnet/minecraft/class_11231; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: aload 23
      // 18c: ldc2_w 8676082788793533688
      // 18f: lload 12
      // 191: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 23
      // 198: dload 1
      // 199: dload 3
      // 19a: dload 7
      // 19c: dload 21
      // 19e: ldc2_w 8669748684652304887
      // 1a1: lload 12
      // 1a3: invokedynamic õ (Ljava/lang/Object;DDDDJJ)Lnet/minecraft/class_8030; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: aload 15
      // 1aa: fload 17
      // 1ac: fload 18
      // 1ae: dload 5
      // 1b0: fload 9
      // 1b2: iload 10
      // 1b4: iload 11
      // 1b6: fload 19
      // 1b8: fload 20
      // 1ba: fload 0
      // 1bb: fload 16
      // 1bd: invokedynamic accept (Lorg/joml/Matrix3x2f;FFDFIIFFFF)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_779829.lambda$drawTriangle$3 (Lorg/joml/Matrix3x2f;FFDFIIFFFFLnet/minecraft/class_4588;)V, (Lnet/minecraft/class_4588;)V ]
      // 1c2: invokespecial org/rusherhack/client/impl/render/C_511948.<init> (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_11231;Lnet/minecraft/class_332;Lnet/minecraft/class_8030;Ljava/util/function/Consumer;)V
      // 1c5: astore 9
      // 1c7: ldc2_w 8669533989977017041
      // 1ca: lload 12
      // 1cc: invokedynamic Å (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: aload 23
      // 1d3: ldc2_w 8676082788793533688
      // 1d6: lload 12
      // 1d8: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: checkcast org/rusherhack/client/api/accessors/render/IMixinGuiGraphics
      // 1e0: ldc2_w 8669420058543782795
      // 1e3: lload 12
      // 1e5: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11246; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: aload 9
      // 1ec: ldc2_w 8670086366738890010
      // 1ef: lload 12
      // 1f1: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: astore 14
      // 1f8: aload 14
      // 1fa: ifnull 232
      // 1fd: ldc2_w 8673713540156678902
      // 200: lload 12
      // 202: invokedynamic Å (JJ)Z bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: ifeq 227
      // 20a: goto 218
      // 20d: ldc2_w 8670872159044434877
      // 210: lload 12
      // 212: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: athrow
      // 218: bipush 0
      // 219: goto 228
      // 21c: ldc2_w 8670872159044434877
      // 21f: lload 12
      // 221: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: athrow
      // 227: bipush 1
      // 228: ldc2_w 8673299990998890662
      // 22b: lload 12
      // 22d: invokedynamic Å (ZJJ)V bsm=org/rusherhack/client/impl/render/C_779829.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: return
   }

   @Override
   public void begin(Matrix3x2fStack var1, IFontRenderer var2) {
      long var3 = b ^ 1378229545995L;
      int var5 = (int)c<"õ">(
         c<"¢">(c<"k">(-6346073796688378014L, var3), -6354121982490353995L, var3),
         c<"õ">(c<"k">(-6346073796688378014L, var3), -6347296373025629247L, var3),
         -6345772321567034116L,
         var3
      );
      int var7 = (int)c<"õ">(
         c<"¢">(c<"k">(-6346073796688378014L, var3), -6354121982490353995L, var3),
         c<"õ">(c<"k">(-6346073796688378014L, var3), -6347296373025629247L, var3),
         -6352615754332733436L,
         var3
      );
      class_332 var10001 = new class_332(c<"k">(-6346073796688378014L, var3), c<"¢">(this, -6351425737368766848L, var3), var5, var7);
      int var10006 = 3 & 5;
      c<"õ">(this, var10001, var1, var2, (boolean)(3 & 5), -6350577970843593857L, var3);
   }

   @Override
   public void flushQueue() {
   }

   @Override
   public void drawRoundedRectangle(double var1, double var3, double var5, double var7, double var9, float var11, int var12, int var13) {
      long var14 = b ^ 31328208702149L;
      Matrix3x2f var16 = new Matrix3x2f(c<"õ">(c<"¢">(this, 81520664733433278L, var14), 81590685150131551L, var14));
      C_511948 var18 = new C_511948(
         c<"k">(82556897709964517L, var14),
         c<"Å">(79282718614042463L, var14),
         c<"¢">(this, 81520664733433278L, var14),
         c<"õ">(this, var1, var3, var5, var7, 78566386594291889L, var14),
         var14x -> {
            long var15 = b ^ 68415120909475L;
            ExtBufferBuilder var18x;
            c<"õ">(var18x = (ExtBufferBuilder)var14x, var16, (float)var1, (float)(var3 + var7), -1190344055425887155L, var15);
            c<"õ">(var18x, 0.0F, 0.0F, -1189402313446805494L, var15);
            c<"õ">(var18x, (float)var5, (float)var7, -1205947500423513542L, var15);
            c<"õ">(var18x, (float)var9, -1206571219297981507L, var15);
            c<"õ">(var18x, var11, -1191264946292769429L, var15);
            c<"õ">(var18x, var12, -1191375402790577801L, var15);
            c<"õ">(var18x, var13, -1190232336762435917L, var15);
            c<"õ">(var18x, var16, (float)(var1 + var5), (float)(var3 + var7), -1190344055425887155L, var15);
            c<"õ">(var18x, (float)var5, 0.0F, -1189402313446805494L, var15);
            c<"õ">(var18x, (float)var5, (float)var7, -1205947500423513542L, var15);
            c<"õ">(var18x, (float)var9, -1206571219297981507L, var15);
            c<"õ">(var18x, var11, -1191264946292769429L, var15);
            c<"õ">(var18x, var12, -1191375402790577801L, var15);
            c<"õ">(var18x, var13, -1190232336762435917L, var15);
            c<"õ">(var18x, var16, (float)(var1 + var5), (float)var3, -1190344055425887155L, var15);
            c<"õ">(var18x, (float)var5, (float)var7, -1189402313446805494L, var15);
            c<"õ">(var18x, (float)var5, (float)var7, -1205947500423513542L, var15);
            c<"õ">(var18x, (float)var9, -1206571219297981507L, var15);
            c<"õ">(var18x, var11, -1191264946292769429L, var15);
            c<"õ">(var18x, var12, -1191375402790577801L, var15);
            c<"õ">(var18x, var13, -1190232336762435917L, var15);
            c<"õ">(var18x, var16, (float)var1, (float)var3, -1190344055425887155L, var15);
            c<"õ">(var18x, 0.0F, (float)var7, -1189402313446805494L, var15);
            c<"õ">(var18x, (float)var5, (float)var7, -1205947500423513542L, var15);
            c<"õ">(var18x, (float)var9, -1206571219297981507L, var15);
            c<"õ">(var18x, var11, -1191264946292769429L, var15);
            c<"õ">(var18x, var12, -1191375402790577801L, var15);
            c<"õ">(var18x, var13, -1190232336762435917L, var15);
         }
      );
      c<"õ">(c<"õ">((IMixinGuiGraphics)c<"¢">(this, 81520664733433278L, var14), 74813333546762957L, var14), var18, 77801810031330396L, var14);
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 71842664135236L;
      return c<"¢">(this, -1033731989699614676L, var1);
   }

   @Override
   public void begin(Matrix3x2fStack var1) {
      long var2 = b ^ 56808197284140L;
      c<"õ">(this, var1, c<"k">(3096758970280390051L, var2), 3094094342882658849L, var2);
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14937;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_779829", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_779829" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 15;
               case 2 -> 47;
               case 3 -> 39;
               case 4 -> 23;
               case 5 -> 60;
               case 6 -> 28;
               case 7 -> 9;
               case 8 -> 63;
               case 9 -> 40;
               case 10 -> 2;
               case 11 -> 29;
               case 12 -> 32;
               case 13 -> 62;
               case 14 -> 35;
               case 15 -> 17;
               case 16 -> 12;
               case 17 -> 41;
               case 18 -> 22;
               case 19 -> 14;
               case 20 -> 3;
               case 21 -> 26;
               case 22 -> 18;
               case 23 -> 45;
               case 24 -> 49;
               case 25 -> 27;
               case 26 -> 34;
               case 27 -> 51;
               case 28 -> 57;
               case 29 -> 13;
               case 30 -> 59;
               case 31 -> 1;
               case 32 -> 50;
               case 33 -> 6;
               case 34 -> 25;
               case 35 -> 5;
               case 36 -> 7;
               case 37 -> 0;
               case 38 -> 33;
               case 39 -> 58;
               case 40 -> 56;
               case 41 -> 8;
               case 42 -> 4;
               case 43 -> 11;
               case 44 -> 48;
               case 45 -> 53;
               case 46 -> 54;
               case 47 -> 21;
               case 48 -> 19;
               case 49 -> 37;
               case 50 -> 55;
               case 51 -> 43;
               case 52 -> 16;
               case 53 -> 38;
               case 54 -> 24;
               case 55 -> 10;
               case 56 -> 31;
               case 57 -> 46;
               case 58 -> 36;
               case 59 -> 61;
               case 60 -> 44;
               case 61 -> 52;
               case 62 -> 20;
               default -> 42;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "\u0010+U\u0001\u001b\u0012\u0010+B]\u0017\u001d\n`BC\u0017\b\r\u0011\u0015\u001aNC";
      h[1] = int.class;
      i[1] = "java/lang/Integer";
      h[2] = "\u0003\u001b'r\u001b\u0004\u0001\u0005n\u0011\u0010\u001f\u001e\u00008o\tY\n\n";
      h[3] = float.class;
      i[3] = "java/lang/Float";
      h[4] = "4\u001bkD\u0005#(\u0001i\u0018\u001f78\u0002\"\t\u001b?>\u0007xD\u0016&2Gm\t\u00143(\u001ac\u0018\u0004x)\fb\u000e\u0012$u A\u0003\u000f?5.y\u00030$:\u0019d\u0003\u0014%";
      h[5] = "\u0010aDs/\u0011\u0010aS/#\u001e\n*S1#\u000b\r[\u0001lpLH";
      h[6] = "8\u001d\u000f3\u0011\u00153\u0012\u001e|r\u0018&\u0014";
      h[7] = double.class;
      i[7] = "java/lang/Double";
      h[8] = "rm]n\u0018!nw_2\u00025~t\u0014#\u0006=xqNn\u00039ms\u00142\u000f:yzHnр";
      h[9] = "\u0011=$c}\u0005\u0011=3?q\n\u000bv3!q\u001f\f\u0007h}#\\";
      h[10] = "05dA8t05s\u001d4{*~s\u00034n-\u000f!^g.o";
      h[11] = "\f4SQ\n{\f4D\r\u0006t\u0016\u007fD\u0013\u0006a\u0011\u000e\u0016NU&V";
      h[12] = void.class;
      i[12] = "java/lang/Void";
      h[13] = "C\u001b\u0017Ww\u007fH\u0014\u0006\u0018\u0010\u007fE\u001f\u0006W5@]\u001b\u0015S\u001ckJ\u001f\u0011B0|G";
      h[14] = ";0\u0006im''*\u00045w37)O$s;1,\u0015iv?$.O5z<0'\u0013i\u0380";
      h[15] = "bE\r|2\u000b\u0017e\u0006s#Dj}\u0015t*\r\u0002";
      h[16] = "lP!SB9lP6\u000fN6v\u001b6\u0011N#qjfN\u001d";
      h[17] = "\u0013={Q+\u0019\u0011#22 \u0002\u000e&dL9D\u001a\u001ch\u001e\"\u001d";
      h[18] = "\f0\n\u001e\u000f^\u0010*\bB\u0015J\u0000)CS\u0011B\u0006,\u0019\u001e\u0014F\u0013.CB\u0018E\u0007'\u001f\u001e-B\u0013'\u0001Y\u0013N.#\u0003Q\u001aN\u0011";
      h[19] = "\u0004(\f!?6\r&\u000fh|;\u000b&\u001bja=I7\b\u007f75\u000e)\u0004!\u0000<\t#\u0004}\u00020\u0017\"\rf<<";
      h[20] = "itFu`\u0014unD)z\u0000em\u000f6{\u0019oh\u000f?g\u0002m(d#f#s`G>`#soM?w\u0013";
      h[21] = "4[Ku1\u0000(AI)+\u00148B\u00028/\u001c>GXuɘ";
      h[22] = "7K1\u0001\u000bV7K&]\u0007Y-\u0000&C\u0007L*q|\u0017R\u0007";
      h[23] = "%0\u001boWr%0\f3[}?{\f-[h8\n^q\f+";
      h[24] = "\u007fR3E'`\u007fR$\u0019+oe\u0019$\u0007+zbhuR|9";
      h[25] = ")\u0015\u0010^k\u0002)\u0015\u0007\u0002g\r3^\u0007\u001cg\u00184/U@2_";
      h[26] = "\u0006eZ{2F\u001a\u007fX'(R\n|\u00136,Z\fyI{!C\u00009O0.W\fe\u001322R\u0019\u007fT6nz.e\\%(Z\n";
      h[27] = "\u0015y\f/VA\u001cw\u000ff\u0015L\u001aw\u001bd\bJXb\u0004yO[\u0004s\u0012/|^\u0003B\u0004yO[\u0004s7h^Y";
      h[28] = "b\u00170\u0013n&b\u0017'Ob)x\\'Qb<\u007f-u\u000f2|;";
      h[29] = "RI$\u000b:{RI3W6tH\u00023I6aOsa\u0015`+\u0005";
      h[30] = "Xq6\u001b=^Xq!G1QB:!Y1DEKq\u0004`";
      h[31] = "\u001b\u0004~Oh\u0010\u0007\u001e|\u0013r\u0004\u0017\u001d7\u0002v\f\u0011\u0018mOs\b\u0004\u001a7\u0013\u007f\u000b\u0010\u0013kOԹ";
      h[32] = "[K\u0011SO<GQ\u0013\u000fU(WRX\u001eQ QW\u0002ST$DUX\u000fX'P\\\u0004SɃ";
      h[33] = "K&QvSJW<S*I^G?\u0018;MVA:Bv@OMzq4N]E8E";
      h[34] = "\u0018uF\u001c\b\u001a\u0004oD@\u0012\u000e\u0014l\u000fQ\u0016\u0006\u0012iU\u001c\u001b\u001f\u001e)SW\u0014\u000b\u0012u\u000fT\u0015\u0001\u0003)ht\u0015\u0001\u0003UD\\\u001e\n\u0005bS";
      h[35] = boolean.class;
      i[35] = "java/lang/Boolean";
      h[36] = "~re\u0007Q\"~rr[]-d9rE]8cH \u0018\u000ey(";
      h[37] = "\nU<A(I\nU+\u001d$F\u0010\u001e+\u0003$S\u0017oy^s\u0018P";
      h[38] = "i\u0019Wj>``\u0017T#}mf\u0017@!`k$\u0005C7'jg\u0005\u0014\u00166an\u0013H\u0017*|~\u0013W";
      h[39] = "0zyW<h9tz\u001e\u007fe?tn\u001cbc}wa\u001f7b!f:>!r\u0011`r\u001f4u\u0000y}\u001a4";
      h[40] = "M@Gz\u001a4QZE&\u0000 AY\u000e7\u0004(G\\Tz\t1K\u001cU \u0001-Q\u001cO6\u0002$AFSz8-CKE&%$QAA3\r";
      h[41] = "\u000f\u000f\u000f\u00006<\u0004\u0000\u001eOK$\u0017\u0007\u0017\u0006";
      h[42] = "hKp\u007fOhhKg#Cgr\u0000g=Cruq5`\u001477";
      h[43] = "[c;)Z@Gy9u@TWzrdD\\Q\u007f()Ϭ";
      h[44] = "eRU^GMeRB\u0002KB\u007f\u0019B\u001cKWxh\u0010@\u001e\u0015";
      h[45] = "2 ns\u0006\u00122 y/\n\u001d(ky1\n\b/\u001a)hXI";
      h[46] = "u;1\u001f~pu;&Cr\u007fop&]rjh\u0001v\u0002!=x2$B`F#lt\u0005";
      h[47] = "WR\u0017\u001et\\WR\u0000BxSM\u0019\u0000\\xFJhW\u0005 \f";
      h[48] = "0(=q\u0011\u0000. '>s\u001c)=";
      h[49] = "S \u001c83{X/\rwRuS$\t-";
      h[50] = "Wm\u001c;\\<Wm\u000bgP3M&\u000byP&JW_\"\u0007";
      h[51] = "\u0012`w\u0017f7\u0012``Kj8\b+`Uj-\u000fZ;\u00003";
      h[52] = "q\u001a~aa\u000eq\u001ai=m\u0001kQi#m\u0014l ;~:^(";
      h[53] = "3$rs{)3$e/w&)oe1w3.\u001e2k'x";
      h[54] = "GL9j&tGL.6*{]\u0007.(*nZvyqr*\rJ!%8nv\u001dx}s";
      h[55] = "ua\u0003Qi\u000bua\u0014\re\u0004o*\u0014\u0013e\u0011h[DM3";
      h[56] = "\u0010\u00113?S\u0013\f\u000b1cI\u0007\u001c\bzrN\u0014\u001aM'tU\u0012\u0016\r3?r\u0003\u000b\u0017=\u007fF";
      h[57] = "FKlz&qFK{&*~\\\u0000{8*k[q+ey";
      h[58] = "xJ\u0015\u0001\u001d6dP\u0017]\u0007\"tS\\L\u0003*rV\u0006\u0001\u0006.gT\\]\n-s]\u0000\u0001Ğ";
      h[59] = "j]C*FR?DD6\u007f]=Sa;\u001eh=IB+\u0005i,FR+\u007f\t4ML<\u0001\u000e?KOF";
      h[60] = "wDy:\u0011uvR#=\u007fՇ\u001a\u001a\u007f0\u0000pjAy.\u001aO";
      h[61] = "wM\tNG\f6\f\nKyQ29IT\u001d\\(\u0015[5\u001eS/\rR[\bN.C4";
      h[62] = "m?\ntWou=\f,j`dy\u0013,\u0006R3?BwR\u0005vzHp\u000ew9c\u000e-j";
      h[63] = "\u0002\u0018\"'HY\u000b\u0015})8Z\u0016U~$ThD\u0015.z\u0007?KSf|\u0002GK\u0014# 8";
      h[64] = "s:AZ\u0002\u00132{B_<КM9\u001e\u001cLT-|\u001c]@/pfAQGO5d\u0000]<\u0012/9\fZ\\W-x\u0000!\u0001Mpt\u0007ADO1x|\u001f]\u0015$|\u0013\u0010UN(\u0004";
      h[65] = ":`&HP*g2b\\;#huxCW\u0011:1)\u001c\u0003Fdy}NQ;jl\u007fG;$hy~^\n887%$\u0004/;esHY}\u007fq\u0018";
      h[66] = ";8x\u0018 d>af\n\u001b:7$F3u;!5kt\"9='(\u0004y?#=\u0017";
      h[67] = "_`+nTj\u0010ym30}Mcp2\\O\u001a$(m\u000b\u0018\u0019&/hHeC |6\n\u0018";
      h[68] = "tcn,JXzp\u007fERGkqx)`\u0010- &~7\u0010ya ([\u0013,lxE\rDg.r)\u000e\u0011jv\u001f&E[~lm(VJ\u0017";
      h[69] = "xz0wO6,fpv\"ɉIi(\"P 'q~&A]";
      h[70] = "icFx \u0017qa@ \u001d\u0018`%_ q*4d\u0004~\u001d\u0012af^xz\u0010waGG";
      h[71] = "#\u0018D[\u0007X}\u0004[[6\u0558G\u001fFXZSv\u001a\u001fFHh\"\u0014TP\n\u000b$\u0005_\u00076";
      h[72] = "\u000bqr\u000eR?J0q\u000bl˩5t+\u0017\u000eyKs \u0011\r";
      h[73] = "xB4n\u001ac{\u00152{qh\u007fYim\u001dZ.\u00192:I\r\"_q5Ku\"\u00184iq";
      h[74] = "3A\u0014`5T<IOlM^`\\Nn!l2\u0019\u00133v;4@\u0014dt\n}\u001d\u00159M\u0005l\u001aGq\"\ndAK\t";
      h[75] = "#2M!\u0004T(t\u000f4uL 2\u0012(\u0019~swIvJ)w \u0002p\u0018Etu\u000f(u\u0010!)\rp\u0005K'7\u0017O";
      h[76] = "l;6e\u001e*s\"zt!.|\"*iM\u001c-b{3!r}951Q){'/\u000e";
      h[77] = "\\\u0001Y,#T[\n_/YO\n\u0019[)5}X]\nwh*WX\n7f\u0017\u001d^\u00067Y\u001a\u001d\u001d\u0004t!\u001aZXXN";
      h[78] = "/s[h\u000een2Xm0Ǝ\u00115\u0002i]#+)\u001f~\f";
      h[79] = "L<-6^]\u0003%kk:J^?vjVx\tx.5\u0002/\nzy7\\E\n8\u007f4P/";
      h[80] = "5V& NYt\u0017%%p\f\u000bY\u007fe\u0000\biW|8\u001fe:\f%+\u001d\u00074\u000fx4p";
      h[81] = "\u000eZ4\t\nuACrTnb\u001cYoU\u0002PK\u001e7\nW\u0007H\u001c`\b\bmH^f\u000b\u0004\u0007";
      h[82] = "P4GRi\u0019_!\u0006\u0005T\u0019]1[X8+\u000ft\u0005\u0002e|Q=^U>\u0001_(\\\\T";
      h[83] = "[xY\u000eL\fS!I\u001fsŘ0s^\u0017\u0017\u000e@}C\u001b\u000e";
      h[84] = "M+<$(c\fj?!\u0016Ăsik>(9\t/o5+";
      h[85] = "9qJ0\"#;uJwD˳D2\u000ev<p\u007f!\ro:\u001f8vIq+$+uPwD";
      h[86] = "Y=\u000b]k\u007f\u0007$\u0006G\u0017`Y+v\u0016mu\u0000}\u000e\u0016*0\\G";
      h[87] = "8d\u0003\u001a b$y\u0014KZ=-|\u0019\u00106\u000f\u007f8IHkXpz\u0001H` p=D\u0014Z";
      h[88] = "\u001f}\u001cm\r\u0014\u0004&\u001en`I\fg\u00003\f{X&[i_,\\y]$\u001bL\u0019{\u001c(`\u0015\r|\u001fk\u0010N\u000bb\u0005T";
      h[89] = "q)M\u0010;<l\u007f@\u0012RiqnMH>['#\u0011\u0016o\f%~JPm|~xTJRoncDR a}r-";
      h[90] = "@yatk#\u0005s{s\u0014v\u001dp\u0018rzcC{tq/n\u001b\u0016\"&d,\u0011z!sit|,v8+~\u0010/#5s\u0013";
      h[91] = "c{#*\u001bX~-.(r\rc<#r\u001e?1}y$Bh4.3*\u001f\u00047{>rr\u000b|1*h\u0000\u0005o C";
      h[92] = "\f3\r\u0010\u007f\"Mr\u000e\u0015A֔2gWV%u\\d\u0000P0\u001eYg]Zzf\u000e|T\u0011AxHpK\u00173&Q}Qk&}TsV\u00050`U=0[;f\r7H[|#Q\r";
      h[93] = "tZ_AoYlXY\u0019R]q\rB\u0012\u0005\n/_\u001c~k\tu\\E\u0013(K.\u0004L";
      h[94] = "{6a\u001dSSsoq\flò\u0010=f\u0004\bQ`3{\b\u0011";
      h[95] = "e\u0017!l\u0013\b`\u0012caN5̥+b \fE9\u0016g%NHd";
      h[96] = "\ri$c/<L('f\u0011ȏ30z~of]&g\u007f!";
      h[97] = "M-\\k4M\u00184[w\rV\u001a#i`v@w4[j<\u0016\u000fc@cw-G%I87UGb\fd\r";
      h[98] = "=Npyd9%Lv!Y=8\u0019m*\u000ejfN8F`h&\u0012378*?\u001b2";
      h[99] = "Mp\u001fx+ME)\u000fi\u0014ƅ&{\u0018apOVu\u0005mi";
      h[100] = "\u000eG\u00012yp\u001dW\u0005;G/\u0010(\u000f$',AS\u0019$<)~Y\u001a #w\u0005O\u001a;&H\u000fL\u001e$x3\u0019L\u0005!G9\u001aH\u001a\u007f</\u001aS\u001f@6,\u001eLA; ,\u0005I~1#(\u001a\u0017\u0005'#3\u001f(\u000e/8:@\u0010\u001d?<3~";
      h[101] = "V\f/\u001a_&N\u000e)Bb)_J6B\u000e\u001b\u000b\u000bj\u001cb>\u000f\u000b-O\u0012%[\u000f-%";
      h[102] = "Q;\u0004/B<B8Vx;hS7\u000f%l;\fj[r;jT;\u000f.KdI7\u0016";
      h[103] = "\fd\bB'GIn\u0012EX\u0012Y{qD6\u0007\u000ff\u001dGc\nW\u000bK\u0010(H]gHE%\u001001\u001f\u000eg\u001a\\2J\u0003?w";
      h[104] = "MI7\fYVP\u001f:\u000e0\u0003M\u000e7T\\1\u001fJg\n\rf\u0019\u0012m^\tWPOl\u00030\\N\u0002h^\\_\u001b\u000f03\n\bPM:_\t]]\u0015WPB\u0017I\u000f%^Q\u0006 ";
      h[105] = "Zy-T\\\u0004G/ V5NJ9-\u0006OT^).GNYK\u00050\u0017QUQ/\u0006\fQSMBt\u0007RK\b2/\u0001LQ7!?\u001a\\IE/,\u000b5";
      h[106] = "\u0014\u0001U2_r\u0015\u0017\u000f51ҝy_S8Nw\t\u0004U&TH";
      h[107] = "\u001a()\u0002CVO1.\u001ezYM&\u001f\u0005\u001bM[=>5\u0006_K9D\u0011ATN*>\u0013D\u000b\u001dZ";
      h[108] = "L+<Wu>\rj?RKh\u001fz`JKh\u0015(eG%kB.p,-x\u000fn}^sa\u0002t\u0001\u001c1zM/y\u001cv?\u0011\u0015";
      h[109] = "cB^fi\u000b`\u0015Xs\u0002\u0000dY\u0003en25\u0019X=3e0I\u0004}=\u0015kO\u001ag\u0002\\eB\u001c=r\u0007c\\\u0006\u0002;\tnZ\\r`\u000fp@c;n\u0002v\u001a\u0013`h\u001cl%SxzZ3]S??\u0006\t";
      h[110] = "\u0003\u0018P%^gF\u0012J\"!2^\u0011)$CjO\fIaA+Cw\u0014{\u001c'D\u0017Qy]+?JK$Q,_\u000fIe]W";
      h[111] = "\u0007IL{\u001a\u0002\u0002\u0010Ri!\\\u000bU|vMO\u0006)\u001a{FLYYA}XVf";
      h[112] = "Df4>U\u0000\u0005'7;kՎz!8y\u000fL\u001c(5&\u0001";
      h[113] = "iV+\u0002{j|\nq\u0000\u0017/\u0012\u001b\"\u001fol)\b!\u0006i\u0003n_e\u0018x8}\\|\u001e\u0017";
      h[114] = "\u000f05H8M\u000e&oOVчb8&G'\u0010\u00106/K=w";
      h[115] = "X/<$b\n]lnv+1ƅ\u00145|=O\u0007z#a<\u0001a$(gd\u000b\u0019$o\"81";
      h[116] = "\u001c)d\u001c%\u0004\u0014pt\r\u001a\u0558w\"c\u0005~\u0006\u0007,~\tg";
      h[117] = "bf\u000eZ$2g?\u0010H\u001flnz![~lcza\u000fsd|9\u0011Tuzf\u0006";
      h[118] = "1L~N!\btFdI^ClE\u0007O<\u0005}Xg\n>Dq#:\u0010cHvC\u007f\u0012\"D\r";
      h[119] = "KPsV\u0004\u000eIFtO;\fI@,PW>\u0018\u0002u\u0006;\u0006]^=PI\bTR'7[\u0010XQqRT\u0005\u0019\u0006L";
      h[120] = "3x<R\u001d\u001d6;n\u0000T&ϑC5\nBXl-#\u0017C\u0016\n";
      h[121] = "59\u0018a\u0019\ttx\u001bd'_fhD|'^aj\u0014!_\tzc_\u001aAOv|Yh\u001fV{f%*]M4=]*\u001a\bh\u0007";
      h[122] = "#\t\u001a<_L~[^(4Eq\u001cD7Xw#X\u0014a\u0005 #\t\u001a<_L~[^(4";
      h[123] = "7W\u000301`v\u0016\u00005\u000fӟ\tPR,pcy\u000bT2j";
      h[124] = "\u000ex[A)O\u0013.VC@\u0005\u001e8[\u0013:\u001f\n(XR;\u0012\u001f\u0007\\\u0015)\u001b($\\\u0004,\u007fY-KA-\u0013ZxF\u0019@E\r3\u0004\u0013,FX>\\~#\r\u0012*F\f-\u001e\u0003C";
      h[125] = ",\u0016'#p\u00061@*!\u0019S,Q'{ua{\u0017v%\"6{C7#tZx\u0016:{\u0019\f/]xqu\u000fzP \u001czD0D:ntW!-";
      h[126] = "|i_\"7\u0010y0A0\fNpu`\tbOfdLN5Mzv\u000f>nKdl0";
      h[127] = "6kQ8\u0017Zn)H1\u0016+j=R>JGXn\u001en\u001d\u0010\u000f-K\"F\u0014n2RnW+22\u0013.VKw0R\"-";
      h[128] = "WR\u0018~\u0002\u0016\u0012X\u0002y}]\u0012G\u001dB@DVM\u001a\"\u0005F\u0017Aa\u007f\u001f\u001b\u001bF\u0001:\u001dZ\u0017=";
      h[129] = "A\b\no=\u0017\\^\u0007mT]QH\n=.GEX\t|/JPi\u0003<5ZW3P>$\u0018A_Sk)@,P\u0018!=Z^^\u000b0T";
      h[130] = "\u001eSrY\f1XWyZj.\u000fEs\u0000\u0006\u001c]\u0003\"ZVKRCkXP3R\u0004.\u0004j";
      h[131] = "3\bwoU\u0012+\nq7h\u001d:Nn7\u0004/m\b0`Sx*Wr;W\u00195N>*h";
      h[132] = "4-gjCXuldo}Ы\nu l\u0006\u0018x+9a\u001c";
      h[133] = "\f\u001cK\u0000&^M]H\u0005\u0018ȧ2E\u0015\u001df\u0004\\S\b\u001c(";
      h[134] = "m^hh;5o[7;K*\u007f\u0019ja'\u0018-]:8pO,\u00040o3 #\fkcK";
      h[135] = "ScSfcB[:Cw\\Ђ8hT\u007f8@HfIs!";
      h[136] = "xQ<|#-=[&{\\t.EE}> 4E%8<a8>x\"am?^=  aD";
      h[137] = "\n\u0005;\\V%\u0002\\+MiƢa\u000e<E\r'\u0011\u0000!I\u0014";
      h[138] = "#\u0001XyCk>WU{*!3AX+P;'Q[jQ62vY#G=5[_ Q[tTHyG7w\u0001E!*a J\u0007+FbuG_FI)?SE4G:.:";
      h[139] = "u,9\u000bS\tnw;\b>Tf6%URf2w~\u0002\u000216(xBEQs*9N>\bg-:\rNSa3 2";
      h[140] = "\u0013\f\u0001\r\\DRJN_&Z\u0007\u000f%\\OY\u0007\t0[I5\u0010LFDMD[\u001aOQ&";
      h[141] = "gf,\u0005@,\"l6\u0002?w<rU\u0004]!+r5A_`'\th[\u0002l i-YC`[";
      h[142] = "4LVGeP,NP\u001fX_=\nO\u001f4miK\u0011AXH/\u0004CC1Qj\bJx";
      h[143] = "M'\r5/!E~\u001d$\u0010˅&,\n,t#V\"\u0017 m";
      h[144] = " TDZyt.GU3ak?FR_S9{\u0016\f\u000e\u0004?#\u001cX\n5v~\u001d\u00053>h3\u0019X_==>A5\tjv|KY\n?{$&VAuo>TXRd\u0006";
      h[145] = "u)n O*+0c:32~<r=32tnw0]1#hb[\u0003\"kl)#\u0003e.0\u0013";
      h[146] = "u58\u001a9\u0012z yM\u0004\u0012x0$\u0010h *qxG8ww!4\u0011~FkqzJ\u0004";
      h[147] = "[1pvV\u001dG,g',BN)j|@p\u001cm:*\u0014'Yj2cGV\u0012<;v,\u0017Y-5!T\u0017\u001ehi\u001b";
      h[148] = "\u0005,hA34@&rFLoT\"u}qf\u00043j\u001d4dE?\u0011@.9I8q\u0005,xEC";
      h[149] = "\u007fS\u001b!]\u0019:Y\u0001&\"U$f\u000bqC@%Gb @\u00143G\u0002eBU?<_\u007f\u001fY8\\\u001a}^UC";
      h[150] = "p l[\u0015~\u007f(7Wmt#=6U\u0001Frpi\nT\u0011p l[\u0015~\u007f(7Wm//{?J\u0002 ' 32";
      h[151] = "\u0000(;N6h\u000e;*'.w\u001f:-K\u001c!Rfs\u001aK#\u000f=5\u0018;x\t#/'(h\u001237U&{\u0003Z";
      h[152] = "S! A\u0019\u000bK#&\u0019$\u0004Zg9\u0019H6\b!fF\u001fa\u000e#9D\u001bYHp(D\u001da";
      h[153] = "\u0014M\r@*^L\u000f\u0014I+/H\u001b\u000eFwCzHB\u0016/\u001e-\u000b\u0017Z{\u0010L\u0014\u000e\u0016j/\u0010\u0014OVkOU\u0016\u000eZ\u0010";
      h[154] = "]\u001bg-E\u0007\u001cZd({ǊcO=k\u001fP\rLjm\n";
      h[155] = "$OVm U'\u0018PxK^#T\u000bn'ls\u0011W5{;%B\u00068pCrY\u000fsK";
      h[156] = "8\u0018&?\u0010=<\f8t)f6i0>P<`\u0003(<Vd";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(3513660209441874L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(3513660209441874L, 0L);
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
                     h[var4] = var19;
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
               var23 = f(3513660209441874L, 0L);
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
         if (var8 != 162 && var8 != 186 && var8 != 'k' && var8 != 'W') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_779829" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
