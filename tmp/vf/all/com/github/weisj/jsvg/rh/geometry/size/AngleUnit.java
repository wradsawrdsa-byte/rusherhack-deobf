package com.github.weisj.jsvg.rh.geometry.size;

import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public enum AngleUnit {
   Deg,
   Grad,
   Rad,
   Turn,
   Raw("");

   private static final AngleUnit[] units = values();
   private static final double GRADIANS_TO_RADIANS = 0.015707962916848627;
   @NotNull
   private final String suffix;

   public static AngleUnit[] units() {
      return units;
   }

   private AngleUnit(@NotNull String suffix) {
      this.suffix = suffix;
   }

   private AngleUnit() {
      this.suffix = this.name().toLowerCase(Locale.ENGLISH);
   }

   @NotNull
   public String suffix() {
      return this.suffix;
   }

   public float toRadians(float value) {
      switch (this) {
         case Deg:
         case Raw:
            return (float)Math.toRadians((double)value);
         case Grad:
            return (float)((double)value * 0.015707962916848627);
         case Rad:
            return value;
         case Turn:
            return (float)((double)value * Math.PI * 2.0);
         default:
            throw new IllegalArgumentException("Unknown angle unit " + this);
      }
   }
}
