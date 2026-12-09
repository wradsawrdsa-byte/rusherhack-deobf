package org.newsclub.net.unix;

import java.io.Closeable;
import java.net.SocketAddress;
import org.eclipse.jdt.annotation.Nullable;

public interface AFSomeSocket extends Closeable, FileDescriptorAccess {
   @Nullable
   SocketAddress getLocalSocketAddress();

   @Nullable
   SocketAddress getRemoteSocketAddress();
}
