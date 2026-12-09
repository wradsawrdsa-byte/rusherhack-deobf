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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class C_27BC2F extends Command {
   private static final long b = C_D10D50.a(-1829617556746977933L, 5959474725498183236L, MethodHandles.lookup().lookupClass()).a(113654240703172L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   public C_27BC2F() {
      long var1 = b ^ 59823915382432L;
      int var10001 = 4 ^ 5;
      short var10003 = 22703;
      long var10004 = 8578342067832908718L ^ var1;
      short var7 = 17540;
      long var10005 = 7976716524422428546L ^ var1;
      super("toggle", "Toggle features on/off");
      int var4 = 1;
      String[] var3 = new String[var10001];
      var4 = (boolean)1;
      var4 = 2 & 5;
      boolean var8 = true;
      var10005 = -4977767804051442442L;
      var3[var4] = "3";
      b<"Í">(this, var3, -4978601260925633451L, var1);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"feature", "state"})
   private String И(IFeature param1, Optional<Boolean> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_27BC2F.b J
      // 003: ldc2_w 40623422131244
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4640344887104660825
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: aload 5
      // 019: ifnull 043
      // 01c: instanceof org/rusherhack/core/interfaces/IToggleable
      // 01f: ifeq 0ef
      // 022: goto 032
      // 025: ldc2_w 4640079613642040405
      // 028: lload 3
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/C_27BC2F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: aload 1
      // 033: goto 043
      // 036: ldc2_w 4640079613642040405
      // 039: lload 3
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_151
      // 03f: invokestatic org/rusherhack/client/impl/C_27BC2F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 042: athrow
      // 043: checkcast org/rusherhack/core/interfaces/IToggleable
      // 046: astore 0
      // 047: aload 2
      // 048: aload 0
      // 049: dup
      // 04a: ldc2_w 4640128096602696186
      // 04d: lload 3
      // 04e: pop2
      // 04f: pop2
      // 050: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 053: pop
      // 054: invokedynamic accept (Lorg/rusherhack/core/interfaces/IToggleable;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/interfaces/IToggleable.setToggled (Z)V, (Ljava/lang/Boolean;)V ]
      // 059: aload 0
      // 05a: dup
      // 05b: ldc2_w 4640128096602696186
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 064: pop
      // 065: invokedynamic run (Lorg/rusherhack/core/interfaces/IToggleable;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/core/interfaces/IToggleable.toggle ()V, ()V ]
      // 06a: ldc2_w 4639872928279832507
      // 06d: lload 3
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/Runnable
      // 073: checkcast java/util/function/Consumer
      // 076: invokevirtual java/util/Optional.ifPresentOrElse (Ljava/util/function/Consumer;Ljava/lang/Runnable;)V
      // 079: aload 1
      // 07a: ldc2_w 4640735649302001439
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 085: aload 0
      // 086: ldc2_w 4639991032135738077
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: invokeinterface org/rusherhack/core/interfaces/IToggleable.isToggled ()Z 1
      // 091: ifeq 0b9
      // 094: sipush 9378
      // 097: ldc2_w 8882802983800302893
      // 09a: lload 3
      // 09b: lxor
      // 09c: pop2
      // 09d: pop
      // 09e: ldc " !"
      // 0a0: ldc2_w 4640263227824676718
      // 0a3: lload 3
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast java/lang/String
      // 0a9: goto 0ce
      // 0ac: ldc2_w 4640079613642040405
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/C_27BC2F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: sipush 16126
      // 0bc: ldc2_w 2661915697786746736
      // 0bf: lload 3
      // 0c0: lxor
      // 0c1: pop2
      // 0c2: pop
      // 0c3: ldc "(.!"
      // 0c5: ldc2_w 4640809970718199418
      // 0c8: lload 3
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/String
      // 0ce: sipush 26629
      // 0d1: ldc2_w 6941930198040846732
      // 0d4: lload 3
      // 0d5: lxor
      // 0d6: pop2
      // 0d7: pop
      // 0d8: ldc "Toggled "
      // 0da: dup_x2
      // 0db: pop
      // 0dc: sipush 7156
      // 0df: ldc2_w 7113991943741035135
      // 0e2: lload 3
      // 0e3: lxor
      // 0e4: pop2
      // 0e5: pop
      // 0e6: ldc " to "
      // 0e8: swap
      // 0e9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 0ee: areturn
      // 0ef: sipush 634
      // 0f2: ldc2_w 2577219193757748214
      // 0f5: lload 3
      // 0f6: lxor
      // 0f7: pop2
      // 0f8: pop
      // 0f9: ldc "Feature is not toggleable"
      // 0fb: ldc2_w 4640263227824676718
      // 0fe: lload 3
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/String
      // 104: areturn
   }

   static {
      d();
      long var0 = b ^ 4691697942942L;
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
      String var6 = "Ò8ú\u0087?vüF\u0017ã\u0099x\u000fV~Þ\u0010\u001f\u0095$×\u0002eóaû\u008d\u008e6¤7öü\u00107ÍÓ\u0016}\u0095\u0085z¤Ù\u008eñíMn\u00130\u0087Éhúâjc\u000eB\"L\u0003\u0099\u0081ª;äÕJÊ\u001a§Z^úý³\u0006\u009cO÷\u0096=}\u0093\u009be\u0087:k`VÇÝþ^\u0099/\u0010H$¸Å-GÃà |d(¬\u001cR#";
      int var8 = "Ò8ú\u0087?vüF\u0017ã\u0099x\u000fV~Þ\u0010\u001f\u0095$×\u0002eóaû\u008d\u008e6¤7öü\u00107ÍÓ\u0016}\u0095\u0085z¤Ù\u008eñíMn\u00130\u0087Éhúâjc\u000eB\"L\u0003\u0099\u0081ª;äÕJÊ\u001a§Z^úý³\u0006\u009cO÷\u0096=}\u0093\u009be\u0087:k`VÇÝþ^\u0099/\u0010H$¸Å-GÃà |d(¬\u001cR#"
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

                  var6 = "d\u0082äÁiÄ+ß8\u0095¢\u0012rA\u008e/\u008d\"sQ>l%\\\u008bV\u008cÏ\u001c\u000e\u0083v\u008fG¹\"Y5\u0093y\u0018\u0002\u0011ì\u0091\u0091±´\"ëøz[\u0002\\ÁÇ\u0015Sc\u0017\u007fî¦@";
                  var8 = "d\u0082äÁiÄ+ß8\u0095¢\u0012rA\u008e/\u008d\"sQ>l%\\\u008bV\u008cÏ\u001c\u000e\u0083v\u008fG¹\"Y5\u0093y\u0018\u0002\u0011ì\u0091\u0091±´\"ëøz[\u0002\\ÁÇ\u0015Sc\u0017\u007fî¦@"
                     .length();
                  var5 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2542;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_27BC2F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_27BC2F" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 3;
               case 1 -> 31;
               case 2 -> 58;
               case 3 -> 52;
               case 4 -> 23;
               case 5 -> 44;
               case 6 -> 0;
               case 7 -> 8;
               case 8 -> 47;
               case 9 -> 41;
               case 10 -> 50;
               case 11 -> 32;
               case 12 -> 53;
               case 13 -> 18;
               case 14 -> 1;
               case 15 -> 55;
               case 16 -> 40;
               case 17 -> 21;
               case 18 -> 59;
               case 19 -> 46;
               case 20 -> 19;
               case 21 -> 11;
               case 22 -> 35;
               case 23 -> 13;
               case 24 -> 57;
               case 25 -> 26;
               case 26 -> 12;
               case 27 -> 29;
               case 28 -> 33;
               case 29 -> 61;
               case 30 -> 15;
               case 31 -> 2;
               case 32 -> 43;
               case 33 -> 6;
               case 34 -> 30;
               case 35 -> 36;
               case 36 -> 49;
               case 37 -> 7;
               case 38 -> 45;
               case 39 -> 25;
               case 40 -> 27;
               case 41 -> 14;
               case 42 -> 20;
               case 43 -> 28;
               case 44 -> 54;
               case 45 -> 39;
               case 46 -> 34;
               case 47 -> 42;
               case 48 -> 22;
               case 49 -> 24;
               case 50 -> 17;
               case 51 -> 38;
               case 52 -> 4;
               case 53 -> 16;
               case 54 -> 51;
               case 55 -> 56;
               case 56 -> 37;
               case 57 -> 10;
               case 58 -> 60;
               case 59 -> 5;
               case 60 -> 63;
               case 61 -> 62;
               case 62 -> 9;
               default -> 48;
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
      h[0] = "e{u=ajyawa{~ib<p|mo'q|~rkgv=R}y}`rpkIf\u007f~rqn";
      h[1] = "D9H-CU1\u0019C\"R\u001aL\u0001P%[S$";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "@8MIzx\\\"O\u0015`lL!\u0004\u0004g\u007fJdO\u0011mc[dY\u0012j~L8C\u0005m#|?H\u0014k\u007fF(O\u0015Jl\\/";
      h[4] = "o\u0018^E [d\u0017O\n]Cw\u0010FC";
      h[5] = "uIRf^IkAH)?^uMGs\u0003";
      h[6] = "5\u001b\u001e\u0006\u0018S>\u0014\u000fIy]5\u001f\u000b\u0013";
      h[7] = "*-l2Cd67nnYp&4%\u007f]x 1\u007f2X|53%¦";
      h[8] = "?\u0010\u001d\u00161\n#\n\u001fJ+\u001e3\tT[,\r5L\u0013V7\u001a\"\u0004\u001b[&\f~+4Y.\u001a4";
      h[9] = "\u0002D\u0012\u0004\t\u0001\u001e^\u0010X\u0013\u0015\u000e][I\u0014\u0006\b\u0018\u0016E\u0016\u0019\fX\u0011\u0004\u001a\u0006\nC\u0018O\u0015\u0000Ce\u0001X\u0012\u001a\nu\u0014Z\u000f\u0001\u001fS";
      h[10] = "pKJ\u0010A~nCP_ {nCS\u001f\u000eg";
      h[11] = "\\z^l\r9BrD#E9Xx\\dL\"\u0018XGcP9[~Z";
      h[12] = "\u0012nxN\u0001J\u0019ai\u0001}S\u0016aoMCC";
      h[13] = "xiD`J:dsF<P.tp\r-T&ruW`Q\"gw\rӚ";
      h[14] = "\u0016!\r,\"\u0015\u0016!\u001ap.\u001a\fj\u001an.\u000f\u000b\u001bH7~";
      h[15] = "=\u0006kx;O!\u001ci$![1\u001f\"5&H7Ze8=_ \u0012m5,I|=X9.]>\u0011m4%_";
      h[16] = boolean.class;
      i[16] = "java/lang/Boolean";
      h[17] = "+0O2^Oh5V}:\b}(M!@\u001fV6V\u0006G\u0016tQ\f+\u0001\u0012{3A:C\u0015\u0010m[{Z\u0019r J9]r";
      h[18] = "g=\u00196\u000fH0oOp>ɲZ=LqQ\u001c1v\u00141D,";
      h[19] = "XTZ\u000bc4\u0014P\\\u0019\u0006{f\f\u001f\u001cig\rGG\\|W]\rX\u000e6<\u0016U\u0018\u001b\u0006";
      h[20] = "Lk\u000f\u00152Y\u001c{\u0006vdT\u001bS\u0002\u0017dC\u001aaf\bvU\u0006b\u0006\u0015tFw#\u001a\f`W\u0017q\rMj8";
      h[21] = "+L\u0010\u000e\u001aVh\u0017A\u000b$^zwR[_RrSoLi[oB(\u0006\u001a^nWY\bK@~/\u0018S\u0019\u0005/\u0013E\r\u001aB\u0014\u0016TLIPtDC\rC?";
      h[22] = "\t\u001d+\u0011B\u0017\\\u00011\u00192G8\u0010t\u000b^\\C\u001d+EQ.QE9\u0016@U\\\u001aw\u00192";
      h[23] = "\u000f]j\u0017iJ\u0000D`E\u000f\u0017\u001d}}C`\u0012\u000bM\u001aFn\u0017\nBqG~\u0018\u0004!";
      h[24] = "qn*`) ,0kj\u0011<K7i&~  |1fk\u0010p6.4!{;nn!\u0011";
      h[25] = "+k\u0010\u0014,&\u007f(\u0013\u0000H7x):\u0016-5\u0015nF\u0002'h~%\u001eB2X";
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
               var12 = n(440366002484208L, 0L);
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
               var23 = n(440366002484208L, 0L);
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
               var23 = n(440366002484208L, 0L);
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
         if (var8 != 214 && var8 != 248 && var8 != 'k' && var8 != 240) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 231) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_27BC2F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
