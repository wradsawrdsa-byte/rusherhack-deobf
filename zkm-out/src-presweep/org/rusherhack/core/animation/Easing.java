package org.rusherhack.core.animation;

import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.RusherhackImpl38;

public enum Easing implements Function<Double, Double> {
   BEZIER_CURVE,
   SINE_PULSE,
   EASE_IN_OUT,
   LINEAR,
   EASE_IN,
   EASE_OUT;

   private final Function<Double, Double> Ә;
   private static final long a = 107878523831201L;
   private static final long b;

   private static Easing[] BindSetting$2() {
      int var10000 = (int)b;
      int var10002 = 1;
      Easing[] var0 = new Easing[var10000];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var0[var10002] = LINEAR;
      var10004 = 4 ^ 5;
      var0[4 ^ 5] = EASE_IN;
      boolean var4 = true;
      var0[2] = EASE_OUT;
      var4 = true;
      var0[3] = EASE_IN_OUT;
      var4 = true;
      var0[4] = BEZIER_CURVE;
      var4 = true;
      var0[5] = SINE_PULSE;
      return var0;
   }

   Easing(Function<Double, Double> var3) {
      Function var4 = var3;
      var3 = this;
      this(var1, var2);
      var3.Ә = var4;
   }

   public Double apply(Double var1) {
      Double var2 = var1;
      return (Double)Function.apply(var2);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 97778381376426L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -2321953201489981344L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      b = var16;
      String var17 = RusherhackImpl38.U("SoQc^t");
      int var23 = 2 & 5;
      int var10005 = 1;
      LINEAR = new Easing(Easing::lambda$static$0);
      String var18 = DrawMode.$("BETAXMI");
      var10005 = 2 ^ 3;
      EASE_IN = new Easing(var0x -> {
         double var10000x = 1.0;
         return var0x - Math.cos(Double.doubleValue() * Math.PI / 2.0);
      });
      String var19 = RusherhackImpl38.U("ZgLc@iJr");
      boolean var25 = true;
      EASE_OUT = new Easing(var0x -> Math.sin(Double.doubleValue() * Math.PI / 2.0));
      String var20 = DrawMode.$("BETAXMI[HQS");
      var25 = true;
      EASE_IN_OUT = new Easing(var0x -> {
         double var10000x = Math.PI;
         return -(Math.cos(var0x * Double.doubleValue()) - 1.0) / 2.0;
      });
      String var21 = RusherhackImpl38.U("]cEoZt@eJtIc");
      var25 = true;
      BEZIER_CURVE = new Easing(var0x -> {
         double var10000x = -1.0;
         double var10001x = var0x + Math.sqrt(-Double.doubleValue() + 1.0);
         return var10001x * var10001x;
      });
      String var22 = DrawMode.$("WNJB[WQKWB");
      var25 = true;
      SINE_PULSE = new Easing(var0x -> (Math.sin((Double.doubleValue() - 0.5) * Math.PI * 3.0) + 1.0) / 2.0);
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
