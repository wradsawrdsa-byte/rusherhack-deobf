/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Ȧ
extends Enum<Ȧ> {
    private static final /* synthetic */ Ȧ[] Û;
    public static final /* enum */ Ȧ WHOLE;
    public static final /* enum */ Ȧ PERCENTAGE;
    public static final /* enum */ Ȧ OFF;

    public static Ȧ[] values() {
        return (Ȧ[])Û.clone();
    }

    public static Ȧ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ȧ.class, string2);
    }

    private Ȧ() {
        int n2 = n;
        Ȧ ȧ = this;
    }

    static {
        OFF = new Ȧ();
        PERCENTAGE = new Ȧ();
        WHOLE = new Ȧ();
        Û = Ȧ.ę();
    }

    private static Ȧ[] ę() {
        Ȧ[] ȧArray = new Ȧ[3];
        ȧArray[3 & 4] = OFF;
        ȧArray[2 ^ 3] = PERCENTAGE;
        ȧArray[2] = WHOLE;
        return ȧArray;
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

