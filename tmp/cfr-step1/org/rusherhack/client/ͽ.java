/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.io.File;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.client.impl.Έ;

public final class ͽ
extends Record {
    private final File Ү;
    private final Έ Ϊ;

    @Override
    public final boolean equals(Object object) {
        ͽ ͽ2 = object2;
        Object object2 = object;
        object = ͽ2;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ͽ.class, "Ү;Ϊ", "Ү", "Ϊ"}, object, object2);
    }

    public ͽ(File file, Έ object) {
        ͽ ͽ2 = object2;
        Object object2 = object;
        Object object3 = object = ͽ2;
        ((Record)object)();
        ((ͽ)object3).Ү = file;
        ((ͽ)object3).Ϊ = object2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ͽ.class, "Ү;Ϊ", "Ү", "Ϊ"}, this);
    }

    public Έ R() {
        return this.Ϊ;
    }

    public File Ɵ() {
        return this.Ү;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ͽ.class, "Ү;Ϊ", "Ү", "Ϊ"}, this);
    }
}

