package org.rusherhack.client.api.ui.theme;

import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;

public interface IThemeManager {
   ITheme getDefaultTheme();

   void registerTheme(ITheme var1);

   Screen getClickGuiScreen();

   Screen getWindowsScreen();

   default PanelHandlerBase<?> getClickGuiHandler() {
      getClickGuiTheme();
      return ITheme.getClickGuiHandler();
   }

   ITheme getHudTheme();

   @Deprecated
   default ITheme getCurrentTheme() {
      return getClickGuiTheme();
   }

   default HudHandlerBase getHudHandler() {
      getHudTheme();
      return ITheme.getHudHandler();
   }

   default WindowHandlerBase getWindowHandler() {
      getWindowsTheme();
      return ITheme.getWindowHandler();
   }

   ITheme getWindowsTheme();

   Screen getHudEditorScreen();

   ITheme getClickGuiTheme();
}
