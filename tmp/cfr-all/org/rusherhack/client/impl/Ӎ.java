/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.impl.Ǔ;
import org.rusherhack.client.impl.ǯ_0;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.client.impl.Ω;

public final class Ӎ
extends Ǔ {
    private static final Map d = new HashMap(13);

    public Ӎ(String object) {
        Ӎ ӎ = object2;
        Object object2 = object;
        object = ӎ;
        ((Ǔ)object)(Ω.U("To0\t~Vv\brOqC|T~@kUzTiO|Cl\b|Ir\t"), Έ.p("\b"), new ǯ_0((String)object2));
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

