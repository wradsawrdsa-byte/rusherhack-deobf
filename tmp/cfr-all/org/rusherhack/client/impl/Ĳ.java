/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ĳ
extends Enum<Ĳ> {
    public static final /* enum */ Ĳ BRACKETS = new Ĳ();
    public static final /* enum */ Ĳ OFF;
    private static final /* synthetic */ Ĳ[] E;
    public static final /* enum */ Ĳ NORMAL;

    public static Ĳ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ĳ.class, string2);
    }

    private static Ĳ[] ʫ() {
        Ĳ[] ĳArray = new Ĳ[3];
        ĳArray[2 & 5] = BRACKETS;
        ĳArray[5 >> 2] = NORMAL;
        ĳArray[2] = OFF;
        return ĳArray;
    }

    private Ĳ() {
        int n2 = n;
        Ĳ ĳ = this;
    }

    static {
        NORMAL = new Ĳ();
        OFF = new Ĳ();
        E = Ĳ.ʫ();
    }

    public static Ĳ[] values() {
        return (Ĳ[])E.clone();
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

