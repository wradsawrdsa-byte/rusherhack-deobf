package org.newsclub.net.unix;

import java.net.DatagramSocketImpl;

abstract class DatagramSocketImplShim extends DatagramSocketImpl {
   protected DatagramSocketImplShim() {
   }

   @Deprecated
   @Override
   protected final void finalize() {
      try {
         this.close();
      } catch (Exception var2) {
      }
   }
}
