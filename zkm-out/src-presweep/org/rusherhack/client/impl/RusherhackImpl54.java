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
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl54 extends GlobalsImpl8 {
   private final HudManagerImpl C_015E;
   public static IGraphic FeatureManagerImpl;
   private static final Map f = new HashMap(13);

   @Override
   public boolean method_25404(class_11908 var1) {
      RusherhackImpl54 var7 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      int var5 = class_11908.comp_4795();
      int var6 = class_11908.comp_4796();
      int var8 = class_11908.comp_4797();
      class_11908 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      boolean var10006 = HudHandlerBase.keyTyped(var5, var6, var8);
      if (var4 == false) {
         if (var10006) {
            int var10008 = 2 ^ 3;
            return true ^ true;
         }

         var10006 = var7.method_25404(var1);
      }

      return var10006;
   }

   @Override
   public void method_25419() {
      RusherhackImpl54 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      int var10009 = 2 & 5;
      boolean var10011 = true;
      method_25406(new class_11909(0.0, 0.0, new class_11910(var10008, var10009)));
      org.rusherhack.client.RusherhackImpl49.Է();
      ITheme var5 = C_04A0.getHudTheme();
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      org.rusherhack.client.RusherhackImpl49.Է();
      ConfigManagerImpl.saveConfig(C_04A0.ը(var5));
      ConfigManagerImpl var6 = org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      org.rusherhack.client.RusherhackImpl49.C_00DC();
      ConfigManagerImpl.saveConfig(HudManagerImpl.C_022A());
      var4.method_25419();
      ConfigManagerImpl var3 = var6;
      if (var3 == false) {
         Setting.Ǭ(true);
      }
   }

   @Override
   public boolean method_25400(class_11905 var1) {
      RusherhackImpl54 var5 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      int var6 = class_11905.comp_4793();
      class_11905.comp_4794();
      class_11905 var4 = var1;
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      boolean var10005 = HudHandlerBase.charTyped((char)var6);
      if (var4 == false) {
         if (var10005) {
            int var10007 = 3 & 5;
            return true & true;
         }

         var10005 = var5.method_25400(var1);
      }

      return var10005;
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      class_332 var17 = var1;
      RusherhackImpl54 var19 = this;
      var19.method_25394(var17, var2, var3, var4);
      RenderContext var18 = new RenderContext(var17, var4);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      double var10004 = var2;
      double var11 = var3;
      double var13 = var10004;
      HudHandlerBase.render(var18, var13, var11);
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.b();
      double var10007 = var2;
      double var14 = var3;
      double var16 = var10007;
      ScaledElementBaseImpl.render(var18, var16, var14);
   }

   public RusherhackImpl54() {
      RusherhackImpl54 var3 = this;
      this(WindowContentHandlerBase.$("\r\u000f!Z\u0000\u001e,\u000e*\b"));

      try {
         String var10003 = RusherhackImpl38.U("TjUwCmN~Et\txT~VwO|U0U|TzCqU0NjBzBvRpT1UiA");
         boolean var12 = true;
         boolean var10007 = true;
         org.rusherhack.client.impl.GlobalsImpl8.R(FeatureManagerImpl = new VectorGraphic(var10003, 64, 64));
      } catch (IOException var9) {
         String var10001 = WindowContentHandlerBase.$("<$\u0013)\u001f!Z1\u0015e\u0016*\u001b!Z\r\u000f!?!\u00131\u00157Z,\u0019*\u0014");
         int var10004 = 2 ^ 3;
         Object[] var10002 = new Object[2 ^ 3];
         int var10 = 1;
         var10 = 3 >> 2;
         boolean var10006 = true;
         var10002[var10] = var9;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }

      org.rusherhack.client.RusherhackImpl49.EventCancellable$4.C_015E = org.rusherhack.client.RusherhackImpl49.C_00DC();
   }

   @Override
   public void ȓ(class_332 var1, int var2, int var3, float var4) {
   }

   @Override
   public float Ǩ() {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      HudHandlerBase.getHudManagerPanel();
      return ElementHandlerBase.getScale();
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      double var4 = class_11909.comp_4798();
      double var6 = class_11909.comp_4799();
      int var9 = class_11909.method_74245();
      org.rusherhack.client.RusherhackImpl49.Է();
      HudHandlerBase var10006 = C_04A0.getHudHandler();
      HudHandlerBase.mouseReleased(var4, var6, var9);
      var10006.method_25406(var1);
      int var10008 = 5 >> 2;
      return (5 >> 2 != 0);
   }

   @Override
   public void method_25426() {
      RusherhackImpl54 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      org.rusherhack.client.RusherhackImpl49.Է();
      HudHandlerBase var10003 = C_04A0.getHudHandler();
      PanelHandlerBase var5 = HudHandlerBase.getHudManagerPanel();
      HudHandlerBase var3 = var10003;
      Object var6 = var4;
      if (var3 != false) {
         var6 = (IMixinScreen)var4;
         label33:
         if (!IMixinScreen.isInitialized()) {
            PanelHandlerBase var10004 = var5;
            if (var3 != false) {
               if (var5 == null) {
                  break label33;
               }

               var10004 = var5;
            }

            if (var3 == false || !var10004.positionsInitialized) {
               ElementHandlerBase.setDefaultPositions();
            }
         }
      }

      ((GlobalsImpl8)var6).method_25426();
   }

   @Override
   public boolean method_16803(class_11908 var1) {
      class_11908 var2 = var1;
      RusherhackImpl54 var3 = this;
      return var3.method_16803(var2);
   }

   @Override
   public boolean method_25401(double var1, double var3, double var5, double var7) {
      int var11 = org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      if (HudHandlerBase.mouseScrolled(var1, var3, var7)) {
         int var10005 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         return super.method_25401(var1, var3, var5, var7);
      }
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      int var5 = org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      double var6 = class_11909.comp_4798();
      double var8 = class_11909.comp_4799();
      int var11 = class_11909.method_74245();
      org.rusherhack.client.RusherhackImpl49 var10003 = var1.method_25402(var1, var2);
      if (var5 != 0) {
         if (var10003 != false) {
            int var13 = 2 ^ 3;
            return true ^ true;
         }

         var10003 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
         org.rusherhack.client.RusherhackImpl49.Է();
         C_04A0.getHudHandler();
         HudHandlerBase.mouseClicked(var6, var8, var11);
      }

      if (var5 != 0) {
         if (var10003 != false) {
            int var12 = 4 ^ 5;
            return true ^ true;
         }

         var10003 = false;
         boolean var10005 = true;
      }

      return (boolean)var10003;
   }

   @Override
   public void method_16014(double var1, double var3) {
      org.rusherhack.client.RusherhackImpl49.Է();
      C_04A0.getHudHandler();
      HudHandlerBase.mouseMoved(var1, var3);
   }

   @Override
   public void method_25393() {
      super.method_25393();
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
