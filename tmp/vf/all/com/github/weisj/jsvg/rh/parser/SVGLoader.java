package com.github.weisj.jsvg.rh.parser;

import com.github.weisj.jsvg.rh.SVGDocument;
import com.github.weisj.jsvg.rh.logging.Logger;
import com.github.weisj.jsvg.rh.logging.impl.LogFactory;
import com.github.weisj.jsvg.rh.parser.impl.StaxSVGLoader;
import com.github.weisj.jsvg.rh.parser.impl.StreamUtil;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.local.LocalAccess;

public final class SVGLoader {
   static final Logger LOGGER = LogFactory.createLogger(SVGLoader.class);
   private final StaxSVGLoader loader = new StaxSVGLoader();

   @Nullable
   public SVGDocument load(@NotNull URL xmlBase) {
      return this.load(xmlBase, LoaderContext.createDefault());
   }

   @Nullable
   public SVGDocument load(@NotNull URL xmlBase, @NotNull LoaderContext loaderContext) {
      try {
         URI uri = xmlBase.toURI();
         return this.load(LocalAccess.openStream(xmlBase), uri, loaderContext);
      } catch (IOException | URISyntaxException var4) {
         LOGGER.log(Logger.Level.WARNING, String.format("Could not read %s", xmlBase), var4);
         return null;
      }
   }

   @Nullable
   public SVGDocument load(@NotNull InputStream inputStream, @Nullable URI xmlBase, @NotNull LoaderContext loaderContext) {
      try {
         InputStream is = StreamUtil.createDocumentInputStream(inputStream);

         SVGDocument var5;
         try {
            var5 = this.load(this.loader.createXMLInput(is), xmlBase, loaderContext);
         } catch (Throwable var8) {
            if (is != null) {
               try {
                  is.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (is != null) {
            is.close();
         }

         return var5;
      } catch (IOException var9) {
         LOGGER.log(Logger.Level.WARNING, "Could not wrap input stream", var9);
         return null;
      }
   }

   @Nullable
   public SVGDocument load(@NotNull XMLInput xmlInput, @Nullable URI xmlBase, @NotNull LoaderContext loaderContext) {
      try {
         return this.loader.load(xmlInput, xmlBase, loaderContext);
      } catch (Exception var5) {
         LOGGER.log(Logger.Level.WARNING, "Could not load SVG", var5);
         return null;
      }
   }
}
