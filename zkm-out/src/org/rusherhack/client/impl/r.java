package org.rusherhack.client.impl;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;

public final class r extends RusherhackImpl {
   private final Window member_0195;

   @Override
   public void mouseMoved(double var1, double var3) {
      super.mouseMoved(var1, var3);
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowHandler();
      ElementHandlerBase.mouseMoved(var1, var3);
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      double var4 = MouseButtonEvent.x();
      double var6 = MouseButtonEvent.y();
      int var9 = MouseButtonEvent.button();
      var1.mouseReleased(var1);
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowHandler();
      ElementHandlerBase.mouseReleased(var4, var6, var9);
      int var10008 = 2 ^ 3;
      return true ^ true;
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      r var7 = this;
      GlobalsImpl8.RusherhackImpl42();
      int var5 = KeyEvent.key();
      int var6 = KeyEvent.scancode();
      int var8 = KeyEvent.modifiers();
      KeyEvent var4 = var1;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowHandler();
      boolean var10006 = WindowHandlerBase.keyTyped(var5, var6, var8);
      if (var4 != false) {
         if (var10006) {
            int var10008 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10006 = var7.keyPressed(var1);
      }

      return var10006;
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      boolean var10 = var2;
      double var5 = MouseButtonEvent.x();
      double var7 = MouseButtonEvent.y();
      int var9 = MouseButtonEvent.button();
      boolean var13;
      if (!(var13 = var1.mouseClicked(var1, var10))) {
         org.rusherhack.client.RusherhackImpl49.method_0537();
         WindowHandlerBase var12 = C_04A0.getWindowHandler();
         ElementHandlerBase.mouseClicked(var5, var7, var9);
         return (boolean)var12;
      }

      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      member_01F1.getVisibleWindows();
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
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      GlobalsImpl8.RusherhackImpl42();
      boolean var12 = super.mouseScrolled(var1, var3, var5, var7);
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowHandler();
      if (ElementHandlerBase.mouseScrolled(var1, var3, var7)) {
         int var10005 = 4 ^ 5;
         return true ^ true;
      } else {
         return var12;
      }
   }

   public Window member_00E7() {
      return this.member_0195;
   }

   @Override
   public void tick() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.getWindowHandler();
      WindowHandlerBase.tick();
      super.tick();
   }

   @Override
   public void onClose() {
      super.onClose();
      Window.onClose();
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      int var10009 = 3 & 4;
      boolean var10011 = true;
      mouseReleased(new MouseButtonEvent(0.0, 0.0, new MouseButtonInfo(var10008, var10009)));
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      char var5 = (char)CharacterEvent.codepoint();
      org.rusherhack.client.RusherhackImpl49.method_0537();
      WindowHandlerBase var10004 = C_04A0.getWindowHandler();
      WindowHandlerBase.charTyped(var5);
      return var10004.charTyped(var1);
   }

   @Override
   public void init() {
      super.init();
   }

   public r(Window var1, Screen var2) {
      Window var3 = var1;
      r var4 = this;
      this(Component.literal(var3.getDisplayName()), var2);
      var4.member_0195 = var3;
   }

   @Override
   public boolean isPauseScreen() {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      r var7 = this;
      var7.render(var1, var2, var3, var4);
      org.rusherhack.client.RusherhackImpl49.method_0537();
      WindowHandlerBase var15 = C_04A0.getWindowHandler();
      RenderContext var10003 = new RenderContext(var1, var4);
      double var10004 = var2;
      double var12 = var3;
      double var14 = var10004;
      ElementHandlerBase.render(var10003, var14, var12);
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }
}
