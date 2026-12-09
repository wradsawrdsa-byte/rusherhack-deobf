package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import org.rusherhack.local.LocalAccess;

public final class C_A6B25B extends C_900602 {
   private static final long a = C_D10D50.a(-4481245993349508852L, 5945613656500949973L, MethodHandles.lookup().lookupClass()).a(175973983622741L);
   private static final long c;
   private static final Object[] f = new Object[52];
   private static final String[] g = new String[52];

   public C_A6B25B(Module_8EDE0D var1) {
      long var2 = a ^ 102634854194288L;
      this.ǡ = var1;
      long var10002 = 4994556105856918654L;
      long var10005 = 4996590546672924660L;
      var10005 = 4996732100525570256L;
      long var10007 = 4994992170409535209L;
      var10007 = 4995554633159459832L;
      super(var1, Enum_B10162.DROP, var1.ћ, var1.ŗ, var1.ɻ, var1.Ӹ);
   }

   @Override
   public void ӊ(class_1703 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A6B25B.a J
      // 03: ldc2_w 129114356002681
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -695173808914697510
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: iload 4
      // 1a: ifne 67
      // 1d: ldc2_w -694723699308223401
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: checkcast net/minecraft/class_1703
      // 26: invokestatic org/rusherhack/client/api/utils/ContainerUtils.isContainerEmpty (Lnet/minecraft/class_1703;)Z
      // 29: ifeq 66
      // 2c: goto 3c
      // 2f: ldc2_w -695638898788112124
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_A6B25B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 1
      // 3d: ldc2_w -693907494714180323
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/C_A6B25B.ǡ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 46: ldc2_w -695372866120391815
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 4f: ldc2_w -696402543529021743
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: putfield org/rusherhack/client/impl/Module_8EDE0D.ͷ Lorg/rusherhack/client/impl/Enum_B10162;
      // 58: return
      // 59: ldc2_w -695638898788112124
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/C_A6B25B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: aload 0
      // 67: aload 1
      // 68: aload 0
      // 69: invokedynamic apply (Lorg/rusherhack/client/impl/C_A6B25B;Lnet/minecraft/class_1703;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/C_A6B25B.lambda$tick$0 (Lnet/minecraft/class_1703;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 6e: ldc2_w -694840331013186036
      // 71: lload 2
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/util/function/BiFunction
      // 77: checkcast net/minecraft/class_1703
      // 7a: invokestatic org/rusherhack/client/api/utils/ContainerUtils.loopContainer (Lnet/minecraft/class_1703;Ljava/util/function/BiFunction;)V
      // 7d: return
   }

   static {
      b();
      long var0 = a ^ 34166703693598L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5019329767946946532L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 15;
               case 2 -> 28;
               case 3 -> 21;
               case 4 -> 1;
               case 5 -> 31;
               case 6 -> 30;
               case 7 -> 42;
               case 8 -> 4;
               case 9 -> 61;
               case 10 -> 38;
               case 11 -> 44;
               case 12 -> 27;
               case 13 -> 51;
               case 14 -> 20;
               case 15 -> 55;
               case 16 -> 9;
               case 17 -> 0;
               case 18 -> 12;
               case 19 -> 11;
               case 20 -> 25;
               case 21 -> 3;
               case 22 -> 17;
               case 23 -> 13;
               case 24 -> 56;
               case 25 -> 16;
               case 26 -> 10;
               case 27 -> 18;
               case 28 -> 37;
               case 29 -> 22;
               case 30 -> 41;
               case 31 -> 19;
               case 32 -> 43;
               case 33 -> 63;
               case 34 -> 5;
               case 35 -> 48;
               case 36 -> 49;
               case 37 -> 26;
               case 38 -> 53;
               case 39 -> 8;
               case 40 -> 52;
               case 41 -> 7;
               case 42 -> 62;
               case 43 -> 35;
               case 44 -> 60;
               case 45 -> 33;
               case 46 -> 2;
               case 47 -> 36;
               case 48 -> 32;
               case 49 -> 24;
               case 50 -> 29;
               case 51 -> 34;
               case 52 -> 54;
               case 53 -> 47;
               case 54 -> 50;
               case 55 -> 46;
               case 56 -> 39;
               case 57 -> 14;
               case 58 -> 23;
               case 59 -> 58;
               case 60 -> 6;
               case 61 -> 57;
               case 62 -> 59;
               default -> 40;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u000f2L;e*\u0013(Ng\u007f>\u0003+\u0005v{6\u0005._;~2\u0010,\u0005Ä";
      f[1] = "'\t\u0002\u0013j&;\u0013\u0000Op2+\u0010K^w!-U\u0010Iq?;U1Tu6:";
      f[2] = "\u0014'vi=\u0012\u0014'a51\u001d\u000ela+1\b\t\u001d3piB";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "a\u0000\u00034U!a\u0000\u0014hY.{K\u0014vY;|:F-\b{";
      f[6] = "g]o5Dlg]xiHc}\u0016xwHvzg(*\u0019";
      f[7] = "5`\u0014\n(g5`\u0003V$h/+\u0003H$}(ZW\u0010s";
      f[8] = "\u0007\u0017~0-2\u001b\r|l7&\u000b\u000e7}05\rKj{+3\u0001\u000b~0\f\"\u001c\u0011pp8";
      f[9] = "\u001f\u0003,2i&\u0014\f=}\b(\u001f\u00079'";
      f[10] = "_c\u0018IFJTl\t\u0006*IZn\u000bI\u0006";
      f[11] = "b. $E\"~4\"x_6n7ii[>h23$^:}0iå";
      f[12] = "\u000fL2\t\u0012\u0013\u000fL%U\u001e\u001c\u0015\u0007%K\u001e\t\u0012vw\u0012N";
      f[13] = "\u00166\u001e$O+\n,\u001cxU?\u001a/WiQ7\u001c*\r$T3\t(WͶ";
      f[14] = "\f4\u001aJ\u000bs\u0010.\u0018\u0016\u0011g\u0000-S\u0007\u0015o\u0006(\tJ\u0010k\u0013*Sӥ";
      f[15] = "\u0007\u0018\u0010cbc\u001b\u0002\u0012?xw\u000b\u0001Y.\u007fd\rD\u0004(db\u0001\u0004\u0010c^c\u0005\b\u0012?Cs\u001c\u001e\u001e#w";
      f[16] = "]~\u001dA\u0012']~\n\u001d\u001e(G5\n\u0003\u001e=@D_\\I";
      f[17] = "o\u000ezo\u0005Sd\u0001k bQq\nkkY";
      f[18] = "\u0014\u0001z\u0002|\u0007\u0014\u0001m^p\b\u000eJm@p\u001d\t;?\u001b ]";
      f[19] = "\\\u000eLcl~\\\u000e[?`qFE[!`dA4\t{4 ";
      f[20] = void.class;
      g[20] = "java/lang/Void";
      f[21] = "Ep^tG\u001aYj\\(]\u000eIi\u00179Y\u0006OlMtT\u001fC,~6Z\rKnJ";
      f[22] = "$<\u0002+}\u001e8&\u0000wg\n(%Kfc\u0002. \u0011+f\u0006;\"Kȩ";
      f[23] = "[OpJE\"GUr\u0016_6WV9\u0007[>QScJV']\u0013b\u0010^;G\u0013T\u000bY#UTy\u0001E\u0002@T{\u0017";
      f[24] = "\u001c(\u0019U\u0019\u001a\u0002 \u0003\u001aQ\u001a\u0018*\u001b]X\u0001X\u000b\u0006rB\u0001\u0015=\u0006[Y";
      f[25] = "e\u0013QVD_y\tS\n^Ki\n\u0018\u001bYXoOE\u001dB^c\u000fQVzCy\u0015e\u001dB^c\u000fQ";
      f[26] = ":Td-h]&NfqrI6M-`uZ0\bpfn\\<Hd-_F KPfn\\<Hd";
      f[27] = "\u0019\ni1?\u0012\u0018\b\u0010Ё\\\u0002AOu22\u0010DU";
      f[28] = "ZuY\u001e\u0014 [w оwy\u0014~B\u001b\u001aq\r~B M8\\~\u0011F\n?\u001ew ";
      f[29] = "sG_0UqpE\b:1')W\u0001ffvw\u0004^\n\nt&\u0006\u0004dJ#tJ";
      f[30] = "+\u0019?mx\u0006aQ\"i\u0018̕\u001a\u0006<:$Rp\u000f?8\u007f";
      f[31] = "J?\u0010I]_\u001fw_D=\n\u0017*KTj]I}\u00138\u0000^\u00175\u0013@F_\u0012?";
      f[32] = "\u0014\t/\rutNG'\n\u0019jD\u0007\u001bZ}xD{{K`f\u0018\n\"Vpf)";
      f[33] = "al>#JF0d18wƦP5h(K\u0017>u?z\u0007v";
      f[34] = "\u007f\u001c:\u001bcE5T'\u001f\u0003әN\u0004>\fxU)Vc\u0016x";
      f[35] = "9\u001a\\]Y\u0007lR\u0013P9Rd\u000f\u0007@n\u0005:\\Z,S]d[\u0012L\\X5\u0018";
      f[36] = "^y42U#\u000fr('4&V%\"\u0000S$M+;-Y81y'q\u000e&\tz%&\u0004B^857[xW0>44.O%0;U)^(#K";
      f[37] = "H\u001aI]\"m\u001fB\u001f@\u001djEWxEyvN+\u001d\u0011s7BE]F!{#";
      f[38] = "9D/6\u001d<hO3#|<-4&)\u000047\u0019,518.\u00030OG lE%wD\";OAu\u0004egN'2\u0003'n\u007f";
      f[39] = "\u001e!#}?[\f$9\u0018xX\u0015* \u0018nK\t-,yiZ\u0004>\\";
      f[40] = "-!X>\u007fy?$B[>v6$\\\u0003+l&*K[y*3{F59}a7'a:/lvA&=meG";
      f[41] = "\n\u0013\\\u0001$1\u0004\u0001^\u0001\u0018q\\\u0017@\u001d_a5IEH)>S\u000eB\n \u000f\n\u0013\\\u0001$1\u0004\u0001^\u0001\u0018";
      f[42] = "a3>t-T+{#pMɋP\"!a!C1$6av";
      f[43] = "X[\u0011Ms\u0006\u0018\tN\u0013\u0014UhT\u000e\t\u007f\r\b\u001e\u0000\n-<X\u001a\r\u001f%\\\u0012\u0014\u000eM\u0014";
      f[44] = "c$!35Euw(!RMnp&/\u0005\u001c0,zC>\u001alm%%(Ie\u007f";
      f[45] = "+\nh%rG\"\tj~Ja\u001f,\f\u0019$LyWls-O{\f";
      f[46] = "7?L,sW8:\u001do\u0002R0\"Mrn`go\u0015+\u0002\f`0\u0011tlL7b]\u00159\n3bL{y]a.-.?Ya?Cnh\u000b-^A,aG:8W\u007fhU]2Bt>H`3Jlr71 J\u007frV61Gl\u0002";
      f[47] = "sb]zL\u001fza_!t2SMa(\u0015I!;\u000b!\u0016Kz";
      f[48] = "N\u0018\u00040!w\u0004P\u00194Aш\u007f\b\u00005p'FPZ:0";
      f[49] = "|D'\u0006\u0007\u0004cQ)\u000e}\u000ez5y\fB\u001aq\u000e,D\r\u0017";
      f[50] = "\u001ec\u0007w\u001ebT+\u001as~ő/r\u0018b\u0012uNt\u000fbE";
      f[51] = "y\u0002 ~\u0010\n9P\u007f wǙI\f0%\u001cP%Fx8\u0018";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = f(681969094061276L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(681969094061276L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = f(681969094061276L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 'y' && var8 != 'k' && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A6B25B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
