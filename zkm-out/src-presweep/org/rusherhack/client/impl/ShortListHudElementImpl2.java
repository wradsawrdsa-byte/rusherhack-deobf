package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1702;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_746;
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
   private final BooleanSetting Ŗ;
   private static final Map p = new HashMap(13);

   @Override
   public class_2561[] getComponents() {
      label45: {
         Setting[] var10000 = Х.Rusherhack$110();
         ArrayList var7 = new ArrayList();
         Setting[] var3 = var10000;
         class_2583 var5 = class_2583.method_36139(ColorSetting.getValueRGB());
         Boolean var10003 = (Boolean)Setting.getValue();
         String var6 = Boolean.booleanValue() ? org.rusherhack.client.RusherhackImpl15.CommandImpl4("\u000f=") : org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0015");
         class_5250 var8 = class_2561.method_43473();
         Boolean var10005 = (Boolean)Setting.getValue();
         ArrayList var10006 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10006 != false) {
               class_2561.method_43470("Hunger" + var6);
               class_5250.method_10852(class_5250.method_27696(var5));
            }

            var10006 = var7;
            if (var3 != null) {
               break label45;
            }

            class_746.method_7344();
            List.add(class_5250.method_27693(String.valueOf(class_1702.method_7586())));
            Boolean var10011 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10006 != false) {
            class_5250 var9 = class_2561.method_43473();
            Boolean var10007 = (Boolean)Setting.getValue();
            boolean var10008 = Boolean.booleanValue();
            if (var3 == null) {
               if (var10008) {
                  class_2561.method_43470("Saturation" + var6);
                  class_5250.method_10852(class_5250.method_27696(var5));
               }

               class_746.method_7344();
               List.add(class_5250.method_27693(DecimalFormat.format(class_1702.method_7589())));
            }
         }
      }

      int var10 = 3 & 4;
      boolean var10009 = true;
      class_2561[] var11 = new class_2561[var10];
      var10009 = true;
      return List.toArray(var11);
   }

   public ShortListHudElementImpl2() {
      super(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0010@6R=G"));
      String var10004 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("QT\u007fPq");
      int var10007 = 5 >> 2;
      this.Rusherhack$144 = new BooleanSetting(var10004, Boolean.valueOf((5 >> 2 != 0)));
      var10004 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("v7Y7G");
      var10007 = 5 >> 3;
      int var10009 = 1;
      boolean var10010 = true;
      boolean var10011 = true;
      new ColorSetting$11(this, var10004, new Color(var10007, 100, 255));
      ColorSetting var10002 = ColorSetting.setVisibility(() -> {
         Setting[] var2x = Х.Rusherhack$110();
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
      this.Ŗ = new BooleanSetting(var14, true & true);
      String var11 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u000bT,@*T,\\7[");
      int var10012 = 5 >> 2;
      this.Module_425F2B = new BooleanSetting(var11, Boolean.valueOf((5 >> 2 != 0)));
      this.EventCancellable$4 = new DecimalFormat(org.rusherhack.client.RusherhackImpl15.CommandImpl4(">\u001b>"));
      HudElement.setDescription(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("a0PxE4T!P*\u0012+\u0015;@*G=[,\u00150@6R=GxT6QxF9A-G9A1Z6\u00154P.P4F"));
      int var10006 = 1;
      Setting[] var2 = new Setting[2];
      var10006 = true;
      var10006 = 2 & 5;
      int var10008 = 1;
      var2[var10006] = this.RusherhackImpl17;
      var10008 = 5 >> 2;
      var2[5 >> 2] = this.Ŗ;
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

   private static class_151 a(class_151 var0) {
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
