package com.github.weisj.jsvg.rh.attributes;

import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import org.jetbrains.annotations.NotNull;

public enum FillRule {
   Nonzero(1),
   EvenOdd(0),
   Inherit;

   public final int awtWindingRule;

   private FillRule(int awtWindingRule) {
      this.awtWindingRule = awtWindingRule;
   }

   @NotNull
   public static FillRule parse(@NotNull AttributeNode attributeNode) {
      return attributeNode.getEnum("fill-rule", Inherit);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Inherit = new FillRule(Nonzero.awtWindingRule);
   }
}
