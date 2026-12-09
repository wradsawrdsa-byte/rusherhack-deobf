/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicReference;

public final class Ԍ
extends Record {
    private final String ȕ;
    private final AtomicReference<Path> ɔ;
    private final String ɝ;

    @Override
    public final boolean equals(Object object) {
        Ԍ ԍ = object2;
        Object object2 = object;
        object = ԍ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ԍ.class, "ɔ;ȕ;ɝ", "ɔ", "ȕ", "ɝ"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ԍ.class, "ɔ;ȕ;ɝ", "ɔ", "ȕ", "ɝ"}, this);
    }

    public String ǜ() {
        return this.ȕ;
    }

    public String ɀ() {
        return this.ɝ;
    }

    public Ԍ(AtomicReference<Path> atomicReference, String string, String object) {
        Ԍ ԍ = object2;
        Object object2 = object;
        Object object3 = object = ԍ;
        ((Record)object)();
        ((Ԍ)object).ɔ = atomicReference;
        ((Ԍ)object3).ȕ = string;
        ((Ԍ)object3).ɝ = object2;
    }

    public AtomicReference<Path> α() {
        return this.ɔ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ԍ.class, "ɔ;ȕ;ɝ", "ɔ", "ȕ", "ɝ"}, this);
    }
}

