package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.awt.Color;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.IKey;

public final class ListHudElement$ListItem$4 extends ListHudElement$ListItem {
   public final ToggleableModule Module_A04050;

   @Override
   public int getColor(int var1) {
      boolean var4 = ListHudElementImpl4.Module_46A647();
      ListHudElement$ListItem$4 var5 = this;
      ColorSetting var10001 = ToggleableModule.isToggled();
      if (var4) {
         if (var10001 != 0) {
            ColorSetting.getValue();
            return Color.getRGB();
         }

         var10001 = var5.RusherhackImpl3.Module_F4BD25;
         ColorSetting.getValue();
         Color.getRGB();
      }

      return (int)var10001;
   }

   @Override
   public boolean shouldRemove() {
      boolean var3 = ListHudElementImpl4.Module_46A647();
      if (!Ӱ.ϙ(this.Module_A04050)) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public class_2561 getText() {
      ListHudElement$ListItem$4 var4 = this;
      ListHudElementImpl4.Module_46A647();
      ToggleableModule var10001 = var4.Module_A04050;
      String var6 = Module.getName();
      ToggleableModule var3 = var10001;
      org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      BindManagerBase.getBindRegistry();
      IKey var5;
      if ((var5 = (IKey)Object2ObjectMap.get(var4.Module_A04050)) != null) {
         int var10006;
         label21: {
            var10006 = var5 instanceof KeyboardKey;
            if (var3 != false) {
               if (var10006 == 0) {
                  var10006 = 3 & 5;
                  int var7 = 3 & 5;
                  break label21;
               }

               var10006 = 0;
            }

            boolean var10008 = true;
         }

         var6 = String.concat(" [" + IKey.getLabel((var10006 != 0)) + "]");
      }

      return class_2561.method_43470(var6);
   }

   public ListHudElement$ListItem$4(Ӱ var1, ListHudElement var2, ToggleableModule var3) {
      ToggleableModule var4 = var3;
      ListHudElement$ListItem$4 var5 = this;
      this(var5.RusherhackImpl3 = var1, var2);
      var5.Module_A04050 = var4;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
