package org.rusherhack.client.impl;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;

public final class r extends RusherhackImpl {
   private final Window ƕ;

   @Override
   public void method_16014(double var1, double var3) {
      super.method_16014(var1, var3);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      ElementHandlerBase.mouseMoved(var1, var3);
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
      int var10008 = 2 ^ 3;
      return true ^ true;
   }

   @Override
   public boolean method_25404(class_11908 var1) {
      r var7 = this;
      GlobalsImpl8.RusherhackImpl42();
      int var5 = class_11908.comp_4795();
      int var6 = class_11908.comp_4796();
      int var8 = class_11908.comp_4797();
      class_11908 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      boolean var10006 = WindowHandlerBase.keyTyped(var5, var6, var8);
      if (var4 != false) {
         if (var10006) {
            int var10008 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10006 = var7.method_25404(var1);
      }

      return var10006;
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
         int var10009 = 5 >> 3;
         boolean var10011 = true;
         Window.setFocused((var10009 != 0));
      }

      return var13;
   }

   @Override
   public boolean method_25401(double var1, double var3, double var5, double var7) {
      GlobalsImpl8.RusherhackImpl42();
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

   public Window ç() {
      return this.ƕ;
   }

   @Override
   public void method_25393() {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getWindowHandler();
      WindowHandlerBase.tick();
      super.method_25393();
   }

   @Override
   public void method_25419() {
      super.method_25419();
      Window.onClose();
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      int var10009 = 3 & 4;
      boolean var10011 = true;
      method_25406(new class_11909(0.0, 0.0, new class_11910(var10008, var10009)));
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      char var5 = (char)class_11905.comp_4793();
      org.rusherhack.client.RusherhackImpl49.Է();
      WindowHandlerBase var10004 = C_04A0.getWindowHandler();
      WindowHandlerBase.charTyped(var5);
      return var10004.method_25400(var1);
   }

   @Override
   public void method_25426() {
      super.method_25426();
   }

   public r(Window var1, class_437 var2) {
      Window var3 = var1;
      r var4 = this;
      this(class_2561.method_43470(var3.getDisplayName()), var2);
      var4.ƕ = var3;
   }

   @Override
   public boolean method_25421() {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      r var7 = this;
      var7.method_25394(var1, var2, var3, var4);
      org.rusherhack.client.RusherhackImpl49.Է();
      WindowHandlerBase var15 = C_04A0.getWindowHandler();
      RenderContext var10003 = new RenderContext(var1, var4);
      double var10004 = var2;
      double var12 = var3;
      double var14 = var10004;
      ElementHandlerBase.render(var10003, var14, var12);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
