package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Pipe;
import java.nio.channels.spi.SelectorProvider;

public final class AFPipe extends Pipe implements Closeable {
   private final AFCore sourceCore;
   private final AFCore sinkCore;
   private final AFPipe.SourceChannel sourceChannel;
   private final AFPipe.SinkChannel sinkChannel;
   private final int options;

   public AFPipe(AFSelectorProvider<?> provider, boolean selectable) throws IOException {
      NativeUnixSocket.ensureSupported();
      this.sourceCore = new AFCore(this, (FileDescriptor)null);
      this.sinkCore = new AFCore(this, (FileDescriptor)null);
      boolean isSocket = NativeUnixSocket.initPipe(this.sourceCore.fd, this.sinkCore.fd, selectable);
      this.options = isSocket ? 0 : 8;
      this.sourceChannel = new AFPipe.SourceChannel(provider);
      this.sinkChannel = new AFPipe.SinkChannel(provider);
   }

   @SuppressFBWarnings("EI_EXPOSE_REP")
   public AFPipe.SourceChannel source() {
      return this.sourceChannel;
   }

   @SuppressFBWarnings("EI_EXPOSE_REP")
   public AFPipe.SinkChannel sink() {
      return this.sinkChannel;
   }

   public FileDescriptor sourceFD() {
      return this.sourceCore.fd;
   }

   public FileDescriptor sinkFD() {
      return this.sinkCore.fd;
   }

   @Override
   public void close() throws IOException {
      try {
         this.source().close();
      } finally {
         this.sink().close();
      }
   }

   public int getOptions() {
      return this.options;
   }

   public static AFPipe open() throws IOException {
      return AFUNIXSelectorProvider.provider().openPipe();
   }

   public static int access$000(AFPipe var0) {
      return var0.options;
   }

   public static AFCore access$100(AFPipe var0) {
      return var0.sourceCore;
   }

   public static AFCore access$200(AFPipe var0) {
      return var0.sinkCore;
   }

   public final class SinkChannel extends java.nio.channels.Pipe.SinkChannel implements FileDescriptorAccess {
      public SinkChannel(SelectorProvider provider) {
         super(provider);
      }

      @Override
      public long write(ByteBuffer[] srcs, int offset, int length) throws IOException {
         return length == 0 ? 0L : this.write(srcs[offset]);
      }

      @Override
      public long write(ByteBuffer[] srcs) throws IOException {
         return this.write(srcs, 0, srcs.length);
      }

      @Override
      public int write(ByteBuffer src) throws IOException {
         return AFPipe.access$200(AFPipe.this).write(src, null, AFPipe.access$000(AFPipe.this));
      }

      @Override
      public void implConfigureBlocking(boolean block) throws IOException {
         AFPipe.access$200(AFPipe.this).implConfigureBlocking(block);
      }

      @Override
      public void implCloseSelectableChannel() throws IOException {
         AFPipe.access$200(AFPipe.this).close();
      }

      @Override
      public FileDescriptor getFileDescriptor() throws IOException {
         return AFPipe.access$200(AFPipe.this).fd;
      }
   }

   public final class SourceChannel extends java.nio.channels.Pipe.SourceChannel implements FileDescriptorAccess {
      public SourceChannel(SelectorProvider provider) {
         super(provider);
      }

      @Override
      public long read(ByteBuffer[] dsts, int offset, int length) throws IOException {
         return length == 0 ? 0L : this.read(dsts[offset]);
      }

      @Override
      public long read(ByteBuffer[] dsts) throws IOException {
         return this.read(dsts, 0, dsts.length);
      }

      @Override
      public int read(ByteBuffer dst) throws IOException {
         return AFPipe.access$100(AFPipe.this).read(dst, null, AFPipe.access$000(AFPipe.this));
      }

      @Override
      public void implConfigureBlocking(boolean block) throws IOException {
         AFPipe.access$100(AFPipe.this).implConfigureBlocking(block);
      }

      @Override
      public void implCloseSelectableChannel() throws IOException {
         AFPipe.access$100(AFPipe.this).close();
      }

      @Override
      public FileDescriptor getFileDescriptor() throws IOException {
         return AFPipe.access$100(AFPipe.this).fd;
      }
   }
}
