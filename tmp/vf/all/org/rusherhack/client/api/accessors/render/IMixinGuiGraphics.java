package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_11246;
import net.minecraft.class_332;
import net.minecraft.class_332.class_8214;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_332.class})
public interface IMixinGuiGraphics {
   @Accessor("scissorStack")
   class_8214 getScissorStack();

   @Accessor("guiRenderState")
   class_11246 getGuiRenderState();

   @Accessor("guiRenderState")
   @Mutable
   void setGuiRenderState(class_11246 var1);

   @Accessor("pose")
   @Mutable
   void setPose(Matrix3x2fStack var1);
}
