/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ō
extends Enum<Ō> {
    public static final /* enum */ Ō TWO;
    public static final /* enum */ Ō THREE;
    private static final /* synthetic */ Ō[] ƫ;
    public static final /* enum */ Ō ONE;

    private Ō() {
        int n2 = n;
        Ō ō = this;
    }

    public static Ō valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ō.class, string2);
    }

    private static Ō[] ѭ() {
        Ō[] ōArray = new Ō[3];
        ōArray[3 >> 2] = ONE;
        ōArray[5 >> 2] = TWO;
        ōArray[2] = THREE;
        return ōArray;
    }

    public static Ō[] values() {
        return (Ō[])ƫ.clone();
    }

    static {
        ONE = new Ō();
        TWO = new Ō();
        THREE = new Ō();
        ƫ = Ō.ѭ();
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

