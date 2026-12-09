package org.rusherhack.core.notification.type;

import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public abstract class LivingNotification extends Notification implements ITickable {
   private boolean BlockListSetting$4;
   private final Timer Rusherhack$17;
   private final long RusherhackImpl56;

   public void kill() {
      int var7 = 2 ^ 3;
      this.BlockListSetting$4 = (var7 != 0);
   }

   public boolean shouldKillSelf() {
      String var3 = Notification.friendCommand();
      if (!Timer.passed(this.RusherhackImpl56) && !this.BlockListSetting$4) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10003 = true;
         return true;
      }
   }

   public long getLifeSpan() {
      return this.RusherhackImpl56;
   }

   public Timer getTimer() {
      return this.Rusherhack$17;
   }

   public LivingNotification(String var1, NotificationType var2) {
      NotificationType var11 = var2;
      LivingNotification var12 = this;
      Notification.friendCommand();
      int var10005 = 3 >> 2;
      this(var1, var11);
      boolean var10007 = true;
      int var10 = var10005;
      var12.BlockListSetting$4 = (var10 != 0);
      var12.Rusherhack$17 = new Timer();
      var11.RusherhackImpl56 = NotificationType.getLifeSpan();
   }

   public LivingNotification(String var1, NotificationType var2, int var3) {
      NotificationType var12 = var2;
      LivingNotification var13 = this;
      Notification.friendCommand();
      int var10005 = 3 >> 2;
      this(var1, var12, var3);
      boolean var10007 = true;
      int var11 = var10005;
      var13.BlockListSetting$4 = (var11 != 0);
      var13.Rusherhack$17 = new Timer();
      var12.RusherhackImpl56 = NotificationType.getLifeSpan();
      LivingNotification var6 = var13;
      if (var6 == null) {
         Setting.Ǭ(true);
      }
   }
}
