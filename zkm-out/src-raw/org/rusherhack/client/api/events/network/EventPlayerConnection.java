package org.rusherhack.client.api.events.network;

import java.util.UUID;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.type.Event;

public final class EventPlayerConnection extends Event {
   private final String Г;
   private final EventPlayerConnection$Action Ɔ;
   private final UUID Ţ;
   @Nullable
   private final class_640 ҁ;

   public EventPlayerConnection$Action getAction() {
      return this.Ɔ;
   }

   public UUID getUUID() {
      return this.Ţ;
   }

   public EventPlayerConnection(EventPlayerConnection$Action var1, UUID var2, String var3, @Nullable class_640 var4) {
      class_640 var8 = var4;
      EventPlayerConnection var9 = this;
      EventPacket.î();
      var9./* $VF: Unable to resugar constructor */<init>();
      var9.Ɔ = var1;
      var9.Ţ = var2;
      var9.Г = var3;
      var9.ҁ = var8;
   }

   public String getName() {
      return this.Г;
   }

   @Nullable
   public class_640 getPlayerInfo() {
      return this.ҁ;
   }
}
