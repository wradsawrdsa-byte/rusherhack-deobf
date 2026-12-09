/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.Std140Builder
 *  net.minecraft.class_11280$class_11281
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.class_11280;

public final class ş
extends Record
implements class_11280.class_11281 {
    private final float Ն;
    private final float Û;
    private final float ж;
    private final float Ϸ;

    public float ɗ() {
        return this.Û;
    }

    public float ӳ() {
        return this.Ն;
    }

    public float Į() {
        return this.Ϸ;
    }

    public ş(float f, float f2, float f3, float f4) {
        ş ş2;
        float f5 = f4;
        ş ş3 = ş2 = this;
        ş ş4 = ş2;
        ş4.ж = f;
        ş4.Ն = f2;
        ş3.Û = f3;
        ş3.Ϸ = f5;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ş.class, "ж;Ն;Û;Ϸ", "ж", "Ն", "Û", "Ϸ"}, this);
    }

    public float ж() {
        return this.ж;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ş.class, "ж;Ն;Û;Ϸ", "ж", "Ն", "Û", "Ϸ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ş ş2 = object2;
        Object object2 = object;
        object = ş2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ş.class, "ж;Ն;Û;Ϸ", "ж", "Ն", "Û", "Ϸ"}, object, object2);
    }

    public void method_71104(ByteBuffer object) {
        ş ş2 = object2;
        Object object2 = object;
        object = ş2;
        Std140Builder std140Builder = Std140Builder.intoBuffer((ByteBuffer)((ByteBuffer)object2));
        Object object3 = object;
        Std140Builder std140Builder2 = Std140Builder.putVec2((float)((ş)object3).ж, (float)((ş)object3).Ն);
        Object object4 = object;
        Std140Builder.putVec2((float)((ş)object4).Û, (float)((ş)object4).Ϸ);
    }
}

