/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.Ω;

public final class Ʃ
extends ToggleableModule {
    public static Ʃ ԁ;
    private static final Map e;

    public Ʃ() {
        Ʃ ʃ = this;
        super(ԡ.Ǥ("]-Y3P*v=E,\\7["), Ω.U("gsJpQlfIjkI?VsG|C?UwSsMzTlvHlO{C?IypRwCmlNjJtCmU?OqlOqAsCoJ~_zT"), ModuleCategory.PLAYER);
        ԁ = ʃ;
    }

    static {
        e = new HashMap(13);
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

