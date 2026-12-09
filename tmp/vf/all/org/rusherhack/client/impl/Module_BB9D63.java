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
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class Module_BB9D63 extends ToggleableModule {
   private static final long a = C_D10D50.a(-1463453197631141110L, -906221860958595651L, MethodHandles.lookup().lookupClass()).a(154108669909238L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[30];
   private static final String[] g = new String[30];

   @Subscribe
   private void Ъ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BB9D63.a J
      // 03: ldc2_w 137178717899222
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7702391290109878258
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -7703120427974359137
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: dup
      // 22: astore 5
      // 24: aload 4
      // 26: ifnull 51
      // 29: instanceof net/minecraft/class_2846
      // 2c: ifeq c6
      // 2f: goto 3f
      // 32: ldc2_w -7702802263186298590
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/Module_BB9D63.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aload 5
      // 41: goto 51
      // 44: ldc2_w -7702802263186298590
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/Module_BB9D63.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: checkcast net/minecraft/class_2846
      // 54: dup
      // 55: astore 0
      // 56: ldc2_w -7702916320144464021
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_2846.method_12363 ()Lnet/minecraft/class_2846$class_2847;
      // 5f: ldc2_w -7702305769643517889
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: getstatic net/minecraft/class_2846$class_2847.field_12968 Lnet/minecraft/class_2846$class_2847;
      // 68: if_acmpne c6
      // 6b: ldc2_w -7703386174377999535
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 74: ldc2_w -7702749569644288717
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7d: ldc2_w -7702995691938991414
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 86: new net/minecraft/class_2846
      // 89: dup
      // 8a: ldc2_w -7702641656208458635
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: getstatic net/minecraft/class_2846$class_2847.field_12971 Lnet/minecraft/class_2846$class_2847;
      // 93: aload 0
      // 94: ldc2_w -7702575159565730469
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual net/minecraft/class_2846.method_12362 ()Lnet/minecraft/class_2338;
      // 9d: aload 0
      // 9e: ldc2_w -7703273026472449932
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: invokevirtual net/minecraft/class_2846.method_12360 ()Lnet/minecraft/class_2350;
      // a7: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // aa: ldc2_w -7702477655340211788
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: checkcast net/minecraft/class_2596
      // b3: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // b6: goto c6
      // b9: ldc2_w -7702802263186298590
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast net/minecraft/class_151
      // c2: invokestatic org/rusherhack/client/impl/Module_BB9D63.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5: athrow
      // c6: return
   }

   public Module_BB9D63() {
      long var1 = a ^ 24744996428493L;
      short var10001 = 21617;
      long var10002 = 428014230107608677L ^ var1;
      short var3 = 10926;
      long var10003 = 8027733714878212283L ^ var1;
      var10003 = 433114091212440836L;
      super("NoMineAnimation", "Hides your block mining progress for other players", ModuleCategory.WORLD);
   }

   static {
      b();
      long var0 = a ^ 89386240245365L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u008aÂÙÀë\u0081Èùøoª\u0015PHr©ô}5  Pà%íÄ_oA¬oÎX\u001bÄö\u008e)^´ÀÞ+Rn,ï\u009eb\u009fS6G9\u0007b\u0014ÈãÔ¦E#Ã\u009be \u0087ÿ5\u0088&P\u0001,¨ù\u0099\u009b\u0016Õ\u001c±\u001eê[¨\u0091°²\u009eôÝ!äM\u008c \u001b¹\u001c.\u009b\u0012eg\u0005·M\u0081ÌÄBa@¶\u000eì¨î\u0088";
      int var8 = "\u008aÂÙÀë\u0081Èùøoª\u0015PHr©ô}5  Pà%íÄ_oA¬oÎX\u001bÄö\u008e)^´ÀÞ+Rn,ï\u009eb\u009fS6G9\u0007b\u0014ÈãÔ¦E#Ã\u009be \u0087ÿ5\u0088&P\u0001,¨ù\u0099\u009b\u0016Õ\u001c±\u001eê[¨\u0091°²\u009eôÝ!äM\u008c \u001b¹\u001c.\u009b\u0012eg\u0005·M\u0081ÌÄBa@¶\u000eì¨î\u0088"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1040;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_BB9D63", var10);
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_BB9D63" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 35;
               case 1 -> 29;
               case 2 -> 19;
               case 3 -> 5;
               case 4 -> 44;
               case 5 -> 53;
               case 6 -> 34;
               case 7 -> 18;
               case 8 -> 63;
               case 9 -> 47;
               case 10 -> 25;
               case 11 -> 55;
               case 12 -> 10;
               case 13 -> 39;
               case 14 -> 52;
               case 15 -> 3;
               case 16 -> 4;
               case 17 -> 9;
               case 18 -> 30;
               case 19 -> 6;
               case 20 -> 42;
               case 21 -> 38;
               case 22 -> 51;
               case 23 -> 24;
               case 24 -> 23;
               case 25 -> 48;
               case 26 -> 57;
               case 27 -> 28;
               case 28 -> 33;
               case 29 -> 20;
               case 30 -> 13;
               case 31 -> 26;
               case 32 -> 60;
               case 33 -> 0;
               case 34 -> 37;
               case 35 -> 43;
               case 36 -> 56;
               case 37 -> 54;
               case 38 -> 27;
               case 39 -> 61;
               case 40 -> 46;
               case 41 -> 41;
               case 42 -> 45;
               case 43 -> 21;
               case 44 -> 31;
               case 45 -> 16;
               case 46 -> 8;
               case 47 -> 32;
               case 48 -> 12;
               case 49 -> 2;
               case 50 -> 62;
               case 51 -> 11;
               case 52 -> 7;
               case 53 -> 15;
               case 54 -> 1;
               case 55 -> 59;
               case 56 -> 50;
               case 57 -> 40;
               case 58 -> 17;
               case 59 -> 22;
               case 60 -> 58;
               case 61 -> 49;
               case 62 -> 36;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "^\u0003\fPZbB\u0019\u000e\f@vR\u001aE\u001dD~T\u001f\u001fPIgX_\r\u001bIcD\u0003\u000ePExU\u0004\u0007\u001b\u0006Z^\u0015\u001e\u0012MTP\u0005\u000e\u0019GeH";
      f[1] = "{\u0019\\'\u0010\u001e{\u0019K{\u001c\u0011aRKe\u001c\u0004f#\u001e:I";
      f[2] = "3M\u0003\u001c763M\u0014@;9)\u0006\u0014^;,.wE\u0007ci";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "4MRP\u001f'(WP\f\u000538T\u001b\u001d\u0001;>QAP\u0004?+S\u001bǮ";
      f[5] = "\"X.#\u001a'Wx%,\u000bh*`6+\u0002!B";
      f[6] = "%?\u0004E\u000b'%?\u0013\u0019\u0007(?t\u0013\u0007\u0007=8\u0005BSRxo9\u001c\n\u0015=\u0014hH_Q";
      f[7] = "@v\u00120[\"\\l\u0010lA6Lo[}E>Jj\u00010@:_h[Ց";
      f[8] = "8h)Za#8h>\u0006m,\"#>\u0018m9%RlA=";
      f[9] = "\u0005>e%\u001d\u0007\u0005>ry\u0011\b\u001furg\u0011\u001d\u0018\u0004\":@";
      f[10] = "{,J\u0013\u0015a{,]O\u0019nag]Q\u0019{f\u0016\t\tN";
      f[11] = ")~I1K[)~^mGT35^sGA4D\u000f'\u0012\u0004";
      f[12] = "tM6\u0005P9tM!Y\\6n\u0006!G\\#iwp\u0018\u000eh";
      f[13] = "\"e\u0002T\u00072>\u007f\u0000\b\u001d&.|K\u0019\u0019.(y\u0011T\u00147$9\u0000\f\u0010)9dK\u0014\u00103:x\u0017\u0011[\u0002;r\u000b\u000e%&.|\u0000\u000e";
      f[14] = "e\u001bM%\u001b9y\u0001Oy\u0001-i\u0002\u0004h\u0005%o\u0007^%\b<cGmg\u0006.k\u0005Y";
      f[15] = "O|\u007fB+0O|h\u001e'?U7h\u0000'*RF9_si";
      f[16] = "LB\u0001\u007f\u001d1GM\u00100|?LF\u0014j";
      f[17] = "\u0011\u0004=K^\u0001\u0006\u0015{2T\u001e\u0011\u0015d^fNWJ3\r1J\u0000J3MVI\u0001\u000482\u000bH\u000f\b}I_C\u000bE\u0003";
      f[18] = "\u0017G?,>\u0000UAn;C˂-\u00002<r\u001b\\_(> z";
      f[19] = "7'J\u00147|usJ\t\u0006rj T\tQ%1|\u000eU\u0006 a7ATfb57\\";
      f[20] = "MS\u001eB\u0006WK\fL\u001d{Yp\rAC\u0003\nKJ\u000b\u0011\u001b0N\u0003I\u0003A\u000b\tI\u001b\u001b{";
      f[21] = "W\u0005<J/*X\u001f-\u0017Nt\b\u0016)\u0018\u0019#VAqtq&\r\n=\u0004q&\u000fG";
      f[22] = "2\u000eeN#ZpZeS\u0012To\t{SE\u00034U \u0006\u0012\u0006d\u001en\u000erD0\u001es";
      f[23] = "C$\u000e\u0002py\u001eaD\u0002\u001dd\u0011&^XqVE`\u0005\u0001'\u0001L9\u0005\u000f\"0\u0019jSS\u001d";
      f[24] = "P3F:\n$\u001cn\u0002if.\fu`0\r\"\fu8`\u000b~Qv_c\n0Z\t";
      f[25] = "Q2+9OEQ2)t?[\u000fc+$h\u000e_2sHCDPw :TU\u0016";
      f[26] = "\t;\u001c>KNT~V>&S[9LdJa\u000f\u007f\u0017=\u001d6\n/Vr\u0017VH{Vo&";
      f[27] = "9\u000ey%Z,pF&X5\u0013X;\u000fXQ%8\u0002s \u0018mg";
      f[28] = "\u001eU\u0004;\u0000+AWD?pwD.E%\u0001,N\u001eJ?\u0010q";
      f[29] = "kagB516$-BX,9c7\u00184\u001em%lA`I=o%Oh0){n\u0001X";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(1140582513171554L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1140582513171554L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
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
               var23 = D(1140582513171554L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 214 && var8 != 'a' && var8 != 212 && var8 != 'q') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 245) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 214) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_BB9D63" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
