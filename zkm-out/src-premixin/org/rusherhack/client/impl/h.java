package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.KeyMapping;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class h extends ResizeableHudElement {
   private final BooleanSetting member_04E2;
   private final BooleanSetting member_04CA;
   private final ColorSetting GlobalsImpl9;
   private static final Map p = new HashMap(13);

   @Override
   public double getHeight() {
      return 129.0;
   }

   private int member_04C2(KeyMapping var1) {
      Setting[] var4 = method_0425.Rusherhack$110();
      return KeyMapping.isDown() ? 2097152000 : 838860800;
   }

   public h() {
      super(CommandProcessingSink.$("\u0002\u00140\u0002=\u0003&\u001a,\u0002"));
      String var10004 = MathUtils.$("esJsT");
      int var10007 = 3 >> 2;
      boolean var10009 = true;
      boolean var10010 = true;
      boolean var10011 = true;
      new ColorSetting$7(this, var10004, new Color(var10007, 100, 255));
      ColorSetting var10002 = ColorSetting.setVisibility(() -> {
         Setting[] var2x = method_0425.Rusherhack$110();
         RusherHackAPI.getHudManager();
         if (!IHudManager.isThemeColorSynced()) {
            int var3x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      var10002.GlobalsImpl9 = ColorSetting.setAlphaAllowed((var10003 != 0));
      var10003 = 3;
      String var8 = CommandProcessingSink.$("\u0004\u001e<\u0002,3<\u0005=\u001e'\u0002");
      int var10013 = 3 >> 1;
      this.member_04CA = new BooleanSetting(var8, Boolean.valueOf((3 >> 1 != 0)));
      String var7 = MathUtils.$("ulG\u007fC^ShRsH");
      int var10012 = 3 & 5;
      this.member_04E2 = new BooleanSetting(var7, true & true);
      HudElement.setDescription(
         CommandProcessingSink.$(
            "\u001a\u0019&\u0006:Q>\u0019(\u0005i\u001c&\u0007,\u001c,\u001f=Q\"\u00140\u0002i\u0010;\u0014i\u0013,\u0018'\u0016i\u0001;\u0014:\u0002,\u0015"
         )
      );
      int var10006 = 1;
      Setting[] var2 = new Setting[this];
      var10006 = true;
      var10006 = 3 >> 2;
      int var10008 = 1;
      var2[var10006] = this.GlobalsImpl9;
      var10008 = 3 >> 1;
      var2[3 >> 1] = this.member_04CA;
      boolean var6 = true;
      var2[2] = this.member_04E2;
      IFeatureConfigurable.registerSettings(var2);
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      h var51 = this;
      Setting[] var10000 = method_0425.Rusherhack$110();
      int var10001 = 3;
      boolean var10003 = true;
      Setting[] var8 = var10000;
      double var9 = (getWidth() - 12.0) / 3.0;
      IRenderer2D var50 = IRenderable2D.getRenderer();
      IFontRenderer var52 = HudElement.getFontRenderer();
      int var3 = ColorSetting.getValueRGB();
      Boolean var10005 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         String var53 = MathUtils.$("jQd");
         String var10007 = "=\u00043";
         IRenderer2D.drawRectangle(3.0, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyAttack));
         CommandProcessingSink.$((String)3.0);
         double var10010 = 3.0 + var9 / 2.0;
         Object var10011 = var52 - IFontRenderer.getStringWidth(MathUtils.$("jQd")) / 2.0;
         double var10012 = 3.0 + var9 / 2.0;
         double var10013 = var52 - IFontRenderer.getFontHeight() / 2.0;
         int var15 = var3;
         double var17 = var10013;
         double var19 = var10012;
         IFontRenderer.drawString((String)var10011, var19, var17, var15);
      }

      label35: {
         label39: {
            KeyMapping.getTranslatedKeyMessage();
            String var54 = Component.getString();
            double var59 = 6.0 + var9;
            IRenderer2D.drawRectangle(3.0, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyUp));
            double var60 = 6.0 + var9 + var9 / 2.0;
            Object var10014 = var52 - IFontRenderer.getStringWidth(var54) / 2.0;
            double var10015 = 3.0 + var9 / 2.0;
            double var10016 = var52 - IFontRenderer.getFontHeight() / 2.0;
            int var20 = var3;
            double var22 = var10016;
            double var24 = var10015;
            IFontRenderer.drawString((String)var10014, var24, var22, var20);
            Boolean var61 = (Boolean)Setting.getValue();
            KeyMapping var62 = Boolean.booleanValue();
            if (var8 == null) {
               if (var62 != false) {
                  String var55 = CommandProcessingSink.$("#\u00043");
                  String var63 = "tQd";
                  Object var10018 = 9.0 + var9 * 2.0;
                  IRenderer2D.drawRectangle(3.0, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyUse));
                  MathUtils.$((String)var10018);
                  double var10019 = 9.0 + var9 * 2.0 + var9 / 2.0;
                  Object var10020 = var52 - IFontRenderer.getStringWidth(CommandProcessingSink.$("#\u00043")) / 2.0;
                  double var10021 = 3.0 + var9 / 2.0;
                  double var10022 = var52 - IFontRenderer.getFontHeight() / 2.0;
                  int var25 = var3;
                  double var27 = var10022;
                  double var29 = var10021;
                  IFontRenderer.drawString((String)var10020, var29, var27, var25);
               }

               var62 = Globals.mc.options.keyLeft;
               KeyMapping.getTranslatedKeyMessage();
               String var56 = Component.getString();
               double var66 = 3.0;
               IRenderer2D.drawRectangle(6.0 + var9, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyLeft));
               double var68 = 3.0 + var9 / 2.0;
               Object var70 = var52 - IFontRenderer.getStringWidth(var56) / 2.0;
               double var10023 = 6.0 + var9 + var9 / 2.0;
               double var10024 = var52 - IFontRenderer.getFontHeight() / 2.0;
               int var30 = var3;
               double var32 = var10024;
               double var34 = var10023;
               IFontRenderer.drawString((String)var70, var34, var32, var30);
               KeyMapping.getTranslatedKeyMessage();
               String var57 = Component.getString();
               double var10028 = 6.0 + var9;
               IRenderer2D.drawRectangle(6.0 + var9, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyDown));
               double var10029 = 6.0 + var9 + var9 / 2.0;
               Object var10030 = var52 - IFontRenderer.getStringWidth(var57) / 2.0;
               double var10031 = 6.0 + var9 + var9 / 2.0;
               double var10032 = var52 - IFontRenderer.getFontHeight() / 2.0;
               int var35 = var3;
               double var37 = var10032;
               double var39 = var10031;
               IFontRenderer.drawString((String)var10030, var39, var37, var35);
               KeyMapping.getTranslatedKeyMessage();
               String var58 = Component.getString();
               double var10036 = 9.0 + var9 * 2.0;
               IRenderer2D.drawRectangle(6.0 + var9, var9, var9, (double)var51, member_04C2(Globals.mc.options.keyRight));
               double var10037 = 9.0 + var9 * 2.0 + var9 / 2.0;
               Object var10038 = var52 - IFontRenderer.getStringWidth(var58) / 2.0;
               double var10039 = 6.0 + var9 + var9 / 2.0;
               double var10040 = var52 - IFontRenderer.getFontHeight() / 2.0;
               int var40 = var3;
               double var42 = var10040;
               double var44 = var10039;
               IFontRenderer.drawString((String)var10038, var44, var42, var40);
               if (var8 != null) {
                  break label39;
               }

               Boolean var72 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var62 == false) {
               break label35;
            }

            MathUtils.$("uLg_c");
         }

         String var64 = "\"\u00190\n4";
         IRenderer2D.drawRectangle(9.0 + var9 * 2.0, var9 * 3.0 + 6.0, var9, (double)var51, member_04C2(Globals.mc.options.keyJump));
         CommandProcessingSink.$((String)3.0);
         double var65 = 3.0 + (var9 * 3.0 + 6.0) / 2.0;
         Object var67 = var52 - IFontRenderer.getStringWidth(MathUtils.$("uLg_c")) / 2.0;
         double var69 = 9.0 + var9 * 2.0 + var9 / 2.0;
         double var71 = var52 - IFontRenderer.getFontHeight() / 2.0;
         int var45 = var3;
         double var47 = var71;
         double var49 = var69;
         IFontRenderer.drawString((String)var67, var49, var47, var45);
      }

      if (Setting.member_0509()) {
         method_0425.method_0511(new Setting[2]);
      }
   }

   @Override
   public double getWidth() {
      return 129.0;
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
