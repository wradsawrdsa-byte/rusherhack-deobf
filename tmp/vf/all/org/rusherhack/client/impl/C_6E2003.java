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
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_6E2003 extends Command {
   private static final long b = C_D10D50.a(4478517581917162245L, 617355123724949228L, MethodHandles.lookup().lookupClass()).a(142260485838148L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[40];
   private static final String[] i = new String[40];

   @CommandExecutor
   @CommandExecutor$Argument({"server"})
   public String ի(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6E2003.b J
      // 03: ldc2_w 75056185681137
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5305012827280757283
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_20C327.М ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne 8a
      // 1c: ldc2_w 5304731400482750588
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25: ldc2_w 5300883426746128623
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2e: ifnull 78
      // 31: goto 41
      // 34: ldc2_w 5304889319272149169
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/client/impl/C_6E2003.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: ldc2_w 5304731400482750588
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a: ldc2_w 5300883426746128623
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 53: ldc2_w 5305084287341488994
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: getstatic net/minecraft/class_638.field_61021 Lnet/minecraft/class_2561;
      // 5c: ldc2_w 5300774252012249327
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_2561
      // 65: invokevirtual net/minecraft/class_638.method_8525 (Lnet/minecraft/class_2561;)V
      // 68: goto 78
      // 6b: ldc2_w 5304889319272149169
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/C_6E2003.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: aload 0
      // 79: invokedynamic run (Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_6E2003.lambda$execute$0 (Ljava/lang/String;)V, ()V ]
      // 7e: ldc2_w 5301013237430717708
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/Runnable
      // 87: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 8a: sipush 1169
      // 8d: ldc2_w 4243408094644798691
      // 90: lload 2
      // 91: lxor
      // 92: pop2
      // 93: pop
      // 94: ldc "U1` y5`,z\"41{ew*z+q&`e`*4`g"
      // 96: ldc2_w 5304825344168536829
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast java/lang/String
      // 9f: bipush 4
      // a0: bipush 5
      // a1: ixor
      // a2: dup
      // a3: dup
      // a4: pop2
      // a5: anewarray 111
      // a8: bipush 1
      // a9: dup
      // aa: pop2
      // ab: dup
      // ac: bipush 3
      // ad: bipush 2
      // ae: ishr
      // af: bipush 1
      // b0: dup
      // b1: pop2
      // b2: aload 0
      // b3: aastore
      // b4: ldc2_w 5304774811739516591
      // b7: lload 2
      // b8: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6E2003.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: areturn
   }

   public C_6E2003() {
      long var1 = b ^ 97987347659581L;
      short var10003 = 28113;
      long var10004 = 6392073251421123176L ^ var1;
      short var7 = 14239;
      long var10005 = 3508237601829955620L ^ var1;
      super("connect", "Connect to servers");
      int var3 = 1;
      String[] var10001 = new String[2];
      var3 = (boolean)1;
      var3 = 5 >> 3;
      boolean var10 = true;
      short var8 = 28155;
      var10005 = 7793166644649685569L ^ var1;
      var10005 = -3003166656753945295L;
      var10001[var3] = "/{,z";
      var3 = 3 & 5;
      int var13 = 3 & 5;
      short var9 = 12834;
      var10005 = 5523032398075964826L ^ var1;
      var10005 = -3000184636528261134L;
      var10001[var3] = "server";
      b<"î">(this, var10001, -3000418932589576383L, var1);
   }

   static {
      d();
      long var0 = b ^ 104413653493549L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "\u0084Ôô\u0088\u008b\u0088Àáé#¥\u00ad××\u0097â:qÈ\u0087$hÕ¤§\u008f\u008ekùÉTü#0?Vse6µ\u0010\u008a³¾eJ%¤j!·¹\u009b\u0014®\bê\u0010\u0095¬\u0001àÉ\u001c\u0013f¸{ùÔ3©\u001bÙ\u0010gYï&\nm s\u0015¸\u00902æÊÃH";
      int var8 = "\u0084Ôô\u0088\u008b\u0088Àáé#¥\u00ad××\u0097â:qÈ\u0087$hÕ¤§\u008f\u008ekùÉTü#0?Vse6µ\u0010\u008a³¾eJ%¤j!·¹\u009b\u0014®\bê\u0010\u0095¬\u0001àÉ\u001c\u0013f¸{ùÔ3©\u001bÙ\u0010gYï&\nm s\u0015¸\u00902æÊÃH"
         .length();
      char var5 = '(';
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
                     d = new String[6];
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

                  var6 = "Ñ_JRf_=\u0097ïÜu\u0085x±Å\u007f8\u001c|f\u009d\"ó¬5}gûlé0\u000b3¯\u001a6LZ\u009d\u001d;\n<Ú\u0001\u0092\u0090jä#\b\u0015Æ:\u009cÁ?\u0005^é\u0081\u007fcõã¬\näÛ\nâ\f·";
                  var8 = "Ñ_JRf_=\u0097ïÜu\u0085x±Å\u007f8\u001c|f\u009d\"ó¬5}gûlé0\u000b3¯\u001a6LZ\u009d\u001d;\n<Ú\u0001\u0092\u0090jä#\b\u0015Æ:\u009cÁ?\u0005^é\u0081\u007fcõã¬\näÛ\nâ\f·"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18912;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_6E2003", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6E2003" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 30;
               case 1 -> 1;
               case 2 -> 63;
               case 3 -> 38;
               case 4 -> 16;
               case 5 -> 31;
               case 6 -> 13;
               case 7 -> 12;
               case 8 -> 8;
               case 9 -> 14;
               case 10 -> 44;
               case 11 -> 62;
               case 12 -> 2;
               case 13 -> 36;
               case 14 -> 33;
               case 15 -> 45;
               case 16 -> 27;
               case 17 -> 17;
               case 18 -> 26;
               case 19 -> 59;
               case 20 -> 56;
               case 21 -> 28;
               case 22 -> 6;
               case 23 -> 46;
               case 24 -> 47;
               case 25 -> 29;
               case 26 -> 35;
               case 27 -> 25;
               case 28 -> 61;
               case 29 -> 20;
               case 30 -> 54;
               case 31 -> 34;
               case 32 -> 9;
               case 33 -> 23;
               case 34 -> 37;
               case 35 -> 48;
               case 36 -> 40;
               case 37 -> 55;
               case 38 -> 57;
               case 39 -> 39;
               case 40 -> 11;
               case 41 -> 15;
               case 42 -> 10;
               case 43 -> 19;
               case 44 -> 41;
               case 45 -> 49;
               case 46 -> 0;
               case 47 -> 3;
               case 48 -> 21;
               case 49 -> 50;
               case 50 -> 18;
               case 51 -> 22;
               case 52 -> 42;
               case 53 -> 60;
               case 54 -> 52;
               case 55 -> 53;
               case 56 -> 4;
               case 57 -> 51;
               case 58 -> 7;
               case 59 -> 58;
               case 60 -> 5;
               case 61 -> 43;
               case 62 -> 32;
               default -> 24;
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
      h[0] = "'1Hb\u0007\u0012;+J>\u001d\u0006+(\u0001/\u001a\u0015-mN\"\u001c\n)7F#\u001bI\t-F!\u0014\u0013!,A";
      h[1] = ">\r7P E5\u0002&\u001f]]&\u0005/V";
      h[2] = "|KVWw\u0013`QT\u000bm\u0007pR\u001f\u001aj\u0014v\u0017R\u0016h\u000brWUWD\u0004`MC\u0018f\u0012PV\\\u0014d\bw";
      h[3] = ".<\fn;\r[\u001c\u0007a*B&\u0004\u0014f#\u000bN";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "Y\u0018wB\u00011E\u0002u\u001e\u001b%U\u0001>\u000f\u001f-S\u0004dB\u00124_De\u0005]\u0001Z\u000f}\t\u001d0t\u000bc\t";
      h[6] = "\u0012\u0011Op\u001a0\u0012\u0011X,\u0016?\bZX2\u0016*\u000f+\u000foE";
      h[7] = "b9w-h\"b9`qd-xr`od8\u007f\u0003702";
      h[8] = "G~\u00028\u0016\u000fG~\u0015d\u001a\u0000]5\u0015z\u001a\u0015ZDE'K";
      h[9] = "{pY$t\u001d{pNxx\u0012a;Nfx\u0007fJ\u001b9 ";
      h[10] = "T>xL\u001amT>o\u0010\u0016bNuo\u000e\u0016wI\u0004:VE";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = " CEv\u0003\u0018 CR*\u000f\u0017:\bR4\u000f\u0002=y\bi_C";
      h[13] = "y0<ef\fy0+9j\u0003c{+'j\u0016d\n~\u007f9At9)8x:/c\u007fs";
      h[14] = "hn\u001aFL\u0013tt\u0018\u001aV\u0007dwS\u000bR\u000fbr\tF_\u0016n2:\u0004Q\u0004fp\u000e";
      h[15] = " 3.Pse 39\f\u007fj:x9\u0012\u007f\u007f=\tlM&";
      h[16] = "6\u0018w\b\u0005M6\u0018`T\tB,S`J\tW+\"1\u0013^\u0015";
      h[17] = "\u0019\u0002\u000fhk\u0007\u0005\u0018\r4q\u0013\u0015\u001bF%u\u001b\u0013\u001e\u001chx\u0002\u001f^:3j\u001a\u0013\u0002 'z\u00197 !";
      h[18] = "\b\u0004F\u000eI`\u0003\u000bWA5y\f\u000bQ\r\u000bi";
      h[19] = "V\u001aau|yJ\u0000c)fmZ\u0003(8be\\\u0006rugaI\u0004(а";
      h[20] = int.class;
      i[20] = "java/lang/Integer";
      h[21] = "\f6r/^iy\u0016y O&\u0018\u0018r+K|l";
      h[22] = "\u0011^&\u0017#%\rD$K91\u001dGoZ=9\u001bB5\u00178=\u000e@oӺ";
      h[23] = "e;2Tw\u0019e;%\b{\u0016\u007fp%\u0016{\u0003x\u0001wO+";
      h[24] = "H{UY\u001dkCtD\u0016|eH\u007f@L";
      h[25] = "7$\u0014[:l.w\u0016k+\u001d' \u001aS<f2w\u0006k~t9qF\u0010k#%I";
      h[26] = "dtcfK<33&xw\"55zn\u001b\u0010cw*6HGd6j4\u0015#1'!ywyd3qhN=)#g\tI9h-de\r;=s\u001a6N?=q%n\u00065$I%{M&2)$9\u001d8Xx\"6\u000f;3\"uc\u0016Gb7z2\b(%0tow";
      h[27] = "\u000fn1[q#S.=W\u000e'_9?RYu\u0003jb\u0007\u000ex\u0004>>Ad$D22";
      h[28] = "\n|\u0000@ ;T~FAMl_p1\u001e,lHq\u0003zwfP$\u0001\u0015 y\u0002}x@3e\bc\u0017\u00074kU\u001c";
      h[29] = "$\u000f+#x; R~,\u0014/#J!4x\u001d~\u000b{n\u0014 rT-c)8\"]{S.4.\r><i3 PA";
      h[30] = "%\u001d$\u001c\r{+XoOvc%G9H\u000b|#'?Y\r~t\u001anAOzN\u001d*DMg!Z-J\u0010\u0018";
      h[31] = "h0\u0002\u0014\u0004r,}\u0012\u0002e%7a\u001c\u00132rh<G\u007f\u000fr<|\u0014\u000e\u000b/is";
      h[32] = "02w.}04o\"!\u0011/;fy2F\u007fc3'g\u0011+fiqn,36`'";
      h[33] = "\u001f\n\u0003;\"v\u000b\n\u0004a\u001cЍs\u0002\u001b9\"\u007f\u001a\u0003T9g\u0019";
      h[34] = "'\u0007%WV&cJ5A7qxV;P`&&\u0006b<\u000b`i\u0006=X^q\"K";
      h[35] = "xkys}?<i,-\u00036+i)po\u0004|$t/\u0003*/rq,x?xnI)}c\"k%m\u007f6|\u0015";
      h[36] = "~i\u0002\u001a\u0003ik>\u001e\"Vu}e\f^8kng]\u0019C~9{eL\u0005~vn\bRWcd\u0000\u001cK_*<{\t\u001cC\u0012";
      h[37] = "\u0018YT(\u001bz\u001dY\u00128x%\u001a2\u0012d\u0002+\u0010\u000bV)\u0012=";
      h[38] = "\t\u007f\u00032\nU\u0001n@31\fgp\u0003-K\u000eY`Z!^e\b @+Z[\u0018yL>1";
      h[39] = "\r(%Q#\u0002]~;U\u0019\u00111h3]!\u0006J}dA\u0019DXvb\u0001bQ\u000fjZ";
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
               var12 = n(1752740595657256L, 0L);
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
               var23 = n(1752740595657256L, 0L);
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
               var23 = n(1752740595657256L, 0L);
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
         if (var8 != 241 && var8 != 200 && var8 != 'z' && var8 != 181) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6E2003" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
