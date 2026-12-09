/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Կ
extends Enum<Կ> {
    private static final /* synthetic */ Կ[] ь;
    public static final /* enum */ Կ FRIENDS;
    public static final /* enum */ Կ ALL;

    static {
        ALL = new Կ();
        FRIENDS = new Կ();
        ь = Կ.Ң();
    }

    public static Կ[] values() {
        return (Կ[])ь.clone();
    }

    public static Կ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Կ.class, string2);
    }

    private static Կ[] Ң() {
        Կ[] կArray = new Կ[2];
        կArray[5 >> 3] = ALL;
        կArray[4 ^ 5] = FRIENDS;
        return կArray;
    }

    private Կ() {
        int n2 = n;
        Կ կ = this;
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

