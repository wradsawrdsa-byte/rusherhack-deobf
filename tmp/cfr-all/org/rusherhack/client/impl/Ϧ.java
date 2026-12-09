/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ϧ
extends Enum<Ϧ> {
    private static final /* synthetic */ Ϧ[] Ǩ;
    public static final /* enum */ Ϧ DEBUG;
    public static final /* enum */ Ϧ CSGO;

    public static Ϧ[] values() {
        return (Ϧ[])Ǩ.clone();
    }

    private Ϧ() {
        int n2 = n;
        Ϧ ϧ = this;
    }

    private static Ϧ[] ԍ() {
        Ϧ[] ϧArray = new Ϧ[2];
        ϧArray[5 >> 3] = CSGO;
        ϧArray[4 ^ 5] = DEBUG;
        return ϧArray;
    }

    static {
        CSGO = new Ϧ();
        DEBUG = new Ϧ();
        Ǩ = Ϧ.ԍ();
    }

    public static Ϧ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ϧ.class, string2);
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

