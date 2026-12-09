/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import org.rusherhack.core.interfaces.IReferenceable;

public interface IRusherHackRegistry {
    public IReferenceable get(String var1);

    public void register(IReferenceable var1);
}

