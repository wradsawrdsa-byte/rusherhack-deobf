/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;

public class ModuleCommand
extends ToggleableFeatureCommand {
    public ModuleCommand(IModule iFeature) {
        super((IFeatureConfigurable)iFeature2);
        ModuleCommand moduleCommand = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommand;
    }
}

