package org.rusherhack.client;

import java.util.HashMap;
import java.util.Map;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.IdentifierException;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;

public class AutoCloseableImpl implements AutoCloseable {
   public static int Module_AEAE70;
   public Identifier RusherhackImpl5;
   public int C_0258;
   public int member_022B;
   public DynamicTexture C_0455;
   private static int[] C_0254;
   private static final long elementCodec = 69072698731250L;
   private static final Map e = new HashMap(13);

   static {
      int[] var10000 = new int[3];
      Module_53B461(var10000);
      int var0 = 3 >> 2;
      boolean var10002 = true;
      Module_AEAE70 = var0;
   }

   public DynamicTexture method_0511() {
      return this.C_0455;
   }

   public AutoCloseableImpl() {
      int var10001 = 3 & 4;
      int var10003 = 3 >> 2;
      super();
      Object var7 = null;
      this.C_0455 = (DynamicTexture)var7;
      Object var8 = null;
      this.RusherhackImpl5 = (Identifier)var8;
      boolean var10005 = true;
      int var9 = var10003;
      this.member_022B = var9;
      boolean var11 = true;
      int var10 = var10001;
      this.C_0258 = var10;
   }

   public int member_04DD() {
      return this.C_0258;
   }

   public Identifier method_0438() {
      return this.RusherhackImpl5;
   }

   public void ArgImpl7(NativeImage var1) {
      long var2 = elementCodec ^ 135768501333948L;
      int[] var4 = Rusherhack$42();
      AutoCloseableImpl var5 = this;
      AutoCloseableImpl var10000 = var5;
      if (var4 != null) {
         if (var5.C_0455 != null) {
            DynamicTexture.close();
         }

         var10000 = var5;
      }

      int var10002 = 3 >> 2;
      Object var10;
      Object var10004 = var10 = null;
      var5.RusherhackImpl5 = (Identifier)var10;
      Object var11 = var10004;
      var5.C_0455 = (DynamicTexture)var11;
      var10004 = true;
      int var12;
      int var10001 = var12 = var10002;
      var5.C_0258 = var12;
      int var13 = var10001;
      var10000.member_022B = var13;
      if (var4 != null) {
         if (var1 == null) {
            return;
         }

         int var14 = NativeImage.getWidth();
         ((AutoCloseableImpl)var1).member_022B = var14;
         int var15 = NativeImage.getHeight();
         var5.C_0258 = var15;
      }

      int var21 = Module_AEAE70;
      Module_AEAE70 += 3 >> 1;
      String var20 = "rusherhack-dynamic-texture/" + var21;
      int var22 = 646;
      long var23 = 166047815760168094L ^ var2;
      int var10011 = 3 & 5;
      DynamicTexture var16 = new DynamicTexture(var20, var5.member_022B, var5.C_0258, true & true);
      var5.C_0455 = var16;
      String var17 = var20;
      Identifier var18 = Identifier.fromNamespaceAndPath("rusherhack", var17);
      var5.RusherhackImpl5 = var18;
      Minecraft.getTextureManager();
      DynamicTexture var19 = var5.C_0455;
      TextureManager.register(var5.RusherhackImpl5, var19);
      DynamicTexture.setPixels(var1);
      DynamicTexture.upload();
   }

   @Override
   public void close() {
      int[] var3 = Rusherhack$42();
      AutoCloseableImpl var10000 = this;
      if (var3 != null) {
         if (this.C_0455 != null) {
            DynamicTexture.close();
         }

         var10000 = this;
      }

      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var8;
      int var10001 = var8 = var10002;
      var10000.C_0258 = var8;
      int var9 = var10001;
      var10000.member_022B = var9;
   }

   public int member_0500() {
      return this.member_022B;
   }

   public static void Module_53B461(int[] var0) {
      C_0254 = var0;
   }

   public static int[] Rusherhack$42() {
      return C_0254;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
