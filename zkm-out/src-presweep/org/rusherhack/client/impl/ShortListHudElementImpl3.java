package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_746;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ShortListHudElementImpl3 extends ShortListHudElement {
   private final BooleanSetting ʄ;
   private final DecimalFormat C_04CC;
   private final BooleanSetting Ƽ;
   private final BooleanSetting C_03B6;
   private final BooleanSetting RusherhackImpl11;
   private final ColorSetting C_0217;
   private final BooleanSetting έ;
   private static final Map p = new HashMap(13);

   public ShortListHudElementImpl3() {
      super(WindowViewHandlerBase.$("-p\u001b|\nm\u0000v\u0007"));
      String var10004 = BlockReference.$("\"6\f2\u0002");
      int var10007 = 4 ^ 5;
      this.Ƽ = new BooleanSetting(var10004, true ^ true);
      var10004 = WindowViewHandlerBase.$("*v\u0005v\u001b");
      var10007 = 5 >> 3;
      int var10009 = 1;
      boolean var10010 = true;
      boolean var10011 = true;
      new ColorSetting$3(this, var10004, new Color(var10007, 100, 255));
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
      var10002.C_0217 = ColorSetting.setAlphaAllowed((var10003 != 0));
      String var17 = BlockReference.$("-8\u00028\u0000");
      int var10014 = 2 ^ 3;
      this.έ = new BooleanSetting(var17, true ^ true);
      String var18 = WindowViewHandlerBase.$("0x\u001e");
      var10014 = 2 ^ 3;
      this.RusherhackImpl11 = new BooleanSetting(var18, true ^ true);
      String var16 = BlockReference.$(">>\u001a4\u0006");
      int var10013 = 3 & 5;
      this.ʄ = new BooleanSetting(var16, true & true);
      String var11 = WindowViewHandlerBase.$("_\bz\u0000w\u000e");
      int var10012 = 4 ^ 5;
      this.C_03B6 = new BooleanSetting(var11, true ^ true);
      this.C_04CC = new DecimalFormat(BlockReference.$("^y^"));
      HudElement.setDescription(WindowViewHandlerBase.$("=q\f9\rp\u001b|\nm\u0000v\u00079\u001dq\f9\u0019u\b`\fkIp\u001a9\u0005v\u0006r\u0000w\u000e"));
      int var10006 = 1;
      Setting[] var2 = new Setting[2];
      var10006 = true;
      var10006 = 5 >> 3;
      int var10008 = 1;
      var2[var10006] = this.C_0217;
      var10008 = 4 ^ 5;
      var2[4 ^ 5] = this.έ;
      Setting.addSubSettings(var2);
      int var7 = 1;
      Setting[] var3 = new Setting[4];
      var7 = true;
      var7 = 3 ^ 3;
      var10009 = true;
      var3[var7] = this.Ƽ;
      var10009 = 4 ^ 5;
      var3[4 ^ 5] = this.RusherhackImpl11;
      boolean var14 = true;
      var3[2] = this.ʄ;
      var14 = true;
      var3[3] = this.C_03B6;
      IFeatureConfigurable.registerSettings(var3);
   }

   private String EntityTypeListSetting$4() {
      int var10001 = class_3532.method_15357(class_746.method_36454() * 8.0F / 360.0F + 0.5);
      boolean var10004 = true;
      switch (var10001 & 7) {
         case 0:
            while (false) {
            }

            return WindowViewHandlerBase.$("23");
         case 1:
            return BlockReference.$("C\u000fN|4");
         case 2:
            return WindowViewHandlerBase.$("41");
         case 3:
            return BlockReference.$("C\u000fNz4");
         case 4:
            return WindowViewHandlerBase.$("43");
         case 5:
            return BlockReference.$("E\u000fNz4");
         case 6:
            return WindowViewHandlerBase.$("21");
         case 7:
            return BlockReference.$("E\u000fN|4");
         default:
            return WindowViewHandlerBase.$(" w\u001fx\u0005p\r");
      }
   }

   private String Module_F4C8D7() {
      int var10001 = class_3532.method_15357(class_746.method_36454() * 8.0F / 360.0F + 0.5);
      boolean var10004 = true;
      switch (var10001 & 7) {
         case 0:
            while (false) {
            }

            return BlockReference.$("=");
         case 1:
            return WindowViewHandlerBase.$("J>");
         case 2:
            return BlockReference.$("9");
         case 3:
            return WindowViewHandlerBase.$("W>");
         case 4:
            return BlockReference.$(" ");
         case 5:
            return WindowViewHandlerBase.$("W,");
         case 6:
            return BlockReference.$("+");
         case 7:
            return WindowViewHandlerBase.$("J,");
         default:
            return BlockReference.$("'9\u00186\u0002>\n");
      }
   }

   @Override
   public class_2561[] getComponents() {
      ShortListHudElementImpl3 var4 = this;
      ArrayList var13 = new ArrayList();
      Х.Rusherhack$110();
      ColorSetting var10002 = var4.C_0217;
      class_2583 var7 = class_2583.method_36139(ColorSetting.getValueRGB());
      ColorSetting var3 = var10002;
      Boolean var10003 = (Boolean)Setting.getValue();
      String var6 = Boolean.booleanValue() ? BlockReference.$("mN") : WindowViewHandlerBase.$("I");
      Boolean var10005 = (Boolean)Setting.getValue();
      Object var10006 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10006 != 0) {
            class_5250 var5 = class_2561.method_43473();
            Boolean var10007 = (Boolean)Setting.getValue();
            boolean var10008 = Boolean.booleanValue();
            if (var3 == null) {
               if (var10008) {
                  class_2561.method_43470("Yaw" + var6);
                  class_5250.method_10852(class_5250.method_27696(var7));
               }

               List.add(class_5250.method_27693(DecimalFormat.format(class_3532.method_15393(class_746.method_36454()))));
            }
         }

         var10006 = var4.ʄ;
         Boolean var15 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == null) {
         if (var10006 != 0) {
            class_5250 var14 = class_2561.method_43473();
            Boolean var16 = (Boolean)Setting.getValue();
            boolean var20 = Boolean.booleanValue();
            if (var3 == null) {
               if (var20) {
                  class_2561.method_43470("Pitch" + var6);
                  class_5250.method_10852(class_5250.method_27696(var7));
               }

               List.add(class_5250.method_27693(DecimalFormat.format(class_746.method_36455())));
            }
         }

         var10006 = var4.C_03B6;
         Boolean var17 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label77: {
         if (var3 == null) {
            if (var10006 != 0) {
               BlockReference.$("K$N\fK$3");
               int var10010 = 1;
               Object[] var21 = new Object[2];
               var10010 = true;
               var10010 = 3 >> 2;
               boolean var10012 = true;
               ((Object[])var10010)[var4] = (int)Module_F4C8D7();
               int var10013 = 3 >> 1;
               ((Object[])(3 >> 1))[var4] = (int)EntityTypeListSetting$4();
               Object[] var12 = var21;
               List.add(class_2561.method_43470(String.format((String)var21, var12)));
            }

            var10006 = var13;
            if (var3 != null) {
               break label77;
            }

            List.isEmpty();
         }

         if (var10006 != 0) {
            List.add(class_2561.method_43470(WindowViewHandlerBase.$("'vI]\u0000k\fz\u001dp\u0006wIj\fm\u001dp\u0007~\u001a9\fw\b{\u0005|\r")));
         }
      }

      int var18 = 2 & 5;
      boolean var10009 = true;
      class_2561[] var19 = new class_2561[var18];
      var10009 = true;
      return List.toArray(var19);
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
