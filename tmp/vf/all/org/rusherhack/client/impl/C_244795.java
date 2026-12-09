package org.rusherhack.client.impl;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

public final class C_244795 extends URLStreamHandler {
   public C_244795(C_EEDB4F var1) {
      this.Ÿ = var1;
   }

   @Override
   public URLConnection openConnection(URL var1) {
      return new C_DAD157(this, var1);
   }
}
