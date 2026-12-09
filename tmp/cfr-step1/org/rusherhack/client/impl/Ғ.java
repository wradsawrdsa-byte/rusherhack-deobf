/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ғ
extends Enum<Ғ> {
    public static final /* enum */ Ғ OUT;
    public static final /* enum */ Ғ IN;
    public static final /* enum */ Ғ STATIC;
    private static final /* synthetic */ Ғ[] Ȝ;
    public static final /* enum */ Ғ IN_OUT;

    public static Ғ[] values() {
        return (Ғ[])Ȝ.clone();
    }

    static {
        STATIC = new Ғ();
        IN = new Ғ();
        OUT = new Ғ();
        IN_OUT = new Ғ();
        Ȝ = Ғ.Ղ();
    }

    private static Ғ[] Ղ() {
        Ғ[] ғArray = new Ғ[4];
        ғArray[3 & 4] = STATIC;
        ғArray[3 & 5] = IN;
        ғArray[2] = OUT;
        ғArray[3] = IN_OUT;
        return ғArray;
    }

    public static Ғ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ғ.class, string2);
    }

    private Ғ() {
        int n2 = n;
        Ғ ғ = this;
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

