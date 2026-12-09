package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5244;
import net.minecraft.class_5250;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ListHudElementImpl2 extends ListHudElement {
   public final ColorSetting C_03D8;
   public final BooleanSetting AutoEat;
   public final BooleanSetting ǫ;
   public final BooleanSetting ȓ;
   private static final Map p = new HashMap(13);

   public static class_5250 Ŀ(class_1293 var0) {
      class_1293 var4 = var0;
      Х.Rusherhack$110();
      class_1293.method_5579();
      class_1291 var10003 = (class_1291)class_6880.comp_349();
      class_2561 var10004 = class_1291.method_5560();
      class_5250 var5 = class_2561.method_27661();
      class_2561 var3 = var10004;
      class_1293 var10005 = class_1293.method_5578();
      int var10006 = 5 >> 2;
      int var10008 = 5 >> 2;
      if (var3 == null) {
         if (!(var10005 >= var10006)) {
            return var5;
         }

         var10005 = var4;
         var10006 = class_1293.method_5578();
         int var10007 = 9;
         boolean var10009 = true;
      }

      if (var10005 <= var10006) {
         class_5250.method_10852(class_5244.field_41874);
         var10008 = class_1293.method_5578();
         int var10011 = 5 >> 2;
         class_5250.method_10852(class_2561.method_43471("enchantment.level." + (var10008 + (5 >> 2))));
      }

      return var5;
   }

   public ListHudElementImpl2() {
      super(RenderContext.$("Z*~,e+O#l i1y"));
      String var10006 = PlayerReference.$("/\t\t\u0004\u0015");
      int var10009 = 3 >> 1;
      this.ǫ = new BooleanSetting(var10006, Boolean.valueOf((3 >> 1 != 0)));
      String var10005 = RenderContext.$("\u0001\u007f7k1c*d");
      int var10008 = 3 & 5;
      this.AutoEat = new BooleanSetting(var10005, true & true);
      String var10004 = PlayerReference.$("6\u000b\u0014\u000f\b\u001e\u000e\u000f\u0015\u000f\u0015");
      int var10007 = 3 & 5;
      this.ȓ = new BooleanSetting(var10004, true & true);
      var10004 = RenderContext.$("I*f*x");
      int var8 = 1;
      int var12 = 1;
      boolean var10011 = true;
      new ColorSetting$8(this, var10004, new Color(255, 255, 255));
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
      int var10003 = 3 ^ 3;
      boolean var2 = true;
      var10002.C_03D8 = ColorSetting.setAlphaAllowed((var10003 != 0));
      HudElement.setDescription(
         PlayerReference.$(
            "&\u000f\u0019\u0012\u0019F\u001e\u000e\u000fF\u001a\t\u001e\u000f\u0005\bJ\u0003\f\u0000\u000f\u0005\u001e\u0015J\u0005\u001f\u0014\u0018\u0003\u0004\u0012\u0006\u001fJ\u0007\u001a\u0016\u0006\u000f\u000f\u0002J\u0012\u0005F\u001e\u000e\u000fF\u001a\n\u000b\u001f\u000f\u0014"
         )
      );
      EnumSetting.setVisibility(() -> {
         int var10002x = 4 ^ 5;
         return true ^ true;
      });
      int var5 = 1;
      Setting[] var3 = new Setting[2];
      var5 = true;
      var5 = 3 & 4;
      var12 = true;
      var3[var5] = this.ȓ;
      var12 = 5 >> 2;
      var3[5 >> 2] = this.C_03D8;
      Setting.addSubSettings(var3);
      var8 = true;
      Setting[] var4 = new Setting[2];
      var8 = true;
      var8 = 2 & 5;
      int var10010 = 1;
      var4[var8] = this.ǫ;
      var10010 = 2 ^ 3;
      var4[2 ^ 3] = this.AutoEat;
      IFeatureConfigurable.registerSettings(var4);
   }

   public static EnumSetting Ǉ(ListHudElementImpl2 var0) {
      return var0.colorMode;
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      RenderContext var6 = var1;
      ListHudElementImpl2 var7 = this;
      var7.renderContent(var6, var2, var4);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void tick() {
      ListHudElementImpl2 var6 = this;
      Setting[] var10000 = Х.Rusherhack$110();
      var6.tick();
      Setting[] var3 = var10000;
      class_746.method_6026();
      Iterator var4 = Collection.iterator();

      while (Iterator.hasNext()) {
         class_1293 var5 = (class_1293)Iterator.next();
         int var10004 = 5 >> 3;
         boolean var10006 = true;
         ListHudElement.getMembers();
         Iterator var7 = List.iterator();

         Object var10009;
         label43:
         while (true) {
            if (!Iterator.hasNext()) {
               break;
            }

            ListHudElement$ListItem var14;
            Object var10008 = var14 = (ListHudElement$ListItem)Iterator.next();
            var10009 = var3;
            if (var3 == null) {
               if (!(var10008 instanceof ListHudElement$ListItem$3)) {
                  continue;
               }

               var10008 = var14;
            }

            do {
               ListHudElement$ListItem$3 var15;
               var10008 = (var15 = (ListHudElement$ListItem$3)var10008).ɢ;
               var10009 = var5;
               if (var5 != class_1293.method_5579()) {
                  break;
               }

               var10009 = 3 >> 1;
               class_1293 var13 = var5;
               var15.C_01EA = var13;
               boolean var10011 = true;
               if (var3 == null) {
                  break label43;
               }
            } while (var10009 != 0);
         }

         if (var10009 != 0) {
            var10009 = var4;
         } else {
            var10009 = var6;
            ListHudElement.add(new ListHudElement$ListItem$3(var6, var6, var5));
         }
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
