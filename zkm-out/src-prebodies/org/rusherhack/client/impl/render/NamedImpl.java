package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import org.rusherhack.core.interfaces.INamed;

public final class NamedImpl implements INamed {
   public final Font member_0222;
   private final Path field_014F;

   public NamedImpl(Font var1, Path var2) {
      Path var3 = var2;
      NamedImpl var4 = this;
      super();
      var4.member_0222 = var1;
      var4.field_014F = var3;
   }

   @Override
   public String getName() {
      return Font.getFontName();
   }

   public Path member_012B() {
      return this.field_014F;
   }

   public Font GlobalsImpl5() {
      return this.member_0222;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof NamedImpl && java.util.Objects.equals(this.member_0222, ((NamedImpl)var2).member_0222) && java.util.Objects.equals(this.field_014F, ((NamedImpl)var2).field_014F));
   }
}
