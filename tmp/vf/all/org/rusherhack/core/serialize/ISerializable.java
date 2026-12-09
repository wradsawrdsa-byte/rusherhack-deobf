package org.rusherhack.core.serialize;

public interface ISerializable<T> {
   T serialize();

   boolean deserialize(T var1);

   default boolean shouldSerialize(boolean var1) {
      int var10002 = 3 & 5;
      return (boolean)(3 & 5);
   }

   @Deprecated(
      forRemoval = true
   )
   default boolean shouldAutoSave() {
      int var10002 = 3 >> 1;
      return (boolean)(3 >> 1);
   }
}
