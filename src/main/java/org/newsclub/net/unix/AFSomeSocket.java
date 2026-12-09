/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.eclipse.jdt.annotation.Nullable
 */
package org.newsclub.net.unix;

import java.io.Closeable;
import java.net.SocketAddress;
import org.newsclub.net.unix.FileDescriptorAccess;

public interface AFSomeSocket
extends Closeable,
FileDescriptorAccess {
    public  SocketAddress getLocalSocketAddress();

    public  SocketAddress getRemoteSocketAddress();
}

