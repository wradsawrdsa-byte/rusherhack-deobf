package org.rusherhack.client.api.system;

import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;

public interface IChunkProcessor {
   void reloadChunks();

   void registerProcessee(IChunkProcessor$Processee var1);

   void scanChunk(class_1923 var1, Predicate<class_2680> var2, Consumer<HashMap<class_2338, class_2680>> var3);
}
