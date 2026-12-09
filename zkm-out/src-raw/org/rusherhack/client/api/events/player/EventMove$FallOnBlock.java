package org.rusherhack.client.api.events.player;

import net.minecraft.class_2248;
import net.minecraft.class_243;

public final class EventMove$FallOnBlock extends EventMove {
   private final class_2248 Δ;

   public class_2248 getBlock() {
      return this.Δ;
   }

   public EventMove$FallOnBlock(class_2248 var1, class_243 var2) {
      class_243 var3 = var2;
      EventMove$FallOnBlock var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var3);
      var4.Δ = var1;
   }
}
