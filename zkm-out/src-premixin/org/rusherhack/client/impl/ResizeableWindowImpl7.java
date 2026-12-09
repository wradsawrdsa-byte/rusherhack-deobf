package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;

public final class ResizeableWindowImpl7 extends ResizeableWindow {
   private final field_046E Module_B6AF48;
   private final List<ListItemContent$8> GlobalsImpl15;
   private final field_046E member_0231;
   private final TabbedView field_039B;
   public final List<ListItemContent$8> member_042C;
   public static ResizeableWindowImpl7 C_04A0;
   private static final Map q = new HashMap(13);

   public ResizeableWindowImpl7() {
      ResizeableWindowImpl7 var3 = this;
      this(RusherhackImpl31.p("\u0010/.+6#-$1"), 300.0, 310.0, 150.0, 100.0);
      var3.member_042C = new ArrayList<>();
      var3.GlobalsImpl15 = new ArrayList<>();
      C_04A0 = var3;

      try {
         String var10003 = DispatchException.$(
            "4\u001f5\u0002#\u0018.\u000b%\u0001i\r4\u000b6\u0002/\t5E1\u0003(\u000e)\u001d5E4\u000f*\u000b2\u0003)\u0004551\u0003(\u000e)\u001dh\u00190\r"
         );
         boolean var12 = true;
         boolean var10007 = true;
         Window.setIcon(new VectorGraphic(var10003, 64, 64));
      } catch (Exception var9) {
         String var10001 = RusherhackImpl31.p("\f##./&j6%b&-+&j+)-$b,-8b\u0018'&#>+%,9b=+$&%5");
         int var10004 = 3 >> 1;
         Object[] var10002 = new Object[3 >> 1];
         int var10 = 1;
         var10 = 3 & 4;
         boolean var10006 = true;
         var10002[var10] = var9;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }

      ResizeableWindow.setMinWidth(100.0);
      ResizeableWindow.setMinHeight(100.0);
      var3.Module_B6AF48 = new field_046E(var3, DispatchException.$(",4\u0003#\u0004\"\u0019"), var3, var3.member_042C);
      var3.member_0231 = new field_046E(var3, RusherhackImpl31.p("\u0007$''+/1"), var3, var3.GlobalsImpl15);
      var3.field_039B = new TabbedView(var3, List.of(var3.Module_B6AF48, var3.member_0231));
      EventBus.subscribe(var3);
   }

   @Override
   public WindowView getRootView() {
      return this.field_039B;
   }

   @Subscribe
   private void member_04F8(EventRusherHack$PostInit var1) {
      member_0575();
   }

   public void member_0575() {
      ResizeableWindowImpl7 var4 = this;
      ResizeableWindowImpl3.FileOutput$2();
      List var10001 = var4.member_042C;
      List.clear();
      List var3 = var10001;
      org.rusherhack.client.RusherhackImpl49.member_04D6();
      member_01BC.getFriends();
      Iterator var6 = List.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            PlayerRelation var5 = (PlayerRelation)Iterator.next();
            List.add(new ListItemContent$8(var4, var5, var4.Module_B6AF48));
            if (var3 == false) {
               continue;
            }
            break;
         }

         ListView.resort();
         List.clear();
         org.rusherhack.client.RusherhackImpl49.member_04D6();
         member_01BC.getEnemies();
         List.iterator();
         break;
      }

      while (true) {
         if (!Iterator.hasNext()) {
            ListView.resort();
            break;
         }

         PlayerRelation var7 = (PlayerRelation)Iterator.next();
         if (var3 != false) {
            break;
         }

         List.add(new ListItemContent$8(var4, var7, var4.member_0231));
      }
   }

   private static IdentifierException e(IdentifierException var0) {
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
