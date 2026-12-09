/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ы
extends Enum<Ы> {
    public static final /* enum */ Ы CIRCLE;
    public static final /* enum */ Ы DIRECTION;
    public static final /* enum */ Ы OFF;
    private static final /* synthetic */ Ы[] Ǜ;

    public static Ы valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ы.class, string2);
    }

    public static Ы[] values() {
        return (Ы[])Ǜ.clone();
    }

    private static Ы[] ä() {
        Ы[] ыArray = new Ы[3];
        ыArray[3 ^ 3] = OFF;
        ыArray[3 & 5] = CIRCLE;
        ыArray[2] = DIRECTION;
        return ыArray;
    }

    static {
        OFF = new Ы();
        CIRCLE = new Ы();
        DIRECTION = new Ы();
        Ǜ = Ы.ä();
    }

    private Ы() {
        int n2 = n;
        Ы ы = this;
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

