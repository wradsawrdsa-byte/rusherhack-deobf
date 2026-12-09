/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʖ
extends Enum<ʖ> {
    private static final /* synthetic */ ʖ[] Գ;
    public static final /* enum */ ʖ EXPAND;
    public static final /* enum */ ʖ OFF;
    public static final /* enum */ ʖ EXPLODE;

    public static ʖ[] values() {
        return (ʖ[])Գ.clone();
    }

    static {
        OFF = new ʖ();
        EXPLODE = new ʖ();
        EXPAND = new ʖ();
        Գ = ʖ.З();
    }

    public static ʖ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʖ.class, string2);
    }

    private ʖ() {
        int n2 = n;
        ʖ ʖ2 = this;
    }

    private static ʖ[] З() {
        ʖ[] ʖArray = new ʖ[3];
        ʖArray[5 >> 3] = OFF;
        ʖArray[5 >> 2] = EXPLODE;
        ʖArray[2] = EXPAND;
        return ʖArray;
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

