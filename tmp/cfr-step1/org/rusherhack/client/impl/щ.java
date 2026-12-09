/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class щ
extends Enum<щ> {
    public static final /* enum */ щ SLIDE_RIGHT;
    public static final /* enum */ щ SLIDE_UP;
    public static final /* enum */ щ OFF;
    private static final /* synthetic */ щ[] ψ;

    private щ() {
        int n2 = n;
        щ щ2 = this;
    }

    private static щ[] Ě() {
        щ[] щArray = new щ[3];
        щArray[2 & 5] = OFF;
        щArray[5 >> 2] = SLIDE_UP;
        щArray[2] = SLIDE_RIGHT;
        return щArray;
    }

    static {
        OFF = new щ();
        SLIDE_UP = new щ();
        SLIDE_RIGHT = new щ();
        ψ = щ.Ě();
    }

    public static щ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(щ.class, string2);
    }

    public static щ[] values() {
        return (щ[])ψ.clone();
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

