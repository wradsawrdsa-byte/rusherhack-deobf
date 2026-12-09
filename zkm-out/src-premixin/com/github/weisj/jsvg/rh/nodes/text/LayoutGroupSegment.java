package com.github.weisj.jsvg.rh.nodes.text;

import com.github.weisj.jsvg.rh.attributes.font.SVGFont;
import com.github.weisj.jsvg.rh.geometry.size.Length;
import com.github.weisj.jsvg.rh.nodes.prototype.Renderable;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.impl.NodeRenderer;
import com.github.weisj.jsvg.rh.renderer.impl.context.RenderContextAccessor;
import com.github.weisj.jsvg.rh.renderer.output.Output;
import com.github.weisj.jsvg.rh.renderer.output.TextOutput;
import java.util.List;
import java.util.function.BiConsumer;
import org.jetbrains.annotations.NotNull;

class LayoutGroupSegment<E, T extends TextContainer<E> & CursorContext> implements TextSegment.RenderableSegment {
   @NotNull
   private final T parent;
   @NotNull
   private final TextLayoutGroup group;

   LayoutGroupSegment(@NotNull T parent, @NotNull TextLayoutGroup group) {
      this.parent = parent;
      this.group = group;
   }

   @Override
   public boolean isSegmentVisible(@NotNull RenderContext currentContext) {
      return this.parent.isVisible(currentContext);
   }

   @Override
   public void prepareSegmentForRendering(@NotNull GlyphCursor cursor, @NotNull RenderContext context, @NotNull TextOutput textOutput) {
      SVGFont font = RenderContextAccessor.instance().font(context);
      GlyphCursor localCursor = this.parent.createLocalCursor(false, cursor);
      localCursor.setAdvancement(this.localGlyphAdvancement(context, cursor));
      List var10000 = this.group.segments();
      TextOutput var8 = textOutput;
      SVGFont var7 = font;
      GlyphCursor var6 = localCursor;
      BiConsumer var10002 = (seg, ctx) -> GlyphRenderer.prepareGlyphRun(seg, var6, var7, ctx, var8);
      TextOutput var10 = textOutput;
      GlyphCursor var9 = localCursor;
      forEachSegment(var10000, context, var10002, (seg, ctx) -> seg.prepareSegmentForRendering(var9, ctx, var10));
      this.parent.cleanUpLocalCursor(cursor, localCursor);
   }

   @NotNull
   private GlyphAdvancement localGlyphAdvancement(@NotNull RenderContext context, @NotNull GlyphCursor cursor) {
      Length length = this.group.fixedLength();
      return length != null
         ? new GlyphAdvancement(
            this.computeTextMetrics(context, TextSegment.RenderableSegment.UseTextLengthForCalculation.NO),
            length.resolve(context.measureContext()),
            this.parent.lengthAdjust
         )
         : cursor.advancement();
   }

   @Override
   public void renderSegmentWithoutLayout(@NotNull GlyphCursor cursor, @NotNull RenderContext context, @NotNull Output output) {
      List var10000 = this.group.segments();
      RenderContext var6 = context;
      Output var5 = output;
      LayoutGroupSegment var4 = this;
      BiConsumer var10002 = (seg, ctx) -> {
         if (!(this.parent instanceof Renderable) || ((Renderable)this.parent).isVisible(ctx)) {
            GlyphRenderer.renderGlyphRun(var5, RenderContextAccessor.instance().paintOrder(var6), this.parent.vectorEffects(), seg);
         }
      };
      Output var8 = output;
      GlyphCursor var7 = cursor;
      forEachSegment(var10000, context, var10002, (seg, ctx) -> seg.renderSegmentWithoutLayout(var7, ctx, var8));
   }

   @NotNull
   @Override
   public TextMetrics computeTextMetrics(@NotNull RenderContext context, @NotNull TextSegment.RenderableSegment.UseTextLengthForCalculation flag) {
      return TextMetrics.computeTextMetrics(this.group, context, flag);
   }

   @Override
   public void appendTextShape(@NotNull GlyphCursor cursor, @NotNull MutableGlyphRun glyphRun, @NotNull RenderContext context) {
      SVGFont font = RenderContextAccessor.instance().font(context);
      GlyphCursor localCursor = this.parent.createLocalCursor(false, cursor);
      localCursor.setAdvancement(this.localGlyphAdvancement(context, cursor));
      List var10000 = this.group.segments();
      SVGFont var8 = font;
      GlyphCursor var7 = localCursor;
      MutableGlyphRun var6 = glyphRun;
      BiConsumer var10002 = (seg, ctx) -> var6.append(GlyphRenderer.layoutGlyphRun(seg, var7, var8, ctx, NullTextOutput.INSTANCE));
      MutableGlyphRun var10 = glyphRun;
      GlyphCursor var9 = localCursor;
      forEachSegment(var10000, context, var10002, (seg, ctx) -> seg.appendTextShape(var9, var10, ctx));
      this.parent.cleanUpLocalCursor(cursor, localCursor);
   }

   static void forEachSegment(
      @NotNull List<? extends TextSegment> segments,
      @NotNull RenderContext context,
      @NotNull BiConsumer<StringTextSegment, RenderContext> onStringTextSegment,
      @NotNull BiConsumer<TextSegment.RenderableSegment, RenderContext> onRenderableSegment
   ) {
      for (TextSegment segment : segments) {
         RenderContext currentContext = context;
         if (segment instanceof TextContainer) {
            currentContext = NodeRenderer.setupRenderContext(segment, context);
         }

         if (segment instanceof StringTextSegment) {
            onStringTextSegment.accept((StringTextSegment)segment, currentContext);
         } else {
            if (!(segment instanceof TextSegment.RenderableSegment)) {
               throw new IllegalStateException("Unexpected segment " + segment);
            }

            onRenderableSegment.accept((TextSegment.RenderableSegment)segment, currentContext);
         }
      }
   }
}
