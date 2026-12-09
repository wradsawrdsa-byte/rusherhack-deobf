package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;

public final class ʎ extends ҿ<ó> {
   private final List<ó> ʃ;
   private final Ǯ Ҥ;
   private static final long b = 21351292874250L;
   private static final long f;

   @Override
   public IFontRenderer getFontRenderer() {
      org.rusherhack.client.џ.Է();
      Ҡ.getClickGuiHandler();
      return PanelHandlerBase.getFontRenderer();
   }

   @Override
   public void ӣ(boolean var1) {
      ʎ var2 = this;
      int var10003 = 3 & 5;
      var2.ӣ(true & true);
   }

   @Override
   public List<ó> ϵ() {
      return this.ʃ;
   }

   @Override
   public boolean charTyped(char var1) {
      char var2 = var1;
      ʎ var3 = this;
      return var3.charTyped(var2);
   }

   @Override
   public IRenderer2D getRenderer() {
      org.rusherhack.client.џ.Է();
      Ҡ.getClickGuiHandler();
      return IRenderable2D.getRenderer();
   }

   @Override
   public Color þ() {
      org.rusherhack.client.џ.Է();
      Ҡ.getClickGuiTheme();
      return ITheme.getPrimaryColor();
   }

   @Override
   public double getScale() {
      RusherHackAPI.getThemeManager();
      IThemeManager.getClickGuiHandler();
      return ElementHandlerBase.getScale();
   }

   public ʎ(int var1) {
      ʎ var5 = this;
      this(var1);
      var5.ʃ = new ArrayList<>();
      var5.Ҥ = new Ǯ(var5);
      Ѩ.l();
      org.rusherhack.client.џ.Է();
      Ҡ.getClickGuiHandler();
      List var10004 = PanelHandlerBase.getElements();
      Iterator var8 = List.iterator();
      List var4 = var10004;

      while (true) {
         if (Iterator.hasNext()) {
            ElementBase var6;
            ElementBase var10006 = var6 = (ElementBase)Iterator.next();
            if (var4 != null) {
               boolean var9 = var10006 instanceof ð;
               if (var4 == null) {
                  break;
               }

               if (!var9) {
                  continue;
               }

               var10006 = var6;
            }

            var6 = (ð)var10006;
            List.add(new ɫ(var5, var6));
            if (var4 != null) {
               continue;
            }
         }

         List.add(new Ԇ(var5, var5));
         break;
      }
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int[] var6 = Ѩ.l();
      int var7 = var3;
      ʎ var8 = this;
      int var10001 = (int)f;
      boolean var10003 = true;
      if (var1 == var10001) {
         var10003 = true;
         if ((var7 & 2) != 0) {
            int var9 = 4 ^ 5;
            ΰ();
            var10003 = true;
            return (boolean)var8;
         }
      }

      boolean var10002 = true;
      return false;
   }

   public void ΰ() {
      int[] var3 = Ѩ.l();
      ʎ var4 = this;
      org.rusherhack.client.џ.Է();
      PanelHandlerBase var5;
      if (var3 == null || (var5 = Ҡ.getClickGuiHandler()) instanceof Î) {
         Î.У(var4.Ҥ);
         int var10006 = 2 ^ 3;
         Ӳ.ԃ(true ^ true);
      }
   }

   static {
      long var0 = b ^ 120410450633459L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -7116630482906967267L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
