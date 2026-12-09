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
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public final class C_D4A89A extends Command {
   private static final long b = C_D10D50.a(1452327274628494699L, 2984478096195615800L, MethodHandles.lookup().lookupClass()).a(130206278796601L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[28];
   private static final String[] i = new String[28];

   @CommandExecutor
   private String Ƴ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D4A89A.b J
      // 03: ldc2_w 139517538292233
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4287987872974933266
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -4287857519423481053
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 54
      // 1f: ldc2_w -4288528466215401297
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 74
      // 2b: goto 3b
      // 2e: ldc2_w -4288312927867740935
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_D4A89A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w -4287857519423481053
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: goto 54
      // 47: ldc2_w -4288312927867740935
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_D4A89A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: aload 3
      // 55: ifnull a7
      // 58: ldc2_w -4288225083110757368
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 61: ifnonnull 9e
      // 64: goto 74
      // 67: ldc2_w -4288312927867740935
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_D4A89A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: new org/rusherhack/core/command/exceptions/ValidationException
      // 77: dup
      // 78: sipush 13012
      // 7b: ldc2_w 7509853251660994715
      // 7e: lload 1
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "You must be in-game to use this command."
      // 84: ldc2_w -4288000086813401291
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: checkcast java/lang/String
      // 8d: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 90: athrow
      // 91: ldc2_w -4288312927867740935
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_D4A89A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: ldc2_w -4287857519423481053
      // a1: lload 1
      // a2: pop2
      // a3: pop2
      // a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a7: ldc2_w -4288343382224777398
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: getfield net/minecraft/class_310.field_1774 Lnet/minecraft/class_309;
      // b0: ldc2_w -4287711886272489989
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: getstatic org/rusherhack/client/impl/C_E8093B.Ǵ Lorg/rusherhack/client/impl/C_E8093B;
      // b9: ldc2_w -4287833037914727919
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: invokevirtual org/rusherhack/client/impl/C_E8093B.Ƚ ()Ljava/lang/String;
      // c2: ldc2_w -4288440769040057951
      // c5: lload 1
      // c6: pop2
      // c7: pop2
      // c8: checkcast java/lang/String
      // cb: invokevirtual net/minecraft/class_309.method_1455 (Ljava/lang/String;)V
      // ce: sipush 12896
      // d1: ldc2_w 116277675884861480
      // d4: lload 1
      // d5: lxor
      // d6: pop2
      // d7: pop
      // d8: ldc "<enc:60fc87e8>"
      // da: ldc2_w -4288082851087353937
      // dd: lload 1
      // de: pop2
      // df: pop2
      // e0: checkcast java/lang/String
      // e3: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // e6: areturn
   }

   public C_D4A89A() {
      long var1 = b ^ 110030300032528L;
      short var10003 = 14531;
      long var10004 = 7341975390308642449L ^ var1;
      String var3 = C_1DE792.Ǥ(";Z7G<F");
      short var8 = 18099;
      long var10005 = 8758324802954514659L ^ var1;
      super(var3, "Copy your current coords to your clipboard");
      int var4 = 1;
      String[] var10001 = new String[3];
      var4 = (boolean)1;
      var4 = 5 >> 3;
      boolean var12 = true;
      short var9 = 31021;
      var10005 = 7188662554856451962L ^ var1;
      var10005 = 4063568116704316342L;
      var10001[var4] = C_1DE792.Ǥ("E7F");
      var4 = 5 >> 2;
      int var15 = 5 >> 2;
      short var10 = 925;
      var10005 = 1367879996877641161L ^ var1;
      var10005 = 4063632602154230572L;
      var10001[var4] = CommandException.$("J}I{N{U|");
      boolean var18 = true;
      short var11 = 12617;
      var10005 = 1310818318610016026L ^ var1;
      var10005 = 4063568116704316342L;
      var10001[2] = C_1DE792.Ǥ("V7Z*Q1[9A=F");
      b<"Í">(this, var10001, 4063479841333185313L, var1);
   }

   static {
      d();
      long var0 = b ^ 113125138295225L;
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
      String var6 = "ø4Ï\u0012Ï\u0091 È½\u001cÈýö|\u0090\u0080\u0018Ë¨W\u001eØ_Â2¯\u0084\rynÜ¯!C\u0094%\u001clð\u009b+P:¯®\töÓ¶è\u009b.Ý\u0011×F½x\u0081\u000f\u0001©+Q>Ä\u0017Ñ¾\u0003r½2^-\u0019\u00ad1~\t®E\u009cR\u009f\néì\u0089×\u0014TÇ,¿ü\u0015\u0001\u00838Ñ\u0018\u0085¯ô¡\rß\u0002\u0016¸;\u001c%!\u008d\u0002\u000f3\u0087¶x0b\u0099¯¤\u0006\u001eÒ\u0098¢>\u0000¹oÄ¦Ú]µ\u0094',»;±Ä\\\r£\u0097ò9UT&¼5`ïª®\u0091»\u00951\u0088¿XnP\u0096Ðâ\u001f\u008cùZ¦ÌX¨\u0081\u009aÎãø¢q Ô\u0006¨Ë\u0016tï\u009b\u0010\u0080>1°9±Ú\u001bB¡¿Øß\u0081É_\u0001yRN\u001c\u001b\u009d+Þ\u009fõ\u0005{W\u0094*ëþ+,î¾\\\u0002OÜ.\u008dw0f\u0017§þWå";
      int var8 = "ø4Ï\u0012Ï\u0091 È½\u001cÈýö|\u0090\u0080\u0018Ë¨W\u001eØ_Â2¯\u0084\rynÜ¯!C\u0094%\u001clð\u009b+P:¯®\töÓ¶è\u009b.Ý\u0011×F½x\u0081\u000f\u0001©+Q>Ä\u0017Ñ¾\u0003r½2^-\u0019\u00ad1~\t®E\u009cR\u009f\néì\u0089×\u0014TÇ,¿ü\u0015\u0001\u00838Ñ\u0018\u0085¯ô¡\rß\u0002\u0016¸;\u001c%!\u008d\u0002\u000f3\u0087¶x0b\u0099¯¤\u0006\u001eÒ\u0098¢>\u0000¹oÄ¦Ú]µ\u0094',»;±Ä\\\r£\u0097ò9UT&¼5`ïª®\u0091»\u00951\u0088¿XnP\u0096Ðâ\u001f\u008cùZ¦ÌX¨\u0081\u009aÎãø¢q Ô\u0006¨Ë\u0016tï\u009b\u0010\u0080>1°9±Ú\u001bB¡¿Øß\u0081É_\u0001yRN\u001c\u001b\u009d+Þ\u009fõ\u0005{W\u0094*ëþ+,î¾\\\u0002OÜ.\u008dw0f\u0017§þWå"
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

                  var6 = "\u001f\u0006ÕÞcäbÃãú@\u0090\u0081¸Ä± Ïâ»èøP\u001bu\u008cO\u0099P\u0016¬\u008coÖñ4½J~&CÖ¶\u0010,\u0080ûPÕ";
                  var8 = "\u001f\u0006ÕÞcäbÃãú@\u0090\u0081¸Ä± Ïâ»èøP\u001bu\u008cO\u0099P\u0016¬\u008coÖñ4½J~&CÖ¶\u0010,\u0080ûPÕ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11827;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D4A89A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D4A89A" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 39;
               case 1 -> 51;
               case 2 -> 16;
               case 3 -> 60;
               case 4 -> 28;
               case 5 -> 27;
               case 6 -> 20;
               case 7 -> 29;
               case 8 -> 59;
               case 9 -> 31;
               case 10 -> 5;
               case 11 -> 58;
               case 12 -> 32;
               case 13 -> 36;
               case 14 -> 46;
               case 15 -> 1;
               case 16 -> 9;
               case 17 -> 61;
               case 18 -> 55;
               case 19 -> 41;
               case 20 -> 34;
               case 21 -> 33;
               case 22 -> 17;
               case 23 -> 42;
               case 24 -> 8;
               case 25 -> 63;
               case 26 -> 48;
               case 27 -> 50;
               case 28 -> 3;
               case 29 -> 52;
               case 30 -> 12;
               case 31 -> 7;
               case 32 -> 54;
               case 33 -> 26;
               case 34 -> 62;
               case 35 -> 22;
               case 36 -> 43;
               case 37 -> 6;
               case 38 -> 35;
               case 39 -> 44;
               case 40 -> 37;
               case 41 -> 23;
               case 42 -> 24;
               case 43 -> 13;
               case 44 -> 4;
               case 45 -> 15;
               case 46 -> 11;
               case 47 -> 30;
               case 48 -> 0;
               case 49 -> 10;
               case 50 -> 38;
               case 51 -> 21;
               case 52 -> 56;
               case 53 -> 19;
               case 54 -> 57;
               case 55 -> 18;
               case 56 -> 25;
               case 57 -> 53;
               case 58 -> 40;
               case 59 -> 45;
               case 60 -> 47;
               case 61 -> 49;
               case 62 -> 2;
               default -> 14;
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
      h[0] = "E\u0001.vM E\u00019*A/_J94A:X;ih\u0019";
      h[1] = "JK\u001a\u0007\u0018'AD\u000bHe?RC\u0002\u0001";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "\u000fP5,/g\u000fP\"p#h\u0015\u001b\"n#}\u0012jr3r";
      h[4] = "6x[\u000feT6xLSi[,3LMiN+B\u0018\u0015>";
      h[5] = "t\u0003L>.)h\u0019Nb4=x\u001a\u0005s05~\u001f_>51k\u001d\u0005b92\u007f\u0014Y>ս";
      h[6] = "{\u001a2\u001coF{\u001a%@cIaQ%^c\\f p\u0001:";
      h[7] = "0SR\u001aQ\f,IPFK\u0018<J\u001bWO\u0010:OA\u001aJ\u0014/M\u001bƅ";
      h[8] = "g]xg\u0018@g]o;\u0014O}\u0016o%\u0014Zzg=|D";
      h[9] = "4 /6'c(:-j=w89f{:d>|+w8{:<,60n878l<y5!f[:{63&|\u0010n878l<y5";
      h[10] = "\u0019P\u001c145\u0005J\u001em.!\u0015IU|*)\u0013L\u000f1/-\u0006NUħ";
      h[11] = "d\u0006+Q/@x\u001c)\r5Th\u001fb\u001c1\\n\u001a8Q<EbZ\u000b\u00132Wj\u0018?";
      h[12] = "8tTM::$nV\u0011 .4m\u001d\u0000$&2hGM!\"'j\u001dǮ";
      h[13] = "6\fun?8*\u0016w2%,:\u0015<#\"?<Pq/  8\u0010vn\f/*\n`!.9\u001a\u0011\u007f-,#=";
      h[14] = ">M4_}1Km?Pl~6u,We7^";
      h[15] = "$e\u0007PI\r/j\u0016\u001f(\u0003$a\u0012E";
      h[16] = "MF\u007f\u0000\u0014\u000f\u0006A`\u0000t\\\u0016Se\\#\u000bI\u000e>0HY\u0010_s\t\u0004B\bW";
      h[17] = "\u0001M%\u007f\"\u001eJB8\u001c$BFP#p\u0016\u0016\u0006\ry\u001c=\u0013B\u000b|nz\u0013\u00000}zp\u001e^Z8b+L:";
      h[18] = "6]-oo\u0016}Z2o\u000fEmH73X\u00123\u001ao_4VmF0n\u007fYp";
      h[19] = "P \rO\u0003?\u0010|\t_q(m-\tE\u001e+\u001f-\u0010N\u000eAPj\bQ\u001b3Ps\u0003Aq";
      h[20] = "Q6/w}\u0000\u001a10w\u001dS\n#5+J\u0004TtmG&\fV 36b\\Q ";
      h[21] = "\u0010L8\u000b\u001aV\u001bJ8Yk\\MCJ\u0001\n\\ZBxeZMCJh\u001e\u0000\u0005\u001eF\u0003\\\r\u0004\u0010Ki\u0019\u0015_B/";
      h[22] = "#WM5 C\u007fQT7Jǖ\u0018U\f)q\u0002j\u0012\fkJF$Q\u000bi8\u0001$\u00130";
      h[23] = "Jy-0QSDyq7 \u001btgqw\u001b\u000f\u0006 q5 KHcv7R\fH!M";
      h[24] = "n7Zr-a7m^dUʁQ!\u0003rn6#f\u00030U";
      h[25] = "cO\u000e.\u000f9`Y\u001fo3575[jM`<\b\u0010mR`";
      h[26] = "J\u0007\tcU:\u0015\u001f\u0014h*ɲz\u001dS{\u0011\u007f\bZS9*";
      h[27] = "-;76\u0005'r#*=zƦ\u001dm70\u001a%`2/-\u0011";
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
               var12 = n(1082176424284186L, 0L);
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
               var23 = n(1082176424284186L, 0L);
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
               var23 = n(1082176424284186L, 0L);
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
         if (var8 != 'u' && var8 != 'Y' && var8 != 'x' && var8 != 194) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D4A89A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
