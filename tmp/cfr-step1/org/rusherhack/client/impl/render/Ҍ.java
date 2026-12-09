/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11603
 *  net.minecraft.class_11719
 *  net.minecraft.class_11769
 *  net.minecraft.class_327$class_11602
 *  net.minecraft.class_377
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_11603;
import net.minecraft.class_11719;
import net.minecraft.class_11769;
import net.minecraft.class_327;
import net.minecraft.class_377;

public final class Ҍ
extends Record
implements class_327.class_11602 {
    private final class_377 Θ;

    public class_377 Ժ() {
        return this.Θ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ҍ.class, "Θ", "Θ"}, this);
    }

    public class_11769 method_73366() {
        class_377 class_3772 = this.Θ;
        return class_377.method_22943();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ҍ.class, "Θ", "Θ"}, this);
    }

    public class_11603 method_72735(class_11719 object) {
        Ҍ ҍ = ҍ2;
        Ҍ ҍ2 = object;
        object = ҍ;
        class_377 class_3772 = ((Ҍ)object).Θ;
        return class_377.method_72788((boolean)(3 >> 2));
    }

    public Ҍ(class_377 object) {
        Ҍ ҍ = ҍ2;
        Ҍ ҍ2 = object;
        object = ҍ;
        object.Θ = ҍ2;
    }

    @Override
    public final boolean equals(Object object) {
        Ҍ ҍ = object2;
        Object object2 = object;
        object = ҍ;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ҍ.class, "Θ", "Θ"}, object, object2);
    }
}

