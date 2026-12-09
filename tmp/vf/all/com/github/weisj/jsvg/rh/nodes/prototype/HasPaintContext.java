package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.renderer.impl.context.PaintContext;
import org.jetbrains.annotations.NotNull;

public interface HasPaintContext {
   @NotNull
   Mutator<PaintContext> paintContext();
}
