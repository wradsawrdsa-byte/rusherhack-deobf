/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ё
extends Enum<Ё> {
    public static final /* enum */ Ё DOTS;
    public static final /* enum */ Ё LINES;
    private static final /* synthetic */ Ё[] ǳ;
    public static final /* enum */ Ё FLAT;

    private Ё() {
        int n2 = n;
        Ё ё = this;
    }

    public static Ё valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ё.class, string2);
    }

    public static Ё[] values() {
        return (Ё[])ǳ.clone();
    }

    private static Ё[] Ʈ() {
        Ё[] ёArray = new Ё[3];
        ёArray[3 ^ 3] = FLAT;
        ёArray[3 >> 1] = DOTS;
        ёArray[2] = LINES;
        return ёArray;
    }

    static {
        FLAT = new Ё();
        DOTS = new Ё();
        LINES = new Ё();
        ǳ = Ё.Ʈ();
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

