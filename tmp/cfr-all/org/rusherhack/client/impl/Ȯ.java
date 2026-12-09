/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ȯ
extends Enum<Ȯ> {
    public static final /* enum */ Ȯ NORMAL = new Ȯ();
    public static final /* enum */ Ȯ INSTANT = new Ȯ();
    private static final /* synthetic */ Ȯ[] է;

    private static Ȯ[] і() {
        Ȯ[] ȯArray = new Ȯ[2];
        ȯArray[2 & 5] = NORMAL;
        ȯArray[3 & 5] = INSTANT;
        return ȯArray;
    }

    static {
        է = Ȯ.і();
    }

    public static Ȯ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ȯ.class, string2);
    }

    private Ȯ() {
        int n2 = n;
        Ȯ ȯ = this;
    }

    public static Ȯ[] values() {
        return (Ȯ[])է.clone();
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

