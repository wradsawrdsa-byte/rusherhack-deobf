/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.kohlschutter.annotations.compiletime.SuppressFBWarnings
 *  org.eclipse.jdt.annotation.NonNull
 */
package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import org.eclipse.jdt.annotation.NonNull;
import org.newsclub.net.unix.AFAddressFamily;
import org.newsclub.net.unix.AFAddressFamilyConfig;
import org.newsclub.net.unix.AFDatagramSocket;
import org.newsclub.net.unix.AFSYSTEMSocketAddress;
import org.newsclub.net.unix.AFServerSocket;
import org.newsclub.net.unix.AFSocket;
import org.newsclub.net.unix.AFSocketAddress;
import org.newsclub.net.unix.AFSocketCapability;
import org.newsclub.net.unix.AFTIPCSocketAddress;
import org.newsclub.net.unix.AFUNIXSocketAddress;
import org.newsclub.net.unix.AFVSOCKSocketAddress;
import org.newsclub.net.unix.FileDescriptorAccess;
import org.newsclub.net.unix.NativeUnixSocket;
import org.newsclub.net.unix.RAFChannelProvider;
import org.newsclub.net.unix.Unsafe;

public final class FileDescriptorCast
implements FileDescriptorAccess {
    private static final Map<Class<?>, CastingProviderMap> PRIMARY_TYPE_PROVIDERS_MAP = Collections.synchronizedMap(new HashMap());
    private static final Function<FileDescriptor, FileInputStream> FD_IS_PROVIDER = System.getProperty("osv.version") != null ? x$0 -> new LenientFileInputStream((FileDescriptor)x$0, null) : FileInputStream::new;
    private static final CastingProviderMap GLOBAL_PROVIDERS_FINAL = new CastingProviderMap(){

        @Override
        public void addProviders() {
            this.addProvider(FileDescriptor.class, new CastingProvider<FileDescriptor>(){

                @Override
                public FileDescriptor provideAs(FileDescriptorCast fdc, Class<? super FileDescriptor> desiredType) throws IOException {
                    return fdc.getFileDescriptor();
                }
            });
        }
    };
    private static final CastingProviderMap GLOBAL_PROVIDERS = new CastingProviderMap(){

        @Override
        public void addProviders() {
            this.addProvider(WritableByteChannel.class, new CastingProvider<WritableByteChannel>(){

                @Override
                public WritableByteChannel provideAs(FileDescriptorCast fdc, Class<? super WritableByteChannel> desiredType) throws IOException {
                    return new FileOutputStream(fdc.getFileDescriptor()).getChannel();
                }
            });
            this.addProvider(ReadableByteChannel.class, new CastingProvider<ReadableByteChannel>(){

                @Override
                public ReadableByteChannel provideAs(FileDescriptorCast fdc, Class<? super ReadableByteChannel> desiredType) throws IOException {
                    return ((FileInputStream)FileDescriptorCast.access$000().apply(fdc.getFileDescriptor())).getChannel();
                }
            });
            this.addProvider(FileChannel.class, new CastingProvider<FileChannel>(){

                @Override
                public FileChannel provideAs(FileDescriptorCast fdc, Class<? super FileChannel> desiredType) throws IOException {
                    return RAFChannelProvider.getFileChannel(fdc.getFileDescriptor());
                }
            });
            this.addProvider(FileOutputStream.class, new CastingProvider<FileOutputStream>(){

                @Override
                public FileOutputStream provideAs(FileDescriptorCast fdc, Class<? super FileOutputStream> desiredType) throws IOException {
                    return new FileOutputStream(fdc.getFileDescriptor());
                }
            });
            this.addProvider(FileInputStream.class, new CastingProvider<FileInputStream>(){

                @Override
                public FileInputStream provideAs(FileDescriptorCast fdc, Class<? super FileInputStream> desiredType) throws IOException {
                    return (FileInputStream)FileDescriptorCast.access$000().apply(fdc.getFileDescriptor());
                }
            });
            this.addProvider(FileDescriptor.class, new CastingProvider<FileDescriptor>(){

                @Override
                public FileDescriptor provideAs(FileDescriptorCast fdc, Class<? super FileDescriptor> desiredType) throws IOException {
                    return fdc.getFileDescriptor();
                }
            });
            this.addProvider(Integer.class, new CastingProvider<Integer>(){

                @Override
                public Integer provideAs(FileDescriptorCast fdc, Class<? super Integer> desiredType) throws IOException {
                    int val;
                    FileDescriptor fd = fdc.getFileDescriptor();
                    int n = val = fd.valid() ? NativeUnixSocket.getFD(fd) : -1;
                    if (val == -1) {
                        throw new IOException("Not a valid file descriptor");
                    }
                    return val;
                }
            });
            if (AFSocket.supports(AFSocketCapability.CAPABILITY_FD_AS_REDIRECT)) {
                this.addProvider(ProcessBuilder.Redirect.class, new CastingProvider<ProcessBuilder.Redirect>(){

                    @Override
                    public ProcessBuilder.Redirect provideAs(FileDescriptorCast fdc, Class<? super ProcessBuilder.Redirect> desiredType) throws IOException {
                        ProcessBuilder.Redirect red = NativeUnixSocket.initRedirect(fdc.getFileDescriptor());
                        if (red == null) {
                            throw new ClassCastException("Cannot access file descriptor as " + desiredType);
                        }
                        return red;
                    }
                });
            }
        }
    };
    private static final int FD_IN = FileDescriptorCast.getFdIfPossible(FileDescriptor.in);
    private static final int FD_OUT = FileDescriptorCast.getFdIfPossible(FileDescriptor.out);
    private static final int FD_ERR = FileDescriptorCast.getFdIfPossible(FileDescriptor.err);
    private final FileDescriptor fdObj;
    private int localPort = 0;
    private int remotePort = 0;
    private final CastingProviderMap cpm;

    private FileDescriptorCast(FileDescriptor fdObj, CastingProviderMap cpm) {
        this.fdObj = Objects.requireNonNull(fdObj);
        this.cpm = Objects.requireNonNull(cpm);
    }

    private static int getFdIfPossible(FileDescriptor fileDescriptor) {
        if (!NativeUnixSocket.isLoaded()) {
            return -1;
        }
        try {
            if (!fileDescriptor.valid()) {
                return -1;
            }
            return NativeUnixSocket.getFD(fileDescriptor);
        }
        catch (IOException iOException) {
            return -1;
        }
    }

    private static void registerCastingProviders(Class<?> primaryType, CastingProviderMap cpm) {
        Objects.requireNonNull(primaryType);
        CastingProviderMap prev = PRIMARY_TYPE_PROVIDERS_MAP.put(primaryType, cpm);
        if (prev != null) {
            PRIMARY_TYPE_PROVIDERS_MAP.put(primaryType, prev);
            throw new IllegalStateException("Already registered: " + primaryType);
        }
    }

    public static <A extends AFSocketAddress> void registerCastingProviders(final AFAddressFamilyConfig<A> config) {
        final Class<AFSocket<A>> socketClass = config.socketClass();
        final Class<AFDatagramSocket<A>> datagramSocketClass = config.datagramSocketClass();
        FileDescriptorCast.registerCastingProviders(socketClass, new CastingProviderMap(){

            @Override
            public void addProviders() {
                this.addProviders(FileDescriptorCast.access$100());
                AFAddressFamilyConfig aFAddressFamilyConfig = config;
                CastingProvider<AFSocket> cpSocket = (fdc, desiredType) -> AFSocket.newInstance(aFAddressFamilyConfig.socketConstructor(), null, fdc.getFileDescriptor(), FileDescriptorCast.access$200(fdc), FileDescriptorCast.access$300(fdc));
                AFAddressFamilyConfig aFAddressFamilyConfig2 = config;
                CastingProvider<AFServerSocket> cpServerSocket = (fdc, desiredType) -> AFServerSocket.newInstance(aFAddressFamilyConfig2.serverSocketConstructor(), fdc.getFileDescriptor(), FileDescriptorCast.access$200(fdc), FileDescriptorCast.access$300(fdc));
                this.addProvider(socketClass, cpSocket);
                this.addProvider(config.serverSocketClass(), cpServerSocket);
                CastingProvider<AFSocket> castingProvider = cpSocket;
                this.addProvider(config.socketChannelClass(), (fdc, desiredType) -> castingProvider.provideAs(fdc, AFSocket.class).getChannel());
                CastingProvider<AFServerSocket> castingProvider2 = cpServerSocket;
                this.addProvider(config.serverSocketChannelClass(), (fdc, desiredType) -> castingProvider2.provideAs(fdc, AFServerSocket.class).getChannel());
            }
        });
        FileDescriptorCast.registerCastingProviders(datagramSocketClass, new CastingProviderMap(){

            @Override
            public void addProviders() {
                this.addProviders(FileDescriptorCast.access$100());
                AFAddressFamilyConfig aFAddressFamilyConfig = config;
                CastingProvider<AFDatagramSocket> cpDatagramSocket = (fdc, desiredType) -> AFDatagramSocket.newInstance(aFAddressFamilyConfig.datagramSocketConstructor(), fdc.getFileDescriptor(), FileDescriptorCast.access$200(fdc), FileDescriptorCast.access$300(fdc));
                this.addProvider(datagramSocketClass, cpDatagramSocket);
                CastingProvider<AFDatagramSocket> castingProvider = cpDatagramSocket;
                this.addProvider(config.datagramChannelClass(), (fdc, desiredType) -> castingProvider.provideAs(fdc, AFDatagramSocket.class).getChannel());
            }
        });
    }

    public static FileDescriptorCast using(FileDescriptor fdObj) throws IOException {
        Class<Object> primaryType;
        if (!fdObj.valid()) {
            throw new IOException("Not a valid file descriptor");
        }
        Class<?> clazz = primaryType = NativeUnixSocket.isLoaded() ? NativeUnixSocket.primaryType(fdObj) : null;
        if (primaryType == null) {
            primaryType = FileDescriptor.class;
        }
        FileDescriptorCast.triggerInit();
        CastingProviderMap map = PRIMARY_TYPE_PROVIDERS_MAP.get(primaryType);
        return new FileDescriptorCast(fdObj, map == null ? GLOBAL_PROVIDERS : map);
    }

    @Unsafe
    public static FileDescriptorCast unsafeUsing(int fd) throws IOException {
        int check;
        AFSocket.ensureUnsafeSupported();
        if (fd == -1) {
            throw new IOException("Not a valid file descriptor");
        }
        FileDescriptor fdObj = fd == FD_IN ? FileDescriptor.in : (fd == FD_OUT ? FileDescriptor.out : (fd == FD_ERR ? FileDescriptor.err : null));
        if (fdObj != null && fd == (check = FileDescriptorCast.getFdIfPossible(fdObj))) {
            return FileDescriptorCast.using(fdObj);
        }
        fdObj = new FileDescriptor();
        NativeUnixSocket.initFD(fdObj, fd);
        return FileDescriptorCast.using(fdObj);
    }

    private static void triggerInit() {
        for (AFAddressFamily family : new AFAddressFamily[]{AFUNIXSocketAddress.addressFamily(), AFTIPCSocketAddress.addressFamily(), AFVSOCKSocketAddress.addressFamily(), AFSYSTEMSocketAddress.addressFamily()}) {
            Objects.requireNonNull(family.getClass());
        }
    }

    public FileDescriptorCast withLocalPort(int port) {
        if (port < 0) {
            throw new IllegalArgumentException();
        }
        this.localPort = port;
        return this;
    }

    public FileDescriptorCast withRemotePort(int port) {
        if (port < 0) {
            throw new IllegalArgumentException();
        }
        this.remotePort = port;
        return this;
    }

    public <K> @NonNull K as(Class<K> desiredType) throws IOException {
        Objects.requireNonNull(desiredType);
        CastingProvider<K> provider = this.cpm.get(desiredType);
        if (provider != null) {
            K obj = desiredType.cast(provider.provideAs(this, desiredType));
            Objects.requireNonNull(obj);
            return obj;
        }
        throw new ClassCastException("Cannot access file descriptor as " + desiredType);
    }

    public boolean isAvailable(Class<?> desiredType) throws IOException {
        return CastingProviderMap.access$500(this.cpm).containsKey(desiredType);
    }

    public Set<Class<?>> availableTypes() {
        return CastingProviderMap.access$600(this.cpm);
    }

    @Override
    @SuppressFBWarnings(value={"EI_EXPOSE_REP"})
    public FileDescriptor getFileDescriptor() {
        return this.fdObj;
    }

    public static Function access$000() {
        return FD_IS_PROVIDER;
    }

    public static CastingProviderMap access$100() {
        return GLOBAL_PROVIDERS;
    }

    public static int access$200(FileDescriptorCast fileDescriptorCast) {
        return fileDescriptorCast.localPort;
    }

    public static int access$300(FileDescriptorCast fileDescriptorCast) {
        return fileDescriptorCast.remotePort;
    }

    public static CastingProviderMap access$400() {
        return GLOBAL_PROVIDERS_FINAL;
    }

    private static abstract class CastingProviderMap {
        private final Map<Class<?>, CastingProvider<?>> providers = new HashMap();
        private final Set<Class<?>> classes = Collections.unmodifiableSet(this.providers.keySet());

        public CastingProviderMap() {
            this.addProviders();
            this.addProviders(FileDescriptorCast.access$400());
        }

        public abstract void addProviders();

        public final <T> void addProvider(Class<T> type, CastingProvider<?> cp) {
            Objects.requireNonNull(type);
            this.addProvider0(type, cp);
        }

        private void addProvider0(Class<?> type, CastingProvider<?> cp) {
            if (this.providers.put(type, cp) != cp) {
                for (Class<?> cl : type.getInterfaces()) {
                    this.addProvider0(cl, cp);
                }
                Class<?> scl = type.getSuperclass();
                if (scl != null) {
                    this.addProvider0(scl, cp);
                }
            }
        }

        public final void addProviders(CastingProviderMap other) {
            if (other == null || other == this) {
                return;
            }
            this.providers.putAll(other.providers);
        }

        public <T> CastingProvider<? extends T> get(Class<T> desiredType) {
            return this.providers.get(desiredType);
        }

        public static Map access$500(CastingProviderMap castingProviderMap) {
            return castingProviderMap.providers;
        }

        public static Set access$600(CastingProviderMap castingProviderMap) {
            return castingProviderMap.classes;
        }
    }

    @FunctionalInterface
    private static interface CastingProvider<T> {
        public T provideAs(FileDescriptorCast var1, Class<? super T> var2) throws IOException;
    }

    private static final class LenientFileInputStream
    extends FileInputStream {
        private LenientFileInputStream(FileDescriptor fdObj) {
            super(fdObj);
        }

        @Override
        public int available() throws IOException {
            try {
                return super.available();
            }
            catch (IOException e) {
                String msg = e.getMessage();
                if ("Invalid seek".equals(msg)) {
                    return 0;
                }
                throw e;
            }
        }

        public LenientFileInputStream(FileDescriptor x0, 1 x1) {
            this(x0);
        }
    }
}

