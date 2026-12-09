/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ǌ
extends Enum<ǌ> {
    private static final /* synthetic */ ǌ[] Ʊ;
    public static final /* enum */ ǌ PACKET;
    public static final /* enum */ ǌ NORMAL;

    private ǌ() {
        int n2 = n;
        ǌ ǌ2 = this;
    }

    public static ǌ[] values() {
        return (ǌ[])Ʊ.clone();
    }

    public static ǌ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ǌ.class, string2);
    }

    private static ǌ[] Щ() {
        ǌ[] ǌArray = new ǌ[2];
        ǌArray[3 & 4] = NORMAL;
        ǌArray[5 >> 2] = PACKET;
        return ǌArray;
    }

    static {
        NORMAL = new ǌ();
        PACKET = new ǌ();
        Ʊ = ǌ.Щ();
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

