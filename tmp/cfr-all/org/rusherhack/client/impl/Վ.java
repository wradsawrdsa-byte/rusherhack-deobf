/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Վ
extends Enum<Վ> {
    public static final /* enum */ Վ SWITCH = new Վ();
    private static final /* synthetic */ Վ[] ŏ;
    public static final /* enum */ Վ SWAP = new Վ();

    public static Վ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Վ.class, string2);
    }

    public static Վ[] values() {
        return (Վ[])ŏ.clone();
    }

    private Վ() {
        int n2 = n;
        Վ վ = this;
    }

    private static Վ[] ɲ() {
        Վ[] վArray = new Վ[2];
        վArray[5 >> 3] = SWITCH;
        վArray[3 >> 1] = SWAP;
        return վArray;
    }

    static {
        ŏ = Վ.ɲ();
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

