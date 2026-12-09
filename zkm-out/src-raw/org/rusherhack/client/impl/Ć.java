package org.rusherhack.client.impl;

import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;

public final class ć implements ILog {
   private final ʫ í;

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

   public ć(ʫ var1) {
      ʫ var2 = var1;
      ć var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.í = var2;
   }

   @Override
   public void info(String var1) {
      String var9 = var1;
      String var8 = var9;
      INotificationManager.send(NotificationType.INFO, var8);
   }
}
