package org.rusherhack.client.api.accessors.render;

import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_4587.class_4665;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_4587.class})
public interface IMixinPoseStack {
   @Accessor("poses")
   List<class_4665> getPoseStack();

   @Accessor("poses")
   @Mutable
   void setPoseStack(List<class_4665> var1);
}
