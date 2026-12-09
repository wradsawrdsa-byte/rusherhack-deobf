package org.rusherhack.client.impl;

import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;

public final class ListHudElement$ListItem$2 extends ListHudElement$ListItem {
   public final IModule C_0258;

   @Override
   public boolean shouldRemove() {
      boolean var3 = ListHudElementImpl4.Module_46A647();
      if (!ListHudElementImpl4.member_00E6(this.C_0258)) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public ListHudElement$ListItem$2(ListHudElementImpl4 var1, ListHudElement var2, IModule var3) {
      IModule var4 = var3;
      ListHudElement$ListItem$2 var5 = this;
      this(var5.member_03EE = var1, var2);
      var5.C_0258 = var4;
   }

   private class_2561 S() {
      boolean var3 = ListHudElementImpl4.AutoEat();
      String var8;
      String var10001 = var8 = IModule.getMetadata();
      if (!var3) {
         if (String.isEmpty()) {
            return class_2561.method_43473();
         }

         Setting.getValue();
      }

      if (!var3) {
         if (var10001 == Rusherhack$9.OFF) {
            return class_2561.method_43473();
         }

         Setting.getValue();
      }

      String var10002;
      switch (C_01F9.ordinal()) {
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
      Rusherhack$9 var10006 = (Rusherhack$9)Setting.getValue();
      switch (Rusherhack$9.ordinal()) {
         case 0:
            while (false) {
            }

            class_5250 var7 = class_2561.method_43470(method_0521.member_01E4("\u0015"));
            class_2561.method_43470(Notification.$("x"));
            class_5250.method_10852(class_5250.method_27696(var5));
            class_2561.method_43470(var9);
            class_5250 var10013 = class_5250.method_10852(class_5250.method_27696(var6));
            class_2561.method_43470(method_0521.member_01E4("h"));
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

   @Override
   public class_2561 getText() {
      String var4 = INamed.getName();
      C_01F9 var10002 = (C_01F9)Setting.getValue();
      String var10003;
      switch (C_01F9.ordinal()) {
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
      return class_5250.method_10852(BlockListSetting$4());
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
