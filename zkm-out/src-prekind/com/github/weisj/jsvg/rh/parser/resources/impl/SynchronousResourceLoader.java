package com.github.weisj.jsvg.rh.parser.resources.impl;

import com.github.weisj.jsvg.rh.parser.DomDocument;
import com.github.weisj.jsvg.rh.parser.resources.RenderableResource;
import com.github.weisj.jsvg.rh.parser.resources.ResourceLoader;
import com.github.weisj.jsvg.rh.parser.resources.ResourceSupplier;
import com.github.weisj.jsvg.rh.util.ResourceUtil;
import java.io.IOException;
import java.net.URI;
import org.jetbrains.annotations.NotNull;

public final class SynchronousResourceLoader implements ResourceLoader {
   @NotNull
   @Override
   public ResourceSupplier<RenderableResource> loadImage(@NotNull DomDocument document, @NotNull URI uri) throws IOException {
      return new ValueResourceSupplier<>(ResourceUtil.loadImage(document, uri));
   }
}
