package com.github.weisj.jsvg.rh.attributes.filter;

import org.jetbrains.annotations.NotNull;

public enum DefaultFilterChannel implements FilterChannelKey {
   SourceGraphic,
   SourceAlpha,
   BackgroundImage,
   BackgroundAlpha,
   FillPaint,
   StrokePaint,
   LastResult;

   @NotNull
   @Override
   public Object key() {
      return this == LastResult ? this : this.toString();
   }
}
