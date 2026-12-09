/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Г
extends Enum<Г> {
    private static final /* synthetic */ Г[] Ԙ;
    public static final /* enum */ Г SELF;
    public static final /* enum */ Г HOLES;
    public static final /* enum */ Г PLAYERS;

    private static Г[] Ё() {
        Г[] гArray = new Г[3];
        гArray[3 & 4] = PLAYERS;
        гArray[5 >> 2] = HOLES;
        гArray[2] = SELF;
        return гArray;
    }

    public static Г[] values() {
        return (Г[])Ԙ.clone();
    }

    private Г() {
        int n2 = n;
        Г г = this;
    }

    static {
        PLAYERS = new Г();
        HOLES = new Г();
        SELF = new Г();
        Ԙ = Г.Ё();
    }

    public static Г valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Г.class, string2);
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

