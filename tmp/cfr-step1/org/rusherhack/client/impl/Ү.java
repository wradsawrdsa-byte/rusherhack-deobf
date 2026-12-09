/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public final class Ү
extends Record {
    public final long Ή;
    public final class_243 Ϻ;
    public final class_1657 Ё;
    public final GameProfile Ͳ;

    public long ɔ() {
        return this.Ή;
    }

    public Ү(GameProfile gameProfile, class_243 class_2432, class_1657 object, long l) {
        Ү ү = ү2;
        Ү ү2 = object;
        Object object2 = object = ү;
        Object object3 = object;
        object3.Ͳ = gameProfile;
        object3.Ϻ = class_2432;
        object2.Ё = ү2;
        object2.Ή = l;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ү.class, "Ͳ;Ϻ;Ё;Ή", "Ͳ", "Ϻ", "Ё", "Ή"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ү.class, "Ͳ;Ϻ;Ё;Ή", "Ͳ", "Ϻ", "Ё", "Ή"}, this);
    }

    public class_243 ճ() {
        return this.Ϻ;
    }

    @Override
    public final boolean equals(Object object) {
        Ү ү = object2;
        Object object2 = object;
        object = ү;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ү.class, "Ͳ;Ϻ;Ё;Ή", "Ͳ", "Ϻ", "Ё", "Ή"}, object, object2);
    }

    public class_1657 Y() {
        return this.Ё;
    }

    public GameProfile Ɂ() {
        return this.Ͳ;
    }
}

