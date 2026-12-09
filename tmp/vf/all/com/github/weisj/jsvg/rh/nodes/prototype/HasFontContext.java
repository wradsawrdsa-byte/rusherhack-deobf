package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.attributes.font.MeasurableFontSpec;
import org.jetbrains.annotations.NotNull;

public interface HasFontContext {
   @NotNull
   Mutator<MeasurableFontSpec> fontSpec();
}
