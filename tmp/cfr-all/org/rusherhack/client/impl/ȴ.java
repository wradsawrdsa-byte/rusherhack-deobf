/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ȴ
extends Enum<ȴ> {
    public static final /* enum */ ȴ CUSTOM;
    public static final /* enum */ ȴ LONG;
    public static final /* enum */ ȴ LOGO;
    private static final /* synthetic */ ȴ[] ǒ;

    private static ȴ[] ï() {
        ȴ[] ȴArray = new ȴ[3];
        ȴArray[3 >> 2] = LOGO;
        ȴArray[5 >> 2] = LONG;
        ȴArray[2] = CUSTOM;
        return ȴArray;
    }

    static {
        LOGO = new ȴ();
        LONG = new ȴ();
        CUSTOM = new ȴ();
        ǒ = ȴ.ï();
    }

    public static ȴ[] values() {
        return (ȴ[])ǒ.clone();
    }

    public static ȴ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȴ.class, string2);
    }

    private ȴ() {
        int n2 = n;
        ȴ ȴ2 = this;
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

