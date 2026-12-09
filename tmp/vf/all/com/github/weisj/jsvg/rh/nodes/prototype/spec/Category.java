package com.github.weisj.jsvg.rh.nodes.prototype.spec;

import com.github.weisj.jsvg.rh.nodes.SVGNode;
import org.jetbrains.annotations.NotNull;

public enum Category {
   Animation(false),
   BasicShape,
   Container,
   Descriptive(false),
   FilterPrimitive,
   TransferFunctionElement,
   Gradient,
   Graphic,
   GraphicsReferencing,
   Shape,
   Structural,
   TextContent,
   TextContentChild,
   None;

   private final boolean effectivelyAllowed;

   private Category() {
      this(true);
   }

   private Category(boolean effectivelyAllowed) {
      this.effectivelyAllowed = effectivelyAllowed;
   }

   public boolean isEffectivelyAllowed() {
      return this.effectivelyAllowed;
   }

   @NotNull
   public static Category[] categoriesOf(@NotNull SVGNode node) {
      Class<? extends SVGNode> nodeType = (Class<? extends SVGNode>)node.getClass();
      ElementCategories categories = nodeType.getAnnotation(ElementCategories.class);
      if (categories == null) {
         throw new IllegalStateException("Element <" + node.tagName() + "> doesn't specify element category information");
      } else {
         return categories.value();
      }
   }

   public static boolean hasCategory(@NotNull SVGNode node, @NotNull Category category) {
      Category[] categories = categoriesOf(node);

      for (Category c : categories) {
         if (c == category) {
            return true;
         }
      }

      return false;
   }
}
