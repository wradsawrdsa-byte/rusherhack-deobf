/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import java.net.SocketAddress;
import java.util.function.Supplier;
import org.newsclub.net.unix.AFUNIXSocketAddress;

public final class SocketAddressUtil {
    private SocketAddressUtil() {
        throw new IllegalStateException("No instances");
    }

    public static Supplier<AFUNIXSocketAddress> supplyAFUNIXSocketAddress(SocketAddress address) {
        return null;
    }
}

