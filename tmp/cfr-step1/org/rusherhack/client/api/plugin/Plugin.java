/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.plugin;

import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;

public abstract class Plugin
implements IPlugin {
    public final ILogger logger;
    private static int m;

    @Override
    public ILogger getLogger() {
        return this.logger;
    }

    public Plugin() {
        int n = Plugin.ӡ();
        Plugin plugin = this;
        ((Plugin)((Object)plugin.getClass())).logger = RusherHackAPI.createLogger(Class.getSimpleName());
        Plugin plugin2 = plugin;
        if (plugin2 != false) {
            Setting.Ǭ(false);
        }
    }

    public static void Ӟ(int n) {
        m = n;
    }

    public static int ȣ() {
        return m;
    }

    public static int ӡ() {
        int n = Plugin.ȣ();
        if (n == 0) {
            return 3;
        }
        return 0;
    }

    static {
        if (Plugin.ӡ() != 0) {
            Plugin.Ӟ(13);
        }
    }
}

