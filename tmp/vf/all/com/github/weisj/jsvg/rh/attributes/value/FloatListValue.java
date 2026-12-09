package com.github.weisj.jsvg.rh.attributes.value;

import com.github.weisj.jsvg.rh.renderer.MeasureContext;
import org.jetbrains.annotations.NotNull;

public interface FloatListValue {
   @NotNull
   float[] get(@NotNull MeasureContext var1);
}
