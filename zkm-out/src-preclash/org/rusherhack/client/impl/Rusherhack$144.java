package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;

public final class Rusherhack$144 extends member_00D1 {
   public Rusherhack$144(Module_8EDE0D var1) {
      Module_8EDE0D var2 = var1;
      Rusherhack$144 var3 = this;
      var3.member_00DB = var2;
      this(var2, EventCancellableImpl10.STEAL, var2.RusherhackImpl21, var2.member_0208, var2.Module_C30314, var2.C_03B6);
   }

   @Override
   public void member_04CA(AbstractContainerMenu var1) {
      int var4 = RusherhackImpl33.member_04C5();
      AbstractContainerMenu var13 = var1;
      Rusherhack$144 var14 = this;
      if (!ContainerUtils.isContainerEmpty(var13) && !InventoryUtils.isInventoryFull()) {
         AbstractContainerMenu var12 = var13;
         Rusherhack$144 var11 = var14;
         BiFunction var10 = (var2, var3) -> var11.lambda$tick$0(var12, (Integer)var2, (ItemStack)var3);
         ContainerUtils.loopContainer(var13, var10);
      } else {
         EventCancellableImpl10 var9 = EventCancellableImpl10.OFF;
         var14.member_00DB.CommandImpl14 = var9;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
