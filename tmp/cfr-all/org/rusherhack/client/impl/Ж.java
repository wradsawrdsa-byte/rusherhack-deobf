/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1511
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1511;

public final class Ж
extends Record {
    public final float ę;
    public final class_1511 Ȓ;

    public class_1511 ɟ() {
        return this.Ȓ;
    }

    public float Ʒ() {
        return this.ę;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ж.class, "Ȓ;ę", "Ȓ", "ę"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ж.class, "Ȓ;ę", "Ȓ", "ę"}, this);
    }

    public Ж(class_1511 class_15112, float f) {
        Ж ж;
        float f2 = f;
        Ж ж2 = ж = this;
        ж2.Ȓ = class_15112;
        ж2.ę = f2;
    }

    @Override
    public final boolean equals(Object object) {
        Ж ж = object2;
        Object object2 = object;
        object = ж;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ж.class, "Ȓ;ę", "Ȓ", "ę"}, object, object2);
    }
}

