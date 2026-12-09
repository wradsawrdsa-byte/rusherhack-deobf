package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.logging.ILog;

public final class RusherhackImpl3 extends GlobalsImpl8 {
   public static IGraphic Game$6 = null;
   public static IGraphic Rusherhack$53 = null;
   private static final Map f = new HashMap(13);

   @Override
   public boolean method_25421() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void method_16014(double var1, double var3) {
      super.method_16014(var1, var3);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      ElementHandlerBase.mouseMoved(var1, var3);
   }

   @Override
   public void method_25426() {
      super.method_25426();
   }

   @Override
   public void method_25419() {
      RusherhackImpl3 var4 = this;
      int var10000 = org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      var4.method_25419();
      int var3 = var10000;
      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      Ǳ.getVisibleWindows();
      Iterator var5 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            int var10011 = 3 >> 2;
            boolean var10013 = true;
            int var10012 = 5 >> 3;
            boolean var10014 = true;
            method_25406(new class_11909(0.0, 0.0, new class_11910(var10011, var10012)));
            break;
         }

         Window var10005 = (Window)Iterator.next();
         Window.getRootView();
         WindowView.unfocus();
      } while (var3 != 0);
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      boolean var10 = var2;
      double var5 = class_11909.comp_4798();
      double var7 = class_11909.comp_4799();
      int var9 = class_11909.method_74245();
      boolean var13;
      if (!(var13 = var1.method_25402(var1, var10))) {
         org.rusherhack.client.RusherhackImpl49.Է();
         WindowHandlerBase var12 = C_04A0.getWindowHandler();
         ElementHandlerBase.mouseClicked(var5, var7, var9);
         return (boolean)var12;
      }

      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      Ǳ.getVisibleWindows();
      Iterator var11 = List.iterator();

      while (Iterator.hasNext()) {
         Window var10008 = (Window)Iterator.next();
         int var10009 = 2 & 5;
         boolean var10011 = true;
         Window.setFocused((var10009 != 0));
      }

      return var13;
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      int var5 = class_11905.comp_4793();
      class_11905.comp_4794();
      org.rusherhack.client.RusherhackImpl49.Է();
      WindowHandlerBase var10005 = C_04A0.getWindowHandler();
      WindowHandlerBase.charTyped((char)var5);
      return var10005.method_25400(var1);
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      class_332 var15 = var1;
      RusherhackImpl3 var17 = this;
      var17.method_25394(var15, var2, var3, var4);
      org.rusherhack.client.RusherhackImpl49.Է();
      WindowHandlerBase var7 = C_04A0.getWindowHandler();
      RenderContext var16 = new RenderContext(var15, var4);
      double var10004 = var2;
      double var12 = var3;
      double var14 = var10004;
      ElementHandlerBase.render(var16, var14, var12);
   }

   @Override
   public void method_25393() {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      WindowHandlerBase.tick();
      super.method_25393();
   }

   public RusherhackImpl3() {
      RusherhackImpl3 var3 = this;
      this(ElementBase.$("C,z!{2g"));

      try {
         String var10003 = RusherhackImpl25.C_0121("u t=b'o4d>(2u4w=n6tzt6u0b;tzp<i1h\"t{t#`");
         boolean var13 = true;
         boolean var10007 = true;
         org.rusherhack.client.impl.GlobalsImpl8.R(Rusherhack$53 = new VectorGraphic(var10003, 128, 128));
         var10003 = ElementBase.$("7a6| f-u&\u007fjs7u5|,w6;2}+p*c6;!q#u0x1K,w*zkg3s");
         var13 = true;
         var10007 = true;
         Game$6 = new VectorGraphic(var10003, 32, 32);
      } catch (Throwable var9) {
         String var10001 = RusherhackImpl25.C_0121("A4n9b1'!huk:f1'\"n;c:pun6h;to'");
         int var10004 = 3 & 5;
         Object[] var10002 = new Object[3 & 5];
         int var11 = 1;
         var11 = 5 >> 3;
         boolean var10006 = true;
         var10002[var11] = var9;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }
   }

   @Override
   public boolean method_25401(double var1, double var3, double var5, double var7) {
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      boolean var12 = super.method_25401(var1, var3, var5, var7);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      if (ElementHandlerBase.mouseScrolled(var1, var3, var7)) {
         int var10005 = 4 ^ 5;
         return true ^ true;
      } else {
         return var12;
      }
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      double var4 = class_11909.comp_4798();
      double var6 = class_11909.comp_4799();
      int var9 = class_11909.method_74245();
      var1.method_25406(var1);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      ElementHandlerBase.mouseReleased(var4, var6, var9);
      int var10008 = 3 & 5;
      return true & true;
   }

   @Override
   public boolean method_25404(class_11908 var1) {
      RusherhackImpl3 var7 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      int var5 = class_11908.comp_4795();
      int var6 = class_11908.comp_4796();
      int var8 = class_11908.comp_4797();
      class_11908 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      boolean var10006 = WindowHandlerBase.keyTyped(var5, var6, var8);
      if (var4 == false) {
         if (var10006) {
            int var10008 = 3 & 5;
            return true & true;
         }

         var10006 = var7.method_25404(var1);
      }

      return var10006;
   }

   @Override
   public float Ǩ() {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      return ElementHandlerBase.getScale();
   }

   @Override
   public boolean method_25403(class_11909 var1, double var2, double var4) {
      class_11909 var6 = var1;
      RusherhackImpl3 var7 = this;
      return var7.method_25403(var6, var2, var4);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
