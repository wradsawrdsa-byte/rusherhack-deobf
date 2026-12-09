/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ѱ
extends Enum<Ѱ> {
    public static final /* enum */ Ѱ BELOW;
    private static final /* synthetic */ Ѱ[] Ύ;
    public static final /* enum */ Ѱ ON;

    private Ѱ() {
        int n2 = n;
        Ѱ ѱ = this;
    }

    static {
        ON = new Ѱ();
        BELOW = new Ѱ();
        Ύ = Ѱ.լ();
    }

    public static Ѱ[] values() {
        return (Ѱ[])Ύ.clone();
    }

    private static Ѱ[] լ() {
        Ѱ[] ѱArray = new Ѱ[2];
        ѱArray[3 & 4] = ON;
        ѱArray[3 >> 1] = BELOW;
        return ѱArray;
    }

    public static Ѱ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ѱ.class, string2);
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

