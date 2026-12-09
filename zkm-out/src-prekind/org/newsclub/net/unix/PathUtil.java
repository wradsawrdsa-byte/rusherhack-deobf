package org.newsclub.net.unix;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public final class PathUtil {
   private PathUtil() {
      throw new IllegalStateException("No instances");
   }

   public static boolean isPathInDefaultFileSystem(Path var0) {
      FileSystem var1 = var0.getFileSystem();
      return var1 == FileSystems.getDefault();
   }
}
