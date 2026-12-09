/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.ɗ;

public final class ž
extends Record {
    public final double ӎ;
    public final float Ǆ;
    public final double ҍ;
    public final ɗ φ;

    public double Ѹ() {
        return this.ҍ;
    }

    public ž(double d2, double d3, float f, ɗ object) {
        ž ž2 = object2;
        Object object2 = object;
        Object object3 = object = ž2;
        Object object4 = object;
        ((ž)object4).ӎ = d2;
        ((ž)object4).ҍ = d3;
        ((ž)object3).Ǆ = f;
        ((ž)object3).φ = object2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ž.class, "ӎ;ҍ;Ǆ;φ", "ӎ", "ҍ", "Ǆ", "φ"}, this);
    }

    public float Ŗ() {
        return this.Ǆ;
    }

    @Override
    public final boolean equals(Object object) {
        ž ž2 = object2;
        Object object2 = object;
        object = ž2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ž.class, "ӎ;ҍ;Ǆ;φ", "ӎ", "ҍ", "Ǆ", "φ"}, object, object2);
    }

    public double ȓ() {
        return this.ӎ;
    }

    public ɗ Ʉ() {
        return this.φ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ž.class, "ӎ;ҍ;Ǆ;φ", "ӎ", "ҍ", "Ǆ", "φ"}, this);
    }
}

