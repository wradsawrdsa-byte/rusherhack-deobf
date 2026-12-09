package org.rusherhack.client.impl.events.game;

import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.core.event.type.Event;

public final class EventImpl7 extends Event {
   private final ServerAddress member_0160;
   private final ServerData CommandImpl;
   private static boolean field_050B;

   public ServerData member_024E() {
      return this.CommandImpl;
   }

   public EventImpl7(ServerAddress var1, ServerData var2) {
      ServerData var6 = var2;
      EventImpl7 var7 = this;
      member_0219();
      super();
      var7.member_0160 = var1;
      var7.CommandImpl = var6;
   }

   public ServerAddress member_0225() {
      return this.member_0160;
   }

   public static void C_01F9(boolean var0) {
      field_050B = var0;
   }

   public static boolean member_0219() {
      return field_050B;
   }

   public static boolean EventCancellableImpl2() {
      boolean var0 = member_0219();
      return !var0;
   }

   static {
      if (EventCancellableImpl2()) {
         C_01F9(true);
      }
   }
}
