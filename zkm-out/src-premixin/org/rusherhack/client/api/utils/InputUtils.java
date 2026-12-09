package org.rusherhack.client.api.utils;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import org.rusherhack.client.api.Globals;

public final class InputUtils implements Globals {
   public static double getMouseY() {
      MouseHandler.ypos();
      double var10003 = Minecraft.getWindow() * Window.getGuiScaledHeight();
      return Minecraft.getWindow() / Window.getScreenHeight();
   }

   public static double getMouseX() {
      MouseHandler.xpos();
      double var10003 = Minecraft.getWindow() * Window.getGuiScaledWidth();
      return Minecraft.getWindow() / Window.getScreenWidth();
   }
}
