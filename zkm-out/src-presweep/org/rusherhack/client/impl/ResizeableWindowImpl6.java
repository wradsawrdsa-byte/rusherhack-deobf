package org.rusherhack.client.impl;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;

public final class ResizeableWindowImpl6 extends ResizeableWindow {
   private final TabbedView C_0492;
   private final ArrayList<ListItemContent$4> RusherhackImpl36;
   public final ListView<ListItemContent$4> ѿ;
   public final ListView$Column C_0543;
   public static ResizeableWindowImpl6 Module_BE0AEA;
   private static final Map q = new HashMap(13);

   @Override
   public WindowView getRootView() {
      return this.C_0492;
   }

   public void C_0454() {
      ResizeableWindowImpl6 var4 = this;
      ResizeableWindowImpl3.Σ();
      ArrayList var10001 = var4.RusherhackImpl36;
      ArrayList.clear();
      ArrayList var3 = var10001;
      org.rusherhack.client.RusherhackImpl49.Ū();
      FeatureManagerImpl.Û();
      Iterator var6 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            ListView.resort();
            break;
         }

         File var5 = (File)Iterator.next();
         if (var3 == false) {
            break;
         }

         ArrayList.add(new ListItemContent$4(var4, var4, var5));
      }
   }

   @Subscribe
   private void C_0430(EventRusherHack$PostInit var1) {
      C_0454();
   }

   public ResizeableWindowImpl6() {
      ResizeableWindowImpl6 var3 = this;
      this(ElementBase.$("W*z#}\"g"), 150.0, 310.0, 140.0, 100.0);
      var3.RusherhackImpl36 = new ArrayList<>();
      Module_BE0AEA = var3;

      try {
         String var10003 = ItemReference.$(
            "Z\u0003[\u001eM\u0004@\u0017K\u001d\u0007\u0011Z\u0017X\u001eA\u0015[Y_\u001fF\u0012G\u0001[YK\u0019F\u0010A\u0011[)_\u001fF\u0012G\u0001\u0006\u0005^\u0011"
         );
         boolean var19 = true;
         boolean var10007 = true;
         Window.setIcon(new VectorGraphic(var10003, 64, 64));
      } catch (Exception var14) {
         String var10001 = ElementBase.$("\u0003u,x pe`*4){$pe}&{+4#{74\u0006{+r,s642}+p*c");
         int var10004 = 2 ^ 3;
         Object[] var10002 = new Object[2 ^ 3];
         int var16 = 1;
         var16 = 2 & 5;
         boolean var10006 = true;
         var10002[var16] = var14;
         Object[] var11 = var10002;
         ILog.error(var10001, var11);
      }

      ResizeableWindow.setMinHeight(100.0);
      int var18 = 5 >> 2;
      ResizeableWindow.setMinWidth(100.0);
      boolean var20 = true;
      Window.setHidden((boolean)var3);
      var18.ѿ = new ListView<>(ItemReference.$("x\u0004G\u0010A\u001aM\u0005"), var3, var3.RusherhackImpl36);
      WindowContent.getContextMenu();
      List.add(new ContextAction(ElementBase.$("Z c"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new PopupWindow$5(this));
      }));
      ListView.setDeleteCallback(var1 -> {
         boolean var4x = ResizeableWindowImpl3.FileOutput$2();
         if (!var4x && !ListItemContent$4.ґ()) {
            File.delete();
            C_0454();
         }
      });
      var3.ѿ.C_0543 = ListView.addColumn(ItemReference.$("f\u0017E\u0013"));
      TextComponent$2 var15 = new TextComponent$2(var3, var3);
      ButtonComponent var6 = new ButtonComponent(var3, ElementBase.$("\u0006f u1q"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new PopupWindow$5(this));
      });
      ButtonComponent var5 = new ButtonComponent(var3, ItemReference.$("d\u0019I\u0012"), () -> {
         ListItemContent$4 var9;
         if ((var9 = (ListItemContent$4)ListView.getSelectedItem()) != null) {
            org.rusherhack.client.RusherhackImpl49.Ū();
            String var10004x = ListItemContent$4.Module_46A647();
            int var8 = 5 >> 2;
            FeatureManagerImpl.shutdownCommand(var10004x, (var8 != 0));
         }
      });
      ButtonComponent.setPredicate(var1 -> {
         label29: {
            boolean var4x = ResizeableWindowImpl3.Σ();
            ListItemContent var10001x = ListView.getSelectedItem();
            if (var4x) {
               if (var10001x == null) {
                  break label29;
               }

               ListView.getSelectedItem();
            }

            boolean var10002x = ListItemContent$4.ґ();
            if (!var4x) {
               return var10002x;
            }

            if (!var10002x) {
               int var10004x = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         boolean var5x = true;
         return false;
      });
      ComboContent var4 = new ComboContent(var3);
      ComboContent$AnchorSide var12 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var5, var12);
      ComboContent$AnchorSide var13 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var4, var13);
      var3.C_0492 = new TabbedView(var3, List.of(var3.ѿ, var15, var4));
      EventBus.subscribe(var3);
   }

   private static class_151 e(class_151 var0) {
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
