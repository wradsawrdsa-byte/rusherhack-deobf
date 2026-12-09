package org.rusherhack.client.api.accessors.packet;

import net.minecraft.class_1268;
import net.minecraft.class_2885;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_2885.class})
public interface IMixinServerboundUseItemOnPacket {
   @Accessor("blockHit")
   @Mutable
   void setBlockHit(class_3965 var1);

   @Accessor("hand")
   @Mutable
   void setHand(class_1268 var1);
}
