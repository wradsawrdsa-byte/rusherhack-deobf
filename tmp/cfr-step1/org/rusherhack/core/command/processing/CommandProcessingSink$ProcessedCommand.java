/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;

public final class CommandProcessingSink$ProcessedCommand
extends Record {
    private final CommandData$MethodData Ձ;
    private final Map<CommandData$ArgumentData, Object> n;
    private final CommandData ɉ;

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "ɉ;Ձ;n", "ɉ", "Ձ", "n"}, this);
    }

    public Map<CommandData$ArgumentData, Object> parsedArguments() {
        return this.n;
    }

    public CommandData commandData() {
        return this.ɉ;
    }

    @Override
    public final boolean equals(Object object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        object = commandProcessingSink$ProcessedCommand;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "ɉ;Ձ;n", "ɉ", "Ձ", "n"}, object, object2);
    }

    public CommandProcessingSink$ProcessedCommand(CommandData commandData, CommandData$MethodData commandData$MethodData, Map<CommandData$ArgumentData, Object> object) {
        CommandProcessingSink$ProcessedCommand commandProcessingSink$ProcessedCommand = object2;
        Object object2 = object;
        Object object3 = object = commandProcessingSink$ProcessedCommand;
        ((Record)object)();
        ((CommandProcessingSink$ProcessedCommand)object).ɉ = commandData;
        ((CommandProcessingSink$ProcessedCommand)object3).Ձ = commandData$MethodData;
        ((CommandProcessingSink$ProcessedCommand)object3).n = object2;
    }

    public CommandData$MethodData methodData() {
        return this.Ձ;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{CommandProcessingSink$ProcessedCommand.class, "ɉ;Ձ;n", "ɉ", "Ձ", "n"}, this);
    }
}

