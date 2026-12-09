package org.rusherhack.client.api.events.player;

import net.minecraft.class_2248;
import net.minecraft.class_243;

public final class EventMove$FallOnBlock extends EventMove {
   private final class_2248 member_0394;

   public class_2248 getBlock() {
      return this.member_0394;
   }

   public EventMove$FallOnBlock(class_2248 var1, class_243 var2) {
      class_243 var3 = var2;
      EventMove$FallOnBlock var4 = this;
      this(var3);
      var4.member_0394 = var1;
   }
}
