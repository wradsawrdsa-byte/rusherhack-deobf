/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ռ
extends Enum<Ռ> {
    public static final /* enum */ Ռ BOX;
    private static final /* synthetic */ Ռ[] ľ;
    public static final /* enum */ Ռ SHADER;
    public static final /* enum */ Ռ CSGO;
    public static final /* enum */ Ռ IMAGE;

    public static Ռ[] values() {
        return (Ռ[])ľ.clone();
    }

    private Ռ() {
        int n2 = n;
        Ռ ռ = this;
    }

    static {
        SHADER = new Ռ();
        BOX = new Ռ();
        CSGO = new Ռ();
        IMAGE = new Ռ();
        ľ = Ռ.ɭ();
    }

    private static Ռ[] ɭ() {
        Ռ[] ռArray = new Ռ[4];
        ռArray[3 ^ 3] = SHADER;
        ռArray[3 & 5] = BOX;
        ռArray[2] = CSGO;
        ռArray[3] = IMAGE;
        return ռArray;
    }

    public static Ռ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ռ.class, string2);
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

