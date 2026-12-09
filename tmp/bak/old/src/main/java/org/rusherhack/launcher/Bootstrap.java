/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.launcher;

import java.util.HashMap;

public final class Bootstrap {
    private Bootstrap() {
    }

    public static void execMain(Runnable runnable) {
        Thread thread = Thread.currentThread();
        ClassLoader classLoader = thread.getContextClassLoader();
        thread.setContextClassLoader(Bootstrap.class.getClassLoader());
        try {
            runnable.run();
        }
        finally {
            thread.setContextClassLoader(classLoader);
        }
    }

    public static HashMap<Object, ClassLoader> getCorePlugins() {
        return new HashMap<Object, ClassLoader>();
    }
}

