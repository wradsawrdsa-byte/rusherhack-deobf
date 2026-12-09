/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Բ
extends Enum<Բ> {
    private static final /* synthetic */ Բ[] ρ;
    public static final /* enum */ Բ NORMAL = new Բ();
    public static final /* enum */ Բ NUMBER = new Բ();
    public static final /* enum */ Բ OFF = new Բ();

    static {
        ρ = Բ.r();
    }

    private Բ() {
        int n2 = n;
        Բ բ = this;
    }

    public static Բ[] values() {
        return (Բ[])ρ.clone();
    }

    public static Բ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Բ.class, string2);
    }

    private static Բ[] r() {
        Բ[] բArray = new Բ[3];
        բArray[2 & 5] = NORMAL;
        բArray[2 ^ 3] = NUMBER;
        բArray[2] = OFF;
        return բArray;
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

