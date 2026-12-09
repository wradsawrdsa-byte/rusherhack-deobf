package org.rusherhack.client.api.events.client.internal;

import net.minecraft.network.chat.Component;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;

public final class EventNotification extends EventCancellable {
   private final boolean member_04DB;
   private final NotificationType C_01D4;
   private final Component member_00D1;
   private final boolean member_0544;
   private static String[] TextHudElementImpl17;

   public EventNotification(NotificationType var1, Component var2, boolean var3, boolean var4) {
      boolean var8 = var4;
      EventNotification var9 = this;
      member_01E7();
      super();
      var9.C_01D4 = var1;
      var9.member_00D1 = var2;
      var9.member_0544 = var3;
      var9.member_04DB = var8;
   }

   public NotificationType getType() {
      return this.C_01D4;
   }

   public Component getText() {
      return this.member_00D1;
   }

   public boolean isChat() {
      return this.member_0544;
   }

   public boolean isHud() {
      return this.member_04DB;
   }

   public static void member_01A7(String[] var0) {
      TextHudElementImpl17 = var0;
   }

   public static String[] member_01E7() {
      return TextHudElementImpl17;
   }

   static {
      if (member_01E7() != null) {
         member_01A7(new String[1]);
      }
   }
}
