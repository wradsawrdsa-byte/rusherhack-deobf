package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;

public final class Rusherhack$144 extends Ñ {
   public Rusherhack$144(Module_8EDE0D var1) {
      Module_8EDE0D var2 = var1;
      Rusherhack$144 var3 = this;
      var3.Û = var2;
      this(var2, EventCancellableImpl10.STEAL, var2.RusherhackImpl21, var2.Ȉ, var2.Module_C30314, var2.C_03B6);
   }

   @Override
   public void ӊ(class_1703 var1) {
      int var4 = RusherhackImpl33.Ӆ();
      class_1703 var13 = var1;
      Rusherhack$144 var14 = this;
      if (!ContainerUtils.isContainerEmpty(var13) && !InventoryUtils.isInventoryFull()) {
         class_1703 var12 = var13;
         Rusherhack$144 var11 = var14;
         BiFunction var10 = (var2, var3) -> var11.lambda$tick$0(var12, (Integer)var2, (class_1799)var3);
         ContainerUtils.loopContainer(var13, var10);
      } else {
         EventCancellableImpl10 var9 = EventCancellableImpl10.OFF;
         var14.Û.CommandImpl14 = var9;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
