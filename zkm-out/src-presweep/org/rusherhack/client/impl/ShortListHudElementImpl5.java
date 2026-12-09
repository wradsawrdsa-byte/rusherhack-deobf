package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ShortListHudElementImpl5 extends ShortListHudElement {
   private final BooleanSetting ԉ;
   private final EnumSetting<C_0503> RenderImpl6;
   private final BooleanSetting Module_BE0AEA;
   private final BooleanSetting Module_82CD12;
   public static ShortListHudElementImpl5 Ǵ;
   private final DecimalFormat ƫ;
   private final DecimalFormat C_0230;
   private final DecimalFormat Ƽ;
   private final DecimalFormat Rusherhack$133 = new DecimalFormat(PlayerReference.$("ZHZV"));
   private final BooleanSetting Š;
   private final ColorSetting Ӈ;
   private final BooleanSetting ColorSetting$5;
   private static final Map p = new HashMap(13);

   @Override
   public class_2561[] getComponents() {
      ColorSetting var3;
      class_2583 var4;
      ShortListHudElementImpl5 var5;
      label182: {
         var5 = this;
         Х.Rusherhack$110();
         ColorSetting var10002 = var5.Ӈ;
         var4 = class_2583.method_36139(ColorSetting.getValueRGB());
         var3 = var10002;
         Boolean var10003 = (Boolean)Setting.getValue();
         BooleanSetting var10004 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10004 != false) {
               if (var3 == null) {
                  Boolean var38 = (Boolean)Setting.getValue();
                  if (Boolean.booleanValue()) {
                     ;
                  }
               }
               break label182;
            }

            var10004 = var5.Module_BE0AEA;
            Boolean var10005 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         DecimalFormat var37 = var10004 != false ? var5.C_0230 : var5.Ƽ;
      }

      class_5250 var6;
      class_5250 var7;
      class_5250 var8;
      class_5250 var9;
      class_5250 var10;
      class_5250 var11;
      label185: {
         var6 = class_2561.method_43473();
         var7 = class_2561.method_43473();
         var8 = class_2561.method_43473();
         var9 = class_2561.method_43473();
         var10 = class_2561.method_43473();
         var11 = class_2561.method_43473();
         Boolean var39 = (Boolean)Setting.getValue();
         BooleanSetting var10006 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10006 == false) {
               break label185;
            }

            var10006 = var5.ԉ;
            Boolean var10007 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         BooleanSetting var12 = var10006;
         class_2561.method_43470(var10006 != false ? PlayerReference.$(">PF") : org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0000\u0015"));
         var6 = class_5250.method_27696(var4);
         class_2561.method_43470(var12 != false ? PlayerReference.$("?PF") : org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0001\u0015"));
         var7 = class_5250.method_27696(var4);
         class_2561.method_43470(var12 != false ? PlayerReference.$("<PF") : org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0002\u0015"));
         var8 = class_5250.method_27696(var4);
         class_5250.method_10852(var6);
         class_5250.method_10852(var7);
         class_5250.method_10852(var8);
      }

      class_310.method_1560();
      double var34 = class_1297.method_23317();
      class_310.method_1560();
      double var14 = class_1297.method_23318();
      class_310.method_1560();
      double var16 = class_1297.method_23321();
      String var18 = DecimalFormat.format(var34);
      String var35 = DecimalFormat.format(var14);
      String var15 = DecimalFormat.format(var16);
      class_5250.method_27693(var18);
      class_5250.method_27693(var35);
      class_5250.method_27693(var15);
      Dimension var36 = Dimension.getLoaded();
      String var19 = DecimalFormat.format(Dimension.isNether() ? var34 * 8.0 : var34 / 8.0);
      String var27 = DecimalFormat.format(Dimension.isNether() ? var16 * 8.0 : var16 / 8.0);
      class_2561.method_43473();
      class_5250.method_10852(var6);
      class_5250.method_27693(var19);
      var6 = class_5250.method_10852(ShortListHudElement.COMMA_SEPARATOR_COMPONENT);
      Boolean var10032 = (Boolean)Setting.getValue();
      class_5250 var10033 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10033 != false) {
            class_5250.method_10852(var7);
            class_5250.method_27693(var35);
            class_5250.method_10852(ShortListHudElement.COMMA_SEPARATOR_COMPONENT);
         }

         var10033 = var6;
         class_5250.method_10852(var8);
         class_5250.method_27693(var27);
         Dimension.isEnd();
      }

      label164: {
         if (var3 == null) {
            if (var10033 == false) {
               var10033 = 3 >> 1;
               int var40 = 3 >> 1;
               break label164;
            }

            var10033 = false;
         }

         boolean var10035 = true;
      }

      label191: {
         var7 = var10033;
         C_0503 var10034 = (C_0503)Setting.getValue();
         class_5250 var41 = C_0503.equals(C_0503.SEPARATED);
         if (var3 == null) {
            if (var41 == false) {
               break label191;
            }

            var41 = var7;
         }

         if (var3 == null) {
            if (var41 == false) {
               break label191;
            }

            var41 = var9;
            String var10036 = PlayerReference.$("FBC\u0019O");
            int var10039 = 3 & 5;
            Object[] var10037 = new Object[3 & 5];
            int var48 = 1;
            var48 = 3 & 4;
            boolean var10041 = true;
            var10037[var48] = var19;
            Object[] var24 = var10037;
            class_5250.method_27693(String.format(var10036, var24));
            String var44 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0015p\u0010+\u001c");
            int var10040 = 3 >> 1;
            Object[] var10038 = new Object[3 >> 1];
            int var53 = 1;
            var53 = 5 >> 3;
            boolean var10042 = true;
            var10038[var53] = var27;
            Object[] var25 = var10038;
            class_5250.method_27693(String.format(var44, var25));
            if (var3 != null) {
               break label191;
            }

            Boolean var47 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var41 != false) {
            String var42 = PlayerReference.$("FBC\u0019O");
            int var50 = 4 ^ 5;
            Object[] var45 = new Object[4 ^ 5];
            int var51 = 1;
            var51 = 3 & 4;
            boolean var56 = true;
            var45[var51] = var35;
            Object[] var26 = var45;
            class_5250.method_27693(String.format(var42, var26));
         }
      }

      label140: {
         ArrayList var28 = new ArrayList();
         C_0503 var43 = (C_0503)Setting.getValue();
         int var46 = C_0503.ordinal();
         if (var3 == null) {
            switch (var46) {
               case 2:
                  while (false) {
                  }

                  ArrayList.add(var9);
                  ArrayList.add(var10);
                  ArrayList.add(var11);
                  if (var7 != false) {
                     class_2561.method_43470(PlayerReference.$("="));
                     class_5250.method_10852(var6);
                     ArrayList.add(class_5250.method_10852(class_2561.method_43470(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("h"))));
                  }
                  break label140;
               case 3:
                  class_2561.method_43473();
                  class_2561.method_43470(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("m\u0001ob\u0015"));
                  class_5250.method_10852(class_5250.method_27696(var4));
                  class_5250.method_10852(var9);
                  class_5250.method_10852(class_2561.method_43470(PlayerReference.$("FF")));
                  class_5250.method_10852(var10);
                  class_5250.method_10852(class_2561.method_43470(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("t\u0015")));
                  var8 = class_5250.method_10852(var11);
                  Serializable var10045 = var28;
                  ArrayList.add(var8);
                  if (var3 == null) {
                     if (var28 == false) {
                        break label140;
                     }

                     var10045 = var36;
                     Dimension.isOverworld();
                  }

                  String var33 = var10045 != false
                     ? PlayerReference.$("$\u0003\u001e\u000e\u000f\u0014PF")
                     : org.rusherhack.client.impl.render.RenderImpl3.Ǥ("z.P*B7G4Qb\u0015");
                  class_2561.method_43473();
                  class_2561.method_43470(var33);
                  class_5250.method_10852(class_5250.method_27696(var4));
                  class_5250 var29 = class_5250.method_10852(var6);
                  ArrayList.add(var29);
                  break label140;
               default:
                  ArrayList.add(var9);
            }
         }

         ArrayList.add(var10);
         ArrayList.add(var11);
      }

      boolean var57 = true;
      class_2561[] var55 = new class_2561[0];
      var57 = true;
      return ArrayList.toArray(var55);
   }

   public String reloadCommand() {
      ShortListHudElementImpl5 var5 = this;
      Х.Rusherhack$110();
      StringJoiner var4 = new StringJoiner(PlayerReference.$("FF"));
      class_2561[] var7;
      int var6 = (var7 = getComponents()).length;
      ShortListHudElementImpl5 var3 = var5;
      StringJoiner var10001 = 3 & 4;
      boolean var10003 = true;
      StringJoiner var9 = var10001;

      do {
         if (!(var10001 < var6)) {
            break;
         }

         class_2561 var8 = var7[var9];
         var10001 = var4;
         var9++;
         StringJoiner.add(ChatUtils.stripFormatting(class_2561.getString()));
      } while (var3 == null);

      return StringJoiner.toString();
   }

   public ShortListHudElementImpl5() {
      super(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\bZ+\\,\\7["));
      this.ƫ = new DecimalFormat(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("{\u0016{\u0019{\u0016{\u0019{\u0016h\u001bh\u0005"));
      this.Ƽ = new DecimalFormat(PlayerReference.$("E"));
      this.C_0230 = new DecimalFormat(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0016{\u0016t\u0016{\u0016t\u0016{\u0005"));
      this.RenderImpl6 = new EnumSetting<>(PlayerReference.$("#\b\u001e\u0003\u0018\u0002\u0003\u000b\u000f\b\u0019\u000f\u0005\b\u000b\n"), C_0503.SEPARATED);
      String var10003 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("|6A=G<\\5P6F1Z6T4l");
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      (new BooleanSetting(var10003, Boolean.valueOf((var10004 != 0)))).Module_82CD12 = BooleanSetting.setVisibility(() -> {
         Setting[] var3x = Х.Rusherhack$110();
         C_0503 var10001 = (C_0503)Setting.getValue();
         if (!C_0503.equals(C_0503.OFF)) {
            int var4x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var10005 = PlayerReference.$("*\u000b\u0004\u000f\n");
      int var10008 = 4 ^ 5;
      this.ColorSetting$5 = new BooleanSetting(var10005, true ^ true);
      var10005 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("v7Y7[");
      var10008 = 5 >> 2;
      this.ԉ = new BooleanSetting(var10005, Boolean.valueOf((5 >> 2 != 0)));
      var10005 = PlayerReference.$("%\u0005\n\u0005\u0014");
      var10008 = 3 & 4;
      int var10010 = 1;
      int var10011 = 1;
      int var10012 = 1;
      new Ӕ(this, var10005, new Color(var10008, 100, 255));
      ColorSetting var4 = ColorSetting.setVisibility(() -> {
         Setting[] var2 = Х.Rusherhack$110();
         RusherHackAPI.getHudManager();
         if (!IHudManager.isThemeColorSynced()) {
            int var3x = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      var10004 = 3 & 4;
      var10006 = true;
      var4.Ӈ = ColorSetting.setAlphaAllowed((var10004 != 0));
      Х.Rusherhack$110();
      int var10007 = 3 >> 1;
      String var10015 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("v7X5T");
      int var10016 = 5 >> 3;
      boolean var10018 = true;
      this.Module_BE0AEA = new BooleanSetting(var10015, Boolean.valueOf((var10016 != 0)));
      String var10014 = PlayerReference.$(".\u0003\t\u000f\u0007\u0007\u0006\u0015");
      int var10017 = 4 ^ 5;
      this.Š = new BooleanSetting(var10014, true ^ true);
      HudElement.setDescription(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\f]=\u0015(Y9L=G\u007fFxV-G*P6AxV7Z*Q1[9A=F"));
      Ǵ = this;
      var10010 = true;
      HudElement.setToggled((boolean)this);
      HudElement.setSnapPoint(HudElement$SnapPoint.BOTTOM_LEFT);
      var10010 = true;
      Setting[] var11 = new Setting[2];
      var10010 = true;
      var10010 = 3 ^ 3;
      var10012 = true;
      var11[var10010] = this.ԉ;
      var10012 = 3 & 5;
      var11[3 & 5] = this.Ӈ;
      Setting.addSubSettings(var11);
      var10011 = true;
      Setting[] var10009 = new Setting[5];
      var10011 = true;
      var10011 = 3 ^ 3;
      int var10013 = 1;
      var10009[var10011] = this.RenderImpl6;
      var10013 = 3 >> 1;
      var10009[3 >> 1] = this.Module_82CD12;
      boolean var22 = true;
      var10009[2] = this.ColorSetting$5;
      var22 = true;
      var10009[3] = this.Module_BE0AEA;
      var22 = true;
      var10009[4] = this.Š;
      IFeatureConfigurable.registerSettings(var10009);
      ShortListHudElementImpl5 var3 = this;
      if (var3 != null) {
         Setting.Ǭ(true);
      }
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
