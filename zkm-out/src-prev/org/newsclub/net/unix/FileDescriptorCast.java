package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ProcessBuilder.Redirect;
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

public final class FileDescriptorCast implements FileDescriptorAccess {
   private static final Map<Class<?>, FileDescriptorCast.CastingProviderMap> PRIMARY_TYPE_PROVIDERS_MAP = Collections.synchronizedMap(new HashMap<>());
   private static final Function<FileDescriptor, FileInputStream> FD_IS_PROVIDER = System.getProperty("osv.version") != null
      ? x$0 -> new FileDescriptorCast.LenientFileInputStream(x$0)
      : FileInputStream::new;
   private static final FileDescriptorCast.CastingProviderMap GLOBAL_PROVIDERS_FINAL = new FileDescriptorCast.CastingProviderMap() {
      @Override
      public void addProviders() {
         this.addProvider(FileDescriptor.class, new FileDescriptorCast.CastingProvider<FileDescriptor>() {
            public FileDescriptor provideAs(FileDescriptorCast fdc, Class<? super FileDescriptor> desiredType) throws IOException {
               return fdc.getFileDescriptor();
            }
         });
      }
   };
   private static final FileDescriptorCast.CastingProviderMap GLOBAL_PROVIDERS = new FileDescriptorCast.CastingProviderMap() {
      @Override
      public void addProviders() {
         this.addProvider(WritableByteChannel.class, new FileDescriptorCast.CastingProvider<WritableByteChannel>() {
            public WritableByteChannel provideAs(FileDescriptorCast fdc, Class<? super WritableByteChannel> desiredType) throws IOException {
               return new FileOutputStream(fdc.getFileDescriptor()).getChannel();
            }
         });
         this.addProvider(ReadableByteChannel.class, new FileDescriptorCast.CastingProvider<ReadableByteChannel>() {
            public ReadableByteChannel provideAs(FileDescriptorCast fdc, Class<? super ReadableByteChannel> desiredType) throws IOException {
               return ((FileInputStream)FileDescriptorCast.access$000().apply(fdc.getFileDescriptor())).getChannel();
            }
         });
         this.addProvider(FileChannel.class, new FileDescriptorCast.CastingProvider<FileChannel>() {
            public FileChannel provideAs(FileDescriptorCast fdc, Class<? super FileChannel> desiredType) throws IOException {
               return RAFChannelProvider.getFileChannel(fdc.getFileDescriptor());
            }
         });
         this.addProvider(FileOutputStream.class, new FileDescriptorCast.CastingProvider<FileOutputStream>() {
            public FileOutputStream provideAs(FileDescriptorCast fdc, Class<? super FileOutputStream> desiredType) throws IOException {
               return new FileOutputStream(fdc.getFileDescriptor());
            }
         });
         this.addProvider(FileInputStream.class, new FileDescriptorCast.CastingProvider<FileInputStream>() {
            public FileInputStream provideAs(FileDescriptorCast fdc, Class<? super FileInputStream> desiredType) throws IOException {
               return (FileInputStream)FileDescriptorCast.access$000().apply(fdc.getFileDescriptor());
            }
         });
         this.addProvider(FileDescriptor.class, new FileDescriptorCast.CastingProvider<FileDescriptor>() {
            public FileDescriptor provideAs(FileDescriptorCast fdc, Class<? super FileDescriptor> desiredType) throws IOException {
               return fdc.getFileDescriptor();
            }
         });
         this.addProvider(Integer.class, new FileDescriptorCast.CastingProvider<Integer>() {
            public Integer provideAs(FileDescriptorCast fdc, Class<? super Integer> desiredType) throws IOException {
               FileDescriptor fd = fdc.getFileDescriptor();
               int val = fd.valid() ? NativeUnixSocket.getFD(fd) : -1;
               if (val == -1) {
                  throw new IOException("Not a valid file descriptor");
               } else {
                  return val;
               }
            }
         });
         if (AFSocket.supports(AFSocketCapability.CAPABILITY_FD_AS_REDIRECT)) {
            this.addProvider(Redirect.class, new FileDescriptorCast.CastingProvider<Redirect>() {
               public Redirect provideAs(FileDescriptorCast fdc, Class<? super Redirect> desiredType) throws IOException {
                  Redirect red = NativeUnixSocket.initRedirect(fdc.getFileDescriptor());
                  if (red == null) {
                     throw new ClassCastException("Cannot access file descriptor as " + desiredType);
                  } else {
                     return red;
                  }
               }
            });
         }
      }
   };
   private static final int FD_IN = getFdIfPossible(FileDescriptor.in);
   private static final int FD_OUT = getFdIfPossible(FileDescriptor.out);
   private static final int FD_ERR = getFdIfPossible(FileDescriptor.err);
   private final FileDescriptor fdObj;
   private int localPort = 0;
   private int remotePort = 0;
   private final FileDescriptorCast.CastingProviderMap cpm;

   private FileDescriptorCast(FileDescriptor fdObj, FileDescriptorCast.CastingProviderMap cpm) {
      this.fdObj = Objects.requireNonNull(fdObj);
      this.cpm = Objects.requireNonNull(cpm);
   }

   private static int getFdIfPossible(FileDescriptor var0) {
      if (!NativeUnixSocket.isLoaded()) {
         return -1;
      }

      try {
         return !var0.valid() ? -1 : NativeUnixSocket.getFD(var0);
      } catch (IOException var2) {
         return -1;
      }
   }

   private static void registerCastingProviders(Class<?> primaryType, FileDescriptorCast.CastingProviderMap cpm) {
      Objects.requireNonNull(primaryType);
      FileDescriptorCast.CastingProviderMap prev;
      if ((prev = PRIMARY_TYPE_PROVIDERS_MAP.put(primaryType, cpm)) != null) {
         PRIMARY_TYPE_PROVIDERS_MAP.put(primaryType, prev);
         throw new IllegalStateException("Already registered: " + primaryType);
      }
   }

   public static <A extends AFSocketAddress> void registerCastingProviders(final AFAddressFamilyConfig<A> config) {
      final Class<? extends AFSocket<A>> socketClass = config.socketClass();
      final Class<? extends AFDatagramSocket<A>> datagramSocketClass = config.datagramSocketClass();
      registerCastingProviders(
         socketClass,
         new FileDescriptorCast.CastingProviderMap() {
            @Override
            public void addProviders() {
               this.addProviders(FileDescriptorCast.access$100());
               AFAddressFamilyConfig var3 = config;
               FileDescriptorCast.CastingProvider<AFSocket<A>> cpSocket = (fdc, desiredType) -> AFSocket.newInstance(
                  var3.socketConstructor(),
                  (AFSocketFactory<A>)null,
                  fdc.getFileDescriptor(),
                  FileDescriptorCast.access$200(fdc),
                  FileDescriptorCast.access$300(fdc)
               );
               AFAddressFamilyConfig var4 = config;
               FileDescriptorCast.CastingProvider<AFServerSocket<A>> cpServerSocket = (fdc, desiredType) -> AFServerSocket.newInstance(
                  var4.serverSocketConstructor(), fdc.getFileDescriptor(), FileDescriptorCast.access$200(fdc), FileDescriptorCast.access$300(fdc)
               );
               this.addProvider((Class<AFSocket<A>>)socketClass, cpSocket);
               this.addProvider((Class<AFServerSocket<A>>)config.serverSocketClass(), cpServerSocket);
               Class var10001 = config.socketChannelClass();
               FileDescriptorCast.CastingProvider var5 = cpSocket;
               this.addProvider(var10001, (fdc, desiredType) -> var5.provideAs(fdc, AFSocket.class).getChannel());
               var10001 = config.serverSocketChannelClass();
               FileDescriptorCast.CastingProvider var6 = cpServerSocket;
               this.addProvider(var10001, (fdc, desiredType) -> var6.provideAs(fdc, AFServerSocket.class).getChannel());
            }
         }
      );
      registerCastingProviders(
         datagramSocketClass,
         new FileDescriptorCast.CastingProviderMap() {
            @Override
            public void addProviders() {
               this.addProviders(FileDescriptorCast.access$100());
               AFAddressFamilyConfig var2 = config;
               FileDescriptorCast.CastingProvider<AFDatagramSocket<A>> cpDatagramSocket = (fdc, desiredType) -> AFDatagramSocket.newInstance(
                  var2.datagramSocketConstructor(), fdc.getFileDescriptor(), FileDescriptorCast.access$200(fdc), FileDescriptorCast.access$300(fdc)
               );
               this.addProvider((Class<AFDatagramSocket<A>>)datagramSocketClass, cpDatagramSocket);
               Class var10001 = config.datagramChannelClass();
               FileDescriptorCast.CastingProvider var3 = cpDatagramSocket;
               this.addProvider(var10001, (fdc, desiredType) -> var3.provideAs(fdc, AFDatagramSocket.class).getChannel());
            }
         }
      );
   }

   public static FileDescriptorCast using(FileDescriptor fdObj) throws IOException {
      if (!fdObj.valid()) {
         throw new IOException("Not a valid file descriptor");
      }

      Class<?> primaryType = NativeUnixSocket.isLoaded() ? NativeUnixSocket.primaryType(fdObj) : null;
      if (primaryType == null) {
         primaryType = FileDescriptor.class;
      }

      triggerInit();
      FileDescriptorCast.CastingProviderMap map = PRIMARY_TYPE_PROVIDERS_MAP.get(primaryType);
      return new FileDescriptorCast(fdObj, map == null ? GLOBAL_PROVIDERS : map);
   }

   @Unsafe
   public static FileDescriptorCast unsafeUsing(int fd) throws IOException {
      AFSocket.ensureUnsafeSupported();
      if (fd == -1) {
         throw new IOException("Not a valid file descriptor");
      }

      FileDescriptor fdObj;
      if (fd == FD_IN) {
         fdObj = FileDescriptor.in;
      } else if (fd == FD_OUT) {
         fdObj = FileDescriptor.out;
      } else if (fd == FD_ERR) {
         fdObj = FileDescriptor.err;
      } else {
         fdObj = null;
      }

      if (fdObj != null) {
         int check = getFdIfPossible(fdObj);
         if (fd == check) {
            return using(fdObj);
         }
      }

      fdObj = new FileDescriptor();
      NativeUnixSocket.initFD(fdObj, fd);
      return using(fdObj);
   }

   private static void triggerInit() {
      for (AFAddressFamily<?> family : new AFAddressFamily[]{
         AFUNIXSocketAddress.addressFamily(), AFTIPCSocketAddress.addressFamily(), AFVSOCKSocketAddress.addressFamily(), AFSYSTEMSocketAddress.addressFamily()
      }) {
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
      FileDescriptorCast.CastingProvider<? extends K> provider = this.cpm.get(desiredType);
      if (provider != null) {
         K obj = desiredType.cast(provider.provideAs(this, desiredType));
         Objects.requireNonNull(obj);
         return obj;
      } else {
         throw new ClassCastException("Cannot access file descriptor as " + desiredType);
      }
   }

   public boolean isAvailable(Class<?> desiredType) throws IOException {
      return FileDescriptorCast.CastingProviderMap.access$500(this.cpm).containsKey(desiredType);
   }

   public Set<Class<?>> availableTypes() {
      return FileDescriptorCast.CastingProviderMap.access$600(this.cpm);
   }

   @SuppressFBWarnings("EI_EXPOSE_REP")
   @Override
   public FileDescriptor getFileDescriptor() {
      return this.fdObj;
   }

   public static Function access$000() {
      return FD_IS_PROVIDER;
   }

   public static FileDescriptorCast.CastingProviderMap access$100() {
      return GLOBAL_PROVIDERS;
   }

   public static int access$200(FileDescriptorCast var0) {
      return var0.localPort;
   }

   public static int access$300(FileDescriptorCast var0) {
      return var0.remotePort;
   }

   public static FileDescriptorCast.CastingProviderMap access$400() {
      return GLOBAL_PROVIDERS_FINAL;
   }

   @FunctionalInterface
   private interface CastingProvider<T> {
      T provideAs(FileDescriptorCast var1, Class<? super T> var2) throws IOException;
   }

   private abstract static class CastingProviderMap {
      private final Map<Class<?>, FileDescriptorCast.CastingProvider<?>> providers = new HashMap<>();
      private final Set<Class<?>> classes = Collections.unmodifiableSet(this.providers.keySet());

      public CastingProviderMap() {
         this.addProviders();
         this.addProviders(FileDescriptorCast.access$400());
      }

      public abstract void addProviders();

      public final <T> void addProvider(Class<T> type, FileDescriptorCast.CastingProvider<?> cp) {
         Objects.requireNonNull(type);
         this.addProvider0(type, cp);
      }

      private void addProvider0(Class<?> type, FileDescriptorCast.CastingProvider<?> cp) {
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

      public final void addProviders(FileDescriptorCast.CastingProviderMap other) {
         if (other != null && other != this) {
            this.providers.putAll(other.providers);
         }
      }

      public <T> FileDescriptorCast.CastingProvider<? extends T> get(Class<T> desiredType) {
         return (FileDescriptorCast.CastingProvider<? extends T>)this.providers.get(desiredType);
      }

      public static Map access$500(FileDescriptorCast.CastingProviderMap var0) {
         return var0.providers;
      }

      public static Set access$600(FileDescriptorCast.CastingProviderMap var0) {
         return var0.classes;
      }
   }

   private static final class LenientFileInputStream extends FileInputStream {
      private LenientFileInputStream(FileDescriptor fdObj) {
         super(fdObj);
      }

      @Override
      public int available() throws IOException {
         try {
            return super.available();
         } catch (IOException e) {
            String msg = e.getMessage();
            if ("Invalid seek".equals(msg)) {
               return 0;
            } else {
               throw e;
            }
         }
      }

      public LenientFileInputStream(FileDescriptor x0, Object x1) {
         this(x0);
      }
   }
}
