/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import org.newsclub.net.unix.AFDatagramChannel;
import org.newsclub.net.unix.AFDatagramSocket;
import org.newsclub.net.unix.AFServerSocket;
import org.newsclub.net.unix.AFServerSocketChannel;
import org.newsclub.net.unix.AFSocket;
import org.newsclub.net.unix.AFSocketAddress;
import org.newsclub.net.unix.AFSocketChannel;

public abstract class AFAddressFamilyConfig<A extends AFSocketAddress> {
    public abstract Class<? extends AFSocket<A>> socketClass();

    public abstract AFSocket.Constructor<A> socketConstructor();

    public abstract Class<? extends AFServerSocket<A>> serverSocketClass();

    public abstract AFServerSocket.Constructor<A> serverSocketConstructor();

    public abstract Class<? extends AFSocketChannel<A>> socketChannelClass();

    public abstract Class<? extends AFServerSocketChannel<A>> serverSocketChannelClass();

    public abstract Class<? extends AFDatagramSocket<A>> datagramSocketClass();

    public abstract AFDatagramSocket.Constructor<A> datagramSocketConstructor();

    public abstract Class<? extends AFDatagramChannel<A>> datagramChannelClass();
}

