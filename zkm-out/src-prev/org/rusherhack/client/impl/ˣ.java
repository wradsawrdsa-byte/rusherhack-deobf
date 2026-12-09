package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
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

public final class ˣ extends ResizeableWindow {
   private final Ѯ у;
   private final List<ӽ> ɤ;
   private final Ѯ ȱ;
   private final TabbedView Λ;
   public final List<ӽ> Ь;
   public static ˣ Ҡ;
   private static final Map q = new HashMap(13);

   public ˣ() {
      ˣ var3 = this;
      this(Έ.p("\u0010/.+6#-$1"), 300.0, 310.0, 150.0, 100.0);
      var3.Ь = new ArrayList<>();
      var3.ɤ = new ArrayList<>();
      Ҡ = var3;

      try {
         String var10003 = DispatchException.$(
            "4\u001f5\u0002#\u0018.\u000b%\u0001i\r4\u000b6\u0002/\t5E1\u0003(\u000e)\u001d5E4\u000f*\u000b2\u0003)\u0004551\u0003(\u000e)\u001dh\u00190\r"
         );
         boolean var12 = true;
         boolean var10007 = true;
         Window.setIcon(new VectorGraphic(var10003, 64, 64));
      } catch (Exception var9) {
         String var10001 = Έ.p("\f##./&j6%b&-+&j+)-$b,-8b\u0018'&#>+%,9b=+$&%5");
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
      var3.у = new Ѯ(var3, DispatchException.$(",4\u0003#\u0004\"\u0019"), var3, var3.Ь);
      var3.ȱ = new Ѯ(var3, Έ.p("\u0007$''+/1"), var3, var3.ɤ);
      var3.Λ = new TabbedView(var3, List.of(var3.у, var3.ȱ));
      EventBus.subscribe(var3);
   }

   @Override
   public WindowView getRootView() {
      return this.Λ;
   }

   @Subscribe
   private void Ӹ(EventRusherHack$PostInit var1) {
      յ();
   }

   public void յ() {
      ˣ var4 = this;
      ϓ.ę();
      List var10001 = var4.Ь;
      List.clear();
      List var3 = var10001;
      org.rusherhack.client.џ.Ӗ();
      Ƽ.getFriends();
      Iterator var6 = List.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            PlayerRelation var5 = (PlayerRelation)Iterator.next();
            List.add(new ӽ(var4, var5, var4.у));
            if (var3 == false) {
               continue;
            }
            break;
         }

         ListView.resort();
         List.clear();
         org.rusherhack.client.џ.Ӗ();
         Ƽ.getEnemies();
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

         List.add(new ӽ(var4, var7, var4.ȱ));
      }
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
