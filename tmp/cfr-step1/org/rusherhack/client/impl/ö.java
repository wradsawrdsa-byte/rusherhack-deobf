/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.impl.Ѹ;

public final class ö
extends Ѹ {
    @SerializedName(value="AuthMethod")
    private final String հ;
    @SerializedName(value="RpsTicket")
    private final String Л;
    @SerializedName(value="SiteName")
    private final String ը;
    private static final Map d = new HashMap(13);

    public ö(String object) {
        ö ö2 = object2;
        Object object2 = object;
        Object object3 = object = ö2;
        ((Ѹ)object)();
        ((ö)object).հ = "RPS";
        ((ö)object3).ը = "user.auth.xboxlive.com";
        ((ö)object3).Л = object2;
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

