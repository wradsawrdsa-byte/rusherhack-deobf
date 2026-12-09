/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import org.rusherhack.client.impl.Ѹ;

/*
 * Renamed from org.rusherhack.client.impl.ǯ
 */
public final class ǯ_0
extends Ѹ {
    @SerializedName(value="SandboxId")
    private final String â;
    @SerializedName(value="UserTokens")
    private final String[] Ȧ;

    public ǯ_0(String object) {
        ǯ_0 ǯ_02 = object2;
        Object object2 = object;
        object = ǯ_02;
        ((Ѹ)object)();
        String[] stringArray = new String[5 >> 2];
        stringArray[5 >> 3] = object2;
        ((ǯ_0)object).Ȧ = stringArray;
        ((ǯ_0)object).â = "RETAIL";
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

