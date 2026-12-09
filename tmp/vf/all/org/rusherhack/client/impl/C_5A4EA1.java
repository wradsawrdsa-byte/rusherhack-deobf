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
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_5A4EA1 extends Command {
   private static final long b = C_D10D50.a(7841883890236350656L, -1566215689387186826L, MethodHandles.lookup().lookupClass()).a(230643241775779L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[22];
   private static final String[] i = new String[22];

   public C_5A4EA1() {
      long var1 = b ^ 43051705388499L;
      short var10001 = 8521;
      long var10002 = 6295601823588153211L ^ var1;
      String var3 = C_7B66BF.Ӿ(")83>!.");
      short var4 = 32159;
      long var10003 = 1577116406997953454L ^ var1;
      super(var3, "Toggles module toggle notifications");
   }

   @CommandExecutor
   @CommandExecutor$Argument({"module"})
   public String в(Module param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A4EA1.b J
      // 003: ldc2_w 76512780739361
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7529958070860595190
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: dup
      // 019: ldc2_w -7527960996759069300
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: invokevirtual org/rusherhack/client/api/feature/module/Module.shouldNotify ()Z
      // 022: aload 4
      // 024: ifnull 051
      // 027: ifne 050
      // 02a: goto 03a
      // 02d: ldc2_w -7527788492929127412
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast net/minecraft/class_151
      // 036: invokestatic org/rusherhack/client/impl/C_5A4EA1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 039: athrow
      // 03a: bipush 4
      // 03b: bipush 5
      // 03c: ixor
      // 03d: dup
      // 03e: dup
      // 03f: pop2
      // 040: goto 054
      // 043: ldc2_w -7527788492929127412
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: checkcast net/minecraft/class_151
      // 04c: invokestatic org/rusherhack/client/impl/C_5A4EA1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04f: athrow
      // 050: bipush 0
      // 051: bipush 1
      // 052: dup
      // 053: pop2
      // 054: ldc2_w -7529919652324521842
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/client/api/feature/module/Module.setNotify (Z)V
      // 05d: sipush 6428
      // 060: ldc2_w 1865029734783640030
      // 063: lload 2
      // 064: lxor
      // 065: pop2
      // 066: pop
      // 067: ldc "<enc:47fc346e>"
      // 069: ldc2_w -7527897144015698954
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/String
      // 072: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 075: bipush 2
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: anewarray 86
      // 07c: bipush 1
      // 07d: dup
      // 07e: pop2
      // 07f: dup
      // 080: bipush 5
      // 081: bipush 3
      // 082: ishr
      // 083: bipush 1
      // 084: dup
      // 085: pop2
      // 086: aload 0
      // 087: ldc2_w -7527960996759069300
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual org/rusherhack/client/api/feature/module/Module.shouldNotify ()Z
      // 090: ifeq 0bb
      // 093: sipush 1507
      // 096: ldc2_w 8865759505621482791
      // 099: lload 2
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc "l&H*E-M"
      // 09f: ldc2_w -7527981678804856127
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast java/lang/String
      // 0a8: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ab: goto 0d3
      // 0ae: ldc2_w -7527788492929127412
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_5A4EA1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: sipush 16139
      // 0be: ldc2_w 7095627693058770890
      // 0c1: lload 2
      // 0c2: lxor
      // 0c3: pop2
      // 0c4: pop
      // 0c5: ldc "<enc:abc771e>"
      // 0c7: ldc2_w -7527897144015698954
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast java/lang/String
      // 0d0: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 0d3: aastore
      // 0d4: dup
      // 0d5: bipush 5
      // 0d6: bipush 2
      // 0d7: ishr
      // 0d8: dup
      // 0d9: dup
      // 0da: pop2
      // 0db: aload 0
      // 0dc: ldc2_w -7529744468391565494
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual org/rusherhack/client/api/feature/module/Module.getName ()Ljava/lang/String;
      // 0e5: aastore
      // 0e6: ldc2_w -7529640682327348190
      // 0e9: lload 2
      // 0ea: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5A4EA1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w -7529815954673094030
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 0f8: ifne 119
      // 0fb: ldc "yOyxXb"
      // 0fd: ldc2_w -7529720403132734235
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/String
      // 106: invokestatic org/rusherhack/client/impl/C_BA455E.ӡ (Ljava/lang/String;)V
      // 109: goto 119
      // 10c: ldc2_w -7527788492929127412
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/C_5A4EA1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: areturn
   }

   static {
      d();
      long var0 = b ^ 47551918513858L;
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
      String var6 = "ÖÓ\u001b+Ýû\u000e?\u0088§Q\r+¥×k  ä*±º];\u0082ÒRL\u0099ï\u001c¶br®lO\u0005èF\u0081tß\u0004X±\u0081;Ñ(-¯\u0087á\u008apàþu®{bî-íháÞ\u0083;þ\u0005Ð@vÞà\u0080£;Á\u00131!C±0\u0097\u0089+";
      int var8 = "ÖÓ\u001b+Ýû\u000e?\u0088§Q\r+¥×k  ä*±º];\u0082ÒRL\u0099ï\u001c¶br®lO\u0005èF\u0081tß\u0004X±\u0081;Ñ(-¯\u0087á\u008apàþu®{bî-íháÞ\u0083;þ\u0005Ð@vÞà\u0080£;Á\u00131!C±0\u0097\u0089+"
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
                     d = new String[5];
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

                  var6 = "ªÌUì~*É2?4<\u0000ó\u0099Î}ËÆ\u0010ü\u001b\u0015}l5@\u009d,a¤\u0006>#\"`\u0015Ië\u0016fÅw\u008f-¿¯\u0010*íè×LV\u007fî\u0018\u00adDÐ\u0005\u0082\u009ebJ\u0010\u0082\u00882| \u0005K\u0004\u00968Ì\u0014\u0002*·\u007f";
                  var8 = "ªÌUì~*É2?4<\u0000ó\u0099Î}ËÆ\u0010ü\u001b\u0015}l5@\u009d,a¤\u0006>#\"`\u0015Ië\u0016fÅw\u008f-¿¯\u0010*íè×LV\u007fî\u0018\u00adDÐ\u0005\u0082\u009ebJ\u0010\u0082\u00882| \u0005K\u0004\u00968Ì\u0014\u0002*·\u007f"
                     .length();
                  var5 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28484;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_5A4EA1", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A4EA1" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 18;
               case 1 -> 26;
               case 2 -> 42;
               case 3 -> 5;
               case 4 -> 16;
               case 5 -> 43;
               case 6 -> 10;
               case 7 -> 47;
               case 8 -> 49;
               case 9 -> 7;
               case 10 -> 13;
               case 11 -> 27;
               case 12 -> 19;
               case 13 -> 41;
               case 14 -> 20;
               case 15 -> 40;
               case 16 -> 37;
               case 17 -> 56;
               case 18 -> 12;
               case 19 -> 35;
               case 20 -> 6;
               case 21 -> 1;
               case 22 -> 9;
               case 23 -> 0;
               case 24 -> 62;
               case 25 -> 21;
               case 26 -> 34;
               case 27 -> 54;
               case 28 -> 25;
               case 29 -> 30;
               case 30 -> 51;
               case 31 -> 2;
               case 32 -> 8;
               case 33 -> 11;
               case 34 -> 61;
               case 35 -> 22;
               case 36 -> 15;
               case 37 -> 55;
               case 38 -> 53;
               case 39 -> 46;
               case 40 -> 60;
               case 41 -> 44;
               case 42 -> 17;
               case 43 -> 36;
               case 44 -> 63;
               case 45 -> 58;
               case 46 -> 33;
               case 47 -> 32;
               case 48 -> 14;
               case 49 -> 57;
               case 50 -> 24;
               case 51 -> 52;
               case 52 -> 59;
               case 53 -> 45;
               case 54 -> 23;
               case 55 -> 28;
               case 56 -> 4;
               case 57 -> 31;
               case 58 -> 48;
               case 59 -> 38;
               case 60 -> 50;
               case 61 -> 29;
               case 62 -> 39;
               default -> 3;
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
      h[0] = "z6&o\u0000-f,$3\u001a9v/o\"\u001d*pj45\u001b4fj\u0011 \u001b*";
      h[1] = "\u001dU`0\u0018e\u0016Zq\u007fe}\u0005]x6";
      h[2] = "\u0007\u001d8@T\u001d\u001b\u0007:\u001cN\t\u000b\u0004q\rJ\u0001\r\u0001+@O\u0005\u0018\u0003qÔ";
      h[3] = "\u0011\u0012\bGlr\r\b\n\u001bvf\u001d\u000bA\nrn\u001b\u000e\u001bG\u007fw\u0017N\t\f\u007fs\u000b\u0012\nGsh\u001a\u0015\u0003\f0J\u0011\u0004\u001a\u0005{";
      h[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      h[5] = void.class;
      i[5] = "java/lang/Void";
      h[6] = "0;S\f-$,!QP70<\"\u001aA0#:gGG+%6'S\f\f4+=]L8";
      h[7] = "$-\u001d5;\u001987\u001fi!\r(4Tx%\u0005.1\u000e5 \u0001;3TÚ";
      h[8] = "W\u0006,u/jK\u001c.)5~[\u001fe81v]\u001a?u4rH\u0018eˁ";
      h[9] = "I-e\rf1I-rQj>SfrOj+T\u0017 \u0016:";
      h[10] = " $=\u0012L\fU\u00046\u001d]C4\n=\u0016Y\u0019@";
      h[11] = "ysFY@ar|W\u0016!oywSL";
      h[12] = "=+H`\u0017/>8O\u0010D\u0013h\u007f\u000fiYw(z\u001fyh*n=\u000b!\fjk-\u001b\u0010";
      h[13] = "t4\u0007tU>!.\n3i&.5\u0014k\u0005\u001b).\ba\u0018]t.Ra\u0007!%*\nei";
      h[14] = "*\nB\u0004zdpZO@\u0000Ҭ\u0017\u000e@\u0006yksNE\u0016iZ.\b\u0002\u00021>n\r\u0012\u0012\u0000";
      h[15] = "K_'\u0016W\u0003O\u0006<\u0014h\u0010v\u0007&A\u0014\u0017\u001bY+DRyHF5Q\u0006\u0014\u0016K0\u0017h";
      h[16] = "QRN\u0014$\u0015\u0001UY\u0007\u0015Ȫh\u000b\u001e\nlE\fK\u001b\u001a|t";
      h[17] = "Eh\nP<?\u0010r\u0007\u0017\u0000'\u0012r\"L|=\u0011\u007fd\u0011|g\u0011`\u0018@x?\u0015\u000eX\u0013=aCn\u0005\u0015n5\u007f";
      h[18] = "1Kw\u0014\u0001\u00042_u\u0005=γ\r\u0014nOS\u0006qEj\u0017Wh";
      h[19] = "5*Ov\u0019q`0B1%}b0gd@\u007f\u000fu\u001ep\\#k5\u001b`L\u0012";
      h[20] = "QJ$\u0011k$\u0001M3\u0002ZҬh\u0013t\u000f#t\fSq\u001f3ET\u0012vOf%\t\u0014%\u001bZ";
      h[21] = "\u0017Tv\u0004\u0000\u0004WQf\u00141\u000eI\u0011n\u0014M`\u0017Tv\u0004\u0000\u0004WQf\u00141^\\Qv\fM\u001a\u0017R7}\b_S\u0012:\u0019HZC\u0002\u000b";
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
               var12 = n(784341174321957L, 0L);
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
               var23 = n(784341174321957L, 0L);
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
               var23 = n(784341174321957L, 0L);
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
         if (var8 != 163 && var8 != 'n' && var8 != 'r' && var8 != 253) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A4EA1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
