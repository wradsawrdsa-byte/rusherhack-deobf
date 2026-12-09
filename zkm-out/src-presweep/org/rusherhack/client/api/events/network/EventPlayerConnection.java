package org.rusherhack.client.api.events.network;

import java.util.UUID;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.type.Event;

public final class EventPlayerConnection extends Event {
   private final String Render$24;
   private final EventPlayerConnection$Action EventCancellableImpl16;
   private final UUID GlobalsImpl9;
   @Nullable
   private final class_640 Module_8EDE0D;

   public EventPlayerConnection$Action getAction() {
      return this.EventCancellableImpl16;
   }

   public UUID getUUID() {
      return this.GlobalsImpl9;
   }

   public EventPlayerConnection(EventPlayerConnection$Action var1, UUID var2, String var3, @Nullable class_640 var4) {
      class_640 var8 = var4;
      EventPlayerConnection var9 = this;
      EventPacket.î();
      super();
      var9.EventCancellableImpl16 = var1;
      var9.GlobalsImpl9 = var2;
      var9.Render$24 = var3;
      var9.Module_8EDE0D = var8;
   }

   public String getName() {
      return this.Render$24;
   }

   @Nullable
   public class_640 getPlayerInfo() {
      return this.Module_8EDE0D;
   }
}
