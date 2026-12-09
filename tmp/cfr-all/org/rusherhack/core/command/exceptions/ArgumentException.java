/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import org.rusherhack.core.command.exceptions.CommandException;

public class ArgumentException
extends CommandException {
    @Override
    public boolean shouldPrintSyntax() {
        ArgumentException argumentException = this;
        if (CommandException.getContext() != null) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public ArgumentException(String string, Throwable throwable) {
        ArgumentException argumentException = throwable2;
        Throwable throwable2 = throwable;
        throwable = argumentException;
        super(string, throwable2);
    }

    public ArgumentException(String object) {
        ArgumentException argumentException = object2;
        Object object2 = object;
        object = argumentException;
        ((CommandException)object)((String)object2);
    }
}

