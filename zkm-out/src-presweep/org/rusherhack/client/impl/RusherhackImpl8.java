package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Version;

public final class RusherhackImpl8 extends RusherhackImpl41 {
   public Ӥ Mixin;

   @Override
   public String Ъ() {
      return Setting.getDisplayValue();
   }

   public RusherhackImpl8(PanelBase<?> var1, PanelItemBaseImpl var2, StringSetting var3) {
      StringSetting var4 = var3;
      RusherhackImpl8 var5 = this;
      int var10006 = 3 & 5;
      this(var1, var2, var4, true & true);
   }

   public RusherhackImpl8(PanelBase<?> var1, PanelItemBaseImpl var2, Setting var3, boolean var4) {
      PanelBase var13 = var1;
      RusherhackImpl8 var15 = this;
      this(var13, var2, var3);
      Object var11 = null;
      var15.Mixin = (Ӥ)var11;
      if (var4) {
         StringSetting var14 = new StringSetting(Version.$(">\u001d\f\n\u000e\u0010W"), "");
         Ӥ var12 = new Ӥ(var15.panel, var15, var14);
         var15.Mixin = var12;
         PanelItemBase.addSubItem(var15.Mixin);
      }

      PanelItemBase.addSubItem(new Rusherhack$80(var15, var15.panel, var15));
   }

   public static Setting ԉ(RusherhackImpl8 var0) {
      return var0.Module_653C6C;
   }

   public static Setting ԑ(RusherhackImpl8 var0) {
      return var0.Module_653C6C;
   }

   public RusherhackImpl8(PanelBase<?> var1, PanelItemBaseImpl var2, EnumSetting<?> var3) {
      EnumSetting var4 = var3;
      RusherhackImpl8 var5 = this;
      int var10004 = 3 & 4;
      boolean var10006 = true;
      this(var1, var2, var4, (var10004 != 0));
   }

   public RusherhackImpl8(PanelBase<?> var1, PanelItemBaseImpl var2, OptionSetting var3) {
      OptionSetting var4 = var3;
      RusherhackImpl8 var5 = this;
      int var10006 = 5 >> 2;
      this(var1, var2, var4, (5 >> 2 != 0));
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RenderContext var13 = var1;
      RusherhackImpl8 var14 = this;
      PanelItemBase.getPanel();
      PanelBase.getRenderer();
      PanelBase var10005 = PanelItemBase.getPanel();
      PanelBase.getFontRenderer();
      int var12 = Z.CommandImpl(var2, var4);
      ((Ȣ)var10005).Rusherhack$146 = var12;
      var14.render(var13, var2, var4);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ResizeableWindow$2.Д();
      int var9 = var5;
      RusherhackImpl8 var10 = this;
      if (PanelItemBaseImpl.CommandImpl14(var1, var3)) {
         switch (var9) {
            case 0:
               while (false) {
               }

               if (var10.Module_653C6C instanceof EnumSetting) {
                  EnumSetting.increment();
                  int var12 = 3 >> 1;
                  return (3 >> 1 != 0);
               }
            case 1:
               if (var10.Module_653C6C instanceof EnumSetting) {
                  EnumSetting.decrement();
                  int var11 = 3 >> 1;
                  return (3 >> 1 != 0);
               }
         }

         boolean var10004 = true;
         if (var9 <= 2) {
            int var10003;
            if (!PanelItemBaseImpl.RusherhackImpl25()) {
               var10003 = 3 & 5;
               int var10005 = 3 & 5;
            } else {
               var10003 = 0;
               boolean var13 = true;
            }

            PanelItemBaseImpl.Ŧ((var10003 != 0));
            int var14 = 2 ^ 3;
            return true ^ true;
         }
      }

      return var10.mouseClicked(var1, var3, var9);
   }

   public static Setting Ӏ(RusherhackImpl8 var0) {
      return var0.Module_653C6C;
   }

   public static Setting ListHudElement$ListItem$2(RusherhackImpl8 var0) {
      return var0.Module_653C6C;
   }

   @Override
   public void Ǳ(IFontRenderer var1) {
   }

   private static String b(byte[] var0) {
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
