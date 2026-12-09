package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class RusherhackImpl12 extends RusherhackImpl11<Rusherhack$64> {
   private final List<Rusherhack$64> member_010A;

   @Subscribe
   private void ColorSetting$5(EventScreen$Initialize var1) {
      RusherhackImpl12 var2 = this;
      Animation.restart();
      int var10002 = 5 >> 2;
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      ScaledElementBaseImpl.ListView$3((var10005 != 0));
      boolean var10006 = true;
      ScaledElementBaseImpl.ListView$3((boolean)var2);
   }

   public static int member_042D(RusherhackImpl12 var0) {
      return var0.e;
   }

   @Subscribe
   private void member_0405(EventRusherHack$PostInit var1) {
      RusherhackImpl12 var6 = this;
      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      member_01F1.getFeatures();
      Iterator var5 = Iterable.iterator();

      while (Iterator.hasNext()) {
         Window var4 = (Window)Iterator.next();
         List.add(new Rusherhack$64(var6, var6, var4));
      }
   }

   @Override
   public List<Rusherhack$64> RusherhackImpl42() {
      return this.member_010A;
   }

   public RusherhackImpl12(int var1) {
      int var2 = var1;
      RusherhackImpl12 var3 = this;
      this(var2);
      var3.member_010A = new ArrayList<>();
      EventBus.subscribe(var3);
   }

   public static int member_03E0(RusherhackImpl12 var0) {
      return var0.e;
   }

   public double member_0561() {
      RusherhackImpl12 var8 = this;
      member_0468.l();
      double var10003 = Module_7A6F06() + 4.0;
      boolean var10007 = true;
      double var4 = var10003 + var8.e * 2;
      double var6 = 0.0;
      List var10002 = var8.member_010A;
      Iterator var12 = List.iterator();
      List var3 = var10002;

      while (true) {
         if (Iterator.hasNext()) {
            var13 = var12;
            Rusherhack$64 var9 = (Rusherhack$64)Iterator.next();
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
   public Color member_00FE() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowsTheme();
      return ITheme.getPrimaryColor();
   }

   public static int PanelItemBaseImpl(RusherhackImpl12 var0) {
      return var0.e;
   }

   public double Module_7A6F06() {
      return 18.0;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
