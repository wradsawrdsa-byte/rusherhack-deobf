package com.github.weisj.jsvg.rh.nodes;

import com.github.weisj.jsvg.rh.animation.value.AnimatedFloatList;
import com.github.weisj.jsvg.rh.animation.value.AnimatedPath;
import com.github.weisj.jsvg.rh.attributes.Animatable;
import com.github.weisj.jsvg.rh.attributes.Inherited;
import com.github.weisj.jsvg.rh.attributes.value.ConstantFloatList;
import com.github.weisj.jsvg.rh.attributes.value.ConstantValue;
import com.github.weisj.jsvg.rh.attributes.value.FloatListValue;
import com.github.weisj.jsvg.rh.geometry.AWTSVGShape;
import com.github.weisj.jsvg.rh.geometry.FillRuleAwareAWTSVGShape;
import com.github.weisj.jsvg.rh.geometry.SVGShape;
import com.github.weisj.jsvg.rh.parser.impl.AttributeNode;
import com.github.weisj.jsvg.rh.util.PathUtil;
import java.awt.Rectangle;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractPolyShape extends ShapeNode {
   @NotNull
   @Override
   protected final SVGShape buildShape(@NotNull AttributeNode attributeNode) {
      FloatListValue points = attributeNode.getFloatList("points", Inherited.NO, Animatable.YES);
      if (points instanceof AnimatedFloatList) {
         return new FillRuleAwareAWTSVGShape(new AnimatedPath((AnimatedFloatList)points, this.doClose()));
      } else {
         float[] pointsArray = ((ConstantFloatList)points).value();
         return (SVGShape)(pointsArray.length > 0
            ? new FillRuleAwareAWTSVGShape(new ConstantValue<>(PathUtil.setPolyLine(null, pointsArray, this.doClose())))
            : new AWTSVGShape<>(new Rectangle()));
      }
   }

   protected abstract boolean doClose();
}
