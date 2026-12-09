package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public abstract class TextHudElement extends HudElement {
   private final ColorSetting Ѝ;
   private final BooleanSetting TextHudElementImpl3;
   private final BooleanSetting ѿ;
   private final ColorSetting Ӄ;
   public static final double PADDING = 1.0;
   private double Module_249EE9;
   private final boolean ҫ;
   private static final Map n = new HashMap(13);

   @Override
   public double getHeight() {
      HudElement.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public TextHudElement(String var1, boolean var2) {
      label21: {
         boolean var12 = var2;
         TextHudElement var13 = this;
         this(var1);
         double var10 = 0.0;
         var13.Module_249EE9 = var10;
         String var10004 = DispatchException.$("))\u0006)\u0018");
         int var10008 = 1;
         boolean var10009 = true;
         boolean var10011 = true;
         new TextHudElement$1(var13, var10004, new Color(255, 255, 255));
         ColorSetting var10002 = ColorSetting.setVisibility(() -> {
            int[] var2x = HudElement.Rusherhack$67();
            RusherHackAPI.getHudManager();
            if (!IHudManager.isThemeColorSynced()) {
               int var3 = 3 & 5;
               return true & true;
            } else {
               boolean var10003x = true;
               return false;
            }
         });
         int var10003 = 3 & 4;
         int var10005 = 1;
         var10002.Ѝ = ColorSetting.setAlphaAllowed((var10003 != 0));
         HudElement.Rusherhack$67();
         String var10007 = RusherhackImpl31.p("\u000e+ /.");
         int var10010 = 3 & 5;
         var13.ѿ = new BooleanSetting(var10007, true & true);
         var10007 = DispatchException.$("))\u0006)\u0018");
         var10010 = 5 >> 3;
         boolean var10012 = true;
         boolean var10013 = true;
         int var10014 = 1;
         TextHudElement$2 var14 = new TextHudElement$2(var13, var10007, new Color(var10010, 100, 255));
         ColorSetting var15 = ColorSetting.setVisibility(() -> {
            int[] var2x = HudElement.Rusherhack$67();
            RusherHackAPI.getHudManager();
            if (!IHudManager.isThemeColorSynced()) {
               int var3 = 5 >> 2;
               return (5 >> 2 != 0);
            } else {
               boolean var10003x = true;
               return false;
            }
         });
         int var10006 = 3 & 4;
         var10008 = true;
         var15.Ӄ = ColorSetting.setAlphaAllowed((var10006 != 0));
         TextHudElement$2 var5 = var14;
         var10005 = 5 >> 2;
         String var36 = RusherhackImpl31.p("\u0001%.%,");
         var10014 = 3 >> 1;
         var13.TextHudElementImpl3 = new BooleanSetting(var36, Boolean.valueOf((3 >> 1 != 0)));
         var13.ҫ = var12;
         boolean var21 = true;
         Setting[] var17 = new Setting[var10005];
         boolean var22 = true;
         int var23 = 2 & 5;
         var10009 = true;
         var17[var23] = var13.Ѝ;
         IFeatureConfigurable.registerSettings(var17);
         if (var5 == null) {
            if (!var13.ҫ) {
               break label21;
            }

            var10008 = true;
            Setting[] var18 = new Setting[2];
            var10008 = true;
            var10008 = 3 & 4;
            int var33 = 1;
            var18[var10008] = var13.Ӄ;
            var33 = 2 ^ 3;
            var18[2 ^ 3] = var13.TextHudElementImpl3;
            Setting.addSubSettings(var18);
         }

         var10008 = 5 >> 2;
         Setting[] var19 = new Setting[5 >> 2];
         int var29 = 1;
         var29 = 2 & 5;
         boolean var35 = true;
         var19[var29] = var13.ѿ;
         IFeatureConfigurable.registerSettings(var19);
      }

      if (Setting.ԉ()) {
         HudElement.Rusherhack$111(new int[3]);
      }
   }

   public abstract String getText();

   public String getLabel() {
      return HudElement.getName();
   }

   public TextHudElement(String var1) {
      String var2 = var1;
      TextHudElement var3 = this;
      int var10004 = 3 >> 1;
      this(var2, (3 >> 1 != 0));
   }

   @Override
   public boolean shouldUpdateAlignment() {
      int var10002 = 4 ^ 5;
      return true ^ true;
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      TextHudElement var28 = this;
      Object var9 = 1.0;
      int[] var8 = HudElement.Rusherhack$67();
      if (var8 == null && var28.ҫ && var8 == null) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            HudElement.getFontRenderer();
            getLabel();
            Object _unused = (Boolean)Setting.getValue() + (Boolean.booleanValue() ? DispatchException.$("|J") : RusherhackImpl31.p("b"));
            ColorSetting var10010 = var28.Ӄ;
            int var15 = ColorSetting.getValueRGB();
            ColorSetting var17 = var10010;
            double var19 = 1.0;
            var9 = IFontRenderer.drawString((String)var9, var19, (double)var17, var15);
         }
      }

      String var10004;
      Object var10005;
      label38: {
         String var27 = getText();
         HudElement.getFontRenderer();
         var10004 = var27;
         if (var8 == null) {
            if (var27 != null) {
               var10004 = var27;
               var10005 = var9;
               break label38;
            }

            var10004 = DispatchException.$("(\u001f*\u0006");
         }

         var10005 = var9;
      }

      ColorSetting var10007 = var28.Ѝ;
      int var20 = ColorSetting.getValueRGB();
      ColorSetting var22 = var10007;
      double var24 = 1.0;
      double var25 = IFontRenderer.drawString((String)var10005, var24, (double)var22, var20) + 1.0;
      ((TextHudElement)var10004).Module_249EE9 = var25;
   }

   @Override
   public double getWidth() {
      int[] var3 = HudElement.Rusherhack$67();
      if (Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         return this.Module_249EE9;
      }

      HudElement.getFontRenderer();
      return IFontRenderer.getStringWidth(HudElement.getDisplayName());
   }

   static {
      boolean var10000 = true;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
