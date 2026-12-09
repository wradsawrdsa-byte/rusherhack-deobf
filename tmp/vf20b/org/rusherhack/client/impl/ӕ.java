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
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Pair;

public final class ӕ extends TextHudElement {
   private double Ρ;
   private final EnumSetting<к> Ӳ = new EnumSetting(Scrollbar.$("q+]=I<Y#Y H"), к.BPS);
   private final LinkedList<Double> º;
   private final NumberSetting<Double> Ǹ;
   private final BooleanSetting ě;
   private static final Map p = new HashMap(13);

   public String getText() {
      ӕ var4 = this;
      int var10003 = 1;
      String var3 = MathUtils.round(var4.Ρ, 2) + " b/s";
      double var10000 = var4.Ρ * 3.6;
      var10003 = 4 ^ 5;
      String var5 = MathUtils.round(var10000, 4 ^ 5) + " km/h";
      к var10001 = (к)Setting.getValue();
      switch (к.ordinal()) {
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
   private void Ⱦ(EventPlayerUpdate var1) {
      ӕ var14 = this;
      Setting[] var10000 = Х.ʊ();
      double var5 = PlayerUtils.getCurrentSpeed() * ձ.Ѹ * 20.0;
      Setting[] var4 = var10000;
      LinkedList var10001 = var14.º;
      LinkedList.add(var5);

      ӕ var10006;
      while (true) {
         var10001 = ((ӕ)var10001).º;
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
      var10006.Ρ = var11;
   }

   public ӕ() {
      super(Pair.$("z8L-M"));
      String var10010 = Pair.$("h>L:H/L");
      int var10011 = 2 & 5;
      boolean var10013 = true;
      this.ě = new BooleanSetting(var10010, Boolean.valueOf((var10011 != 0)));
      this.Ǹ = new NumberSetting(Scrollbar.$("\u001aU#Y"), 2.0, 0.5, 10.0);
      this.º = new LinkedList<>();
      double var7 = 0.0;
      this.Ρ = var7;
      HudElement.setDescription(Pair.$("\u001cA-\t8E)P-[oZhJ=[:L&]hZ8L-M"));
      int var10004 = 5 >> 2;
      Setting[] var10002 = new Setting[5 >> 2];
      int var9 = 1;
      var9 = 5 >> 3;
      boolean var10006 = true;
      var10002[var9] = this.Ǹ;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[2];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = this.Ӳ;
      var10007 = 5 >> 2;
      var10003[5 >> 2] = this.ě;
      IFeatureConfigurable.registerSettings(var10003);
   }

   private static MatchException a(MatchException var0) {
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
