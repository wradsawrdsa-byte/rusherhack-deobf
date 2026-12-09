package org.rusherhack.client.impl.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.client.gui.GlyphSource;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.client.gui.font.glyphs.EffectGlyph;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.Font.class_11602;

public final class Render$26 implements class_11602 {
   private final FontSet field_0398;

   public FontSet member_053A() {
      return this.field_0398;
   }

   @Override
   public EffectGlyph effect() {
      return FontSet.whiteGlyph();
   }

   @Override
   public GlyphSource glyphs(FontDescription var1) {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      return FontSet.source((var10001 != 0));
   }

   public Render$26(FontSet var1) {
      FontSet var2 = var1;
      Render$26 var3 = this;
      super();
      var3.field_0398 = var2;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$26 && java.util.Objects.equals(this.field_0398, ((Render$26)var2).field_0398));
   }
}
