package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.attributes.MaskType;
import com.github.weisj.jsvg.rh.attributes.UnitType;
import com.github.weisj.jsvg.rh.geometry.util.GeometryUtil;
import com.github.weisj.jsvg.rh.nodes.container.ContainerNode;
import com.github.weisj.jsvg.rh.nodes.prototype.HasShape;
import com.github.weisj.jsvg.rh.nodes.prototype.ShapedContainer;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.Category;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.ElementCategories;
import com.github.weisj.jsvg.rh.nodes.prototype.spec.PermittedContent;
import com.github.weisj.jsvg.rh.nodes.text.Text;
import com.github.weisj.jsvg.rh.paint.impl.MaskedPaint;
import com.github.weisj.jsvg.rh.parser.PaintParser;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.renderer.RenderContext;
import com.github.weisj.jsvg.rh.renderer.impl.ElementBounds;
import com.github.weisj.jsvg.rh.renderer.output.Output;
import com.github.weisj.jsvg.rh.util.BlittableImage;
import com.github.weisj.jsvg.rh.util.CachedSurfaceSupplier;
import com.github.weisj.jsvg.rh.util.ImageUtil;
import com.github.weisj.jsvg.rh.util.ShapeUtil;
import java.awt.Color;
import java.awt.Paint;
import java.awt.Shape;
import java.awt.geom.Area;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import org.jetbrains.annotations.NotNull;

@ElementCategories({})
@PermittedContent(categories = {Category.Animation, Category.Descriptive, Category.Shape}, anyOf = {Use.class, Text.class})
public final class ClipPath extends ContainerNode implements ShapedContainer<SVGNode> {
   private static final boolean DEBUG = false;
   public static final String TAG = "clippath";
   private final CachedSurfaceSupplier surfaceSupplier = new CachedSurfaceSupplier(ImageUtil::createLuminosityBuffer);
   private boolean isValid;
   private UnitType clipPathUnits;

   @NotNull
   @Override
   public String tagName() {
      return "clippath";
   }

   public boolean isValid() {
      return this.isValid;
   }

   @Override
   public void build(@NotNull AttributeNode attributeNode) {
      super.build(attributeNode);
      this.isValid = this.checkIsValid();
      this.clipPathUnits = attributeNode.getEnum("clipPathUnits", UnitType.UserSpaceOnUse);
   }

   private boolean checkIsValid() {
      for (SVGNode child : this.children()) {
         if (child instanceof Use) {
            SVGNode referenced = ((Use)child).referencedNode();
            if (referenced != null && !this.isAcceptableType(referenced)) {
               return false;
            }
         }
      }

      return true;
   }

   @NotNull
   public Shape clipShape(@NotNull RenderContext context, @NotNull ElementBounds elementBounds, boolean useSoftClip) {
      Shape shape = ShapedContainer.super.elementShape(context, HasShape.Box.BoundingBox);
      if (!useSoftClip && this.clipPathUnits == UnitType.ObjectBoundingBox) {
         shape = ShapeUtil.transformShape(shape, this.clipPathUnits.viewTransform(elementBounds.boundingBox()));
      }

      Area areaShape = new Area(shape);
      return areaShape.isRectangular() ? areaShape.getBounds2D() : areaShape;
   }

   @NotNull
   public Paint createPaintForSoftClipping(
      @NotNull Output output, @NotNull RenderContext context, @NotNull ElementBounds elementBounds, @NotNull Shape clipShape
   ) {
      Rectangle2D transformedClipBounds = GeometryUtil.containingBoundsAfterTransform(
         this.clipPathUnits.viewTransform(elementBounds.boundingBox()), clipShape.getBounds2D()
      );
      boolean useCache = this.surfaceSupplier.useCache(output, context);
      BlittableImage blitImage = BlittableImage.create(
         this.surfaceSupplier.surfaceSupplier(useCache),
         context,
         output.clipBounds(),
         transformedClipBounds.createIntersection(elementBounds.geometryBox()),
         elementBounds.boundingBox(),
         this.clipPathUnits
      );
      if (blitImage == null) {
         return PaintParser.DEFAULT_COLOR;
      }

      blitImage.clearBackground(Color.BLACK);
      Shape var9 = clipShape;
      blitImage.render(output, g -> {
         g.setColor(Color.WHITE);
         g.fill(var9);
      });
      Point2D offset = GeometryUtil.getLocation(blitImage.imageBoundsInDeviceSpace());
      return new MaskedPaint(
         PaintParser.DEFAULT_COLOR, blitImage.image().getRaster(), offset, this.surfaceSupplier.resourceCleaner(output, useCache), MaskType.Luminance
      );
   }

   public void applyClip(@NotNull Output output, @NotNull RenderContext context, @NotNull ElementBounds elementBounds) {
      if (output.isSoftClippingEnabled()) {
         Rectangle2D bounds = elementBounds.geometryBox();
         if (!bounds.isEmpty()) {
            Output var8 = output;
            ElementBounds var7 = elementBounds;
            RenderContext var6 = context;
            ClipPath var5 = this;
            output.setPaint(() -> {
               Shape childClipShapex = this.clipShape(var6, var7, true);
               return this.createPaintForSoftClipping(var8, var6, var7, childClipShapex);
            });
         }
      } else {
         Shape childClipShape = this.clipShape(context, elementBounds, false);
         output.applyClip(childClipShape);
      }
   }
}
