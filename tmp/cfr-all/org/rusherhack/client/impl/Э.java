/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Э
extends Enum<Э> {
    public static final /* enum */ Э TICK;
    private static final /* synthetic */ Э[] Ҧ;
    public static final /* enum */ Э MULTIPLIER;

    static {
        MULTIPLIER = new Э();
        TICK = new Э();
        Ҧ = Э.Ã();
    }

    public static Э valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Э.class, string2);
    }

    private static Э[] Ã() {
        Э[] эArray = new Э[2];
        эArray[3 ^ 3] = MULTIPLIER;
        эArray[2 ^ 3] = TICK;
        return эArray;
    }

    public static Э[] values() {
        return (Э[])Ҧ.clone();
    }

    private Э() {
        int n2 = n;
        Э э = this;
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

