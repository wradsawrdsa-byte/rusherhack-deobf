package com.github.weisj.jsvg.rh.parser.resources;

import com.github.weisj.jsvg.rh.renderer.PlatformSupport;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public interface ResourceSupplier<T> {
   @NotNull
   Optional<T> get(@NotNull PlatformSupport var1);
}
