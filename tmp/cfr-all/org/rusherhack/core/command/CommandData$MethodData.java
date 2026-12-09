/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import org.rusherhack.core.command.CommandData$ArgumentData;

public final class CommandData$MethodData
extends Record {
    public final List<CommandData$ArgumentData> Ͽ;
    private final Method Ð;

    @Override
    public final boolean equals(Object object) {
        CommandData$MethodData commandData$MethodData = object2;
        Object object2 = object;
        object = commandData$MethodData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CommandData$MethodData.class, "Ð;Ͽ", "Ð", "Ͽ"}, object, object2);
    }

    public CommandData$MethodData(Method method, List<CommandData$ArgumentData> object) {
        CommandData$MethodData commandData$MethodData = object2;
        Object object2 = object;
        Object object3 = object = commandData$MethodData;
        ((Record)object)();
        ((CommandData$MethodData)object3).Ð = method;
        ((CommandData$MethodData)object3).Ͽ = object2;
    }

    public Method method() {
        return this.Ð;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CommandData$MethodData.class, "Ð;Ͽ", "Ð", "Ͽ"}, this);
    }

    public List<CommandData$ArgumentData> arguments() {
        return this.Ͽ;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CommandData$MethodData.class, "Ð;Ͽ", "Ð", "Ͽ"}, this);
    }
}

