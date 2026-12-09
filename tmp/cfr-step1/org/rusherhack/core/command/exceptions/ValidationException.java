/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import org.rusherhack.core.command.exceptions.CommandException;

public final class ValidationException
extends CommandException {
    public ValidationException(String object) {
        ValidationException validationException = object2;
        Object object2 = object;
        object = validationException;
        ((CommandException)object)((String)object2);
    }
}

