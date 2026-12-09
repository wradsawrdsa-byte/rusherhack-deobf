package org.rusherhack.client.api.accessors.world;

import java.util.Optional;
import net.minecraft.class_1799;
import net.minecraft.class_6880;
import net.minecraft.class_7430;
import net.minecraft.class_7444;
import net.minecraft.class_7225.class_7874;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_7430.class})
public interface IMixinInstrumentItem {
   @Invoker("getInstrument")
   Optional<? extends class_6880<class_7444>> invokeGetInstrument(class_1799 var1, class_7874 var2);
}
