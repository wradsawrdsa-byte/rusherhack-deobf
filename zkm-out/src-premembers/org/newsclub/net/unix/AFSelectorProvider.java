package org.newsclub.net.unix;

import java.io.IOException;
import java.net.ProtocolFamily;
import java.net.SocketAddress;
import java.nio.channels.spi.AbstractSelector;
import java.nio.channels.spi.SelectorProvider;
import org.eclipse.jdt.annotation.NonNull;

public abstract class AFSelectorProvider<A extends AFSocketAddress> extends SelectorProvider {
   private AFPipe newPipe(boolean selectable) throws IOException {
      return new AFPipe(this, selectable);
   }

   public abstract <Y extends AFSomeSocket> AFSocketPair<Y> newSocketPair(Y var1, Y var2);

   public abstract AFSocket<A> newSocket() throws IOException;

   public abstract ProtocolFamily protocolFamily();

   public abstract AFAddressFamily<@NonNull A> addressFamily();

   public final int domainId() {
      return this.addressFamily().getDomain();
   }

   public AFSocketPair<? extends AFSocketChannel<A>> openSocketChannelPair() throws IOException {
      AFSocketChannel<A> s1 = this.openSocketChannel();
      AFSocketChannel<A> s2 = this.openSocketChannel();
      NativeUnixSocket.socketPair(this.domainId(), 1, s1.getAFCore().fd, s2.getAFCore().fd);
      s1.socket().internalDummyConnect();
      s2.socket().internalDummyConnect();
      return this.newSocketPair(s1, s2);
   }

   public AFSocketPair<? extends AFDatagramChannel<A>> openDatagramChannelPair() throws IOException {
      ProtocolFamily pf = this.protocolFamily();
      AFDatagramChannel<A> s1 = this.openDatagramChannel(pf);
      AFDatagramChannel<A> s2 = this.openDatagramChannel(pf);
      NativeUnixSocket.socketPair(this.domainId(), 1, s1.getAFCore().fd, s2.getAFCore().fd);
      s1.socket().internalDummyBind();
      s2.socket().internalDummyBind();
      s1.socket().internalDummyConnect();
      s2.socket().internalDummyConnect();
      return this.newSocketPair(s1, s2);
   }

   public abstract AFDatagramChannel<A> openDatagramChannel() throws IOException;

   public AFDatagramChannel<A> openDatagramChannel(ProtocolFamily family) throws IOException {
      if (!this.protocolFamily().name().equals(family.name())) {
         throw new UnsupportedOperationException("Unsupported protocol family");
      } else {
         return this.openDatagramChannel();
      }
   }

   public final AFPipe openPipe() throws IOException {
      return this.newPipe(false);
   }

   public final AFPipe openSelectablePipe() throws IOException {
      return this.newPipe(true);
   }

   @Override
   public final AbstractSelector openSelector() throws IOException {
      return new AFSelector(this);
   }

   public abstract AFServerSocketChannel<A> openServerSocketChannel() throws IOException;

   public abstract AFServerSocketChannel<A> openServerSocketChannel(SocketAddress var1) throws IOException;

   public AFSocketChannel<A> openSocketChannel() throws IOException {
      return this.newSocket().getChannel();
   }

   public abstract AFSocketChannel<A> openSocketChannel(SocketAddress var1) throws IOException;
}
