package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public abstract class RusherhackImpl extends Screen {
   private final Screen EventCancellableImpl;
   private static final Map e = new HashMap(13);

   @Override
   public void tick() {
      int var3 = GlobalsImpl8.C_0492();
      RusherhackImpl var10000 = this;
      if (var3 == 0) {
         if (this.EventCancellableImpl != null) {
            Screen.tick();
         }

         var10000 = this;
      }

      var10000.tick();
   }

   @Override
   public void onClose() {
      Minecraft.setScreen(this.EventCancellableImpl);
   }

   @Override
   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      int var7 = GlobalsImpl8.RusherhackImpl42();
      GuiGraphics var18 = var1;
      RusherhackImpl var19 = this;
      if (var7 != 0) {
         if (var19.EventCancellableImpl != null) {
            boolean var10004 = true;
            boolean var10005 = true;
            float var12 = var4;
            int var13 = -1;
            int var14 = -1;
            Screen.render(var18, var14, var13, var12);
         }

         GuiGraphics.pose();
         Matrix3x2fStack.translate(0.0F, 0.0F);
         float var15 = var4;
         int var16 = var3;
         int var17 = var2;
         renderBackground(var18, var17, var16, var15);
      }
   }

   @Override
   public boolean isPauseScreen() {
      int var3 = GlobalsImpl8.C_0492();
      if (this.EventCancellableImpl != null) {
         return Screen.isPauseScreen();
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public void renderBackground(GuiGraphics var1, int var2, int var3, float var4) {
      int var7 = GlobalsImpl8.C_0492();
      RusherhackImpl var8 = this;
      if (var7 == 0) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            Boolean var10003 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               org.rusherhack.client.impl.render.RenderImpl7.C_04D1();
               float var10007 = 0.0F;
               Minecraft.getWindow();
               org.rusherhack.client.impl.render.RenderImpl7.Rusherhack$57(Window.getGuiScaledWidth(), (float)Globals.mc, (float)Minecraft.getWindow(), Window.getGuiScaledHeight());
               org.rusherhack.client.impl.render.RenderImpl7.member_017B();
               Integer var10013 = (Integer)Setting.getValue();
               org.rusherhack.client.impl.render.RenderImpl7.method_0534(Integer.intValue());
               return;
            }
         }

         int var9 = 3 >> 2;
         boolean var10005 = true;
         int var10004 = 3 >> 2;
         boolean var10006 = true;
         GuiGraphics.fillGradient(var9, var10004, var8.width, var8.height, -1072689136, -804253680);
      }
   }

   public RusherhackImpl(Component var1, Screen var2) {
      Screen var3 = var2;
      var2 = this;
      this(var1);
      var2.EventCancellableImpl = var3;
   }

   @Override
   public void resize(int var1, int var2) {
      int var5 = GlobalsImpl8.C_0492();
      int var6 = var2;
      RusherhackImpl var7 = this;
      RusherhackImpl var8 = var7;
      if (var5 == 0) {
         if (var7.EventCancellableImpl != null) {
            Screen.resize(var7.width, var7.height);
         }

         var8 = var7;
      }

      var8.resize(var1, var6);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
