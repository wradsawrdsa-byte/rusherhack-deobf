package org.rusherhack.client.api.utils;

import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.rusherhack.client.api.Globals;

public final class InputUtils implements Globals {
   public static double getMouseY() {
      class_312.method_1604();
      double var10003 = class_310.method_22683() * class_1041.method_4502();
      return class_310.method_22683() / class_1041.method_4507();
   }

   public static double getMouseX() {
      class_312.method_1603();
      double var10003 = class_310.method_22683() * class_1041.method_4486();
      return class_310.method_22683() / class_1041.method_4480();
   }
}
