/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Œ
extends Enum<Œ> {
    private static final /* synthetic */ Œ[] ɢ;
    public static final /* enum */ Œ WHITELIST;
    public static final /* enum */ Œ BLACKLIST;
    public static final /* enum */ Œ TARGETS;

    static {
        TARGETS = new Œ();
        WHITELIST = new Œ();
        BLACKLIST = new Œ();
        ɢ = Œ.ѕ();
    }

    public static Œ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Œ.class, string2);
    }

    private Œ() {
        int n2 = n;
        Œ œ = this;
    }

    public static Œ[] values() {
        return (Œ[])ɢ.clone();
    }

    private static Œ[] ѕ() {
        Œ[] œArray = new Œ[3];
        œArray[5 >> 3] = TARGETS;
        œArray[2 ^ 3] = WHITELIST;
        œArray[2] = BLACKLIST;
        return œArray;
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

