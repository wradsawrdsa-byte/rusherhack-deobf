package com.github.weisj.jsvg.rh.attributes.filter;

import com.github.weisj.jsvg.rh.attributes.HasMatchName;
import org.jetbrains.annotations.NotNull;

public enum BlendMode implements HasMatchName {
   Normal,
   Multiply,
   Screen,
   Overlay,
   Darken,
   Lighten,
   ColorDodge("color-dodge"),
   ColorBurn("color-burn"),
   HardLight("hard-light"),
   SoftLight("soft-light"),
   Difference,
   Exclusion,
   Hue,
   Saturation,
   Color,
   Luminosity;

   @NotNull
   private final String matchName;

   private BlendMode(@NotNull String matchName) {
      this.matchName = matchName;
   }

   private BlendMode() {
      this.matchName = this.name();
   }

   @NotNull
   @Override
   public String matchName() {
      return this.matchName;
   }
}
