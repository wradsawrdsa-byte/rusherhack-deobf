package org.rusherhack.client.api.events.world;

import net.minecraft.class_1923;
import org.rusherhack.core.event.type.Event;

public abstract class EventChunk extends Event {
   private final class_1923 C_03A6;

   public class_1923 getChunkPos() {
      return this.C_03A6;
   }

   public EventChunk(class_1923 var1) {
      class_1923 var2 = var1;
      EventChunk var3 = this;
      super();
      var3.C_03A6 = var2;
   }
}
