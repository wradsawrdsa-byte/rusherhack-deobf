package org.rusherhack.client.api.ui.theme;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public interface ITheme extends IFeatureConfigurable, JsonSerializable {
   Map f = new HashMap(13);

   default boolean deserialize(JsonElement var1) {
      Setting[] var4 = ThemeBase.ArgImpl5();
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 != null) {
         if (var10001 && (var4 == null || !JsonElement.isJsonNull())) {
            label133: {
               JsonObject var9 = JsonElement.getAsJsonObject();
               Object var14 = RenderImpl7.C_022D("czdkyqwl");
               if (var4 != null) {
                  if (!JsonObject.has((String)var14)) {
                     break label133;
                  }

                  var14 = var9;
                  InputBuilder.$("GL@]]GSZ");
               }

               JsonObject.get((String)var14);
               JsonElement.getAsJsonArray();
               Iterator var5 = JsonArray.iterator();

               label110:
               while (true) {
                  JsonElement var6 = null;
                  while (true) {
                     if (!Iterator.hasNext()) {
                        break label110;
                     }

                     var6 = (JsonElement)Iterator.next();
                     if (var4 == null) {
                        break;
                     }

                     if (JsonElement.isJsonObject()) {
                        break;
                     }
                  }

                  JsonObject var7 = JsonElement.getAsJsonObject();
                  JsonObject.get(RenderImpl7.C_022D("~~}z"));
                  String var8 = JsonElement.getAsString();
                  Setting var13 = null;
                  if (var4 == null || (var13 = IFeatureConfigurable.getSetting(var8)) != null) {
                     Setting.deserialize(var6);
                     if (var4 == null) {
                        break;
                     }
                  }
               }
            }

            PanelHandlerBase var10 = getClickGuiHandler();
            if (JsonObject.has(InputBuilder.$("WE]J_NA@")) && (var4 == null || var10 != null)) {
               ElementHandlerBase.deserialize(JsonObject.get(RenderImpl7.C_022D("ssy|{xev")));
            }

            HudHandlerBase var11 = null;
            HudHandlerBase var10009 = var11 = getHudHandler();
            JsonSerializable var10010 = var4;
            if (var4 != null && var10009 == null) {
               var10009 = null;
            } else {
               var10010 = HudHandlerBase.getHudManagerPanel();
            }

            JsonSerializable var12 = var10010;
            boolean var10011 = JsonObject.has(InputBuilder.$("\\\\PdUGUNQ["));
            if (var4 != null) {
               if (var10011 && (var4 == null || var12 != null)) {
                  ElementHandlerBase.deserialize(JsonObject.get(RenderImpl7.C_022D("xjtRqqqxum")));
               }

               var10011 = true;
               boolean var10013 = true;
            }

            return var10011;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Nullable
   default WindowHandlerBase getWindowHandler() {
      return null;
   }

   default JsonElement serialize() {
      Setting[] var3 = ThemeBase.ArgImpl5();
      ITheme var5 = this;
      JsonObject var7 = new JsonObject();
      RenderImpl7.C_022D("~~}z");
      String var12 = INamed.getName();
      JsonObject.addProperty((String)var5, var12);
      if (var3 != null) {
         IFeatureConfigurable.getSettings();
         if (!List.isEmpty()) {
            JsonArray var16 = new JsonArray();
            IFeatureConfigurable.getSettings();
            Iterator var6 = List.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  String var10008 = InputBuilder.$("GL@]]GSZ");
                  JsonArray var13 = var16;
                  JsonObject.add(var10008, (JsonElement)var13);
                  break;
               }

               Setting var4 = (Setting)Iterator.next();
               if (var3 == null) {
                  break;
               }

               JsonArray.add(Setting.serialize());
            }
         }
      }

      PanelHandlerBase var17 = getClickGuiHandler();
      HudHandlerBase var19 = null;
      HudHandlerBase var10004 = var19 = getHudHandler();
      JsonSerializable var10005 = var3;
      if (var3 != null && var10004 == null) {
         var10004 = null;
      } else {
         var10005 = HudHandlerBase.getHudManagerPanel();
      }

      JsonSerializable var18 = null;
      var18 = var10005;
      var10005 = var17;
      label57:
      if (var3 != null) {
         if (var17 != null) {
            var10005 = var17;
            if (var3 == null) {
               break label57;
            }

            int var10006 = 3 >> 2;
            boolean var23 = true;
            if (ElementHandlerBase.shouldSerialize((var10006 != 0))) {
               RenderImpl7.C_022D("ssy|{xev");
               JsonElement var14 = ElementHandlerBase.serialize();
               JsonObject.add((String)var17, var14);
            }
         }

         var10005 = var18;
      }

      if (var3 == null || var10005 != null) {
         int var22 = 5 >> 3;
         boolean var24 = true;
         if (ElementHandlerBase.shouldSerialize((var22 != 0))) {
            InputBuilder.$("\\\\PdUGUNQ[");
            JsonElement var15 = ElementHandlerBase.serialize();
            JsonObject.add((String)var18, var15);
         }
      }

      return var7;
   }

   ColorSetting getColorSetting();

   @Nullable
   default PanelHandlerBase<?> getClickGuiHandler() {
      return null;
   }

   default Color getPrimaryColor() {
      getColorSetting();
      return ColorSetting.getValue();
   }

   default void initialize() {
      Setting[] var3 = ThemeBase.ArgImpl5();
      PanelHandlerBase var5 = null;
      if (var3 == null || (var5 = getClickGuiHandler()) != null) {
         ElementHandlerBase.initialize();
      }

      HudHandlerBase var6 = null;
      if (var3 == null || (var6 = getHudHandler()) != null) {
         HudHandlerBase.initialize();
      }

      WindowHandlerBase var7 = null;
      if (var3 == null || (var7 = getWindowHandler()) != null) {
         WindowHandlerBase.initialize();
      }
   }

   @Nullable
   default HudHandlerBase getHudHandler() {
      return null;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2 = 0;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = 0;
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
