package com.github.weisj.jsvg.rh.attributes;

import com.github.weisj.jsvg.rh.parser.impl.AttributeParser;
import com.github.weisj.jsvg.rh.parser.impl.SeparatorMode;
import com.github.weisj.jsvg.rh.view.FloatSize;
import com.github.weisj.jsvg.rh.view.ViewBox;
import java.awt.geom.AffineTransform;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PreserveAspectRatio {
   @NotNull
   public final PreserveAspectRatio.Align align;
   @NotNull
   public final PreserveAspectRatio.MeetOrSlice meetOrSlice;

   private PreserveAspectRatio(@NotNull PreserveAspectRatio.Align align, @NotNull PreserveAspectRatio.MeetOrSlice meetOrSlice) {
      this.align = align;
      this.meetOrSlice = meetOrSlice;
   }

   @NotNull
   public static PreserveAspectRatio none() {
      return new PreserveAspectRatio(PreserveAspectRatio.Align.None, PreserveAspectRatio.MeetOrSlice.Meet);
   }

   @NotNull
   public static PreserveAspectRatio forDisplay() {
      return new PreserveAspectRatio(PreserveAspectRatio.Align.xMidYMid, PreserveAspectRatio.MeetOrSlice.Meet);
   }

   @NotNull
   public static PreserveAspectRatio parse(@Nullable String preserveAspectRation, @NotNull AttributeParser parser) {
      return parse(preserveAspectRation, null, parser);
   }

   @NotNull
   public static PreserveAspectRatio parse(@Nullable String preserveAspectRation, @Nullable PreserveAspectRatio fallback, @NotNull AttributeParser parser) {
      PreserveAspectRatio.Align align = PreserveAspectRatio.Align.xMidYMid;
      PreserveAspectRatio.MeetOrSlice meetOrSlice = PreserveAspectRatio.MeetOrSlice.Meet;
      if (preserveAspectRation == null) {
         return fallback != null ? fallback : new PreserveAspectRatio(align, meetOrSlice);
      } else {
         String[] components = parser.parseStringList(preserveAspectRation, SeparatorMode.COMMA_AND_WHITESPACE);
         if (components.length >= 1 && components.length <= 2) {
            align = parser.parseEnum(components[0], align);
            if (components.length > 1) {
               meetOrSlice = parser.parseEnum(components[1], meetOrSlice);
            }

            return new PreserveAspectRatio(align, meetOrSlice);
         } else {
            throw new IllegalArgumentException("Too many arguments specified: " + preserveAspectRation);
         }
      }
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (!(o instanceof PreserveAspectRatio)) {
         return false;
      } else {
         PreserveAspectRatio that = (PreserveAspectRatio)o;
         return this.align == that.align && this.meetOrSlice == that.meetOrSlice;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.align, this.meetOrSlice);
   }

   @NotNull
   public AffineTransform computeViewportTransform(@NotNull FloatSize size, @NotNull ViewBox viewBox) {
      AffineTransform viewTransform = new AffineTransform();
      if (this.align == PreserveAspectRatio.Align.None) {
         viewTransform.scale((double)(size.width / viewBox.width), (double)(size.height / viewBox.height));
      } else {
         double xScale = (double)(size.width / viewBox.width);
         double yScale = (double)(size.height / viewBox.height);
         switch (this.meetOrSlice) {
            case Meet:
               xScale = yScale = Math.min(xScale, yScale);
               break;
            case Slice:
               xScale = yScale = Math.max(xScale, yScale);
               break;
            default:
               throw new IllegalStateException();
         }

         viewTransform.translate(
            this.align.xAlign.align((double)size.width, (double)viewBox.width * xScale),
            this.align.yAlign.align((double)size.height, (double)viewBox.height * yScale)
         );
         viewTransform.scale(xScale, yScale);
      }

      viewTransform.translate((double)(-viewBox.x), (double)(-viewBox.y));
      return viewTransform;
   }

   @Override
   public String toString() {
      return "PreserveAspectRatio{align=" + this.align + ", meetOrSlice=" + this.meetOrSlice + '}';
   }

   public static enum Align {
      None(PreserveAspectRatio.AlignType.Min, PreserveAspectRatio.AlignType.Min),
      xMinYMin(PreserveAspectRatio.AlignType.Min, PreserveAspectRatio.AlignType.Min),
      xMidYMin(PreserveAspectRatio.AlignType.Mid, PreserveAspectRatio.AlignType.Min),
      xMaxYMin(PreserveAspectRatio.AlignType.Max, PreserveAspectRatio.AlignType.Min),
      xMinYMid(PreserveAspectRatio.AlignType.Min, PreserveAspectRatio.AlignType.Mid),
      xMidYMid(PreserveAspectRatio.AlignType.Mid, PreserveAspectRatio.AlignType.Mid),
      xMaxYMid(PreserveAspectRatio.AlignType.Max, PreserveAspectRatio.AlignType.Mid),
      xMinYMax(PreserveAspectRatio.AlignType.Min, PreserveAspectRatio.AlignType.Max),
      xMidYMax(PreserveAspectRatio.AlignType.Mid, PreserveAspectRatio.AlignType.Max),
      xMaxYMax(PreserveAspectRatio.AlignType.Max, PreserveAspectRatio.AlignType.Max);

      @NotNull
      private final PreserveAspectRatio.AlignType xAlign;
      @NotNull
      private final PreserveAspectRatio.AlignType yAlign;

      private Align(@NotNull PreserveAspectRatio.AlignType xAlign, @NotNull PreserveAspectRatio.AlignType yAlign) {
         this.xAlign = xAlign;
         this.yAlign = yAlign;
      }

      @Override
      public String toString() {
         return this.name() + "{" + this.xAlign + ", " + this.yAlign + "}";
      }
   }

   private static enum AlignType {
      Min {
         @Override
         double align(double size1, double size2) {
            return 0.0;
         }
      },
      Mid {
         @Override
         double align(double size1, double size2) {
            return (size1 - size2) / 2.0;
         }
      },
      Max {
         @Override
         double align(double size1, double size2) {
            return size1 - size2;
         }
      };

      private AlignType() {
      }

      abstract double align(double var1, double var3);
   }

   public static enum MeetOrSlice {
      Meet,
      Slice;
   }
}
