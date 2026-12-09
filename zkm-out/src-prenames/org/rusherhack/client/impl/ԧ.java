package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_151;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class ԧ implements IHudManager, JsonSerializable {
   private final JsonConfiguration ɬ;
   private final CopyOnWriteArrayList<HudElement> Ą;
   private static boolean ѳ;
   private static final Map d = new HashMap(13);

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return Ƽ((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return ʥ();
   }

   @Override
   public double getScale() {
      Double var10001 = (Double)Setting.getValue();
      return Double.doubleValue();
   }

   @Override
   public Color getSecondaryColor() {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         org.rusherhack.client.џ.Է();
         Ҡ.getHudTheme();
         return ITheme.getPrimaryColor();
      } else {
         return ColorSetting.getValue();
      }
   }

   @Override
   public boolean isGlobalColorSynced() {
      Boolean var10001 = (Boolean)Setting.getValue();
      return Boolean.booleanValue();
   }

   public CopyOnWriteArrayList<HudElement> K() {
      return this.Ą;
   }

   public boolean Ƽ(JsonElement var1) {
      boolean var4 = ɻ();
      ԧ var10 = this;
      JsonElement.getAsJsonArray();
      Iterator var9 = JsonArray.iterator();

      Iterator var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            var10003 = true;
            boolean var12 = true;
            break;
         }

         var10003 = var9;
         JsonElement var5 = (JsonElement)Iterator.next();
         if (!var4) {
            boolean var10005 = JsonElement.isJsonObject();
            if (var4) {
               break;
            }

            if (!var10005) {
               continue;
            }
         }

         JsonObject var11 = JsonElement.getAsJsonObject();
         JsonObject.get(Pair.$("&H%L"));
         String var6 = JsonElement.getAsString();
         getFeature(var6);
         JsonObject var8 = var11;
         ԧ var7 = var10;
         Optional.ifPresent(var2 -> var7.lambda$deserialize$0(var8, (HudElement)var2));
      }

      return (boolean)var10003;
   }

   public <T extends IFeature> T ϙ(Class<T> var1) {
      ԧ var5 = this;
      ɻ();
      CopyOnWriteArrayList var10001 = var5.Ą;
      Iterator var7 = CopyOnWriteArrayList.iterator();
      CopyOnWriteArrayList var4 = var10001;

      while (Iterator.hasNext()) {
         IHudElement var6;
         IHudElement var10003 = var6 = (IHudElement)Iterator.next();

         while (var10003.getClass() == var1) {
            var10003 = var6;
            if (var4 == false) {
               return (T)var6;
            }
         }
      }

      return null;
   }

   public ԧ() {
      ɻ();
      super();
      this.ɬ = JsonConfiguration.createConfiguration(ż.ġ("o c"));
      this.Ą = new CopyOnWriteArrayList<>();
      ϑ();
      ԧ var3 = this;
      org.rusherhack.client.џ.ʬ();
      ԧ var8 = this;
      û.registerConfig(this.ɬ, var8);
      if (var3 != false) {
         Setting.Ǭ(true);
      }
   }

   @Override
   public void moveToTop(HudElement var1) {
      HudElement var2 = var1;
      CopyOnWriteArrayList.remove(var2);
      CopyOnWriteArrayList.add(var2);
   }

   @Override
   public Color getModuleToggleColor(boolean var1) {
      boolean var2 = var1;
      return var2 ? ColorSetting.getValue() : ColorSetting.getValue();
   }

   private void ϑ() {
      դ(new П());
      դ(new ů());
      դ(new Ĥ());
      դ(new Ӱ());
      դ(new Ď());
      դ(new ʦ());
      դ(new ǵ());
      դ(new Ӝ());
      դ(new մ());
      դ(new d());
      դ(new ķ());
      դ(new ɛ());
      դ(new ά());
      դ(new ɣ());
      դ(new h());
      դ(new ɵ());
      դ(new Х());
      դ(new ƍ());
      դ(new Л());
      դ(new ӕ());
      դ(new Ϲ());
      դ(new Ǜ());
      դ(new Ӟ());
      դ(new Ͳ());
      դ(new Ĕ());
      դ(new E());
      դ(new Ɔ());
      դ(new ϒ());
      դ(new Ǘ());
      դ(new G());
      դ(new ұ());
      դ(new ǐ());
   }

   @Override
   public boolean isThemeColorSynced() {
      Boolean var10001 = (Boolean)Setting.getValue();
      return Boolean.booleanValue();
   }

   public JsonElement ʥ() {
      ԧ var5 = this;
      JsonArray var4 = new JsonArray();
      ɻ();
      CopyOnWriteArrayList var10001 = var5.Ą;
      Iterator var7 = CopyOnWriteArrayList.iterator();
      CopyOnWriteArrayList var3 = var10001;

      while (true) {
         Iterator var10002 = Iterator.hasNext();

         int var10004;
         do {
            if (var10002 == false) {
               return var4;
            }

            var10002 = var7;
            IHudElement var6 = (IHudElement)Iterator.next();
            var10004 = 3 ^ 3;
            boolean var10006 = true;
         } while (var3 != false);

         if (ISerializable.shouldSerialize((var10004 != 0))) {
            JsonArray.add((JsonElement & JsonElement)ISerializable.serialize());
            if (var3 != false) {
               return var4;
            }
         }
      }
   }

   public Configuration Ȫ() {
      return this.ɬ;
   }

   @Override
   public Iterable getFeatures() {
      return K();
   }

   @Override
   public Optional<HudElement> getFeature(String var1) {
      ԧ var6 = this;
      է();
      CopyOnWriteArrayList var10001 = var6.Ą;
      Iterator var5 = CopyOnWriteArrayList.iterator();
      CopyOnWriteArrayList var4 = var10001;

      label43:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         label41:
         while (var10002 != false) {
            var10002 = var5;
            HudElement var9 = (HudElement)Iterator.next();
            String[] var7;
            int var8 = (var7 = INamed.getAliases()).length;
            String var10004 = 3 ^ 3;
            boolean var10006 = true;

            while (true) {
               String var10 = var10004;

               while (true) {
                  if (!(var10004 < var8)) {
                     continue label43;
                  }

                  var10004 = var7[var10];
                  boolean var10005 = String.equalsIgnoreCase(var1);
                  if (var4 == false) {
                     break;
                  }

                  if (var4 == false) {
                     continue label41;
                  }

                  if (var4 != false) {
                     if (var10005) {
                        return Optional.of(var9);
                     }

                     var10++;
                  }
               }
            }
         }

         return Optional.empty();
      }
   }

   @Override
   public Color getBackgroundColor() {
      return ColorSetting.getValue();
   }

   public void դ(HudElement var1) {
      HudElement var2 = var1;
      ɻ();
      CopyOnWriteArrayList.add(var2);
      EventBus.subscribe(var2);
      org.rusherhack.client.џ.Ĥ();
      Ȝ.register(var2);
   }

   @Override
   public void registerFeature(IFeature var1) {
      IFeature var2 = var1;
      դ((HudElement)var2);
   }

   @Override
   public Color getPrimaryColor() {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         org.rusherhack.client.џ.Է();
         Ҡ.getHudTheme();
         return ITheme.getPrimaryColor();
      } else {
         return ColorSetting.getValue();
      }
   }

   public static void Լ(boolean var0) {
      ѳ = var0;
   }

   public static boolean ɻ() {
      return ѳ;
   }

   public static boolean է() {
      boolean var0 = ɻ();
      return !var0;
   }

   static {
      Լ(false);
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
