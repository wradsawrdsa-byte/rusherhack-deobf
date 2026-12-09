package org.rusherhack.core.bind.key;

public interface IKey {
   default String getDisplayLabel() {
      int var10003 = 5 >> 2;
      return getLabel((5 >> 2 != 0));
   }

   String getLabel(boolean var1);

   boolean isKeyDown();
}
