package com.github.weisj.jsvg.rh.animation.interpolation;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface FloatListInterpolator {
   @NotNull
   float[] interpolate(@NotNull float[] var1, @NotNull float[] var2, @Nullable float[] var3, float var4, @Nullable float[] var5);
}
