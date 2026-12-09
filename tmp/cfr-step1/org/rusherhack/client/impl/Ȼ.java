/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.rusherhack.client.impl.ӌ;

public final class Ȼ
extends Record {
    public final float τ;
    public final class_2338 љ;
    public final class_2350 я;
    public final ӌ Ը;
    public final float П;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ȼ.class, "љ;я;τ;П;Ը", "љ", "я", "τ", "П", "Ը"}, this);
    }

    public float ȍ() {
        return this.П;
    }

    public class_2350 һ() {
        return this.я;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ȼ.class, "љ;я;τ;П;Ը", "љ", "я", "τ", "П", "Ը"}, this);
    }

    public float ө() {
        return this.τ;
    }

    public class_2338 ʄ() {
        return this.љ;
    }

    @Override
    public final boolean equals(Object object) {
        Ȼ ȼ = object2;
        Object object2 = object;
        object = ȼ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ȼ.class, "љ;я;τ;П;Ը", "љ", "я", "τ", "П", "Ը"}, object, object2);
    }

    public Ȼ(class_2338 class_23382, class_2350 class_23502, float f, float f2, ӌ object) {
        Ȼ ȼ = object2;
        Object object2 = object;
        Object object3 = object = ȼ;
        Object object4 = object;
        ((Ȼ)object).љ = class_23382;
        ((Ȼ)object4).я = class_23502;
        ((Ȼ)object4).τ = f;
        ((Ȼ)object3).П = f2;
        ((Ȼ)object3).Ը = object2;
    }

    public ӌ ӽ() {
        return this.Ը;
    }
}

