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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_377;
import net.minecraft.class_390;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_C65B59 implements IFontRenderer {
   private boolean ı;
   public static final String ʠ;
   public static final C_C65B59 Ѹ;
   private boolean Φ;
   private static final float ȁ = 5.0F;
   private int Ź;
   private static int ɞ;
   private C_89BE2A ſ;
   private class_377 Գ;
   private final class_327 ԟ;
   private class_327 ð;
   public static final C_C65B59 ͱ;
   private class_390 ʴ;
   private class_332 Ԏ;
   private static final long b = C_D10D50.a(7932268362662786424L, -5967796813887724125L, MethodHandles.lookup().lookupClass()).a(38649354454937L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[112];
   private static final String[] h = new String[112];

   @Override
   public boolean isBuilding() {
      long var1 = b ^ 10338181303499L;
      return b<"I">(this, -6137783777763745810L, var1);
   }

   @Override
   public void popScissorBox() {
   }

   @Override
   public void setDefaultShadowState(boolean var1) {
      long var2 = b ^ 10300904626658L;
      b<"X">(this, var1, -4615997741313640133L, var2);
   }

   public C_C65B59(class_327 var1) {
      long var2 = b ^ 47596367508187L;
      int var10003 = (int)f;
      int var10013 = 2 ^ 3;
      int var10015 = 3 ^ 3;
      super();
      boolean var10017 = true;
      b<"X">(this, (boolean)var10015, -7727592009557302786L, var2);
      boolean var6 = true;
      b<"X">(this, (boolean)var10013, -7725489112292027902L, var2);
      b<"X">(this, null, -7722367052893057364L, var2);
      b<"X">(this, null, -7724077274790656885L, var2);
      b<"X">(this, null, -7724269149104543862L, var2);
      b<"X">(this, null, -7724535515717356465L, var2);
      boolean var10005 = true;
      b<"X">(this, var10003, -7727216719832835763L, var2);
      this.ԟ = var1;
   }

   @Override
   public boolean getDefaultShadowState() {
      long var1 = b ^ 43611851258362L;
      return b<"I">(this, -6924143179669530333L, var1);
   }

   @Override
   public void end() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 03: ldc2_w 86531540338219
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2323805181721775397
      // 0b: lload 1
      // 0c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 59
      // 17: ldc2_w 2320336799615736712
      // 1a: lload 1
      // 1b: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifne 58
      // 23: goto 30
      // 26: ldc2_w 2321924008431871810
      // 29: lload 1
      // 2a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: new java/lang/IllegalStateException
      // 33: dup
      // 34: sipush 29968
      // 37: ldc2_w 4202917129796528128
      // 3a: lload 1
      // 3b: lxor
      // 3c: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 2316609703960742509
      // 44: lload 1
      // 45: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4d: athrow
      // 4e: ldc2_w 2321924008431871810
      // 51: lload 1
      // 52: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: aconst_null
      // 5a: aload 0
      // 5b: bipush 3
      // 5c: bipush 3
      // 5d: ixor
      // 5e: bipush 1
      // 5f: dup
      // 60: pop2
      // 61: ldc2_w 2320042069358941454
      // 64: lload 1
      // 65: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: ldc2_w 2323269557555281571
      // 6d: lload 1
      // 6e: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_332;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: return
   }

   static {
      long var14 = b ^ 10918987376684L;
      b();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[10];
      int var10 = 0;
      String var9 = "ó÷Ûî'\u001cöO\u001d\u0093V\u0000ì\u008eÆ\u001aËn¦¿\u001eg\u008f\u008c!êõ\u0096Ô`\u0010\u0011Kp\u001dúï¤^\u008c \fÎº6Ã·Ý0¨ï\u0006¯Sã\u0005VTR@ªóÙ$IMv±×ù\"ý\u001e(ãÃ\u0013\u000bÆÍÔTÞ\u0089\u008e\r8ÞBÆ\f\u0084Aì²\u0099 \u009c\u0098Tv¾k-[G\"êJPN/ý\u007f 8Ë$.\u000f\u0012\u0093?8*\u0017×¨m,\u0090>±sÝFBídTh¸Qf?\u001fI(,çåU\u007fî#uN'\u0089æT¸`\u000edj\u000eÍzþúÆ\u0091¯ø\u0002\u0085´eû£¤÷\u0006;j\u0003%0Í@)]?áÓ«»¶\u000e³ßoÔ\u009ciÐÄQ *Ð\u0011Ìô\u001b\"\u0083ôPa\u001d\u009eC\u0082ÇøÊ®ÈÌÎe\bßvÑ öªH\u008c\u009d7\u0005k\u0082\u009b©ü\u000f¤ø6\u000b/L«\r4ððç¹®#(è\u0017ÿ \bðÛí\u0090âbgc\u0083ræ\u0080ëè\u0004ÙÑäP#m\u0019½`¹fÊ\u000b{m\u0080";
      int var11 = "ó÷Ûî'\u001cöO\u001d\u0093V\u0000ì\u008eÆ\u001aËn¦¿\u001eg\u008f\u008c!êõ\u0096Ô`\u0010\u0011Kp\u001dúï¤^\u008c \fÎº6Ã·Ý0¨ï\u0006¯Sã\u0005VTR@ªóÙ$IMv±×ù\"ý\u001e(ãÃ\u0013\u000bÆÍÔTÞ\u0089\u008e\r8ÞBÆ\f\u0084Aì²\u0099 \u009c\u0098Tv¾k-[G\"êJPN/ý\u007f 8Ë$.\u000f\u0012\u0093?8*\u0017×¨m,\u0090>±sÝFBídTh¸Qf?\u001fI(,çåU\u007fî#uN'\u0089æT¸`\u000edj\u000eÍzþúÆ\u0091¯ø\u0002\u0085´eû£¤÷\u0006;j\u0003%0Í@)]?áÓ«»¶\u000e³ßoÔ\u009ciÐÄQ *Ð\u0011Ìô\u001b\"\u0083ôPa\u001d\u009eC\u0082ÇøÊ®ÈÌÎe\bßvÑ öªH\u008c\u009d7\u0005k\u0082\u009b©ü\u000f¤ø6\u000b/L«\r4ððç¹®#(è\u0017ÿ \bðÛí\u0090âbgc\u0083ræ\u0080ëè\u0004ÙÑäP#m\u0019½`¹fÊ\u000b{m\u0080"
         .length();
      char var8 = '(';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     c = var12;
                     d = new String[10];
                     ʠ = a<"r">(30971, 5898233286297963501L ^ var14);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4649733507568531085L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var31;
                     ͱ = new C_C65B59(b<"I">(b<"ã">(5636143955605892898L, var14), 5637248799762252779L, var14));
                     Ѹ = new C_C65B59(b<"I">(b<"ã">(5636143955605892898L, var14), 5637248799762252779L, var14));
                     int var21 = 2 & 5;
                     boolean var32 = true;
                     b<"n">(var21, 5637416020643005320L, var14);
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "y~\u0085\u0081¹\u0010Ö<Æîvå\u001bË\u0005í«°ò¿hHÕÀp\u001bãh&*»Î(Å\u00805¤Ú6\\¤ÞÔ¡=2é,³u/m£]!Â\u001cZ*\u008d* \u0005¦S\u0090rßþ³üøñ";
                  var11 = "y~\u0085\u0081¹\u0010Ö<Æîvå\u001bË\u0005í«°ò¿hHÕÀp\u001bãh&*»Î(Å\u00805¤Ú6\\¤ÞÔ¡=2é,³u/m£]!Â\u001cZ*\u008d* \u0005¦S\u0090rßþ³üøñ"
                     .length();
                  var8 = ' ';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   public void ԣ(C_89BE2A param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 003: ldc2_w 98225613036054
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4899134199685869288
      // 00b: lload 3
      // 00c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: iload 2
      // 015: istore 0
      // 016: astore 2
      // 017: aload 1
      // 018: aload 5
      // 01a: ifnull 0bc
      // 01d: ifnull 089
      // 020: goto 02d
      // 023: ldc2_w -4898730624011666561
      // 026: lload 3
      // 027: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: athrow
      // 02d: aload 1
      // 02e: aload 5
      // 030: ifnull 0bc
      // 033: goto 040
      // 036: ldc2_w -4898730624011666561
      // 039: lload 3
      // 03a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: athrow
      // 040: aload 2
      // 041: ldc2_w -4898822687864279994
      // 044: lload 3
      // 045: invokedynamic I (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_89BE2A; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w -4892806165009515185
      // 04d: lload 3
      // 04e: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ifeq 089
      // 056: goto 063
      // 059: ldc2_w -4898730624011666561
      // 05c: lload 3
      // 05d: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: iload 0
      // 064: aload 2
      // 065: ldc2_w -4895945742449790592
      // 068: lload 3
      // 069: invokedynamic I (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: if_icmpne 089
      // 071: goto 07e
      // 074: ldc2_w -4898730624011666561
      // 077: lload 3
      // 078: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: return
      // 07f: ldc2_w -4898730624011666561
      // 082: lload 3
      // 083: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 2
      // 08a: aload 5
      // 08c: ifnull 0d6
      // 08f: iload 0
      // 090: aload 1
      // 091: aload 2
      // 092: dup_x1
      // 093: ldc2_w -4898218273811004897
      // 096: lload 3
      // 097: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w -4898822687864279994
      // 09f: lload 3
      // 0a0: invokedynamic X (Ljava/lang/Object;Lorg/rusherhack/client/impl/render/C_89BE2A;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -4895945742449790592
      // 0a8: lload 3
      // 0a9: invokedynamic X (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: aload 1
      // 0af: goto 0bc
      // 0b2: ldc2_w -4898730624011666561
      // 0b5: lload 3
      // 0b6: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: ifnonnull 0d5
      // 0bf: aload 2
      // 0c0: aconst_null
      // 0c1: ldc2_w -4892644188141181343
      // 0c4: lload 3
      // 0c5: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_327;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: return
      // 0cb: ldc2_w -4898730624011666561
      // 0ce: lload 3
      // 0cf: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 2
      // 0d6: aload 1
      // 0d7: iload 0
      // 0d8: i2f
      // 0d9: fconst_2
      // 0da: fdiv
      // 0db: ldc 5.0
      // 0dd: ldc2_w -4896312269799648999
      // 0e0: lload 3
      // 0e1: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;FFJJ)Lnet/minecraft/class_390; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: astore 1
      // 0e7: sipush 10282
      // 0ea: ldc2_w 4967842401623763205
      // 0ed: lload 3
      // 0ee: lxor
      // 0ef: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: ldc2_w -4898103596104732238
      // 0f7: lload 3
      // 0f8: invokedynamic ã (JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: dup
      // 0fe: bipush 5
      // 0ff: bipush 2
      // 100: ishr
      // 101: dup
      // 102: dup
      // 103: pop2
      // 104: iadd
      // 105: ldc2_w -4898103596104732238
      // 108: lload 3
      // 109: invokedynamic n (IJJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: sipush 5577
      // 111: ldc2_w 4316908796522157283
      // 114: lload 3
      // 115: lxor
      // 116: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: swap
      // 11c: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 121: ldc2_w -4893098265956175394
      // 124: lload 3
      // 125: invokedynamic A (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: astore 0
      // 12b: new net/minecraft/class_377
      // 12e: dup
      // 12f: new net/minecraft/class_11642
      // 132: dup
      // 133: ldc2_w -4896033283503923944
      // 136: lload 3
      // 137: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -4892829604931485718
      // 13f: lload 3
      // 140: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_1060; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 0
      // 146: invokespecial net/minecraft/class_11642.<init> (Lnet/minecraft/class_1060;Lnet/minecraft/class_2960;)V
      // 149: invokespecial net/minecraft/class_377.<init> (Lnet/minecraft/class_11642;)V
      // 14c: astore 0
      // 14d: aload 2
      // 14e: new net/minecraft/class_390$class_9241
      // 151: aload 0
      // 152: dup_x1
      // 153: dup
      // 154: pop2
      // 155: dup
      // 156: aload 1
      // 157: ldc2_w -4892369349796928140
      // 15a: lload 3
      // 15b: invokedynamic ã (JJ)Lnet/minecraft/class_9243$class_9244; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: invokespecial net/minecraft/class_390$class_9241.<init> (Lnet/minecraft/class_390;Lnet/minecraft/class_9243$class_9244;)V
      // 163: ldc2_w -4896122893667764839
      // 166: lload 3
      // 167: invokedynamic A (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w -4898337845450810215
      // 16f: lload 3
      // 170: invokedynamic A (JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w -4897688819808056635
      // 178: lload 3
      // 179: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: aload 0
      // 17f: aload 2
      // 180: dup_x2
      // 181: aload 1
      // 182: ldc2_w -4899757797403832505
      // 185: lload 3
      // 186: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_390;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w -4899461454587945854
      // 18e: lload 3
      // 18f: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_377;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: new net/minecraft/class_327
      // 197: aload 2
      // 198: dup
      // 199: pop2
      // 19a: dup
      // 19b: new org/rusherhack/client/impl/render/C_E4ED64
      // 19e: dup
      // 19f: aload 0
      // 1a0: invokespecial org/rusherhack/client/impl/render/C_E4ED64.<init> (Lnet/minecraft/class_377;)V
      // 1a3: invokespecial net/minecraft/class_327.<init> (Lnet/minecraft/class_327$class_11602;)V
      // 1a6: ldc2_w -4892644188141181343
      // 1a9: lload 3
      // 1aa: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_327;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: return
   }

   @Override
   public double getFontHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 03: ldc2_w 110727466298039
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3700839008334519879
      // 0b: lload 1
      // 0c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -3694944104791583040
      // 16: lload 1
      // 17: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnull 5d
      // 20: ifnull 4a
      // 23: goto 30
      // 26: ldc2_w -3700538793213129762
      // 29: lload 1
      // 2a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: ldc2_w -3697694265309150943
      // 34: lload 1
      // 35: invokedynamic I (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: i2d
      // 3b: ldc2_w 2.0
      // 3e: ddiv
      // 3f: dreturn
      // 40: ldc2_w -3700538793213129762
      // 43: lload 1
      // 44: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: athrow
      // 4a: aload 0
      // 4b: ldc2_w -3698237808668484662
      // 4e: lload 1
      // 4f: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w -3701104040349412326
      // 57: lload 1
      // 58: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: pop
      // 5e: ldc2_w 9.0
      // 61: dreturn
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
   }

   public class_327 Ϩ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 03: ldc2_w 99360672753094
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4336187518042050872
      // 0b: lload 1
      // 0c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4338702555620550223
      // 16: lload 1
      // 17: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnull 4f
      // 20: ifnonnull 45
      // 23: goto 30
      // 26: ldc2_w -4335781750091578193
      // 29: lload 1
      // 2a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: ldc2_w -4333581439628716869
      // 34: lload 1
      // 35: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: areturn
      // 3b: ldc2_w -4335781750091578193
      // 3e: lload 1
      // 3f: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w -4338702555620550223
      // 49: lload 1
      // 4a: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: areturn
   }

   @Override
   public double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8) {
      long var9 = b ^ 12152348869276L;
      class_327 var11 = b<"É">(this, 7243070490293959713L, var9);
      b<"É">(b<"I">(this, 7244793046742006292L, var9), var11, var2, (int)var3, (int)var5, var7, var8, 7243165431501957444L, var9);
      return var3 + (double)b<"É">(var11, var2, 7245472600707732059L, var9);
   }

   @Override
   public double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8) {
      long var9 = b ^ 26560684597147L;
      class_327 var11 = b<"É">(this, -467357205124980442L, var9);
      b<"É">(b<"I">(this, -464504349253605613L, var9), var11, var2, (int)var3, (int)var5, var7, var8, -468239003155799191L, var9);
      return var3 + (double)b<"É">(var11, var2, -462069249712392089L, var9);
   }

   @Override
   public double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      long var13 = b ^ 64498198118599L;
      C_C65B59 var20 = this;
      class_327 var19 = b<"É">(this, 7412854171521908346L, var13);
      double var15 = 0.0;
      Iterator var18;
      Iterator var22 = var18 = b<"É">(b<"É">(var19, var2, (int)var9, 7412091353935599212L, var13), 7406605414749325425L, var13);

      while (b<"É">(var22, 7408549306145754925L, var13)) {
         class_5481 var21 = (class_5481)b<"É">(var18, 7409203600478240150L, var13);
         var22 = var18;
         b<"É">(b<"I">(var20, 7408875762050594895L, var13), var19, var21, (int)var3, (int)(var5 + var15), var7, var8, 7412877921767926559L, var13);
         var15 += b<"É">(var20, 7409897593705601632L, var13) + var11;
      }

      return var15;
   }

   @Override
   public double getStringWidth(String var1) {
      long var2 = b ^ 87500775006303L;
      return (double)b<"É">(b<"É">(this, -4159132916976623902L, var2), var1, -4156204754571769949L, var2);
   }

   private void Í() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 03: ldc2_w 102177598296640
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3770853042685417806
      // 0b: lload 1
      // 0c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 5c
      // 17: ldc2_w 3771650854196057300
      // 1a: lload 1
      // 1b: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_377; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifnull 5b
      // 23: goto 30
      // 26: ldc2_w 3770132773302596393
      // 29: lload 1
      // 2a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aconst_null
      // 31: aload 0
      // 32: dup_x1
      // 33: ldc2_w 3771650854196057300
      // 36: lload 1
      // 37: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_377; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w 3770241289408196457
      // 3f: lload 1
      // 40: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w 3771650854196057300
      // 48: lload 1
      // 49: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_377;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: goto 5b
      // 51: ldc2_w 3770132773302596393
      // 54: lload 1
      // 55: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 0
      // 5c: aload 3
      // 5d: ifnull a5
      // 60: ldc2_w 3771366139485865745
      // 63: lload 1
      // 64: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_390; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ifnull a4
      // 6c: goto 79
      // 6f: ldc2_w 3770132773302596393
      // 72: lload 1
      // 73: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: athrow
      // 79: aconst_null
      // 7a: aload 0
      // 7b: dup_x1
      // 7c: ldc2_w 3771366139485865745
      // 7f: lload 1
      // 80: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_390; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ldc2_w 3768557255808868630
      // 88: lload 1
      // 89: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w 3771366139485865745
      // 91: lload 1
      // 92: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_390;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: goto a4
      // 9a: ldc2_w 3770132773302596393
      // 9d: lload 1
      // 9e: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: athrow
      // a4: aload 0
      // a5: aload 0
      // a6: aconst_null
      // a7: dup_x1
      // a8: ldc2_w 3769464180978069047
      // ab: lload 1
      // ac: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_327;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w 3771174265438544912
      // b4: lload 1
      // b5: invokedynamic X (Ljava/lang/Object;Lorg/rusherhack/client/impl/render/C_89BE2A;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: return
   }

   @Override
   public void begin(class_332 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 03: ldc2_w 85589493084178
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7636183138643690724
      // 0b: lload 2
      // 0c: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 5f
      // 1d: ldc2_w -7635152356670083663
      // 20: lload 2
      // 21: invokedynamic É (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifeq 5e
      // 29: goto 36
      // 2c: ldc2_w -7638066547174026885
      // 2f: lload 2
      // 30: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: new java/lang/IllegalStateException
      // 39: dup
      // 3a: sipush 3275
      // 3d: ldc2_w 7665078965740857322
      // 40: lload 2
      // 41: lxor
      // 42: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ldc2_w -7637345465040230641
      // 4a: lload 2
      // 4b: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 53: athrow
      // 54: ldc2_w -7638066547174026885
      // 57: lload 2
      // 58: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 1
      // 5f: bipush 3
      // 60: bipush 5
      // 61: iand
      // 62: dup
      // 63: aload 1
      // 64: dup_x1
      // 65: aload 0
      // 66: ldc2_w -7636721513464199014
      // 69: lload 2
      // 6a: invokedynamic X (Ljava/lang/Object;Lnet/minecraft/class_332;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: ldc2_w -7634882725799288009
      // 75: lload 2
      // 76: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: ldc2_w -7637847633739345717
      // 81: lload 2
      // 82: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: ldc2_w -7637089731524558784
      // 8a: lload 2
      // 8b: invokedynamic A (JJ)Z bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: ifne ad
      // 93: bipush 5
      // 94: anewarray 198
      // 97: ldc2_w -7636063695967770306
      // 9a: lload 2
      // 9b: invokedynamic A (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: goto ad
      // a3: ldc2_w -7638066547174026885
      // a6: lload 2
      // a7: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: athrow
      // ad: return
   }

   private class_390 ȫ(C_89BE2A param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_C65B59.b J
      // 003: ldc2_w 60749672873681
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 10
      // 00c: aconst_null
      // 00d: astore 7
      // 00f: ldc2_w -7438352896054282785
      // 012: lload 4
      // 014: invokedynamic A (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aconst_null
      // 01a: astore 8
      // 01c: astore 6
      // 01e: aload 1
      // 01f: ldc2_w -7431756365238729739
      // 022: lload 4
      // 024: invokedynamic É (Ljava/lang/Object;JJ)Ljava/nio/file/Path; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: bipush 3
      // 02a: bipush 2
      // 02b: ishr
      // 02c: bipush 1
      // 02d: dup
      // 02e: pop2
      // 02f: anewarray 616
      // 032: bipush 1
      // 033: dup
      // 034: pop2
      // 035: ldc2_w -7431865263371785780
      // 038: lload 4
      // 03a: invokedynamic A (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/io/InputStream; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 9
      // 041: aload 9
      // 043: ldc2_w -7437426950383724899
      // 046: lload 4
      // 048: invokedynamic A (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: astore 8
      // 04f: aload 9
      // 051: aload 6
      // 053: ifnull 0c8
      // 056: ifnull 0bb
      // 059: goto 067
      // 05c: ldc2_w -7439004963485065288
      // 05f: lload 4
      // 061: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: aload 9
      // 069: ldc2_w -7439867451143430667
      // 06c: lload 4
      // 06e: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: goto 0bb
      // 076: ldc2_w -7439004963485065288
      // 079: lload 4
      // 07b: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: astore 0
      // 082: aload 9
      // 084: aload 6
      // 086: ifnull 09c
      // 089: ifnull 0b9
      // 08c: goto 09a
      // 08f: ldc2_w -7439004963485065288
      // 092: lload 4
      // 094: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: aload 9
      // 09c: ldc2_w -7439867451143430667
      // 09f: lload 4
      // 0a1: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 0
      // 0a7: goto 0ba
      // 0aa: astore 11
      // 0ac: aload 0
      // 0ad: aload 11
      // 0af: ldc2_w -7439260680824556822
      // 0b2: lload 4
      // 0b4: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 0
      // 0ba: athrow
      // 0bb: ldc2_w -7437546597196328194
      // 0be: lload 4
      // 0c0: invokedynamic ã (JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: dup
      // 0c6: astore 9
      // 0c8: monitorenter
      // 0c9: ldc2_w -7438215412958258013
      // 0cc: lload 4
      // 0ce: invokedynamic A (JJ)Lorg/lwjgl/system/MemoryStack; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: astore 0
      // 0d4: aload 0
      // 0d5: bipush 3
      // 0d6: bipush 5
      // 0d7: iand
      // 0d8: dup
      // 0d9: dup
      // 0da: pop2
      // 0db: ldc2_w -7438323488567561324
      // 0de: lload 4
      // 0e0: invokedynamic É (Ljava/lang/Object;IJJ)Lorg/lwjgl/PointerBuffer; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: astore 11
      // 0e7: ldc2_w -7439193871736108516
      // 0ea: lload 4
      // 0ec: invokedynamic A (JJ)J bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 8
      // 0f3: lconst_0
      // 0f4: aload 11
      // 0f6: ldc2_w -7431662756867337818
      // 0f9: lload 4
      // 0fb: invokedynamic A (JLjava/lang/Object;JLjava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: sipush 1864
      // 103: ldc2_w 3111223961226797739
      // 106: lload 4
      // 108: lxor
      // 109: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -7439444845654365748
      // 111: lload 4
      // 113: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w -7438531392926681262
      // 11b: lload 4
      // 11d: invokedynamic A (ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 11
      // 124: ldc2_w -7430991041100399031
      // 127: lload 4
      // 129: invokedynamic É (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w -7436914588330938372
      // 131: lload 4
      // 133: invokedynamic A (JJJ)Lorg/lwjgl/util/freetype/FT_Face; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: astore 7
      // 13a: aload 0
      // 13b: ifnull 197
      // 13e: aload 7
      // 140: aload 0
      // 141: ldc2_w -7431826678637327769
      // 144: lload 4
      // 146: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: goto 199
      // 14e: ldc2_w -7439004963485065288
      // 151: lload 4
      // 153: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: athrow
      // 159: astore 11
      // 15b: aload 0
      // 15c: aload 6
      // 15e: ifnull 173
      // 161: ifnull 194
      // 164: goto 172
      // 167: ldc2_w -7439004963485065288
      // 16a: lload 4
      // 16c: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: athrow
      // 172: aload 0
      // 173: ldc2_w -7431826678637327769
      // 176: lload 4
      // 178: invokedynamic É (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: aload 11
      // 17f: aload 6
      // 181: ifnonnull 196
      // 184: astore 12
      // 186: aload 11
      // 188: aload 12
      // 18a: ldc2_w -7439260680824556822
      // 18d: lload 4
      // 18f: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: aload 11
      // 196: athrow
      // 197: aload 7
      // 199: ldc2_w -7439343725376446038
      // 19c: lload 4
      // 19e: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: astore 0
      // 1a4: sipush 18393
      // 1a7: ldc2_w 7634651432779457077
      // 1aa: lload 4
      // 1ac: lxor
      // 1ad: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ldc2_w -7432001843487624553
      // 1b5: lload 4
      // 1b7: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aload 0
      // 1bd: ldc2_w -7436594252870249785
      // 1c0: lload 4
      // 1c2: invokedynamic É (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: aload 6
      // 1c9: ifnull 21b
      // 1cc: ifne 205
      // 1cf: goto 1dd
      // 1d2: ldc2_w -7439004963485065288
      // 1d5: lload 4
      // 1d7: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: athrow
      // 1dd: new java/io/IOException
      // 1e0: dup
      // 1e1: aload 0
      // 1e2: sipush 32538
      // 1e5: ldc2_w 8611193210573855476
      // 1e8: lload 4
      // 1ea: lxor
      // 1eb: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: swap
      // 1f1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1f6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 1f9: athrow
      // 1fa: ldc2_w -7439004963485065288
      // 1fd: lload 4
      // 1ff: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: aload 7
      // 207: ldc2_w -7437555008428827804
      // 20a: lload 4
      // 20c: invokedynamic ã (JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w -7431194069269409710
      // 214: lload 4
      // 216: invokedynamic A (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: sipush 17256
      // 21e: ldc2_w 2559966948817643143
      // 221: lload 4
      // 223: lxor
      // 224: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w -7439444845654365748
      // 22c: lload 4
      // 22e: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w -7438531392926681262
      // 236: lload 4
      // 238: invokedynamic A (ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: new net/minecraft/class_395
      // 240: dup
      // 241: aload 8
      // 243: aload 7
      // 245: fload 2
      // 246: fload 3
      // 247: fconst_0
      // 248: dup
      // 249: ldc_w ""
      // 24c: invokespecial net/minecraft/class_395.<init> (Ljava/nio/ByteBuffer;Lorg/lwjgl/util/freetype/FT_Face;FFFFLjava/lang/String;)V
      // 24f: aload 9
      // 251: monitorexit
      // 252: areturn
      // 253: astore 13
      // 255: aload 9
      // 257: monitorexit
      // 258: aload 13
      // 25a: athrow
      // 25b: astore 9
      // 25d: ldc2_w -7437546597196328194
      // 260: lload 4
      // 262: invokedynamic ã (JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: dup
      // 268: astore 0
      // 269: monitorenter
      // 26a: aload 7
      // 26c: aload 6
      // 26e: ifnull 290
      // 271: ifnull 28f
      // 274: aload 7
      // 276: ldc2_w -7431236608078884786
      // 279: lload 4
      // 27b: invokedynamic A (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: pop
      // 281: goto 28f
      // 284: ldc2_w -7439004963485065288
      // 287: lload 4
      // 289: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: aload 0
      // 290: monitorexit
      // 291: aload 8
      // 293: goto 29d
      // 296: astore 14
      // 298: aload 0
      // 299: monitorexit
      // 29a: aload 14
      // 29c: athrow
      // 29d: ldc2_w -7437957106209211363
      // 2a0: lload 4
      // 2a2: invokedynamic A (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: aload 9
      // 2a9: aload 6
      // 2ab: ifnull 2d2
      // 2ae: instanceof java/io/IOException
      // 2b1: ifeq 2d8
      // 2b4: goto 2c2
      // 2b7: ldc2_w -7439004963485065288
      // 2ba: lload 4
      // 2bc: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: athrow
      // 2c2: aload 9
      // 2c4: goto 2d2
      // 2c7: ldc2_w -7439004963485065288
      // 2ca: lload 4
      // 2cc: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: checkcast java/io/IOException
      // 2d5: dup
      // 2d6: astore 0
      // 2d7: athrow
      // 2d8: new java/io/IOException
      // 2db: dup
      // 2dc: aload 1
      // 2dd: ldc2_w -7439455791863848982
      // 2e0: lload 4
      // 2e2: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: sipush 26411
      // 2ea: ldc2_w 1017024995626681026
      // 2ed: lload 4
      // 2ef: lxor
      // 2f0: invokedynamic r (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C65B59.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: swap
      // 2f6: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 2fb: aload 9
      // 2fd: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 300: athrow
   }

   @Override
   public double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      long var13 = b ^ 94084303636857L;
      return b<"É">(this, var1, b<"A">(var2, 3417952862116956700L, var13), var3, var5, var7, var8, var9, var11, 3417171377823332251L, var13);
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32058;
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
            throw new RuntimeException("org/rusherhack/client/impl/render/C_C65B59", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_C65B59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 9;
               case 2 -> 53;
               case 3 -> 16;
               case 4 -> 49;
               case 5 -> 58;
               case 6 -> 33;
               case 7 -> 6;
               case 8 -> 10;
               case 9 -> 8;
               case 10 -> 41;
               case 11 -> 54;
               case 12 -> 35;
               case 13 -> 12;
               case 14 -> 63;
               case 15 -> 27;
               case 16 -> 23;
               case 17 -> 5;
               case 18 -> 62;
               case 19 -> 25;
               case 20 -> 7;
               case 21 -> 48;
               case 22 -> 37;
               case 23 -> 60;
               case 24 -> 20;
               case 25 -> 39;
               case 26 -> 18;
               case 27 -> 19;
               case 28 -> 51;
               case 29 -> 21;
               case 30 -> 24;
               case 31 -> 15;
               case 32 -> 44;
               case 33 -> 0;
               case 34 -> 3;
               case 35 -> 29;
               case 36 -> 14;
               case 37 -> 28;
               case 38 -> 52;
               case 39 -> 55;
               case 40 -> 1;
               case 41 -> 38;
               case 42 -> 2;
               case 43 -> 59;
               case 44 -> 45;
               case 45 -> 57;
               case 46 -> 17;
               case 47 -> 46;
               case 48 -> 56;
               case 49 -> 31;
               case 50 -> 40;
               case 51 -> 13;
               case 52 -> 22;
               case 53 -> 11;
               case 54 -> 32;
               case 55 -> 42;
               case 56 -> 4;
               case 57 -> 50;
               case 58 -> 26;
               case 59 -> 61;
               case 60 -> 47;
               case 61 -> 43;
               case 62 -> 34;
               default -> 36;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "ln\u0013'8\rpt\u0011{\"\u0019`wZj&\u0011fr\u0000'#\u0015spZ{/\u0016gy\u0006'Ļ";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "GNg9\t1YF}vh&GJr,T";
      g[3] = "\u0007y#1\u0016\u0000\fv2~w\u000e\u0007}6$";
      g[4] = "`hun\u000fT|rw2\u0015@lq<#\u0011Hjtfn\u0014L\u007fv<2\u0018Ok\u007f`nɧ";
      g[5] = "\u001b\u0002W_83n\"\\P)|\u0013:OW 5{";
      g[6] = "G*\u000bED;L%\u001a\n>?_$\nE\b;H";
      g[7] = "\u0002x\"(k1\u0002x5tg>\u001835jg+\u001fBe41";
      g[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      g[9] = " .Y\u0006Ha<4[ZRu,7\u0010KV}*2J\u0006Sy?0\u0010Z_z+9L\u0006ĩ";
      g[10] = "\u0005:?\u0004\u0002w\u00064g\u0003Eu\nu\u0019\u0004Xq";
      g[11] = "G+\\o!\u0003G+K3-\f]`K--\u0019Z\u0011\u0011p}[";
      g[12] = "g]\u001f&KIlR\u000ei6Q\u007fU\u0007 ";
      g[13] = void.class;
      h[13] = "java/lang/Void";
      g[14] = "\u0017+#GiB\u0012>(GpA\u00115j\u000fwP\u001d-=\u0019`\u001b>+!\fQL\b<";
      g[15] = long.class;
      h[15] = "java/lang/Long";
      g[16] = "4~(cz\u00177pp@-\r;]+d2\u001c,";
      g[17] = "y+0\u001d~F|>;\u001dB^\u007f7#V`sc?1V`";
      g[18] = "|6q}R\b`,s!H\u001cp/80L\u0014v*b}A\rzjc'I\u0011`j_'E\u0010F0\u007f?S";
      g[19] = "\u0015\u001ep$<\u0019\u0010\u000b{$#\u0017\t\u0018rg~#\u001f\u0001xx)=\u000e\rta";
      g[20] = "\"\u0003\u0007g\u0015U!\r_`RW-L7oW^;";
      g[21] = "=Y25$\u001cH{1;|\u001b\u000fy=z\u001d\r\u0003{\u0017$&\u0014\t{c";
      g[22] = "/k;X[\u001b*$\u0004W\u0005\u00071Y9K\u0010\u0013(";
      g[23] = "N+Icy?K>Bcf1R-K ;\u0005D4A?l\u001dU0B";
      g[24] = "\u001d\u0010\u0014E>\u0010\u001e\u001eLfe\u0018\u0011\u0014\u0010";
      g[25] = "v0\u0018^8Fs%\u0013^!Ep.Q\u0016&T|6\u0006\u00001\u001f_\u0016 65R|";
      g[26] = "=\u0000r\nQ'!\u001apVK31\u0019;GO;7\u001ca\nJ?\"\u001e;VF<6\u0017g\nɎ";
      g[27] = "j\u0019a&#Rc\u0017bo`_e\u0017vm}Y'\u0006`i:[f\u0004a&\u001aXq\u0002yz+h}\u001f`";
      g[28] = "}8\u001f\u00046-}8\bX:\"gs\bF:7`\u0002R\u0018ow7>\u0007K(7LdY\u001eo";
      g[29] = "& \u000fwM\u001e& \u0018+A\u0011<k\u00185A\u0004;\u001aHn\u0017";
      g[30] = "=\u001ap9m?#\u0012jv\u000f#$\u000f";
      g[31] = "LvP' #R~Jh]3R";
      g[32] = float.class;
      h[32] = "java/lang/Float";
      g[33] = "c\u000f\u000e\u0019&ac\u000f\u0019E*nyD\u0019[*{~5I\u000e{";
      g[34] = "bPjvp\u0014bP}*|\u001bx\u001b}4|\u000e\u007fj,a+M";
      g[35] = "-L\u00124CC-L\u0005hOL7\u0007\u0005vOY0vU+\u001e";
      g[36] = "bQgk17bQp7=8x\u001ap)=-\u007fk\"ujn";
      g[37] = "ad>ogI}~<3}]m}w\"yUkx-otLg8\u001e-z^oz*";
      g[38] = "d%\u0007Q/)d%\u0010\r#&~n\u0010\u0013#3y\u001fGJzw";
      g[39] = "FH\u001c%s1FH\u000by\u007f>\\\u0003\u000bg\u007f+[r]8*`";
      g[40] = double.class;
      h[40] = "java/lang/Double";
      g[41] = "\"0\f7o?\"0\u001bkc08{\u001buc%?\nJ,4g";
      g[42] = "\tX|\u0003f3\tXk_j<\u0013\u0013kAj)\u0014b=\u001f>j";
      g[43] = "0zh{q\u00020z\u007f'}\r*1\u007f9}\u0018-@/f.";
      g[44] = "\u0018\u0013\u0005\u0005i7\u0018\u0013\u0012Ye8\u0002X\u0012Ge-\u0005)D\u001f<o";
      g[45] = "Z\n~'N\u0010D\u0002dh)\u0011U\u0019i2\u000f\u0017";
      g[46] = "\nyPp\u001f\u000b\u0016cR,\u0005\u001f\u0006`\u0019=\u0002\f\u0000%D;\u0019\n\fePp>\u001b\u0011\u007f^0\n";
      g[47] = "\u0014\u001dc\u0018IAa=h\u0017X\u000e\u001c%{\u0010QGt";
      g[48] = "\u0006S%0\\)\u0003O&3%İ8\u00105bY*U_):D\u0013";
      g[49] = "PJ\u0019\u001a+t[A]\u0012W\u0002ete\u000e(\u001b|NF\u0004-=nmJ\b:LPC[\f-q\\A\u0013\u0012W&W\u0013O\r&!ZAAc>,ALY^2.\tR#\bjuP\u001cARj.\b#X_<2\u0000\u001d\\\u0002&L";
      g[50] = "\u0007|B$1\\\u001cvD#\fR\u0005+J-[\u0000U\u007f\u0017q\f_^*K|lDT,L";
      g[51] = "\"j5$\u000bp\"!qdez =v9e ug0k\u0000-(>pT";
      g[52] = "j p-;O\u007fj&zD\u001a\u0001b!?8_qbw\":6186>-F1n+<D";
      g[53] = "aFq\u0010d(b\u0013tA[!1\u0002k\u001b7\u0013eA1C[t6\u0003w\u0015+t`\u001eu| x7\u00002B$%-~";
      g[54] = "}\u0004q8\u0011ur\nvohu}\u0017Se\u0010nl3ny\u0005zuh-aYo)\u0005b}\u0001r\u0010\u0006-=\tui\u0013il\f\u0013~\bkeRhz\u0016qnh";
      g[55] = "\f5+Id|\u001b06\u000e\u000et\u00040!\u001e\u000e.QjgLk#\f3's";
      g[56] = "Bc1\u0000|JIhu\b\u0000<w]P\u0014d\u001f@v\\2`\u001bQob\u0001\u0000\u0012Rgp\u000bn\u000fRsdy{N@t2G\u007f\u0013Z\npEk\f\u00124t\u0018qr";
      g[57] = "hnE.n|2u\u000e%Ugcj\u0014/9U0.Juh\u0002>|\t4<r>*\u00146U2dk\b!%22v\nH3z?pO6iat{t";
      g[58] = "3\u0015\u0004u\u001e\b;^\f1.\u0016+H\f`R\u0010-%\btK\u0014%DJ7O\u001cW";
      g[59] = "\u0019$\u0001ZwaC$Z\u0002Hl\u001fe8Z({\u001dc\u0005V*3\u0003\u0019";
      g[60] = "&.\u0017\b.\u0004#2\u0014\u000bWSa/\f\u000f,>\"1\u0005\u0019l[#m\u0005\u000fW\u0003z1Z\n(\u000ef6\u000ek";
      g[61] = "by|F3u8mxHC-hl~\u0011/\u001f<-%OC0k`{M{%iiev";
      g[62] = "\u001blm\u0017a6\u0014o,,þYKj-@95H?(\u0011";
      g[63] = "4(63 R?#r;\\$\u0001\u0016@-:\u0007\n\u000fe!1j=8a1.\u0004 8u%\\\u0011a*rsb\u0015<0\f";
      g[64] = "1,\u001aw\u0012a>/[Lȣ\u000e'.K2L0#sQ";
      g[65] = "5~}\u0011\u000b\u0016:}<*©yiqz\u0017S\u001cd,#Wl";
      g[66] = "]SUT|\bXOVW\u0005]\u000eSa^`_c\u001fMJy[\u0013\u001f\u001bW{2";
      g[67] = "K`,N f\u0010?qK_ȿ*?\u007f\n#sZ?)\u0017!\u001a\u001aeh\u000b6j\u001a3u\t_";
      g[68] = "Q6%[V_Rc \niV\u0001r?P\u0005dW6o\u0007Q3\u0011jbF\u0018P\u00000aMiHPe!\u000eWL\r\u007f_";
      g[69] = "U]ENW\fQC_Em\u001c_ZGEmF\n\u0000\u0001\u0017\bKWYA(";
      g[70] = "L[GP\bpVGUE1rBJML]@\u0015\u000e\u0015\u00171s\u001fDQ\u001bN{TL\u0015+UeJ\u000bLJ[tE\t-\u001a\u0000*\u0012\tH\u0017]sR6";
      g[71] = "\r\\g\u0013q]\u001d\u0003#\u0014\u0000ϽrP9\u001d?G\r]%\u001ak&";
      g[72] = "v\u0006kX,\u0016y\u0005*c$\u0014gv6\u000579vY>\u00037y`\u0001#\u001f,\u0015 ]:YK";
      g[73] = "C\u0018rsf\u0003L\u001b3Hhl\u0012Lx:pWO[tt\u0001PD\u0016:9:\rS\u001atH";
      g[74] = "r4\u0006`\u001f[}7G[Ł4\"h_d\u0019K/tX0";
      g[75] = "rt \u001d\u0003Jhh2\b:Fu~1\u000b:\u001c $wY_\u0011}}7f";
      g[76] = "\u000e0i\u0003G\f\u0005;-\u000b;z;\u000e\u001c\u0017Gc)>5\u0006lz\u0000#6\u0013G4\u0007 >\u0001IZ\u001a *\u0015;\u0004\r$/\u0013K\u0004[9-z";
      g[77] = "\u001ePg4X;CGkz)iNV\f;QxXW,=Dl\"\u0006=v[q\u0019[*z\u0015\u0000\u0013\u000bj{\u0016e\u001eV3;)";
      g[78] = "?u'\u0002\u0012Ra|?\u000epMmx-\u000e\u001c\u007f=:tUK(id5\u0006\n\u0015ef}\u0018p";
      g[79] = "\u001a=9<N\u001c\u0014,6>/\u001a\u0010O8sJ@\u001f.6bEB~";
      g[80] = "\u00147>aT\u0010J>&m6\u000fF:4mZ=\u0016wd1\tjPz?t\u000fTT'%\n\u0006\u0000V:=z\u0006VK8T;\u0007W\u0016y16Z\u000eVF";
      g[81] = "@\"\u000b\u001eDF\bhYB$Z\u0014)\u001b\u001a^M?7\u0000=YD\u001dP\\\u0018DRB5]DDDyj\u0005\u001bV\u001b\u001ckY\u001b@ ";
      g[82] = "b]-#\u0013\")Dx=)иXVvbCf>C!bV]";
      g[83] = "e=/\rTNr82J>H`;:PUun>8KSW\t$b\\@\u00147 ?F>F4f7\b\\\u001c4=o7";
      g[84] = "oJ4\bDS$Sa\u0016~ȈUAoI\u0014\u00173T8I\u0001,d\u0000cIAIi]:\t~";
      g[85] = "uE\u001abC:zF[YH/q\u0004\u007f#M-`\u0016L\u0005I%d{Y'\u0014+$\u0018\u001d%Hd\u0018\u0001@fMi}F\u00197\u001aUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY_is\u0005\u0019g[4i{\u001d;Gjy\u0004\u0010'@>\u0018\u0000\u0019+X2t@E2\u001eUcBR%C9#\u001eKc$.!\t\\>Hn}\u0010\u001aY";
      g[86] = "A73Q}%N4rjŭJ\u0012u{\tcp\u0017ix\n";
      g[87] = "\u001a\u0010{\fQ/XS\u007f\u0004#(\t\u001dbo\u0019-\u0004\u001f%\n\u0018q\u0004\t\u001e";
      g[88] = "\u001d1\t~[^\u000b4\u0019t1Q\u001f:5v\\Yr?\u0012=\n\t\u000b#J}\b4CnF1\u000eQN3\u001fq1";
      g[89] = "]\t\u0000^Z,]\u0017J\f3;K\u0005X\u0007_\t\u001aB\u0004_\u000b^\u0016\u0013E\u001cZ.\u0016EX\u001e3\"\u0018\u0016\t\u001eMgY\u0018Y`";
      g[90] = "p\u0013\u001e\u000eO\f\u007f\u0010_5Ԯc`\u001cANN_x_\u001eY";
      g[91] = ";^z\u0004\r*4];?˖E0PxO\u0004$0\u001b<\u000f";
      g[92] = "M'M{+XZ\"P<A@],W\"\u0019FZ%<-#J\u001b/_:&W\\E";
      g[93] = "\u001fy]PV*]:YX$+\b\u007f~^T7a9ZP\u001b*\u001e4FWOK";
      g[94] = "\u0006\u000eh-\r\u0014\\\u001al#}G\u0000\nnq*\u0010^X0\u001d@\u0011\u001b\u000b5qCD\u001eZ";
      g[95] = "EL?&k0JO~\u001dԷ_K\u001fof58Q\u0003}s";
      g[96] = "]ZDE9eRY\u0005~?qz\u0019\u001f\u001a2kV\u000b~C<i\u000f\u0005\u0001N n[d";
      g[97] = "\u001f;c\rfc\u00108\"6Ű\f\t92H82\rd(";
      g[98] = "K<Jh\u0019eD?\u000bSΞ\n\u001b:\n?Af\u0018o\u000fn~";
      g[99] = "h\u0003!\u0011\u0012\rp@~\u0006tTxN$\r\u0018f(\u000bxQL1(\n>\u0006K]+_;WtLq\u000f5\u001b\u0017]+\f>j\u000f\r~L}T\u000bPd2?V\u001fO,\f;\u000b\u00051n\u000e/\u0014M\u000fjS5jISv\r%\u0015DOqYD[E\f(\r!V\u0018Uh2";
      g[100] = "\t\u0010\ta_\f\u0006\u0013HZΖcYLPeY\u001cTPW1";
      g[101] = "N_B{\u0007\u0011ET\u0006s{g{a5D0nkw>M,taw3E7d'MDi\u0005\u0010\u0019I\u0019s";
      g[102] = "||NS\n\t\"uV_h\u001d\"`@T?Nz1\u0014\u0003hI mV\u0003\rH|m@";
      g[103] = "}qMO3w/eOSW}rr]k:|xfKZ:\u0007q{HWm|ueR\\Wmq+]_&j|yS1";
      g[104] = "J\u0017z\u000fwnIB\u007f^Hg\u001aS`\u0004$UN\u0010:SHx\u0017\u0010i_-?NA>c3>\u001cQ9]7c\u0006/dS:~GPl\u00182:w";
      g[105] = "^iV\u0016v\u000fQj\u0017-Ԇ`\u000eo\u0016A.\f\r:\u0013\u0010";
      g[106] = "O\u0003k%C\u0006@\u0000*\u001eȇi\u001cA#}]S\u0019] ~$\f[]kqY\rIL/\u001eA\u0010B\u0007>c@\u0002SCQx\u0014QRS0x_\u0015\u0012=";
      g[107] = "7?:;\b\u00137i'9a\u000e~(.#\u001ac=6'5Z\u0006<j'#a^e6x&\u001eSy1,G";
      g[108] = "\u0007?\u001d.f-\u000ft\u0015jV5\r\u000fU16 XjTm66ck_ *b\u001cc\u0014(nR";
      g[109] = "\u001e\u0017};\u0019\u0000\u0006T\",\u007fY\u000eZx'\u0013k^\u001f${D<^\u001eb,@P]Kg}\u007f\f\t[d)\u000f\f_Ff@\u0004\u0000\bX!~\u0000]\u0012&c|\u0014BZ\u0018g!\u000e<\u0018\u001as>F\u0002\u001cGi@B^\u0000\u0019y?OB\u0007M\u0018qN\u0001^\u0019}|\u0013X\u001e&";
      g[110] = "\u000fXIe\u0004M\u001eZCb9\u0010\u001c#\u0014o[E\u0007\u001eN{_K";
      g[111] = "\u001d\u0018dI4k\u0000\u0018p]Fn\u0007\f`N+\u0005\u0014\u0001q]<8\u0018\u00039CFe\u0004\fr@(x\u0004\u0018f2";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(260950708157097L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(260950708157097L, 0L);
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
               var23 = f(260950708157097L, 0L);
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
         if (var8 != 'I' && var8 != 'X' && var8 != 227 && var8 != 'n') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 201) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_C65B59" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
