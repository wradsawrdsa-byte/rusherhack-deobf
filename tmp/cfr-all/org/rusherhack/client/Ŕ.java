/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.Ͼ;
import org.rusherhack.core.animation.Animation;

public final class Ŕ {
    public static final ScheduledThreadPoolExecutor Ŷ;
    public static final ExecutorService Χ;
    public static final ExecutorService Ò;
    private static boolean Ƈ;

    static {
        if (!Ŕ.ɫ()) {
            Ŕ.ζ(true);
        }
        Ò = Executors.newFixedThreadPool(3, new Ͼ(ż_0.ġ("r&o0uf6lxP0e")));
        Χ = Executors.newFixedThreadPool(3, new Ͼ(Animation.$("0huo*|v")));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = Ŷ = new ScheduledThreadPoolExecutor(3, new Ͼ(ż_0.ġ("r&o0uf6l")));
        ScheduledThreadPoolExecutor.setRemoveOnCancelPolicy(5 >> 2);
    }

    public static Future<?> ľ(Runnable runnable) {
        ExecutorService executorService = Ò;
        return ExecutorService.submit(runnable);
    }

    public static Future<?> Ď(Runnable runnable) {
        ExecutorService executorService = Χ;
        return ExecutorService.submit(runnable);
    }

    public static void ζ(boolean bl) {
        Ƈ = bl;
    }

    public static boolean Ŏ() {
        return Ƈ;
    }

    public static boolean ɫ() {
        boolean bl = Ŕ.Ŏ();
        return !bl;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

