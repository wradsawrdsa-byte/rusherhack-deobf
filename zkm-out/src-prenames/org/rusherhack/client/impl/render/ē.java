package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.core.interfaces.INamed;

public final class ē implements INamed {
   public final Font Ȣ;
   private final Path ŏ;

   public ē(Font var1, Path var2) {
      Path var3 = var2;
      ē var4 = this;
      super();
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
      return var2 == this || (var2 instanceof ē && java.util.Objects.equals(this.Ȣ, ((ē)var2).Ȣ) && java.util.Objects.equals(this.ŏ, ((ē)var2).ŏ));
   }
}
