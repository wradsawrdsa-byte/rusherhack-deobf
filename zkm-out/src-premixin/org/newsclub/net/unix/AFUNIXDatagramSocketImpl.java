package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;

public final class AFUNIXDatagramSocketImpl extends AFDatagramSocketImpl<AFUNIXSocketAddress> {
   public AFUNIXDatagramSocketImpl(FileDescriptor fd) throws IOException {
      this(fd, AFSocketType.SOCK_DGRAM);
   }

   public AFUNIXDatagramSocketImpl(FileDescriptor fd, AFSocketType socketType) throws IOException {
      super(AFUNIXSocketAddress.AF_UNIX, fd, socketType);
   }

   public AFUNIXSocketCredentials getPeerCredentials() throws IOException {
      return NativeUnixSocket.peerCredentials(this.fd, new AFUNIXSocketCredentials());
   }
}
