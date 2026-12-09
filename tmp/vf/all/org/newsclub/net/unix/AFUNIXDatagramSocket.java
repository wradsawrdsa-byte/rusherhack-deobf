package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketException;

public final class AFUNIXDatagramSocket extends AFDatagramSocket<AFUNIXSocketAddress> implements AFUNIXSocketExtensions {
   AFUNIXDatagramSocket(FileDescriptor fd) throws IOException {
      super(new AFUNIXDatagramSocketImpl(fd));
   }

   private AFUNIXDatagramSocket(FileDescriptor fd, AFSocketType socketType) throws IOException {
      super(new AFUNIXDatagramSocketImpl(fd, socketType));
   }

   protected AFUNIXDatagramChannel newChannel() {
      return new AFUNIXDatagramChannel(this);
   }

   public static AFUNIXDatagramSocket newInstance() throws IOException {
      return (AFUNIXDatagramSocket)newInstance(AFUNIXDatagramSocket::new);
   }

   public static AFUNIXDatagramSocket newInstance(AFSocketType socketType) throws IOException {
      return (AFUNIXDatagramSocket)newInstance(fd -> new AFUNIXDatagramSocket(fd, socketType));
   }

   static AFUNIXDatagramSocket newInstance(FileDescriptor fdObj, int localPort, int remotePort) throws IOException {
      return (AFUNIXDatagramSocket)newInstance(AFUNIXDatagramSocket::new, fdObj, localPort, remotePort);
   }

   public AFUNIXDatagramChannel getChannel() {
      return (AFUNIXDatagramChannel)super.getChannel();
   }

   @Override
   public FileDescriptor[] getReceivedFileDescriptors() throws IOException {
      return this.getAncillaryDataSupport().getReceivedFileDescriptors();
   }

   @Override
   public void clearReceivedFileDescriptors() {
      this.getAncillaryDataSupport().clearReceivedFileDescriptors();
   }

   @Override
   public void setOutboundFileDescriptors(FileDescriptor... fdescs) throws IOException {
      if (fdescs != null && fdescs.length > 0 && !this.isConnected()) {
         throw new SocketException("Not connected");
      } else {
         this.getAncillaryDataSupport().setOutboundFileDescriptors(fdescs);
      }
   }

   @Override
   public boolean hasOutboundFileDescriptors() {
      return this.getAncillaryDataSupport().hasOutboundFileDescriptors();
   }

   @Override
   public AFUNIXSocketCredentials getPeerCredentials() throws IOException {
      if (!this.isClosed() && this.isConnected()) {
         return ((AFUNIXDatagramSocketImpl)this.getAFImpl()).getPeerCredentials();
      } else {
         throw new SocketException("Not connected");
      }
   }
}
