package com.github.weisj.jsvg.rh.attributes.value;

import com.github.weisj.jsvg.rh.animation.value.AnimatedPercentage;
import com.github.weisj.jsvg.rh.renderer.MeasureContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface PercentageValue {
   @Nullable
   static PercentageValue derive(@Nullable PercentageValue current, @Nullable PercentageValue other) {
      if (other == null) {
         return current;
      } else if (current == null) {
         return other;
      } else {
         return (PercentageValue)(other instanceof AnimatedPercentage ? ((AnimatedPercentage)other).derive(current) : other);
      }
   }

   float get(@NotNull MeasureContext var1);

   @NotNull
   PercentageValue multiply(@NotNull PercentageValue var1);
}
