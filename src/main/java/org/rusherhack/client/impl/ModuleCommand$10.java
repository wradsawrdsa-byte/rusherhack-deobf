/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.CustomFont;
import org.rusherhack.core.feature.IFeature;

public final class ModuleCommand$10
extends ModuleCommand {
    public ModuleCommand$10(CustomFont module_704912, IModule iFeature) {
        super((IModule)iFeature2);
        ModuleCommand$10 c_F36D70 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_F36D70;
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }
}

