package org.rusherhack.client.api.events.player;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class EventMove$Mount extends EventMove {
   private final Entity Rusherhack$156;

   public EventMove$Mount(Entity var1, Vec3 var2) {
      Vec3 var3 = var2;
      EventMove$Mount var4 = this;
      this(var3);
      var4.Rusherhack$156 = var1;
   }

   public Entity getEntity() {
      return this.Rusherhack$156;
   }
}
