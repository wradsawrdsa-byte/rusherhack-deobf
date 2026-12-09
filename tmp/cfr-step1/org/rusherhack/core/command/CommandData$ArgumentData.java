/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class CommandData$ArgumentData
extends Record {
    private final Class<?> Խ;
    private final String Ϧ;
    private final int Ǯ;
    private final boolean Α;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CommandData$ArgumentData.class, "Ǯ;Ϧ;Խ;Α", "Ǯ", "Ϧ", "Խ", "Α"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        CommandData$ArgumentData commandData$ArgumentData = object2;
        Object object2 = object;
        object = commandData$ArgumentData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CommandData$ArgumentData.class, "Ǯ;Ϧ;Խ;Α", "Ǯ", "Ϧ", "Խ", "Α"}, object, object2);
    }

    public Class<?> type() {
        return this.Խ;
    }

    public int index() {
        return this.Ǯ;
    }

    public CommandData$ArgumentData(int n, String string, Class<?> clazz, boolean bl) {
        CommandData$ArgumentData commandData$ArgumentData;
        boolean bl2 = bl;
        CommandData$ArgumentData commandData$ArgumentData2 = commandData$ArgumentData = this;
        CommandData$ArgumentData commandData$ArgumentData3 = commandData$ArgumentData;
        commandData$ArgumentData3.Ǯ = n;
        commandData$ArgumentData3.Ϧ = string;
        commandData$ArgumentData2.Խ = clazz;
        commandData$ArgumentData2.Α = bl2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CommandData$ArgumentData.class, "Ǯ;Ϧ;Խ;Α", "Ǯ", "Ϧ", "Խ", "Α"}, this);
    }

    public boolean optional() {
        return this.Α;
    }

    public String name() {
        return this.Ϧ;
    }
}

