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
   private double Ρ;
   private final EnumSetting<C_043A> ScaledElementBaseImpl = new EnumSetting<>(Scrollbar.$("q+]=I<Y#Y H"), C_043A.BPS);
   private final LinkedList<Double> Rusherhack$130;
   private final NumberSetting<Double> Ǹ;
   private final BooleanSetting RusherhackImpl9;
   private static final Map p = new HashMap(13);

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: astore 4
      // 03: aload 4
      // 05: checkcast org/rusherhack/client/impl/TextHudElementImpl2
      // 08: getfield org/rusherhack/client/impl/TextHudElementImpl2.Ρ D
      // 0b: bipush 2
      // 0c: bipush 1
      // 0d: dup
      // 0e: pop2
      // 0f: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 12: ldc " b/s"
      // 14: invokedynamic makeConcatWithConstants (DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 19: astore 3
      // 1a: aload 4
      // 1c: checkcast org/rusherhack/client/impl/TextHudElementImpl2
      // 1f: getfield org/rusherhack/client/impl/TextHudElementImpl2.Ρ D
      // 22: ldc2_w 3.6
      // 25: dmul
      // 26: bipush 4
      // 27: bipush 5
      // 28: ixor
      // 29: dup
      // 2a: dup
      // 2b: pop2
      // 2c: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 2f: ldc " km/h"
      // 31: invokedynamic makeConcatWithConstants (DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 36: astore 0
      // 37: aload 4
      // 39: checkcast org/rusherhack/client/impl/TextHudElementImpl2
      // 3c: getfield org/rusherhack/client/impl/TextHudElementImpl2.ScaledElementBaseImpl Lorg/rusherhack/core/setting/EnumSetting;
      // 3f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 42: checkcast org/rusherhack/client/impl/C_043A
      // 45: invokestatic org/rusherhack/client/impl/C_043A.ordinal ()I
      // 48: tableswitch 28 0 2 38 44 46
      // 64: new java/lang/MatchException
      // 67: dup
      // 68: aconst_null
      // 69: dup
      // 6a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 6d: athrow
      // 6e: aload 3
      // 6f: bipush 0
      // 70: ifne 6f
      // 73: areturn
      // 74: aload 0
      // 75: areturn
      // 76: aload 0
      // 77: aload 3
      // 78: ldc " ("
      // 7a: swap
      // 7b: ldc ")"
      // 7d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 82: areturn
   }

   @Subscribe
   private void RusherhackImpl39(EventPlayerUpdate var1) {
      TextHudElementImpl2 var14 = this;
      Setting[] var10000 = Х.Rusherhack$110();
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
      var10006.Ρ = var11;
   }

   public TextHudElementImpl2() {
      super(Pair.$("z8L-M"));
      String var10010 = Pair.$("h>L:H/L");
      int var10011 = 2 & 5;
      boolean var10013 = true;
      this.RusherhackImpl9 = new BooleanSetting(var10010, Boolean.valueOf((var10011 != 0)));
      this.Ǹ = new NumberSetting<>(Scrollbar.$("\u001aU#Y"), 2.0, 0.5, 10.0);
      this.Rusherhack$130 = new LinkedList<>();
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
      var10003[var10005] = this.ScaledElementBaseImpl;
      var10007 = 5 >> 2;
      var10003[5 >> 2] = this.RusherhackImpl9;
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
