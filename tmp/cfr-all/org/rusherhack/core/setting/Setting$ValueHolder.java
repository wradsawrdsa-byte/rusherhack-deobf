/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.rusherhack.core.setting.Setting;

public final class Setting$ValueHolder
extends Record {
    private final Setting<?> Ҏ;
    private final Object ѣ;

    public Setting<?> setting() {
        return this.Ҏ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Setting$ValueHolder.class, "Ҏ;ѣ", "Ҏ", "ѣ"}, this);
    }

    public Object value() {
        return this.ѣ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Setting$ValueHolder.class, "Ҏ;ѣ", "Ҏ", "ѣ"}, this);
    }

    public Setting$ValueHolder(Setting<?> setting, Object object) {
        Setting$ValueHolder setting$ValueHolder = object2;
        Object object2 = object;
        Object object3 = object = setting$ValueHolder;
        ((Record)object)();
        ((Setting$ValueHolder)object3).Ҏ = setting;
        ((Setting$ValueHolder)object3).ѣ = object2;
    }

    @Override
    public final boolean equals(Object object) {
        Setting$ValueHolder setting$ValueHolder = object2;
        Object object2 = object;
        object = setting$ValueHolder;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Setting$ValueHolder.class, "Ҏ;ѣ", "Ҏ", "ѣ"}, object, object2);
    }
}

