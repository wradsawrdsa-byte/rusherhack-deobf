/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ο
extends Enum<Ο> {
    private static final /* synthetic */ Ο[] ƚ;
    public static final /* enum */ Ο TICK_LENGTH;
    public static final /* enum */ Ο TICKS;

    private Ο() {
        int n2 = n;
        Ο ο = this;
    }

    static {
        TICKS = new Ο();
        TICK_LENGTH = new Ο();
        ƚ = Ο.ʖ();
    }

    public static Ο[] values() {
        return (Ο[])ƚ.clone();
    }

    private static Ο[] ʖ() {
        Ο[] οArray = new Ο[2];
        οArray[3 >> 2] = TICKS;
        οArray[4 ^ 5] = TICK_LENGTH;
        return οArray;
    }

    public static Ο valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ο.class, string2);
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

