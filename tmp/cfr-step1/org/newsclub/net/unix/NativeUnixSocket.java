/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.kohlschutter.annotations.compiletime.ExcludeFromCodeCoverageGeneratedReport
 *  com.kohlschutter.annotations.compiletime.SuppressFBWarnings
 */
package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.ExcludeFromCodeCoverageGeneratedReport;
import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.spi.AbstractSelectableChannel;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import org.newsclub.net.unix.AFAddressFamily;
import org.newsclub.net.unix.AFSelector;
import org.newsclub.net.unix.AFSocketImpl;
import org.newsclub.net.unix.AFUNIXSocketCredentials;
import org.newsclub.net.unix.AddressUnavailableSocketException;
import org.newsclub.net.unix.AncillaryDataSupport;
import org.newsclub.net.unix.InvalidArgumentSocketException;
import org.newsclub.net.unix.NativeLibraryLoader;
import org.newsclub.net.unix.NoSuchDeviceSocketException;
import org.newsclub.net.unix.OperationNotSupportedSocketException;
import org.newsclub.net.unix.StackTraceUtil;

public final class NativeUnixSocket {
    private static final CompletableFuture<Boolean> LOADED = new CompletableFuture();
    public static final int DOMAIN_UNIX = 1;
    public static final int DOMAIN_TIPC = 30;
    public static final int DOMAIN_VSOCK = 40;
    public static final int DOMAIN_SYSTEM = 32;
    public static final int SOCK_STREAM = 1;
    public static final int SOCK_DGRAM = 2;
    public static final int SOCK_RAW = 3;
    public static final int SOCK_RDM = 4;
    public static final int SOCK_SEQPACKET = 5;
    public static final int OPT_LOOKUP_SENDER = 1;
    public static final int OPT_PEEK = 2;
    public static final int OPT_NON_BLOCKING = 4;
    public static final int OPT_NON_SOCKET = 8;
    public static final int OPT_DGRAM_MODE = 16;
    public static final int BIND_OPT_REUSE = 1;
    public static final int SOCKETSTATUS_INVALID = -1;
    public static final int SOCKETSTATUS_UNKNOWN = 0;
    public static final int SOCKETSTATUS_BOUND = 1;
    public static final int SOCKETSTATUS_CONNECTED = 2;
    private static Throwable initError = null;

    @ExcludeFromCodeCoverageGeneratedReport(reason="unreachable")
    private NativeUnixSocket() {
        throw new UnsupportedOperationException("No instances");
    }

    public static boolean isLoaded() {
        boolean loadSuccessful;
        try {
            loadSuccessful = LOADED.get();
        }
        catch (InterruptedException | ExecutionException e) {
            loadSuccessful = false;
        }
        return loadSuccessful;
    }

    public static void ensureSupported() throws UnsupportedOperationException {
        if (!NativeUnixSocket.isLoaded()) {
            throw NativeUnixSocket.unsupportedException();
        }
    }

    public static UnsupportedOperationException unsupportedException() {
        if (!NativeUnixSocket.isLoaded()) {
            return (UnsupportedOperationException)new UnsupportedOperationException("junixsocket may not be fully supported on this platform").initCause(initError);
        }
        return null;
    }

    public static Throwable retrieveInitError() {
        return initError;
    }

    public static void initPre() {
        NativeUnixSocket.tryResolveClass(AbstractSelectableChannel.class.getName());
        NativeUnixSocket.tryResolveClass("java.lang.ProcessBuilder$RedirectPipeImpl");
        NativeUnixSocket.tryResolveClass(InetSocketAddress.class.getName());
        NativeUnixSocket.tryResolveClass(OperationNotSupportedSocketException.class.getName());
        NativeUnixSocket.tryResolveClass(InvalidArgumentSocketException.class.getName());
        NativeUnixSocket.tryResolveClass(AddressUnavailableSocketException.class.getName());
        NativeUnixSocket.tryResolveClass(NoSuchDeviceSocketException.class.getName());
    }

    private static void tryResolveClass(String className) {
        try {
            Class.forName(className);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @SuppressFBWarnings(value={"THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"})
    public static native void init() throws Exception;

    @SuppressFBWarnings(value={"THROWS_METHOD_THROWS_CLAUSE_BASIC_EXCEPTION"})
    public static native void destroy() throws Exception;

    public static native void noop();

    public static native int capabilities();

    public static native byte[] sockname(int var0, FileDescriptor var1, boolean var2);

    public static native long bind(ByteBuffer var0, int var1, FileDescriptor var2, int var3) throws IOException;

    public static native void listen(FileDescriptor var0, int var1) throws IOException;

    public static native boolean accept(ByteBuffer var0, int var1, FileDescriptor var2, FileDescriptor var3, long var4, int var6) throws IOException;

    public static native boolean connect(ByteBuffer var0, int var1, FileDescriptor var2, long var3) throws IOException;

    public static native boolean finishConnect(FileDescriptor var0) throws IOException;

    public static native void disconnect(FileDescriptor var0) throws IOException;

    public static native int socketStatus(FileDescriptor var0) throws IOException;

    public static native Class<?> primaryType(FileDescriptor var0) throws IOException;

    public static native int read(FileDescriptor var0, byte[] var1, int var2, int var3, int var4, AncillaryDataSupport var5, int var6) throws IOException;

    public static native int write(FileDescriptor var0, byte[] var1, int var2, int var3, int var4, AncillaryDataSupport var5) throws IOException;

    public static native int receive(FileDescriptor var0, ByteBuffer var1, int var2, int var3, ByteBuffer var4, int var5, AncillaryDataSupport var6, int var7) throws IOException;

    public static native int send(FileDescriptor var0, ByteBuffer var1, int var2, int var3, ByteBuffer var4, int var5, int var6, AncillaryDataSupport var7) throws IOException;

    public static native void close(FileDescriptor var0) throws IOException;

    public static native void shutdown(FileDescriptor var0, int var1) throws IOException;

    public static native int getSocketOptionInt(FileDescriptor var0, int var1) throws IOException;

    public static native void setSocketOptionInt(FileDescriptor var0, int var1, int var2) throws IOException;

    public static native <T> T getSocketOption(FileDescriptor var0, int var1, int var2, Class<T> var3) throws IOException;

    public static native void setSocketOption(FileDescriptor var0, int var1, int var2, Object var3) throws IOException;

    public static native int available(FileDescriptor var0, ByteBuffer var1) throws IOException;

    public static native AFUNIXSocketCredentials peerCredentials(FileDescriptor var0, AFUNIXSocketCredentials var1) throws IOException;

    public static native void initServerImpl(ServerSocket var0, AFSocketImpl<?> var1) throws IOException;

    public static native void createSocket(FileDescriptor var0, int var1, int var2) throws IOException;

    public static native void setPort(SocketAddress var0, int var1);

    public static native void initFD(FileDescriptor var0, int var1) throws IOException;

    public static native int getFD(FileDescriptor var0) throws IOException;

    public static native void copyFileDescriptor(FileDescriptor var0, FileDescriptor var1) throws IOException;

    public static native void attachCloseable(FileDescriptor var0, Closeable var1) throws SocketException;

    public static native int maxAddressLength();

    public static native int sockAddrLength(int var0);

    public static native int ancillaryBufMinLen();

    public static native byte[] sockAddrToBytes(int var0, ByteBuffer var1);

    public static native int bytesToSockAddr(int var0, ByteBuffer var1, byte[] var2);

    @SuppressFBWarnings(value={"THROWS_METHOD_THROWS_RUNTIMEEXCEPTION"})
    public static void setPort1(SocketAddress addr, int port) throws SocketException {
        if (port < 0) {
            throw new IllegalArgumentException("port out of range:" + port);
        }
        try {
            NativeUnixSocket.setPort(addr, port);
        }
        catch (RuntimeException e) {
            throw e;
        }
        catch (Exception e) {
            throw (SocketException)new SocketException("Could not set port").initCause(e);
        }
    }

    public static native Socket currentRMISocket();

    public static native boolean initPipe(FileDescriptor var0, FileDescriptor var1, boolean var2) throws IOException;

    public static native int poll(AFSelector.PollFd var0, int var1) throws IOException;

    public static native void configureBlocking(FileDescriptor var0, boolean var1) throws IOException;

    public static native void socketPair(int var0, int var1, FileDescriptor var2, FileDescriptor var3);

    public static native ProcessBuilder.Redirect initRedirect(FileDescriptor var0);

    public static native void deregisterSelectionKey(AbstractSelectableChannel var0, SelectionKey var1);

    public static native byte[] tipcGetNodeId(int var0) throws IOException;

    public static native byte[] tipcGetLinkName(int var0, int var1) throws IOException;

    public static native int sockAddrNativeDataOffset();

    public static native int sockAddrNativeFamilyOffset();

    public static native int sockTypeToNative(int var0) throws IOException;

    public static native int vsockGetLocalCID() throws IOException;

    public static native int systemResolveCtlId(FileDescriptor var0, String var1) throws IOException;

    public static void setLoaded(boolean successful) {
        LOADED.complete(successful);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static {
        boolean loadSuccessful = false;
        try (NativeLibraryLoader nll = new NativeLibraryLoader();){
            nll.loadLibrary();
            loadSuccessful = true;
        }
        catch (Error | RuntimeException e) {
            initError = e;
            StackTraceUtil.printStackTraceSevere(e);
        }
        finally {
            NativeUnixSocket.setLoaded(loadSuccessful);
        }
        AFAddressFamily.registerAddressFamily("un", 1, "org.newsclub.net.unix.AFUNIXSocketAddress");
        AFAddressFamily.registerAddressFamily("tipc", 30, "org.newsclub.net.unix.AFTIPCSocketAddress");
        AFAddressFamily.registerAddressFamily("vsock", 40, "org.newsclub.net.unix.AFVSOCKSocketAddress");
        AFAddressFamily.registerAddressFamily("system", 32, "org.newsclub.net.unix.AFSYSTEMSocketAddress");
    }
}

