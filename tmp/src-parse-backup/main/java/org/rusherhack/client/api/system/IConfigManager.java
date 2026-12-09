/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.core.serialize.ISerializable;

public interface IConfigManager {
    public void registerConfig(Configuration var1, ISerializable<?> var2);

    public void save();

    public boolean saveConfig(Configuration var1);

    public void load();

    public boolean reloadConfig(Configuration var1);
}

