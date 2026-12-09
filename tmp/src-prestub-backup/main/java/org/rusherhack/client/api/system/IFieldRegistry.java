/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import org.rusherhack.client.api.system.IFieldRegistry$Accessor;

public interface IFieldRegistry {
    public <T> T accessField(Object var1, String var2);

    public void registerField(Object var1, String var2, IFieldRegistry$Accessor var3);
}

