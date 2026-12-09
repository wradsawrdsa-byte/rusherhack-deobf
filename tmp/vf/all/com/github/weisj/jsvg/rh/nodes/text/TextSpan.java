package com.github.weisj.jsvg.rh.nodes.text;

import com.github.weisj.jsvg.rh.nodes.Anchor;
import com.github.weisj.jsvg.rh.nodes.SVGNode;
import com.github.weisj.jsvg.rh.nodes.animation.Animate;
import com.github.weisj.jsvg.rh.nodes.animation.AnimateTransform;
import com.github.weisj.jsvg.rh.nodes.animation.C_0AF063;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.parser.TextContent;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.output.Output;
import com.github.weisj.jsvg.rh.renderer.output.TextOutput;
import com.github.weisj.jsvg.rh.util.AttributeUtil;
import java.awt.Shape;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Float;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ElementCategories({Category.TextContent, Category.TextContentChild})
@PermittedContent(
   categories = {Category.Descriptive},
   anyOf = {Anchor.class, TextSpan.class, Animate.class, AnimateTransform.class, C_0AF063.class},
   charData = true
)
public final class TextSpan extends LinearTextContainer<TextSegment> implements TextSegment.RenderableSegment {
   public static final String TAG = "tspan";
   @NotNull
   private final LinearTextLayoutGroup layoutGroup = new LinearTextLayoutGroup(this, this.children);

   @NotNull
   @Override
   public String tagName() {
      return "tspan";
   }

   @Override
   protected void doAdd(@NotNull SVGNode node) {
      this.children.add((TextSegment)node);
   }

   @Override
   public void addContent(@NotNull TextContent.Segment content) {
      if (!content.isConstant() || !content.text().isEmpty()) {
         if (!this.children.isEmpty() || !content.isConstant() || !AttributeUtil.isBlank(content.text())) {
            this.children.add(new StringTextSegment(this, this.layoutGroup, this.children.size(), content));
         }
      }
   }

   @Override
   protected boolean acceptChild(@Nullable String id, @NotNull SVGNode node) {
      return node instanceof TextSegment;
   }

   @Override
   public void prepareSegmentForRendering(@NotNull GlyphCursor cursor, @NotNull RenderContext context, @NotNull TextOutput textOutput) {
      this.layoutGroup.asSegment().prepareSegmentForRendering(cursor, context, textOutput);
   }

   @Override
   public void renderSegmentWithoutLayout(@NotNull GlyphCursor cursor, @NotNull RenderContext context, @NotNull Output output) {
      this.layoutGroup.asSegment().renderSegmentWithoutLayout(cursor, context, output);
   }

   @NotNull
   @Override
   public TextMetrics computeTextMetrics(@NotNull RenderContext context, @NotNull TextSegment.RenderableSegment.UseTextLengthForCalculation flag) {
      return this.layoutGroup.asSegment().computeTextMetrics(context, flag);
   }

   @Override
   public void appendTextShape(@NotNull GlyphCursor cursor, @NotNull MutableGlyphRun glyphRun, @NotNull RenderContext context) {
      this.layoutGroup.asSegment().appendTextShape(cursor, glyphRun, context);
   }

   @NotNull
   @Override
   Shape glyphShape(@NotNull RenderContext context) {
      Path2D shape = new Float();
      this.layoutGroup.appendGlyphShape(null, context, shape);
      return shape;
   }

   @Override
   public boolean isSegmentVisible(@NotNull RenderContext currentContext) {
      return this.layoutGroup.asSegment().isSegmentVisible(currentContext);
   }
}
