/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import org.rusherhack.client.impl.ʀ;
import org.rusherhack.client.impl.Ѽ;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.StringUtils;

/*
 * Renamed from org.rusherhack.client.impl.ҕ
 */
public final class ҕ_0
extends ʀ {
    public ҕ_0() {
        super(StringUtils.$("=\""));
    }

    @Override
    public JsonSerializable ƀ(JsonElement object) {
        ҕ_0 ҕ_02 = ҕ_03;
        ҕ_0 ҕ_03 = object;
        Object object2 = object = ҕ_02;
        return ҕ_0.Ԣ((JsonElement)ҕ_03);
    }

    public Ѽ Ԣ(JsonElement object) {
        Ѽ ѽ;
        ҕ_0 ҕ_02 = ҕ_03;
        ҕ_0 ҕ_03 = object;
        object = ҕ_02;
        Ѽ ѽ2 = ѽ;
        ((Ѽ)((Object)ҕ_03))(JsonElement.getAsJsonObject());
        return ѽ;
    }

    private static String d(byte[] byArray) {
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

