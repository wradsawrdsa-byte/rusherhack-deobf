package org.rusherhack.client;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_FB8FB9 {
   private static final HashMap<String, String> ʅ;
   private static final long a = C_D10D50.a(-2753715873831860802L, -7566112536540722222L, MethodHandles.lookup().lookupClass()).a(38561662231055L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[42];
   private static final String[] f = new String[42];

   public static String ձ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_FB8FB9.a J
      // 03: ldc2_w 20330272138623
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6052021594672099773
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 11: astore 3
      // 12: ldc2_w 6049116578594965298
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/C_FB8FB9.ʅ Ljava/util/HashMap;
      // 1b: aload 0
      // 1c: aload 3
      // 1d: ifnull 6a
      // 20: ldc2_w 6051830216406152788
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 29: ifeq 60
      // 2c: goto 3c
      // 2f: ldc2_w 6052208871632702910
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/C_FB8FB9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ldc2_w 6049116578594965298
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: getstatic org/rusherhack/client/C_FB8FB9.ʅ Ljava/util/HashMap;
      // 45: aload 0
      // 46: ldc2_w 6049232684714145811
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 4f: checkcast java/lang/String
      // 52: areturn
      // 53: ldc2_w 6052208871632702910
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/C_FB8FB9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: ldc2_w 6049116578594965298
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: getstatic org/rusherhack/client/C_FB8FB9.ʅ Ljava/util/HashMap;
      // 69: aload 0
      // 6a: sipush 8233
      // 6d: ldc2_w 5878019510245333193
      // 70: lload 1
      // 71: lxor
      // 72: pop2
      // 73: pop
      // 74: ldc "Trying to resolve username"
      // 76: ldc2_w 6052320572205039189
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast java/lang/String
      // 7f: ldc2_w 6052412819841830322
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 88: pop
      // 89: aload 0
      // 8a: invokedynamic run (Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/C_FB8FB9.lambda$resolvePlayerName$0 (Ljava/lang/String;)V, ()V ]
      // 8f: ldc2_w 6049459734915934355
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast java/lang/Runnable
      // 98: invokestatic org/rusherhack/client/C_C4ACF3.ľ (Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
      // 9b: pop
      // 9c: aload 0
      // 9d: areturn
   }

   static {
      a();
      long var0 = a ^ 93829170984425L;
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
      String var6 = "\u0017g;Çô^'dÐÑïI\u0093;\u0095Åªýx^t%Ñ\u0014\u0087ó«\u000eÐßL\u0013$\u001aM\u008d\u0099D>À\u0095i¡S÷¿³F½mÖU[\u00ad¬\u0092¬9\u000b$®¹\u001f\u0088Ñ\u001eb·\u001b\u0085\u0080PC\u009dNWÑÝ§Ø}Ñ}\f7P\u0090I\u001dÃ¿ÛRÇã©\u000b¯qÚ\u009f\u0093\u0099c8\u0007\u0089>I×,\u001cv\u001câø{æPP¯ÄúxÂÒ¦\u0014íáX}û\u007f¯Ê-#K\u001d\u0089°ßh¢\u009cnnÙ\u001fk=N9o\u001ac6;|\u0081";
      int var8 = "\u0017g;Çô^'dÐÑïI\u0093;\u0095Åªýx^t%Ñ\u0014\u0087ó«\u000eÐßL\u0013$\u001aM\u008d\u0099D>À\u0095i¡S÷¿³F½mÖU[\u00ad¬\u0092¬9\u000b$®¹\u001f\u0088Ñ\u001eb·\u001b\u0085\u0080PC\u009dNWÑÝ§Ø}Ñ}\f7P\u0090I\u001dÃ¿ÛRÇã©\u000b¯qÚ\u009f\u0093\u0099c8\u0007\u0089>I×,\u001cv\u001câø{æPP¯ÄúxÂÒ¦\u0014íáX}û\u007f¯Ê-#K\u001d\u0089°ßh¢\u009cnnÙ\u001fk=N9o\u001ac6;|\u0081"
         .length();
      char var5 = 'h';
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
                     b = var9;
                     c = new String[4];
                     ʅ = new HashMap<>();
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

                  var6 = "\u0090ª®&zlÑ$\u001e¿\f>xn==8ìî'°]p\u0087\u0014XxÅ?ÜÃÔ\u0017\u0087\u0094Ïl\u0015CÒ\u009c|1.ot\u0000E¿³å\u001cÀáR£Ì\t§í\u0086ã\u0003S\u0007\t¾\u0013«ì\u0084ê\u0094";
                  var8 = "\u0090ª®&zlÑ$\u001e¿\f>xn==8ìî'°]p\u0087\u0014XxÅ?ÜÃÔ\u0017\u0087\u0094Ïl\u0015CÒ\u009c|1.ot\u0000E¿³å\u001cÀáR£Ì\t§í\u0086ã\u0003S\u0007\t¾\u0013«ì\u0084ê\u0094"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27415;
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
            throw new RuntimeException("org/rusherhack/client/C_FB8FB9", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_FB8FB9" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 60;
               case 1 -> 57;
               case 2 -> 21;
               case 3 -> 59;
               case 4 -> 16;
               case 5 -> 49;
               case 6 -> 28;
               case 7 -> 20;
               case 8 -> 18;
               case 9 -> 17;
               case 10 -> 22;
               case 11 -> 32;
               case 12 -> 15;
               case 13 -> 3;
               case 14 -> 24;
               case 15 -> 47;
               case 16 -> 27;
               case 17 -> 2;
               case 18 -> 12;
               case 19 -> 9;
               case 20 -> 56;
               case 21 -> 25;
               case 22 -> 33;
               case 23 -> 19;
               case 24 -> 42;
               case 25 -> 8;
               case 26 -> 37;
               case 27 -> 10;
               case 28 -> 6;
               case 29 -> 31;
               case 30 -> 13;
               case 31 -> 4;
               case 32 -> 46;
               case 33 -> 62;
               case 34 -> 35;
               case 35 -> 23;
               case 36 -> 45;
               case 37 -> 43;
               case 38 -> 7;
               case 39 -> 0;
               case 40 -> 50;
               case 41 -> 5;
               case 42 -> 14;
               case 43 -> 11;
               case 44 -> 54;
               case 45 -> 30;
               case 46 -> 44;
               case 47 -> 51;
               case 48 -> 53;
               case 49 -> 38;
               case 50 -> 52;
               case 51 -> 34;
               case 52 -> 26;
               case 53 -> 41;
               case 54 -> 39;
               case 55 -> 29;
               case 56 -> 58;
               case 57 -> 63;
               case 58 -> 48;
               case 59 -> 36;
               case 60 -> 61;
               case 61 -> 1;
               case 62 -> 40;
               default -> 55;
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
      e[0] = "m\u001d\u0007hdNb\b_\\\u0018i";
      e[1] = "^^W4\n\u0014UQF{w\fFVO2";
      e[2] = "gU\u0019'z\nk]\u0018l3\u0002wU\u001a'W\u0016kT1ex\baT\u0000";
      e[3] = ".\u0010\nD\u0016D2\n\b\u0018\fP\"\tC\t\bX$\f\u0019D̟";
      e[4] = "\f,2Me\"\u0012$(\u0002\u00036\u0015%\tM;";
      e[5] = "\u0017A\u0005\u001d\b\u0000\u001bI\u0004VA\b\u0007A\u0006\u001d%\u001c\u001b@'Q\u0005\n\u0017Z";
      e[6] = "\fq\u0004=\u0017Y\u0010k\u0006a\rM\u0000hMp\tE\u0006m\u0017=к";
      e[7] = ".Ry\u0017(H2H{K2\\\"K0Z5O$\u000erV=Z(Ny\u0017\u0016R&G{K";
      e[8] = "\u0011\u0019\u0007py\u000f\r\u0003\u0005,c\u001b\u001d\u0000N=g\u0013\u001b\u0005\u0014pj\n\u0017E\u0015*b\u0016\rE7;i/\n\u0002\f-";
      e[9] = ".\u001f\fYiP!\nTP3J4P2L3N\u0016\u001b\tH(P7\u001b^z(Z=6\u001bV#R!\f";
      e[10] = "\f\u0003A9v\n\u0003\u0016\u00190,\u0010\u0016L\u007f,,\u00144\u0007D(7\n\u0015\u0007";
      e[11] = "s\u0003n\u0006Nfx\f\u007fI#fx\u0011k";
      e[12] = "\u0015\u000b(i\u001eh\u001e\u00049&\u007ff\u0015\u000f=|";
      e[13] = "\u0014oe(PN\bugtJZ\u0018v,eMI\u001e3niE\\\u0012se(kw\u0014z";
      e[14] = "!Y9L\u007fRTy2Cn\u001d5w9HjGA";
      e[15] = void.class;
      f[15] = "java/lang/Void";
      e[16] = "\u00121\u001e\u0002\t'\u000e+\u001c^\u00133\u001e(WO\u0017;\u0018-\r\u0002\u001a\"\u0014m\u000bI\u00156\u00181Wh\t3\n\u000e\u0016H\u001e";
      e[17] = "\u001a?'\u0012\u0001=\u0006%%N\u001b)\u0016&n_\u001f!\u0010#4\u0012ħ";
      e[18] = "\u0007N\tAiD\fA\u0018\u000e\u0015]\u0003A\u001eB+M";
      e[19] = "Z\u001b\u000ex<]D\u0013\u00147qG^\u0019\rk`M^\u000eV_g\\E\b\u001d";
      e[20] = boolean.class;
      f[20] = "java/lang/Boolean";
      e[21] = "2~Fi\nD.dD5\u0010P>g\u000f$\u0014X8bUiɣ";
      e[22] = "c:";
      e[23] = "x\u007f\u0004\u00196Dx\u007f\u0013E:Kb4\u0013[:^eEA\u0002j";
      e[24] = ",\u0002Fz$ 0\u0018D&>4 \u001b\u000f79'&^B;;8\"\u001eEz&',\u0013D'%<-\u0017\u000f\u001798.\u0011O0\u0006',\u0013D'%<-\u0017r=8>";
      e[25] = "l\u0005)5^H/\u001crJG\u000f<\f5',\r.\u0015r)@\u001b>\u0017IwL\u0015.\u0017t4UNQ";
      e[26] = "hP\u000eL}no\u0016\u000b\\Ll<P?]\u0017\u007f+M\u0010IL{.\\ME m>^v";
      e[27] = "C:%\u0012\u0019v\u001e40Qgʉynj\u0016Wy\u0019,6V\u0005";
      e[28] = "\u0006ll~S^D0,,.QP!T~K^Tgm\"\u0012F^]d+NW\u0007d8rV]=";
      e[29] = "m.3\u0015g\u0014h3e\u001f\t\u0002; ^\u000bv\u001dm?2\u001df\u001fVe\"\u000bc\\;bd\u000esm";
      e[30] = "cqR.^\u0018 jB54Ջ_.QpQ\u001c:x\u0019,\u0005";
      e[31] = "ll===8u53&Gž\u00078#?v(7m:~|Hk+(:?5nl\"xG";
      e[32] = "Z\u00028?_(\u0005\u001an2:+\n\u0018k\u0000W,=\u0013~2W+\u001b~:/Z/\u0015Cy6\u0001PY\u001174Qk\u0002\u0012m6:o\u000eAn!SkZ\u001afO";
      e[33] = "\u0018T\n\u00047\u007fZ\bJVJtD\u0003N]+yX&_EJ/F\u0005[\u000ess\u001f\u001dQ4'tYZ\\\b)\u007fB\u00172";
      e[34] = "b@Gj4\u0004=X\u0011gQ\u001b1~\u0003}7|o\u0002Dhj\u0005gAFtQB0\f\u0003qj\u00193V\u0001\u001a";
      e[35] = "A[\u007fr\u0006~E\u000f$zh}\u0019^1\u001bXr\u001e[z\"\u0004+\u0006Q@";
      e[36] = "!i\u000b8q(w(\u000b2\u001dȓO:\u00024ptve\u0004er\u0012";
      e[37] = "N\\s\u0019\u0002\u001eEZ}\b`\u001f\u0016\u001agg\u0018\u001f\u000f[b\u000b\u000e\u000f\r`hY\u000eQD\u0010>\\\u000f\r\u007f\tb\u0000\t\n\u001a\u00129\u001b\u001c`";
      e[38] = "j-Sg\u0019\u0004x9Sk~G\u00003@{E\bl%Py~\u0013\u007f;\u0004h\u0012\u0005o9?";
      e[39] = "Kh\u001bH\u000bq\u0016f\u000e\u000bujqh\u0000MJs\u001b9\u001cEM\u0003\u001eb\\K\u0005iO~TLu";
      e[40] = "Wo\u001f\u000eIUYrZJ(B8n\u001dC\u0013\rTx\rA(\u0016GfYPD\u0000Wdb";
      e[41] = "to\u0017knM63W9\u0013U2\"/kvM&d\u00167/U,^\u001f>sDugCgkNOnJ;z\u0017v2\u0013#p-";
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
               var12 = b(875898153148952L, 0L);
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
               var23 = b(875898153148952L, 0L);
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
               var23 = b(875898153148952L, 0L);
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
         if (var8 != 253 && var8 != 223 && var8 != 197 && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 164) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 197) {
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
         throw new RuntimeException("org/rusherhack/client/C_FB8FB9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
