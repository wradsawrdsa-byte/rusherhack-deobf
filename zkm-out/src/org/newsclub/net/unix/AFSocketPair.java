package org.newsclub.net.unix;

import java.io.Closeable;
import org.eclipse.jdt.annotation.NonNull;

public abstract class AFSocketPair<T extends AFSomeSocket> extends CloseablePair<T> {
   public AFSocketPair(T a, T b) {
      super(a, b);
   }

   public AFSocketPair(T a, T b, Closeable alsoClose) {
      super(a, b, alsoClose);
   }

   public final @NonNull T getSocket1() {
      return this.getFirst();
   }

   public final @NonNull T getSocket2() {
      return this.getSecond();
   }
}
