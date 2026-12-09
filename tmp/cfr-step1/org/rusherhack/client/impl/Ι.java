/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ι
extends Enum<Ι> {
    public static final /* enum */ Ι OFF = new Ι();
    public static final /* enum */ Ι HORIZONTAL;
    private static final /* synthetic */ Ι[] թ;
    public static final /* enum */ Ι DOWN;

    private static Ι[] ǯ() {
        Ι[] ιArray = new Ι[3];
        ιArray[2 & 5] = OFF;
        ιArray[3 & 5] = DOWN;
        ιArray[2] = HORIZONTAL;
        return ιArray;
    }

    private Ι() {
        int n2 = n;
        Ι ι = this;
    }

    static {
        DOWN = new Ι();
        HORIZONTAL = new Ι();
        թ = Ι.ǯ();
    }

    public static Ι[] values() {
        return (Ι[])թ.clone();
    }

    public static Ι valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ι.class, string2);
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

