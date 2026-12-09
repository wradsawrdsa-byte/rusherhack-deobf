/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.Á;

public final class Ĥ
extends TextHudElement {
    private static final Map p = new HashMap(13);

    public Ĥ() {
        Ĥ ĥ = this;
        Ĥ ĥ2 = ĥ;
        super(Á.Ӿ("\n2*85."));
        HudElement.setDescription(EnchantReference.$("r7C0T,Eb\\'\\-C;7B#V'-WbE*TbV#\\'"));
    }

    private long ч(long l) {
        return l / 1024L / 1024L;
    }

    @Override
    public String getText() {
        Runtime runtime = Runtime.getRuntime();
        long l = Runtime.maxMemory();
        Runtime runtime2 = Runtime.getRuntime();
        long l2 = Runtime.totalMemory();
        Runtime runtime3 = Runtime.getRuntime();
        long l3 = Runtime.freeMemory();
        l2 -= l3;
        String string = Á.Ӿ("ru3brgrwd#xbgt3\n");
        Object[] objectArray = new Object[3];
        objectArray[3 & 4] = l2 * 100L / l;
        Object[] objectArray2 = objectArray;
        (3 >> 1)[this] = Ĥ.ч(l2);
        2[this] = Ĥ.ч(l);
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
    }

    private static String e(byte[] byArray) {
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

