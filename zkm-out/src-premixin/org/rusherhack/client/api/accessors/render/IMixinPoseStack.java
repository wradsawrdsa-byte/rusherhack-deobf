package org.rusherhack.client.api.accessors.render;

import java.util.List;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.PoseStack.class_4665;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PoseStack.class)
public interface IMixinPoseStack {
   @Accessor("poses")
   List<class_4665> getPoseStack();

   @Accessor("poses")
   @Mutable
   void setPoseStack(List<class_4665> var1);
}
