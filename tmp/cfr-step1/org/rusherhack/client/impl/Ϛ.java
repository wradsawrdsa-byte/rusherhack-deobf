/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ϛ
extends Enum<Ϛ> {
    public static final /* enum */ Ϛ PLAYER;
    public static final /* enum */ Ϛ VOID;
    public static final /* enum */ Ϛ SKY;
    private static final /* synthetic */ Ϛ[] Տ;

    private Ϛ() {
        int n2 = n;
        Ϛ ϛ = this;
    }

    private static Ϛ[] Ϡ() {
        Ϛ[] ϛArray = new Ϛ[3];
        ϛArray[2 & 5] = VOID;
        ϛArray[2 ^ 3] = SKY;
        ϛArray[2] = PLAYER;
        return ϛArray;
    }

    public static Ϛ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ϛ.class, string2);
    }

    public static Ϛ[] values() {
        return (Ϛ[])Տ.clone();
    }

    static {
        VOID = new Ϛ();
        SKY = new Ϛ();
        PLAYER = new Ϛ();
        Տ = Ϛ.Ϡ();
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

