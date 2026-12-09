/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class ƙ
extends Record {
    private final int ȭ;
    private final int Б;

    @Override
    public final boolean equals(Object object) {
        ƙ ƙ2 = object2;
        Object object2 = object;
        object = ƙ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ƙ.class, "Б;ȭ", "Б", "ȭ"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ƙ.class, "Б;ȭ", "Б", "ȭ"}, this);
    }

    public ƙ(int n, int n2) {
        ƙ ƙ2;
        int n3 = n2;
        ƙ ƙ3 = ƙ2 = this;
        ƙ3.Б = n;
        ƙ3.ȭ = n3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ƙ.class, "Б;ȭ", "Б", "ȭ"}, this);
    }

    public int ʅ() {
        return this.ȭ;
    }

    public int ԇ() {
        return this.Б;
    }
}

