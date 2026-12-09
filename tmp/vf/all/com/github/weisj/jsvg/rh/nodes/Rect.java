package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.attributes.Animatable;
import com.github.weisj.jsvg.rh.attributes.Inherited;
import com.github.weisj.jsvg.rh.attributes.value.LengthValue;
import com.github.weisj.jsvg.rh.attributes.value.PercentageDimension;
import com.github.weisj.jsvg.rh.geometry.SVGRectangle;
import com.github.weisj.jsvg.rh.geometry.SVGRoundRectangle;
import com.github.weisj.jsvg.rh.geometry.SVGShape;
import com.github.weisj.jsvg.rh.geometry.size.Length;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.util.AttributeUtil;
import org.jetbrains.annotations.NotNull;

@ElementCategories({Category.BasicShape, Category.Graphic, Category.Shape})
@PermittedContent(
   categories = {Category.Animation, Category.Descriptive}
)
public final class Rect extends ShapeNode {
   public static final String TAG = "rect";

   @NotNull
   @Override
   public String tagName() {
      return "rect";
   }

   @NotNull
   @Override
   protected SVGShape buildShape(@NotNull AttributeNode node) {
      LengthValue x = node.getLength("x", PercentageDimension.WIDTH, Length.ZERO, Inherited.NO, Animatable.YES);
      LengthValue y = node.getLength("y", PercentageDimension.HEIGHT, Length.ZERO, Inherited.NO, Animatable.YES);
      LengthValue width = node.getLength("width", PercentageDimension.WIDTH, Length.ZERO, Inherited.NO, Animatable.YES);
      LengthValue height = node.getLength("height", PercentageDimension.HEIGHT, Length.ZERO, Inherited.NO, Animatable.YES);
      AttributeUtil.AxisPair radius = AttributeUtil.parseAxisPair(node, "rx", "ry", Length.ZERO, Inherited.NO, v -> !v.isConstantlyNonNegative() ? null : v);
      LengthValue rx = radius.xAxis();
      LengthValue ry = radius.yAxis();
      boolean isNonRounded = rx.isConstantlyZero() && ry.isConstantlyZero();
      return (SVGShape)(isNonRounded ? new SVGRectangle(x, y, width, height) : new SVGRoundRectangle(x, y, width, height, rx, ry));
   }
}
