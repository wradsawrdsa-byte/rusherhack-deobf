/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.net.fabricmc.mapping.reader.v2;

import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyMetadata;

public interface TinyVisitor {
    default public void start(TinyMetadata metadata) {
    }

    default public void pushClass(MappingGetter name) {
    }

    default public void pushField(MappingGetter name, String descriptor) {
    }

    default public void pushMethod(MappingGetter name, String descriptor) {
    }

    default public void pushParameter(MappingGetter name, int localVariableIndex) {
    }

    default public void pushLocalVariable(MappingGetter name, int localVariableIndex, int localVariableStartOffset, int localVariableTableIndex) {
    }

    default public void pushComment(String comment) {
    }

    default public void pop(int count) {
    }
}

