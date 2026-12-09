/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_492
 *  net.minecraft.class_492$class_493
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package org.rusherhack.client.api.accessors.gui;

import net.minecraft.class_492;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_492.class})
public interface IMixinMerchantScreen {
    @Accessor(value="shopItem")
    public int getShopItem();

    @Accessor(value="shopItem")
    public void setShopItem(int var1);

    @Accessor(value="tradeOfferButtons")
    public class_492.class_493[] getTradeOfferButtons();

    @Accessor(value="scrollOff")
    public int getScrollOff();
}

