package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2248;
import org.rusherhack.core.event.type.Event;

public final class EventImpl11 extends Event {
   private float ծ;
   private final class_2248 П;

   public EventImpl11(class_2248 var1, float var2) {
      float var10 = var2;
      EventImpl11 var11 = this;
      super();
      var11.П = var1;
      float var9 = var10;
      var11.ծ = var9;
   }

   public void C_0121(float var1) {
      float var9 = var1;
      EventImpl11 var10 = this;
      float var8 = var9;
      var10.ծ = var8;
   }

   public class_2248 Module_B413A4() {
      return this.П;
   }

   public float ResizeableWindowImpl7() {
      return this.ծ;
   }
}
