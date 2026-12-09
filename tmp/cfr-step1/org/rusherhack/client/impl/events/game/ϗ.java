/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1297;
import org.rusherhack.core.event.type.EventCancellable;

public final class ϗ
extends EventCancellable {
    private final double Ć;
    private final double ě;
    private final class_1297 ľ;
    private static int[] Ǳ;

    public class_1297 ҭ() {
        return this.ľ;
    }

    public double Ȭ() {
        return this.ě;
    }

    public double Ԡ() {
        return this.Ć;
    }

    public ϗ(class_1297 object, double d2, double d3) {
        ϗ ϗ2 = ϗ3;
        ϗ ϗ3 = object;
        object = ϗ2;
        int[] nArray = ϗ.ɝ();
        Object object2 = object;
        object.ľ = ϗ3;
        object2.ě = d2;
        object2.Ć = d3;
        int[] nArray2 = nArray;
    }

    public static void X(int[] nArray) {
        Ǳ = nArray;
    }

    public static int[] ɝ() {
        return Ǳ;
    }

    static {
        if (ϗ.ɝ() != null) {
            ϗ.X(new int[4]);
        }
    }
}

