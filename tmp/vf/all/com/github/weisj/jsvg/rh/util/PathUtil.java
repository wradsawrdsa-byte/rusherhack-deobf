package com.github.weisj.jsvg.rh.util;

import com.github.weisj.jsvg.rh.attributes.FillRule;
import com.github.weisj.jsvg.rh.attributes.value.ConstantValue;
import com.github.weisj.jsvg.rh.geometry.FillRuleAwareAWTSVGShape;
import com.github.weisj.jsvg.rh.geometry.SVGShape;
import com.github.weisj.jsvg.rh.geometry.path.BuildHistory;
import com.github.weisj.jsvg.rh.geometry.path.PathCommand;
import com.github.weisj.jsvg.rh.geometry.path.PathParser;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Float;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.local.LocalAccess;

public final class PathUtil {
   @Nullable
   private static final MethodHandle trimPathHandle = lookupTrimPathMethod();

   @Nullable
   private static MethodHandle lookupTrimPathMethod() {
      try {
         MethodType methodType = MethodType.methodType(void.class);
         return LocalAccess.findVirtual(MethodHandles.lookup(), Path2D.class, "trimToSize", methodType);
      } catch (IllegalAccessException | NoSuchMethodException var1) {
         return null;
      }
   }

   private PathUtil() {
   }

   @NotNull
   public static SVGShape parseFromPathData(@NotNull String data, FillRule fillRule) {
      PathCommand[] pathCommands = new PathParser(data).parsePathCommand();
      int nodeCount = 2;

      for (PathCommand pathCommand : pathCommands) {
         nodeCount += pathCommand.nodeCount() - 1;
      }

      Path2D path = new Float(fillRule.awtWindingRule, nodeCount);
      BuildHistory hist = new BuildHistory();

      for (PathCommand pathCommand : pathCommands) {
         pathCommand.appendPath(path, hist);
      }

      trimPathToSize(path);
      return new FillRuleAwareAWTSVGShape(new ConstantValue<>(path));
   }

   @NotNull
   public static Path2D setPolyLine(@Nullable Path2D path, @NotNull float[] points, boolean closed) {
      Path2D p;
      if (path == null) {
         p = new Float(0, points.length / 2);
      } else {
         p = path;
         path.reset();
      }

      p.moveTo((double)points[0], (double)points[1]);

      for (int i = 2; i < points.length - 1; i += 2) {
         p.lineTo((double)points[i], (double)points[i + 1]);
      }

      if (closed) {
         p.closePath();
      }

      return p;
   }

   public static void trimPathToSize(@NotNull Path2D path) {
      if (trimPathHandle != null) {
         try {
            trimPathHandle.invokeExact((Path2D)path);
         } catch (Throwable var2) {
            throw new RuntimeException(var2);
         }
      }
   }
}
