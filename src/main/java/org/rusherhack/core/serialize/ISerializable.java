/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.serialize;

public interface ISerializable<T> {
    public T serialize();

    public boolean deserialize(T var1);

    default public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ISerializable iSerializable = this;
        return (3 & 5) != 0;
    }

    @Deprecated(forRemoval=true)
    default public boolean shouldAutoSave() {
        return (3 >> 1) != 0;
    }
}

