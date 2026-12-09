/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ȡ
extends Enum<ȡ> {
    private static final /* synthetic */ ȡ[] g;
    public static final /* enum */ ȡ TOP;
    public static final /* enum */ ȡ RIGHT;
    public static final /* enum */ ȡ BOTTOM;
    public static final /* enum */ ȡ LEFT;

    private static ȡ[] ϝ() {
        ȡ[] ȡArray = new ȡ[4];
        ȡArray[5 >> 3] = LEFT;
        ȡArray[4 ^ 5] = RIGHT;
        ȡArray[2] = BOTTOM;
        ȡArray[3] = TOP;
        return ȡArray;
    }

    public static ȡ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ȡ.class, string2);
    }

    static {
        LEFT = new ȡ();
        RIGHT = new ȡ();
        BOTTOM = new ȡ();
        TOP = new ȡ();
        g = ȡ.ϝ();
    }

    public static ȡ[] values() {
        return (ȡ[])g.clone();
    }

    private ȡ() {
        int n2 = n;
        ȡ ȡ2 = this;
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

