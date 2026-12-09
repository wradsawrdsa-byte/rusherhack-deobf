/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ȕ
extends Enum<ȕ> {
    public static final /* enum */ ȕ OFF;
    public static final /* enum */ ȕ GRIM;
    private static final /* synthetic */ ȕ[] Ρ;
    public static final /* enum */ ȕ NCP;

    static {
        GRIM = new ȕ();
        NCP = new ȕ();
        OFF = new ȕ();
        Ρ = ȕ.ɨ();
    }

    public static ȕ[] values() {
        return (ȕ[])Ρ.clone();
    }

    public static ȕ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȕ.class, string2);
    }

    private ȕ() {
        int n2 = n;
        ȕ ȕ2 = this;
    }

    private static ȕ[] ɨ() {
        ȕ[] ȕArray = new ȕ[3];
        ȕArray[5 >> 3] = GRIM;
        ȕArray[3 >> 1] = NCP;
        ȕArray[2] = OFF;
        return ȕArray;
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

