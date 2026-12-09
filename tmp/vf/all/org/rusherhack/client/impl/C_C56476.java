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
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.local.LocalAccess;

public final class C_C56476 extends PopupWindow {
   private static final long b = C_D10D50.a(-7582478811350212493L, -8932881138312162611L, MethodHandles.lookup().lookupClass()).a(179677942561121L);
   private static final String[] c;
   private static final String[] e;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static final Object[] l = new Object[42];
   private static final String[] m = new String[42];

   public C_C56476(C_34358E param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C56476.b J
      // 003: ldc2_w 64763583834874
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2614310449966143500
      // 00b: lload 2
      // 00c: invokedynamic È (JJ)Z bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: dup
      // 019: sipush 22081
      // 01c: ldc2_w 3924760499562606411
      // 01f: lload 2
      // 020: lxor
      // 021: pop2
      // 022: pop
      // 023: ldc "Offline Login"
      // 025: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 028: aload 1
      // 029: ldc2_w 150.0
      // 02c: ldc2_w 50.0
      // 02f: invokespecial org/rusherhack/client/api/feature/window/PopupWindow.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;DD)V
      // 032: ldc2_w -2614584451817449073
      // 035: lload 2
      // 036: invokedynamic J (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: dup
      // 03c: astore 0
      // 03d: iload 4
      // 03f: ifeq 063
      // 042: instanceof org/rusherhack/client/api/ui/window/view/SimpleView
      // 045: ifeq 074
      // 048: goto 055
      // 04b: ldc2_w -2614481070674317751
      // 04e: lload 2
      // 04f: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: goto 063
      // 059: ldc2_w -2614481070674317751
      // 05c: lload 2
      // 05d: invokedynamic È (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 066: dup
      // 067: astore 1
      // 068: ldc2_w 10.0
      // 06b: ldc2_w -2614760785959573698
      // 06e: lload 2
      // 06f: invokedynamic ä (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 077: dup
      // 078: aload 5
      // 07a: sipush 32334
      // 07d: ldc2_w 4978753440498763591
      // 080: lload 2
      // 081: lxor
      // 082: pop2
      // 083: pop
      // 084: ldc "Username: "
      // 086: ldc2_w -2614372634520855672
      // 089: lload 2
      // 08a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 092: astore 1
      // 093: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 096: dup
      // 097: aload 5
      // 099: ldc2_w 100.0
      // 09c: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 09f: dup
      // 0a0: astore 0
      // 0a1: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_C56476.lambda$new$0 (Ljava/lang/Character;)Z, (Ljava/lang/Character;)Z ]
      // 0a6: ldc2_w -2614160601010481144
      // 0a9: lload 2
      // 0aa: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 0b2: dup
      // 0b3: aload 5
      // 0b5: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0b8: astore 6
      // 0ba: aload 0
      // 0bb: aload 6
      // 0bd: dup_x1
      // 0be: aload 1
      // 0bf: ldc2_w -2614428639347709981
      // 0c2: lload 2
      // 0c3: invokedynamic í (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -2614641359566217334
      // 0cb: lload 2
      // 0cc: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -2614118880631464987
      // 0d4: lload 2
      // 0d5: invokedynamic í (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -2614641359566217334
      // 0dd: lload 2
      // 0de: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 0e6: dup
      // 0e7: sipush 13965
      // 0ea: ldc2_w 6468514516272811910
      // 0ed: lload 2
      // 0ee: lxor
      // 0ef: pop2
      // 0f0: pop
      // 0f1: ldc "QZz\\s"
      // 0f3: ldc2_w -2613679453535988944
      // 0f6: lload 2
      // 0f7: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 5
      // 0fe: dup_x1
      // 0ff: aload 0
      // 100: invokedynamic run (Lorg/rusherhack/client/impl/C_C56476;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C56476.lambda$new$1 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)V, ()V ]
      // 105: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 108: aload 5
      // 10a: dup_x1
      // 10b: aload 6
      // 10d: ldc2_w -2614216257393606074
      // 110: lload 2
      // 111: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w -2614216257393606074
      // 119: lload 2
      // 11a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C56476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: return
   }

   static {
      i();
      long var5 = b ^ 62381822771229L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "üÓ\u0085\u008b\"Ï\u008f\bt;ï* \u0013\f\u008c õ\u009bx9Q\u0097µ\u009dMåÛ \u0014´SPþG^)þI\u0082ó\u007f\u0086?ÅÛAy\u000b \"\u0095H1\u008b\u009c2\u001eÈ\u000bQ¬\u0006¿teÙ±<î\\\u0000PÎñ\u008aªJÒhV ";
      int var13 = "üÓ\u0085\u008b\"Ï\u008f\bt;ï* \u0013\f\u008c õ\u009bx9Q\u0097µ\u009dMåÛ \u0014´SPþG^)þI\u0082ó\u007f\u0086?ÅÛAy\u000b \"\u0095H1\u008b\u009c2\u001eÈ\u000bQ¬\u0006¿teÙ±<î\\\u0000PÎñ\u008aªJÒhV "
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = d(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            c = var14;
            e = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -4582750473181618395L;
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
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            k = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25275;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_C56476", var10);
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
         e[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C56476" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 2;
               case 2 -> 0;
               case 3 -> 17;
               case 4 -> 37;
               case 5 -> 27;
               case 6 -> 4;
               case 7 -> 39;
               case 8 -> 30;
               case 9 -> 24;
               case 10 -> 16;
               case 11 -> 5;
               case 12 -> 58;
               case 13 -> 59;
               case 14 -> 62;
               case 15 -> 40;
               case 16 -> 54;
               case 17 -> 13;
               case 18 -> 18;
               case 19 -> 60;
               case 20 -> 28;
               case 21 -> 9;
               case 22 -> 12;
               case 23 -> 44;
               case 24 -> 25;
               case 25 -> 8;
               case 26 -> 10;
               case 27 -> 22;
               case 28 -> 31;
               case 29 -> 48;
               case 30 -> 53;
               case 31 -> 26;
               case 32 -> 7;
               case 33 -> 15;
               case 34 -> 21;
               case 35 -> 32;
               case 36 -> 20;
               case 37 -> 51;
               case 38 -> 34;
               case 39 -> 11;
               case 40 -> 49;
               case 41 -> 29;
               case 42 -> 42;
               case 43 -> 57;
               case 44 -> 55;
               case 45 -> 6;
               case 46 -> 19;
               case 47 -> 52;
               case 48 -> 3;
               case 49 -> 43;
               case 50 -> 41;
               case 51 -> 45;
               case 52 -> 61;
               case 53 -> 47;
               case 54 -> 38;
               case 55 -> 36;
               case 56 -> 23;
               case 57 -> 63;
               case 58 -> 35;
               case 59 -> 14;
               case 60 -> 56;
               case 61 -> 33;
               case 62 -> 1;
               default -> 50;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      l[0] = "0O\u00031m\u0010,U\u0001mw\u0004<VJ|s\f:S\u00101~\u00156\u0013\u0011v1\u00126S\u0000phK<R\nkz\u000b+\u0013'pr\u00070~\u000bqk\u00001I";
      l[1] = "\u001bmr3dJ\u0007wpo~^\u0017t;~zV\u0011qa3wO\u001d1`t8H\u001dqqra\u0011\u0017p{isQ\u00001Btx[\u001bhVrxK\u0011qa";
      l[2] = "Sd<\u0010\f}O~>L\u0016i_}u]\u0012aYx/\u0010\u001fxU8.WP\u007fUx?Q\t&_y5J\u001bfH8\u0018Q\u0013jSU4P\nmRb\u007f\u007f\u0010kTy)m\u0017lY";
      l[3] = void.class;
      m[3] = "java/lang/Void";
      l[4] = "FT :dsZN\"f~gJMiwzoLH3:wv@\b2}8q@H#{a(_O\"c8U@K7xsP@C0";
      l[5] = double.class;
      m[5] = "java/lang/Double";
      l[6] = "\u0005\nq=WX\u0019\u0010saML\t\u00138pID\u000f\u0016b=L@\u001a\u00148ՙ";
      l[7] = "a\u001e}-Hda\u001ejqDk{UjoD~|$86\u0014";
      l[8] = "M\r\u0002q\u0010>Q\u0017\u0000-\n*A\u0014K<\u000e\"G\u0011\u0011q\u0003;KQ\u0003:\u0003?W\r\u0000q\u0015\"L\u001b\n(L\u001bM\u000f\u0010/5\"L\u001b\n(";
      l[9] = "\u0000Y.k!\"\u001cC,7;6\f@g&?>\nE=k2'\u0006\u0005<,} \u0006E-*$y\u0019B,2}\u0000\u0006E-*$\u0001\u0006N>";
      l[10] = "0^\u00150M\u0006,D\u0017lW\u0012<G\\}S\u001a:B\u00060^\u00036\u0002\u0007w\u0011\u00046B\u0016qH]<C\u001cjZ\u000b+\u00021qQ\u0007:T\u0006_\\\u00076C\u001c";
      l[11] = "I.qk\buB!`$umQ&im";
      l[12] = "(i&35|4s$o/h$po~+`\"u53.d7woώ";
      l[13] = boolean.class;
      m[13] = "java/lang/Boolean";
      l[14] = "1QI\"\u00067-KK~\u001c#=H\u0000o\u0018+;MZ\"\u001527\r[eZ57MJc\u0003l=L@x\u0011,*\rMc\u001921MKb\u0000l\nFVx2+;OJO\u001b/.L@i\u001a6";
      l[15] = "P?6*W\u0012N7,e\u001f\u0012T=4\"\u0016\t\u0014\u000e2.\u001d\u000eY?4.";
      l[16] = "[/xU'zG5z\t=nW61\u00189fQ3kUΑ";
      l[17] = "\u001f>[Qs,\u0003$Y\ri8\u0013'\u0012\u001cm0\u0015\"HQў";
      l[18] = "Rd\u001ddOqN~\u001f8Ue^}T)QmXx\u000edTiMzTƒ";
      l[19] = "$zF\u0004^\u00108`DXD\u0004(c\u000fI@\f.fU\u0004E\b;d\u000fі";
      l[20] = "\t,gjz+\u0017$}%71\r.dy&;\r9?M!*\u0016?t";
      l[21] = "\u001b]I'^.\u0010RXh3*\u0010N^%\u0004'\u0003";
      l[22] = char.class;
      m[22] = "java/lang/Character";
      l[23] = "xZ\u000e\u001c~zsU\u001fS\u001ftx^\u001b\t";
      l[24] = "`qCe2\u0001*f\nfP\u0011<v&k4\u0003<\nGyi\u001c!6\u0002\u007f`@Q";
      l[25] = "a\\{MX/wJ}\u001d5ɛ\u000bLcNZ%aLz\u000fWL";
      l[26] = "GtXi-f\u001e,O\u000b.eI\u0007Bm;dC0%2xwW6Z{,sDL\u001cw\u007f8\u001frAa7i%vC0xb\u001aw\u0014j,\t";
      l[27] = "tk\u000e\u000fNcr>\tL~x\",\"S\u0018\u007f\"6\u0015l\u0017o#1\u000f[~8=0\u0011V\u0006f.*\t4Deto\u0002\u000bE2.;i";
      l[28] = "!6jD4b!6yZK0\u001dbjG:<}`tL*Y 0`S.9\".kCK";
      l[29] = "P.T\u0016\u0001M\r*[LcT\n-J/\u0002C\u0012J\b\u0015YA\u00116Q\u001f\u0004Q";
      l[30] = "\u000f_\"H:hYZ HG#0\u0004cN%\u007f\fAeGy\u000f\u000f@!\u001573JF(IG";
      l[31] = "\u0018\u001f\u0010IXsE\tX\u0018b\tl-tx[1\u0019R\u0012F\u0006'Q\u0003";
      l[32] = "-|F\u0015\u0013WpxIOq]|to\u0015\u0017H}~XrH\u000bnj^\r\u0001_jy$H\u0017\u000f/s\u001bI@U{\u0018";
      l[33] = "4{f\u0011\u001aO9wr\u001adΛ\u000465EU\u000evmuD\u00180";
      l[34] = "\u001aM\u0017bYvG[_3c\u0012b~o\u000fcq_\t\u001ei],IAO";
      l[35] = "N8i\n\u001aV\u0004/ \txR\u0012?\u0019\r\u0011S\u0016(.\u0000\u0002g\u001e'.\u0000\u0002)\u0016'/\u0007\u0006UD24]x\u0013\u0019xm\u0006G\u0012N\"9m";
      l[36] = ":\u001d0[X :\u0004qV1ŪQ\bvSSrj\buH\u000bJ<YmPSv!U1\u000e1";
      l[37] = "Mc: k\u0002\be3|\u001b_\tUf:gOr)=x*\u0000\u0000r}yg>";
      l[38] = "\u001b\u0010\u001d\btX\u0017XD\u0017\u0004S\u0016\u0000X(m\\\u000b\u0004\"\u0018}B\rVX\ryDKi";
      l[39] = "P#\u0019L\u0006*F5\u001f\u001ck\u0381:2\u0003\u0013U$Y$\u0015\u0015\u0005";
      l[40] = "5\u0004\u0015Yo\u0006e\r\u0011\u000b\u0005ʘ_\u000b\u000b\u0002g\u0004cN\r\u000b;t`OIYuH%I@\u0005\u0005";
      l[41] = "LXfm\b{\u0011\\i7j\u007f\u0017w`m\u0011uq\u0006b1UsN\u00075k\u0001\u0018";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = H(1642733268320197L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1642733268320197L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = H(1642733268320197L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'J' && var8 != 170 && var8 != 237 && var8 != 211) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 228) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C56476" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
