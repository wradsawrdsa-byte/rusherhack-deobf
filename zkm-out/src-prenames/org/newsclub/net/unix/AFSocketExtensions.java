package org.newsclub.net.unix;

public interface AFSocketExtensions {
   int getAncillaryReceiveBufferSize();

   void setAncillaryReceiveBufferSize(int var1);

   void ensureAncillaryReceiveBufferSize(int var1);
}
