package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.nodes.ClipPath;
import com.github.weisj.jsvg.rh.nodes.Mask;
import org.jetbrains.annotations.Nullable;

public interface HasClip {
   @Nullable
   ClipPath clipPath();

   @Nullable
   Mask mask();
}
