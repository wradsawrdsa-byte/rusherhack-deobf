package org.newsclub.net.unix;

import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketException;
import java.nio.file.Path;

public class AFUNIXServerSocket extends AFServerSocket<AFUNIXSocketAddress> {
   public AFUNIXServerSocket() throws IOException {
   }

   public AFUNIXServerSocket(FileDescriptor fdObj) throws IOException {
      super(fdObj);
   }

   public AFUNIXServerSocketChannel newChannel() {
      return new AFUNIXServerSocketChannel(this);
   }

   public AFUNIXServerSocketChannel getChannel() {
      return (AFUNIXServerSocketChannel)super.getChannel();
   }

   public static AFUNIXServerSocket newInstance() throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>newInstance(AFUNIXServerSocket::new);
   }

   public static AFUNIXServerSocket newInstance(FileDescriptor fdObj, int localPort, int remotePort) throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>newInstance(AFUNIXServerSocket::new, fdObj, localPort, remotePort);
   }

   public static AFUNIXServerSocket bindOn(AFUNIXSocketAddress addr) throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>bindOn(AFUNIXServerSocket::new, addr);
   }

   public static AFUNIXServerSocket bindOn(AFUNIXSocketAddress addr, boolean deleteOnClose) throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>bindOn(AFUNIXServerSocket::new, addr, deleteOnClose);
   }

   public static AFUNIXServerSocket bindOn(File path, boolean deleteOnClose) throws IOException {
      return bindOn(path.toPath(), deleteOnClose);
   }

   public static AFUNIXServerSocket bindOn(Path path, boolean deleteOnClose) throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>bindOn(AFUNIXServerSocket::new, AFUNIXSocketAddress.of(path), deleteOnClose);
   }

   public static AFUNIXServerSocket forceBindOn(AFUNIXSocketAddress forceAddr) throws IOException {
      return (AFUNIXServerSocket)AFServerSocket.<AFUNIXSocketAddress>forceBindOn(AFUNIXServerSocket::new, forceAddr);
   }

   @Override
   public AFSocketImpl<AFUNIXSocketAddress> newImpl(FileDescriptor fdObj) throws SocketException {
      return new AFUNIXSocketImpl(fdObj);
   }

   public AFUNIXSocket newSocketInstance() throws IOException {
      return AFUNIXSocket.newInstance();
   }

   public AFUNIXSocket accept() throws IOException {
      return (AFUNIXSocket)super.accept();
   }
}
