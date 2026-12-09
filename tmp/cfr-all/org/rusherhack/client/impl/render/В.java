/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.render.Ț;

public final class В
extends Record {
    private final double Ƿ;
    private final double o;
    private final int ͺ;
    private final int Ƨ;
    private final double Ǚ;
    private final BufferedImage ɾ;

    public boolean Ѳ() {
        String[] stringArray = Ț.ѭ();
        if (this.ɾ != null && this.ͺ > 0 && this.Ƨ > 0) {
            return 5 >> 2;
        }
        return false;
    }

    public double ҙ() {
        return this.Ǚ;
    }

    public BufferedImage Ԇ() {
        return this.ɾ;
    }

    public int Ϸ() {
        return this.Ƨ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{В.class, "ͺ;Ƨ;o;Ƿ;Ǚ;ɾ", "ͺ", "Ƨ", "o", "Ƿ", "Ǚ", "ɾ"}, this);
    }

    public double Е() {
        return this.o;
    }

    public double C() {
        return this.Ƿ;
    }

    public int H() {
        return this.ͺ;
    }

    @Override
    public final boolean equals(Object object) {
        В в2 = object2;
        Object object2 = object;
        object = в2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{В.class, "ͺ;Ƨ;o;Ƿ;Ǚ;ɾ", "ͺ", "Ƨ", "o", "Ƿ", "Ǚ", "ɾ"}, object, object2);
    }

    public В(int n, int n2, double d2, double d3, double d4, BufferedImage object) {
        В в2 = object2;
        Object object2 = object;
        Object object3 = object = в2;
        Object object4 = object;
        Object object5 = object;
        ((Record)object)();
        ((В)object5).ͺ = n;
        ((В)object5).Ƨ = n2;
        ((В)object4).o = d2;
        ((В)object4).Ƿ = d3;
        ((В)object3).Ǚ = d4;
        ((В)object3).ɾ = object2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{В.class, "ͺ;Ƨ;o;Ƿ;Ǚ;ɾ", "ͺ", "Ƨ", "o", "Ƿ", "Ǚ", "ɾ"}, this);
    }
}

