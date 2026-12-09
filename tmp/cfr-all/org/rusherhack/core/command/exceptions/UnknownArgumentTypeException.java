/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.exceptions;

import org.rusherhack.core.command.exceptions.ArgumentException;

public final class UnknownArgumentTypeException
extends ArgumentException {
    public UnknownArgumentTypeException(String object) {
        UnknownArgumentTypeException unknownArgumentTypeException = object2;
        Object object2 = object;
        object = unknownArgumentTypeException;
        ((ArgumentException)object)((String)object2);
    }
}

