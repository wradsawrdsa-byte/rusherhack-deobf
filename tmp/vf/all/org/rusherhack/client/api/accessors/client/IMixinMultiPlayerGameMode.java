package org.rusherhack.client.api.accessors.client;

import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_636.class})
public interface IMixinMultiPlayerGameMode {
   @Accessor("connection")
   class_634 getConnection();

   @Accessor("destroyBlockPos")
   class_2338 getDestroyBlockPos();

   @Accessor("destroyProgress")
   float getDestroyProgress();

   @Accessor("destroyProgress")
   void setDestroyProgress(float var1);

   @Accessor("destroyDelay")
   int getDestroyDelay();

   @Accessor("destroyDelay")
   void setDestroyDelay(int var1);

   @Accessor("isDestroying")
   void setIsDestroying(boolean var1);

   @Invoker("startPrediction")
   void invokeStartPrediction(class_638 var1, class_7204 var2);

   @Invoker("ensureHasSentCarriedItem")
   void invokeEnsureHasSentCarriedItem();

   @Invoker("performUseItemOn")
   class_1269 invokePerformUseItemOn(class_746 var1, class_1268 var2, class_3965 var3);
}
