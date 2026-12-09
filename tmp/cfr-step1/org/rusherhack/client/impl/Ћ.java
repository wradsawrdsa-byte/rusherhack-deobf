/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.Ə;

public final class Ћ
extends Ə {
    private static final String Ö;
    private static final Map h;

    public Ћ(Ā object) {
        Ћ ћ = object2;
        Object object2 = object;
        object = ћ;
        ((Ə)object)((Ā)object2);
    }

    @Override
    public boolean ǖ(String object) {
        Ћ ћ = object2;
        Object object2 = object;
        object = ћ;
        Object object3 = object2;
        String string = String.toLowerCase();
        return String.startsWith("feature_module_toggle_");
    }

    static {
        h = new HashMap(13);
    }

    private static String b(byte[] byArray) {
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

