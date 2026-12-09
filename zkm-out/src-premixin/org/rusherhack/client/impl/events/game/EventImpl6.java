package org.rusherhack.client.impl.events.game;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import org.rusherhack.core.event.type.Event;

public final class EventImpl6 extends Event {
   private final List<Component> field_0418;
   private final ItemStack member_013B;

   public ItemStack member_0123() {
      return this.member_013B;
   }

   public List<Component> Rusherhack$134() {
      return this.field_0418;
   }

   public EventImpl6(ItemStack var1, List<Component> var2) {
      List var6 = var2;
      EventImpl6 var7 = this;
      EventCancellableImpl6.member_00CF();
      super();
      var7.member_013B = var1;
      var7.field_0418 = var6;
   }
}
