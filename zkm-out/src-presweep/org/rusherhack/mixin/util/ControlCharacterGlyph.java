package org.rusherhack.mixin.util;

import net.minecraft.class_11768;
import net.minecraft.class_2583;
import net.minecraft.class_379;
import net.minecraft.class_11767.class_12238;

public final class ControlCharacterGlyph implements class_11768 {
   private final class_379 ũ;
   public static final ControlCharacterGlyph INSTANCE = new ControlCharacterGlyph(9.0F);

   @Override
   public class_12238 method_73399(float var1, float var2, int var3, int var4, class_2583 var5, float var6, float var7) {
      class_2583 var8 = var5;
      MixinImpl.Մ();
      float var9 = class_379.method_16798(class_2583.method_10984());
      return new MixinImpl(var1, var2, var9, var8);
   }

   @Override
   public class_379 method_73398() {
      return this.ũ;
   }

   private ControlCharacterGlyph(float var1) {
      float var2 = var1;
      ControlCharacterGlyph var3 = this;
      super();
      var3.ũ = class_379.method_73329(var2);
   }
}
