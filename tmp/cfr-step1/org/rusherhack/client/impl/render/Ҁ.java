/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.render.ȿ;

public final class Ҁ
extends Record {
    private final ȿ Ż;
    private final double Ҩ;

    @Override
    public final boolean equals(Object object) {
        Ҁ ҁ = object2;
        Object object2 = object;
        object = ҁ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ҁ.class, "Ż;Ҩ", "Ż", "Ҩ"}, object, object2);
    }

    public Ҁ(ȿ record, double d2) {
        Ҁ ҁ = record2;
        Record record2 = record;
        Record record3 = record = ҁ;
        ((Ҁ)record3).Ż = record2;
        ((Ҁ)record3).Ҩ = d2;
    }

    public double ʄ() {
        return this.Ҩ;
    }

    public ȿ У() {
        return this.Ż;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ҁ.class, "Ż;Ҩ", "Ż", "Ҩ"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ҁ.class, "Ż;Ҩ", "Ż", "Ҩ"}, this);
    }
}

