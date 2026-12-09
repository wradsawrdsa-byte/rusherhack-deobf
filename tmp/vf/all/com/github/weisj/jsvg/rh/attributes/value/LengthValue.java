package com.github.weisj.jsvg.rh.attributes.value;

import com.github.weisj.jsvg.rh.animation.value.AnimatedLength;
import com.github.weisj.jsvg.rh.renderer.MeasureContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LengthValue {
   @Nullable
   static LengthValue derive(@Nullable LengthValue current, @Nullable LengthValue other) {
      if (other == null) {
         return current;
      } else if (current == null) {
         return other;
      } else {
         return (LengthValue)(other instanceof AnimatedLength ? ((AnimatedLength)other).derive(current) : other);
      }
   }

   boolean isConstantlyZero();

   boolean isConstantlyNonNegative();

   float resolve(@NotNull MeasureContext var1);
}
