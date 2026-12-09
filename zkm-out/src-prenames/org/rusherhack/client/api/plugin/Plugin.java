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
      ӡ();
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

   public static int ȣ() {
      return m;
   }

   public static int ӡ() {
      int var0 = ȣ();
      return var0 == 0 ? 3 : 0;
   }

   static {
      if (ӡ() != 0) {
         Ӟ(13);
      }
   }
}
