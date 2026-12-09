package org.rusherhack.net.fabricmc.mapping.reader.v2;

public interface MappingGetter {
   String get(int var1);

   String getRaw(int var1);

   String[] getRawNames();

   String[] getAllNames();
}
