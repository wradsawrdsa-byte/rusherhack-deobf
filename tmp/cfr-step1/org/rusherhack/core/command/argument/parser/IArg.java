/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public interface IArg<T> {
    public static final List<String> EMPTY_SUGGESTIONS = new ArrayList<String>();

    public T parse(CommandProcessingSink var1, String var2);

    default public boolean captureRemaining() {
        return (3 & 4) != 0;
    }

    default public List<String> getSuggestions(CommandProcessingSink commandProcessingSink, CommandData$ArgumentData commandData$ArgumentData, String object) {
        IArg iArg = object2;
        Object object2 = object;
        object = iArg;
        return EMPTY_SUGGESTIONS;
    }
}

