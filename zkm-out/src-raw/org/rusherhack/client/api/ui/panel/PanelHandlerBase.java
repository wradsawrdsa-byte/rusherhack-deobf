package org.rusherhack.client.api.ui.panel;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;

public abstract class PanelHandlerBase<T extends ElementBase> extends ElementHandlerBase<T> {
   public final List<T> panels;

   public abstract T createPanel(String var1);

   @Override
   public List<T> getElements() {
      return this.panels;
   }

   public void addPanel(T var1) {
      ElementBase var2 = var1;
      List.add(var2);
   }

   public PanelHandlerBase(boolean var1) {
      boolean var2 = var1;
      PanelHandlerBase var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>(var2);
      var3.panels = new ArrayList<>();
   }

   @Override
   public IFontRenderer getFontRenderer() {
      RusherHackAPI.fonts();
      return Fonts.getClickGuiFontRenderer();
   }

   @Override
   public void moveElementToTop(T var1) {
      ElementBase var2 = var1;
      List.remove(var2);
      List.add(var2);
   }
}
