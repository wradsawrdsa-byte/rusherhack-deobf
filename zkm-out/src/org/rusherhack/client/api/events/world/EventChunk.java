package org.rusherhack.client.api.events.world;

import net.minecraft.world.level.ChunkPos;
import org.rusherhack.core.event.type.Event;

public abstract class EventChunk extends Event {
   private final ChunkPos member_03A6;

   public ChunkPos getChunkPos() {
      return this.member_03A6;
   }

   public EventChunk(ChunkPos var1) {
      ChunkPos var2 = var1;
      EventChunk var3 = this;
      super();
      var3.member_03A6 = var2;
   }
}
