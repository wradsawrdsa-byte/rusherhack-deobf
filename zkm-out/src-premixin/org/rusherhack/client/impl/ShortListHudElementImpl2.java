package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.food.FoodData;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ShortListHudElementImpl2 extends ShortListHudElement {
   private final DecimalFormat EventCancellable$4;
   private final BooleanSetting Rusherhack$144;
   private final ColorSetting RusherhackImpl17;
   private final BooleanSetting Module_425F2B;
   private final BooleanSetting member_0156;
   private static final Map p = new HashMap(13);

   @Override
   public Component[] getComponents() {
      label45: {
         Setting[] var10000 = method_0425.Rusherhack$110();
         ArrayList var7 = new ArrayList();
         Setting[] var3 = var10000;
         Style var5 = Style.withColor(ColorSetting.getValueRGB());
         Boolean var10003 = (Boolean)Setting.getValue();
         String var6 = Boolean.booleanValue() ? org.rusherhack.client.RusherhackImpl15.CommandImpl4("\u000f=") : org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0015");
         MutableComponent var8 = Component.empty();
         Boolean var10005 = (Boolean)Setting.getValue();
         ArrayList var10006 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10006 != false) {
               Component.literal("Hunger" + var6);
               MutableComponent.append(MutableComponent.c(var5));
            }

            var10006 = var7;
            if (var3 != null) {
               break label45;
            }

            LocalPlayer.getFoodData();
            List.add(MutableComponent.f(String.valueOf(FoodData.getFoodLevel())));
            Boolean var10011 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10006 != false) {
            MutableComponent var9 = Component.empty();
            Boolean var10007 = (Boolean)Setting.getValue();
            boolean var10008 = Boolean.booleanValue();
            if (var3 == null) {
               if (var10008) {
                  Component.literal("Saturation" + var6);
                  MutableComponent.append(MutableComponent.c(var5));
               }

               LocalPlayer.getFoodData();
               List.add(MutableComponent.f(DecimalFormat.format(FoodData.getSaturationLevel())));
            }
         }
      }

      int var10 = 3 & 4;
      boolean var10009 = true;
      Component[] var11 = new Component[var10];
      var10009 = true;
      return List.toArray(var11);
   }

   public ShortListHudElementImpl2() {
      super(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0010@6R=G"));
      String var10004 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("QT\u007fPq");
      int var10007 = 5 >> 2;
      this.Rusherhack$144 = new BooleanSetting(var10004, Boolean.valueOf((5 >> 2 != 0)));
      var10004 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("v7Y7G");
      var10007 = 5 >> 3;
      int var10009 = 1;
      boolean var10010 = true;
      boolean var10011 = true;
      new ColorSetting$11(this, var10004, new Color(var10007, 100, 255));
      ColorSetting var10002 = ColorSetting.setVisibility(() -> {
         Setting[] var2x = method_0425.Rusherhack$110();
         RusherHackAPI.getHudManager();
         if (!IHudManager.isThemeColorSynced()) {
            int var3x = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      int var10003 = 2 & 5;
      boolean var10005 = true;
      var10002.RusherhackImpl17 = ColorSetting.setAlphaAllowed((var10003 != 0));
      String var14 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("^ZqZs");
      int var10013 = 3 & 5;
      this.member_0156 = new BooleanSetting(var14, true & true);
      String var11 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u000bT,@*T,\\7[");
      int var10012 = 5 >> 2;
      this.Module_425F2B = new BooleanSetting(var11, Boolean.valueOf((5 >> 2 != 0)));
      this.EventCancellable$4 = new DecimalFormat(org.rusherhack.client.RusherhackImpl15.CommandImpl4(">\u001b>"));
      HudElement.setDescription(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("a0PxE4T!P*\u0012+\u0015;@*G=[,\u00150@6R=GxT6QxF9A-G9A1Z6\u00154P.P4F"));
      int var10006 = 1;
      Setting[] var2 = new Setting[2];
      var10006 = true;
      var10006 = 2 & 5;
      int var10008 = 1;
      var2[var10006] = this.RusherhackImpl17;
      var10008 = 5 >> 2;
      var2[5 >> 2] = this.member_0156;
      Setting.addSubSettings(var2);
      int var7 = 1;
      Setting[] var3 = new Setting[2];
      var7 = true;
      var7 = 5 >> 3;
      var10009 = true;
      var3[var7] = this.Rusherhack$144;
      var10009 = 3 >> 1;
      var3[3 >> 1] = this.Module_425F2B;
      IFeatureConfigurable.registerSettings(var3);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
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
