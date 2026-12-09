package com.github.weisj.jsvg.rh.attributes.text;

import com.github.weisj.jsvg.rh.attributes.HasMatchName;
import org.jetbrains.annotations.NotNull;

public enum DominantBaseline implements HasMatchName {
   Auto,
   Ideographic,
   Alphabetic,
   Hanging,
   Mathematical,
   Central,
   Middle,
   TextAfterEdge("text-after-edge"),
   TextBottom("text-bottom"),
   TextBeforeEdge("text-before-edge"),
   TextTop("text-top");

   @NotNull
   private final String matchName;

   private DominantBaseline(@NotNull String matchName) {
      this.matchName = matchName;
   }

   private DominantBaseline() {
      this.matchName = this.name();
   }

   @NotNull
   @Override
   public String matchName() {
      return this.matchName;
   }
}
