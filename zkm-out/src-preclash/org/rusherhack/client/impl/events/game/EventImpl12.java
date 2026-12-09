package org.rusherhack.client.impl.events.game;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public final class EventImpl12 extends Event {
   private final ItemStack member_0420;
   private final LivingEntity member_016E;

   @Override
   public Stage getPreferredStage() {
      return Stage.ON;
   }

   public LivingEntity member_03E9() {
      return this.member_016E;
   }

   public ItemStack L() {
      return this.member_0420;
   }

   public EventImpl12(LivingEntity var1, ItemStack var2) {
      ItemStack var6 = var2;
      EventImpl12 var7 = this;
      EventImpl10.member_01B3();
      super();
      var7.member_016E = var1;
      var7.member_0420 = var6;
   }
}
