package org.rusherhack.client.api.system;

import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_2586;
import org.rusherhack.client.api.setting.ColorSetting;

public interface Colors {
   ColorSetting primaryColor();

   int getRainbowColor(ColorSetting var1, int var2);

   Color getBlockEntityColor(class_2586 var1, Colors$ColorMode var2);

   Color getEntityColor(class_1297 var1, Colors$ColorMode var2);
}
