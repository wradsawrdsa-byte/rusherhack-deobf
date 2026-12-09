package com.github.weisj.jsvg.rh.logging;

import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Logger {
   void log(Logger.Level var1, @Nullable String var2);

   void log(Logger.Level var1, @Nullable String var2, @NotNull Throwable var3);

   void log(Logger.Level var1, @NotNull Supplier<String> var2);

   public static enum Level {
      DEBUG,
      INFO,
      WARNING,
      ERROR;
   }
}
