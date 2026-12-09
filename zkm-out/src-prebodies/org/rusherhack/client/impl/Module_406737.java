/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.member_00FA005F0030;
import org.rusherhack.core.feature.IFeature;

public final class Module_406737
extends ModuleCommand {
    public Module_406737(member_00FA005F0030 member_00FA005F00300032, IModule iFeature) {
        Module_406737 Module_406737_x = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = Module_406737_x;
        super((IModule)iFeature2);
    }

    @Override
    public boolean isHidden() {
        return (2 & 5) != 0;
    }
}

