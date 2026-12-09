/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command;

import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.processing.ICommandProcessor;
import org.rusherhack.core.feature.IFeatureManager;

public interface ICommandManager
extends IFeatureManager<AbstractCommand> {
    public ICommandProcessor getCommandProcessor();

    public String getPrefix();

    public ICommandDispatcher<?> getDispatcher();
}

