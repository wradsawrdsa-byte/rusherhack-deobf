package com.github.weisj.jsvg.rh.nodes.animation;

import com.github.weisj.jsvg.rh.nodes.MetaSVGNode;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import org.jetbrains.annotations.NotNull;

@ElementCategories({Category.Animation})
@PermittedContent(
   categories = {Category.Descriptive}
)
public final class C_0AF063 extends MetaSVGNode {
   public static final String TAG = "set";

   @NotNull
   @Override
   public String tagName() {
      return "set";
   }
}
