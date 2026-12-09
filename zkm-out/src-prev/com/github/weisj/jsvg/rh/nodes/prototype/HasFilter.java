package com.github.weisj.jsvg.rh.nodes.prototype;

import com.github.weisj.jsvg.rh.nodes.filter.Filter;
import org.jetbrains.annotations.Nullable;

public interface HasFilter {
   @Nullable
   Filter filter();
}
