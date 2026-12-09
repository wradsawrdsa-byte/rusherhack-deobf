package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.TickRateManager;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ListHudElement$ListItem$3 extends ListHudElement$ListItem {
   public MobEffectInstance C_01EA;
   public final Holder<MobEffect> member_0262;
   private static final Map e = new HashMap(13);

   public ListHudElement$ListItem$3(ListHudElementImpl2 var1, ListHudElement var2, MobEffectInstance var3) {
      MobEffectInstance var11 = var3;
      ListHudElement$ListItem$3 var12 = this;
      var12.member_02E2 = var1;
      this(var1, var2);
      var11.member_0262 = MobEffectInstance.getEffect();
      ListHudElement$ListItem$3 var10 = var12;
      ((ListHudElement$ListItem$3)var11).C_01EA = var10;
   }

   @Override
   public boolean shouldRemove() {
      Setting[] var3 = method_0425.Rusherhack$110();
      label25:
      if (var3 != null || Globals.mc.player != null) {
         boolean var10001 = LocalPlayer.hasEffect(this.member_0262);
         if (var3 == null) {
            if (!var10001) {
               break label25;
            }

            var10001 = false;
            boolean var10003 = true;
         }

         return var10001;
      }

      boolean var4 = true;
      return true;
   }

   @Override
   public void render(RenderContext var1, int var2) {
      Setting[] var5;
      ListHudElement$ListItem$3 var6;
      MobEffectInstance var10004;
      label91: {
         var5 = method_0425.Rusherhack$110();
         var6 = this;
         ListHudElement$ListItem.getParent();
         var23 = HudElement.getAlignment();
         Boolean var10003 = (Boolean)Setting.getValue();
         var10004 = Boolean.booleanValue();
         label90:
         if (var5 == null) {
            if (var10004 != false) {
               var10004 = var6.C_01EA;
               boolean var10005 = MobEffectInstance.showIcon();
               if (var5 != null) {
                  break label90;
               }

               if (var10005) {
                  int var10007 = 2 ^ 3;
                  break label91;
               }
            }

            var10004 = false;
         }

         boolean var10006 = true;
      }

      MobEffectInstance var7;
      HudElement$Alignment var28;
      label81: {
         label98: {
            var7 = var10004;
            label78:
            if (var5 == null) {
               if (var7 != false) {
                  var28 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label81;
                  }

                  if (var28 != false) {
                     break label98;
                  }

                  var28 = var23;
                  boolean var29 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label81;
                  }

                  if (var29) {
                     break label98;
                  }

                  boolean var31 = HudElement$Alignment.equals(HudElement$Alignment.TOP_CENTER);
                  if (var5 != null) {
                     break label78;
                  }

                  if (var31) {
                     break label98;
                  }
               }

               boolean var27 = false;
            }

            var28 = true;
            boolean var30 = true;
            break label81;
         }

         var28 = true;
         boolean var32 = true;
      }

      HudElement$Alignment var8 = var28;
      ListHudElement$ListItem.getFontRenderer();
      getText();
      Object var10009 = var8 != false ? 10.0 : 0.0;
      int var13 = ListHudElement$ListItem.getColor(var2);
      ListHudElement$ListItem$3 var15 = var6;
      double var17 = 0.0;
      IFontRenderer.drawString((FormattedText)var10009, var17, (double)var15, var13);
      if (var7 != false) {
         GuiGraphics var25 = RenderContext.graphics();
         Matrix3x2fStack var26 = RenderContext.pose();
         Identifier var24 = Gui.getMobEffectSprite(MobEffectInstance.getEffect());
         Matrix3x2fStack.pushMatrix();
         ListHudElement$ListItem$3 var10014;
         if (var26 != false) {
            var10014 = 0.0F;
         } else {
            var10014 = var6;
            float var10015 = (float)(getWidth() - 10.0);
         }

         Matrix3x2fStack.translate((float)var10014, 0.0F);
         Matrix3x2fStack.scale(0.5F, 0.5F);
         int var10021 = 3 >> 2;
         boolean var10023 = true;
         int var10022 = 2 & 5;
         boolean var10024 = true;
         boolean var10025 = true;
         boolean var10026 = true;
         int var18 = 18;
         int var19 = 18;
         int var20 = var10022;
         int var21 = var10021;
         Identifier var22 = var24;
         GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var22, var21, var20, var19, var18);
         Matrix3x2fStack.popMatrix();
      }
   }

   @Override
   public double getWidth() {
      Boolean var10005;
      MobEffectInstance var10006;
      Setting[] var3 = method_0425.Rusherhack$110();
      ListHudElement$ListItem.getFontRenderer();
      IFontRenderer.getStringWidth(ListHudElement$ListItem.toString());
      var10005 = (Boolean)Setting.getValue();
      var10006 = Boolean.booleanValue();
      label26:
      if (var3 == null) {
         if (var10006 != 0) {
            var10006 = this.C_01EA;
            int var10007 = MobEffectInstance.showIcon();
            if (var3 != null) {
               break label26;
            }

            if (var10007) {
               var10007 = 10;
               boolean var10009 = true;
               return var10005 + (double)var10006;
            }
         }

         var10006 = false;
      }

      boolean var10008 = true;
      return var10005 + (double)var10006;
   }

   @Override
   public Component getText() {
      MutableComponent var4;
      label42: {
         ListHudElement$ListItem$3 var5 = this;
         method_0425.Rusherhack$110();
         MutableComponent var10001 = Component.empty();
         var4 = MutableComponent.append(ListHudElementImpl2.member_013F(var5.C_01EA));
         MutableComponent var3 = var10001;
         ListHudElementImpl2.member_01C7(var5.member_02E2);
         ListHudElement$ColorMode var10002 = (ListHudElement$ColorMode)Setting.getValue();
         BooleanSetting var10003 = ListHudElement$ColorMode.equals(ListHudElement$ColorMode.DYNAMIC);
         if (var3 == null) {
            if (var10003 != false) {
               MobEffectInstance.getEffect();
               MobEffect var10007 = (MobEffect)Holder.value();
               MutableComponent.c(Style.withColor(MobEffect.getColor()));
            }

            if (var3 != null) {
               break label42;
            }

            var10003 = var5.member_02E2.AutoEat;
            Boolean var10004 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10003 == false) {
            return var4;
         }
      }

      float var14 = 1.0F;
      ClientLevel var10005 = Globals.mc.level;
      TickRateManager var10006 = ClientLevel.tickRateManager();
      float var10 = TickRateManager.tickrate();
      TickRateManager var11 = var10006;
      Component var12 = MobEffectUtil.formatDuration((MobEffectInstance)var10005, (float)var11, var10);
      Component.empty();
      Boolean var15 = (Boolean)Setting.getValue();
      MutableComponent.f(Boolean.booleanValue() ? RusherhackImpl31.p("j") : "");
      MutableComponent.append(var12);
      Boolean var10011 = (Boolean)Setting.getValue();
      MutableComponent.f(Boolean.booleanValue() ? Animation.$("4") : "");
      MutableComponent var13 = MutableComponent.c(Style.withColor(ColorSetting.getValueRGB()));
      MutableComponent.append(CommonComponents.SPACE);
      MutableComponent.append(var13);
      return var4;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
