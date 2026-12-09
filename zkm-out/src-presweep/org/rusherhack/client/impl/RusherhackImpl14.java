package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl14<T> extends RusherhackImpl41<ListSetting<T>> {
   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ResizeableWindow$2.İ();
      int var9 = var5;
      RusherhackImpl14 var10 = this;
      boolean var10001 = ListSetting.isToggleable();
      if (!var8) {
         if (var10001) {
            boolean var10002 = PanelItemBaseImpl.CommandImpl14(var1, var3);
            if (var8) {
               return (boolean)var10;
            }

            if (var10002) {
               if (var8) {
                  return (boolean)var10;
               }

               if (var9 == 0) {
                  int var10004;
                  label37: {
                     var10004 = ListSetting.isToggled();
                     if (!var8) {
                        if (var10004 == 0) {
                           var10004 = 3 >> 1;
                           int var11 = 3 >> 1;
                           break label37;
                        }

                        var10004 = 0;
                     }

                     boolean var10006 = true;
                  }

                  ListSetting.setToggled((var10004 != 0));
                  int var12 = 5 >> 2;
                  return (5 >> 2 != 0);
               }
            }
         }

         var10001 = var10.mouseClicked(var1, var3, var9);
      }

      return var10001;
   }

   public static Setting Rusherhack$38(RusherhackImpl14 var0) {
      return var0.Module_653C6C;
   }

   public RusherhackImpl14(PanelBase<?> var1, PanelItemBaseImpl var2, ListSetting<T> var3) {
      ListSetting var4 = var3;
      RusherhackImpl14 var5 = this;
      this(var1, var2, var4);
   }

   @Override
   public void C_044B(List<Setting<?>> var1) {
      List var2 = var1;
      RusherhackImpl14 var3 = this;
      PanelItemBase.addSubItem(new g(var3, var3.panel, var3));
      var2.C_044B(var3);
   }

   @Override
   public boolean BooleanSetting$2() {
      return ListSetting.isToggled();
   }

   public static Setting Ř(RusherhackImpl14 var0) {
      return var0.Module_653C6C;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
