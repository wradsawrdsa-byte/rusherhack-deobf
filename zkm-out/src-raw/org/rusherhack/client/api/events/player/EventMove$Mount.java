package org.rusherhack.client.api.events.player;

import net.minecraft.class_1297;
import net.minecraft.class_243;

public final class EventMove$Mount extends EventMove {
   private final class_1297 ŉ;

   public EventMove$Mount(class_1297 var1, class_243 var2) {
      class_243 var3 = var2;
      EventMove$Mount var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var3);
      var4.ŉ = var1;
   }

   public class_1297 getEntity() {
      return this.ŉ;
   }
}
