/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.client.impl.render.Ј;

public final class Ғ
extends Record {
    private final List<Ј> Ě;
    private final double Ő;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ғ.class, "Ě;Ő", "Ě", "Ő"}, this);
    }

    public Ғ(List<Ј> object, double d2) {
        Ғ ғ = object2;
        Object object2 = object;
        Object object3 = object = ғ;
        ((Record)object)();
        ((Ғ)object3).Ě = object2;
        ((Ғ)object3).Ő = d2;
    }

    public List<Ј> ϙ() {
        return this.Ě;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ғ.class, "Ě;Ő", "Ě", "Ő"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        Ғ ғ = object2;
        Object object2 = object;
        object = ғ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ғ.class, "Ě;Ő", "Ě", "Ő"}, object, object2);
    }

    public double ƾ() {
        return this.Ő;
    }
}

