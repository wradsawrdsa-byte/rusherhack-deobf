package org.rusherhack.client.api.ui.hud;

import com.google.common.collect.ImmutableList;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.setting.Setting;

public abstract class HudHandlerBase extends ElementHandlerBase<HudElement> {
   private IFontRenderer EventCancellableImpl19;
   public boolean shouldResortLists;
   private static Setting[] member_04E4;

   public void renderElement(HudElement var1, RenderContext var2, double var3, double var5) {
      HudElement var25 = var1;
      HudHandlerBase var27 = this;
      C_0167();
      Matrix3x2fStack var10 = RenderContext.pose();
      RenderContext var9 = var2;
      double var11 = HudElement.getScale();
      Matrix3x2fStack.pushMatrix();
      float var10007 = (float)HudElement.getStartX();
      Matrix3x2fStack.translate((float)var25, (float)HudElement.getStartY());
      Matrix3x2fStack.scale((float)var11, (float)var11);
      if (var9 != null && shouldRenderPrimitively()) {
         double var17 = var5;
         double var19 = var3;
         RenderContext var20 = var2;
         renderPrimitiveHudElement(var25, var20, var19, var17);
      } else {
         double var21 = var5;
         double var23 = var3;
         RenderContext var24 = var2;
         renderHudElement(var25, var24, var23, var21);
      }

      label39: {
         Matrix3x2fStack.popMatrix();
         HudElement var10009 = var25;
         if (var9 != null) {
            if (!(var25 instanceof ListHudElement)) {
               break label39;
            }

            var10009 = var25;
         }

         ListHudElement var26 = (ListHudElement)var10009;
         if (var27.shouldResortLists) {
            ListHudElement.resort();
         }
      }

      if (var9 == null) {
         Setting.member_01EC(!Setting.member_0509());
      }
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      HudHandlerBase var7 = this;
      C_0167();
      boolean var9 = var7.keyTyped(var1, var2, var3);
      PanelHandlerBase var8 = getHudManagerPanel();
      HudHandlerBase var6 = var7;
      boolean var10001 = var9;
      if (var6 != null) {
         if (!var9 && (var6 == null || var8 != null)) {
            var9 = ElementHandlerBase.keyTyped(var1, var2, var3);
         }

         var10001 = var9;
      }

      return var10001;
   }

   @Override
   public void tick() {
      Setting[] var3 = C_0167();
      HudHandlerBase var4 = this;
      PanelHandlerBase var5;
      if (var3 == null || (var5 = getHudManagerPanel()) != null) {
         ElementHandlerBase.tick();
      }

      var4.tick();
   }

   public HudHandlerBase(boolean var1) {
      boolean var10 = var1;
      HudHandlerBase var11 = this;
      int var10001 = 5 >> 3;
      this(var10);
      Object var8 = null;
      var11.EventCancellableImpl19 = (IFontRenderer)var8;
      boolean var10003 = true;
      int var9 = var10001;
      var11.shouldResortLists = (var9 != 0);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      Setting[] var8 = C_0167();
      PanelHandlerBase var9;
      if ((var9 = getHudManagerPanel()) != null) {
         IRenderer2D var24 = IRenderable2D.getRenderer();
         IFontRenderer var11 = getFontRenderer();
         RenderContext.pose();
         boolean var12;
         PanelHandlerBase var10005 = var12 = IRenderer2D.isBuilding();
         if (var8 != null) {
            if (var10005 == false) {
               GuiGraphics var10007 = RenderContext.graphics();
               IFontRenderer var17 = var11;
               IRenderer2D.begin(var10007, var17);
            }

            var10005 = var9;
            double var18 = var4;
            double var20 = var2;
            ElementHandlerBase.render(var1, var20, var18);
            if (var8 == null) {
               return;
            }
         }

         if (var10005 == false) {
            IRenderer2D.end();
         }
      }

      double var21 = var4;
      double var23 = var2;
      renderElements(var1, var23, var21);
   }

   public PanelHandlerBase<?> getHudManagerPanel() {
      RusherHackAPI.getThemeManager();
      IThemeManager.getDefaultTheme();
      ITheme.getHudHandler();
      return getHudManagerPanel();
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      Setting[] var7 = C_0167();
      PanelHandlerBase var9;
      if (var7 == null || (var9 = getHudManagerPanel()) != null) {
         ElementHandlerBase.mouseMoved(var1, var3);
      }

      ElementHandlerBase.consumeMouseMove(var1, var3);
   }

   @Override
   public void setDefaultPositions() {
      Setting[] var3 = C_0167();
      PanelHandlerBase var5;
      if (var3 == null || (var5 = getHudManagerPanel()) != null) {
         ElementHandlerBase.setDefaultPositions();
      }
   }

   public Color getBackgroundColor(HudElement var1, double var2, double var4) {
      RusherHackAPI.getHudManager();
      return IHudManager.getBackgroundColor();
   }

   @Override
   public boolean charTyped(char var1) {
      HudHandlerBase var5 = this;
      C_0167();
      boolean var7 = var5.charTyped(var1);
      PanelHandlerBase var6 = getHudManagerPanel();
      HudHandlerBase var4 = var5;
      boolean var10001 = var7;
      if (var4 != null) {
         if (!var7 && (var4 == null || var6 != null)) {
            var7 = ElementHandlerBase.charTyped(var1);
         }

         var10001 = var7;
      }

      return var10001;
   }

   @Override
   public IFontRenderer getFontRenderer() {
      RusherHackAPI.fonts();
      return Fonts.getHudFontRenderer();
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      HudHandlerBase var10 = this;
      C_0167();
      boolean var12 = ElementHandlerBase.consumeMouseScroll(var1, var3, var5);
      PanelHandlerBase var11 = getHudManagerPanel();
      HudHandlerBase var9 = var10;
      boolean var10002 = var12;
      if (var9 != null) {
         if (!var12 && (var9 == null || var11 != null)) {
            var12 = ElementHandlerBase.mouseScrolled(var1, var3, var5);
         }

         var10002 = var12;
      }

      return var10002;
   }

   public void renderPrimitiveHudElement(HudElement param1, RenderContext param2, double param3, double param5) {
         double var21 = var5;
         double var23 = var3;
         RenderContext var24 = var2;
         renderHudElement(var25, var24, var23, var21);
      }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      HudHandlerBase var9 = this;
      C_0167();
      boolean var11 = ElementHandlerBase.consumeMouseClick(var1, var3, var5);
      PanelHandlerBase var10 = getHudManagerPanel();
      HudHandlerBase var8 = var9;
      boolean var10002 = var11;
      if (var8 != null) {
         if (!var11 && (var8 == null || var10 != null)) {
            var11 = ElementHandlerBase.mouseClicked(var1, var3, var5);
         }

         var10002 = var11;
      }

      return var10002;
   }

   public boolean isElementHovered(HudElement var1, double var2, double var4) {
      HudElement var17 = var1;
      C_0167();
      double var9 = HudElement.getStartX();
      double var11 = HudElement.getStartY();
      double var13 = ScaledElementBase.getScaledWidth();
      double var15 = ScaledElementBase.getScaledHeight();
      HudElement var8 = var17;
      double var19;
      int var10004 = (var19 = var2 - var9) == 0.0 ? 0 : (var19 < 0.0 ? -1 : 1);
      if (var8 != null) {
         if (var10004 >= 0) {
            double var20;
            var10004 = (var20 = var2 - (var9 + var13)) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
            if (var8 == null) {
               return (var10004 != 0);
            }

            if (var10004 <= 0) {
               double var21;
               var10004 = (var21 = var4 - var11) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               if (var8 == null) {
                  return (var10004 != 0);
               }

               if (var10004 >= 0) {
                  double var22;
                  var10004 = (var22 = var4 - (var11 + var15)) == 0.0 ? 0 : (var22 < 0.0 ? -1 : 1);
                  if (var8 == null) {
                     return (var10004 != 0);
                  }

                  if (var10004 <= 0) {
                     int var18 = 5 >> 2;
                     return (5 >> 2 != 0);
                  }
               }
            }
         }

         var10004 = 0;
         boolean var10006 = true;
      }

      return (var10004 != 0);
   }

   @Override
   public void initialize() {
      Setting[] var3 = C_0167();
      PanelHandlerBase var5;
      if (var3 == null || (var5 = getHudManagerPanel()) != null) {
         ElementHandlerBase.initialize();
      }
   }

   public void renderHudElementBackground(HudElement var1, RenderContext var2, IRenderer2D var3, double var4, double var6, int var8) {
      HudElement var9 = var1;
      double var10002 = 0.0;
      IRenderer2D.drawRectangle((double)var9, ElementBase.getWidth(), (double)var9, ElementBase.getHeight(), 1.0F, var8, var8);
   }

   @Override
   public void renderElements(RenderContext var1, double var2, double var4) {
      Setting[] var8 = C_0167();
      HudHandlerBase var10 = this;
      IRenderer2D var9 = IRenderable2D.getRenderer();
      IFontRenderer var23 = getFontRenderer();
      if (var8 != null) {
         if (!var10.shouldResortLists) {
            HudHandlerBase var25;
            Object var10004;
            label78: {
               label77: {
                  label86: {
                     label87: {
                        IFontRenderer var10003 = var10.EventCancellableImpl19;
                        var10004 = var8;
                        if (var8 != null) {
                           if (var10.EventCancellableImpl19 == null) {
                              break label86;
                           }

                           var25 = var10;
                           if (var8 == null) {
                              break label87;
                           }

                           var10003 = var10.EventCancellableImpl19;
                        }

                        var10004 = var23;
                        if (var10003 == var23) {
                           break label86;
                        }

                        var25 = var10;
                     }

                     var10004 = shouldRenderPrimitively();
                     if (var8 == null) {
                        break label77;
                     }

                     if (var10004 == 0) {
                        var10004 = 3 >> 1;
                        int var10006 = 3 >> 1;
                        break label78;
                     }
                  }

                  var25 = false;
               }

               boolean var26 = true;
            }

            Object var16 = var10004;
            var25.shouldResortLists = (boolean)var16;
         }

         IFontRenderer var17 = var23;
         var10.EventCancellableImpl19 = var17;
         GuiGraphics var10005 = RenderContext.graphics();
         IFontRenderer var18 = var23;
         IRenderer2D.begin(var10005, var18);
      }

      getElements();
      Iterator var24 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            IRenderer2D.end();
            break;
         }

         HudElement var11 = (HudElement)Iterator.next();
         if (var8 == null) {
            break;
         }

         IRenderable2D var10007 = var11;
         if (var8 != null) {
            if (!ElementHandlerBase.isEnabled(var11)) {
               continue;
            }

            var10007 = var10;
         }

         double var19 = var4;
         double var21 = var2;
         RenderContext var22 = var1;
         renderElement((HudElement)var10007, var22, var21, var19);
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      Setting[] var8 = C_0167();
      PanelHandlerBase var10;
      if (var8 == null || (var10 = getHudManagerPanel()) != null) {
         ElementHandlerBase.mouseReleased(var1, var3, var5);
      }

      ElementHandlerBase.consumeMouseRelease(var1, var3, var5);
   }

   public boolean shouldRenderPrimitively() {
      Setting[] var3 = C_0167();
      if (Globals.mc.player != null && Globals.mc.level != null) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   @Override
   public List<HudElement> getElements() {
      RusherHackAPI.getHudManager();
      return ImmutableList.copyOf(IFeatureManager.getFeatures());
   }

   public boolean consumeElementMouseClick(HudElement var1, double var2, double var4, int var6) {
      Setting[] var9 = C_0167();
      HudElement var10 = var1;
      HudHandlerBase var11 = this;
      if (HudElement.isHovered(var2, var4) && var11.consumeElementMouseClick(var10, var2, var4, var6)) {
         int var12 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public void moveElementToTop(HudElement var1) {
      HudElement var2 = var1;
      RusherHackAPI.getHudManager();
      IHudManager.moveToTop(var2);
   }

   public void renderHudElement(HudElement var1, RenderContext var2, double var3, double var5) {
      C_0167();
      IRenderer2D var31 = IRenderable2D.getRenderer();
      IFontRenderer var11 = HudElement.getFontRenderer();
      boolean var12 = IRenderer2D.isBuilding();
      RenderContext.pose();
      if (!var12) {
         GuiGraphics var10006 = RenderContext.graphics();
         IFontRenderer var17 = var11;
         IRenderer2D.begin(var10006, var17);
      }

      double var18 = var5;
      double var20 = var3;
      getBackgroundColor(var1, var20, var18);
      int var32 = Color.getRGB();
      Object var10011 = ElementBase.getWidth();
      double var10013 = ElementBase.getHeight();
      int var21 = var32;
      double var23 = var10013;
      HudElement var25 = var1;
      Object var26 = var10011;
      HudElement var27 = var1;
      renderHudElementBackground((HudElement)var31, (RenderContext)var27, (IRenderer2D)var26, (double)var25, var23, var21);
      double var28 = var5;
      double var30 = var3;
      HudElement.render(var2, var30, var28);
      if (var1 == false) {
         IRenderer2D.end();
      }

      if (Setting.member_0509()) {
         Module_812EEF(new Setting[1]);
      }
   }

   public static void Module_812EEF(Setting[] var0) {
      member_04E4 = var0;
   }

   public static Setting[] C_0167() {
      return member_04E4;
   }

   static {
      if (C_0167() == null) {
         Module_812EEF(new Setting[5]);
      }
   }

   private static Throwable keyCodec(Throwable var0) {
      return var0;
   }
}
