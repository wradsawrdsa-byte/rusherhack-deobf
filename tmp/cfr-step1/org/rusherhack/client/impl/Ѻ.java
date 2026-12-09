/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ѻ
extends Enum<Ѻ> {
    private static final /* synthetic */ Ѻ[] Հ;
    public static final /* enum */ Ѻ HOLD = new Ѻ();
    public static final /* enum */ Ѻ TOGGLE = new Ѻ();

    public static Ѻ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ѻ.class, string2);
    }

    private Ѻ() {
        int n2 = n;
        Ѻ ѻ = this;
    }

    static {
        Հ = Ѻ.ɫ();
    }

    private static Ѻ[] ɫ() {
        Ѻ[] ѻArray = new Ѻ[2];
        ѻArray[2 & 5] = HOLD;
        ѻArray[5 >> 2] = TOGGLE;
        return ѻArray;
    }

    public static Ѻ[] values() {
        return (Ѻ[])Հ.clone();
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

