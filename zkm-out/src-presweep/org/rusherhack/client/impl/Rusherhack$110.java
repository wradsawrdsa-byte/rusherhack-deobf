package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import org.rusherhack.client.GlobalsImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Rusherhack$110 extends Ř {
   private final class_1297 Rusherhack$137;
   private static final Map e = new HashMap(13);

   public Rusherhack$110(Ӟ var1, class_1297 var2) {
      class_1297 var3 = var2;
      Rusherhack$110 var4 = this;
      this(var4.Module_271E7A = var1);
      var4.Rusherhack$137 = var3;
   }

   @Override
   public int getColor(int var1) {
      String[] var4 = Ӟ.Ϸ();
      int var10 = var1;
      Rusherhack$110 var11 = this;
      Object var12 = var11;
      if (var4 == null) {
         var12 = Ӟ.Rusherhack$81(var11.Module_271E7A);
         if (Setting.getValue() == ListHudElement$ColorMode.DYNAMIC) {
            Ӟ.ϑ(var11.Module_271E7A);
            boolean var10002 = ColorSetting.isRainbow();
            if (var4 != null) {
               return (int)var12;
            }

            if (!var10002) {
               RusherHackAPI.colors();
               Colors$ColorMode var9 = Colors$ColorMode.STATIC;
               Colors.getEntityColor(var11.Rusherhack$137, var9);
               return Color.getRGB();
            }
         }
      }

      return ((Ř)var12).getColor(var10);
   }

   @Override
   public boolean shouldRemove() {
      String[] var3 = Ӟ.Ϸ();
      if (!HashSet.contains(this.Rusherhack$137)) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public double Rusherhack$30() {
      return class_746.method_5739(this.Rusherhack$137);
   }

   @Override
   public class_2561 getText() {
      String[] var3 = Ӟ.Ϸ();
      Rusherhack$110 var4 = this;
      class_1297.method_5477();
      class_5250 var7 = class_2561.method_43470(class_2561.getString());
      Boolean var10003 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         StringJoiner var5;
         BooleanSetting var10006;
         var5 = new StringJoiner(org.rusherhack.client.RusherhackImpl15.CommandImpl4("\u0019="));
         Boolean var10005 = (Boolean)Setting.getValue();
         var10006 = Boolean.booleanValue();
         label107:
         if (var3 == null) {
            if (var10006 != false) {
               class_1297 var9 = var4.Rusherhack$137;
               var10006 = var4.Rusherhack$137 instanceof class_1542;
               if (var3 != null) {
                  break label107;
               }

               if (var10006 != false) {
                  class_1542 var6 = (class_1542)var9;
                  class_1542.method_6983();
                  StringJoiner.add("x" + class_1799.method_7947());
               }
            }

            var10006 = var4.Module_271E7A.Ƙ;
            Boolean var10007 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label114: {
            label99:
            if (var3 == null) {
               if (var10006 != false) {
                  class_1297 var10 = var4.Rusherhack$137;
                  var10006 = var4.Rusherhack$137 instanceof class_1309;
                  if (var3 != null) {
                     break label99;
                  }

                  if (var10006 != false) {
                     class_1309 var15 = (class_1309)var10;
                     double var10008 = class_1309.method_6032();
                     int var10009 = 3 & 4;
                     boolean var10011 = true;
                     StringJoiner.add(MathUtils.round(var10008, var10009) + "HP");
                  }
               }

               var19 = var4;
               if (var3 != null) {
                  break label114;
               }

               var10006 = var4.Module_271E7A.R;
               Boolean var21 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10006 != false) {
               double var23 = class_1297.method_5739(Globals.mc.field_1724);
               int var27 = 5 >> 2;
               StringJoiner.add(MathUtils.round(var23, 5 >> 2) + "m");
            }

            var19 = var4;
         }

         class_1297 var11;
         var10006 = (var11 = var19.Rusherhack$137) instanceof class_1657;
         label74:
         if (var3 == null) {
            if (var10006 != 0) {
               class_1657 var16 = (class_1657)var11;
               var10006 = var4.Module_271E7A.Rusherhack$107;
               Boolean var22 = (Boolean)Setting.getValue();
               BooleanSetting var24 = Boolean.booleanValue();
               if (var3 == null) {
                  if (var24 != false) {
                     class_640 var12;
                     int var28;
                     if (var3 == null && (var12 = class_634.method_2871(class_1297.method_5667())) == null) {
                        int var10010 = -1;
                        var28 = 1;
                        boolean var10012 = true;
                     } else {
                        var28 = class_640.method_2959();
                     }

                     int var8 = var28;
                     StringJoiner.add(var8 + "ms");
                  }

                  var24 = var4.Module_271E7A.C_00F5;
                  Boolean var25 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var3 != null) {
                  break label74;
               }

               if (var24 != false) {
                  int var13;
                  int var26 = var13 = GlobalsImpl.ģ(var16);
                  if (var3 != null) {
                     break label74;
                  }

                  if (var26 > 0) {
                     StringJoiner.add(var13 + "pops");
                  }
               }
            }

            var10006 = var5;
            StringJoiner.length();
         }

         if (var10006 > 0) {
            class_2583 var17 = class_2583.method_10977(class_124.field_1080);
            class_2583 var14 = class_2583.method_36139(ColorSetting.getValueRGB());
            class_5250 var18 = class_2561.method_43470(WindowViewHandlerBase.$("I"));
            class_2561.method_43470(org.rusherhack.client.RusherhackImpl15.CommandImpl4("F"));
            class_5250.method_10852(class_5250.method_27696(var17));
            class_2561.method_43470(String.valueOf(var5));
            class_5250.method_10852(class_5250.method_27696(var14));
            class_2561.method_43470(WindowViewHandlerBase.$("4"));
            class_5250.method_10852(class_5250.method_27696(var17));
            class_5250.method_10852(var18);
         }
      }

      return var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
