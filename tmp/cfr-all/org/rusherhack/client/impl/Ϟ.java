/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ϟ
extends Enum<Ϟ> {
    public static final /* enum */ Ϟ GREEN;
    public static final /* enum */ Ϟ BLUE;
    private static final /* synthetic */ Ϟ[] ʪ;
    public static final /* enum */ Ϟ ALPHA;
    public static final /* enum */ Ϟ RED;

    static {
        RED = new Ϟ();
        GREEN = new Ϟ();
        BLUE = new Ϟ();
        ALPHA = new Ϟ();
        ʪ = Ϟ.Ö();
    }

    private Ϟ() {
        int n2 = n;
        Ϟ ϟ = this;
    }

    public static Ϟ[] values() {
        return (Ϟ[])ʪ.clone();
    }

    private static Ϟ[] Ö() {
        Ϟ[] ϟArray = new Ϟ[4];
        ϟArray[3 >> 2] = RED;
        ϟArray[3 & 5] = GREEN;
        ϟArray[2] = BLUE;
        ϟArray[3] = ALPHA;
        return ϟArray;
    }

    public static Ϟ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ϟ.class, string2);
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

