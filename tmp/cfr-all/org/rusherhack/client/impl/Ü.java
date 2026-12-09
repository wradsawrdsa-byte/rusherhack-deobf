/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ü
extends Enum<Ü> {
    private static final /* synthetic */ Ü[] ǐ;
    public static final /* enum */ Ü TIMER;
    public static final /* enum */ Ü NORMAL;

    private static Ü[] T() {
        Ü[] üArray = new Ü[2];
        üArray[2 & 5] = NORMAL;
        üArray[3 >> 1] = TIMER;
        return üArray;
    }

    public static Ü[] values() {
        return (Ü[])ǐ.clone();
    }

    private Ü() {
        int n2 = n;
        Ü ü = this;
    }

    public static Ü valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ü.class, string2);
    }

    static {
        NORMAL = new Ü();
        TIMER = new Ü();
        ǐ = Ü.T();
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

