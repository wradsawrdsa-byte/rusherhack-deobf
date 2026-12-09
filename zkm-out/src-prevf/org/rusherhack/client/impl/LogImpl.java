package org.rusherhack.client.impl;

import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;

public final class LogImpl implements ILog {
   private final NotificationManagerImpl C_00ED;

   @Override
   public void debug(String var1) {
      String var9 = var1;
      String var8 = var9;
      INotificationManager.send(NotificationType.DEBUG, var8);
   }

   @Override
   public void warn(String var1) {
      String var9 = var1;
      String var8 = var9;
      INotificationManager.send(NotificationType.WARNING, var8);
   }

   @Override
   public void error(String var1) {
      String var9 = var1;
      String var8 = var9;
      INotificationManager.send(NotificationType.ERROR, var8);
   }

   public LogImpl(NotificationManagerImpl var1) {
      NotificationManagerImpl var2 = var1;
      LogImpl var3 = this;
      super();
      var3.C_00ED = var2;
   }

   @Override
   public void info(String var1) {
      String var9 = var1;
      String var8 = var9;
      INotificationManager.send(NotificationType.INFO, var8);
   }
}
