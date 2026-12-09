package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2248;
import org.rusherhack.core.event.type.Event;

public final class EventImpl extends Event {
   private final class_2248 Rusherhack$53;
   private float TextHudElementImpl16;

   public void Ǐ(float var1) {
      float var9 = var1;
      EventImpl var10 = this;
      float var8 = var9;
      var10.TextHudElementImpl16 = var8;
   }

   public class_2248 ҭ() {
      return this.Rusherhack$53;
   }

   public EventImpl(class_2248 var1, float var2) {
      float var10 = var2;
      EventImpl var11 = this;
      super();
      var11.Rusherhack$53 = var1;
      float var9 = var10;
      var11.TextHudElementImpl16 = var9;
   }

   public float A() {
      return this.TextHudElementImpl16;
   }
}
