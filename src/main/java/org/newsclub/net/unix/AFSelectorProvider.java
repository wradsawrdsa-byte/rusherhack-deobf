/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.eclipse.jdt.annotation.NonNull
 */
package org.newsclub.net.unix;

import java.io.IOException;
import java.net.ProtocolFamily;
import java.net.SocketAddress;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SocketChannel;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import org.newsclub.net.unix.AFAddressFamily;
import org.newsclub.net.unix.AFDatagramChannel;
import org.newsclub.net.unix.AFDatagramSocket;
import org.newsclub.net.unix.AFPipe;
import org.newsclub.net.unix.AFSelector;
import org.newsclub.net.unix.AFServerSocketChannel;
import org.newsclub.net.unix.AFSocket;
import org.newsclub.net.unix.AFSocketAddress;
import org.newsclub.net.unix.AFSocketChannel;
import org.newsclub.net.unix.AFSocketPair;
import org.newsclub.net.unix.AFSomeSocket;
import org.newsclub.net.unix.NativeUnixSocket;

public abstract class AFSelectorProvider<A extends AFSocketAddress>
extends SelectorProvider {
    protected AFSelectorProvider() {
    }

    private AFPipe newPipe(boolean selectable) throws IOException {
        return new AFPipe(this, selectable);
    }

    protected abstract <Y extends AFSomeSocket> AFSocketPair<Y> newSocketPair(Y var1, Y var2);

    protected abstract AFSocket<A> newSocket() throws IOException;

    protected abstract ProtocolFamily protocolFamily();

    protected abstract AFAddressFamily< A> addressFamily();

    protected final int domainId() {
        return this.addressFamily().getDomain();
    }

    public AFSocketPair<? extends AFSocketChannel<A>> openSocketChannelPair() throws IOException {
        SocketChannel s1 = this.openSocketChannel();
        SocketChannel s2 = this.openSocketChannel();
        NativeUnixSocket.socketPair(this.domainId(), 1, ((AFSocketChannel)s1).getAFCore().fd, ((AFSocketChannel)s2).getAFCore().fd);
        ((AFSocket)((AFSocketChannel)s1).socket()).internalDummyConnect();
        ((AFSocket)((AFSocketChannel)s2).socket()).internalDummyConnect();
        return this.newSocketPair(s1, s2);
    }

    public AFSocketPair<? extends AFDatagramChannel<A>> openDatagramChannelPair() throws IOException {
        ProtocolFamily pf = this.protocolFamily();
        DatagramChannel s1 = this.openDatagramChannel(pf);
        DatagramChannel s2 = this.openDatagramChannel(pf);
        NativeUnixSocket.socketPair(this.domainId(), 1, ((AFDatagramChannel)s1).getAFCore().fd, ((AFDatagramChannel)s2).getAFCore().fd);
        ((AFDatagramSocket)((AFDatagramChannel)s1).socket()).internalDummyBind();
        ((AFDatagramSocket)((AFDatagramChannel)s2).socket()).internalDummyBind();
        ((AFDatagramSocket)((AFDatagramChannel)s1).socket()).internalDummyConnect();
        ((AFDatagramSocket)((AFDatagramChannel)s2).socket()).internalDummyConnect();
        return this.newSocketPair(s1, s2);
    }

    @Override
    public abstract AFDatagramChannel<A> openDatagramChannel() throws IOException;

    @Override
    public AFDatagramChannel<A> openDatagramChannel(ProtocolFamily family) throws IOException {
        if (!this.protocolFamily().name().equals(family.name())) {
            throw new UnsupportedOperationException("Unsupported protocol family");
        }
        return this.openDatagramChannel();
    }

    @Override
    public final AFPipe openPipe() throws IOException {
        return this.newPipe(false);
    }

    final AFPipe openSelectablePipe() throws IOException {
        return this.newPipe(true);
    }

    @Override
    public final AbstractSelector openSelector() throws IOException {
        return new AFSelector(this);
    }

    @Override
    public abstract AFServerSocketChannel<A> openServerSocketChannel() throws IOException;

    public abstract AFServerSocketChannel<A> openServerSocketChannel(SocketAddress var1) throws IOException;

    @Override
    public AFSocketChannel<A> openSocketChannel() throws IOException {
        return this.newSocket().getChannel();
    }

    public abstract AFSocketChannel<A> openSocketChannel(SocketAddress var1) throws IOException;
}

