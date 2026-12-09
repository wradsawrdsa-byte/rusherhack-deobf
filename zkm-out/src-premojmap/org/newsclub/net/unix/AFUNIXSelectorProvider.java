package org.newsclub.net.unix;

import com.kohlschutter.annotations.compiletime.SuppressFBWarnings;
import java.io.IOException;
import java.net.ProtocolFamily;
import java.net.SocketAddress;
import org.eclipse.jdt.annotation.NonNull;

public final class AFUNIXSelectorProvider extends AFSelectorProvider<AFUNIXSocketAddress> {
   private static final AFUNIXSelectorProvider INSTANCE = new AFUNIXSelectorProvider();
   public static final AFAddressFamily<@NonNull AFUNIXSocketAddress> AF_UNIX = AFAddressFamily.registerAddressFamilyImpl(
      "un", AFUNIXSocketAddress.AF_UNIX, new AFAddressFamilyConfig<AFUNIXSocketAddress>() {
         @Override
         public Class<? extends AFSocket<AFUNIXSocketAddress>> socketClass() {
            return AFUNIXSocket.class;
         }

         @Override
         public AFSocket.Constructor<AFUNIXSocketAddress> socketConstructor() {
            return AFUNIXSocket::new;
         }

         @Override
         public Class<? extends AFServerSocket<AFUNIXSocketAddress>> serverSocketClass() {
            return AFUNIXServerSocket.class;
         }

         @Override
         public AFServerSocket.Constructor<AFUNIXSocketAddress> serverSocketConstructor() {
            return AFUNIXServerSocket::new;
         }

         @Override
         public Class<? extends AFSocketChannel<AFUNIXSocketAddress>> socketChannelClass() {
            return AFUNIXSocketChannel.class;
         }

         @Override
         public Class<? extends AFServerSocketChannel<AFUNIXSocketAddress>> serverSocketChannelClass() {
            return AFUNIXServerSocketChannel.class;
         }

         @Override
         public Class<? extends AFDatagramSocket<AFUNIXSocketAddress>> datagramSocketClass() {
            return AFUNIXDatagramSocket.class;
         }

         @Override
         public AFDatagramSocket.Constructor<AFUNIXSocketAddress> datagramSocketConstructor() {
            return AFUNIXDatagramSocket::new;
         }

         @Override
         public Class<? extends AFDatagramChannel<AFUNIXSocketAddress>> datagramChannelClass() {
            return AFUNIXDatagramChannel.class;
         }
      }
   );

   private AFUNIXSelectorProvider() {
   }

   @SuppressFBWarnings("MS_EXPOSE_REP")
   public static AFUNIXSelectorProvider getInstance() {
      return INSTANCE;
   }

   public static AFUNIXSelectorProvider provider() {
      return getInstance();
   }

   @Override
   public <P extends AFSomeSocket> AFSocketPair<P> newSocketPair(P s1, P s2) {
      return new AFUNIXSocketPair<>(s1, s2);
   }

   public AFUNIXSocketPair<AFUNIXSocketChannel> openSocketChannelPair() throws IOException {
      return (AFUNIXSocketPair<AFUNIXSocketChannel>)super.openSocketChannelPair();
   }

   public AFUNIXSocketPair<AFUNIXDatagramChannel> openDatagramChannelPair() throws IOException {
      return (AFUNIXSocketPair<AFUNIXDatagramChannel>)super.openDatagramChannelPair();
   }

   public AFUNIXSocket newSocket() throws IOException {
      return AFUNIXSocket.newInstance();
   }

   public AFUNIXDatagramChannel openDatagramChannel() throws IOException {
      return AFUNIXDatagramSocket.newInstance().getChannel();
   }

   public AFUNIXDatagramChannel openDatagramChannel(ProtocolFamily family) throws IOException {
      return (AFUNIXDatagramChannel)super.openDatagramChannel(family);
   }

   public AFUNIXServerSocketChannel openServerSocketChannel() throws IOException {
      return AFUNIXServerSocket.newInstance().getChannel();
   }

   public AFUNIXServerSocketChannel openServerSocketChannel(SocketAddress sa) throws IOException {
      return AFUNIXServerSocket.bindOn(AFUNIXSocketAddress.unwrap(sa)).getChannel();
   }

   public AFUNIXSocketChannel openSocketChannel() throws IOException {
      return (AFUNIXSocketChannel)super.openSocketChannel();
   }

   public AFUNIXSocketChannel openSocketChannel(SocketAddress sa) throws IOException {
      return AFUNIXSocket.connectTo(AFUNIXSocketAddress.unwrap(sa)).getChannel();
   }

   @Override
   public ProtocolFamily protocolFamily() {
      return AFUNIXProtocolFamily.UNIX;
   }

   @Override
   public AFAddressFamily<@NonNull AFUNIXSocketAddress> addressFamily() {
      return AFUNIXSocketAddress.AF_UNIX;
   }
}
