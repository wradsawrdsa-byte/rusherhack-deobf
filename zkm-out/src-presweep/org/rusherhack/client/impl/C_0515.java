package org.rusherhack.client.impl;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public abstract class C_0515 extends Z {
   private final IFeature Rusherhack$152;

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var8 = BindSetting$2.ʲ();
      C_0515 var9 = this;
      boolean var10001 = PanelItemBaseImpl.CommandImpl14(var1, var3);
      if (var8 == 0) {
         if (var10001) {
            if (var8 != 0) {
               return (var5 != 0);
            }

            if (var5 == 0) {
               IFeature var10;
               boolean var10002 = (var10 = Y()) instanceof IToggleable;
               if (var8 != 0) {
                  return (boolean)var9;
               }

               if (var10002) {
                  IToggleable.toggle();
                  int var10005 = 3 & 5;
                  return true & true;
               }
            }
         }

         var10001 = var9.mouseClicked(var1, var3, var5);
      }

      return var10001;
   }

   @Override
   public boolean BooleanSetting$2() {
      int var3 = BindSetting$2.Ȁ();
      C_0515 var4 = this;
      IFeature var5 = var4.Rusherhack$152;
      if (var4.Rusherhack$152 instanceof IToggleable) {
         return IToggleable.isToggled();
      }

      boolean var10002 = true;
      return true;
   }

   public C_0515(PanelBase<?> var1, PanelItemBaseImpl var2, IFeature var3) {
      int var6 = BindSetting$2.ʲ();
      PanelBase var7 = var1;
      C_0515 var9 = this;
      IFeature var10 = var3;
      this(var7, var2);
      var9.Rusherhack$152 = var3;
      if (var6 == 0) {
         if (!(var3 instanceof IFeatureConfigurable)) {
            return;
         }

         var10 = var3;
      }

      IFeatureConfigurable var8 = (IFeatureConfigurable)var10;
      C_044B(IFeatureConfigurable.getSettings());
   }

   @Override
   public boolean isVisible() {
      int var3 = BindSetting$2.Ȁ();
      C_0515 var4 = this;
      IFeature var5 = var4.Rusherhack$152;
      boolean var10000 = var4.Rusherhack$152 instanceof IHideable;
      if (var3 != 0) {
         label27:
         if (var10000) {
            boolean var10001 = IHideable.isHidden();
            if (var3 != 0) {
               if (!var10001) {
                  break label27;
               }

               var10001 = false;
               boolean var10003 = true;
            }

            return var10001;
         }

         var10000 = true;
         boolean var10002 = true;
      }

      return var10000;
   }

   public C_0515(PanelBase<?> var1, IFeature var2) {
      IFeature var3 = var2;
      C_0515 var4 = this;
      this(var1, null, var3);
   }

   public IFeature Y() {
      return this.Rusherhack$152;
   }

   @Override
   public String Қ() {
      return INamed.getDisplayName();
   }

   public void C_044B(List<Setting<?>> var1) {
      C_0515 var6 = this;
      BindSetting$2.Ȁ();
      PanelBase var5 = PanelItemBase.getPanel();
      C_0515 var4 = var6;
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var18;
         label134: {
            boolean var10004 = (var11 = (Setting)Iterator.next()) instanceof BooleanSetting;
            if (var4 != false) {
               if (var10004) {
                  BooleanSetting var7 = (BooleanSetting)var11;
                  var18 = var11;
                  PanelItemBase.addSubItem(new Ά(var5, var6, var7));
                  break label134;
               }

               var10004 = var11 instanceof NumberSetting;
            }

            if (var4 != false) {
               if (var10004) {
                  NumberSetting var8 = (NumberSetting)var11;
                  var18 = var11;
                  PanelItemBase.addSubItem(new RusherhackImpl16(var5, var6, var8));
                  break label134;
               }

               var10004 = var11 instanceof EnumSetting;
            }

            if (var4 != false) {
               var18 = var11;
               if (var10004) {
                  EnumSetting var9 = (EnumSetting)var11;
                  var18 = var11;
                  PanelItemBase.addSubItem(new RusherhackImpl8(var5, var6, var9));
                  if (var4 != false) {
                     break label134;
                  }
               }

               var10004 = var18 instanceof StringSetting;
            }

            if (var10004) {
               StringSetting var10;
               var18 = var10 = (StringSetting)var11;
               if (var4 == false) {
                  break label134;
               }

               StringSetting.getOptions();
               if (!LinkedHashSet.isEmpty()) {
                  PanelItemBase.addSubItem(new RusherhackImpl8(var5, var6, var10));
                  break label134;
               }

               PanelItemBase.addSubItem(new Ӥ(var5, var6, var10));
            }

            var18 = var11;
         }

         boolean var22 = var18 instanceof OptionSetting;
         var18 = var11;
         if (var4 != false) {
            if (var22) {
               OptionSetting var14 = (OptionSetting)var11;
               PanelItemBase.addSubItem(new RusherhackImpl8(var5, var6, var14));
               continue;
            }

            var22 = var11 instanceof ColorSetting;
            var18 = var11;
         }

         label136: {
            if (var4 != false) {
               if (var22) {
                  ColorSetting var15 = (ColorSetting)var18;
                  PanelItemBase.addSubItem(new RusherhackImpl21(var5, var6, var15));
                  continue;
               }

               var20 = var18 instanceof BindSetting;
               if (var4 == false) {
                  break label136;
               }

               var22 = var20;
               var18 = var11;
            }

            if (var22) {
               BindSetting var16 = (BindSetting)var18;
               PanelItemBase.addSubItem(new RusherhackImpl53(var5, var6, var16));
               continue;
            }

            var20 = var18 instanceof ListSetting;
         }

         label138: {
            if (var4 != false) {
               label91: {
                  if (var20) {
                     ListSetting var17;
                     var18 = var17 = (ListSetting)var11;
                     if (var4 == false) {
                        break label91;
                     }

                     if (ListSetting.getPossibleElements() != null) {
                        PanelItemBase.addSubItem(new RusherhackImpl14(var5, var6, var17));
                        if (var4 != false) {
                           continue;
                        }
                     }
                  }

                  var18 = var11;
               }

               if (var4 == false) {
                  break label138;
               }

               var20 = var18 instanceof NullSetting;
            }

            if (!var20) {
               continue;
            }

            var18 = var11;
         }

         NullSetting var12 = (NullSetting)var18;
         PanelItemBase.addSubItem(new RusherhackImpl41<>(var5, var6, var12));
         if (var4 == false) {
            break;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
