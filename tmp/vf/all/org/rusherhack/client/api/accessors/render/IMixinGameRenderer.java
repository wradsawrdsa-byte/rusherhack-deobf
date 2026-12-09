package org.rusherhack.client.api.accessors.render;

import net.minecraft.class_11228;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_757.class})
public interface IMixinGameRenderer {
   @Accessor("renderBlockOutline")
   void setRenderBlockOutline(boolean var1);

   @Accessor("fogRenderer")
   class_758 getFogRenderer();

   @Accessor("guiRenderer")
   class_11228 getGuiRenderer();

   @Invoker("bobView")
   void invokeBobView(class_4587 var1, float var2);

   @Invoker("getFov")
   float invokeGetFov(class_4184 var1, float var2, boolean var3);
}
