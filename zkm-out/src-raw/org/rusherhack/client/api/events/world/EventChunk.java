package org.rusherhack.client.api.events.world;

import net.minecraft.class_1923;
import org.rusherhack.core.event.type.Event;

public abstract class EventChunk extends Event {
   private final class_1923 Φ;

   public class_1923 getChunkPos() {
      return this.Φ;
   }

   public EventChunk(class_1923 var1) {
      class_1923 var2 = var1;
      EventChunk var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.Φ = var2;
   }
}
