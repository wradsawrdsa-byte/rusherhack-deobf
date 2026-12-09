/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.module;

import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.notification.INotifiable;
import org.rusherhack.core.serialize.JsonSerializable;

public interface IModule
extends IFeatureConfigurable,
INotifiable,
IHideable,
JsonSerializable {
    default public String getMetadata() {
        return "";
    }

    public void setDrawn(boolean var1);

    public boolean isDrawn();

    public ModuleCategory getCategory();
}

