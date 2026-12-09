package org.rusherhack.client.api.accessors.render;

import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphics.ScissorStack;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(GuiGraphics.class)
public interface IMixinGuiGraphics {
   @Accessor("scissorStack")
   class_8214 getScissorStack();

   @Accessor("guiRenderState")
   GuiRenderState getGuiRenderState();

   @Accessor("guiRenderState")
   @Mutable
   void setGuiRenderState(GuiRenderState var1);

   @Accessor("pose")
   @Mutable
   void setPose(Matrix3x2fStack var1);
}
