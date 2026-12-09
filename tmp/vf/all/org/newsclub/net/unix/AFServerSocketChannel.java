package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketOption;
import java.nio.channels.ServerSocketChannel;
import java.util.Objects;
import java.util.Set;
import org.eclipse.jdt.annotation.NonNull;

public abstract class AFServerSocketChannel<A extends AFSocketAddress> extends ServerSocketChannel implements FileDescriptorAccess {
   @NonNull
   private final AFServerSocket<A> afSocket;

   protected AFServerSocketChannel(AFServerSocket<A> socket, AFSelectorProvider<A> sp) {
      super(sp);
      this.afSocket = Objects.requireNonNull(socket);
   }

   @Override
   public <T> T getOption(SocketOption<T> name) throws IOException {
      if (name instanceof AFSocketOption) {
         return this.getAFCore().getOption((AFSocketOption<T>)name);
      } else {
         Integer optionId = SocketOptionsMapper.resolve(name);
         if (optionId == null) {
            throw new UnsupportedOperationException("unsupported option");
         } else {
            return (T)this.afSocket.getAFImpl().getOption(optionId);
         }
      }
   }

   public <T> AFServerSocketChannel<A> setOption(SocketOption<T> name, T value) throws IOException {
      if (name instanceof AFSocketOption) {
         this.getAFCore().setOption((AFSocketOption<T>)name, value);
         return this;
      } else {
         Integer optionId = SocketOptionsMapper.resolve(name);
         if (optionId == null) {
            throw new UnsupportedOperationException("unsupported option");
         } else {
            this.afSocket.getAFImpl().setOption(optionId, value);
            return this;
         }
      }
   }

   @Override
   public final Set<SocketOption<?>> supportedOptions() {
      return SocketOptionsMapper.SUPPORTED_SOCKET_OPTIONS;
   }

   public final AFServerSocketChannel<A> bind(SocketAddress local, int backlog) throws IOException {
      this.afSocket.bind(local, backlog);
      return this;
   }

   @SuppressFBWarnings({"EI_EXPOSE_REP"})
   public final AFServerSocket<A> socket() {
      return this.afSocket;
   }

   public AFSocketChannel<A> accept() throws IOException {
      AFSocket<A> socket = this.afSocket.accept1(false);
      return socket == null ? null : socket.getChannel();
   }

   public final AFSocketAddress getLocalAddress() throws IOException {
      return this.afSocket.getLocalSocketAddress();
   }

   public final boolean isLocalSocketAddressValid() {
      return this.afSocket.isLocalSocketAddressValid();
   }

   @Override
   protected final void implCloseSelectableChannel() throws IOException {
      this.afSocket.close();
   }

   @Override
   protected final void implConfigureBlocking(boolean block) throws IOException {
      this.getAFCore().implConfigureBlocking(block);
   }

   final AFSocketCore getAFCore() {
      return this.afSocket.getAFImpl().getCore();
   }

   @Override
   public final FileDescriptor getFileDescriptor() throws IOException {
      return this.afSocket.getFileDescriptor();
   }

   public final boolean isDeleteOnClose() {
      return this.socket().isDeleteOnClose();
   }

   public final void setDeleteOnClose(boolean b) {
      this.socket().setDeleteOnClose(b);
   }
}
