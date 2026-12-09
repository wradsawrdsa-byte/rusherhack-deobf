package org.rusherhack.client.impl.events.game;

import net.minecraft.world.entity.LivingEntity;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;

public class EventImpl5 extends Event {
   public float field_039B;
   public final LivingEntity R;

   public float Rusherhack$134() {
      return this.field_039B;
   }

   public EventImpl5(LivingEntity var1, float var2) {
      float var11 = var2;
      EventImpl5 var12 = this;
      EventImpl10.member_01B3();
      super();
      var12.R = var1;
      float var10 = var11;
      var12.field_039B = var10;
   }

   public LivingEntity Rusherhack$9() {
      return this.R;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.PRE;
   }
}
