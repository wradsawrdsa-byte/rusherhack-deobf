package org.newsclub.net.unix;

import java.io.Closeable;
import org.eclipse.jdt.annotation.NonNull;

public abstract class AFSocketPair<T extends AFSomeSocket> extends CloseablePair<T> {
   protected AFSocketPair(T a, T b) {
      super(a, b);
   }

   protected AFSocketPair(T a, T b, Closeable alsoClose) {
      super(a, b, alsoClose);
   }

   @NonNull
   public final T getSocket1() {
      return this.getFirst();
   }

   @NonNull
   public final T getSocket2() {
      return this.getSecond();
   }
}
