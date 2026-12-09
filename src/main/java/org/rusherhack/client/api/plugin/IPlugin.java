/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.plugin;

import org.rusherhack.core.logging.ILogger;

public interface IPlugin {
    public ILogger getLogger();

    public void onLoad();

    public void onUnload();
}

