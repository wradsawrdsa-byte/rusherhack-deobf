package org.newsclub.net.unix;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

abstract class CleanableState implements Closeable {
   private final AtomicBoolean clean = new AtomicBoolean(false);

   protected CleanableState(Object observed) {
   }

   public final void runCleaner() {
      if (this.clean.compareAndSet(false, true)) {
         this.doClean();
      }
   }

   @Deprecated
   @Override
   protected final void finalize() {
      try {
         this.runCleaner();
      } catch (Exception var2) {
      }
   }

   protected abstract void doClean();

   @Override
   public final void close() throws IOException {
      this.runCleaner();
   }
}
