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
import net.minecraft.class_156;
import net.minecraft.class_156.class_158;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_20C327 extends Command {
   private static int Ũ;
   private static final long b = C_D10D50.a(3411969021184088484L, 6531010318332582736L, MethodHandles.lookup().lookupClass()).a(39073078547703L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   public C_20C327() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_20C327.b J
      // 03: ldc2_w 10879781859645
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7603819468671669212
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_20C327.ſ ()I
      // 11: bipush 4
      // 12: aload 0
      // 13: dup_x1
      // 14: sipush 2156
      // 17: ldc2_w 4891307110137341775
      // 1a: lload 1
      // 1b: lxor
      // 1c: pop2
      // 1d: pop
      // 1e: ldc "namemc"
      // 20: bipush 7
      // 22: ldc2_w 1043416195709742880
      // 25: lload 1
      // 26: lxor
      // 27: pop2
      // 28: pop
      // 29: ldc "Opens up a namemc window with the provided name"
      // 2b: invokespecial org/rusherhack/client/api/feature/command/Command.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 2e: bipush 1
      // 2f: dup
      // 30: pop2
      // 31: anewarray 44
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: dup
      // 38: bipush 3
      // 39: bipush 2
      // 3a: ishr
      // 3b: bipush 1
      // 3c: dup
      // 3d: pop2
      // 3e: sipush 15135
      // 41: ldc2_w 840788505838130233
      // 44: lload 1
      // 45: lxor
      // 46: pop2
      // 47: pop
      // 48: ldc "jfib"
      // 4a: ldc2_w -7604081201952219648
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast java/lang/String
      // 53: aastore
      // 54: dup
      // 55: bipush 2
      // 56: bipush 3
      // 57: ixor
      // 58: dup
      // 59: dup
      // 5a: pop2
      // 5b: sipush 14607
      // 5e: ldc2_w 192230623498835501
      // 61: lload 1
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc "nmc"
      // 67: ldc2_w -7603451870482561649
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/String
      // 70: aastore
      // 71: dup
      // 72: bipush 2
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: sipush 24196
      // 79: ldc2_w 5286664018931904929
      // 7c: lload 1
      // 7d: lxor
      // 7e: pop2
      // 7f: pop
      // 80: ldc "iejat"
      // 82: ldc2_w -7604081201952219648
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: checkcast java/lang/String
      // 8b: aastore
      // 8c: dup
      // 8d: bipush 3
      // 8e: bipush 1
      // 8f: dup
      // 90: pop2
      // 91: sipush 9368
      // 94: ldc2_w 7885442875334986681
      // 97: lload 1
      // 98: lxor
      // 99: pop2
      // 9a: pop
      // 9b: ldc "oldnames"
      // 9d: ldc2_w -7603451870482561649
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast java/lang/String
      // a6: aastore
      // a7: ldc2_w -7604240851940434155
      // aa: lload 1
      // ab: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_20C327.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0: istore 3
      // b1: iload 3
      // b2: ifne ec
      // b5: ldc2_w -7604276990678676886
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // be: ifeq e2
      // c1: goto d1
      // c4: ldc2_w -7603923769382933628
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/impl/C_20C327.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: bipush 0
      // d2: goto e3
      // d5: ldc2_w -7603923769382933628
      // d8: lload 1
      // d9: pop2
      // da: pop2
      // db: checkcast net/minecraft/class_151
      // de: invokestatic org/rusherhack/client/impl/C_20C327.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e1: athrow
      // e2: bipush 1
      // e3: ldc2_w -7603887804366771623
      // e6: lload 1
      // e7: pop2
      // e8: pop2
      // e9: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // ec: return
   }

   @CommandExecutor
   @CommandExecutor$Argument({"player"})
   public String Ɓ(PlayerReference var1) {
      long var2 = b ^ 24468452007545L;
      long var10000 = 4123871276833316874L;
      class_158 var4 = class_156.method_668();
      long var10002 = 4124502908100238602L;
      String var10001 = var1.name();
      short var9 = 19565;
      long var10003 = 449433980494203917L ^ var2;
      var10001 = "https://namemc.com/profile/" + var10001;
      var10002 = 4124340783289864187L;
      var4.method_670(var10001);
      short var5 = 31459;
      long var7 = 6534116313153141383L ^ var2;
      long var8 = 4124452608230437188L;
      return "Kwaiac$evhstau";
   }

   public static void Ԓ(int var0) {
      Ũ = var0;
   }

   public static int М() {
      return Ũ;
   }

   public static int ſ() {
      int var0 = М();

      try {
         return var0 == 0 ? 118 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = b ^ 26801120955506L;
      d();
      long var10001 = -6110177687989406795L;
      Ԓ(0);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "d´£KI\u0083=\u0015fË±ÁcRL]ÿ\u0016¼Ó»y\u0005³®½qQÊ\u0090³\u0094ç\u0092\u000få¿bÖ\u0080ÍjM7\u008f¦8,º¡\u001fâæ60Ñ\u0010\u008dFñ\u0083K\u0094ªQF¯\u0017Èäô9:\u0010Õ\u008fMv÷|e°\u000f·EË¬Ø;\u0011PéÙH×\u0085uQ\u0007\u0001M\rÞ®\nÔ?!ïh®¸]Me\u001eàZ1øÞ3K ±µj\u0011\u0085ö\u001fG&Ê8Yt0\u0007Í4(\u008c8&\u000ek·Ì^\u0007w\u0004IÁ»?©n`\u001b\u00004.vV«~F{<\u0018½]\u0098\u001béx@J:\u0002»\u0080m&\u001btb°Ö¿óÌ=\u0080 \u0016\u0098â\"\u0085kÈþÄn±\bb´¬\u001a\u0097|D\u0018ËNSX)À\u0010èòÜd\u0010";
      int var6 = "d´£KI\u0083=\u0015fË±ÁcRL]ÿ\u0016¼Ó»y\u0005³®½qQÊ\u0090³\u0094ç\u0092\u000få¿bÖ\u0080ÍjM7\u008f¦8,º¡\u001fâæ60Ñ\u0010\u008dFñ\u0083K\u0094ªQF¯\u0017Èäô9:\u0010Õ\u008fMv÷|e°\u000f·EË¬Ø;\u0011PéÙH×\u0085uQ\u0007\u0001M\rÞ®\nÔ?!ïh®¸]Me\u001eàZ1øÞ3K ±µj\u0011\u0085ö\u001fG&Ê8Yt0\u0007Í4(\u008c8&\u000ek·Ì^\u0007w\u0004IÁ»?©n`\u001b\u00004.vV«~F{<\u0018½]\u0098\u001béx@J:\u0002»\u0080m&\u001btb°Ö¿óÌ=\u0080 \u0016\u0098â\"\u0085kÈþÄn±\bb´¬\u001a\u0097|D\u0018ËNSX)À\u0010èòÜd\u0010"
         .length();
      char var3 = '8';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = b(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[8];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = " \u0096e7F\u000e\u0086±\u000bþ#W¬\u0090j\u0081\u0010\u009e%ê6\u0099léG\u0001\u0083zOí\u000b|ÿ";
                  var6 = " \u0096e7F\u000e\u0086±\u000bþ#W¬\u0090j\u0081\u0010\u009e%ê6\u0099léG\u0001\u0083zOí\u000b|ÿ".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14681;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_20C327", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_20C327" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 59;
               case 2 -> 45;
               case 3 -> 13;
               case 4 -> 9;
               case 5 -> 51;
               case 6 -> 20;
               case 7 -> 49;
               case 8 -> 27;
               case 9 -> 34;
               case 10 -> 44;
               case 11 -> 40;
               case 12 -> 58;
               case 13 -> 61;
               case 14 -> 57;
               case 15 -> 42;
               case 16 -> 25;
               case 17 -> 56;
               case 18 -> 36;
               case 19 -> 62;
               case 20 -> 0;
               case 21 -> 4;
               case 22 -> 3;
               case 23 -> 53;
               case 24 -> 15;
               case 25 -> 47;
               case 26 -> 41;
               case 27 -> 12;
               case 28 -> 52;
               case 29 -> 55;
               case 30 -> 48;
               case 31 -> 26;
               case 32 -> 28;
               case 33 -> 29;
               case 34 -> 16;
               case 35 -> 7;
               case 36 -> 33;
               case 37 -> 32;
               case 38 -> 37;
               case 39 -> 50;
               case 40 -> 2;
               case 41 -> 14;
               case 42 -> 22;
               case 43 -> 35;
               case 44 -> 10;
               case 45 -> 63;
               case 46 -> 38;
               case 47 -> 11;
               case 48 -> 1;
               case 49 -> 18;
               case 50 -> 46;
               case 51 -> 5;
               case 52 -> 31;
               case 53 -> 8;
               case 54 -> 21;
               case 55 -> 60;
               case 56 -> 43;
               case 57 -> 54;
               case 58 -> 19;
               case 59 -> 17;
               case 60 -> 23;
               case 61 -> 6;
               case 62 -> 24;
               default -> 39;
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
      h[0] = "n\t\\sn'r\u0013^/t3b\u0010\u0015>p;d\u0015Os}\"hU]8}&t\t^s\u007f=l\u0016Z3x|`\t\\sL>`\u0002^/N7g\u001eI8r1d";
      h[1] = "\u007f21>\\ct= q!{g:)8";
      h[2] = "pQ*?\u0007^pQ=c\u000bQj\u001a=}\u000bDmko$\\\u0013}X?b\u0019h/\u0001f";
      h[3] = void.class;
      i[3] = "java/lang/Void";
      h[4] = "\u0015'\u0016m\u001d\u007f\u0015'\u00011\u0011p\u000fl\u0001/\u0011e\b\u001dSvF";
      h[5] = "wF\u007f\u0003%\rk\\}_?\u0019{_6N;\u0011}Zl\u00036\bq\u001ajH9\u001c}F6i%\u0019oywI2";
      h[6] = "Zy(\n<5Fc*V&!V`aG\")Pe;\n'-Egaя";
      h[7] = "\u000ey\u0000\u0005=U\u000ey\u0017Y1Z\u00142\u0017G1O\u0013CE\u001ea";
      h[8] = int.class;
      i[8] = "java/lang/Integer";
      h[9] = "\u0012]u8\u0018\u0004\u000eGwd\u0002\u0010\u001eD<u\u0005\u0003\u0018\u0001as\u001e\u0005\u0014Au89\u0014\t[{x\r";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "[h`V|\u0007Grb\nf\u0013Wq)\u001ba\u0000Q4d\u0017c\u001fUtcVO\u0010Gnu\u0019m\u0006wuj\u0015o\u001cP";
      h[12] = "\u001d\u0014\u0007Yo.h4\fV~a\u0015,\u001fQw(}";
      h[13] = "<w:Tmq m8\bwe0ns\u0019pv6+>\u0015ri2k9Tov<f8\tlm=bs9pi>d3\u001eOv<f8\tlm=b\u000e\u0013qo";
      h[14] = "\b\u0005\u0001)B\u0002\u0003\n\u0010f#\f\b\u0001\u0014<";
      h[15] = "\u0014\u000b,i]\u0006TZqy9_BL|`Um\u0011\u000e,\u0007\u0000CU\r,x^AOT\u001c";
      h[16] = "n~\u001aU_cik\u001a'Dt0tx\u001e\u001bcod\u001aM\\g$\u0019";
      h[17] = ",\u0006s0\u007f(,@36N%\u0010G4+sthG`(!L-Ahqv4-\u0015k#N";
      h[18] = "\u0004`z/\u0012[Wvh<~ǎ:638\u0001E\u0002{>\"\u001c*\u0000nf?\u001aUF1`'~";
      h[19] = "~34Kt^~utMEōBr+\n\u007f\\~p+V9:";
      h[20] = "r\u000b,\u007fc\u001f!\u001d>l\u000fεL]ehp\u0001t\u0010hrmn";
      h[21] = "\b\u0012!bO E\u0012/`p/[\u0001\rb\u0011/L\u0000?\u0006@-U\u0012$i\u001c9G\\D<\u0017\"H\t;zH$Pm";
      h[22] = "xC;$\u0016t&A!}&n,F!~J\\\u007f\u0005y\u0019\u001f2?\u0000<{Lu;KA#Ao>^>e\u001ei&:";
      h[23] = "'eqTHgnprQyz\u001c'+WC+~tlS\bV%'l\u0013\u00044v`hXy";
      h[24] = "Fg@\u0004\u001as\b?\u000b\u0001wnw9\u000b\u0016M?\u0015jL\u0012\u0006BN9LR\n \u001d~H\u0019w";
      h[25] = "9]e\u001f129\u001b%\u0019\u0000Ռ\u0005\u001cz^:09\u001ez\u0002|V?F}\u001cd)y\u0019{\u0004\u0000";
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
               var12 = n(1023810399811440L, 0L);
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
               var23 = n(1023810399811440L, 0L);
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
               var23 = n(1023810399811440L, 0L);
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
         if (var8 != 240 && var8 != 210 && var8 != 250 && var8 != 214) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 250) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_20C327" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
