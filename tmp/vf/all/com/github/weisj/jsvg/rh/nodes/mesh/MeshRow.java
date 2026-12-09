package com.github.weisj.jsvg.rh.nodes.mesh;

import com.github.weisj.jsvg.rh.nodes.Style;
import com.github.weisj.jsvg.rh.nodes.container.ContainerNode;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import org.jetbrains.annotations.NotNull;

@ElementCategories({})
@PermittedContent(
   categories = {Category.Descriptive},
   anyOf = {MeshPatch.class, Style.class}
)
public final class MeshRow extends ContainerNode {
   public static final String TAG = "meshrow";

   @NotNull
   @Override
   public String tagName() {
      return "meshrow";
   }
}
