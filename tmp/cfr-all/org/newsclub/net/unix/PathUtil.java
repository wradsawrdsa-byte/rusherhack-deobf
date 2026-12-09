/*
 * Decompiled with CFR 0.152.
 */
package org.newsclub.net.unix;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public final class PathUtil {
    private PathUtil() {
        throw new IllegalStateException("No instances");
    }

    public static boolean isPathInDefaultFileSystem(Path path) {
        FileSystem fileSystem = path.getFileSystem();
        return fileSystem == FileSystems.getDefault();
    }
}

