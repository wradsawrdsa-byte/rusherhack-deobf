/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ʡ
extends Enum<ʡ> {
    private static final /* synthetic */ ʡ[] Ё;
    public static final /* enum */ ʡ CUSTOM;
    public static final /* enum */ ʡ STATIC;

    public static ʡ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ʡ.class, string2);
    }

    private ʡ() {
        int n2 = n;
        ʡ ʡ2 = this;
    }

    private static ʡ[] Ӹ() {
        ʡ[] ʡArray = new ʡ[2];
        ʡArray[3 >> 2] = STATIC;
        ʡArray[4 ^ 5] = CUSTOM;
        return ʡArray;
    }

    static {
        STATIC = new ʡ();
        CUSTOM = new ʡ();
        Ё = ʡ.Ӹ();
    }

    public static ʡ[] values() {
        return (ʡ[])Ё.clone();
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

