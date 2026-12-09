package org.rusherhack.client.api;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class RusherHackAPI {
   private static IRusherHack İ = null;
   public static final boolean PLUGINS_ENABLED = String.equals(Pair.$("<[=L"));
   private static Setting[] RusherhackImpl19;
   private static final Map d = new HashMap(13);

   static {
      Module_AF9E7C((Setting[])null);
      String var10000 = Pair.$(":\\;A-[ H+BfL&H*E-y$\\/@&Z");
      String var15 = PlayerMessage.$("'\t-\u001b$");
      System.getProperty(var10000, var15);
   }

   public static IWaypointManager getWaypointManager() {
      return IRusherHack.getWaypointManager();
   }

   public static Colors colors() {
      return IRusherHack.colors();
   }

   public static IRenderer3D getRenderer3D() {
      return IRusherHack.getRenderer3D();
   }

   public static IThemeManager getThemeManager() {
      return IRusherHack.getThemeManager();
   }

   public static IBindManager getBindManager() {
      return IRusherHack.getBindManager();
   }

   public static IRusherHackRegistry getRegistry() {
      return IRusherHack.getRegistry();
   }

   public static Path getPath() {
      return IRusherHack.getPath();
   }

   @Deprecated
   public static void sendNotification(NotificationType var0, String var1, String var2) {
      String var12 = var2;
      NotificationType var13 = var0;
      s();
      getNotificationManager();
      String var10 = var12;
      String var11 = var1;
      INotificationManager.send(var13, var11, var10);
   }

   public static IRelationManager getRelationManager() {
      return IRusherHack.getRelationManager();
   }

   public static IFieldRegistry getFieldRegistry() {
      return IRusherHack.getFieldRegistry();
   }

   public static IWindowManager getWindowManager() {
      return IRusherHack.getWindowManager();
   }

   public static Language getLanguage() {
      return IRusherHack.getLanguage();
   }

   public static IRotationManager getRotationManager() {
      return IRusherHack.getRotationManager();
   }

   public static IChunkProcessor getChunkProcessor() {
      return IRusherHack.getChunkProcessor();
   }

   public static IServerState getServerState() {
      return IRusherHack.getServerState();
   }

   @Deprecated
   public static void sendNotification(NotificationType var0, String var1) {
      String var11 = var1;
      NotificationType var12 = var0;
      s();
      INotificationManager var10001 = getNotificationManager();
      String var9 = var11;
      String var10 = "";
      INotificationManager.send(var12, var10, var9);
      INotificationManager var4 = var10001;
      if (var4 != null) {
         Setting.Ǭ(true);
      }
   }

   public static Fonts fonts() {
      return IRusherHack.fonts();
   }

   public static Entities entities() {
      return IRusherHack.entities();
   }

   public static IConfigManager getConfigManager() {
      return IRusherHack.getConfigManager();
   }

   public static IRenderer2D getRenderer2D() {
      return IRusherHack.getRenderer2D();
   }

   public static void schedule(Runnable var0) {
      class_310.method_63588(var0);
   }

   public static String getVersion() {
      return IRusherHack.getVersion();
   }

   public static Path getConfigPath() {
      getPath();
      return Path.resolve(PlayerMessage.$("\u000b.\u0006'\u0001&"));
   }

   public static IFeatureManager<IModule> getModuleManager() {
      return IRusherHack.getModuleManager();
   }

   public static IEventBus getEventBus() {
      return IRusherHack.getEventBus();
   }

   public static ICommandManager getCommandManager() {
      return IRusherHack.getCommandManager();
   }

   public static ILogger createLogger(String var0) {
      return IRusherHack.createLogger(var0);
   }

   public static INotificationManager getNotificationManager() {
      return IRusherHack.getNotificationManager();
   }

   public static IHudManager getHudManager() {
      return IRusherHack.getHudManager();
   }

   public static IInteractions interactions() {
      return IRusherHack.interactions();
   }

   public static void Module_AF9E7C(Setting[] var0) {
      RusherhackImpl19 = var0;
   }

   public static Setting[] s() {
      return RusherhackImpl19;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
