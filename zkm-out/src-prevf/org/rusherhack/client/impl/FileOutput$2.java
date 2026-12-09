package org.rusherhack.client.impl;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import org.rusherhack.core.logging.output.FileOutput;

public final class FileOutput$2 extends FileOutput {
   public FileOutput$2(GlobalsImpl14 var1, Path var2) {
      Path var3 = var2;
      FileOutput$2 var4 = this;
      this(var3);
   }

   @Override
   public SimpleDateFormat getTimestampFormat() {
      return GlobalsImpl14.C_04D1;
   }
}
