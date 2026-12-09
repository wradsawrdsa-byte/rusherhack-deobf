/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ч
extends Record {
    private final int І;
    private final String ƃ;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ч.class, "ƃ;І", "ƃ", "І"}, this);
    }

    public String Ҡ() {
        return this.ƃ;
    }

    public int Ȭ() {
        return this.І;
    }

    @Override
    public final boolean equals(Object object) {
        ч ч2 = object2;
        Object object2 = object;
        object = ч2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ч.class, "ƃ;І", "ƃ", "І"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ч.class, "ƃ;І", "ƃ", "І"}, this);
    }

    public ч(String string, int n) {
        ч ч2;
        int n2 = n;
        ч ч3 = ч2 = this;
        ч3.ƃ = string;
        ч3.І = n2;
    }
}

