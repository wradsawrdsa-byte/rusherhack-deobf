package com.github.weisj.jsvg.rh.attributes;

import org.jetbrains.annotations.NotNull;

public enum ColorInterpolation implements HasMatchName {
   S_RGB("sRGB"),
   LinearRGB("linearRGB"),
   Auto("auto"),
   Inherit("inherit");

   @NotNull
   private final String matchName;

   private ColorInterpolation(@NotNull String matchName) {
      this.matchName = matchName;
   }

   @NotNull
   @Override
   public String matchName() {
      return this.matchName;
   }
}
