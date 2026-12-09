package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class ß extends ҿ<Ю> {
   private final List<Ю> Ċ;

   @Subscribe
   private void ӆ(EventScreen$Initialize var1) {
      ß var2 = this;
      Animation.restart();
      int var10002 = 5 >> 2;
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      Ӳ.ӣ((var10005 != 0));
      boolean var10006 = true;
      Ӳ.ӣ((boolean)var2);
   }

   public static int Э(ß var0) {
      return var0.e;
   }

   @Subscribe
   private void Ѕ(EventRusherHack$PostInit var1) {
      ß var6 = this;
      org.rusherhack.client.џ.ę();
      Ǳ.getFeatures();
      Iterator var5 = Iterable.iterator();

      while (Iterator.hasNext()) {
         Window var4 = (Window)Iterator.next();
         List.add(new Ю(var6, var6, var4));
      }
   }

   @Override
   public List<Ю> ϵ() {
      return this.Ċ;
   }

   public ß(int var1) {
      int var2 = var1;
      ß var3 = this;
      this(var2);
      var3.Ċ = new ArrayList<>();
      EventBus.subscribe(var3);
   }

   public static int Ϡ(ß var0) {
      return var0.e;
   }

   public double ա() {
      ß var8 = this;
      Ѩ.l();
      double var10003 = ĵ() + 4.0;
      boolean var10007 = true;
      double var4 = var10003 + var8.e * 2;
      double var6 = 0.0;
      List var10002 = var8.Ċ;
      Iterator var12 = List.iterator();
      List var3 = var10002;

      while (true) {
         if (Iterator.hasNext()) {
            var13 = var12;
            Ю var9 = (Ю)Iterator.next();
            IRenderable2D.getFontRenderer();
            double var10;
            double var14 = var10 = IFontRenderer.getStringWidth(Window.getDisplayName()) * 0.8;
            if (var3 != null) {
               if (var3 == null) {
                  break;
               }

               if (!(var14 > var6)) {
                  continue;
               }

               var14 = var10;
            }

            var6 = var14;
            if (var3 != null) {
               continue;
            }
         }

         var13 = var4 + var6;
         double var10004 = var4 + var6;
         break;
      }

      return (double)var13;
   }

   @Override
   public Color þ() {
      org.rusherhack.client.џ.Է();
      Ҡ.getWindowsTheme();
      return ITheme.getPrimaryColor();
   }

   public static int ŝ(ß var0) {
      return var0.e;
   }

   public double ĵ() {
      return 18.0;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
