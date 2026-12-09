/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ɗ
extends Enum<Ɗ> {
    private static final /* synthetic */ Ɗ[] ɠ;
    public static final /* enum */ Ɗ WHITELIST;
    public static final /* enum */ Ɗ ALL;
    public static final /* enum */ Ɗ BLACKLIST;

    private static Ɗ[] ɿ() {
        Ɗ[] ɗArray = new Ɗ[3];
        ɗArray[3 & 4] = ALL;
        ɗArray[4 ^ 5] = WHITELIST;
        ɗArray[2] = BLACKLIST;
        return ɗArray;
    }

    public static Ɗ[] values() {
        return (Ɗ[])ɠ.clone();
    }

    static {
        ALL = new Ɗ();
        WHITELIST = new Ɗ();
        BLACKLIST = new Ɗ();
        ɠ = Ɗ.ɿ();
    }

    private Ɗ() {
        int n2 = n;
        Ɗ ɗ2 = this;
    }

    public static Ɗ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ɗ.class, string2);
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

