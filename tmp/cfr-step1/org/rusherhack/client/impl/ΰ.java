/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ΰ
extends Enum<ΰ> {
    public static final /* enum */ ΰ SURVIVAL = new ΰ();
    private static final /* synthetic */ ΰ[] Đ;
    public static final /* enum */ ΰ CREATIVE = new ΰ();

    private ΰ() {
        int n2 = n;
        ΰ ΰ2 = this;
    }

    public static ΰ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ΰ.class, string2);
    }

    private static ΰ[] ɾ() {
        ΰ[] ΰArray = new ΰ[2];
        ΰArray[3 >> 2] = SURVIVAL;
        ΰArray[4 ^ 5] = CREATIVE;
        return ΰArray;
    }

    public static ΰ[] values() {
        return (ΰ[])Đ.clone();
    }

    static {
        Đ = ΰ.ɾ();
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

