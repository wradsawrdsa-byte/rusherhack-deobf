package org.rusherhack.client.api.plugin;

import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;

public abstract class Plugin implements IPlugin {
   public final ILogger logger;
   private static int m;

   @Override
   public ILogger getLogger() {
      return this.logger;
   }

   public Plugin() {
      Module_A8B988();
      super();
      this.getClass().logger = RusherHackAPI.createLogger(Class.getSimpleName());
      Plugin var3 = this;
      if (var3 != false) {
         Setting.Ǭ(false);
      }
   }

   public static void Ӟ(int var0) {
      m = var0;
   }

   public static int ResizeableWindow$2() {
      return m;
   }

   public static int Module_A8B988() {
      int var0 = ResizeableWindow$2();
      return var0 == 0 ? 3 : 0;
   }

   static {
      if (Module_A8B988() != 0) {
         Ӟ(13);
      }
   }
}
