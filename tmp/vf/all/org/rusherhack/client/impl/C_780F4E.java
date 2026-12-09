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
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_780F4E extends Command {
   private static final long b = C_D10D50.a(137940696646918044L, -3683313724604945619L, MethodHandles.lookup().lookupClass()).a(142360427809277L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   @CommandExecutor
   @CommandExecutor$Argument({"value"})
   public String ϋ(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_780F4E.b J
      // 003: ldc2_w 100772728234359
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4453936584158588238
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 5
      // 013: ldc2_w -4453903681714228976
      // 016: lload 3
      // 017: pop2
      // 018: pop2
      // 019: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01c: aload 5
      // 01e: ifnull 056
      // 021: ldc2_w -4453758499686245423
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02a: ifnull 077
      // 02d: goto 03d
      // 030: ldc2_w -4453125139250374515
      // 033: lload 3
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/C_780F4E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: ldc2_w -4453903681714228976
      // 040: lload 3
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 046: goto 056
      // 049: ldc2_w -4453125139250374515
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/C_780F4E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: ldc2_w -4453556993754839420
      // 059: lload 3
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05f: aload 5
      // 061: ifnull 0b6
      // 064: ifnonnull 0a4
      // 067: goto 077
      // 06a: ldc2_w -4453125139250374515
      // 06d: lload 3
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/C_780F4E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: new org/rusherhack/core/command/exceptions/ValidationException
      // 07a: dup
      // 07b: sipush 1969
      // 07e: ldc2_w 3633303296453204516
      // 081: lload 3
      // 082: lxor
      // 083: pop2
      // 084: pop
      // 085: ldc "<enc:46c2451a>"
      // 087: ldc2_w -4453656160813026808
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/String
      // 090: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 093: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 096: athrow
      // 097: ldc2_w -4453125139250374515
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/C_780F4E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: ldc2_w -4453903681714228976
      // 0a7: lload 3
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ad: ldc2_w -4453556993754839420
      // 0b0: lload 3
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b6: dload 1
      // 0b7: d2f
      // 0b8: ldc2_w -4453202660043868988
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 0c1: sipush 22610
      // 0c4: ldc2_w 720924085842740677
      // 0c7: lload 3
      // 0c8: lxor
      // 0c9: pop2
      // 0ca: pop
      // 0cb: ldc "<enc:7393a461>"
      // 0cd: ldc2_w -4453793040680393213
      // 0d0: lload 3
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast java/lang/String
      // 0d6: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0d9: bipush 3
      // 0da: bipush 1
      // 0db: ishr
      // 0dc: dup
      // 0dd: dup
      // 0de: pop2
      // 0df: anewarray 105
      // 0e2: bipush 1
      // 0e3: dup
      // 0e4: pop2
      // 0e5: dup
      // 0e6: bipush 2
      // 0e7: bipush 5
      // 0e8: iand
      // 0e9: bipush 1
      // 0ea: dup
      // 0eb: pop2
      // 0ec: dload 1
      // 0ed: ldc2_w -4453635234481015664
      // 0f0: lload 3
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0f6: aastore
      // 0f7: ldc2_w -4454045192360828013
      // 0fa: lload 3
      // 0fb: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_780F4E.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: areturn
   }

   public C_780F4E() {
      long var1 = b ^ 99114468052573L;
      short var10001 = 32594;
      long var10002 = 7107543978398764524L ^ var1;
      String var3 = C_1F2043.ӭ("aeeoy");
      short var4 = 31802;
      long var10003 = 1620149445448257158L ^ var1;
      super(var3, "Change your pitch");
   }

   static {
      d();
      long var0 = b ^ 74713096282637L;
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
      String var6 = "×å÷&¡O0\u0014H¿\u001fá?ï\u0091,2\u0089Y:\u0080\u0096õò*´\u0088©Â¯c° 2Þý\u0088|Éò>.×\u0087\u0084\"çSE¼b°Â7È\fá®UÏ\u00ad:\u007fë_X=Òõrg8ýW¢\u008f)p¦\t\u0010ÀG\u0098L0lÁjÀ\n[¬Òu\u0089\u009c";
      int var8 = "×å÷&¡O0\u0014H¿\u001fá?ï\u0091,2\u0089Y:\u0080\u0096õò*´\u0088©Â¯c° 2Þý\u0088|Éò>.×\u0087\u0084\"çSE¼b°Â7È\fá®UÏ\u00ad:\u007fë_X=Òõrg8ýW¢\u008f)p¦\t\u0010ÀG\u0098L0lÁjÀ\n[¬Òu\u0089\u009c"
         .length();
      char var5 = 'P';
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
                     d = new String[4];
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

                  var6 = "¤\u008eì«\u0094f`ÃÄóz)Ð\u0097\u009e\u0016T\u008eªõ\b±)g\u001c\u0013¶\u0010\u008e\u0007¦\u001cD\u00adìtÅL\u00812(¯Pr(j\u0080ÅòXMÕ»Ãå\u008cñn\u0085àòdíi\u0082P»èu\u0012p\u00141Û\u0016ì¾aú\u0010\u001e";
                  var8 = "¤\u008eì«\u0094f`ÃÄóz)Ð\u0097\u009e\u0016T\u008eªõ\b±)g\u001c\u0013¶\u0010\u008e\u0007¦\u001cD\u00adìtÅL\u00812(¯Pr(j\u0080ÅòXMÕ»Ãå\u008cñn\u0085àòdíi\u0082P»èu\u0012p\u00141Û\u0016ì¾aú\u0010\u001e"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8096;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_780F4E", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_780F4E" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 26;
               case 1 -> 5;
               case 2 -> 18;
               case 3 -> 31;
               case 4 -> 21;
               case 5 -> 59;
               case 6 -> 50;
               case 7 -> 32;
               case 8 -> 1;
               case 9 -> 15;
               case 10 -> 62;
               case 11 -> 28;
               case 12 -> 56;
               case 13 -> 51;
               case 14 -> 22;
               case 15 -> 29;
               case 16 -> 4;
               case 17 -> 55;
               case 18 -> 20;
               case 19 -> 27;
               case 20 -> 33;
               case 21 -> 10;
               case 22 -> 23;
               case 23 -> 44;
               case 24 -> 6;
               case 25 -> 14;
               case 26 -> 40;
               case 27 -> 0;
               case 28 -> 19;
               case 29 -> 16;
               case 30 -> 60;
               case 31 -> 30;
               case 32 -> 48;
               case 33 -> 38;
               case 34 -> 52;
               case 35 -> 57;
               case 36 -> 34;
               case 37 -> 25;
               case 38 -> 3;
               case 39 -> 35;
               case 40 -> 7;
               case 41 -> 2;
               case 42 -> 37;
               case 43 -> 8;
               case 44 -> 42;
               case 45 -> 41;
               case 46 -> 13;
               case 47 -> 54;
               case 48 -> 24;
               case 49 -> 43;
               case 50 -> 17;
               case 51 -> 49;
               case 52 -> 47;
               case 53 -> 39;
               case 54 -> 11;
               case 55 -> 63;
               case 56 -> 9;
               case 57 -> 46;
               case 58 -> 45;
               case 59 -> 61;
               case 60 -> 53;
               case 61 -> 36;
               case 62 -> 58;
               default -> 12;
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
      h[0] = "-\u001cDg2~1\u0006F;(j!\u0005\r*,b'\u0000Wg)f2\u0002\r;%e&\u000bQgř";
      h[1] = "\u0000A(_\u007fq\u000bN9\u0010\u0002i\u0018I0Y";
      h[2] = "\u001bW*\u0000\f\u001a\u0010X;Of\u0019\u0004T0\u0004";
      h[3] = double.class;
      i[3] = "java/lang/Double";
      h[4] = "XS\u0015\u0012k\u001fXS\u0002Ng\u0010B\u0018\u0002Pg\u0005EiR\r6";
      h[5] = "R\u001f@\u001a\u0014KR\u001fWF\u0018DHTWX\u0018QO%\u0003\u0000O";
      h[6] = "^k^\u001fgIBq\\C}]Rr\u0017RzNT7Z^xQPw]\u001fVS\\tX_qiEpUB";
      h[7] = float.class;
      i[7] = "java/lang/Float";
      h[8] = void.class;
      i[8] = "java/lang/Void";
      h[9] = "\u0013\u0013w6`*\u000f\tujz>\u001f\n>{~6\u0019\u000fd6{2\f\r>Ȗ";
      h[10] = "!\u0007F\u001d\u0005\u0012!\u0007QA\t\u001d;LQ_\t\b<=\u0003\u0006Y";
      h[11] = "#BN\u001d\u0010g#BYA\u001ch9\tY_\u001c}>x\f\u0000E";
      h[12] = "M0BN,{8\u0010IA=4Y\u001eBJ9n-";
      h[13] = "_]pC&\u000fCGr\u001f<\u001bSD9\u000e8\u0013UAcC=\u0017@C9ŕ";
      h[14] = "q`9T,)mz;\b6=}yp\u001925{|*T?,w<\u0019\u00161>\u007f~-";
      h[15] = "N\u0005{\u0014ZsE\nj[;}N\u0001n\u0001";
      h[16] = "O>GFk4\u001f4\u0004F\u001b\"\u00159_[LuJd\u00047$3\bjV\u000b}u\u00128";
      h[17] = "\u0019V9po\u000eX@4\u001cҷ?\u001a\u0002$#iQ[D5#R\u0006\u0019C`'<G_R`\u001c";
      h[18] = "fk^HZ\u0003'7@\f<\u001a6hE\\{\n_6SH[\u0014`c\u0004\bGdfk^HZ\u0003'7@\f<";
      h[19] = "s?\br&v#5KrV`)8\u0010o\u00017woH\u0003mm4eKg&2-(";
      h[20] = "k\u0006r\u0015\u001aj*@c\u0015!j5FlC]\u0004k\u0006r\u0015\u001aj*@c\u0015!4\"[pA@4m\u0001b*\u0018>)\u00032DYx8\u0003\t";
      h[21] = "\fO\u007frl\u000bZ^'r\u000bˮ=\u0017}74ZSV;&4a";
      h[22] = "\fQ1\u000eO@\u001c\u0006zP>\u0018\u000eizXB\f\u0015\u0011*R\u0001\f";
      h[23] = "Ad\u0012w\rF\u0006e\u0000s4\u000e}>Ba\u000b\u0019\u0013\u007f\u0004p\u000b\"D=\u0003%\u000fL\u0005{\u0012%4";
      h[24] = "-T.,_\u0000f\u000b7a`\u0001{K2{\f3-\tn!_d+\\hl\u000b]gVks`Z/Ok-\n\u0019|T8\u001c";
      h[25] = "Q_\u0000\u000bq=\u000eD\u0002T\u0001mo\u001b\u001cGne\u0000B\fQg\u0004QT\u001fZ`k\bD\tS\u0001";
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
               var12 = n(1102299452182732L, 0L);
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
               var23 = n(1102299452182732L, 0L);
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
               var23 = n(1102299452182732L, 0L);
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
         if (var8 != 255 && var8 != 223 && var8 != 'B' && var8 != 219) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_780F4E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
