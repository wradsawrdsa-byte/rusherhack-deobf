/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ListSetting$ListHolder<T>
extends Record {
    public final AtomicBoolean Գ;
    public final Collection<T> ӊ;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ListSetting$ListHolder.class, "Գ;ӊ", "Գ", "ӊ"}, this);
    }

    public ListSetting$ListHolder(AtomicBoolean atomicBoolean, Collection<T> object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        Object object3 = object = listSetting$ListHolder;
        ((Record)object)();
        ((ListSetting$ListHolder)object3).Գ = atomicBoolean;
        ((ListSetting$ListHolder)object3).ӊ = object2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ListSetting$ListHolder.class, "Գ;ӊ", "Գ", "ӊ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ListSetting$ListHolder listSetting$ListHolder = object2;
        Object object2 = object;
        object = listSetting$ListHolder;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ListSetting$ListHolder.class, "Գ;ӊ", "Գ", "ӊ"}, object, object2);
    }

    public AtomicBoolean toggled() {
        return this.Գ;
    }

    public Collection<T> list() {
        return this.ӊ;
    }
}

