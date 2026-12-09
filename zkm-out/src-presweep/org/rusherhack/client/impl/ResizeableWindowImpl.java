package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_5250;
import net.minecraft.class_9812;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinDisconnectedScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ResizeableWindowImpl extends ResizeableWindow {
   private final TabbedView Module_D18B59;
   private final ListView<ListItemContent$6> Rusherhack$88;
   private final TextComponent Module_5F6448;
   public final List<ListItemContent$6> RusherhackImpl32;
   private final List<ListItemContent$6> BlockListSetting$4;
   private final BooleanSetting ModuleCommand$6;
   public static ResizeableWindowImpl ƈ;
   private boolean Ů;
   private final ListView<ListItemContent$6> Ö;
   private static final long c = 32453868150381L;
   private static final Map q = new HashMap(13);

   public void C_02A1(String var1) {
      String var2 = var1;
      TextComponent.setText(var2);
   }

   @Override
   public WindowView getRootView() {
      return this.Module_D18B59;
   }

   public ResizeableWindowImpl() {
      ResizeableWindowImpl var4 = this;
      ResizeableWindowImpl3.Σ();
      int var10002 = 2 ^ 3;
      int var10006 = 3 & 5;
      this(MathUtils.$("gpR<k}H}AyT"), 460.0, 100.0, 250.0, 200.0);
      var4.BlockListSetting$4 = Collections.synchronizedList(new ArrayList<>());
      var4.RusherhackImpl32 = Collections.synchronizedList(new ArrayList<>());
      int var10008 = 1;
      int var12 = var10006;
      var4.Ů = (var12 != 0);
      String var10007 = PlayerReference.$("+\u0013\u001e\t8\u0003\u000b\u0013\u001e\u000e");
      var10008 = 2 & 5;
      int var10010 = 1;
      var4.ModuleCommand$6 = new BooleanSetting(var10007, Boolean.valueOf((var10008 != 0)));
      ƈ = var4;
      int var10004 = 1;
      Setting[] var20 = new Setting[var10002];
      var10004 = true;
      var10004 = 2 & 5;
      boolean var29 = true;
      var20[var10004] = var4.ModuleCommand$6;
      IFeatureConfigurable.registerSettings(var20);
      ResizeableWindowImpl var3 = var4;

      try {
         String var27 = MathUtils.$("TiUtCnN}Ew\t{T}VtO\u007fU3QuHxIkU3GpRqGrG{CnykOrBsQ2UjA");
         boolean var31 = true;
         boolean var34 = true;
         Window.setIcon(new VectorGraphic(var27, 64, 64));
      } catch (Exception var18) {
         String var10001 = PlayerReference.$(
            " \u000b\u000f\u0006\u0003\u000eF\u001e\tJ\n\u0005\u0007\u000eF\u0003\u0005\u0005\bJ\u0000\u0005\u0014J'\u0006\u0012'\u0007\u0004\u0007\r\u0003\u0018F\u001d\u000f\u0004\u0002\u0005\u0011"
         );
         var10004 = 2 ^ 3;
         Object[] var21 = new Object[2 ^ 3];
         int var25 = 1;
         var25 = 3 & 4;
         var29 = true;
         var21[var25] = var18;
         Object[] var13 = var21;
         ILog.error(var10001, var13);
      }

      ResizeableWindow.setMinWidth(200.0);
      ResizeableWindow.setMinHeight(100.0);
      var4.Rusherhack$88 = new ListView$3(var4, MathUtils.$("]E\u007fIiHhU"), var4.BlockListSetting$4);
      var4.Ö = new ListView$3(var4, PlayerReference.$(" \u000b\u0010\u0005\u0014\u0003\u0012\u000f\u0015"), var4.RusherhackImpl32);
      TextComponent var28 = new TextComponent();
      var10007 = MathUtils.$("jsA{Cx\u0006uH<Go\u00069U");
      var10010 = 5 >> 2;
      Object[] var35 = new Object[5 >> 2];
      boolean var37 = true;
      var37 = ((3 ^ 3) != 0);
      boolean var10012 = true;
      ((Object[])Globals.mc)[class_310.method_1548()] = class_320.method_1676();
      Object var14 = var37;
      this(var35, String.format((String)var35, (Object[])var14));
      var28.Module_5F6448 = var4;
      ButtonComponent var19 = new ButtonComponent(var4, PlayerReference.$("*\u0005\u0001\u0003\b"), () -> {
         TabbedView var10001x = (TabbedView)getRootView();
         ListView$3 var10002x = (ListView$3)TabbedView.getActiveTabView();
         ListItemContent$6 var4x;
         if ((var4x = (ListItemContent$6)ListView.getSelectedItem()) != null) {
            org.rusherhack.client.RusherhackImpl49.Module_4E234A();
            RusherhackImpl10.ClickableImpl(var4x.A);
         }
      });
      ButtonComponent.setPredicate(var1 -> {
         TabbedView var10001x = (TabbedView)getRootView();
         ListView$3 var10002x = (ListView$3)TabbedView.getActiveTabView();
         if (ListView.getSelectedItem() != null) {
            int var2 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10005 = true;
            return false;
         }
      });
      ButtonComponent var7 = new ButtonComponent(var4, MathUtils.$("gxB"), () -> {
         RusherHackAPI.getWindowManager();
         int var10004x = 2 & 5;
         boolean var10006x = true;
         IWindowManager.popupWindow(new PopupWindow$3(this, (var10004x != 0)));
      });
      ButtonComponent var6 = new ButtonComponent(var4, PlayerReference.$(")\f\u0000\u0006\u000f\u0004\u0003J*\u0005\u0001\u0003\b"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new Պ(this));
      });
      ComboContent var5 = new ComboContent(var4);
      ComboContent$AnchorSide var15 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var19, var15);
      ComboContent$AnchorSide var16 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var5, var16);
      ComboContent$AnchorSide var17 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var7, var17);
      var4.Module_D18B59 = new TabbedView(var4, List.of(var4.Rusherhack$88, var4.Ö, var4.Module_5F6448, var5));
      EventBus.subscribe(var4);
      if (Setting.ԉ()) {
         ResizeableWindowImpl3.Rusherhack$134(var3 == false);
      }
   }

   @Subscribe
   private void Module_3DA9FF(EventScreen$Change var1) {
      long var2;
      boolean var4;
      class_437 var10003;
      label81: {
         var2 = c ^ 29526372937116L;
         var4 = ResizeableWindowImpl3.Σ();
         Boolean var10001 = (Boolean)Setting.getValue();
         EventScreen$Change var10002 = Boolean.booleanValue();
         if (var4) {
            if (var10002 == false) {
               return;
            }

            var10002 = var1;
            var10003 = EventScreen$Change.getTo();
            if (!var4) {
               break label81;
            }

            boolean var17 = var10003 instanceof Rusherhack$23;
         }

         if (var10002 != false) {
            return;
         }

         var10003 = EventScreen$Change.getTo();
      }

      if (!var4 || var10003 instanceof class_419) {
         IMixinDisconnectedScreen.getDetails();
         class_2561 var13 = class_9812.comp_2853();
         int var10005 = 11357;
         long var10006 = 3123497947603217218L ^ var2;
         String var18 = MathUtils.$("xOoEsHrC\u007fR2JsAuHZGuJyBUHzI");
         int var10008 = 3 >> 1;
         Object[] var19 = new Object[3 >> 1];
         int var21 = 1;
         var21 = 2 & 5;
         boolean var10010 = true;
         var19[var21] = class_2561.method_43471(
            PlayerReference.$(
               "\u0002\u0003\u0015\t\t\u0004\b\u000f\u0005\u001eH\u0006\t\r\u000f\u0004 \u000b\u000f\u0006\u0003\u000e/\u0004\u0000\u0005H\u0003\b\u001c\u0007\u0006\u000f\u000e5\u000f\u0015\u0019\u000f\u0005\b"
            )
         );
         Object[] var12 = var19;
         class_5250 var5 = class_2561.method_43469(var18, var12);
         if (!var4 || var13 != null) {
            String var20 = class_2561.getString();
            if (var4) {
               if (!String.equals(class_5250.getString())) {
                  return;
               }

               class_310.method_1548();
               class_320.method_1676();
            }

            String var15 = var20;
            org.rusherhack.client.RusherhackImpl49.Module_4E234A();
            RusherhackImpl10.RusherhackImpl11();
            Iterator var14 = List.iterator();

            label51:
            while (Iterator.hasNext()) {
               Object var10011 = Iterator.next();

               class_437 var16;
               do {
                  JsonSerializableImpl var7;
                  var10011 = (var7 = (JsonSerializableImpl)var10011).П;
                  if (!String.equalsIgnoreCase(var15)) {
                     continue label51;
                  }

                  new Rusherhack$23();
                  class_437 var10015 = EventScreen$Change.getFrom();
                  this(org.rusherhack.client.RusherhackImpl49.Module_4E234A(), RusherhackImpl10.ClickableImpl(var7));
                  var16 = var10015;
               } while (!var4);

               EventScreen$Change.setScreen(var16);
               return;
            }
         }
      }
   }

   public void ColorSetting$10() {
      int var7 = 4 ^ 5;
      this.Ů = (var7 != 0);
   }

   @Override
   public void tick() {
      boolean var3 = ResizeableWindowImpl3.Σ();
      ResizeableWindowImpl var5 = this;
      ResizeableWindowImpl var10000 = var5;
      if (var3) {
         if (var5.Ů) {
            List.clear();
            List.clear();
            org.rusherhack.client.RusherhackImpl49.Module_4E234A();
            RusherhackImpl10.RusherhackImpl11();
            Iterator var4 = List.iterator();

            while (Iterator.hasNext()) {
               JsonSerializableImpl var11 = (JsonSerializableImpl)Iterator.next();
               List var10008 = var5.BlockListSetting$4;
               List.add(new ListItemContent$6(var11, var5.Rusherhack$88));
               if (var3) {
                  if (!((JsonSerializableImpl)var10008).Ķ) {
                     continue;
                  }

                  List.add(new ListItemContent$6(var11, var5.Ö));
               }

               if (!var3) {
                  break;
               }
            }

            int var10007 = 3 & 4;
            ListView var10009 = var5.Rusherhack$88;
            ListView.resort();
            var10009 = ((ResizeableWindowImpl)var10009).Ö;
            ListView.resort();
            boolean var10011 = true;
            ListView var10 = var10009;
            var5.Ů = (boolean)var10;
         }

         var10000 = var5;
      }

      var10000.tick();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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
