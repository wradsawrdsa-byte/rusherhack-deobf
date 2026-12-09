/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_10017
 *  net.minecraft.class_11256
 *  net.minecraft.class_8030
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_10017;
import net.minecraft.class_11256;
import net.minecraft.class_8030;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/*
 * Renamed from org.rusherhack.client.impl.w
 */
public final class w_0
extends Record
implements class_11256 {
    private final Quaternionf ҟ;
    private final class_8030 º;
    private final int Ơ;
    private final Vector3f ρ;
    private final int Ӌ;
    private final class_10017 Ų;
    private final int Ƅ;
    private final float ɍ;
    private final Quaternionf γ;
    private final class_8030 Ʒ;
    private final int ʜ;

    public Quaternionf ҍ() {
        return this.ҟ;
    }

    public Vector3f ă() {
        return this.ρ;
    }

    @Override
    public final boolean equals(Object object) {
        w_0 w_02 = object2;
        Object object2 = object;
        object = w_02;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{w_0.class, "Ų;ρ;γ;ҟ;Ƅ;ʜ;Ơ;Ӌ;ɍ;Ʒ;º", "Ų", "ρ", "γ", "ҟ", "Ƅ", "ʜ", "Ơ", "Ӌ", "ɍ", "Ʒ", "º"}, object, object2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{w_0.class, "Ų;ρ;γ;ҟ;Ƅ;ʜ;Ơ;Ӌ;ɍ;Ʒ;º", "Ų", "ρ", "γ", "ҟ", "Ƅ", "ʜ", "Ơ", "Ӌ", "ɍ", "Ʒ", "º"}, this);
    }

    public class_8030 comp_4274() {
        return this.º;
    }

    public int comp_4125() {
        return this.Ӌ;
    }

    public w_0(class_10017 class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, class_8030 object) {
        w_0 w_02 = w_03;
        w_0 w_03 = object;
        object = w_02;
        super(class_100172, vector3f, quaternionf, quaternionf2, n, n2, n3, n4, f, (class_8030)w_03, class_11256.method_71535((int)n, (int)n2, (int)n3, (int)n4, (class_8030)w_03));
    }

    public Quaternionf Ӊ() {
        return this.γ;
    }

    public int comp_4123() {
        return this.ʜ;
    }

    public w_0(class_10017 class_100172, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4, float f, class_8030 class_80302, class_8030 object) {
        w_0 w_02 = w_03;
        w_0 w_03 = object;
        Object object2 = object = w_02;
        Object object3 = object;
        Object object4 = object;
        Object object5 = object;
        Object object6 = object;
        object.Ų = class_100172;
        object6.ρ = vector3f;
        object6.γ = quaternionf;
        object5.ҟ = quaternionf2;
        object5.Ƅ = n;
        object4.ʜ = n2;
        object4.Ơ = n3;
        object3.Ӌ = n4;
        object3.ɍ = f;
        object2.Ʒ = class_80302;
        object2.º = w_03;
    }

    public int comp_4124() {
        return this.Ơ;
    }

    public int comp_4122() {
        return this.Ƅ;
    }

    public class_10017 ǜ() {
        return this.Ų;
    }

    public float comp_4133() {
        return this.ɍ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{w_0.class, "Ų;ρ;γ;ҟ;Ƅ;ʜ;Ơ;Ӌ;ɍ;Ʒ;º", "Ų", "ρ", "γ", "ҟ", "Ƅ", "ʜ", "Ơ", "Ӌ", "ɍ", "Ʒ", "º"}, this);
    }

    public class_8030 comp_4128() {
        return this.Ʒ;
    }
}

