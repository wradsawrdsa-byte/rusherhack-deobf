package org.rusherhack.client.api.feature.hud;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5348;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public abstract class ListHudElement$ListItem {
   private double C_025F;
   private final Animation Rusherhack$91;
   private boolean Վ;
   private class_2561 Module_7A6F06;
   private final ListHudElement ȥ;
   private static final long a = 29508068490544L;
   private static final long f;
   private static final long g;

   public void tick() {
      int[] var3 = HudElement.Rusherhack$67();
      class_2561 var10 = getText();
      this.Module_7A6F06 = var10;
      double var4 = Animation.get();
      Animation var10003 = shouldRemove();
      if (var3 == null) {
         if (var10003 != 0) {
            label74: {
               int var11 = 3 & 5;
               this.Վ = (var11 != 0);
               double var16;
               var10003 = (var16 = var4 - 1.0) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
               if (var3 == null) {
                  if (var10003 == 0) {
                     break label74;
                  }

                  var10003 = this.Rusherhack$91;
                  if (var3 != null) {
                     return;
                  }

                  Animation.isPlaying();
               }

               if (var10003 == 0) {
                  return;
               }
            }

            int var15 = 4 ^ 5;
            Animation.setDirection(true ^ true);
            Animation.play();
            return;
         }

         double var17;
         var10003 = (var17 = var4 - 0.0) == 0.0 ? 0 : (var17 < 0.0 ? -1 : 1);
      }

      ListHudElement$ListItem var10005;
      label85: {
         label60: {
            label59: {
               if (var3 == null) {
                  if (var10003 == 0) {
                     break label59;
                  }

                  var10003 = this.Rusherhack$91;
                  if (var3 != null) {
                     break label60;
                  }

                  Animation.isReversed();
               }

               if (var10003 == 0) {
                  if (var3 != null) {
                     break label85;
                  }

                  if (!Animation.isPlaying()) {
                     break label60;
                  }
               }
            }

            int var10004 = 3 & 4;
            boolean var10006 = true;
            Animation.setDirection((var10004 != 0));
            Animation.play();
         }

         var10005 = this;
      }

      int var14 = 3 & 4;
      boolean var10008 = true;
      int var12 = var14;
      var10005.Վ = (var12 != 0);
   }

   public abstract boolean shouldRemove();

   public class_2561 Module_9862F5() {
      int[] var3 = HudElement.Rusherhack$67();
      class_2561 var10000 = this.Module_7A6F06;
      if (var3 == null) {
         if (this.Module_7A6F06 == null) {
            class_2561 var8 = getText();
            this.Module_7A6F06 = var8;
         }

         var10000 = this.Module_7A6F06;
      }

      return var10000;
   }

   public double getWidth() {
      int[] var3 = HudElement.Rusherhack$67();
      ListHudElement$ListItem var10000 = this.C_025F;
      if (var3 == null) {
         if (this.C_025F != -1.0) {
            return this.C_025F;
         }

         var10000 = this;
         getFontRenderer();
         Module_9862F5();
         IFontRenderer.getStringWidth(class_2561.getString());
      }

      return (double)var10000;
   }

   public int getColor(int var1) {
      int[] var4 = HudElement.Rusherhack$67();
      int var5 = var1;
      ListHudElement$ListItem var6 = this;
      ListHudElement$ColorMode var10001 = (ListHudElement$ColorMode)Setting.getValue();
      ColorSetting var10002 = ListHudElement$ColorMode.equals(ListHudElement$ColorMode.STATIC);
      if (var4 == null) {
         label27:
         if (var10002 == 0) {
            ColorSetting var10003 = ColorSetting.isRainbow();
            if (var4 == null) {
               if (var10003 == 0) {
                  break label27;
               }

               var10003 = var6.this$0.color;
               int var10005 = (int)f;
               boolean var10007 = true;
               ColorSetting.getRainbowWithOffset(var5 * var10005);
            }

            return (int)var10003;
         }

         var10002 = var6.this$0.color;
         ColorSetting.getValueRGB();
      }

      return (int)var10002;
   }

   public ListHudElement getParent() {
      return this.ȥ;
   }

   @Override
   public String toString() {
      Module_9862F5();
      return ChatUtils.stripFormatting(class_2561.getString());
   }

   public void render(RenderContext var1, int var2) {
      int var16 = var2;
      ListHudElement$ListItem var17 = this;
      getFontRenderer();
      class_2561 var10004 = Module_9862F5();
      int var9 = getColor(var16);
      ListHudElement$ListItem var11 = var17;
      double var13 = 0.0;
      double var14 = IFontRenderer.drawString((class_5348)0.0, var13, (double)var11, var9);
      ((ListHudElement$ListItem)var10004).C_025F = var14;
   }

   public abstract class_2561 getText();

   public IRenderer2D getRenderer() {
      return IRenderable2D.getRenderer();
   }

   @Override
   public boolean equals(Object var1) {
      int[] var4 = HudElement.Rusherhack$67();
      Object var5 = var1;
      var1 = this;
      boolean var8 = var5 instanceof ListHudElement$ListItem;
      if (var4 == null) {
         if (var8) {
            this = (ListHudElement$ListItem)var5;
            getText();
            boolean var10002 = this.equals(getText());
            if (var4 != null) {
               return (boolean)var1;
            }

            if (var10002) {
               int var10004 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var8 = false;
         boolean var9 = true;
      }

      return var8;
   }

   public Animation getAnimation() {
      return this.Rusherhack$91;
   }

   public double getHeight() {
      getFontRenderer();
      return IFontRenderer.getFontHeight();
   }

   public IFontRenderer getFontRenderer() {
      return HudElement.getFontRenderer();
   }

   public ListHudElement$ListItem(ListHudElement var1, ListHudElement var2) {
      ListHudElement var13 = var2;
      ListHudElement$ListItem var14 = this;
      var14.this$0 = var1;
      super();
      Animation var10001 = new Animation();
      Easing var10003 = Easing.LINEAR;
      this((Boolean)Setting.getValue(), Boolean.booleanValue() ? g : 1L);
      var10001.Rusherhack$91 = var10003;
      int var10010 = 3 & 4;
      boolean var10012 = true;
      int var9 = var10010;
      var14.Վ = (var9 != 0);
      Object var10 = null;
      var14.Module_7A6F06 = (class_2561)var10;
      double var11 = -1.0;
      var14.C_025F = var11;
      var14.ȥ = var13;
      Animation.play();
   }

   private boolean Ҋ() {
      int[] var3 = HudElement.Rusherhack$67();
      if (var3 == null) {
         label55: {
            if (this.Վ) {
               BooleanSetting var10000 = this.this$0.animations;
               Boolean var10001 = (Boolean)Setting.getValue();
               boolean var10002 = Boolean.booleanValue();
               if (var3 != null) {
                  return var10002;
               }

               if (!var10002) {
                  break label55;
               }

               boolean var10003 = Animation.isPlaying();
               if (var3 != null) {
                  return (boolean)var10000;
               }

               if (!var10003) {
                  break label55;
               }
            }

            boolean var4 = true;
            return false;
         }

         boolean var10004 = true;
         return true;
      } else {
         return this.Վ;
      }
   }

   static {
      long var5 = a ^ 43515968890384L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var5 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 6149343208673314156L;
      int var11 = (int)var7.doFinal(new byte[]{(byte)(var9 >>> 56), (byte)(var9 >>> 48), (byte)(var9 >>> 40), (byte)(var9 >>> 32), (byte)(var9 >>> 24), (byte)(var9 >>> 16), (byte)(var9 >>> 8), (byte)var9});
      long var14 = (((Object[])var11)[0] & 255L) << 56 | (((Object[])var11)[1] & 255L) << 48 | (((Object[])var11)[2] & 255L) << 40 | (((Object[])var11)[3] & 255L) << 32 | (((Object[])var11)[4] & 255L) << 24 | (((Object[])var11)[5] & 255L) << 16 | (((Object[])var11)[6] & 255L) << 8 | ((Object[])var11)[7] & 255L;
      int var10001 = -1;
      f = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5134723967622287858L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      var10001 = -1;
      g = var16;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
