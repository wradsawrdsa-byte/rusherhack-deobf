/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ƃ
extends Enum<ƃ> {
    public static final /* enum */ ƃ INFINITE;
    public static final /* enum */ ƃ NORMAL;
    private static final /* synthetic */ ƃ[] Ԍ;

    private ƃ() {
        int n2 = n;
        ƃ ƃ2 = this;
    }

    static {
        NORMAL = new ƃ();
        INFINITE = new ƃ();
        Ԍ = ƃ.Ɓ();
    }

    public static ƃ[] values() {
        return (ƃ[])Ԍ.clone();
    }

    public static ƃ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ƃ.class, string2);
    }

    private static ƃ[] Ɓ() {
        ƃ[] ƃArray = new ƃ[2];
        ƃArray[5 >> 3] = NORMAL;
        ƃArray[2 ^ 3] = INFINITE;
        return ƃArray;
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

