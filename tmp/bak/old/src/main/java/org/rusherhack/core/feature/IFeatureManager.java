/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.feature;

import java.util.Optional;
import org.rusherhack.core.feature.IFeature;

public interface IFeatureManager<T extends IFeature> {
    public Iterable<T> getFeatures();

    public Optional<T> getFeature(String var1);

    public void registerFeature(T var1);
}

