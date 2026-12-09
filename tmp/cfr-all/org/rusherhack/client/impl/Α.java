/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ú_0;
import org.rusherhack.core.feature.IFeature;

public final class Α
extends ModuleCommand {
    public Α(ú_0 ú_02, IModule iFeature) {
        Α α = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = α;
        super((IModule)iFeature2);
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }
}

