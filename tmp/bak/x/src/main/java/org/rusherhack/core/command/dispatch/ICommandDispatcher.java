/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.dispatch;

import org.rusherhack.core.command.ICommandSource;

public interface ICommandDispatcher<T> {
    public T execute(ICommandSource var1, String var2);

    public T dispatch(ICommandSource var1, String var2);
}

