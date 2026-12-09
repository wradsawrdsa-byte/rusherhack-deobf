package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;

public final class ų extends Ñ {
   public ų(ҁ var1) {
      ҁ var2 = var1;
      ų var3 = this;
      var3.Û = var2;
      var3./* $VF: Unable to resugar constructor */<init>(var2, Ȭ.STEAL, var2.ϫ, var2.Ȉ, var2.ǆ, var2.ζ);
   }

   @Override
   public void ӊ(class_1703 var1) {
      int var4 = ͼ.Ӆ();
      class_1703 var13 = var1;
      ų var14 = this;
      if (!ContainerUtils.isContainerEmpty(var13) && !InventoryUtils.isInventoryFull()) {
         class_1703 var12 = var13;
         ų var11 = var14;
         BiFunction var10 = (var2, var3) -> var11.lambda$tick$0(var12, (Integer)var2, (class_1799)var3);
         ContainerUtils.loopContainer(var13, var10);
      } else {
         Ȭ var9 = Ȭ.OFF;
         var14.Û.ͷ = var9;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
