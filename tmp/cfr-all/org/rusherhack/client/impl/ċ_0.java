/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

/*
 * Renamed from org.rusherhack.client.impl.ċ
 */
public final class ċ_0
extends Record {
    public final String Ө;
    public final String Ӱ;

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ċ_0.class, "Ӱ;Ө", "Ӱ", "Ө"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ċ_0 ċ_02 = object2;
        Object object2 = object;
        object = ċ_02;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ċ_0.class, "Ӱ;Ө", "Ӱ", "Ө"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ċ_0.class, "Ӱ;Ө", "Ӱ", "Ө"}, this);
    }

    public ċ_0(String string, String object) {
        ċ_0 ċ_02 = object2;
        Object object2 = object;
        Object object3 = object = ċ_02;
        ((Record)object)();
        ((ċ_0)object3).Ӱ = string;
        ((ċ_0)object3).Ө = object2;
    }

    public String Ȩ() {
        return this.Ө;
    }

    public String ƞ() {
        return this.Ӱ;
    }
}

