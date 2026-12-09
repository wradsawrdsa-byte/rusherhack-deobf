package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_492;
import net.minecraft.class_492.class_493;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_492.class})
public interface IMixinMerchantScreen {
   @Accessor("shopItem")
   int getShopItem();

   @Accessor("shopItem")
   void setShopItem(int var1);

   @Accessor("tradeOfferButtons")
   class_493[] getTradeOfferButtons();

   @Accessor("scrollOff")
   int getScrollOff();
}
