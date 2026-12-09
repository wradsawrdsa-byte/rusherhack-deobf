package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

public final class URLConnection extends URLConnection {
   public URLConnection(Ξ var1, URL var2) {
      URL var3 = var2;
      URLConnection var4 = this;
      var4.Ɲ = var1;
      this(var3);
   }

   @Override
   public InputStream getInputStream() {
      URLConnection var3 = this;
      String var4 = URL.getFile();
      ByteArrayInputStream var10002 = new ByteArrayInputStream();
      this((byte[])HashMap.get(var4));
      return var10002;
   }

   @Override
   public void connect() {
   }

   @Override
   public long getContentLengthLong() {
      String var4 = URL.getFile();
      return ((byte[])HashMap.get(var4)).length;
   }
}
