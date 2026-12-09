package org.rusherhack.client.api.ui.panel;

import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;

public interface IPanelItem extends IRenderable2D, IClickable, ITypeable {
   double getWidth();

   double getHeight(boolean var1);

   boolean isHovered(double var1, double var3, boolean var5);

   @Override
   default boolean isHovered(double var1, double var3) {
      int var10005 = 3 & 5;
      return isHovered(var1, var3, true & true);
   }

   default boolean isVisible() {
      int var10002 = 2 ^ 3;
      return true ^ true;
   }
}
