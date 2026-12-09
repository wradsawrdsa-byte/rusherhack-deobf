/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ǹ
extends Enum<Ǹ> {
    private static final /* synthetic */ Ǹ[] ȳ;
    public static final /* enum */ Ǹ UPPER_CASE;
    public static final /* enum */ Ǹ NORMAL;
    public static final /* enum */ Ǹ LOWER_CASE;

    private Ǹ() {
        int n2 = n;
        Ǹ ǹ = this;
    }

    public static Ǹ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ǹ.class, string2);
    }

    public static Ǹ[] values() {
        return (Ǹ[])ȳ.clone();
    }

    static {
        NORMAL = new Ǹ();
        LOWER_CASE = new Ǹ();
        UPPER_CASE = new Ǹ();
        ȳ = Ǹ.Һ();
    }

    private static Ǹ[] Һ() {
        Ǹ[] ǹArray = new Ǹ[3];
        ǹArray[3 & 4] = NORMAL;
        ǹArray[3 >> 1] = LOWER_CASE;
        ǹArray[2] = UPPER_CASE;
        return ǹArray;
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

