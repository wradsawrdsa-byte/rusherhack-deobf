package org.rusherhack.client.api.render.graphic;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.rusherhack.client.impl.render.ɭ;

public abstract class AbstractGraphic implements IGraphic {
   private final int ɻ;
   private final int ռ;
   private final int ɒ;
   private final byte[] ű;
   private final int Ǜ;
   private static boolean ɂ;

   @Override
   public int getWidth() {
      return this.ɒ;
   }

   @Override
   public int getHeight() {
      return this.ɻ;
   }

   @Override
   public int getYOffset() {
      return this.ռ;
   }

   @Override
   public InputStream openInputStream() {
      return new ByteArrayInputStream(this.ű);
   }

   @Override
   public int getXOffset() {
      return this.Ǜ;
   }

   public AbstractGraphic(InputStream var1, int var2, int var3, int var4, int var5) {
      AbstractGraphic var8 = this;
      super();
      if (var1 == null) {
         throw new IOException(ɭ.ȭ("V~oekCkbzqr0vc?~j|s"));
      }

      InputStream var12 = var1;

      Object var10002;
      try {
         var10002 = var1.ű = InputStream.readAllBytes();
      } catch (Throwable var11) {
         if (var12 != null) {
            try {
               InputStream.close();
               throw var12;
            } catch (Throwable var10) {
               Throwable.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var12 != null) {
         var10002 = var12;
         InputStream.close();
      }

      ((AbstractGraphic)var10002).ɒ = var2;
      var8.ɻ = var3;
      var8.Ǜ = var4;
      var8.ռ = var5;
   }

   public static void Á(boolean var0) {
      ɂ = var0;
   }

   public static boolean ԝ() {
      return ɂ;
   }

   public static boolean Ⱦ() {
      boolean var0 = ԝ();
      return !var0;
   }

   static {
      if (!ԝ()) {
         Á(true);
      }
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
