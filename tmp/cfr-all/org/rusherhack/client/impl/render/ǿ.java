/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.client.impl.render.Ҁ;

public final class ǿ
extends Record {
    private final double Ԃ;
    private final double н;
    private final double Յ;
    private final double Ʒ;
    private final List<Ҁ> ɝ;
    private final double ή;

    public double վ() {
        return this.Ԃ;
    }

    public double ɰ() {
        return this.ή;
    }

    public List<Ҁ> é() {
        return this.ɝ;
    }

    public double ϑ() {
        return this.н;
    }

    @Override
    public final boolean equals(Object object) {
        ǿ ǿ2 = object2;
        Object object2 = object;
        object = ǿ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ǿ.class, "ɝ;н;Ԃ;Յ;Ʒ;ή", "ɝ", "н", "Ԃ", "Յ", "Ʒ", "ή"}, object, object2);
    }

    public ǿ(List<Ҁ> object, double d2, double d3, double d4, double d5, double d6) {
        ǿ ǿ2 = object2;
        Object object2 = object;
        Object object3 = object = ǿ2;
        Object object4 = object;
        Object object5 = object;
        ((Record)object)();
        ((ǿ)object5).ɝ = object2;
        ((ǿ)object5).н = d2;
        ((ǿ)object4).Ԃ = d3;
        ((ǿ)object4).Յ = d4;
        ((ǿ)object3).Ʒ = d5;
        ((ǿ)object3).ή = d6;
    }

    public double Ċ() {
        return this.Ʒ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ǿ.class, "ɝ;н;Ԃ;Յ;Ʒ;ή", "ɝ", "н", "Ԃ", "Յ", "Ʒ", "ή"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ǿ.class, "ɝ;н;Ԃ;Յ;Ʒ;ή", "ɝ", "н", "Ԃ", "Յ", "Ʒ", "ή"}, this);
    }

    public double Ĥ() {
        return this.Յ;
    }
}

