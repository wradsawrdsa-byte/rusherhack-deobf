package org.rusherhack.client.api.events.client.internal;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;

public final class EventNotification extends EventCancellable {
   private final boolean ӛ;
   private final NotificationType ǔ;
   private final class_2561 Ñ;
   private final boolean Մ;
   private static String[] թ;

   public EventNotification(NotificationType var1, class_2561 var2, boolean var3, boolean var4) {
      boolean var8 = var4;
      EventNotification var9 = this;
      ǧ();
      super();
      var9.ǔ = var1;
      var9.Ñ = var2;
      var9.Մ = var3;
      var9.ӛ = var8;
   }

   public NotificationType getType() {
      return this.ǔ;
   }

   public class_2561 getText() {
      return this.Ñ;
   }

   public boolean isChat() {
      return this.Մ;
   }

   public boolean isHud() {
      return this.ӛ;
   }

   public static void Ƨ(String[] var0) {
      թ = var0;
   }

   public static String[] ǧ() {
      return թ;
   }

   static {
      if (ǧ() != null) {
         Ƨ(new String[1]);
      }
   }
}
