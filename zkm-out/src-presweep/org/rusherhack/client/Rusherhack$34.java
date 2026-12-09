package org.rusherhack.client;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.system.IInteractions;

public final class Rusherhack$34 implements IInteractions {
   public static final Rusherhack$34 EventCancellableImpl5 = new Rusherhack$34();

   @Nullable
   @Override
   public class_3965 getBlockHitResult(class_2338 var1, boolean var2, boolean var3, double var4) {
      boolean var16 = var3;
      double var12 = var4;
      boolean var14 = var16;
      boolean var15 = var2;
      return GlobalsImpl7.ArgImpl11(var1, var15, var14, var12);
   }

   @Override
   public boolean useBlock(class_2338 var1, class_1268 var2, boolean var3, boolean var4) {
      boolean var14 = var4;
      boolean var11 = var14;
      boolean var12 = var3;
      class_1268 var13 = var2;
      return GlobalsImpl7.ɭ(var1, var13, var12, var11);
   }

   @Nullable
   @Override
   public class_3965 getBlockPlaceHitResult(class_2338 var1, boolean var2, boolean var3, double var4) {
      boolean var16 = var3;
      double var12 = var4;
      boolean var14 = var16;
      boolean var15 = var2;
      return GlobalsImpl7.Rusherhack$284(var1, var15, var14, var12);
   }

   private Rusherhack$34() {
   }

   @Override
   public boolean placeBlock(class_2338 var1, class_1268 var2, boolean var3) {
      boolean var13 = var3;
      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      boolean var10 = var13;
      int var11 = var10002;
      class_1268 var12 = var2;
      return GlobalsImpl7.Š(var1, var12, (var11 != 0), var10);
   }

   @Override
   public boolean useEntity(class_1297 var1, class_1268 var2) {
      class_1268 var10 = var2;
      class_1268 var9 = var10;
      return GlobalsImpl7.Rusherhack$12(var1, var9);
   }

   @Override
   public boolean useBlock(class_3965 var1, class_1268 var2, boolean var3) {
      boolean var12 = var3;
      boolean var10 = var12;
      class_1268 var11 = var2;
      return GlobalsImpl7.Rusherhack$53(var1, var11, var10);
   }
}
