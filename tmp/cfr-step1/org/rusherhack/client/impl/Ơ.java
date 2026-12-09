/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ơ
extends Enum<Ơ> {
    public static final /* enum */ Ơ NORMAL = new Ơ();
    public static final /* enum */ Ơ CREATIVE = new Ơ();
    private static final /* synthetic */ Ơ[] ĭ;

    static {
        ĭ = Ơ.Ч();
    }

    public static Ơ[] values() {
        return (Ơ[])ĭ.clone();
    }

    private Ơ() {
        int n2 = n;
        Ơ ơ = this;
    }

    public static Ơ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ơ.class, string2);
    }

    private static Ơ[] Ч() {
        Ơ[] ơArray = new Ơ[2];
        ơArray[3 & 4] = NORMAL;
        ơArray[4 ^ 5] = CREATIVE;
        return ơArray;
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

