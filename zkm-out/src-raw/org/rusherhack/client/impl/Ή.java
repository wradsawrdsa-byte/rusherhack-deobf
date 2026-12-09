package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

public final class Ή extends URLConnection {
   public Ή(Ξ var1, URL var2) {
      URL var3 = var2;
      Ή var4 = this;
      var4.Ɲ = var1;
      var4./* $VF: Unable to resugar constructor */<init>(var3);
   }

   @Override
   public InputStream getInputStream() {
      Ή var3 = this;
      String var4 = URL.getFile();
      ByteArrayInputStream var10002 = new ByteArrayInputStream;
      var3.Ɲ.Ÿ.Z./* $VF: Unable to resugar constructor */<init>((byte[])HashMap.get(var4));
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
