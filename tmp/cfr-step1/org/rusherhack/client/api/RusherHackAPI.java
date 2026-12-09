/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 */
package org.rusherhack.client.api;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.IRusherHack;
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
    private static IRusherHack İ;
    public static final boolean PLUGINS_ENABLED;
    private static Setting[] ɠ;
    private static final Map d;

    static {
        d = new HashMap(13);
        RusherHackAPI.ù(null);
        String string = PlayerMessage.$("'\t-$");
        String string2 = System.getProperty(Pair.$(":\\;A-[ H+BfL&H*E-y$\\/@&Z"), string);
        PLUGINS_ENABLED = String.equals(Pair.$("<[=L"));
        İ = null;
    }

    public static IWaypointManager getWaypointManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getWaypointManager();
    }

    public static Colors colors() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.colors();
    }

    public static IRenderer3D getRenderer3D() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getRenderer3D();
    }

    public static IThemeManager getThemeManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getThemeManager();
    }

    public static IBindManager getBindManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getBindManager();
    }

    public static IRusherHackRegistry getRegistry() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getRegistry();
    }

    public static Path getPath() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getPath();
    }

    @Deprecated
    public static void sendNotification(NotificationType object, String string, String object2) {
        NotificationType notificationType = object;
        object = object2;
        object2 = notificationType;
        Setting[] settingArray = RusherHackAPI.s();
        INotificationManager iNotificationManager = RusherHackAPI.getNotificationManager();
        Object object3 = object;
        String string2 = string;
        INotificationManager.send((NotificationType)((Object)object2), string2, (String)object3);
        INotificationManager iNotificationManager2 = iNotificationManager;
    }

    public static IRelationManager getRelationManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getRelationManager();
    }

    public static IFieldRegistry getFieldRegistry() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getFieldRegistry();
    }

    public static IWindowManager getWindowManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getWindowManager();
    }

    public static Language getLanguage() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getLanguage();
    }

    public static IRotationManager getRotationManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getRotationManager();
    }

    public static IChunkProcessor getChunkProcessor() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getChunkProcessor();
    }

    public static IServerState getServerState() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getServerState();
    }

    @Deprecated
    public static void sendNotification(NotificationType object, String object2) {
        NotificationType notificationType = object;
        object = object2;
        object2 = notificationType;
        Setting[] settingArray = RusherHackAPI.s();
        INotificationManager iNotificationManager = RusherHackAPI.getNotificationManager();
        Object object3 = object;
        String string = "";
        INotificationManager.send((NotificationType)((Object)object2), string, (String)object3);
        INotificationManager iNotificationManager2 = iNotificationManager;
        if (iNotificationManager2 != null) {
            Setting.Ǭ(true);
        }
    }

    public static Fonts fonts() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.fonts();
    }

    public static Entities entities() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.entities();
    }

    public static IConfigManager getConfigManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getConfigManager();
    }

    public static IRenderer2D getRenderer2D() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getRenderer2D();
    }

    public static void schedule(Runnable runnable) {
        class_310 class_3102 = Globals.mc;
        class_310.method_63588((Runnable)runnable);
    }

    public static String getVersion() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getVersion();
    }

    public static Path getConfigPath() {
        Path path = RusherHackAPI.getPath();
        return Path.resolve(PlayerMessage.$(".'&"));
    }

    public static IFeatureManager<IModule> getModuleManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getModuleManager();
    }

    public static IEventBus getEventBus() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getEventBus();
    }

    public static ICommandManager getCommandManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getCommandManager();
    }

    public static ILogger createLogger(String string) {
        IRusherHack iRusherHack = İ;
        return IRusherHack.createLogger(string);
    }

    public static INotificationManager getNotificationManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getNotificationManager();
    }

    public static IHudManager getHudManager() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.getHudManager();
    }

    public static IInteractions interactions() {
        IRusherHack iRusherHack = İ;
        return IRusherHack.interactions();
    }

    public static void ù(Setting[] settingArray) {
        ɠ = settingArray;
    }

    public static Setting[] s() {
        return ɠ;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

