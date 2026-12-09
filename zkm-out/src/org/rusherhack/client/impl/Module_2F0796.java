package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.client.gui.components.debug.DebugScreenEntryList;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.profiling.ProfilerFiller;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_2F0796 extends ToggleableModule {
   public static final BooleanSetting RenderImpl8;
   public static final BooleanSetting field_04BE;
   public static final BooleanSetting member_010D = BooleanSetting.setVisibility(() -> {
      Setting[] var2x = Rusherhack$6.member_028B();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (!Boolean.booleanValue()) {
         int var3x = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10004x = true;
         return false;
      }
   });
   private final NullSetting EventCancellable$4;
   public static final NumberSetting<Integer> reloadCommand;
   public static final NumberSetting<Double> C_0183 = NumberSetting.incremental(0.1);
   public static final BooleanSetting member_00E0;
   public static final ColorSetting C_0199 = new ColorSetting(ElementBase.$("\u0001}6u'x W*x*f"), Color.WHITE);
   public static final BooleanSetting ListItemContent$4;
   public static final ColorSetting Module_7C0FA7;
   public static final ColorSetting member_01B3;
   public static final BooleanSetting field_0277;
   public static final NumberSetting<Float> C_04A8 = NumberSetting.incremental(0.10000000149011612);
   public static final BooleanSetting x;
   public static final BooleanSetting member_0508;
   public static final EnumSetting<C_020D> member_0224 = new EnumSetting<>(ElementBase.$("\b{!q"), C_020D.HUD);
   public static final BooleanSetting C_0439;
   public static final BooleanSetting shutdownCommand;
   public static final EnumSetting<K> C_038C = new EnumSetting<>(ElementBase.$("\u0003})` f"), K.OFF);
   public static final ColorSetting member_0112;
   public static final ColorSetting member_00EE = new ColorSetting(StringCapture.$("\n!.-#*\f # ="), Color.WHITE);
   public static final NumberSetting<Integer> C_050D;
   private final BooleanSetting member_0202;
   private static final Map e = new HashMap(13);

   @Override
   public AbstractCommand createCommand() {
      Module_2F0796 var5 = this;
      Setting[] var10000 = Rusherhack$6.member_028B();
      AbstractCommand var4 = var5.createCommand();
      Setting[] var3 = var10000;
      org.rusherhack.client.RusherhackImpl49.C_00DC();
      HudManagerImpl.K();
      Iterator var7 = CopyOnWriteArrayList.iterator();

      Object var10004;
      while (true) {
         if (Iterator.hasNext()) {
            var10004 = var7;
            HudElement var10005 = (HudElement)Iterator.next();
            AbstractCommand var6;
            AbstractCommand var10006 = var6 = HudElement.createCommand();
            if (var3 == null) {
               break;
            }

            if (var3 != null && var10006 == null) {
               continue;
            }

            AbstractCommand.registerSubCommand(var6);
            if (var3 != null) {
               continue;
            }
         }

         var10004 = var4;
         break;
      }

      return (AbstractCommand)var10004;
   }

   @Subscribe
   private void C_0430(EventUpdate var1) {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getHudHandler();
      HudHandlerBase.tick();
   }

   @Override
   public boolean isListening() {
      int var10002 = 3 >> 1;
      return (3 >> 1 != 0);
   }

   @Override
   public void onKeybindEvent() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      RusherhackImpl54 var4 = C_04A0.ListHudElement$ListItem$3();
      GlobalsImpl8.C_02B0(Globals.mc.screen);
      Minecraft.setScreen(var4);
   }

   @Override
   public boolean reset() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getHudHandler();
      HudHandlerBase.setDefaultPositions();
      org.rusherhack.client.RusherhackImpl49.C_00DC();
      HudManagerImpl.K();
      CopyOnWriteArrayList.forEach(IFeatureConfigurable::reset);
      return super.reset();
   }

   public Module_2F0796() {
      int var10002 = 3 >> 1;
      super(StringCapture.$("\u0007\u001a\u000b"), ElementBase.$("\fzhS$y 4\rq$p640deP,g5x$m"), ModuleCategory.CLIENT);
      this.EventCancellable$4 = new NullSetting(StringCapture.$("\f # =<"));
      String var10006 = ElementBase.$("Z*`,r,w$`,{+g");
      int var10009 = 2 ^ 3;
      this.member_0202 = new BooleanSetting(var10006, true ^ true);
      boolean var10004 = true;
      ToggleableModule.setToggled((var10002 != 0));
      org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      int var19 = 1;
      KeyboardKey var7 = new KeyboardKey(44);
      BindManagerBase.setBind(this, var7);
      boolean var9 = true;
      Setting[] var8 = new Setting[2];
      boolean var10 = true;
      int var11 = 3 & 4;
      int var10008 = 1;
      var8[var11] = field_0277;
      var10008 = 3 >> 1;
      var8[3 >> 1] = member_010D;
      Setting.addSubSettings(var8);
      int var10007 = 1;
      Setting[] var10005 = new Setting[7];
      var10007 = true;
      var10007 = 3 >> 2;
      var19 = true;
      var10005[var10007] = member_0224;
      var19 = 2 ^ 3;
      var10005[2 ^ 3] = C_04A8;
      boolean var22 = true;
      var10005[2] = C_038C;
      var22 = true;
      var10005[3] = x;
      var22 = true;
      var10005[4] = RenderImpl8;
      var22 = true;
      var10005[5] = C_0439;
      var22 = true;
      var10005[6] = ListItemContent$4;
      Setting.addSubSettings(var10005);
      int var16 = 1;
      Setting[] var12 = new Setting[6];
      var16 = true;
      var16 = 3 & 4;
      int var10010 = 1;
      var12[var16] = C_0183;
      var10010 = 4 ^ 5;
      var12[4 ^ 5] = this.EventCancellable$4;
      boolean var28 = true;
      var12[2] = member_0508;
      var28 = true;
      var12[3] = shutdownCommand;
      var28 = true;
      var12[4] = field_04BE;
      var28 = true;
      var12[5] = this.member_0202;
      Module.registerSettings(var12);
   }

   private boolean member_0136() {
      Setting[] var3 = Rusherhack$6.member_028B();
      if (!DebugScreenEntryList.isOverlayVisible() || Globals.mc.options.hideGui && Globals.mc.screen == null) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10003 = true;
         return true;
      }
   }

   @Subscribe(priority = -9999)
   private void Module_DF8A46(EventRender2D var1) {
      Setting[] var4 = Rusherhack$6.member_028B();
      Object var10001 = ToggleableModule.isToggled();
      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = Profiler.get();
         ProfilerFiller.a(StringCapture.$("=:<'*='.,$\u0010':+"));
         member_0136();
      }

      label57:
      if (var4 != null) {
         if (var10001 == 0) {
            var10001 = Globals.mc.screen instanceof RusherhackImpl54;
            if (var4 == null) {
               break label57;
            }

            if (var10001 == 0) {
               org.rusherhack.client.RusherhackImpl49.method_0537();
               C_04A0.getHudHandler();
               RenderContext var10005 = EventRender2D.getRenderContext();
               double var9 = -1.0;
               double var11 = -1.0;
               HudHandlerBase.renderElements(var10005, var11, var9);
            }
         }

         var10001 = Globals.mc.screen instanceof RusherhackImpl3;
      }

      label49: {
         if (var4 != null) {
            if (var10001 != 0) {
               break label49;
            }

            var10001 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
            if (var4 == null) {
               break label49;
            }

            org.rusherhack.client.RusherhackImpl49.FileOutput$2();
            member_01F1.getVisibleWindows();
            List.isEmpty();
         }

         if (var10001 == 0) {
            org.rusherhack.client.RusherhackImpl49.method_0537();
            C_04A0.getWindowsTheme();
            ITheme.getWindowHandler();
            RenderContext var10006 = EventRender2D.getRenderContext();
            double var12 = -1.0;
            double var14 = -1.0;
            ElementHandlerBase.render(var10006, var14, var12);
         }
      }

      org.rusherhack.client.RusherhackImpl49.Rusherhack$138();
      IRenderable2D.render(EventRender2D.getRenderContext());
      Profiler.get();
      ProfilerFiller.pop();
   }

   static {
      new NumberSetting<>(ElementBase.$("G&u)q"), StringCapture.$("\u001c,.#*o )o;'*o*!;&=*o\u0007\u001a\u000b"), 1.0, 0.5, 2.0);
      String var10003 = ElementBase.$("@-q(q\u0016m+w");
      String var10004 = StringCapture.$("\u001c6!,o\u0007\u001a\u000bo, # =<o8&;'o;'*\"*");
      int var10005 = 3 >> 2;
      int var10007 = 1;
      field_0277 = new BooleanSetting(var10003, var10004, Boolean.valueOf((var10005 != 0)));
      var10003 = ElementBase.$("\u0002x*v$x");
      var10004 = StringCapture.$("\u001c6!,o.##o':+o, # =<");
      var10005 = 3 & 4;
      var10007 = true;
      new BooleanSetting(var10003, var10004, Boolean.valueOf((var10005 != 0)));
      var10004 = ElementBase.$("D7}(u7m");
      int var10008 = 1;
      int var10009 = 1;
      boolean var10011 = true;
      Module_7C0FA7 = new ColorSetting(var10004, new Color(255, 255, 255));
      var10004 = StringCapture.$("\u001c*, !+.=6");
      var10007 = 3 & 4;
      var10009 = true;
      int var10010 = 1;
      var10011 = true;
      member_01B3 = new ColorSetting(var10004, new Color(var10007, 100, 255));
      var10004 = ElementBase.$("\u0007u&\u007f\"f*a+p");
      String var13 = StringCapture.$("\r.,$(= :!+o-*'&!+o\u0007\u001a\u000bo*#*\"*!;<");
      int var10006 = 3 >> 2;
      var10008 = true;
      member_0508 = new BooleanSetting(var10004, var13, Boolean.valueOf((var10006 != 0)));
      var10004 = ElementBase.$("W*x*f");
      var10008 = true;
      var10007 = 3 ^ 3;
      var10009 = true;
      var10009 = 3 >> 2;
      var10011 = true;
      int var10012 = 1;
      member_0112 = new ColorSetting(var10004, new Color(var10009, var10007, var10009, 50));
      var10004 = StringCapture.$("\r#:=");
      var10005 = 3 & 4;
      int var38 = 1;
      member_00E0 = new BooleanSetting(var10004, Boolean.valueOf((var10005 != 0)));
      var10004 = ElementBase.$("\u0016`7q+s1|");
      var38 = true;
      Integer var15 = 3;
      var10008 = 4 ^ 5;
      Integer var24 = 4 ^ 5;
      int var60 = 1;
      reloadCommand = new NumberSetting<>(var10004, var15, var24, 5);
      var10004 = StringCapture.$("\f#.\"?&!(");
      String var16 = ElementBase.$("W)u(de`*46w7q zeq!s g");
      int var25 = 2 & 5;
      int var48 = 1;
      shutdownCommand = new BooleanSetting(var10004, var16, Boolean.valueOf((var25 != 0)));
      var10004 = StringCapture.$("\u001c!._q?&!(");
      String var17 = ElementBase.$("\u0016z$d5}+se`*46w7q zew*f+q7g");
      var48 = 5 >> 2;
      field_04BE = new BooleanSetting(var10004, var17, Boolean.valueOf((5 >> 2 != 0)));
      var10004 = StringCapture.$("\u001d.!(*");
      var38 = true;
      var15 = 50;
      int var50 = 1;
      Integer var26 = 10;
      var60 = true;
      C_050D = new NumberSetting<>(var10004, var15, var26, 50);
      new NumberSetting<>(StringCapture.$("\u001c,.#*"), 1.0F, 0.1F, 2.0F);
      String var19 = StringCapture.$("\u0002 +:#*\u001b ((#*");
      String var27 = ElementBase.$("G-{24+{1}#}&u1}*z642| zey*p0x geu7qe`*s\"x p");
      var60 = 3 & 5;
      x = new BooleanSetting(var19, var27, true & true);
      String var20 = StringCapture.$("\u0002.,= \u0000:;?:;");
      String var28 = ElementBase.$("\u0011{\"s)qec-q1| fey$w7{ew*y(u+pbge{0`5a14\"q1ged7}+` pe`*4&|$`");
      var60 = 3 >> 1;
      RenderImpl8 = new BooleanSetting(var20, var28, Boolean.valueOf((3 >> 1 != 0)));
      String var21 = StringCapture.$("\u001b6?*\u001f=*)&7");
      String var29 = ElementBase.$("\u0011{\"s)qep,g5x$m,z\"4+{1}#}&u1}*ze`<d 45f r,le}+4&|$`ez*`,r,w$`,{+g");
      var60 = 5 >> 2;
      C_0439 = new BooleanSetting(var21, var29, Boolean.valueOf((5 >> 2 != 0)));
      String var22 = StringCapture.$("\u001b6?*\f # =<");
      String var30 = ElementBase.$("\u0011{\"s)qep,g5x$m,z\"4+{1}#}&u1}*ze`<d 4&{){7ge}+4&|$`ez*`,r,w$`,{+g");
      var60 = 3 >> 1;
      ListItemContent$4 = new BooleanSetting(var22, var30, Boolean.valueOf((3 >> 1 != 0)));
      boolean var31 = true;
      Setting[] var11 = new Setting[2];
      boolean var32 = true;
      int var33 = 3 >> 2;
      var50 = true;
      var11[var33] = Module_7C0FA7;
      var50 = 4 ^ 5;
      var11[4 ^ 5] = member_01B3;
      Setting.addSubSettings(var11);
      var38 = true;
      Setting[] var23 = new Setting[2];
      var38 = true;
      var38 = 5 >> 3;
      int var66 = 1;
      var23[var38] = member_0112;
      var66 = 3 & 5;
      var23[3 & 5] = member_00E0;
      Setting.addSubSettings(var23);
      var50 = 3 >> 1;
      Setting[] var34 = new Setting[3 >> 1];
      int var54 = 1;
      var54 = 3 >> 2;
      var10010 = true;
      var34[var54] = C_050D;
      Setting.addSubSettings(var34);
      var66 = 3 >> 1;
      Setting[] var44 = new Setting[3 >> 1];
      int var69 = 1;
      var69 = 3 ^ 3;
      var10011 = true;
      var44[var69] = reloadCommand;
      Setting.addSubSettings(var44);
      var10010 = true;
      Setting[] var56 = new Setting[2];
      var10010 = true;
      var10010 = 3 & 4;
      var10012 = true;
      var56[var10010] = member_00EE;
      var10012 = 5 >> 2;
      var56[5 >> 2] = C_0199;
      Setting.addSubSettings(var56);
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
