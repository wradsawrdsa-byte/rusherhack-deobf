package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_241;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$103 {
   public double Module_8A8ADC;
   public double member_049E;
   private static final long a = 119529377378268L;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   public void member_013F(Rusherhack$103 var1) {
      Rusherhack$103 var12 = var1;
      var1 = this;
      double var8 = var12.member_049E;
      var1.member_049E = var8;
      double var10 = var12.Module_8A8ADC;
      var1.Module_8A8ADC = var10;
   }

   @Override
   public String toString() {
      double var3 = this.Module_8A8ADC;
      double var5 = this.member_049E;
      return "Vec2d[" + var5 + ", " + var3 + "]";
   }

   public Rusherhack$103(Rusherhack$103 var1) {
      Rusherhack$103 var2 = var1;
      var1 = this;
      super();
      member_013F(var2);
   }

   public Rusherhack$103() {
   }

   public Rusherhack$103 Rusherhack$96(Rusherhack$103 var1) {
      Rusherhack$103 var2 = var1;
      var1 = this;
      return new Rusherhack$103(var1.member_049E * var2.member_049E, var1.Module_8A8ADC * var2.Module_8A8ADC);
   }

   public void ColorSetting$8(class_241 var1) {
      class_241 var12 = var1;
      Rusherhack$103 var13 = this;
      double var8 = var12.field_1343;
      var13.member_049E = var8;
      double var10 = var12.field_1342;
      var13.Module_8A8ADC = var10;
   }

   public Rusherhack$103 N(Rusherhack$103 var1) {
      Rusherhack$103 var2 = var1;
      var1 = this;
      return new Rusherhack$103(var1.member_049E + var2.member_049E, var1.Module_8A8ADC + var2.Module_8A8ADC);
   }

   public double member_0548(Rusherhack$103 var1) {
      Rusherhack$103 var8 = var1;
      var1 = this;
      double var4 = var8.member_049E - var1.member_049E;
      double var6 = var8.Module_8A8ADC - var1.Module_8A8ADC;
      return Math.sqrt(var4 * var4 + var6 * var6);
   }

   @Override
   public boolean equals(Object var1) {
      Setting[] var4 = Rusherhack$6.member_028B();
      Object var5 = var1;
      var1 = this;
      if (var5 == var1) {
         int var10 = 3 & 5;
         return true & true;
      }

      if (var5 instanceof Rusherhack$103 var6) {
         if (var1.member_049E == var6.member_049E && var1.Module_8A8ADC == var6.Module_8A8ADC) {
            int var9 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var8 = true;
            return false;
         }
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public Rusherhack$103 Module_940F2C(double var1) {
      return member_041F(new Rusherhack$103(var1, var1));
   }

   public double member_0112(Rusherhack$103 var1) {
      Rusherhack$103 var8 = var1;
      var1 = this;
      double var4 = var8.member_049E - var1.member_049E;
      double var6 = var8.Module_8A8ADC - var1.Module_8A8ADC;
      return var4 * var4 + var6 * var6;
   }

   public double member_0451(double var1, double var3) {
      var1 -= this.member_049E;
      var3 -= this.Module_8A8ADC;
      return Math.sqrt(var1 * var1 + var3 * var3);
   }

   public static double ColorSetting$5(double var0, double var2, double var4, double var6) {
      var0 -= var4;
      var2 -= var6;
      return var0 * var0 + var2 * var2;
   }

   @Override
   public int hashCode() {
      long var3 = 7L;
      var3 = 31L * var3 + Double.doubleToLongBits(this.member_049E);
      long var10000 = 31L * var3 + Double.doubleToLongBits(this.Module_8A8ADC);
      int var10002 = (int)e;
      boolean var10004 = true;
      return (int)(var10000 ^ var10000 >> var10002);
   }

   public Rusherhack$103 Game$4(double var1, double var3) {
      return N(new Rusherhack$103(var1, var3));
   }

   public static double member_013F(double var0, double var2, double var4, double var6) {
      var0 -= var4;
      var2 -= var6;
      return Math.sqrt(var0 * var0 + var2 * var2);
   }

   public Rusherhack$103(double var1, double var3) {
      double var11 = var1;
      this.member_049E = var11;
      double var13 = var3;
      this.Module_8A8ADC = var13;
   }

   public Rusherhack$103 member_041F(Rusherhack$103 var1) {
      Rusherhack$103 var2 = var1;
      var1 = this;
      return new Rusherhack$103(var1.member_049E / var2.member_049E, var1.Module_8A8ADC / var2.Module_8A8ADC);
   }

   public Rusherhack$103 member_028B(double var1) {
      return Rusherhack$96(new Rusherhack$103(var1, var1));
   }

   public double member_022B(double var1, double var3) {
      var1 -= this.member_049E;
      var3 -= this.Module_8A8ADC;
      return var1 * var1 + var3 * var3;
   }

   public void ResizeableWindowImpl3(double var1, double var3) {
      double var11 = var1;
      this.member_049E = var11;
      double var13 = var3;
      this.Module_8A8ADC = var13;
   }

   public Rusherhack$103(class_241 var1) {
      class_241 var2 = var1;
      Rusherhack$103 var3 = this;
      super();
      ColorSetting$8(var2);
   }

   static {
      long var16 = a ^ 131386196259758L;
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var16 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var13 = -2270136219334017889L;
      int var15 = (int)var11.doFinal(new byte[]{(byte)(var13 >>> 56), (byte)(var13 >>> 48), (byte)(var13 >>> 40), (byte)(var13 >>> 32), (byte)(var13 >>> 24), (byte)(var13 >>> 16), (byte)(var13 >>> 8), (byte)var13});
      long var21 = (((Object[])var15)[0] & 255L) << 56 | (((Object[])var15)[1] & 255L) << 48 | (((Object[])var15)[2] & 255L) << 40 | (((Object[])var15)[3] & 255L) << 32 | (((Object[])var15)[4] & 255L) << 24 | (((Object[])var15)[5] & 255L) << 16 | (((Object[])var15)[6] & 255L) << 8 | ((Object[])var15)[7] & 255L;
      int var10001 = -1;
      e = var21;
      h = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "\u009b³\u009b\u0001®\u0083Ê¡\u009dèQ}\u0093\u0092®åÑèh\u001e\u009cbï\u009f";
      int var5 = "\u009b³\u009b\u0001®\u0083Ê¡\u009dèQ}\u0093\u0092®åÑèh\u001e\u009cbï\u009f".length();
      int var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var24 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      f = var6;
      g = new Long[3];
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
