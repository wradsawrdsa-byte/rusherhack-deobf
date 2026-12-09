package org.rusherhack.client.api.events.world;

import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import org.rusherhack.core.event.stage.Stage;

public final class EventChunk$Load extends EventChunk {
   private final LevelChunk r;

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public LevelChunk getChunk() {
      return this.r;
   }

   public EventChunk$Load(ChunkPos var1, LevelChunk var2) {
      LevelChunk var6 = var2;
      EventChunk$Load var7 = this;
      EventEntity.member_0416();
      this(var1);
      var7.r = var6;
   }

   @Override
   public Stage getPreferredStage() {
      return Stage.POST;
   }
}
