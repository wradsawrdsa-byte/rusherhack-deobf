/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1923
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 */
package org.rusherhack.client.api.system;

import java.util.HashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;

public interface IChunkProcessor {
    public void reloadChunks();

    public void registerProcessee(IChunkProcessor$Processee var1);

    public void scanChunk(class_1923 var1, Predicate<class_2680> var2, Consumer<HashMap<class_2338, class_2680>> var3);
}

