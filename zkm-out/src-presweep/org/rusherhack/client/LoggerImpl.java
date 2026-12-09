package org.rusherhack.client;

import java.nio.file.Path;
import java.util.List;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.Logger;

public final class LoggerImpl extends Logger {
   public LoggerImpl(String var1, ILogger var2, Path var3) {
      Path var4 = var3;
      LoggerImpl var5 = this;
      this(var1, var2, var4);
      if (var2 == null) {
         List.add(new Џ(var5));
         List.add(new Rusherhack$104());
      }
   }
}
