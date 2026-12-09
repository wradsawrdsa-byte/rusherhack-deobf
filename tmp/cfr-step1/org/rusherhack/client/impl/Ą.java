/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ą
extends Enum<Ą> {
    public static final /* enum */ Ą WEIRD;
    public static final /* enum */ Ą NORMAL;
    private static final /* synthetic */ Ą[] ȋ;

    private static Ą[] Ě() {
        Ą[] ąArray = new Ą[2];
        ąArray[3 & 4] = NORMAL;
        ąArray[4 ^ 5] = WEIRD;
        return ąArray;
    }

    private Ą() {
        int n2 = n;
        Ą ą = this;
    }

    static {
        NORMAL = new Ą();
        WEIRD = new Ą();
        ȋ = Ą.Ě();
    }

    public static Ą[] values() {
        return (Ą[])ȋ.clone();
    }

    public static Ą valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ą.class, string2);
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

