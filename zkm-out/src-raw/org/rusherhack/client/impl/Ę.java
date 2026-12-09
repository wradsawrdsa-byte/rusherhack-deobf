package org.rusherhack.client.impl;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import org.rusherhack.core.logging.output.FileOutput;

public final class ę extends FileOutput {
   public ę(Ŷ var1, Path var2) {
      Path var3 = var2;
      ę var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var3);
   }

   @Override
   public SimpleDateFormat getTimestampFormat() {
      return Ŷ.ӑ;
   }
}
