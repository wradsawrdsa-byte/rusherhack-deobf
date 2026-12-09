package org.rusherhack.client.api.system;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;

public interface IInteractions {
   boolean useBlock(class_2338 var1, class_1268 var2, boolean var3, boolean var4);

   @Nullable
   class_3965 getBlockHitResult(class_2338 var1, boolean var2, boolean var3, double var4);

   boolean useBlock(class_3965 var1, class_1268 var2, boolean var3);

   boolean placeBlock(class_2338 var1, class_1268 var2, boolean var3);

   boolean useEntity(class_1297 var1, class_1268 var2);

   @Nullable
   class_3965 getBlockPlaceHitResult(class_2338 var1, boolean var2, boolean var3, double var4);
}
