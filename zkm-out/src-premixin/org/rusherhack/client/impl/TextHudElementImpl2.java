package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class TextHudElementImpl2 extends TextHudElement {
   private double member_03A1;
   private final EnumSetting<C_043A> ScaledElementBaseImpl = new EnumSetting<>(Scrollbar.$("q+]=I<Y#Y H"), C_043A.BPS);
   private final LinkedList<Double> Rusherhack$130;
   private final NumberSetting<Double> field_01F8;
   private final BooleanSetting RusherhackImpl9;
   private static final Map p = new HashMap(13);

   @Override
   public String getText() {
      TextHudElementImpl2 var4 = this;
      int var10003 = 1;
      String var3 = MathUtils.round(var4.member_03A1, 2) + " b/s";
      double var10000 = var4.member_03A1 * 3.6;
      var10003 = 4 ^ 5;
      String var5 = MathUtils.round(var10000, 4 ^ 5) + " km/h";
      C_043A var10001 = (C_043A)Setting.getValue();
      switch (C_043A.ordinal()) {
         case 0:
            while (false) {
            }

            return var3;
         case 1:
            return var5;
         case 2:
            return var5 + " (" + var3 + ")";
         default:
            throw new MatchException(null, null);
      }
   }

   @Subscribe
   private void RusherhackImpl39(EventPlayerUpdate var1) {
      TextHudElementImpl2 var14 = this;
      Setting[] var10000 = method_0425.Rusherhack$110();
      double var5 = PlayerUtils.getCurrentSpeed() * Module_ADEFEA.C_0478 * 20.0;
      Setting[] var4 = var10000;
      LinkedList var10001 = var14.Rusherhack$130;
      LinkedList.add(var5);

      TextHudElementImpl2 var10006;
      while (true) {
         var10001 = ((TextHudElementImpl2)var10001).Rusherhack$130;
         double var10002 = LinkedList.size();
         Double var10004 = (Double)Setting.getValue();
         double var10005 = Double.doubleValue();
         var10006 = 20.0;
         if (var10004 > var10005 * 20.0) {
            LinkedList.removeFirst();
            if (var4 == null) {
               continue;
            }
         } else {
            if (var4 != null) {
               break;
            }

            Setting.getValue();
         }

         if (Boolean.booleanValue()) {
            var10006 = var14;
            if (var4 != null) {
               break;
            }

            LinkedList.stream();
            Stream.mapToDouble(Number::doubleValue);
            OptionalDouble var13 = DoubleStream.average();
            if (OptionalDouble.isPresent()) {
               var5 = OptionalDouble.getAsDouble();
            }
         }

         var10006 = var14;
         break;
      }

      double var11 = var5;
      var10006.member_03A1 = var11;
   }

   public TextHudElementImpl2() {
      super(Pair.$("z8L-M"));
      String var10010 = Pair.$("h>L:H/L");
      int var10011 = 2 & 5;
      boolean var10013 = true;
      this.RusherhackImpl9 = new BooleanSetting(var10010, Boolean.valueOf((var10011 != 0)));
      this.field_01F8 = new NumberSetting<>(Scrollbar.$("\u001aU#Y"), 2.0, 0.5, 10.0);
      this.Rusherhack$130 = new LinkedList<>();
      double var7 = 0.0;
      this.member_03A1 = var7;
      HudElement.setDescription(Pair.$("\u001cA-\t8E)P-[oZhJ=[:L&]hZ8L-M"));
      int var10004 = 5 >> 2;
      Setting[] var10002 = new Setting[5 >> 2];
      int var9 = 1;
      var9 = 5 >> 3;
      boolean var10006 = true;
      var10002[var9] = this.field_01F8;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[2];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = this.ScaledElementBaseImpl;
      var10007 = 5 >> 2;
      var10003[5 >> 2] = this.RusherhackImpl9;
      IFeatureConfigurable.registerSettings(var10003);
   }

   private static MatchException keyCodec(MatchException var0) {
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
