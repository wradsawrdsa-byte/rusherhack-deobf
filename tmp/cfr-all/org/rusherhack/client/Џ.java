/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package org.rusherhack.client;

import org.rusherhack.client.G;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Џ
implements ILog {
    private Logger ђ;
    private final org.rusherhack.core.logging.Logger ї;

    private /* synthetic */ void lambda$new$0(org.rusherhack.core.logging.Logger iLog) {
        Logger logger;
        Џ џ2 = iLog2;
        ILog iLog2 = iLog;
        ILog iLog3 = iLog = џ2;
        iLog2.ђ = logger = LoggerFactory.getLogger((String)org.rusherhack.core.logging.Logger.getName());
    }

    @Override
    public void error(String object) {
        Џ џ2 = object2;
        Object object2 = object;
        object = џ2;
        Logger logger = ((Џ)object).ђ;
        Logger.error((String)((String)object2));
    }

    public Џ(org.rusherhack.core.logging.Logger iLog) {
        Џ џ2 = iLog2;
        ILog iLog2 = iLog;
        iLog = џ2;
        ((Џ)iLog).ї = iLog2;
        ILog iLog3 = iLog2;
        ILog iLog4 = iLog;
        G.ʅ(() -> Џ.lambda$wrap$0((Џ)iLog4, (org.rusherhack.core.logging.Logger)iLog3));
    }

    @Override
    public void debug(String object) {
        Џ џ2 = object2;
        Object object2 = object;
        object = џ2;
        Logger logger = ((Џ)object).ђ;
        Logger.debug((String)((String)object2));
    }

    @Override
    public void info(String object) {
        Џ џ2 = object2;
        Object object2 = object;
        object = џ2;
        Logger logger = ((Џ)object).ђ;
        Logger.info((String)((String)object2));
    }

    public ILogger à() {
        org.rusherhack.core.logging.Logger logger = this.ї;
        return org.rusherhack.core.logging.Logger.getParent();
    }

    @Override
    public void warn(String object) {
        Џ џ2 = object2;
        Object object2 = object;
        object = џ2;
        Logger logger = ((Џ)object).ђ;
        Logger.warn((String)((String)object2));
    }

    private static /* synthetic */ void lambda$wrap$0(Џ џ2, org.rusherhack.core.logging.Logger logger) {
        џ2.lambda$new$0(logger);
    }
}

