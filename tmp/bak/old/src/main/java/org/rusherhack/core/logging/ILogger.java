/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging;

import org.rusherhack.core.logging.ILog;

public interface ILogger
extends ILog {
    public String getName();

    public ILogger getParent();
}

