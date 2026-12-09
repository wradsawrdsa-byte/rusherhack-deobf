/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.render.ȿ;

public final class Ј
extends Record {
    private final ȿ Z;
    private final int ʏ;
    private final double ю;
    private final double Ѡ;

    public Ј(ȿ ȿ2, double d2, double d3, int n) {
        Ј ј2;
        int n2 = n;
        Ј ј3 = ј2 = this;
        Ј ј4 = ј2;
        ј4.Z = ȿ2;
        ј4.ю = d2;
        ј3.Ѡ = d3;
        ј3.ʏ = n2;
    }

    public double Ϡ() {
        return this.ю;
    }

    public ȿ ҋ() {
        return this.Z;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ј.class, "Z;ю;Ѡ;ʏ", "Z", "ю", "Ѡ", "ʏ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Ј ј2 = object2;
        Object object2 = object;
        object = ј2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ј.class, "Z;ю;Ѡ;ʏ", "Z", "ю", "Ѡ", "ʏ"}, object, object2);
    }

    public double Ȇ() {
        return this.Ѡ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ј.class, "Z;ю;Ѡ;ʏ", "Z", "ю", "Ѡ", "ʏ"}, this);
    }

    public int Ɔ() {
        return this.ʏ;
    }
}

