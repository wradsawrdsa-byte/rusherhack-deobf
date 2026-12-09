package com.github.weisj.jsvg.rh.parser.css;

import com.github.weisj.jsvg.rh.parser.DomElement;
import org.jetbrains.annotations.NotNull;

public interface StyleSheet {
   void forEachMatchingRule(@NotNull DomElement var1, @NotNull StyleSheet.RuleConsumer var2);

   public interface RuleConsumer {
      void applyRule(@NotNull StyleProperty var1);
   }
}
