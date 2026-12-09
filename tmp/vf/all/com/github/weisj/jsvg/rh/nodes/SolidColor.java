package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.geometry.size.Percentage;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.paint.SimplePaintSVGPaint;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.util.ColorUtil;
import java.awt.Color;
import java.awt.Paint;
import org.jetbrains.annotations.NotNull;

@ElementCategories({Category.Gradient})
@PermittedContent(
   categories = {Category.Animation, Category.Descriptive}
)
public final class SolidColor extends AbstractSVGNode implements SimplePaintSVGPaint {
   public static final String TAG = "solidcolor";
   private Color color;

   @NotNull
   @Override
   public String tagName() {
      return "solidcolor";
   }

   @NotNull
   @Override
   public Paint paint() {
      return this.color;
   }

   @Override
   public void build(@NotNull AttributeNode attributeNode) {
      super.build(attributeNode);
      Color c = attributeNode.getColor("solid-color");
      float opacity = attributeNode.getPercentage("solid-opacity", new Percentage((float)c.getAlpha() / 255.0F)).value();
      this.color = ColorUtil.withAlpha(c, opacity);
   }
}
