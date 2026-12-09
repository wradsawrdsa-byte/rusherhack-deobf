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
import org.rusherhack.client.impl.render.ĩ;

public final class ȡ
extends Record
implements class_11280.class_11281 {
    private final boolean ŧ;
    private final float ɶ;
    private final float ź;
    private final boolean ö;
    private final boolean у;
    private final float щ;
    private final float ʓ;
    private final float Բ;
    private final boolean Ϥ;
    private final int Ȱ;
    private final int Ʌ;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ȡ.class, "щ;ź;ö;ɶ;Ȱ;у;Ʌ;ŧ;Ϥ;ʓ;Բ", "щ", "ź", "ö", "ɶ", "Ȱ", "у", "Ʌ", "ŧ", "Ϥ", "ʓ", "Բ"}, this);
    }

    public float f() {
        return this.ɶ;
    }

    public float ȃ() {
        return this.ʓ;
    }

    public int ν() {
        return this.Ȱ;
    }

    public void method_71104(ByteBuffer object) {
        String string = ĩ.Ԑ();
        ȡ ȡ2 = object2;
        Object object2 = object;
        object = ȡ2;
        Std140Builder std140Builder = Std140Builder.intoBuffer((ByteBuffer)((ByteBuffer)object2));
        Object object3 = object;
        Std140Builder std140Builder2 = Std140Builder.putVec2((float)((ȡ)object3).щ, (float)((ȡ)object3).ź);
        Std140Builder std140Builder3 = Std140Builder.putInt((int)(((ȡ)object).ö ? 2 ^ 3 : 0));
        Std140Builder std140Builder4 = Std140Builder.putFloat((float)((ȡ)object).ɶ);
        Std140Builder std140Builder5 = Std140Builder.putInt((int)((ȡ)object).Ȱ);
        Std140Builder std140Builder6 = Std140Builder.putInt((int)(((ȡ)object).у ? 3 >> 1 : 0));
        Std140Builder std140Builder7 = Std140Builder.putInt((int)((ȡ)object).Ʌ);
        Std140Builder std140Builder8 = Std140Builder.putInt((int)(((ȡ)object).ŧ ? 5 >> 2 : 0));
        Std140Builder std140Builder9 = Std140Builder.putInt((int)(((ȡ)object).Ϥ ? 5 >> 2 : 0));
        Std140Builder std140Builder10 = Std140Builder.putFloat((float)((ȡ)object).ʓ);
        Std140Builder.putFloat((float)((ȡ)object).Բ);
    }

    public float v() {
        return this.ź;
    }

    public float ɿ() {
        return this.щ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ȡ.class, "щ;ź;ö;ɶ;Ȱ;у;Ʌ;ŧ;Ϥ;ʓ;Բ", "щ", "ź", "ö", "ɶ", "Ȱ", "у", "Ʌ", "ŧ", "Ϥ", "ʓ", "Բ"}, this);
    }

    public boolean ě() {
        return this.у;
    }

    public boolean ƴ() {
        return this.ŧ;
    }

    public boolean ъ() {
        return this.Ϥ;
    }

    @Override
    public final boolean equals(Object object) {
        ȡ ȡ2 = object2;
        Object object2 = object;
        object = ȡ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ȡ.class, "щ;ź;ö;ɶ;Ȱ;у;Ʌ;ŧ;Ϥ;ʓ;Բ", "щ", "ź", "ö", "ɶ", "Ȱ", "у", "Ʌ", "ŧ", "Ϥ", "ʓ", "Բ"}, object, object2);
    }

    public float Ʀ() {
        return this.Բ;
    }

    public boolean ϩ() {
        return this.ö;
    }

    public int в() {
        return this.Ʌ;
    }

    public ȡ(float f, float f2, boolean bl, float f3, int n, boolean bl2, int n2, boolean bl3, boolean bl4, float f4, float f5) {
        ȡ ȡ2;
        float f6 = f5;
        ȡ ȡ3 = ȡ2 = this;
        ȡ ȡ4 = ȡ2;
        ȡ ȡ5 = ȡ2;
        ȡ ȡ6 = ȡ2;
        ȡ ȡ7 = ȡ2;
        ȡ2.щ = f;
        ȡ7.ź = f2;
        ȡ7.ö = bl;
        ȡ6.ɶ = f3;
        ȡ6.Ȱ = n;
        ȡ5.у = bl2;
        ȡ5.Ʌ = n2;
        ȡ4.ŧ = bl3;
        ȡ4.Ϥ = bl4;
        ȡ3.ʓ = f4;
        ȡ3.Բ = f6;
    }
}

