package org.rusherhack.client.api.render.graphic;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.rusherhack.client.impl.render.RenderImpl7;

public abstract class AbstractGraphic implements IGraphic {
   private final int Module_812EEF;
   private final int Rusherhack$43;
   private final int findstrongholdCommand;
   private final byte[] ű;
   private final int Ǜ;
   private static boolean ɂ;

   @Override
   public int getWidth() {
      return this.findstrongholdCommand;
   }

   @Override
   public int getHeight() {
      return this.Module_812EEF;
   }

   @Override
   public int getYOffset() {
      return this.Rusherhack$43;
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
         throw new IOException(RenderImpl7.C_022D("V~oekCkbzqr0vc?~j|s"));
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

      ((AbstractGraphic)var10002).findstrongholdCommand = var2;
      var8.Module_812EEF = var3;
      var8.Ǜ = var4;
      var8.Rusherhack$43 = var5;
   }

   public static void Á(boolean var0) {
      ɂ = var0;
   }

   public static boolean Rusherhack$116() {
      return ɂ;
   }

   public static boolean RusherhackImpl39() {
      boolean var0 = Rusherhack$116();
      return !var0;
   }

   static {
      if (!Rusherhack$116()) {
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
