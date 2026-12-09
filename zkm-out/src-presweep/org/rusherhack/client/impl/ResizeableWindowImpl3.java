package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2561;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ResizeableWindowImpl3 extends ResizeableWindow {
   private final RichTextView$2 JsonSerializableImpl2;
   public final Ҟ GlobalsImpl7;
   public int ListItemContent$8;
   public final BooleanSetting EventCancellableImpl14;
   public final List<String> JsonConfigurationImpl2;
   public static ResizeableWindowImpl3 RusherhackImpl17;
   private final TabbedView Α;
   public boolean Module_C1821F;
   private static boolean Ɏ;
   private static final Map q = new HashMap(13);

   @Subscribe(stage = Stage.ALL)
   private void ǫ(EventCommand var1) {
      label32: {
         boolean var4 = FileOutput$2();
         EventCommand var12 = var1;
         ResizeableWindowImpl3 var13 = this;
         Object var10001 = EventCommand.getStage();
         Stage var10002 = Stage.ON;
         if (!var4) {
            if (var10001 == Stage.ON) {
               Object _unused = "> " + EventCommand.getInput();
               Color var10004 = Color.WHITE;
               int var9 = Color.getRGB();
               RichTextView$2.add((String)var10004, var9);
               List.add(EventCommand.getInput());
               List var10008 = var13.JsonConfigurationImpl2;
               int var10 = List.size();
               ((ResizeableWindowImpl3)var10008).ListItemContent$8 = var10;
               return;
            }

            var10001 = var12;
            if (var4) {
               break label32;
            }

            var10002 = EventCommand.getStage();
         }

         if (var10001 != var10002) {
            return;
         }
      }

      if (EventCommand.getOutputAsComponent() != null) {
         EventCommand.getOutputAsComponent();
         Color var10005 = Color.LIGHT_GRAY;
         int var11 = Color.getRGB();
         RichTextView$2.add((class_2561)var10005, var11);
      }
   }

   public ResizeableWindowImpl3() {
      ResizeableWindowImpl3 var4 = this;
      int var10001 = 2 ^ 3;
      int var10004 = 2 & 5;
      int var10007 = 2 & 5;
      this(Á.Ӿ("\u0014(948+2"), 150.0, 100.0, 300.0, 200.0);
      boolean var10009 = true;
      int var10 = var10007;
      var4.Module_C1821F = (var10 != 0);
      var4.JsonConfigurationImpl2 = new ArrayList<>();
      boolean var10006 = true;
      int var11 = var10004;
      var4.ListItemContent$8 = var11;
      String var10005 = RusherhackImpl38.U("KOrClR~KoU");
      int var10008 = 3 >> 1;
      var4.EventCancellableImpl14 = new BooleanSetting(var10005, Boolean.valueOf((3 >> 1 != 0)));
      int var10003 = 1;
      Setting[] var18 = new Setting[var10001];
      var10003 = true;
      var10003 = 5 >> 3;
      boolean var27 = true;
      var18[var10003] = var4.EventCancellableImpl14;
      IFeatureConfigurable.registerSettings(var18);
      boolean var19 = FileOutput$2();
      var4.JsonSerializableImpl2 = new RichTextView$2(var4, Á.Ӿ("\u001b(0"), var4);
      boolean var3 = var19;
      if (!var3) {
         if (RusherhackImpl17 != null) {
            WindowView.getContent();
            List.addAll(WindowView.getContent());
         }

         RusherhackImpl17 = var4;

         try {
            String var26 = RusherhackImpl38.U("mSlNzTwG|M0AmGoNvEl\thOqBpQl\t|IqUpJzyhOqBpQ1UiA");
            boolean var29 = true;
            boolean var30 = true;
            Window.setIcon(new VectorGraphic(var26, 64, 64));
         } catch (Exception var16) {
            String var20 = Á.Ӿ("\u00016.;\"3g#(w+8&3g4(948+2g .9#80w.4(9");
            var10004 = 3 & 5;
            Object[] var10002 = new Object[3 & 5];
            int var24 = 1;
            var24 = 3 & 4;
            var10006 = true;
            var10002[var24] = var16;
            Object[] var12 = var10002;
            ILog.error(var20, var12);
         }
      }

      ResizeableWindow.setMinWidth(100.0);
      ResizeableWindow.setMinHeight(100.0);
      ComboContent var17 = new ComboContent(var4);
      var4.GlobalsImpl7 = new Ҟ(var4, var4, RusherhackImpl38.U("epKrGqB?oqVjR"), 100.0);
      ButtonComponent var5 = new ButtonComponent(var4, Á.Ӿ("\u0014\"%:.#"), () -> {
         ResizeableWindowImpl3 var3x = this;
         String var11x = TextFieldComponent.getValue();
         if (!String.isEmpty()) {
            org.rusherhack.client.RusherhackImpl49.ü();
            int var10005x = 5 >> 3;
            boolean var10007x = true;
            int var8 = var10005x;
            EventCommand var12x = Ӹ.Rusherhack$3(var11x, (var8 != 0));
            if (EventCommand.getOutputAsComponent() != null) {
               var10005x = 5 >> 3;
               int var9 = 3 >> 1;
               var3x.Module_C1821F = (var9 != 0);
               class_2561 var10009x = EventCommand.getOutputAsComponent();
               Logger.info(class_2561.getString());
               boolean var10011 = true;
               class_2561 var10x = var10009x;
               ((ResizeableWindowImpl3)var12x).Module_C1821F = (boolean)var10x;
            }

            TextFieldComponent.setValue("");
         }
      });
      ButtonComponent var15 = var5;
      TextFieldComponent.setReturnCallback(var1 -> lambda$new$1(var15, var1));
      ComboContent$AnchorSide var13 = ComboContent$AnchorSide.LEFT;
      ComboContent.addContent(var4.GlobalsImpl7, var13);
      ComboContent$AnchorSide var14 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var17, var14);
      var4.Α = new TabbedView(var4, List.of(var4.JsonSerializableImpl2, var17));
      EventBus.subscribe(var4);
   }

   @Override
   public void onKeybindEvent() {
      super.onKeybindEvent();
      int var10003 = 3 >> 1;
      TextFieldComponent.setFocused((3 >> 1 != 0));
   }

   public RichTextView travelCommand() {
      return this.JsonSerializableImpl2;
   }

   @Override
   public void setFocused(boolean var1) {
      boolean var4 = FileOutput$2();
      boolean var5 = var1;
      ResizeableWindowImpl3 var6 = this;
      if (!var4) {
         var6.setFocused(var5);
         if (!var5) {
            return;
         }
      }

      int var10003 = 4 ^ 5;
      TextFieldComponent.setFocused(true ^ true);
   }

   @Override
   public WindowView getRootView() {
      return this.Α;
   }

   public static void Rusherhack$134(boolean var0) {
      Ɏ = var0;
   }

   public static boolean Σ() {
      return Ɏ;
   }

   public static boolean FileOutput$2() {
      boolean var0 = Σ();
      return !var0;
   }

   static {
      Rusherhack$134(true);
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
