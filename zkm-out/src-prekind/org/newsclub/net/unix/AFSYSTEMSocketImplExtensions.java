package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Objects;

public final class AFSYSTEMSocketImplExtensions implements AFSocketImplExtensions<AFSYSTEMSocketAddress> {
   public AFSYSTEMSocketImplExtensions(AncillaryDataSupport ancillaryDataSupport) {
   }

   public int getKernelControlId(FileDescriptor fd, String name) throws IOException {
      return NativeUnixSocket.systemResolveCtlId(fd, Objects.requireNonNull(name));
   }
}
