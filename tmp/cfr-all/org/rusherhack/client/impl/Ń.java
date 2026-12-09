/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ń
extends Enum<Ń> {
    public static final /* enum */ Ń SKY;
    public static final /* enum */ Ń PLAYER;
    public static final /* enum */ Ń CUSTOM;
    private static final /* synthetic */ Ń[] ɢ;
    public static final /* enum */ Ń VOID;

    public static Ń[] values() {
        return (Ń[])ɢ.clone();
    }

    static {
        VOID = new Ń();
        SKY = new Ń();
        PLAYER = new Ń();
        CUSTOM = new Ń();
        ɢ = Ń.Ǖ();
    }

    private Ń() {
        int n2 = n;
        Ń ń = this;
    }

    public static Ń valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ń.class, string2);
    }

    private static Ń[] Ǖ() {
        Ń[] ńArray = new Ń[4];
        ńArray[3 & 4] = VOID;
        ńArray[3 & 5] = SKY;
        ńArray[2] = PLAYER;
        ńArray[3] = CUSTOM;
        return ńArray;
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

