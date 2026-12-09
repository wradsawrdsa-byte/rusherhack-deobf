package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class ShortListHudElementImpl6 extends ShortListHudElement {
   private final ColorSetting Rusherhack$64;
   private final DecimalFormat g;
   private final BooleanSetting member_0404;
   private final BooleanSetting member_0145;
   private final BooleanSetting C_0203;
   private final BooleanSetting member_0386;
   private final BooleanSetting Module_E23B24;
   private static final Map q = new HashMap(13);

   private String C_0433(ItemStack var1) {
      Setting[] var4 = method_0425.Rusherhack$110();
      ItemStack var5 = var1;
      ShortListHudElementImpl6 var6 = this;
      Object var10001 = ItemStack.isDamageableItem();
      if (var4 == null) {
         if (var10001 == 0) {
            return StringCapture.$("\u0001`\u000e");
         }

         var10001 = var6.member_0145;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10001 != 0) {
            return DecimalFormat.format(ItemUtils.getDurability(var5) * 100.0F) + "%";
         }

         var10001 = var5;
         ItemStack.getMaxDamage();
         int var10003 = var5 - ItemStack.getDamageValue();
      }

      return String.valueOf((int)var10001);
   }

   public ShortListHudElementImpl6() {
      super(WindowViewHandlerBase.$("]\u001ck\b{\u0000u\u0000m\u0010"));
      String var10004 = StringCapture.$("\u0003.-*#");
      int var10007 = 4 ^ 5;
      this.Module_E23B24 = new BooleanSetting(var10004, true ^ true);
      var10004 = WindowViewHandlerBase.$("*v\u0005v\u001b");
      var10007 = 3 & 4;
      int var10009 = 1;
      int var10010 = 1;
      int var10011 = 1;
      new ColorSetting$5(this, var10004, new Color(var10007, 100, 255));
      ColorSetting var10002 = ColorSetting.setVisibility(() -> {
         Setting[] var2x = method_0425.Rusherhack$110();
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
      var10002.Rusherhack$64 = ColorSetting.setAlphaAllowed((var10003 != 0));
      String var18 = StringCapture.$("\f # !");
      int var10014 = 3 & 5;
      this.C_0203 = new BooleanSetting(var18, true & true);
      String var19 = WindowViewHandlerBase.$(":q\u0006k\u001d|\u0007");
      int var10012 = 3 & 4;
      boolean var22 = true;
      this.member_0404 = new BooleanSetting(var19, Boolean.valueOf((var10012 != 0)));
      String var16 = StringCapture.$("\u001f*=,*!;.(*");
      var10011 = 5 >> 3;
      boolean var10013 = true;
      this.member_0145 = new BooleanSetting(var16, Boolean.valueOf((var10011 != 0)));
      String var12 = WindowViewHandlerBase.$("&\u007f\u000fq\bw\r");
      var10010 = 3 >> 2;
      boolean var21 = true;
      this.member_0386 = new BooleanSetting(var12, Boolean.valueOf((var10010 != 0)));
      this.g = new DecimalFormat(StringCapture.$("lal"));
      HudElement.setDescription(WindowViewHandlerBase.$("=q\f9\rl\u001bx\u000bp\u0005p\u001d`Iv\u000f9\u001dq\f9\u0000m\ftI{\fp\u0007~Iq\fu\r"));
      int var10006 = 1;
      Setting[] var2 = new Setting[3];
      var10006 = true;
      var10006 = 3 >> 2;
      int var10008 = 1;
      var2[var10006] = this.Rusherhack$64;
      var10008 = 2 ^ 3;
      var2[2 ^ 3] = this.C_0203;
      boolean var11 = true;
      var2[2] = this.member_0404;
      Setting.addSubSettings(var2);
      int var7 = 1;
      Setting[] var3 = new Setting[3];
      var7 = true;
      var7 = 3 & 4;
      var10009 = true;
      var3[var7] = this.Module_E23B24;
      var10009 = 2 ^ 3;
      var3[2 ^ 3] = this.member_0145;
      boolean var15 = true;
      var3[2] = this.member_0386;
      IFeatureConfigurable.registerSettings(var3);
      EnumSetting.setVisibility(this.member_0386::getValue);
      BooleanSetting.setVisibility(this.member_0386::getValue);
   }

   @Override
   public Component[] getComponents() {
      label74: {
         ShortListHudElementImpl6 var4 = this;
         ArrayList var10 = new ArrayList();
         method_0425.Rusherhack$110();
         ColorSetting var10002 = var4.Rusherhack$64;
         Style var7 = Style.withColor(ColorSetting.getValueRGB());
         ColorSetting var3 = var10002;
         Boolean var10003 = (Boolean)Setting.getValue();
         Serializable var6 = Boolean.booleanValue() ? StringCapture.$("uo") : WindowViewHandlerBase.$("I");
         ItemStack var5 = LocalPlayer.getMainHandItem();
         ItemStack var8 = LocalPlayer.getOffhandItem();
         MutableComponent var9 = Component.empty();
         Boolean var10007 = (Boolean)Setting.getValue();
         ArrayList var10008 = Boolean.booleanValue();
         if (var3 == null) {
            if (var10008 != false) {
               Serializable var10009;
               label65: {
                  if (var3 == null) {
                     var10009 = (Boolean)Setting.getValue();
                     if (Boolean.booleanValue()) {
                        Boolean var10011 = (Boolean)Setting.getValue();
                        if (Boolean.booleanValue()) {
                           StringCapture.$("\u0002.&!");
                        } else {
                           WindowViewHandlerBase.$("T\bp\u0007q\bw\r");
                        }
                        break label65;
                     }
                  }

                  var10009 = HudElement.getDisplayName();
               }

               Serializable var11 = var10009;
               Component.literal(var11 + var6);
               MutableComponent.append(MutableComponent.c(var7));
            }

            var10008 = var10;
            if (var3 != null) {
               break label74;
            }

            List.add(MutableComponent.f(C_0433(var5)));
            Boolean var10012 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10008 != false) {
            MutableComponent var12 = Component.empty();
            Boolean var14 = (Boolean)Setting.getValue();
            boolean var10010 = Boolean.booleanValue();
            if (var3 == null) {
               if (var10010) {
                  Boolean var17 = (Boolean)Setting.getValue();
                  String var13 = Boolean.booleanValue() ? StringCapture.$("\u0000))") : WindowViewHandlerBase.$("&\u007f\u000fq\bw\r");
                  Component.literal(var13 + var6);
                  MutableComponent.append(MutableComponent.c(var7));
               }

               List.add(MutableComponent.f(C_0433(var8)));
            }
         }
      }

      int var15 = 3 & 4;
      boolean var18 = true;
      Component[] var16 = new Component[var15];
      var18 = true;
      return List.toArray(var16);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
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
