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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class C_F1875B extends Command {
   private static final long b = C_D10D50.a(1245801193762482906L, -6520083110581664879L, MethodHandles.lookup().lookupClass()).a(193914353651026L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[35];
   private static final String[] i = new String[35];

   @CommandExecutor
   private String Ѳ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F1875B.b J
      // 03: ldc2_w 12686021797109
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2087713301831247139
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A2CE92.ն ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -2087488750298665296
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 88
      // 1f: ldc2_w -2087524973741135519
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 28: instanceof org/rusherhack/client/impl/C_0DF0B1
      // 2b: ifeq 7f
      // 2e: goto 3e
      // 31: ldc2_w -2087391272966377375
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/impl/C_F1875B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: ldc2_w -2087604749943991590
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: getstatic org/rusherhack/client/impl/C_4DBC7D.ƹ Lorg/rusherhack/client/impl/C_4DBC7D;
      // 47: ldc2_w -2088138466257360640
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/client/impl/C_4DBC7D.ǝ ()Lorg/rusherhack/client/api/ui/window/view/RichTextView;
      // 50: ldc2_w -2087308841440841158
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/client/api/ui/window/view/RichTextView.clear ()V
      // 59: sipush 8116
      // 5c: ldc2_w 1479434440397650639
      // 5f: lload 1
      // 60: lxor
      // 61: pop2
      // 62: pop
      // 63: ldc "<enc:20c7028e>"
      // 65: ldc2_w -2088000738863754479
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/String
      // 6e: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 71: areturn
      // 72: ldc2_w -2087391272966377375
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/impl/C_F1875B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: ldc2_w -2087488750298665296
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 88: ldc2_w -2087949774489342369
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 91: ldc2_w -2087277318770789019
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: invokevirtual net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 9a: bipush 5
      // 9b: bipush 3
      // 9c: ishr
      // 9d: bipush 1
      // 9e: dup
      // 9f: pop2
      // a0: ldc2_w -2088242336634703839
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: invokevirtual net/minecraft/class_338.method_1808 (Z)V
      // a9: sipush 3189
      // ac: ldc2_w 2358242169222555912
      // af: lload 1
      // b0: lxor
      // b1: pop2
      // b2: pop
      // b3: ldc "<enc:4b082a6e>"
      // b5: ldc2_w -2088087390967882991
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: checkcast java/lang/String
      // be: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // c1: areturn
   }

   public C_F1875B() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_F1875B.b J
      // 03: ldc2_w 38785269026636
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8592908633572773532
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A2CE92.ն ()[Lorg/rusherhack/core/setting/Setting;
      // 11: bipush 3
      // 12: aload 0
      // 13: dup_x1
      // 14: sipush 5223
      // 17: ldc2_w 7833795594757937830
      // 1a: lload 1
      // 1b: lxor
      // 1c: pop2
      // 1d: pop
      // 1e: ldc "||zqm"
      // 20: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 23: sipush 30403
      // 26: ldc2_w 6300945909207791616
      // 29: lload 1
      // 2a: lxor
      // 2b: pop2
      // 2c: pop
      // 2d: ldc "Clear chat and console output"
      // 2f: invokespecial org/rusherhack/client/api/feature/command/Command.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 32: bipush 1
      // 33: dup
      // 34: pop2
      // 35: anewarray 88
      // 38: bipush 1
      // 39: dup
      // 3a: pop2
      // 3b: dup
      // 3c: bipush 2
      // 3d: bipush 5
      // 3e: iand
      // 3f: bipush 1
      // 40: dup
      // 41: pop2
      // 42: sipush 8003
      // 45: ldc2_w 7954848458982265219
      // 48: lload 1
      // 49: lxor
      // 4a: pop2
      // 4b: pop
      // 4c: ldc "||m"
      // 4e: ldc2_w -8593792387080294232
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/String
      // 57: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 5a: aastore
      // 5b: dup
      // 5c: bipush 4
      // 5d: bipush 5
      // 5e: ixor
      // 5f: dup
      // 60: dup
      // 61: pop2
      // 62: sipush 27386
      // 65: ldc2_w 6505251819903476797
      // 68: lload 1
      // 69: lxor
      // 6a: pop2
      // 6b: pop
      // 6c: ldc "cl"
      // 6e: ldc2_w -8593775547652654936
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/lang/String
      // 77: aastore
      // 78: dup
      // 79: bipush 2
      // 7a: bipush 1
      // 7b: dup
      // 7c: pop2
      // 7d: sipush 22025
      // 80: ldc2_w 8564703737186539724
      // 83: lload 1
      // 84: lxor
      // 85: pop2
      // 86: pop
      // 87: ldc "||zqq"
      // 89: ldc2_w -8593792387080294232
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast java/lang/String
      // 92: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 95: aastore
      // 96: ldc2_w -8592985500124423401
      // 99: lload 1
      // 9a: invokedynamic ô (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_F1875B.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: astore 3
      // a0: aload 3
      // a1: ifnonnull db
      // a4: ldc2_w -8593021267174373523
      // a7: lload 1
      // a8: pop2
      // a9: pop2
      // aa: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // ad: ifeq d1
      // b0: goto c0
      // b3: ldc2_w -8597036897888707624
      // b6: lload 1
      // b7: pop2
      // b8: pop2
      // b9: checkcast net/minecraft/class_151
      // bc: invokestatic org/rusherhack/client/impl/C_F1875B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bf: athrow
      // c0: bipush 0
      // c1: goto d2
      // c4: ldc2_w -8597036897888707624
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/impl/C_F1875B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: bipush 1
      // d2: ldc2_w -8593399318507502221
      // d5: lload 1
      // d6: pop2
      // d7: pop2
      // d8: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // db: return
   }

   static {
      d();
      long var0 = b ^ 94432595020534L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "¿p\u0004E\u0017C\u007fx\u0083aR¦ê\u0017\\Õ\u0010Ûô¼ô\u008d\r^ûþU\u008eß¶Ð©\u00010ïr\u009eEÀ98\u008e/8æSh\u00047Hxó\u0012¦vÏjÜ\u0090<¦(8Q`}77eE¬òñ\u0002\u008f\u008cGÖ½Üm\u001d\u0018P\u009cÚ7\u0010Væ\u0001Ó\u000fÙ¼X6yô2î4Vê\u001f»æ\u0010bÚ¶UµóG\"Ø(¢Êu$\",";
      int var8 = "¿p\u0004E\u0017C\u007fx\u0083aR¦ê\u0017\\Õ\u0010Ûô¼ô\u008d\r^ûþU\u008eß¶Ð©\u00010ïr\u009eEÀ98\u008e/8æSh\u00047Hxó\u0012¦vÏjÜ\u0090<¦(8Q`}77eE¬òñ\u0002\u008f\u008cGÖ½Üm\u001d\u0018P\u009cÚ7\u0010Væ\u0001Ó\u000fÙ¼X6yô2î4Vê\u001f»æ\u0010bÚ¶UµóG\"Ø(¢Êu$\","
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[7];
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

                  var6 = "\u0097i«|{Ë\u0014ÖÔ>è\u0007â¶¶fn\u0092Ç\u00198S³\r°vli\rí\u0016|\u0010Ø½ý³ÄróÜ\u0019\u0015ü5\u0080²\u008c\u008b";
                  var8 = "\u0097i«|{Ë\u0014ÖÔ>è\u0007â¶¶fn\u0092Ç\u00198S³\r°vli\rí\u0016|\u0010Ø½ý³ÄróÜ\u0019\u0015ü5\u0080²\u008c\u008b".length();
                  var5 = ' ';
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

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1656;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_F1875B", var10);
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
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F1875B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 9;
               case 1 -> 22;
               case 2 -> 33;
               case 3 -> 21;
               case 4 -> 32;
               case 5 -> 14;
               case 6 -> 6;
               case 7 -> 2;
               case 8 -> 58;
               case 9 -> 50;
               case 10 -> 48;
               case 11 -> 40;
               case 12 -> 31;
               case 13 -> 59;
               case 14 -> 41;
               case 15 -> 27;
               case 16 -> 28;
               case 17 -> 24;
               case 18 -> 35;
               case 19 -> 17;
               case 20 -> 43;
               case 21 -> 4;
               case 22 -> 57;
               case 23 -> 49;
               case 24 -> 3;
               case 25 -> 61;
               case 26 -> 63;
               case 27 -> 39;
               case 28 -> 12;
               case 29 -> 54;
               case 30 -> 13;
               case 31 -> 45;
               case 32 -> 16;
               case 33 -> 7;
               case 34 -> 8;
               case 35 -> 30;
               case 36 -> 11;
               case 37 -> 19;
               case 38 -> 26;
               case 39 -> 37;
               case 40 -> 60;
               case 41 -> 38;
               case 42 -> 52;
               case 43 -> 51;
               case 44 -> 15;
               case 45 -> 62;
               case 46 -> 34;
               case 47 -> 5;
               case 48 -> 53;
               case 49 -> 1;
               case 50 -> 42;
               case 51 -> 0;
               case 52 -> 56;
               case 53 -> 44;
               case 54 -> 10;
               case 55 -> 46;
               case 56 -> 25;
               case 57 -> 20;
               case 58 -> 47;
               case 59 -> 23;
               case 60 -> 55;
               case 61 -> 36;
               case 62 -> 29;
               default -> 18;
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

   private static void d() {
      h[0] = "t\u0001wq3\u0000h\u001bu-)\u0014x\u0018><-\u001c~\u001ddq(\u0018k\u001f>-$\u001b\u007f\u0016bqȬ";
      h[1] = "\u001dk{|oZ\u0016dj3\u0012B\u0005ccz";
      h[2] = "}W!*\u000emaM#v\u0014yqNhg\u0013jw\u000b'j\u0015usQ/k\u00126SK/i\u001dl{J(";
      h[3] = "d0>:a}x*<f{ih)ww|znl*qg|b,>:@m\u007f60zt";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = "U\u001eMhoII\u0004O4u]Y\u0007\u0004%rN_BI)pQ[\u0002Nh\\^I\u0018X'~Hy\u0003G+|R^";
      h[6] = "+>_\u0018\u0017\r^\u001eT\u0017\u0006B#\u0006G\u0010\u000f\u000bK";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "n\u0007\u0011*O<r\u001d\u0013vU(b\u001eXgQ d\u001b\u0002*T$q\u0019XȌ";
      h[9] = "\u000fT7wr\r&m+mpQ<y;n;@;j=+fF l1kr\r\u0007},q|M3#";
      h[10] = "=\\*P9|!F(\f#h1Ec\u001d'`7@9P\"d\"Bcή";
      h[11] = "\u0010\u0010B#/n\u0010\u0010U\u007f#a\n[Ua#t\r*\u00078s";
      h[12] = "1`xCz}1`o\u001fvr++o\u0001vg,Z?^/";
      h[13] = "+'\u0016STK7=\u0014\u000fN_'>_\u001eJW!;\u0005SOS49_ή";
      h[14] = "G\u0007K`N7[\u001dI<T#K\u001e\u0002-P+M\u001bX`]2A[Y'\u00125A\u001bH!Kl^\u001cI9\u0012\u0010A\u0016D\u001aY:\\#E+K";
      h[15] = "/\u0018Yrz2/\u0018N.v=5SN0v(2\"\u001em'";
      h[16] = "\u001fm\u0002<d7\u001fm\u0015`h8\u0005&\u0015~h-\u0002WE 0";
      h[17] = "v1LT\rlv1[\b\u0001clz[\u0016\u0001vk\u000b\fIW";
      h[18] = ".y7jbf2c56xr\"`~'|z$e$jqc(%\u0017(\u007fq g#";
      h[19] = "M\u0011\u0018\u001fwmF\u001e\tP\u0016cM\u0015\r\n";
      h[20] = "`jbPoxm45\r\u000el=um\u000bb^i95\\\u000e2=ljQwl?gql3i:yi\u0011ngl7\r";
      h[21] = "D(\b&`\u0013\u001byD8\u0000Ʃu{\u00139}\u0012\u001bvB%\u007f|";
      h[22] = "X{\u0016\u000e9\u0018\u00036\u0006>ɦdJt\nZ|\nT \u0001>;Z\\.[P%\u000eWJ";
      h[23] = "{.-P#\u0017y<qPA^B$/O%M,:{DA\n|2u\u001e/\u0014(9\u0011";
      h[24] = "Y&L7-+A'\u001eq\u0010;Q-AgGl\u000fx\u0018\u000bz0\b}[hk*W<";
      h[25] = "B\fx\u0004\b\u0012\u0015Z*Ufϰx\\z]\u0001\u0016\u0001\u0002xV\u001a+";
      h[26] = "9\u0010\u000bMNHnH]G*HiF)NKH~G\u001b*\u0016XeP\u0001\u0016V\u0010;\u0010`\u0017JKuN\u001dJD\u001d;*";
      h[27] = "\u0016@d\t[\u0011\u0016\u0002d\u00194Ր(Dx_\u0004TZ\ny\u0004Y.";
      h[28] = "FeC6\u0006>\u00113\u0011ghǣ|5Ao\u000f:\u0005kCd\u0014\u0007AnFz\fz\u001c`\u00104h";
      h[29] = "A;n\u001271\u001ej\"\fWǯp0%\f8>\u001fot@&";
      h[30] = "H\u0015U\u0012ZJP\u0014\u0007TgZ@\u001eXB0\r\u001eN\u0001.\rOF\u0014LD\u001bN\u0011\u0013";
      h[31] = "\u00146\u0015\u0010\u000b\f\u0010=\u0019\u0006n\u0016\u0014D\u001e\t\u0007OB:\u0006\bU\t";
      h[32] = "\u0002;(`\u00173\fa5a(:=0w5Ak\u0004q/sNS\r?rf\u0010jLg4i(";
      h[33] = "4cv,yQ92j.\u0017T9do+\u0017\u0002=cv5j_358Q";
      h[34] = "uPMmj>dJ\u0012,\u00148rI\u00157x\n&\nIk\u0014m|ZI1e`\"\r\u0014P";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(1348592401514923L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1348592401514923L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(1348592401514923L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 'q' && var8 != 'b' && var8 != 195) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F1875B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
