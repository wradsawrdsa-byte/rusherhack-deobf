package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;

public final class ResizeableWindowImpl2 extends ResizeableWindow {
   public final ListView$Column c;
   public final ListView<ListItemContent$3> Module_EA7FD4;
   public static ResizeableWindowImpl2 Օ;
   public final ListView$Column յ;
   public final ListView$Column Module_2B0DD0;
   private final TabbedView Ϸ;
   private final ArrayList<ListItemContent$3> EventImpl10;
   private static final Map r = new HashMap(13);

   public ResizeableWindowImpl2() {
      ResizeableWindowImpl2 var3 = this;
      this(DrawMode.$("Pe~thmipt"), 460.0, 310.0, 250.0, 100.0);
      var3.EventImpl10 = new ArrayList<>();
      Օ = var3;

      try {
         String var10003 = StringCapture.$("=:<'*='.,$`(=._q'&,<`8&!+ 8<`8.6? &!;<\u00108&!+ 8a<9(");
         boolean var16 = true;
         boolean var10007 = true;
         Window.setIcon(new VectorGraphic(var10003, 64, 64));
      } catch (Exception var12) {
         String var10001 = DrawMode.$("Bfmkac$sk'hhec$pe~thmipt$pmi`hs'mdki");
         int var10004 = 3 & 5;
         Object[] var10002 = new Object[3 & 5];
         int var14 = 1;
         var14 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var14] = var12;
         Object[] var9 = var10002;
         ILog.error(var10001, var9);
      }

      ResizeableWindow.setMinWidth(200.0);
      ResizeableWindow.setMinHeight(100.0);
      var3.Module_EA7FD4 = new ListView<>(StringCapture.$("\u0018.6? &!;<"), var3, var3.EventImpl10);
      WindowContent.getContextMenu();
      List.add(new ContextAction(DrawMode.$("Iap"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new PopupWindow$2(this, null));
      }));
      ListView.setDeleteCallback(var0 -> {
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.removeWaypoint(var0.Ӌ);
      });
      var3.Module_EA7FD4.յ = ListView.addColumn(StringCapture.$("\u0001.\"*"));
      var3.Module_EA7FD4.c = ListView.addColumn(DrawMode.$("Wbvqau"));
      ListView var10009 = var3.Module_EA7FD4;
      String var10010 = StringCapture.$("\u001b ((#*+");
      double var10 = 0.75;
      var10009.Module_2B0DD0 = ListView.addColumn(var10010, var10);
      ButtonComponent var13 = new ButtonComponent(var3, DrawMode.$("F`c"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new PopupWindow$2(this, null));
      });
      ComboContent var4 = new ComboContent(var3);
      ComboContent$AnchorSide var11 = ComboContent$AnchorSide.RIGHT;
      ComboContent.addContent(var13, var11);
      var3.Ϸ = new TabbedView(var3, List.of(var3.Module_EA7FD4, var4));
      EventBus.subscribe(var3);
   }

   @Subscribe
   private void ArgImpl2(EventRusherHack$PostInit var1) {
      FileOutput$2();
   }

   public void FileOutput$2() {
      ResizeableWindowImpl2 var4 = this;
      ResizeableWindowImpl3.FileOutput$2();
      ArrayList var10001 = var4.EventImpl10;
      ArrayList.clear();
      ArrayList var3 = var10001;
      org.rusherhack.client.RusherhackImpl49.Ǿ();
      Է.getWaypoints();
      Iterator var6 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            ListView.resort();
            break;
         }

         Waypoint var5 = (Waypoint)Iterator.next();
         if (var3 != false) {
            break;
         }

         ArrayList.add(new ListItemContent$3(var4, var4, var5));
      }
   }

   @Override
   public WindowView getRootView() {
      return this.Ϸ;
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
