/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package org.rusherhack.net.fabricmc.mapping.reader.v2;

import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

public interface TinyMetadata {
    public int getMajorVersion();

    public int getMinorVersion();

    public List<String> getNamespaces();

    public Map<String, @Nullable String> getProperties();

    default public int index(String namespace) {
        return this.getNamespaces().indexOf(namespace);
    }
}

