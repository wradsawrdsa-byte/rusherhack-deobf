package org.rusherhack.client.api.accessors.entity;

import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_746.class})
public interface IMixinLocalPlayer {
   @Accessor("xLast")
   double getLastX();

   @Accessor("yLast")
   double getLastY();

   @Accessor("zLast")
   double getLastZ();

   @Accessor("lastOnGround")
   boolean wasLastOnGround();

   @Accessor("jumpRidingScale")
   void setJumpRidingScale(float var1);

   @Accessor("usingItemHand")
   class_1268 getUsingItemHand();

   @Accessor("lastSentInput")
   void setLastSentInput(class_10185 var1);

   @Invoker("sendPosition")
   void invokeSendPosition();

   @Invoker("canStartSprinting")
   boolean invokeCanStartSprinting();

   @Invoker("modifyInput")
   class_241 rh_invokeModifyInput(class_241 var1);
}
