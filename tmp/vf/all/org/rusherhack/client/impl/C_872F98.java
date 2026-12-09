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
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class C_872F98 extends Command {
   private static final long b = C_D10D50.a(7595625614489117883L, 8293214612366827550L, MethodHandles.lookup().lookupClass()).a(72875826161893L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[36];
   private static final String[] i = new String[36];

   @CommandExecutor
   public String Ǚ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_872F98.b J
      // 03: ldc2_w 271410238276
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7231318313038605552
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_20C327.ſ ()I
      // 11: istore 3
      // 12: ldc2_w 7230426893102901657
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: iload 3
      // 1c: ifeq 54
      // 1f: ldc2_w 7230629994070577482
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 74
      // 2b: goto 3b
      // 2e: ldc2_w 7231002763466392423
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_872F98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w 7230426893102901657
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: goto 54
      // 47: ldc2_w 7231002763466392423
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_872F98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w 7231287281234914476
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5d: iload 3
      // 5e: ifeq b0
      // 61: ifnonnull 9e
      // 64: goto 74
      // 67: ldc2_w 7231002763466392423
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_872F98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: new org/rusherhack/core/command/exceptions/ValidationException
      // 77: dup
      // 78: sipush 2378
      // 7b: ldc2_w 5548702384318769587
      // 7e: lload 1
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "You must be in-game to use this command."
      // 84: ldc2_w 7231031204370588306
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: checkcast java/lang/String
      // 8d: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 90: athrow
      // 91: ldc2_w 7231002763466392423
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_872F98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: ldc2_w 7230426893102901657
      // a1: lload 1
      // a2: pop2
      // a3: pop2
      // a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a7: ldc2_w 7231287281234914476
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b0: ldc2_w 7230589194638696631
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // b9: ldc2_w 7230701233785852298
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: invokevirtual net/minecraft/class_634.method_48296 ()Lnet/minecraft/class_2535;
      // c2: sipush 32226
      // c5: ldc2_w 5855015195792350489
      // c8: lload 1
      // c9: lxor
      // ca: pop2
      // cb: pop
      // cc: ldc "[rusherhack] Disconnect upon request via command"
      // ce: ldc2_w 7230897568798311489
      // d1: lload 1
      // d2: pop2
      // d3: pop2
      // d4: checkcast java/lang/String
      // d7: ldc2_w 7230775043447289136
      // da: lload 1
      // db: pop2
      // dc: pop2
      // dd: checkcast java/lang/String
      // e0: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // e3: ldc2_w 7230384508121977343
      // e6: lload 1
      // e7: pop2
      // e8: pop2
      // e9: checkcast net/minecraft/class_2561
      // ec: invokevirtual net/minecraft/class_2535.method_10747 (Lnet/minecraft/class_2561;)V
      // ef: aconst_null
      // f0: areturn
   }

   public C_872F98() {
      long var1 = b ^ 37220904790527L;
      long var10000 = 2228218613478829935L;
      int var6 = C_20C327.М();
      short var10004 = 19760;
      long var10005 = 108624462185453431L ^ var1;
      short var13 = 19409;
      long var10006 = 6736124936096928149L ^ var1;
      super("disconnect", "Disconnect from your current game session");
      int var9 = 1;
      String[] var10002 = new String[3];
      var9 = (boolean)1;
      var9 = 3 ^ 3;
      boolean var17 = true;
      short var14 = 10664;
      var10006 = 1353273770041881581L ^ var1;
      var10006 = 2225463083771690746L;
      var10002[var9] = "PJ";
      var9 = 4 ^ 5;
      int var20 = 4 ^ 5;
      short var15 = 28168;
      var10006 = 4382821878338024526L ^ var1;
      var10006 = 2225597852510804009L;
      var10002[var9] = Version.$("quit");
      boolean var23 = true;
      short var16 = 4022;
      var10006 = 8002438184727451127L ^ var1;
      var10006 = 2225463083771690746L;
      var10002[2] = InputBuilder.$("EQHBL");
      b<"ã">(this, var10002, 2225411221063245066L, var1);
      int var3 = var6;

      try {
         var10000 = 2225179771064389222L;
         if (Setting.ԉ()) {
            var3++;
            long var8 = 2228420300475192709L;
            C_20C327.Ԓ(var3);
         }
      } catch (class_151 var4) {
         long var10001 = 2225498768454269404L;
         throw a(var4);
      }
   }

   static {
      d();
      long var0 = b ^ 132664894576400L;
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
      String var6 = "\u001f9wdäÊÏ¸s\u000e^û\u0011#¦¹Ë\u001enZ9tÛ\u007fê\u0093&M\u0013F\u0084ùÍ$\u0098ÔÍÈcï2\u0095J\u008b|\u0002\u0006LÕ)p}\u0084B!t<UGª\u009fkcM\u0080å$\u008d\u0010JÙ&\u0010º;ì«(\u0019\u0096^\u001b¨Ì=G:®\u0080\u0010â\u001bBä\u0006Ö\u0089Ì\u008b)\u008a[¡7¦& V\u0017>Þ×³E\u00000!mèÏ\u0090±\u0013h \u0087Ù\u008dá\u0014» ô.ó\u0001Ñ\u0001/X\u009cÉ¢k\u008bZ¾gÒ:\u001bÛ*ç%#C;ÇÝF\u008f)ä2@Y{|u>\u001do\u0015\u0006\u009ce\u007fÈÿ»\u0003D\u008dïV6m\u0098\u007f¨xH\u008e\u0085\b6\u0087Y\u0094Ñ°ý¬iÔ\u009fA\u0014x¿YßÉ43åÚIº)qö\u009a\u009a\u0098)\u0096";
      int var8 = "\u001f9wdäÊÏ¸s\u000e^û\u0011#¦¹Ë\u001enZ9tÛ\u007fê\u0093&M\u0013F\u0084ùÍ$\u0098ÔÍÈcï2\u0095J\u008b|\u0002\u0006LÕ)p}\u0084B!t<UGª\u009fkcM\u0080å$\u008d\u0010JÙ&\u0010º;ì«(\u0019\u0096^\u001b¨Ì=G:®\u0080\u0010â\u001bBä\u0006Ö\u0089Ì\u008b)\u008a[¡7¦& V\u0017>Þ×³E\u00000!mèÏ\u0090±\u0013h \u0087Ù\u008dá\u0014» ô.ó\u0001Ñ\u0001/X\u009cÉ¢k\u008bZ¾gÒ:\u001bÛ*ç%#C;ÇÝF\u008f)ä2@Y{|u>\u001do\u0015\u0006\u009ce\u007fÈÿ»\u0003D\u008dïV6m\u0098\u007f¨xH\u008e\u0085\b6\u0087Y\u0094Ñ°ý¬iÔ\u009fA\u0014x¿YßÉ43åÚIº)qö\u009a\u009a\u0098)\u0096"
         .length();
      char var5 = 'H';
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

                  var6 = "\u008e~ Òë_î}~a@ÍcÂ2\u0018Pú4c¨¿µ¬û'Ôh§ú\u0089c\u008a\u0010Ò\u001a\u0001â\u0098\fcÍoÙ\u0007\u0013\u009c£ëw\u007f$9\bG\u0097!@\u001eb½»|\n|R¢U\u000eä[\u0011<\u0006ÉP ú>ê\u009dÀ\u00adjÐ\u0002\u0081\u0080Á\u0003~Ü\u0096|Ä\u008eâ";
                  var8 = "\u008e~ Òë_î}~a@ÍcÂ2\u0018Pú4c¨¿µ¬û'Ôh§ú\u0089c\u008a\u0010Ò\u001a\u0001â\u0098\fcÍoÙ\u0007\u0013\u009c£ëw\u007f$9\bG\u0097!@\u001eb½»|\n|R¢U\u000eä[\u0011<\u0006ÉP ú>ê\u009dÀ\u00adjÐ\u0002\u0081\u0080Á\u0003~Ü\u0096|Ä\u008eâ"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1184;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_872F98", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_872F98" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 27;
               case 1 -> 26;
               case 2 -> 46;
               case 3 -> 51;
               case 4 -> 36;
               case 5 -> 17;
               case 6 -> 39;
               case 7 -> 58;
               case 8 -> 34;
               case 9 -> 32;
               case 10 -> 48;
               case 11 -> 2;
               case 12 -> 1;
               case 13 -> 10;
               case 14 -> 15;
               case 15 -> 9;
               case 16 -> 43;
               case 17 -> 60;
               case 18 -> 63;
               case 19 -> 42;
               case 20 -> 25;
               case 21 -> 19;
               case 22 -> 6;
               case 23 -> 47;
               case 24 -> 40;
               case 25 -> 14;
               case 26 -> 56;
               case 27 -> 50;
               case 28 -> 31;
               case 29 -> 16;
               case 30 -> 21;
               case 31 -> 29;
               case 32 -> 35;
               case 33 -> 0;
               case 34 -> 49;
               case 35 -> 8;
               case 36 -> 13;
               case 37 -> 23;
               case 38 -> 7;
               case 39 -> 41;
               case 40 -> 30;
               case 41 -> 52;
               case 42 -> 11;
               case 43 -> 59;
               case 44 -> 24;
               case 45 -> 53;
               case 46 -> 44;
               case 47 -> 28;
               case 48 -> 55;
               case 49 -> 45;
               case 50 -> 4;
               case 51 -> 57;
               case 52 -> 20;
               case 53 -> 18;
               case 54 -> 54;
               case 55 -> 37;
               case 56 -> 12;
               case 57 -> 3;
               case 58 -> 38;
               case 59 -> 62;
               case 60 -> 22;
               case 61 -> 61;
               case 62 -> 5;
               default -> 33;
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
      h[0] = "\u0019;C\u0017>\u001c\u0019;TK2\u0013\u0003pTU2\u0006\u0004\u0001\u0004\bc";
      h[1] = "Xn\u00189xwXn\u000fetxB%\u000f{tmET[##";
      h[2] = "g\u007f\u0002\nc6{e\u0000Vy\"kfKG}*mc\u0011\nx.xaKя";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = "tO\u0016IW.hU\u0014\u0015M:xV_\u0004I2~S\u0005ID+r\u0013\u0004\u0013L7h\u00138\tU.o\u007f\u0004\u000eI?~O";
      h[5] = "g\u0004->\u001a\u0014l\u000b<qg\f\u007f\f58";
      h[6] = "\u0019\u0012f\u000fF\u0019\u0005\bdS\\\r\u0015\u000b/BX\u0005\u0013\u000eu\u000f]\u0001\u0006\f/ѡ";
      h[7] = "\u0002nv\u0019.K\u0002naE\"D\u0018%a[\"Q\u001fT3\u0002r";
      h[8] = "\u0014~J?\u000b\u0004\bdHc\u0011\u0010\u0018g\u0003r\u0016\u0003\u001e\"Xe\u0010\u001d\b\"{t\u000b\u0002\u0012cC";
      h[9] = ";u1Q2*;u&\r>%!>&\u0013>0&OsLk";
      h[10] = "#1> \u0005\u0002#1)|\t\r9z)b\t\u0018>\u000b|=P";
      h[11] = " 7\"\u001b\fR 75G\u0000]:|5Y\u0000H=\rd\u0000R\u000e";
      h[12] = "\u000f{)!*m\u000f{>}&b\u00150>c&w\u0012Ao:q5";
      h[13] = "\u0000aN*F \u0000aYvJ/\u001a*YhJ:\u001d[\u000f6\u001ey";
      h[14] = void.class;
      i[14] = "java/lang/Void";
      h[15] = "\u000b`\u000eD\u0004\t\u0017z\f\u0018\u001e\u001d\u0007yG\t\u001a\u0015\u0001|\u001dD\u0017\f\r<.\u0006\u0019\u001e\u0005~\u001a";
      h[16] = "i:\rk\tmu \u000f7\u0013ye#D&\u0014jcf\u0019 \u000flo&\rk(}r<\u0003+\u001c";
      h[17] = boolean.class;
      i[17] = "java/lang/Boolean";
      h[18] = "n\u0018\u001e\u0011EXr\u0002\u001cM_Lb\u0001W\\X_dD\u001aPZ@`\u0004\u001d\u0011vOr\u001e\u000b^TYB\u0005\u0014RVCe";
      h[19] = "21^myEG\u0011Ubh\n:\tFeaCR";
      h[20] = "6\u0007;H8*=\b*\u0007Y$6\u0003.]";
      h[21] = "2\u000eR{q\\>\u000fZ!\fլX\u0004Ky7R2^\t#em";
      h[22] = "R mj\u0018=Zbq\u0010\b9P~mG_g\u0007&\u0001)]#Ot1o\u0014&B";
      h[23] = "\u0011i,R\u0016v\u0018hxTxű(0\u007fPG6\u0019d+U\n\u0006";
      h[24] = "Xnzqi\tZr\u007f|\r\r_cPxl\rHbb\u001ca[Ic%$0\u0015P\u007f\u0019-r^U}ky|Z\u0002\u000f";
      h[25] = "HQwXY1\u0017\u001e3@+%r\u001b|\u000fEt\u000eL7\u000f@\tIP1\\Vu\u001e\u001b1Y+";
      h[26] = "L\u0006i\u0004Tl\u0000\\n\u0014-npQ,\u000fWm\u001f\bsO\u0011\u0007MWg\u0005Gh\u0014\b'C-";
      h[27] = "V\u001c\u001bmq \u0006F\u0002{\u0000lh\u001a\u000b!n=\u0014M@!k@SQFr}<\u0004\u001aFw\u0000";
      h[28] = ":(Z?\tv|a_2g(b~E!0}2/\u001dMY8f)@u\u0018+dt";
      h[29] = "-ePID0%'L3T4/;Pd\u0003kr`<\rK)r`]\r_7x";
      h[30] = "\ba\fUY*Ir\u000e\b8w[c\t\bTE\n/S^\u0006\u0012\u0006$\u0004QCxTg\u0011\u00038";
      h[31] = "\u007fjN\u0015]R77\u0013\u0011l\\\"vK\u0011\u0000ns1\u0017IT9tz\u0016\u0018\u0011E#1\u0016\u001dl\br:L\u001c\u0002\u0003#`Mv";
      h[32] = "\nb`cU#\u0003c4e;ч3;3a\u0004c\u0002ogdIS";
      h[33] = "i\u001c\u0015\r2\u0014;_\u0000_I\u001b4[\u0018T%)`\u001fG\u000fv~iG\u001dPx\u0015!\u001a@TIO&\u001d\u001eA;\u001b(\u0019I3";
      h[34] = "}\u0012\u001f xN$CV/\u0006T\u007f|\u0000qjKj\u0019\b3v";
      h[35] = "\bw^>l-\u0001v\n8\u0002Շ1.\r<=m\u0000zY9p]\u0000k\b!p/Te\fv\u0002";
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
               var12 = n(1451773834716022L, 0L);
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
               var23 = n(1451773834716022L, 0L);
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
               var23 = n(1451773834716022L, 0L);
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
         if (var8 != 'M' && var8 != 'j' && var8 != 193 && var8 != 'R') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_872F98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
