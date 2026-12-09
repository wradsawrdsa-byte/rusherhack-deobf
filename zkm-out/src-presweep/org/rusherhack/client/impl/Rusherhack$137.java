package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public class Rusherhack$137 extends Ř {
   private int ɂ;
   public final List<class_1297> Rusherhack$116;
   private final class_1299<?> і;

   @Override
   public double Rusherhack$30() {
      Rusherhack$137 var7 = this;
      Ӟ.Ϸ();
      class_746 var4 = 9999.0;
      List var10001 = var7.Rusherhack$116;
      Iterator var6 = List.iterator();
      List var3 = var10001;

      Object var10002;
      while (true) {
         if (Iterator.hasNext()) {
            var10002 = var6;
            class_1297 var8 = (class_1297)Iterator.next();
            class_746 var10004 = class_746.method_5739(var8);
            if (var3 != null) {
               break;
            }

            if (var3 == null) {
               if (var10004 >= var4) {
                  continue;
               }

               var10004 = Globals.mc.field_1724;
               double var10005 = class_746.method_5739(var8);
            }

            var4 = var10004;
            if (var3 == null) {
               continue;
            }
         }

         var10002 = var4;
         break;
      }

      return (double)var10002;
   }

   @Override
   public boolean shouldRemove() {
      return List.isEmpty();
   }

   public Rusherhack$137(Ӟ var1, class_1299 var2) {
      Ӟ var10 = var1;
      Rusherhack$137 var11 = this;
      var11.Rusherhack$118 = var10;
      this(var10);
      var11.Rusherhack$116 = new ArrayList<>();
      boolean var10005 = true;
      int var9 = -1;
      var11.ɂ = var9;
      var11.і = var2;
   }

   @Override
   public int getColor(int var1) {
      String[] var4 = Ӟ.Ϸ();
      int var11 = var1;
      Rusherhack$137 var12 = this;
      Object var13 = var12;
      if (var4 == null) {
         var13 = Ӟ.Rusherhack$107(var12.Rusherhack$118);
         if (Setting.getValue() == ListHudElement$ColorMode.DYNAMIC) {
            Ӟ.Ԡ(var12.Rusherhack$118);
            boolean var10002 = ColorSetting.isRainbow();
            if (var4 != null) {
               return (int)var13;
            }

            if (!var10002) {
               int var10003 = List.isEmpty();
               if (var4 == null) {
                  if (var10003 == 0) {
                     RusherHackAPI.colors();
                     int var14 = 3 & 4;
                     boolean var10008 = true;
                     class_1297 var15 = (class_1297)List.get(var14);
                     Colors$ColorMode var9 = Colors$ColorMode.STATIC;
                     Color var16 = Colors.getEntityColor(var15, var9);
                     int var10;
                     var14 = var10 = Color.getRGB();
                     ((Rusherhack$137)var16).ɂ = var10;
                     return var14;
                  }

                  var10003 = var12.ɂ;
               }

               if (var4 != null) {
                  return (int)var13;
               }

               boolean var10006 = true;
               if (var10003 != -1) {
                  return var12.ɂ;
               }
            }
         }
      }

      return ((Ř)var13).getColor(var11);
   }

   @Override
   public void tick() {
      super.tick();
      List.removeIf(var1 -> {
         String[] var4 = Ӟ.Ϸ();
         class_1297 var5 = var1;
         if (!HashSet.contains(var5)) {
            int var6 = 3 & 5;
            return true & true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
   }

   @Override
   public class_2561 getText() {
      String[] var3 = Ӟ.Ϸ();
      Rusherhack$137 var5 = this;
      class_1299.method_5897();
      class_5250 var8 = class_2561.method_27661();
      Boolean var10003 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         StringJoiner var9 = new StringJoiner(PlayerReference.$("FF"));
         Boolean var10005 = (Boolean)Setting.getValue();
         Object var10006 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10006 != 0) {
               StringJoiner.add("x" + List.size());
            }

            var10006 = var5.Rusherhack$118.R;
            Boolean var10007 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var3 == null) {
            if (var10006 != 0) {
               double var10008 = Rusherhack$30();
               int var10011 = 2 ^ 3;
               StringJoiner.add(MathUtils.round(var10008, 2 ^ 3) + "m");
            }

            var10006 = var9;
            StringJoiner.length();
         }

         if (var10006 > 0) {
            class_2583 var6 = class_2583.method_10977(class_124.field_1080);
            class_2583 var7 = class_2583.method_36139(ColorSetting.getValueRGB());
            class_5250 var4 = class_2561.method_43470(EnchantReference.$("b"));
            class_2561.method_43470(PlayerReference.$("="));
            class_5250.method_10852(class_5250.method_27696(var6));
            class_2561.method_43470(String.valueOf(var9));
            class_5250.method_10852(class_5250.method_27696(var7));
            class_2561.method_43470(EnchantReference.$("\u001f"));
            class_5250.method_10852(class_5250.method_27696(var6));
            class_5250.method_10852(var4);
         }
      }

      return var8;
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
