/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ϭ
extends Enum<Ϭ> {
    public static final /* enum */ Ϭ ALL = new Ϭ();
    public static final /* enum */ Ϭ BLACKLIST = new Ϭ();
    private static final /* synthetic */ Ϭ[] Ê;
    public static final /* enum */ Ϭ WHITELIST = new Ϭ();

    public static Ϭ[] values() {
        return (Ϭ[])Ê.clone();
    }

    private static Ϭ[] Ս() {
        Ϭ[] ϭArray = new Ϭ[3];
        ϭArray[3 ^ 3] = ALL;
        ϭArray[4 ^ 5] = BLACKLIST;
        ϭArray[2] = WHITELIST;
        return ϭArray;
    }

    public static Ϭ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ϭ.class, string2);
    }

    private Ϭ() {
        int n2 = n;
        Ϭ ϭ = this;
    }

    static {
        Ê = Ϭ.Ս();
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

