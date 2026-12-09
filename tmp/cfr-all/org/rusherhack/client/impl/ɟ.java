/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ɟ
extends Enum<ɟ> {
    private static final /* synthetic */ ɟ[] g;
    public static final /* enum */ ɟ OFF;
    public static final /* enum */ ɟ PULL;
    public static final /* enum */ ɟ PUT;

    private static ɟ[] ҵ() {
        ɟ[] ɟArray = new ɟ[3];
        ɟArray[3 ^ 3] = PULL;
        ɟArray[2 ^ 3] = PUT;
        ɟArray[2] = OFF;
        return ɟArray;
    }

    private ɟ() {
        int n2 = n;
        ɟ ɟ2 = this;
    }

    public static ɟ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ɟ.class, string2);
    }

    public static ɟ[] values() {
        return (ɟ[])g.clone();
    }

    static {
        PULL = new ɟ();
        PUT = new ɟ();
        OFF = new ɟ();
        g = ɟ.ҵ();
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

