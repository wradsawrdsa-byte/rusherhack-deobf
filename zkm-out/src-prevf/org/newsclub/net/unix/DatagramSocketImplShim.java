package org.newsclub.net.unix;

import java.net.DatagramSocketImpl;

public abstract class DatagramSocketImplShim extends DatagramSocketImpl {
   @Deprecated
   @Override
   public final void finalize() {
      try {
         this.close();
      } catch (Exception var2) {
      }
   }
}
