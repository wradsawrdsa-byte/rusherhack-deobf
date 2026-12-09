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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ColorSetting$RainbowMode;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.local.LocalAccess;

public final class C_9C50B3 extends C_CB2D30 {
   private final ColorSetting ƽ;
   private static final long h = C_D10D50.a(-3078743126104600317L, 5917305173455151620L, MethodHandles.lookup().lookupClass()).a(204588269514989L);
   private static final String[] i;
   private static final String[] j;
   private static final Map l = new HashMap(13);
   private static final long m;
   private static final Object[] q = new Object[29];
   private static final String[] r = new String[29];

   @Override
   public boolean isVisible() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_9C50B3.h J
      // 03: ldc2_w 12600066999329
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2386284513113042024
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -2386814697293584712
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_9C50B3.ƽ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1c: ldc2_w -2386151463141769325
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 25: iload 3
      // 26: ifne 54
      // 29: ifne 50
      // 2c: goto 3c
      // 2f: ldc2_w -2386080681607210064
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 3
      // 3d: bipush 5
      // 3e: iand
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w -2386080681607210064
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_9C50B3.h J
      // 03: ldc2_w 48254038475686
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2781792496811273185
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2781927155977756902
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 29: iload 8
      // 2b: ifne ee
      // 2e: ifeq e6
      // 31: goto 42
      // 34: ldc2_w -2781587578410279881
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: iload 0
      // 43: iload 8
      // 45: ifne ee
      // 48: goto 59
      // 4b: ldc2_w -2781587578410279881
      // 4e: lload 6
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifne e6
      // 5c: goto 6d
      // 5f: ldc2_w -2781587578410279881
      // 62: lload 6
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 5
      // 6f: dup
      // 70: ldc2_w -2781126447766150849
      // 73: lload 6
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/C_9C50B3.ƽ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 7a: swap
      // 7b: ldc2_w -2781126447766150849
      // 7e: lload 6
      // 80: pop2
      // 81: pop2
      // 82: getfield org/rusherhack/client/impl/C_9C50B3.ƽ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 85: ldc2_w -2781004478859874687
      // 88: lload 6
      // 8a: pop2
      // 8b: pop2
      // 8c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 8f: iload 8
      // 91: ifne d1
      // 94: goto a5
      // 97: ldc2_w -2781587578410279881
      // 9a: lload 6
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: ifne d0
      // a8: goto b9
      // ab: ldc2_w -2781587578410279881
      // ae: lload 6
      // b0: pop2
      // b1: pop2
      // b2: checkcast net/minecraft/class_151
      // b5: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b8: athrow
      // b9: bipush 3
      // ba: bipush 1
      // bb: ishr
      // bc: dup
      // bd: dup
      // be: pop2
      // bf: goto d4
      // c2: ldc2_w -2781587578410279881
      // c5: lload 6
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/impl/C_9C50B3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: bipush 0
      // d1: bipush 1
      // d2: dup
      // d3: pop2
      // d4: ldc2_w -2781110397817272535
      // d7: lload 6
      // d9: pop2
      // da: pop2
      // db: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setRainbow (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // de: pop
      // df: bipush 5
      // e0: bipush 2
      // e1: ishr
      // e2: dup
      // e3: dup
      // e4: pop2
      // e5: ireturn
      // e6: aload 5
      // e8: dload 1
      // e9: dload 3
      // ea: iload 0
      // eb: invokespecial org/rusherhack/client/impl/C_CB2D30.mouseClicked (DDI)Z
      // ee: ireturn
   }

   @Override
   public String Қ() {
      long var1 = h ^ 6402648557044L;
      short var10000 = 6252;
      long var10001 = 8947379864789371367L ^ var1;
      var10001 = -6974656472180432265L;
      return "Rainbow";
   }

   @Override
   public boolean ф() {
      long var1 = h ^ 119446432296498L;
      long var10001 = -796236106352014165L;
      var10001 = -796111938769566955L;
      return this.ƽ.isRainbow();
   }

   public C_9C50B3(PanelBase<?> var1, C_007646 var2, ColorSetting var3) {
      long var4 = h ^ 108463934719389L;
      super(var1, var2);
      this.ƽ = var3;
      short var10004 = 26521;
      long var10005 = 2720592285925979769L ^ var4;
      var10005 = -6963570444342042082L;
      String var11 = "Override";
      var10005 = -6962704990485056881L;
      EnumSetting_8D265F var8 = new EnumSetting_8D265F(this, var11, ColorSetting$RainbowMode.DEFAULT, var3);
      var10004 = 30318;
      var10005 = 1634386571758315405L ^ var4;
      var10005 = -6963341861691026310L;
      String var13 = "Offset";
      int var18 = 3 ^ 3;
      int var10007 = 1;
      long var10006 = -6962833623348421990L;
      Integer var19 = var18;
      int var20 = 5 >> 3;
      boolean var10008 = true;
      long var22 = -6962833623348421990L;
      Integer var21 = var20;
      var10007 = (int)m;
      boolean var10009 = true;
      long var24 = -6962833623348421990L;
      NumberSetting_89D3F6 var7 = new NumberSetting_89D3F6(this, var13, var19, var21, var10007, var3);
      C_2BDEC8 var10002 = new C_2BDEC8(var1, this, var8);
      long var10003 = -6962757436165450764L;
      this.addSubItem(var10002);
      C_5228D6 var10001 = new C_5228D6(var1, this, var7);
      long var10 = -6962757436165450764L;
      this.addSubItem(var10001);
   }

   static {
      h();
      long var5 = h ^ 23538750561655L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "ÂF;»õÙÕx>\u009c\u0010·\u0007\u0087Å{\u0010±RK»(h\u009d¢oVd+\u009d\u0090ûÆ è\u0007/¢ô\u0096²\rpD\u0092æQëÙu\n¼ï\u0000\u0099Vç¶Z\u0004øb\u0010 OR";
      int var13 = "ÂF;»õÙÕx>\u009c\u0010·\u0007\u0087Å{\u0010±RK»(h\u009d¢oVd+\u009d\u0090ûÆ è\u0007/¢ô\u0096²\rpD\u0092æQëÙu\n¼ï\u0000\u0099Vç¶Z\u0004øb\u0010 OR"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = b(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            i = var14;
            j = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -1959927424653050105L;
            byte[] var4 = var0.doFinal(
               new byte[]{
                  (byte)((int)(var2 >>> 56)),
                  (byte)((int)(var2 >>> 48)),
                  (byte)((int)(var2 >>> 40)),
                  (byte)((int)(var2 >>> 32)),
                  (byte)((int)(var2 >>> 24)),
                  (byte)((int)(var2 >>> 16)),
                  (byte)((int)(var2 >>> 8)),
                  (byte)((int)var2)
               }
            );
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            m = var23;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20152;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_9C50B3", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = i[var5].getBytes("ISO-8859-1");
         j[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_9C50B3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int y(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 39;
               case 2 -> 54;
               case 3 -> 15;
               case 4 -> 8;
               case 5 -> 45;
               case 6 -> 47;
               case 7 -> 46;
               case 8 -> 33;
               case 9 -> 16;
               case 10 -> 55;
               case 11 -> 59;
               case 12 -> 20;
               case 13 -> 6;
               case 14 -> 50;
               case 15 -> 7;
               case 16 -> 51;
               case 17 -> 29;
               case 18 -> 27;
               case 19 -> 52;
               case 20 -> 12;
               case 21 -> 17;
               case 22 -> 4;
               case 23 -> 9;
               case 24 -> 0;
               case 25 -> 61;
               case 26 -> 53;
               case 27 -> 22;
               case 28 -> 60;
               case 29 -> 36;
               case 30 -> 18;
               case 31 -> 48;
               case 32 -> 23;
               case 33 -> 43;
               case 34 -> 28;
               case 35 -> 38;
               case 36 -> 35;
               case 37 -> 19;
               case 38 -> 5;
               case 39 -> 49;
               case 40 -> 57;
               case 41 -> 44;
               case 42 -> 62;
               case 43 -> 34;
               case 44 -> 58;
               case 45 -> 3;
               case 46 -> 25;
               case 47 -> 32;
               case 48 -> 30;
               case 49 -> 40;
               case 50 -> 10;
               case 51 -> 42;
               case 52 -> 11;
               case 53 -> 24;
               case 54 -> 2;
               case 55 -> 13;
               case 56 -> 26;
               case 57 -> 1;
               case 58 -> 63;
               case 59 -> 56;
               case 60 -> 14;
               case 61 -> 41;
               case 62 -> 37;
               default -> 31;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      q[0] = "\u001cQ~2N1\u0000K|nT%\u0010H7\u007fP-\u0016Mm2U)\u0003O7Ĵ";
      q[1] = boolean.class;
      r[1] = "java/lang/Boolean";
      q[2] = "c} X!A\u007fg\"\u0004;Uodi\u0015?]ia3X:Y|ci'";
      q[3] = "mwY\t#VmwNU/Yw<NK/LpM\u001c\u0012\u007f";
      q[4] = "\n'N`+Q\u0016=L<1E\u0006>\u0007-5M\u0000;]`8T\f{Z+-P\f;N`\u001aK\t:[\u001d<P\u0011<G)";
      q[5] = ".\u0006,=_-2\u001c.aE9\"\u001fepA1$\u001a?=L((Z>z\u0003/(\u001a/|Zv\"\u001b%gH 5Z\b|C,$\f?RN,(\u001b%";
      q[6] = "\u0003 f&b{\b/wi\u001fc\u001b(~ ";
      q[7] = "\fW@$\u0007\u0014\u0007XQk`\u0016\u0012SQ [";
      q[8] = int.class;
      r[8] = "java/lang/Integer";
      q[9] = "\u0019\u0019Dd3t\u0005\u0003F8)`\u0015\u0000\r)-h\u0013\u0005Wd q\u001fEV#oq\u0017\u0005F&oQ\u0017\u0005F&\bu\u0013\u0006a+2d";
      q[10] = "\t\\:\bB\u007f\u0015F8TXk\u0005EsE\\c\u0003@)\bQz\u000f\u0000(O\u001ez\u0007@8J\u001eC6O3C\\C\u0012K0";
      q[11] = void.class;
      r[11] = "java/lang/Void";
      q[12] = "j-kN\u001bov7i\u0012\u0001{f4\"\u0003\u0005s`1xN\bjlq\u007f\u0005\u001dnl1kN*ui0~3\fnq6b\u0007MHd6b\u0002\u0006mH0h\u0005";
      q[13] = "JH\u0003t*\u001aVR\u0001(0\u000eFQJ94\u0006@T\u0010t9\u001fL\u0014\u0011.1\u0003V\u0014\u000b82\nFN\u0017t\u000b\fWU\b6:\u000eW";
      q[14] = "9T\u0000TGH%N\u0002\b]\\5MI\u0019YT3H\u0013T\\P&JIħ";
      q[15] = double.class;
      r[15] = "java/lang/Double";
      q[16] = "5)\u001eW^i>&\u000f\u0018?g5-\u000bB";
      q[17] = "*\\'R0^0Dn0Ĝe;H?W9[pN70";
      q[18] = "l)bU\u0013]).9\u0016oRUk;\u001f\rB'7jU\u001f;oj0M\u0016I3;z_o";
      q[19] = "y\\|Vh{!Qo\u0010\u0010\"9lwCu.\u0019AqE\u00103-Qp\u0016.x+Y\u0017";
      q[20] = "\u001a\u0019cH\u0012IVHcY~]N\u0010gI9M'J&X\f\u001e\u0016\r \u001eG#\u001a\u0019cH\u0012IVHcY~";
      q[21] = "8x\t\u0006\u007fEx4\u0011\u001d\u001dKj$ \u0007wcz%\u001ez\"Ay'\u001a\u0019v\u001a6!{J O;q\u001d\nqRjH";
      q[22] = "00\u0011\"LT=l\u001d-7}M\u0019i\u0016sm\u0000gGz^Jej\u001bvQ";
      q[23] = "\u0002\u0018F\u001dh\u001f\u0006\n\u001bG\u0002̎k\u001aKPz\u0010R\nA_?q\u0002\u0013YZcH\u0012\u0019V\u001f\u0002\u0001\u0004\u0012L\u001a<J\u0002\u001a+";
      q[24] = "&`\t2\u001e6cgRqbǥ\u001f#\u0007#\u001a('{\n0\\";
      q[25] = "pO\u001f\u0012Ym2XE\u00165#K\b\u0014\u0014\tlrD\u0007G\u0004\u000fw]\u001fJV6;NLG5";
      q[26] = "u\u0018\u0018\tF\u0017-\u0015\u000bO>N5.\u001a\u0010XE)\u000bs\u0001QN)LMJWFN";
      q[27] = "\u0011-DVn\u001aI W\u0010\u0016YG=uGwD@&P.fMK&\u0017\u0010-KCA\u0014B}ZRyLOn\u001c*";
      q[28] = ".*{bw`v$9c\u0018>\u001fw/<$q&;<o)\u0012#\"$b{+o1wo\u0018";
   }

   private static Class z(long var0, long var2) {
      Class var5 = null;
      int var4 = y(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field A(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = z(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = m(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = n(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = z(1129910864364186L, 0L);
            }
         }
      }
   }

   private static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method B(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = z(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = m(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = z(1129910864364186L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = n(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = z(1129910864364186L, 0L);
            }
         }
      }
   }

   private static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 219 && var8 != 213 && var8 != 221 && var8 != 238) {
            var11 = B(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 232) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = A(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_9C50B3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
