/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_239
 *  net.minecraft.class_243
 */
package org.rusherhack.client;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import net.minecraft.class_239;
import net.minecraft.class_243;

public final class ѷ
extends Record {
    private final List<class_243> Ϭ;
    private final class_239 ƃ;

    @Override
    public final boolean equals(Object object) {
        ѷ ѷ2 = object2;
        Object object2 = object;
        object = ѷ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ѷ.class, "Ϭ;ƃ", "Ϭ", "ƃ"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ѷ.class, "Ϭ;ƃ", "Ϭ", "ƃ"}, this);
    }

    public ѷ(List<class_243> list, class_239 object) {
        ѷ ѷ2 = ѷ3;
        ѷ ѷ3 = object;
        Object object2 = object = ѷ2;
        object2.Ϭ = list;
        object2.ƃ = ѷ3;
    }

    public List<class_243> ռ() {
        return this.Ϭ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ѷ.class, "Ϭ;ƃ", "Ϭ", "ƃ"}, this);
    }

    public class_239 ʬ() {
        return this.ƃ;
    }
}

