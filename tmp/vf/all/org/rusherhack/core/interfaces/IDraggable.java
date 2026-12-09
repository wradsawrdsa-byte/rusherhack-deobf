package org.rusherhack.core.interfaces;

public interface IDraggable extends IClickable {
   void mouseMoved(double var1, double var3);

   default boolean isDragging() {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }
}
