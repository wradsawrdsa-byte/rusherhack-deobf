package com.github.weisj.jsvg.rh.attributes.value;

import com.github.weisj.jsvg.rh.renderer.MeasureContext;
import org.jetbrains.annotations.NotNull;

public final class ConstantFloatList implements FloatListValue {
   @NotNull
   public static final FloatListValue EMPTY = new ConstantFloatList(new float[0]);
   @NotNull
   private final float[] value;

   public ConstantFloatList(@NotNull float[] value) {
      this.value = value;
   }

   @NotNull
   @Override
   public float[] get(@NotNull MeasureContext context) {
      return this.value;
   }

   public float[] value() {
      return this.value;
   }
}
