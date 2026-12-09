package org.rusherhack.client.api.system;

import net.minecraft.class_1297;

public interface Entities {
   boolean isProjectileEntity(class_1297 var1);

   boolean isHostileMob(class_1297 var1);

   boolean isPassiveMob(class_1297 var1);

   boolean isVehicleEntity(class_1297 var1);

   boolean isNeutralMob(class_1297 var1);
}
