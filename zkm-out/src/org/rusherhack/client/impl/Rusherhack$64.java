package org.rusherhack.client.impl;

import java.awt.Color;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Rusherhack$64 extends ElementBaseImpl {
   public final Window Module_B25C0B;
   private static final long keyCodec = 10854338552468L;
   private static final long c;

   @Override
   public boolean Rusherhack() {
      int[] var3 = member_0468.l();
      if (!Window.isHidden()) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public void Module_CC334E() {
      int[] var3 = member_0468.l();
      int var10002;
      if (!Window.isHidden()) {
         var10002 = 3 >> 1;
         int var10004 = 3 >> 1;
      } else {
         var10002 = 0;
         boolean var4 = true;
      }

      Window.setHidden((var10002 != 0));
      RusherHackAPI.schedule(() -> {
         org.rusherhack.client.RusherhackImpl49.FileOutput$2();
         member_01F1.moveToTop(this.Module_B25C0B);
      });
   }

   public Rusherhack$64(RusherhackImpl12 var1, RusherhackImpl12 var2, Window var3) {
      Window var4 = var3;
      Rusherhack$64 var5 = this;
      var5.member_018F = var1;
      this(var2);
      var5.Module_B25C0B = var4;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      int[] var8 = member_0468.l();
      Rusherhack$64 var38 = this;
      IRenderer2D var39 = ElementBaseImpl.getRenderer();
      IFontRenderer var3 = ElementBaseImpl.getFontRenderer();
      Matrix3x2fStack var37 = RenderContext.pose();
      double var9 = ElementBase.getX();
      double var11 = ElementBase.getY();
      getWidth();
      double var13 = getHeight();
      double var15 = RusherhackImpl12.Module_7A6F06();
      double var17 = var9 + RusherhackImpl12.PanelItemBaseImpl(var38.member_018F);
      double var19 = var11 + RusherhackImpl12.member_03E0(var38.member_018F);
      if (!Window.renderIcon(var17, var19, var15, var15)) {
         IRenderer2D.drawRectangle(
            (double)org.rusherhack.client.RusherhackImpl49.EventCancellable$4,
            (double)org.rusherhack.client.RusherhackImpl49.method_0537(),
            (double)C_04A0.getWindowsTheme(),
            (double)ITheme.getPrimaryColor(),
            ColorUtils.brightness(Color.getRGB(), 0.5F)
         );
         double var25 = var15;
         double var27 = var15;
         double var29 = var19;
         double var31 = var17;
         IRenderer2D.drawGraphicRectangle(RusherhackImpl3.Game$6, var31, var29, var27, var25);
      }

      Matrix3x2fStack.pushMatrix();
      float var10012 = (float)(var9 + var15 + 5.0);
      Matrix3x2fStack.translate((float)var11, (float)(var13 + (var3 - IFontRenderer.getFontHeight() * 0.8) / 2.0));
      Matrix3x2fStack.scale(0.8F, 0.8F);
      String var10019 = Window.getDisplayName();
      boolean var10024 = true;
      int var32 = -1;
      double var34 = 0.0;
      double var36 = 0.0;
      IFontRenderer.drawString(var10019, var36, var34, var32);
      Matrix3x2fStack.popMatrix();
      if (var8 == null) {
         Setting.member_01EC(!Setting.member_0509());
      }
   }

   @Override
   public double getHeight() {
      int var10000 = (int)c;
      boolean var10002 = true;
      int var10001 = RusherhackImpl12.member_042D(this.member_018F);
      boolean var10004 = true;
      return var10000 + var10001 * 2;
   }

   @Override
   public double getWidth() {
      return RusherhackImpl12.member_0561();
   }

   static {
      long var0 = keyCodec ^ 87333166076923L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -5751082440884008886L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
