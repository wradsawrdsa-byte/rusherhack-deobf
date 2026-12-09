package org.rusherhack.client.impl;

import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement.ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;

public final class γ extends ListItem {
   public final IModule ɘ;

   public boolean shouldRemove() {
      boolean var3 = Ď.Ԟ();
      if (!Ď.æ(this.ɘ)) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public γ(Ď var1, ListHudElement var2, IModule var3) {
      IModule var4 = var3;
      γ var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var5.Ϯ = var1, var2);
      var5.ɘ = var4;
   }

   private class_2561 S() {
      boolean var3 = Ď.Ș();
      String var8;
      String var10001 = var8 = IModule.getMetadata();
      if (!var3) {
         if (String.isEmpty()) {
            return class_2561.method_43473();
         }

         Setting.getValue();
      }

      if (!var3) {
         if (var10001 == Ĳ.OFF) {
            return class_2561.method_43473();
         }

         Setting.getValue();
      }

      String var10002;
      switch (Ǹ.ordinal()) {
         case 1:
            var10002 = var8;

            while (false) {
            }

            String.toLowerCase();
            break;
         case 2:
            var10002 = var8;
            String.toUpperCase();
            break;
         default:
            var10002 = var8;
      }

      String var9 = var10002;
      class_2583 var5 = class_2583.method_10977(class_124.field_1080);
      class_2583 var6 = class_2583.method_36139(ColorSetting.getValueRGB());
      Ĳ var10006 = (Ĳ)Setting.getValue();
      switch (Ĳ.ordinal()) {
         case 0:
            while (false) {
            }

            class_5250 var7 = class_2561.method_43470(ԡ.Ǥ("\u0015"));
            class_2561.method_43470(Notification.$("x"));
            class_5250.method_10852(class_5250.method_27696(var5));
            class_2561.method_43470(var9);
            class_5250 var10013 = class_5250.method_10852(class_5250.method_27696(var6));
            class_2561.method_43470(ԡ.Ǥ("h"));
            class_5250.method_10852(class_5250.method_27696(var5));
            return var10013;
         case 1:
            class_2561.method_43470(" " + var9);
            return class_5250.method_27696(var6);
         case 2:
            return class_2561.method_43473();
         default:
            throw new MatchException(null, null);
      }
   }

   public class_2561 getText() {
      String var4 = INamed.getName();
      Ǹ var10002 = (Ǹ)Setting.getValue();
      String var10003;
      switch (Ǹ.ordinal()) {
         case 1:
            var10003 = var4;

            while (false) {
            }

            String.toLowerCase();
            break;
         case 2:
            var10003 = var4;
            String.toUpperCase();
            break;
         default:
            var10003 = var4;
      }

      String var5 = var10003;
      class_2561.method_43470(var5);
      return class_5250.method_10852(S());
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
