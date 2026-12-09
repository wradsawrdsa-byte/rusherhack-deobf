/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ҩ
extends Enum<Ҩ> {
    public static final /* enum */ Ҩ HOLD = new Ҩ();
    private static final /* synthetic */ Ҩ[] ǝ;
    public static final /* enum */ Ҩ TOGGLE = new Ҩ();

    public static Ҩ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ҩ.class, string2);
    }

    private static Ҩ[] Հ() {
        Ҩ[] ҩArray = new Ҩ[2];
        ҩArray[3 >> 2] = HOLD;
        ҩArray[3 & 5] = TOGGLE;
        return ҩArray;
    }

    public static Ҩ[] values() {
        return (Ҩ[])ǝ.clone();
    }

    private Ҩ() {
        int n2 = n;
        Ҩ ҩ = this;
    }

    static {
        ǝ = Ҩ.Հ();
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

