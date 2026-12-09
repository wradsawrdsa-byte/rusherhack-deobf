/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.bind.key;

import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.utils.Pair;

public final class NullKey
implements IKey {
    public static final NullKey INSTANCE = new NullKey();

    @Override
    public boolean isKeyDown() {
        return (3 & 4) != 0;
    }

    @Override
    public String getLabel(boolean bl) {
        boolean bl2 = bl;
        NullKey nullKey = this;
        return Pair.$("fl");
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

