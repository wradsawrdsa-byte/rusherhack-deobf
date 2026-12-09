/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ŵ
extends Enum<Ŵ> {
    public static final /* enum */ Ŵ TOP;
    public static final /* enum */ Ŵ BOTTOM;
    private static final /* synthetic */ Ŵ[] ɓ;

    static {
        BOTTOM = new Ŵ();
        TOP = new Ŵ();
        ɓ = Ŵ.g();
    }

    private static Ŵ[] g() {
        Ŵ[] ŵArray = new Ŵ[2];
        ŵArray[3 >> 2] = BOTTOM;
        ŵArray[5 >> 2] = TOP;
        return ŵArray;
    }

    public static Ŵ[] values() {
        return (Ŵ[])ɓ.clone();
    }

    public static Ŵ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ŵ.class, string2);
    }

    private Ŵ() {
        int n2 = n;
        Ŵ ŵ = this;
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

