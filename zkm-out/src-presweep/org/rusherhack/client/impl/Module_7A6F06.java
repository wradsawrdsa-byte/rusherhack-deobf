package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_357;
import net.minecraft.class_4068;
import net.minecraft.class_412;
import net.minecraft.class_4185;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_5250;
import net.minecraft.class_526;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_9112;
import net.minecraft.class_4185.class_4241;
import net.minecraft.class_4185.class_7840;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_7A6F06 extends ToggleableModule {
   public final NumberSetting<Double> Ē;
   public long Module_2A3B58;
   private static class_642 ā = null;
   private class_4185 HudManagerImpl;
   public static Module_7A6F06 Ŀ;
   public final DecimalFormat C_01D2;
   private class_4185 y;
   private class_357 Λ;
   private final BooleanSetting C_021A;
   private static final long a = 115116891815016L;
   private static final Map e = new HashMap(13);

   @Subscribe(stage = Stage.ON)
   private void C_04B6(EventRenderScreen var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_7A6F06 var10 = this;
      class_437 var5;
      Rusherhack$23 var10001 = var5 = EventRenderScreen.getScreen();
      if (var4 == 0) {
         if (!(var10001 instanceof class_419)) {
            return;
         }

         var10001 = var5;
      }

      class_419 var8;
      var10001 = (var8 = var10001) instanceof Rusherhack$23;
      label68:
      if (var4 == 0) {
         label65:
         if (var10001 != false) {
            Rusherhack$23 var6;
            var10001 = var6 = (Rusherhack$23)var8;
            boolean var10002 = Rusherhack$23.Ҹ();
            if (var4 == 0) {
               if (var10002) {
                  break label65;
               }

               var10002 = false;
            }

            boolean var10004 = true;
            break label68;
         }

         var10001 = true;
         boolean var10003 = true;
      }

      var5 = var10001;
      Double var15 = (Double)Setting.getValue();
      long var12 = (long)(Double.doubleValue() * 1000.0 - (System.currentTimeMillis() - var10.Module_2A3B58));
      if (var10.HudManagerImpl != null) {
         label73: {
            var9 = class_2561.method_43470(PlayerInput.$("|\u0000I\u001ao\u0010^\u001aS\u001bX\u0016I"));
            Object var16 = ToggleableModule.isToggled();
            if (var4 == 0) {
               if (var16 == 0) {
                  class_2561.method_43470(PlayerMessage.$("H\u000e.\u0007"));
                  class_5250.method_10852(class_5250.method_27692(class_124.field_1061));
                  break label73;
               }

               var16 = var9;
               class_2561.method_43470(" " + var12 + "ms");
               class_5250.method_10852(class_5250.method_27692(class_124.field_1060));
               long var17;
               int var10006 = (var17 = var12 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
            }

            if (var4 == 0) {
               if (var16 > 0) {
                  break label73;
               }

               var16 = var5;
            }

            if (var16 != 0) {
               PopupWindow$3();
               return;
            }
         }

         class_4185.method_25355(var9);
      }
   }

   private void PopupWindow$3() {
      RusherHackAPI.schedule(() -> {
         if (ā == null) {
            class_310.method_1507(new class_526(new class_442()));
         } else {
            class_500 var10000 = new class_500(new class_442());
            class_310 var10001 = Globals.mc;
            class_639 var10002 = class_639.method_2950(ā.field_3761);
            int var10004 = 5 >> 3;
            boolean var10006 = true;
            Object var6 = null;
            int var7 = var10004;
            class_642 var8 = ā;
            class_639 var9 = var10002;
            class_310 var10 = var10001;
            class_412.method_36877(var10000, var10, var9, var8, (var7 != 0), (class_9112)var6);
         }
      });
   }

   @Override
   public void onEnable() {
      long var7 = System.currentTimeMillis();
      this.Module_2A3B58 = var7;
   }

   public Module_7A6F06() {
      int var10001 = 2;
      super(
         PlayerMessage.$("\u0000\u001d5\u0007\u0013\r\"\u0007/\u0006$\u000b5"),
         PlayerInput.$("4H\u0001R\u0018\\\u0001T\u0016\\\u0019Q\f\u001d\u0007X\u0016R\u001bS\u0010^\u0001\u001d\u0001RUN\u0010O\u0003X\u0007N"),
         ModuleCategory.MISC
      );
      (new NumberSetting<Double>(PlayerMessage.$("\u0005\r-\t8"), 5.0, 1.0, 60.0)).Ē = NumberSetting.incremental(0.1);
      String var10014 = PlayerInput.$("=T\u0011X");
      int var10015 = 3 >> 2;
      boolean var10017 = true;
      this.C_021A = new BooleanSetting(var10014, Boolean.valueOf((var10015 != 0)));
      Module_7A6F06 var7 = this;
      ((Module_7A6F06)null).y = var7;
      Module_7A6F06 var8 = this;
      ((Module_7A6F06)null).HudManagerImpl = var8;
      Module_7A6F06 var9 = this;
      ((Module_7A6F06)null).Λ = var9;
      this.C_01D2 = new DecimalFormat(PlayerMessage.$("qFb"));
      Ŀ = this;
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = this.Ē;
      var10006 = 5 >> 2;
      var10002[5 >> 2] = this.C_021A;
      Module.registerSettings(var10002);
   }

   @Override
   public boolean isListening() {
      int var3 = RusherhackImpl33.Ӆ();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (!Boolean.booleanValue()) {
         int var4 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   @Subscribe
   private void Մ(org.rusherhack.client.impl.events.game.EventImpl7 var1) {
      ā = org.rusherhack.client.impl.events.game.EventImpl7.Ɏ();
   }

   @Subscribe
   private void RotationManagerImpl(EventScreen$BuildButtons var1) {
      long var2 = a ^ 139556249207761L;
      int var4 = RusherhackImpl33.Ӆ();
      Module_7A6F06 var19 = this;
      class_437 var8;
      class_437 var10001 = var8 = EventScreen.getScreen();
      if (var4 != 0) {
         if (!(var10001 instanceof class_419)) {
            return;
         }

         var10001 = var8;
      }

      class_419 var7 = (class_419)var10001;
      EventScreen$BuildButtons.getElements();
      List.remove(var19.y);
      EventScreen$BuildButtons.getElements();
      List.remove(var19.HudManagerImpl);
      EventScreen$BuildButtons.getElements();
      List.remove(var19.Λ);
      class_1041 var21 = class_310.method_22683();
      int var22 = class_1041.method_4486();
      class_4185 var5 = null;
      EventScreen$BuildButtons.getElements();
      Iterator var18 = List.iterator();

      label88:
      while (true) {
         class_4185 var20;
         class_4185 var10014;
         while (true) {
            if (!Iterator.hasNext()) {
               break label88;
            }

            class_4068 var6;
            class_4068 var10013 = var6 = (class_4068)Iterator.next();
            if (var4 != 0) {
               if (!(var10013 instanceof class_4185)) {
                  continue;
               }

               var10013 = var6;
            }

            var20 = (class_4185)var10013;
            var10014 = class_4185.method_46426();
            boolean var10018 = true;
            int var10015 = var22 / 2;
            var10018 = true;
            var10015 -= 101;
            if (var4 != 0) {
               if (!(var10014 >= var10015)) {
                  continue;
               }

               var10014 = var20;
               if (var4 == 0) {
                  break;
               }

               var10015 = class_4185.method_46426();
               boolean var10019 = true;
               int var10016 = var22 / 2;
               var10019 = true;
               var10016 += 101;
            }

            if (!(var10014 > var10015)) {
               var10014 = var5;
               break;
            }
         }

         label95: {
            int var25;
            class_4185 var28;
            label96: {
               if (var4 != 0) {
                  if (var10014 != null) {
                     var25 = class_4185.method_46427();
                     var28 = var5;
                     int var10017 = class_4185.method_46427();
                     if (var4 == 0) {
                        break label96;
                     }

                     if (!(var5 > var10017)) {
                        continue;
                     }
                  }

                  var5 = var20;
               }

               var25 = class_4185.method_25368();
               if (var4 == 0) {
                  break label95;
               }

               var28 = 150;
               boolean var30 = true;
            }

            if (var25 != var28) {
               continue;
            }

            var25 = 200;
         }

         int var32 = class_4185.method_46426();
         boolean var10022 = true;
         class_4185.method_46421(var32 - 25);
         boolean var10020 = true;
         class_4185.method_25358((int)var20);
         if (var4 == 0) {
            break;
         }
      }

      class_5250 var23 = class_2561.method_43470(PlayerInput.$("o\u0010^\u001aS\u001bX\u0016I"));
      class_4241 var13 = var1x -> PopupWindow$3();
      class_4185.method_46430(var23, var13);
      class_4185.method_25368();
      class_7840.method_46437((int)var5, class_4185.method_25364());
      class_4185.method_46426();
      int var33 = class_4185.method_46427();
      int var10021 = var5 + class_4185.method_25364();
      boolean var10024 = true;
      class_7840 var34 = class_7840.method_46433(var33, var10021 + 2);
      class_4185 var14 = class_7840.method_46431();
      ((Module_7A6F06)var34).y = var14;
      var33 = 31907;
      long var36 = 4999508817124622100L ^ var2;
      class_5250 var37 = class_2561.method_43470(PlayerMessage.$("\u0000\u001d5\u0007\u0013\r\"\u0007/\u0006$\u000b5"));
      class_4241 var15 = var1x -> ToggleableModule.toggle();
      class_4185.method_46430(var37, var15);
      class_4185.method_25368();
      class_7840.method_46437((int)var19.y, class_4185.method_25364());
      class_4185.method_46426();
      int var10028 = class_4185.method_46427();
      int var10029 = var19.y + class_4185.method_25364();
      boolean var10032 = true;
      class_7840 var38 = class_7840.method_46433(var10028, var10029 + 2);
      class_4185 var16 = class_7840.method_46431();
      ((Module_7A6F06)var38).HudManagerImpl = var16;
      new Rusherhack$155();
      class_4185.method_46426();
      class_4185.method_46427();
      int var10036 = var19.HudManagerImpl + class_4185.method_25364();
      boolean var10039 = true;
      var10036 += 2;
      class_4185.method_25368();
      class_4185 var40 = var19.HudManagerImpl;
      Object var10040 = class_4185.method_25364();
      this(var19.Ē, (int)class_2561.method_43470("Delay: " + DecimalFormat.format(Setting.getValue()) + "s"), (int)var19.Ē, (int)((Double)Setting.getValue()), (int)Double.doubleValue(), var19.Ē, (Double)NumberSetting.getMaximum() / Double.doubleValue());
      Object var17 = var10040;
      ((Module_7A6F06)var40).Λ = (class_357)var17;
      IMixinScreen.invokeAddRenderableWidget(var19.y);
      IMixinScreen.invokeAddRenderableWidget(var19.HudManagerImpl);
      IMixinScreen.invokeAddRenderableWidget(var19.Λ);
   }

   @Subscribe
   private void Rusherhack$53(EventScreen$Initialize var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_7A6F06 var11 = this;
      if (var4 == 0) {
         if (!(EventScreen.getScreen() instanceof class_419)) {
            return;
         }

         long var9 = System.currentTimeMillis();
         var11.Module_2A3B58 = var9;
      }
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
