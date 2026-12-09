package org.rusherhack.client.impl;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.GuiGraphics;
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
   public static boolean member_018B;
   private static final Map f = new HashMap(13);

   @Override
   public void onClose() {
      RusherhackImpl39 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var10008 = 2 & 5;
      boolean var10010 = true;
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      mouseReleased(new MouseButtonEvent(0.0, 0.0, new MouseButtonInfo(var10008, var10009)));
      org.rusherhack.client.RusherhackImpl49.method_0537();
      ITheme var5 = C_04A0.getClickGuiTheme();
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      org.rusherhack.client.RusherhackImpl49.method_0537();
      ConfigManagerImpl.saveConfig(C_04A0.member_0568(var5));
      var4.onClose();
   }

   static {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      member_018B = (var10000 != 0);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      RusherhackImpl39 var7 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var5 = KeyEvent.key();
      int var6 = KeyEvent.scancode();
      int var8 = KeyEvent.modifiers();
      KeyEvent var4 = var1;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      boolean var10006 = ElementHandlerBase.keyTyped(var5, var6, var8);
      if (var4 != false) {
         if (var10006) {
            member_018B = (3 >> 1 != 0);
            int var9 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         boolean var10008 = true;
         member_018B = false;
         var10006 = var7.keyPressed(var1);
      }

      return var10006;
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      MouseButtonEvent var6 = var1;
      RusherhackImpl39 var7 = this;
      return var7.mouseDragged(var6, var2, var4);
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
   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      RusherhackImpl39 var7 = this;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      PanelHandlerBase var15 = C_04A0.getClickGuiHandler();
      var7.render(var1, var2, var3, var4);
      RenderContext var10003 = new RenderContext(var1, var4);
      double var10004 = var2;
      double var12 = var3;
      double var14 = var10004;
      ElementHandlerBase.render(var10003, var14, var12);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      RusherhackImpl39 var10 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      double var6 = MouseButtonEvent.x();
      double var8 = MouseButtonEvent.y();
      int var11 = MouseButtonEvent.button();
      MouseButtonEvent var5 = var1;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      boolean var10006 = ElementHandlerBase.mouseClicked(var6, var8, var11);
      if (var5 == false) {
         if (var10006) {
            int var13 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10006 = var10.mouseClicked(var1, var2);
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
   public boolean mouseReleased(MouseButtonEvent var1) {
      double var4 = MouseButtonEvent.x();
      double var6 = MouseButtonEvent.y();
      int var9 = MouseButtonEvent.button();
      org.rusherhack.client.RusherhackImpl49.method_0537();
      PanelHandlerBase var10006 = C_04A0.getClickGuiHandler();
      ElementHandlerBase.mouseReleased(var4, var6, var9);
      var10006.mouseReleased(var1);
      int var10008 = 2 ^ 3;
      return true ^ true;
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      RusherhackImpl39 var5 = this;
      org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      int var6 = CharacterEvent.codepoint();
      CharacterEvent.modifiers();
      CharacterEvent var4 = var1;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      boolean var10005 = ElementHandlerBase.charTyped((char)var6);
      if (var4 != false) {
         if (var10005) {
            int var10007 = 2 ^ 3;
            return true ^ true;
         }

         var10005 = var5.charTyped(var1);
      }

      return var10005;
   }

   @Override
   public void init() {
      RusherhackImpl39 var4 = this;
      org.rusherhack.client.impl.GlobalsImpl8.C_0492();
      C_04A0 var10002 = org.rusherhack.client.RusherhackImpl49.method_0537();
      PanelHandlerBase var5 = C_04A0.getClickGuiHandler();
      C_04A0 var3 = var10002;
      Object var6 = var4;
      if (var3 == false) {
         var6 = (IMixinScreen)var4;
         if (!IMixinScreen.isInitialized() && (var3 != false || !var5.positionsInitialized)) {
            ElementHandlerBase.setDefaultPositions();
         }
      }

      ((GlobalsImpl8)var6).init();
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      ElementHandlerBase.mouseMoved(var1, var3);
      super.mouseMoved(var1, var3);
   }

   @Override
   public float member_01E8() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      return ElementHandlerBase.getScale();
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int var11 = org.rusherhack.client.impl.GlobalsImpl8.RusherhackImpl42();
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      if (ElementHandlerBase.mouseScrolled(var1, var3, var7)) {
         int var10005 = 4 ^ 5;
         return true ^ true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   @Override
   public void tick() {
      super.tick();
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getClickGuiHandler();
      ElementHandlerBase.tick();
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
