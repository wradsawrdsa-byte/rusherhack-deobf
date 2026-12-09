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

public final class C_D60BCE extends PopupWindow {
   private static final long b = C_D10D50.a(-5924445000251053313L, 8497898512652069693L, MethodHandles.lookup().lookupClass()).a(228214495487126L);
   private static final String[] c;
   private static final String[] e;
   private static final Map j = new HashMap(13);
   private static final Object[] k = new Object[45];
   private static final String[] l = new String[45];

   public C_D60BCE(C_E7E43C param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D60BCE.b J
      // 003: ldc2_w 136928783345215
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2928190239924960801
      // 00b: lload 3
      // 00c: invokedynamic S (JJ)Z bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: sipush 3450
      // 01b: ldc2_w 4661472045415706271
      // 01e: lload 3
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc "New %s"
      // 024: bipush 2
      // 025: bipush 3
      // 026: ixor
      // 027: dup
      // 028: dup
      // 029: pop2
      // 02a: anewarray 140
      // 02d: bipush 1
      // 02e: dup
      // 02f: pop2
      // 030: dup
      // 031: bipush 3
      // 032: bipush 3
      // 033: ixor
      // 034: bipush 1
      // 035: dup
      // 036: pop2
      // 037: iload 2
      // 038: ifeq 04a
      // 03b: sipush 15584
      // 03e: ldc2_w 8314105129298435846
      // 041: lload 3
      // 042: lxor
      // 043: pop2
      // 044: pop
      // 045: ldc "Friend"
      // 047: goto 056
      // 04a: sipush 14635
      // 04d: ldc2_w 1717278000648035023
      // 050: lload 3
      // 051: lxor
      // 052: pop2
      // 053: pop
      // 054: ldc "Enemy"
      // 056: aastore
      // 057: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 05a: aload 1
      // 05b: ldc2_w 130.0
      // 05e: ldc2_w 50.0
      // 061: invokespecial org/rusherhack/client/api/feature/window/PopupWindow.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;DD)V
      // 064: aload 6
      // 066: ldc2_w 2931233884628250755
      // 069: lload 3
      // 06a: invokedynamic M (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: dup
      // 070: astore 0
      // 071: iload 5
      // 073: ifeq 097
      // 076: instanceof org/rusherhack/client/api/ui/window/view/SimpleView
      // 079: ifeq 0a8
      // 07c: goto 089
      // 07f: ldc2_w 2930844995489969834
      // 082: lload 3
      // 083: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 0
      // 08a: goto 097
      // 08d: ldc2_w 2930844995489969834
      // 090: lload 3
      // 091: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 09a: dup
      // 09b: astore 1
      // 09c: ldc2_w 5.0
      // 09f: ldc2_w 2931182214442056308
      // 0a2: lload 3
      // 0a3: invokedynamic Í (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 0ab: dup
      // 0ac: aload 6
      // 0ae: sipush 10063
      // 0b1: ldc2_w 4594631423616320680
      // 0b4: lload 3
      // 0b5: lxor
      // 0b6: pop2
      // 0b7: pop
      // 0b8: ldc "Username:"
      // 0ba: ldc2_w 2930913503674336563
      // 0bd: lload 3
      // 0be: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 0c6: astore 1
      // 0c7: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 0ca: dup
      // 0cb: aload 6
      // 0cd: ldc ""
      // 0cf: ldc2_w 100.0
      // 0d2: bipush 3
      // 0d3: bipush 3
      // 0d4: ixor
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;DZ)V
      // 0db: astore 0
      // 0dc: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 0df: dup
      // 0e0: aload 6
      // 0e2: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0e5: astore 7
      // 0e7: aload 0
      // 0e8: aload 7
      // 0ea: dup_x1
      // 0eb: aload 1
      // 0ec: ldc2_w 2931066355729337345
      // 0ef: lload 3
      // 0f0: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 2928351106157384026
      // 0f8: lload 3
      // 0f9: invokedynamic å (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w 2931118408267151715
      // 101: lload 3
      // 102: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 10a: dup
      // 10b: sipush 3153
      // 10e: ldc2_w 577342107735175090
      // 111: lload 3
      // 112: lxor
      // 113: pop2
      // 114: pop
      // 115: ldc "b<G"
      // 117: ldc2_w 2928007965864247801
      // 11a: lload 3
      // 11b: invokedynamic S (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: aload 6
      // 122: dup_x1
      // 123: iload 2
      // 124: aload 0
      // 125: invokedynamic run (Lorg/rusherhack/client/impl/C_D60BCE;ZLorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_D60BCE.lambda$new$0 (ZLorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)V, ()V ]
      // 12a: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 12d: dup
      // 12e: astore 1
      // 12f: aload 0
      // 130: invokedynamic test (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_D60BCE.lambda$new$1 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z, (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z ]
      // 135: ldc2_w 2928101008418310331
      // 138: lload 3
      // 139: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 1
      // 13f: aload 6
      // 141: dup_x1
      // 142: aload 7
      // 144: ldc2_w 2930933940940696694
      // 147: lload 3
      // 148: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w 2930933940940696694
      // 150: lload 3
      // 151: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_D60BCE.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: return
   }

   static {
      i();
      long var0 = b ^ 85749029130335L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u009d\u0099\u009aÀÿziÚºd'ÔÁii³\u0084ðÈ\t\u0003D\u0080:æÌLê\u0093\u0016\u00808\u0010\u008c+çè\u001fK\u0089£\fo\u0088srd\u000b/\u0010ò³ÒQÛÀX9\u0012Ø\u0086'íç Õ";
      int var8 = "\u009d\u0099\u009aÀÿziÚºd'ÔÁii³\u0084ðÈ\t\u0003D\u0080:æÌLê\u0093\u0016\u00808\u0010\u008c+çè\u001fK\u0089£\fo\u0088srd\u000b/\u0010ò³ÒQÛÀX9\u0012Ø\u0086'íç Õ"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     e = new String[5];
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

                  var6 = "l$¬Ï=².;À\u0089ÔiÅóA.\u0010\u009anýsMòQÊ\u007f\u009b2ò\u0002Ç\u0007Ð";
                  var8 = "l$¬Ï=².;À\u0089ÔiÅóA.\u0010\u009anýsMòQÊ\u007f\u009b2ò\u0002Ç\u0007Ð".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2892;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D60BCE", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D60BCE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 37;
               case 1 -> 35;
               case 2 -> 3;
               case 3 -> 43;
               case 4 -> 50;
               case 5 -> 17;
               case 6 -> 31;
               case 7 -> 9;
               case 8 -> 24;
               case 9 -> 52;
               case 10 -> 4;
               case 11 -> 33;
               case 12 -> 20;
               case 13 -> 8;
               case 14 -> 6;
               case 15 -> 39;
               case 16 -> 29;
               case 17 -> 57;
               case 18 -> 26;
               case 19 -> 38;
               case 20 -> 34;
               case 21 -> 32;
               case 22 -> 7;
               case 23 -> 16;
               case 24 -> 59;
               case 25 -> 12;
               case 26 -> 42;
               case 27 -> 56;
               case 28 -> 36;
               case 29 -> 40;
               case 30 -> 49;
               case 31 -> 22;
               case 32 -> 11;
               case 33 -> 51;
               case 34 -> 53;
               case 35 -> 1;
               case 36 -> 10;
               case 37 -> 45;
               case 38 -> 62;
               case 39 -> 18;
               case 40 -> 48;
               case 41 -> 47;
               case 42 -> 23;
               case 43 -> 0;
               case 44 -> 13;
               case 45 -> 30;
               case 46 -> 46;
               case 47 -> 15;
               case 48 -> 25;
               case 49 -> 28;
               case 50 -> 27;
               case 51 -> 14;
               case 52 -> 60;
               case 53 -> 61;
               case 54 -> 44;
               case 55 -> 54;
               case 56 -> 5;
               case 57 -> 21;
               case 58 -> 55;
               case 59 -> 41;
               case 60 -> 63;
               case 61 -> 2;
               case 62 -> 19;
               default -> 58;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      k[0] = "_\u0000)GO6C\u001a+\u001bU\"S\u0019`\nQ*U\u001c:G\\3Y\\;\u0000\u00134Y\u001c*\u0006JmS\u001d \u001dX-D\\\r\u0006P!_1!\u0007I&^\u0006";
      k[1] = "\u0016Md\u0010\u000f_\nWfL\u0015K\u001aT-]\u0011C\u001cQw\u0010\u001cZ\u0010\u0011vWS]\u0010QgQ\n\u0004\u001aPmJ\u0018D\r\u0011TW\u0013N\u0016H@Q\u0013^\u001cQw";
      k[2] = void.class;
      l[2] = "java/lang/Void";
      k[3] = ";\r\f\u0004bv'\u0017\u000eXxb7\u0014EI|j1\u0011\u001f\u0004qs=Q\u001eC>t=\u0011\u000fEg-7\u0010\u0005^um Q(E}a;<\u0004Ddf:\u000bOk~`<\u0010\u0019yyg1";
      k[4] = "\u0007Wd'O9\u001bMf{U-\u000bN-jQ%\rKw'\\<\u0001\u000bv`\u0013;\u0001KgfJb\u001eLf~\u0013\u001f\u0001HseX\u001a\u0001@t";
      k[5] = double.class;
      l[5] = "java/lang/Double";
      k[6] = ".v\u0012?Di2l\u0010c^}\"o[rZu$j\u0001?Wl(*\u0013tWh4v\u0010?Au/`\u001af\u0018L.t\u0000aau/`\u001af";
      k[7] = "Xg-/\u000f~D}/s\u0015jT~db\u0011bR{>/\u001c{^;?hS|^{.n\n%A|/vS\\^{.n\n]^p=";
      k[8] = "r~[i}qndY5ge~g\u0012$cmxbHifim`\u0012ą";
      k[9] = "}A~}\u000bF}Ai!\u0007Ig\ni?\u0007\\`{;fW";
      k[10] = "\u0013\u0011y\u000e\u0006\u0015\u000f\u000b{R\u001c\u0001\u001f\b0C\u0018\t\u0019\rj\u000e\u0015\u0010\u0015MkT\u001d\f\u000fMWN\u0004\u0015\b!kI\u0018\u0004\u0019\u0011";
      k[11] = "c?h5\u0001=h0yz|%{7p3";
      k[12] = "ev\u0013K\fVyl\u0011\u0017\u0016BioZ\u0006\u0012Joj\u0000K\u0017NzhZζ";
      k[13] = boolean.class;
      l[13] = "java/lang/Boolean";
      k[14] = "?*,:<l#0.f&x33ew!k5v%{:p61(u:p?6e`7i5v\u0005{:p61(u:p?6";
      k[15] = "f_;&|~zE9zfjjFrkbblC(&o{`\u0003)a |`C8gy%jB2|ke}\u0003?gc{fC9fz%KX(|aeJB1xaelC(";
      k[16] = "\u0005\u0000}7\u0016|\u001b\bgx^|\u0001\u0002\u007f?WgA1y3\\`\f\u0000\u007f3";
      k[17] = "v\u0010d^\u0017\u0003j\nf\u0002\r\u0017z\t-\u0013\t\u001f|\fw^\u0004\u0006pLv\u0019K\u0001p\fg\u001f\u0012Xz\rm\u0004\u0000\u0018mL`\u001f\b\u0006v\ff\u001e\u0011XM\u0007{\u0004#\u001f|\u000eg3\n\u001bi\rm\u0015\u000b\u0002";
      k[18] = "JF7w0OV\\5+*[F_~:.S@Z$w#JL\u001a\u0002,1R@F\u00188!Qdd\u0019";
      k[19] = "\")\u0010\u0003Q&>3\u0012_K2.0YNO:(5\u0003\u0003B#$u\u0004TP'(6Ydq6!:\u0003DL=\u0000:\u0019LD6?";
      k[20] = "@E2={~\\_0aajL\\{pebJY!=`f_[{Ư";
      k[21] = "x]\u001aUq\u0019dG\u0018\tk\rtDS\u0018o\u0005rA\tUќ";
      k[22] = "BS?MY=I\\.\u000283BW*X";
      k[23] = "\u0018iXLRO\u0019i]\n(^\u001ex|\\LL\u001e\u0004\u001dG\u0011\fLdFELPs";
      k[24] = "C\u0004)lA7O\u0001\u007f\u0001Ea\u00124\"gP`\u0018\u0003E8Fd\u001e\u0002;zRs\u0010\u007f|yC3\u0012\u0003,bNp~";
      k[25] = "7w\u001ckd\u0014;rJ\u0006`BfG\u0017`uClpp?cGjq\u000e}wPd\fJ78Ke~Jf5P\n5\bi7Bve\u0013dt.";
      k[26] = "\u001a\u0003Ex\u0010S[\u0014\u0019noRL\u0013cf\tUL\tTY\u0006EM\u000eNno\u0012F\u0017Cd^U_\u0015X\u0001VQNQD}\u0006JC\u0012(";
      k[27] = "do4\u0018O\u00139`j\u001dq\u0003?g+&\u0010\u0014'\u0000jG\rG9{0\bIA";
      k[28] = "67.b\\ce3rx7<04MuS:!)p~r:;!xuMS1'm)Sl4v/f7";
      k[29] = "\u001dZ\u0014;f(ILO0\u001e: \u0018\b)w6YW\u000bs|S\u001e_\u0012#{*Q\\H(\u001e";
      k[30] = "@U`i;{\u0004\u001fd=R3\u007fQt`o \u001f\nv=3\u001f@\u001c?dm\u007f\u001b\u001eb8R";
      k[31] = ".\nw(@(s\u0005)-~+~\t_/\u0018>\u007f\u0003hHG({\u0005i6\u0005<l\u000b\u0014q\u0006-,\th!\u001d oe";
      k[32] = "Cy3FLn\u001d'wC/Χs,gARq\tca_F\f";
      k[33] = "p\u0012s'e5uC1h\u0001kg0o{d{\u001cB{/<5|\u0019yr`\n-\u0017nk|pb\u0011p\u007f\u0001";
      k[34] = "\u0006#\u0013@; \u0006r\u001e[T\b}]byTh\r#GJ&h\\.\\";
      k[35] = "VdlOw']*`BLuVxOU!yK\u0014=Au!\u0005tfC(}:-z\\rpF}aQ1\u001c";
      k[36] = "I?R?+ \u0012=\u000fc\u0014!\r\u0000\u000ezh1v|\u0001ei=\f3\u0007{}@";
      k[37] = "j{X\u000f`d:)\u001fR\u001f3\u0003xQ[\" c#S\u0006~\u001f<5\u001a_ \u007fg7G\u0003\u001f";
      k[38] = "gS\u0016zo0l\u0016Ex\u0003(`\u0017${n?l\u0000\u0015}nSgZ\u0005bimn\bBs\u0003ju\u0004Bm\u007f:n\t\u0001\u0001";
      k[39] = "](\u001aR)^XyX\u001dM\u0000J\t\u001a\u0002 \u0007]G_\u0011t\\\u000e'\u0004\u0013)\u00001v\n\u00040\u001cK9\f\u001a$a";
      k[40] = "{\u001f_T\b^uT^\u0013tӼ\u0015H\u001e\u0002\b\u0019.CP\u000e\u0005\"";
      k[41] = "J$_\r\u00177Do^Jk\u0383$qU\u0004S7X\u007f\u001e\u0005\u0014";
      k[42] = "\u0013-\u0018+\u0003YMs\\.`Ī#xL,\u001dFY7J2\t;";
      k[43] = ",k Fs\u0016'%,KHD,w\u0000@)@&wN\u0005:\u0014}$.^8I!\u001bwB'\u0013,g'Y*P@";
      k[44] = "!J\u001a$JN|ED!tC{n\u001d#\u000fI\u001d\u001c\u0001+JHaL\u001a&\t$";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = H(1560131835287046L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1560131835287046L, 0L);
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
                     k[var4] = var19;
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
               var23 = H(1560131835287046L, 0L);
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
         if (var8 != 'M' && var8 != 'v' && var8 != 229 && var8 != 208) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D60BCE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
