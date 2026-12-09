/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.feature;

import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;

public interface IFeature
extends INamed,
IReferenceable {
    default public boolean reset() {
        return 5 >> 3;
    }

    @Override
    default public String getReferenceKey() {
        IFeature iFeature = this;
        String string = INamed.getName();
        String string2 = EnchantReference.$("");
        String string3 = String.replace(ę.ӭ("8"), string2);
        return String.toLowerCase();
    }

    public String getDescription();
}

