package com.github.weisj.jsvg.rh.attributes.transform;

import com.github.weisj.jsvg.rh.attributes.HasMatchName;
import org.jetbrains.annotations.NotNull;

public enum TransformBox implements HasMatchName {
   FillBox("fill-box"),
   StrokeBox("stroke-box"),
   ViewBox("view-box");

   @NotNull
   private final String matchName;

   private TransformBox(@NotNull String matchName) {
      this.matchName = matchName;
   }

   @NotNull
   @Override
   public String matchName() {
      return this.matchName;
   }
}
