package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.gui.components.Button.class_4241;
import net.minecraft.client.gui.components.Button.class_7840;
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
   public final NumberSetting<Double> member_0112;
   public long Module_2A3B58;
   private static ServerData member_0101 = null;
   private Button HudManagerImpl;
   public static Module_7A6F06 member_013F;
   public final DecimalFormat C_01D2;
   private Button y;
   private AbstractSliderButton field_039B;
   private final BooleanSetting C_021A;
   private static final long keyCodec = 115116891815016L;
   private static final Map e = new HashMap(13);

   @Subscribe(stage = Stage.ON)
   private void C_04B6(EventRenderScreen var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_7A6F06 var10 = this;
      Screen var5;
      Rusherhack$23 var10001 = var5 = EventRenderScreen.getScreen();
      if (var4 == 0) {
         if (!(var10001 instanceof DisconnectedScreen)) {
            return;
         }

         var10001 = var5;
      }

      DisconnectedScreen var8;
      var10001 = (var8 = var10001) instanceof Rusherhack$23;
      label68:
      if (var4 == 0) {
         label65:
         if (var10001 != false) {
            Rusherhack$23 var6;
            var10001 = var6 = (Rusherhack$23)var8;
            boolean var10002 = Rusherhack$23.method_04B8();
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
            var9 = Component.literal(PlayerInput.$("|\u0000I\u001ao\u0010^\u001aS\u001bX\u0016I"));
            Object var16 = ToggleableModule.isToggled();
            if (var4 == 0) {
               if (var16 == 0) {
                  Component.literal(PlayerMessage.$("H\u000e.\u0007"));
                  MutableComponent.append(MutableComponent.withStyle(ChatFormatting.RED));
                  break label73;
               }

               var16 = var9;
               Component.literal(" " + var12 + "ms");
               MutableComponent.append(MutableComponent.withStyle(ChatFormatting.GREEN));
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

         Button.setMessage(var9);
      }
   }

   private void PopupWindow$3() {
      RusherHackAPI.schedule(() -> {
         if (member_0101 == null) {
            Minecraft.setScreen(new SelectWorldScreen(new TitleScreen()));
         } else {
            JoinMultiplayerScreen var10000 = new JoinMultiplayerScreen(new TitleScreen());
            Minecraft var10001 = Globals.mc;
            ServerAddress var10002 = ServerAddress.parseString(member_0101.ip);
            int var10004 = 5 >> 3;
            boolean var10006 = true;
            Object var6 = null;
            int var7 = var10004;
            ServerData var8 = member_0101;
            ServerAddress var9 = var10002;
            Minecraft var10 = var10001;
            ConnectScreen.startConnecting(var10000, var10, var9, var8, (var7 != 0), (TransferState)var6);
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
      (new NumberSetting<Double>(PlayerMessage.$("\u0005\r-\t8"), 5.0, 1.0, 60.0)).member_0112 = NumberSetting.incremental(0.1);
      String var10014 = PlayerInput.$("=T\u0011X");
      int var10015 = 3 >> 2;
      boolean var10017 = true;
      this.C_021A = new BooleanSetting(var10014, Boolean.valueOf((var10015 != 0)));
      Module_7A6F06 var7 = this;
      ((Module_7A6F06)null).y = var7;
      Module_7A6F06 var8 = this;
      ((Module_7A6F06)null).HudManagerImpl = var8;
      Module_7A6F06 var9 = this;
      ((Module_7A6F06)null).field_039B = var9;
      this.C_01D2 = new DecimalFormat(PlayerMessage.$("qFb"));
      member_013F = this;
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = this.member_0112;
      var10006 = 5 >> 2;
      var10002[5 >> 2] = this.C_021A;
      Module.registerSettings(var10002);
   }

   @Override
   public boolean isListening() {
      int var3 = RusherhackImpl33.member_04C5();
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
   private void member_0544(org.rusherhack.client.impl.events.game.EventImpl7 var1) {
      member_0101 = org.rusherhack.client.impl.events.game.EventImpl7.member_024E();
   }

   @Subscribe
   private void RotationManagerImpl(EventScreen$BuildButtons var1) {
      long var2 = keyCodec ^ 139556249207761L;
      int var4 = RusherhackImpl33.member_04C5();
      Module_7A6F06 var19 = this;
      Screen var8;
      Screen var10001 = var8 = EventScreen.getScreen();
      if (var4 != 0) {
         if (!(var10001 instanceof DisconnectedScreen)) {
            return;
         }

         var10001 = var8;
      }

      DisconnectedScreen var7 = (DisconnectedScreen)var10001;
      EventScreen$BuildButtons.getElements();
      List.remove(var19.y);
      EventScreen$BuildButtons.getElements();
      List.remove(var19.HudManagerImpl);
      EventScreen$BuildButtons.getElements();
      List.remove(var19.field_039B);
      Window var21 = Minecraft.getWindow();
      int var22 = Window.getGuiScaledWidth();
      Button var5 = null;
      EventScreen$BuildButtons.getElements();
      Iterator var18 = List.iterator();

      label88:
      while (true) {
         Button var20;
         Button var10014;
         while (true) {
            if (!Iterator.hasNext()) {
               break label88;
            }

            Renderable var6;
            Renderable var10013 = var6 = (Renderable)Iterator.next();
            if (var4 != 0) {
               if (!(var10013 instanceof Button)) {
                  continue;
               }

               var10013 = var6;
            }

            var20 = (Button)var10013;
            var10014 = Button.method_46426();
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

               var10015 = Button.method_46426();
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
            Button var28;
            label96: {
               if (var4 != 0) {
                  if (var10014 != null) {
                     var25 = Button.method_46427();
                     var28 = var5;
                     int var10017 = Button.method_46427();
                     if (var4 == 0) {
                        break label96;
                     }

                     if (!(var5 > var10017)) {
                        continue;
                     }
                  }

                  var5 = var20;
               }

               var25 = Button.method_25368();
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

         int var32 = Button.method_46426();
         boolean var10022 = true;
         Button.method_46421(var32 - 25);
         boolean var10020 = true;
         Button.setWidth((int)var20);
         if (var4 == 0) {
            break;
         }
      }

      MutableComponent var23 = Component.literal(PlayerInput.$("o\u0010^\u001aS\u001bX\u0016I"));
      class_4241 var13 = var1x -> PopupWindow$3();
      Button.builder(var23, var13);
      Button.method_25368();
      class_7840.size((int)var5, Button.method_25364());
      Button.method_46426();
      int var33 = Button.method_46427();
      int var10021 = var5 + Button.method_25364();
      boolean var10024 = true;
      class_7840 var34 = class_7840.pos(var33, var10021 + 2);
      Button var14 = class_7840.build();
      ((Module_7A6F06)var34).y = var14;
      var33 = 31907;
      long var36 = 4999508817124622100L ^ var2;
      MutableComponent var37 = Component.literal(PlayerMessage.$("\u0000\u001d5\u0007\u0013\r\"\u0007/\u0006$\u000b5"));
      class_4241 var15 = var1x -> ToggleableModule.toggle();
      Button.builder(var37, var15);
      Button.method_25368();
      class_7840.size((int)var19.y, Button.method_25364());
      Button.method_46426();
      int var10028 = Button.method_46427();
      int var10029 = var19.y + Button.method_25364();
      boolean var10032 = true;
      class_7840 var38 = class_7840.pos(var10028, var10029 + 2);
      Button var16 = class_7840.build();
      ((Module_7A6F06)var38).HudManagerImpl = var16;
      new Rusherhack$155();
      Button.method_46426();
      Button.method_46427();
      int var10036 = var19.HudManagerImpl + Button.method_25364();
      boolean var10039 = true;
      var10036 += 2;
      Button.method_25368();
      Button var40 = var19.HudManagerImpl;
      Object var10040 = Button.method_25364();
      this(var19.member_0112, (int)Component.literal("Delay: " + DecimalFormat.format(Setting.getValue()) + "s"), (int)var19.member_0112, (int)((Double)Setting.getValue()), (int)Double.doubleValue(), var19.member_0112, (Double)NumberSetting.getMaximum() / Double.doubleValue());
      Object var17 = var10040;
      ((Module_7A6F06)var40).field_039B = (AbstractSliderButton)var17;
      IMixinScreen.invokeAddRenderableWidget(var19.y);
      IMixinScreen.invokeAddRenderableWidget(var19.HudManagerImpl);
      IMixinScreen.invokeAddRenderableWidget(var19.field_039B);
   }

   @Subscribe
   private void Rusherhack$53(EventScreen$Initialize var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_7A6F06 var11 = this;
      if (var4 == 0) {
         if (!(EventScreen.getScreen() instanceof DisconnectedScreen)) {
            return;
         }

         long var9 = System.currentTimeMillis();
         var11.Module_2A3B58 = var9;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
