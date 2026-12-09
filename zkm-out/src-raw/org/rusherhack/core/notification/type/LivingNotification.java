package org.rusherhack.core.notification.type;

import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public abstract class LivingNotification extends Notification implements ITickable {
   private boolean ſ;
   private final Timer ҕ;
   private final long ͻ;

   public void kill() {
      int var7 = 2 ^ 3;
      this.ſ = (var7 != 0);
   }

   public boolean shouldKillSelf() {
      String var3 = Notification.Ի();
      if (!Timer.passed(this.ͻ) && !this.ſ) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10003 = true;
         return true;
      }
   }

   public long getLifeSpan() {
      return this.ͻ;
   }

   public Timer getTimer() {
      return this.ҕ;
   }

   public LivingNotification(String var1, NotificationType var2) {
      NotificationType var11 = var2;
      LivingNotification var12 = this;
      Notification.Ի();
      int var10005 = 3 >> 2;
      var12./* $VF: Unable to resugar constructor */<init>(var1, var11);
      boolean var10007 = true;
      int var10 = var10005;
      var12.ſ = (var10 != 0);
      var12.ҕ = new Timer();
      var11.ͻ = NotificationType.getLifeSpan();
   }

   public LivingNotification(String var1, NotificationType var2, int var3) {
      NotificationType var12 = var2;
      LivingNotification var13 = this;
      Notification.Ի();
      int var10005 = 3 >> 2;
      var13./* $VF: Unable to resugar constructor */<init>(var1, var12, var3);
      boolean var10007 = true;
      int var11 = var10005;
      var13.ſ = (var11 != 0);
      var13.ҕ = new Timer();
      var12.ͻ = NotificationType.getLifeSpan();
      LivingNotification var6 = var13;
      if (var6 == null) {
         Setting.Ǭ(true);
      }
   }
}
