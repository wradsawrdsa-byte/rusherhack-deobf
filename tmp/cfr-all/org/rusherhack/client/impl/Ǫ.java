/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ǫ
extends Enum<Ǫ> {
    public static final /* enum */ Ǫ AUTO;
    public static final /* enum */ Ǫ MACRO;
    private static final /* synthetic */ Ǫ[] ѱ;

    private Ǫ() {
        int n2 = n;
        Ǫ ǫ = this;
    }

    private static Ǫ[] ĭ() {
        Ǫ[] ǫArray = new Ǫ[2];
        ǫArray[3 >> 2] = MACRO;
        ǫArray[2 ^ 3] = AUTO;
        return ǫArray;
    }

    public static Ǫ[] values() {
        return (Ǫ[])ѱ.clone();
    }

    public static Ǫ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ǫ.class, string2);
    }

    static {
        MACRO = new Ǫ();
        AUTO = new Ǫ();
        ѱ = Ǫ.ĭ();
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

