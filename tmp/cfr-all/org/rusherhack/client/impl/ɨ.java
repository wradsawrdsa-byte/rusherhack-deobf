/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.class_11280$class_11281
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public final class ɨ
extends Record
implements class_11280.class_11281 {
    private final float Ć;
    private final float Ϫ;
    private final float ē;
    private final float Մ;
    private final float Ŕ;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ɨ.class, "Ć;ē;Ϫ;Մ;Ŕ", "Ć", "ē", "Ϫ", "Մ", "Ŕ"}, this);
    }

    public ɨ(float f, float f2, float f3, float f4, float f5) {
        ɨ ɨ2;
        float f6 = f5;
        ɨ ɨ3 = ɨ2 = this;
        ɨ ɨ4 = ɨ2;
        ɨ2.Ć = f;
        ɨ4.ē = f2;
        ɨ4.Ϫ = f3;
        ɨ3.Մ = f4;
        ɨ3.Ŕ = f6;
    }

    public void method_71104(ByteBuffer object) {
        ɨ ɨ2 = object2;
        Object object2 = object;
        object = ɨ2;
        Std140Builder std140Builder = Std140Builder.intoBuffer((ByteBuffer)((ByteBuffer)object2));
        Std140Builder std140Builder2 = Std140Builder.putFloat((float)((ɨ)object).Ć);
        Object object3 = object;
        Std140Builder std140Builder3 = Std140Builder.putVec2((float)((ɨ)object3).ē, (float)((ɨ)object3).Ϫ);
        Object object4 = object;
        Std140Builder.putVec2((float)((ɨ)object4).Մ, (float)((ɨ)object4).Ŕ);
    }

    public float ը() {
        return this.ē;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ɨ.class, "Ć;ē;Ϫ;Մ;Ŕ", "Ć", "ē", "Ϫ", "Մ", "Ŕ"}, this);
    }

    public float d() {
        return this.Ϫ;
    }

    public float П() {
        return this.Ć;
    }

    @Override
    public final boolean equals(Object object) {
        ɨ ɨ2 = object2;
        Object object2 = object;
        object = ɨ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ɨ.class, "Ć;ē;Ϫ;Մ;Ŕ", "Ć", "ē", "Ϫ", "Մ", "Ŕ"}, object, object2);
    }

    public float ň() {
        return this.Մ;
    }

    public float ƣ() {
        return this.Ŕ;
    }
}

