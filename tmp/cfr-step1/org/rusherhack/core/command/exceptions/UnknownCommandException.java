/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import org.rusherhack.core.command.exceptions.CommandException;

public final class UnknownCommandException
extends CommandException {
    public UnknownCommandException(String object) {
        UnknownCommandException unknownCommandException = object2;
        Object object2 = object;
        object = unknownCommandException;
        ((CommandException)object)((String)object2);
    }
}

