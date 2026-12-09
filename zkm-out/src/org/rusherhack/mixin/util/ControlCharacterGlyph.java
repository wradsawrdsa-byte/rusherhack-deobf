package org.rusherhack.mixin.util;

import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.network.chat.Style;
import com.mojang.blaze3d.font.GlyphInfo;
import net.minecraft.client.gui.font.TextRenderable.class_12238;

public final class ControlCharacterGlyph implements BakedGlyph {
   private final GlyphInfo member_0169;
   public static final ControlCharacterGlyph INSTANCE = new ControlCharacterGlyph(9.0F);

   @Override
   public class_12238 createGlyph(float var1, float var2, int var3, int var4, Style var5, float var6, float var7) {
      Style var8 = var5;
      MixinImpl.member_0544();
      float var9 = GlyphInfo.getAdvance(Style.isBold());
      return new MixinImpl(var1, var2, var9, var8);
   }

   @Override
   public GlyphInfo info() {
      return this.member_0169;
   }

   private ControlCharacterGlyph(float var1) {
      float var2 = var1;
      ControlCharacterGlyph var3 = this;
      super();
      var3.member_0169 = GlyphInfo.simple(var2);
   }
}
