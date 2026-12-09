/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ҿ
extends Enum<Ҿ> {
    public static final /* enum */ Ҿ NONE;
    public static final /* enum */ Ҿ COORDS;
    private static final /* synthetic */ Ҿ[] ʋ;
    public static final /* enum */ Ҿ DISTANCE;

    public static Ҿ[] values() {
        return (Ҿ[])ʋ.clone();
    }

    private static Ҿ[] ƈ() {
        Ҿ[] ҿArray = new Ҿ[3];
        ҿArray[2 & 5] = COORDS;
        ҿArray[3 >> 1] = DISTANCE;
        ҿArray[2] = NONE;
        return ҿArray;
    }

    private Ҿ() {
        int n2 = n;
        Ҿ ҿ = this;
    }

    static {
        COORDS = new Ҿ();
        DISTANCE = new Ҿ();
        NONE = new Ҿ();
        ʋ = Ҿ.ƈ();
    }

    public static Ҿ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ҿ.class, string2);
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

