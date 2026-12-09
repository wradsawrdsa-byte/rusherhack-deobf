package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_243;
import net.minecraft.class_2743;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2743.class})
public interface IMixinClientboundSetEntityMotionPacket {
   @Accessor("movement")
   class_243 getMotion();

   @Accessor("movement")
   @Mutable
   void setMotion(class_243 var1);
}
