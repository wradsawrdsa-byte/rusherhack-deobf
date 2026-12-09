package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class TextHudElementImpl13 extends TextHudElement {
   private final EnumSetting<Render$20> P;
   private final BooleanSetting ListHudElement$ListItem$2;
   private static final Map p = new HashMap(13);

   @Override
   public String getLabel() {
      Render$20 var10001 = (Render$20)Setting.getValue();
      return Render$20.equals(Render$20.TICKS) ? PlayerMessage.$("\u00158\u0012") : PlayerInput.$("i\u001c^\u001e\u00109X\u001bZ\u0001U");
   }

   @Override
   public String getText() {
      Ӟ.Ϸ();
      Boolean var10003 = (Boolean)Setting.getValue();
      float var11 = C_023F.getTPS(Boolean.booleanValue());
      Boolean var3 = var10003;
      Render$20 var10004 = (Render$20)Setting.getValue();
      int var10005 = Render$20.equals(Render$20.TICKS);
      if (var3 == null) {
         if (var10005 != 0) {
            String var13 = PlayerInput.$("P\u0013G[");
            int var17 = 5 >> 2;
            Object[] var14 = new Object[5 >> 2];
            int var18 = 1;
            var18 = 3 >> 2;
            boolean var20 = true;
            var14[var18] = var11;
            Object[] var9 = var14;
            return String.format(var13, var9);
         }

         float var21;
         var10005 = (var21 = var11 - 0.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
      }

      if (var10005 > 0) {
         String var12 = PlayerMessage.$("MoZ'\u00052");
         int var10008 = 2 ^ 3;
         Object[] var10006 = new Object[2 ^ 3];
         int var15 = 1;
         var15 = 3 >> 2;
         boolean var10010 = true;
         var10006[var15] = 1000.0F / var11;
         Object[] var10 = var10006;
         return String.format(var12, var10);
      } else {
         return PlayerInput.$("\u001bH\u0019Q");
      }
   }

   public TextHudElementImpl13() {
      int var10001 = 2;
      super(PlayerInput.$("i%n"));
      this.P = new EnumSetting<>(PlayerMessage.$("%.\f$"), Render$20.TICKS);
      String var10007 = PlayerInput.$("~\u0019\\\u0018M\u0010Y");
      int var10008 = 2 & 5;
      boolean var10010 = true;
      this.ListHudElement$ListItem$2 = new BooleanSetting(var10007, Boolean.valueOf((var10008 != 0)));
      HudElement.setDescription(
         PlayerMessage.$(
            "\u0015\u0000$H/\u001d,\n$\u001aa\u0007'H5\u0001\"\u00032H5\u0000$H2\r3\u001e$\u001aa\u00012H1\u001a.\u000b$\u001b2\u0001/\u000fa\u0018$\u001aa\u001b$\u000b.\u0006%"
         )
      );
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 2 & 5;
      int var10006 = 1;
      var10002[var10004] = this.P;
      var10006 = 5 >> 2;
      var10002[5 >> 2] = this.ListHudElement$ListItem$2;
      IFeatureConfigurable.registerSettings(var10002);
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
