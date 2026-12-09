package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerMessage;

public final class ListItemContent$3 extends ListItemContent {
   public final Waypoint member_04CB;
   private static final Map f = new HashMap(13);

   @Override
   public String getAsString(ListView$Column var1) {
      boolean var4 = ResizeableWindowImpl3.FileOutput$2();
      ListView$Column var5 = var1;
      ListItemContent$3 var6 = this;
      if (var5 == var6.C_0439.member_0575) {
         return Waypoint.getName();
      } else if (var5 == var6.C_0439.c) {
         return Waypoint.getServer();
      } else if (var5 == var6.C_0439.Module_2B0DD0) {
         return Waypoint.isEnabled() ? RusherhackImpl38.U("cqG}JzB") : PlayerMessage.$(",(\u001b \n-\r%");
      } else {
         return RusherhackImpl38.U("qSsJ");
      }
   }

   @Nullable
   @Override
   public List<ContextAction> getContextMenu() {
      ListItemContent$3 var3 = this;
      ArrayList var4 = new ArrayList();
      List.add(new ContextAction(PlayerMessage.$("-%\u00015"), () -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.popupWindow(new PopupWindow$2(this.C_0439, this.member_04CB));
      }));
      List.add(new ContextAction(RusherhackImpl38.U("KIxAsC"), () -> {
         boolean var3x = ResizeableWindowImpl3.member_03A3();
         int var10002;
         if (!Waypoint.isEnabled()) {
            var10002 = 3 & 5;
            int var10004 = 3 & 5;
         } else {
            var10002 = 0;
            boolean var4x = true;
         }

         Waypoint.setEnabled((var10002 != 0));
         org.rusherhack.client.RusherhackImpl49.member_01FE();
         method_0537.Module_03F45A();
      }));
      List.add(new ContextAction(PlayerMessage.$(",$\u0004$\u001c$"), () -> {
         org.rusherhack.client.RusherhackImpl49.member_01FE();
         method_0537.removeWaypoint(this.member_04CB);
      }));
      return var4;
   }

   public ListItemContent$3(ResizeableWindowImpl2 var1, Window var2, Waypoint var3) {
      Waypoint var4 = var3;
      ListItemContent$3 var5 = this;
      this(var2, (var5.C_0439 = var1).Module_EA7FD4);
      var5.member_04CB = var4;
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
