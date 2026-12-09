package org.rusherhack.client.api.accessors.world;

import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_5577;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_1937.class})
public interface IMixinLevel {
   @Accessor("rainLevel")
   float getRainLevel();

   @Accessor("thunderLevel")
   float getThunderLevel();

   @Invoker("getEntities")
   class_5577<class_1297> getEntities();
}
