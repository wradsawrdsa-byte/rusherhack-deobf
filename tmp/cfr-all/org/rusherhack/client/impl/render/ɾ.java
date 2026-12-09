/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import org.rusherhack.client.ț;

public final class ɾ
extends ț {
    private static int[] Ց;

    public static void ʨ(int[] nArray) {
        Ց = nArray;
    }

    public static int[] ư() {
        return Ց;
    }

    static {
        if (ɾ.ư() != null) {
            ɾ.ʨ(new int[5]);
        }
    }
}

