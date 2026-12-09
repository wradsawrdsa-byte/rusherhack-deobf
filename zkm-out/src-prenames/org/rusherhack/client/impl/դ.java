package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_241;
import org.rusherhack.core.setting.Setting;

public final class դ {
   public double ɶ;
   public double Ҟ;
   private static final long a = 119529377378268L;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;

   public void Ŀ(դ var1) {
      դ var12 = var1;
      var1 = this;
      double var8 = var12.Ҟ;
      var1.Ҟ = var8;
      double var10 = var12.ɶ;
      var1.ɶ = var10;
   }

   @Override
   public String toString() {
      double var3 = this.ɶ;
      double var5 = this.Ҟ;
      return "Vec2d[" + var5 + ", " + var3 + "]";
   }

   public դ(դ var1) {
      դ var2 = var1;
      var1 = this;
      super();
      Ŀ(var2);
   }

   public դ() {
   }

   public դ բ(դ var1) {
      դ var2 = var1;
      var1 = this;
      return new դ(var1.Ҟ * var2.Ҟ, var1.ɶ * var2.ɶ);
   }

   public void ʆ(class_241 var1) {
      class_241 var12 = var1;
      դ var13 = this;
      double var8 = var12.field_1343;
      var13.Ҟ = var8;
      double var10 = var12.field_1342;
      var13.ɶ = var10;
   }

   public դ N(դ var1) {
      դ var2 = var1;
      var1 = this;
      return new դ(var1.Ҟ + var2.Ҟ, var1.ɶ + var2.ɶ);
   }

   public double Ո(դ var1) {
      դ var8 = var1;
      var1 = this;
      double var4 = var8.Ҟ - var1.Ҟ;
      double var6 = var8.ɶ - var1.ɶ;
      return Math.sqrt(var4 * var4 + var6 * var6);
   }

   @Override
   public boolean equals(Object var1) {
      Setting[] var4 = ə.ʋ();
      Object var5 = var1;
      var1 = this;
      if (var5 == var1) {
         int var10 = 3 & 5;
         return true & true;
      }

      if (var5 instanceof դ var6) {
         if (var1.Ҟ == var6.Ҟ && var1.ɶ == var6.ɶ) {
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

   public դ ʕ(double var1) {
      return П(new դ(var1, var1));
   }

   public double Ē(դ var1) {
      դ var8 = var1;
      var1 = this;
      double var4 = var8.Ҟ - var1.Ҟ;
      double var6 = var8.ɶ - var1.ɶ;
      return var4 * var4 + var6 * var6;
   }

   public double ё(double var1, double var3) {
      var1 -= this.Ҟ;
      var3 -= this.ɶ;
      return Math.sqrt(var1 * var1 + var3 * var3);
   }

   public static double ӆ(double var0, double var2, double var4, double var6) {
      var0 -= var4;
      var2 -= var6;
      return var0 * var0 + var2 * var2;
   }

   @Override
   public int hashCode() {
      long var3 = 7L;
      var3 = 31L * var3 + Double.doubleToLongBits(this.Ҟ);
      long var10000 = 31L * var3 + Double.doubleToLongBits(this.ɶ);
      int var10002 = (int)e;
      boolean var10004 = true;
      return (int)(var10000 ^ var10000 >> var10002);
   }

   public դ ʛ(double var1, double var3) {
      return N(new դ(var1, var3));
   }

   public static double Ŀ(double var0, double var2, double var4, double var6) {
      var0 -= var4;
      var2 -= var6;
      return Math.sqrt(var0 * var0 + var2 * var2);
   }

   public դ(double var1, double var3) {
      double var11 = var1;
      this.Ҟ = var11;
      double var13 = var3;
      this.ɶ = var13;
   }

   public դ П(դ var1) {
      դ var2 = var1;
      var1 = this;
      return new դ(var1.Ҟ / var2.Ҟ, var1.ɶ / var2.ɶ);
   }

   public դ ʋ(double var1) {
      return բ(new դ(var1, var1));
   }

   public double ȫ(double var1, double var3) {
      var1 -= this.Ҟ;
      var3 -= this.ɶ;
      return var1 * var1 + var3 * var3;
   }

   public void ϓ(double var1, double var3) {
      double var11 = var1;
      this.Ҟ = var11;
      double var13 = var3;
      this.ɶ = var13;
   }

   public դ(class_241 var1) {
      class_241 var2 = var1;
      դ var3 = this;
      super();
      ʆ(var2);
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
