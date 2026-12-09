/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ð
extends Enum<Ð> {
    public static final /* enum */ Ð ALL = new Ð();
    public static final /* enum */ Ð BLACKLIST;
    private static final /* synthetic */ Ð[] ɧ;
    public static final /* enum */ Ð WHITELIST;

    private static Ð[] b() {
        Ð[] ðArray = new Ð[3];
        ðArray[2 & 5] = ALL;
        ðArray[3 & 5] = WHITELIST;
        ðArray[2] = BLACKLIST;
        return ðArray;
    }

    static {
        WHITELIST = new Ð();
        BLACKLIST = new Ð();
        ɧ = Ð.b();
    }

    public static Ð[] values() {
        return (Ð[])ɧ.clone();
    }

    public static Ð valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ð.class, string2);
    }

    private Ð() {
        int n2 = n;
        Ð ð2 = this;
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

