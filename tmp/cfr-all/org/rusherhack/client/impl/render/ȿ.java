/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.render.Ț;

public final class ȿ
extends Record {
    private final int Ҍ;
    private final int ɩ;
    private final double Č;
    private final int ǽ;
    private final double Ȫ;
    private final int Ӯ;
    private final double Р;
    private final double Ɇ;
    public static final ȿ Ӭ;
    private final double ϖ;

    public boolean ͼ() {
        String[] stringArray = Ț.ѭ();
        if (this.Ҍ > 0 && this.ǽ > 0) {
            return (2 ^ 3) != 0;
        }
        return false;
    }

    public int û() {
        return this.ǽ;
    }

    public double ϛ() {
        return this.Ȫ;
    }

    public double Å() {
        return this.Ɇ;
    }

    public ȿ(int n, int n2, int n3, int n4, double d2, double d3, double d4, double d5, double d6) {
        ȿ ȿ2;
        int n5 = n4;
        ȿ ȿ3 = ȿ2 = this;
        ȿ ȿ4 = ȿ2;
        ȿ ȿ5 = ȿ2;
        ȿ ȿ6 = ȿ2;
        ȿ2.Ӯ = n;
        ȿ6.ɩ = n2;
        ȿ6.Ҍ = n3;
        ȿ5.ǽ = n5;
        ȿ5.Č = d2;
        ȿ4.Ȫ = d3;
        ȿ4.ϖ = d4;
        ȿ3.Ɇ = d5;
        ȿ3.Р = d6;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ȿ.class, "Ӯ;ɩ;Ҍ;ǽ;Č;Ȫ;ϖ;Ɇ;Р", "Ӯ", "ɩ", "Ҍ", "ǽ", "Č", "Ȫ", "ϖ", "Ɇ", "Р"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ȿ.class, "Ӯ;ɩ;Ҍ;ǽ;Č;Ȫ;ϖ;Ɇ;Р", "Ӯ", "ɩ", "Ҍ", "ǽ", "Č", "Ȫ", "ϖ", "Ɇ", "Р"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ȿ ȿ2 = object2;
        Object object2 = object;
        object = ȿ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ȿ.class, "Ӯ;ɩ;Ҍ;ǽ;Č;Ȫ;ϖ;Ɇ;Р", "Ӯ", "ɩ", "Ҍ", "ǽ", "Č", "Ȫ", "ϖ", "Ɇ", "Р"}, object, object2);
    }

    static {
        int n = 3 >> 2;
        Ӭ = new ȿ(n, n, 3 ^ 3, n, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public double Đ() {
        return this.Č;
    }

    public int ԥ() {
        return this.Ӯ;
    }

    public int Ӵ() {
        return this.ɩ;
    }

    public double д() {
        return this.Р;
    }

    public double Ǚ() {
        return this.ϖ;
    }

    public int ѥ() {
        return this.Ҍ;
    }
}

