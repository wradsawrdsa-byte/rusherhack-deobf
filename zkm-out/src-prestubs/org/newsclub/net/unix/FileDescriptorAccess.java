package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;

public interface FileDescriptorAccess {
   FileDescriptor getFileDescriptor() throws IOException;
}
