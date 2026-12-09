package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.multiplayer.ClientPacketListener;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class TextHudElementImpl16 extends TextHudElement {
   private final BooleanSetting Rusherhack$88;
   private final BooleanSetting member_0464;
   private static final Map p = new HashMap(13);

   public TextHudElementImpl16() {
      super(RenderContext.$("\u000bk(o"));
      String var10004 = InputBuilder.$("pL@LW]\u0014yFFLP");
      String var10005 = RenderContext.$("\u0016b*}e~-oed$g **le~-oez7e=sek&i*\u007f+~");
      int var10006 = 2 & 5;
      boolean var10008 = true;
      this.Rusherhack$88 = new BooleanSetting(var10004, var10005, Boolean.valueOf((var10006 != 0)));
      String var10003 = InputBuilder.$("z\\FC\tVF@A");
      int var2 = 3 >> 2;
      int var7 = 1;
      (new BooleanSetting(var10003, Boolean.valueOf((var2 != 0)))).member_0464 = BooleanSetting.setVisibility(this.Rusherhack$88::getValue);
      HudElement.setDescription(RenderContext.$("\u0016b*}e~-oez)k<o7*+k(o"));
      int var4 = 3 >> 1;
      Setting[] var1 = new Setting[3 >> 1];
      boolean var5 = true;
      int var6 = 2 & 5;
      boolean var10007 = true;
      var1[var6] = this.member_0464;
      Setting.addSubSettings(var1);
      var7 = 3 & 5;
      Setting[] var3 = new Setting[3 & 5];
      int var9 = 1;
      var9 = 3 ^ 3;
      var10008 = true;
      var3[var9] = this.Rusherhack$88;
      IFeatureConfigurable.registerSettings(var3);
   }

   @Override
   public String getText() {
      TextHudElementImpl16 var4 = this;
      method_0425.Rusherhack$110();
      User var10002 = Minecraft.getUser();
      String var11 = User.getName();
      User var3 = var10002;
      Boolean var10003 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         ClientPacketListener var10005 = Minecraft.getConnection();
         if (var3 == null) {
            if (var10005 == null) {
               return var11;
            }

            Minecraft.getConnection();
         }

         ClientPacketListener.getLocalGameProfile();
         String var5 = GameProfile.name();
         BooleanSetting var10008 = String.equals(var5);
         if (var3 == null) {
            if (var10008 != false) {
               return var11;
            }

            var10008 = var4.member_0464;
            Boolean var10009 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10008 != false) {
            String var12 = InputBuilder.$("\fG\t\u001c\fG\u0000");
            int var10011 = 1;
            Object[] var13 = new Object[2];
            var10011 = true;
            var10011 = 2 & 5;
            int var10013 = 1;
            var13[var10011] = var11;
            var10013 = 3 & 5;
            var13[3 & 5] = var5;
            Object[] var10 = var13;
            return String.format(var12, var10);
         } else {
            return var5 + "*";
         }
      } else {
         return var11;
      }
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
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
