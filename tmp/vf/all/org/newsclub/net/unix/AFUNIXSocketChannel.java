package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketException;

public final class AFUNIXSocketChannel extends AFSocketChannel<AFUNIXSocketAddress> implements AFUNIXSocketExtensions {
   AFUNIXSocketChannel(AFUNIXSocket socket) {
      super(socket, AFUNIXSelectorProvider.getInstance());
   }

   public static AFUNIXSocketChannel open() throws IOException {
      return (AFUNIXSocketChannel)AFSocketChannel.<AFUNIXSocketAddress>open(AFUNIXSocket::newLenientInstance);
   }

   public static AFUNIXSocketChannel open(SocketAddress remote) throws IOException {
      return (AFUNIXSocketChannel)AFSocketChannel.<AFUNIXSocketAddress>open(AFUNIXSocket::newLenientInstance, remote);
   }

   @Override
   public FileDescriptor[] getReceivedFileDescriptors() throws IOException {
      return ((AFUNIXSocketExtensions)this.getAFSocket()).getReceivedFileDescriptors();
   }

   @Override
   public void clearReceivedFileDescriptors() {
      ((AFUNIXSocketExtensions)this.getAFSocket()).clearReceivedFileDescriptors();
   }

   @Override
   public void setOutboundFileDescriptors(FileDescriptor... fdescs) throws IOException {
      if (fdescs != null && fdescs.length > 0 && !this.isConnected()) {
         throw new SocketException("Not connected");
      } else {
         ((AFUNIXSocketExtensions)this.getAFSocket()).setOutboundFileDescriptors(fdescs);
      }
   }

   @Override
   public boolean hasOutboundFileDescriptors() {
      return ((AFUNIXSocketExtensions)this.getAFSocket()).hasOutboundFileDescriptors();
   }

   @Override
   public AFUNIXSocketCredentials getPeerCredentials() throws IOException {
      return ((AFUNIXSocketExtensions)this.getAFSocket()).getPeerCredentials();
   }
}
