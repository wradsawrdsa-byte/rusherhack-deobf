/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import java.net.DatagramSocketImpl;

public abstract class DatagramSocketImplShim
extends DatagramSocketImpl {
    @Deprecated
    public final void finalize() {
        try {
            this.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

