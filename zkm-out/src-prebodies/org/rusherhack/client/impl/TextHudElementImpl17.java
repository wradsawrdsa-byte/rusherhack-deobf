package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class TextHudElementImpl17 extends TextHudElement {
   private final BooleanSetting Rusherhack$67;
   private final BooleanSetting Module_2B0DD0;
   private final NumberSetting<Double> member_00C8;
   private final ColorSetting member_04D6;
   private final BooleanSetting member_039C;
   private final EnumSetting<member_0547> f;
   private final BooleanSetting drawnCommand;
   private final StringSetting C_0578;
   private static final Map q = new HashMap(13);

   @Override
   public double getScale() {
      super.getScale();
      return (Double)Setting.getValue() * Double.doubleValue();
   }

   public TextHudElementImpl17() {
      member_0547.C_03BB();
      super(CommandException.$("nwIf"));
      this.member_00C8 = new NumberSetting<>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("Ls~|z"), 1.0, 0.5, 2.0);
      this.f = new EnumSetting<>(CommandException.$("nwIf\u007f|O\u007f"), member_0547.ONE);
      String var10010 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("Kuld.");
      int var10013 = 3 & 5;
      this.Module_2B0DD0 = new BooleanSetting(var10010, true & true);
      String var10009 = CommandException.$("F_aN \u001apOf\u001aaOp\u001aa_fN{Tu");
      int var10012 = 3 >> 1;
      this.member_039C = new BooleanSetting(var10009, Boolean.valueOf((3 >> 1 != 0)));
      String var10008 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("^^PDWUM0P^Z0S_S");
      int var10011 = 3 >> 1;
      this.drawnCommand = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = CommandException.$("{^y\u001asTkW}Hw");
      int var20 = 3 & 5;
      this.Rusherhack$67 = new BooleanSetting(var10007, true & true);
      this.member_04D6 = new ColorSetting(org.rusherhack.client.impl.render.RenderImpl7.C_022D("dzck0|\u007fs\u007fm"), Color.CYAN);
      this.C_0578 = new StringSetting(CommandException.$("f_aN2IfH{Tu"), org.rusherhack.client.impl.render.RenderImpl7.C_022D("dzck"));
      BooleanSetting var10001 = this.member_039C;
      int var10004 = 5 >> 2;
      Setting[] var10002 = new Setting[5 >> 2];
      int var5 = 1;
      var5 = 3 >> 2;
      int var10006 = 1;
      var10002[var5] = this.drawnCommand;
      Setting.addSubSettings(var10002);
      BooleanSetting var3 = var10001;
      int var7 = 1;
      var10002 = new Setting[2];
      var7 = true;
      var7 = 2 & 5;
      var10006 = true;
      var10002[var7] = this.member_039C;
      var10006 = 3 & 5;
      var10002[3 & 5] = this.Rusherhack$67;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[5];
      var10005 = true;
      var10005 = 5 >> 3;
      boolean var15 = true;
      var10003[var10005] = this.member_00C8;
      int var16 = 5 >> 2;
      var10003[5 >> 2] = this.f;
      boolean var17 = true;
      var10003[2] = this.Module_2B0DD0;
      boolean var18 = true;
      var10003[3] = this.member_04D6;
      boolean var19 = true;
      var10003[4] = this.C_0578;
      IFeatureConfigurable.registerSettings(var10003);
      var10006 = 2 ^ 3;
      HudElement.setToggled(true ^ true);
      if (var3 == false) {
         Setting.member_01EC(true);
      }
   }

   @Override
   public String getText() {
      return CommandException.$("NzSa\u001a{I2[|\u001awJ{Y2NwIf");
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
