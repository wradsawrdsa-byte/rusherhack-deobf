/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.processing;

import java.util.function.Predicate;
import org.rusherhack.core.command.argument.parser.IArg;

public interface ICommandProcessor {
    public void addArgumentParser(Class<?> var1, IArg<?> var2);

    public IArg<?> getArgumentParser(Class<?> var1);

    public void addArgumentParser(Predicate<Class<?>> var1, IArg<?> var2);
}

