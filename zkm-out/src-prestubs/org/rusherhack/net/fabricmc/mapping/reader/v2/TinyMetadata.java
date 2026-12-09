package org.rusherhack.net.fabricmc.mapping.reader.v2;

import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

public interface TinyMetadata {
   int getMajorVersion();

   int getMinorVersion();

   List<String> getNamespaces();

   Map<String, @Nullable String> getProperties();

   default int index(String namespace) {
      return this.getNamespaces().indexOf(namespace);
   }
}
