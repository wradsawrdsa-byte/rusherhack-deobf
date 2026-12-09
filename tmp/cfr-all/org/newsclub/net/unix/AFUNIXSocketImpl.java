/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketException;
import org.newsclub.net.unix.AFSocketImpl;
import org.newsclub.net.unix.AFUNIXSocketAddress;
import org.newsclub.net.unix.AFUNIXSocketCredentials;
import org.newsclub.net.unix.NativeUnixSocket;

public class AFUNIXSocketImpl
extends AFSocketImpl<AFUNIXSocketAddress> {
    public AFUNIXSocketImpl(FileDescriptor fdObj) {
        super(AFUNIXSocketAddress.AF_UNIX, fdObj);
    }

    public AFUNIXSocketCredentials getPeerCredentials() throws IOException {
        return NativeUnixSocket.peerCredentials(this.fd, new AFUNIXSocketCredentials());
    }

    public final FileDescriptor[] getReceivedFileDescriptors() {
        return this.ancillaryDataSupport.getReceivedFileDescriptors();
    }

    public final void clearReceivedFileDescriptors() {
        this.ancillaryDataSupport.clearReceivedFileDescriptors();
    }

    public final void receiveFileDescriptors(int[] fds) throws IOException {
        this.ancillaryDataSupport.receiveFileDescriptors(fds);
    }

    public final void setOutboundFileDescriptors(FileDescriptor ... fdescs) throws IOException {
        this.ancillaryDataSupport.setOutboundFileDescriptors(fdescs);
    }

    public final boolean hasOutboundFileDescriptors() {
        return this.ancillaryDataSupport.hasOutboundFileDescriptors();
    }

    public static final class Lenient
    extends AFUNIXSocketImpl {
        public Lenient(FileDescriptor fdObj) throws SocketException {
            super(fdObj);
        }

        @Override
        public void setOption(int optID, Object value) throws SocketException {
            super.setOptionLenient(optID, value);
        }

        @Override
        public Object getOption(int optID) throws SocketException {
            return super.getOptionLenient(optID);
        }
    }
}

