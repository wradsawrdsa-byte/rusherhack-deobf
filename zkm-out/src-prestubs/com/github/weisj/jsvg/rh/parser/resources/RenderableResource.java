package com.github.weisj.jsvg.rh.parser.resources;

import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.output.Output;
import com.github.weisj.jsvg.rh.view.FloatSize;
import java.awt.geom.AffineTransform;
import org.jetbrains.annotations.NotNull;

public interface RenderableResource {
   @NotNull
   FloatSize intrinsicSize(@NotNull RenderContext var1);

   void render(@NotNull Output var1, @NotNull RenderContext var2, @NotNull AffineTransform var3);
}
