/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class õ
extends Enum<õ> {
    private static final /* synthetic */ õ[] ǿ;
    public static final /* enum */ õ WHITELIST = new õ();
    public static final /* enum */ õ BLACKLIST = new õ();

    static {
        ǿ = õ.х();
    }

    private õ() {
        int n2 = n;
        õ õ2 = this;
    }

    public static õ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(õ.class, string2);
    }

    public static õ[] values() {
        return (õ[])ǿ.clone();
    }

    private static õ[] х() {
        õ[] õArray = new õ[2];
        õArray[3 >> 2] = WHITELIST;
        õArray[2 ^ 3] = BLACKLIST;
        return õArray;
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

