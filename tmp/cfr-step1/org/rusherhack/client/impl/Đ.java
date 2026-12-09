/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class Đ
extends Enum<Đ> {
    public static final /* enum */ Đ CLOSEST;
    public static final /* enum */ Đ NEWEST;
    public static final /* enum */ Đ OLDEST;
    private static final /* synthetic */ Đ[] ŧ;

    static {
        NEWEST = new Đ();
        OLDEST = new Đ();
        CLOSEST = new Đ();
        ŧ = Đ.Ԡ();
    }

    public static Đ[] values() {
        return (Đ[])ŧ.clone();
    }

    private Đ() {
        int n2 = n;
        Đ đ = this;
    }

    private static Đ[] Ԡ() {
        Đ[] đArray = new Đ[3];
        đArray[2 & 5] = NEWEST;
        đArray[2 ^ 3] = OLDEST;
        đArray[2] = CLOSEST;
        return đArray;
    }

    public static Đ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Đ.class, string2);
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

