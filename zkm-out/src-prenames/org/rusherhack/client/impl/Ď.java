package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Ď extends ListHudElement {
   public final EnumSetting<Ǹ> ŧ;
   public final EnumSetting<Ĳ> ѩ;
   public final ColorSetting ƾ;
   public static Ď ķ;
   private static boolean ʊ;
   private static final Map p = new HashMap(13);

   public Ď() {
      Ԟ();
      super(RenderContext.$("L k1\u007f7o\tc6~"));
      this.ŧ = new EnumSetting<>(DispatchException.$("\u0005\u000b5\u000f"), Ǹ.NORMAL);
      this.ѩ = new EnumSetting<>(RenderContext.$("\bo1k!k1k"), Ĳ.BRACKETS);
      String var10005 = DispatchException.$("'#\u001e'\u000e'\u001e'))\u0006)\u0018");
      int var10009 = 1;
      boolean var10010 = true;
      boolean var10012 = true;
      new Ț(this, var10005, new Color(255, 255, 255));
      ColorSetting var10003 = ColorSetting.setVisibility(() -> {
         boolean var3x = Ԟ();
         RusherHackAPI.getHudManager();
         boolean var10001 = IHudManager.isThemeColorSynced();
         if (var3x) {
            if (!var10001 && Setting.getValue() != Ĳ.OFF) {
               int var10004x = 2 ^ 3;
               return true ^ true;
            }

            var10001 = false;
            boolean var10003x = true;
         }

         return var10001;
      });
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      var10003.ƾ = ColorSetting.setAlphaAllowed((var10004 != 0));
      var10004 = 3;
      int var10007 = 3 & 5;
      HudElement.setDescription(RenderContext.$("\tc6~6*$f)**le~-oeo+k'f neg*n0f y"));
      ķ = this;
      var10010 = true;
      HudElement.setToggled((boolean)this);
      HudElement.setSnapPoint(HudElement$SnapPoint.TOP_RIGHT);
      var10009 = true;
      Setting[] var2 = new Setting[var10007];
      var10009 = true;
      var10009 = 3 >> 2;
      int var10011 = 1;
      var2[var10009] = this.ŧ;
      var10011 = 5 >> 2;
      var2[5 >> 2] = this.ѩ;
      boolean var8 = true;
      var2[2] = this.ƾ;
      IFeatureConfigurable.registerSettings(var2);
   }

   public boolean æ(IModule var1) {
      boolean var4 = Ș();
      IModule var5 = var1;
      boolean var10000 = var5 instanceof ToggleableModule;
      if (!var4) {
         if (var10000) {
            ToggleableModule var6;
            ToggleableModule var8 = var6 = (ToggleableModule)var5;
            if (var4 || Module.getCategory() != ModuleCategory.CLIENT) {
               boolean var10001 = ToggleableModule.isToggled();
               if (var4) {
                  return (boolean)var8;
               }

               if (var10001) {
                  boolean var10002 = Module.isDrawn();
                  if (var4) {
                     return (boolean)var8;
                  }

                  if (var10002) {
                     int var10004 = 4 ^ 5;
                     return true ^ true;
                  }
               }
            }
         }

         var10000 = false;
         boolean var7 = true;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void tick() {
      Ď var5 = this;
      Object var10000 = Ԟ();
      var5.tick();
      Object var3 = var10000;
      new ArrayList();
      this(ʁ.ҽ());
      List.removeIf(var1 -> {
         boolean var4 = Ș();
         IModule var5x = var1;
         if (!æ(var5x)) {
            int var6x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      ListHudElement.getMembers();
      Iterator var8 = List.iterator();

      Iterator var10008;
      while (true) {
         if (Iterator.hasNext()) {
            ListHudElement$ListItem var6;
            ListHudElement$ListItem var10007 = var6 = (ListHudElement$ListItem)Iterator.next();
            if (var3 != false) {
               boolean var10 = var10007 instanceof γ;
               var10008 = (Iterator)var3;
               if (var3 == false) {
                  break;
               }

               if (!var10) {
                  continue;
               }

               var10007 = var6;
            }

            γ var7 = (γ)var10007;
            List.remove(var7.ɘ);
            if (var3 != false) {
               continue;
            }
         }

         var8 = List.iterator();
         var10008 = Iterator.hasNext();
         break;
      }

      while (var10008 != false) {
         var10008 = var8;
         IModule var9 = (IModule)Iterator.next();
         ListHudElement.add(new γ(var5, var5, var9));
         Iterator.hasNext();
      }
   }

   public static void R(boolean var0) {
      ʊ = var0;
   }

   public static boolean Ș() {
      return ʊ;
   }

   public static boolean Ԟ() {
      boolean var0 = Ș();
      return !var0;
   }

   static {
      R(false);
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
