package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.core.interfaces.INamed;

public record ē() implements INamed {
   public final Font Ȣ;
   private final Path ŏ;

   public ē(Font var1, Path var2) {
      Path var3 = var2;
      ē var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.Ȣ = var1;
      var4.ŏ = var3;
   }

   @Override
   public String getName() {
      return Font.getFontName();
   }

   public Path ī() {
      return this.ŏ;
   }

   public Font Ĺ() {
      return this.Ȣ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return ObjectMethods.bootstrap<"equals",ē,"Ȣ;ŏ",ē::Ȣ,ē::ŏ>(var1, var2);
   }
}
