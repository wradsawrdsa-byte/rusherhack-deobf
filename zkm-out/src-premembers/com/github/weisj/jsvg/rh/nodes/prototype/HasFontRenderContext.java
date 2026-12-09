package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.renderer.impl.context.FontRenderContext;
import org.jetbrains.annotations.NotNull;

public interface HasFontRenderContext {
   @NotNull
   FontRenderContext fontRenderContext();
}
