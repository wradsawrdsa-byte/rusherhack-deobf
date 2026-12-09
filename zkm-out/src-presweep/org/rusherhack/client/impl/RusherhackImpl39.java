package org.rusherhack.client.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_11910;
import net.minecraft.class_151;
import net.minecraft.class_332;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class RusherhackImpl39 extends GlobalsImpl8 {
   public static IGraphic EventCancellable$4;
   public static boolean Ƌ;
   private static final Map f = new HashMap(13);

   @Override
   public void method_25419() {
      RusherhackImpl39 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var10008 = 2 & 5;
      boolean var10010 = true;
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      method_25406(new class_11909(0.0, 0.0, new class_11910(var10008, var10009)));
      org.rusherhack.client.RusherhackImpl49.Է();
      ITheme var5 = C_04A0.getClickGuiTheme();
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      org.rusherhack.client.RusherhackImpl49.Է();
      ConfigManagerImpl.saveConfig(C_04A0.ը(var5));
      var4.method_25419();
   }

   static {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      Ƌ = (var10000 != 0);
   }

   @Override
   public boolean method_25404(class_11908 var1) {
      RusherhackImpl39 var7 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var5 = class_11908.comp_4795();
      int var6 = class_11908.comp_4796();
      int var8 = class_11908.comp_4797();
      class_11908 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      boolean var10006 = ElementHandlerBase.keyTyped(var5, var6, var8);
      if (var4 != false) {
         if (var10006) {
            Ƌ = (3 >> 1 != 0);
            int var9 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         boolean var10008 = true;
         Ƌ = false;
         var10006 = var7.method_25404(var1);
      }

      return var10006;
   }

   @Override
   public boolean method_25403(class_11909 var1, double var2, double var4) {
      class_11909 var6 = var1;
      RusherhackImpl39 var7 = this;
      return var7.method_25403(var6, var2, var4);
   }

   public RusherhackImpl39() {
      RusherhackImpl39 var3 = this;
      this(StringUtils.$("'=\r2\u000f\u0016\u00118"));

      try {
         String var10003 = Timer.$("8M9P/J\"Y)Se_8Y:P#[9\u00179[8]/V9\u0017)T#[!_?QdK<_");
         boolean var12 = true;
         boolean var10007 = true;
         org.rusherhack.client.impl.GlobalsImpl8.R(EventCancellable$4 = new VectorGraphic(var10003, 64, 64));
      } catch (IOException var9) {
         String var10001 = StringUtils.$("\"0\r=\u00015D%\u000bq\b>\u00055D\u0012\b8\u0007:#\u0004-q\r2\u000b?");
         int var10004 = 3 & 5;
         Object[] var10002 = new Object[3 & 5];
         int var10 = 1;
         var10 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var10] = var9;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      RusherhackImpl39 var7 = this;
      org.rusherhack.client.RusherhackImpl49.Է();
      PanelHandlerBase var15 = C_04A0.getClickGuiHandler();
      var7.method_25394(var1, var2, var3, var4);
      RenderContext var10003 = new RenderContext(var1, var4);
      double var10004 = var2;
      double var12 = var3;
      double var14 = var10004;
      ElementHandlerBase.render(var10003, var14, var12);
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      RusherhackImpl39 var10 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      double var6 = class_11909.comp_4798();
      double var8 = class_11909.comp_4799();
      int var11 = class_11909.method_74245();
      class_11909 var5 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      boolean var10006 = ElementHandlerBase.mouseClicked(var6, var8, var11);
      if (var5 == false) {
         if (var10006) {
            int var13 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10006 = var10.method_25402(var1, var2);
      }

      if (var5 == false) {
         if (var10006) {
            int var12 = 3 & 5;
            return true & true;
         }

         var10006 = false;
         boolean var10008 = true;
      }

      return var10006;
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      double var4 = class_11909.comp_4798();
      double var6 = class_11909.comp_4799();
      int var9 = class_11909.method_74245();
      org.rusherhack.client.RusherhackImpl49.Է();
      PanelHandlerBase var10006 = C_04A0.getClickGuiHandler();
      ElementHandlerBase.mouseReleased(var4, var6, var9);
      var10006.method_25406(var1);
      int var10008 = 2 ^ 3;
      return true ^ true;
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      RusherhackImpl39 var5 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var6 = class_11905.comp_4793();
      class_11905.comp_4794();
      class_11905 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      boolean var10005 = ElementHandlerBase.charTyped((char)var6);
      if (var4 != false) {
         if (var10005) {
            int var10007 = 2 ^ 3;
            return true ^ true;
         }

         var10005 = var5.method_25400(var1);
      }

      return var10005;
   }

   @Override
   public void method_25426() {
      RusherhackImpl39 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      C_04A0 var10002 = org.rusherhack.client.RusherhackImpl49.Է();
      PanelHandlerBase var5 = C_04A0.getClickGuiHandler();
      C_04A0 var3 = var10002;
      Object var6 = var4;
      if (var3 == false) {
         var6 = (IMixinScreen)var4;
         if (!IMixinScreen.isInitialized() && (var3 != false || !var5.positionsInitialized)) {
            ElementHandlerBase.setDefaultPositions();
         }
      }

      ((GlobalsImpl8)var6).method_25426();
   }

   @Override
   public void method_16014(double var1, double var3) {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      ElementHandlerBase.mouseMoved(var1, var3);
      super.method_16014(var1, var3);
   }

   @Override
   public float Ǩ() {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      return ElementHandlerBase.getScale();
   }

   @Override
   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var11 = org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      if (ElementHandlerBase.mouseScrolled(var1, var3, var7)) {
         int var10005 = 4 ^ 5;
         return true ^ true;
      } else {
         return super.method_25401(var1, var3, var5, var7);
      }
   }

   @Override
   public void method_25393() {
      super.method_25393();
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getClickGuiHandler();
      ElementHandlerBase.tick();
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
