package org.rusherhack.client.api.system;

import java.awt.Color;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.core.feature.IFeatureManager;

public interface IHudManager extends IFeatureManager<HudElement> {
   Color getSecondaryColor();

   void moveToTop(HudElement var1);

   Color getModuleToggleColor(boolean var1);

   Color getPrimaryColor();

   double getScale();

   Color getBackgroundColor();

   boolean isGlobalColorSynced();

   boolean isThemeColorSynced();
}
