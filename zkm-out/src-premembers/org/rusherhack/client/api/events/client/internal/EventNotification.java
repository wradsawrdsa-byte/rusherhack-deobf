package org.rusherhack.client.api.events.client.internal;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;

public final class EventNotification extends EventCancellable {
   private final boolean C_04DB;
   private final NotificationType C_01D4;
   private final class_2561 C_00D1;
   private final boolean C_0544;
   private static String[] TextHudElementImpl17;

   public EventNotification(NotificationType var1, class_2561 var2, boolean var3, boolean var4) {
      boolean var8 = var4;
      EventNotification var9 = this;
      C_01E7();
      super();
      var9.C_01D4 = var1;
      var9.C_00D1 = var2;
      var9.C_0544 = var3;
      var9.C_04DB = var8;
   }

   public NotificationType getType() {
      return this.C_01D4;
   }

   public class_2561 getText() {
      return this.C_00D1;
   }

   public boolean isChat() {
      return this.C_0544;
   }

   public boolean isHud() {
      return this.C_04DB;
   }

   public static void C_01A7(String[] var0) {
      TextHudElementImpl17 = var0;
   }

   public static String[] C_01E7() {
      return TextHudElementImpl17;
   }

   static {
      if (C_01E7() != null) {
         C_01A7(new String[1]);
      }
   }
}
